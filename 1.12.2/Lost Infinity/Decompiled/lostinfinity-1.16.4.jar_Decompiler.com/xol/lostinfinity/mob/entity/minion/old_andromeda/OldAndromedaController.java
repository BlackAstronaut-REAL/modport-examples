package xol.lostinfinity.mob.entity.minion.old_andromeda;

import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.mob.entity.classify.IKnockbackImmunity;
import xol.lostinfinity.mob.entity.classify.ILostMultiPart;
import xol.lostinfinity.mob.entity.minion.EntityMinion;
import xol.lostinfinity.mob.entity.minion.andromeda.EntityAndromedaChaser;
import xol.lostinfinity.util.data.CustomDamageResult;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.math.BezierCurve;
import xol.lostinfinity.util.math.LMath;

public class OldAndromedaController extends EntityMinion implements ILostMultiPart, IKnockbackImmunity {
   private static final List<String> DAMAGE_TYPE = Collections.singletonList("Aquatic");
   private static final int CYCLE_TICK = 100;
   private static final int PHASE_CHANGE_TICK = 20;
   private static final int CHARGE_COOLDOWN = 16;
   private final OldAndromedaSegment[] segments = new OldAndromedaSegment[10];
   private EntityLivingBase target;
   private Attack attack;
   private Attack nextAttack;
   private int attackCycleTick;
   private int attackTransitionTick;
   private int chargeCooldown;
   private BezierCurve.Node chargeStartNode;
   private BezierCurve.Node chargeEndNode;
   private BezierCurve.Node chargeRandomNode;

   public OldAndromedaController(World worldIn) {
      super(worldIn);
      this.attack = OldAndromedaController.Attack.IDLE;
      this.nextAttack = OldAndromedaController.Attack.IDLE;
      this.attackCycleTick = 100;
      this.func_70105_a(0.25F, 0.25F);
      this.field_70145_X = true;
      OldAndromedaSegment lastSegment = new OldAndromedaSegment.Head(worldIn, this);
      lastSegment.updatePosition();
      this.segments[0] = lastSegment;

      for(int i = 1; i < this.segments.length - 1; ++i) {
         OldAndromedaSegment segment = new OldAndromedaSegment(worldIn, this, lastSegment);
         segment.updatePosition();
         lastSegment = segment;
         this.segments[i] = segment;
      }

      OldAndromedaSegment.Tail tail = new OldAndromedaSegment.Tail(worldIn, this, lastSegment);
      tail.updatePosition();
      this.segments[this.segments.length - 1] = tail;

      for(OldAndromedaSegment segment : this.segments) {
         segment.setSize(15);
      }

   }

   public void func_70071_h_() {
      super.func_70071_h_();

      for(OldAndromedaSegment segment : this.segments) {
         this.field_70170_p.func_72866_a(segment, true);
         segment.updatePosition();
      }

   }

   protected void func_82167_n(Entity entityIn) {
      if (!this.field_70170_p.field_72995_K && this.isActive()) {
         if (this.validateTarget(entityIn)) {
            double dX = entityIn.field_70159_w;
            double dY = entityIn.field_70181_x;
            double dZ = entityIn.field_70179_y;
            CustomDamageResult damageResult = IMaxAttack.dealTrueDamage(this.getOwner(), (EntityLivingBase)entityIn, 100.0F, DAMAGE_TYPE);
            if (damageResult.didSuccessfulHit() && damageResult.targetHealthChanged()) {
               Vec3d dir = LMath.fastNormalize(new Vec3d(this.field_70165_t - this.segments[0].field_70165_t, this.field_70163_u - this.segments[0].field_70163_u, this.field_70161_v - this.segments[0].field_70161_v));
               entityIn.field_70159_w = dX + dir.field_72450_a * (double)0.5F;
               entityIn.field_70181_x = dY + dir.field_72448_b * (double)0.5F;
               entityIn.field_70179_y = dZ + dir.field_72449_c * (double)0.5F;
               entityIn.field_70133_I = true;
            }
         }

      }
   }

   public void func_70106_y() {
      super.func_70106_y();

      for(OldAndromedaSegment segment : this.segments) {
         this.field_70170_p.func_72973_f(segment);
      }

   }

   @Nullable
   public Entity[] func_70021_al() {
      return this.segments;
   }

   protected void livingUpdate() {
      EntityPlayer owner = this.getOwner();
      if (owner != null) {
         if (!this.field_70170_p.field_72995_K) {
            if (this.attack != this.nextAttack) {
               if (this.attackTransitionTick >= 20) {
                  this.attackTransitionTick = 0;
                  this.attack = this.nextAttack;
                  this.getOwner().func_145747_a(new TextComponentString("State: " + this.attack.name()));
               }

               if (this.attack != this.nextAttack) {
                  this.transitionTick();
                  ++this.attackTransitionTick;
               }
            }

            if (this.attack == this.nextAttack) {
               if (this.attack == OldAndromedaController.Attack.IDLE || this.attackCycleTick >= 100) {
                  this.attackCycleTick = 0;
                  this.nextAttack = OldAndromedaController.Attack.nextAttack(this.attack);
               }

               if (this.target == null || this.target.field_70128_L) {
                  this.target = null;
                  this.findClosestTarget();
                  if (this.target == null) {
                     this.nextAttack = OldAndromedaController.Attack.IDLE;
                  }
               }

               if (this.target != null) {
                  this.setActive(true);
                  this.attackTick();
               } else if (this.attack == OldAndromedaController.Attack.IDLE) {
                  this.setActive(false);
                  this.resetCharge();
               }

               ++this.attackCycleTick;
            }
         }

         if (!this.isActive()) {
            this.updatePosition();
         }

      }
   }

   protected void transitionTick() {
      switch (this.nextAttack) {
         case IDLE:
            float x = MathHelper.func_76126_a((float)this.field_70173_aa * 0.05F) * 5.0F;
            float y = MathHelper.func_76126_a((float)this.field_70173_aa * 0.05F) * 0.5F;
            float z = MathHelper.func_76134_b((float)this.field_70173_aa * 0.05F) * 5.0F;
            Vec3d targetPosition = new Vec3d(this.owner.field_70165_t + (double)x, this.owner.field_70163_u + (double)2.0F + (double)y, this.owner.field_70161_v + (double)z);
            Vec3d location = LMath.lerp(this.func_174791_d(), targetPosition, (double)(1.0F / (float)(20 - this.attackTransitionTick)));
            this.func_70107_b(location.field_72450_a, location.field_72448_b, location.field_72449_c);
            break;
         case CHARGE:
            this.resetCharge();
            this.attackTransitionTick = 0;
            this.attack = this.nextAttack;
            break;
         case TRACER:
            float x = MathHelper.func_76126_a((float)this.field_70173_aa * 0.15F) * (this.target.field_70130_N + 5.0F);
            float y = MathHelper.func_76126_a((float)this.field_70173_aa * 0.15F) * 0.5F;
            float z = MathHelper.func_76134_b((float)this.field_70173_aa * 0.15F) * (this.target.field_70130_N + 5.0F);
            Vec3d targetPosition = LMath.getEntityMiddle(this.target).func_72441_c((double)x, (double)y, (double)z);
            Vec3d location = LMath.lerp(this.func_174791_d(), targetPosition, (double)(1.0F / (float)(20 - this.attackTransitionTick)));
            this.func_70107_b(location.field_72450_a, location.field_72448_b, location.field_72449_c);
            break;
         case BEAM:
            float x = MathHelper.func_76126_a((float)this.field_70173_aa * 0.15F) * (this.target.field_70130_N + 5.0F);
            float y = MathHelper.func_76126_a((float)this.field_70173_aa * 0.5F);
            float z = MathHelper.func_76134_b((float)this.field_70173_aa * 0.15F) * (this.target.field_70130_N + 5.0F);
            Vec3d targetPosition = LMath.getEntityMiddle(this.target).func_72441_c((double)x, (double)y, (double)z);
            Vec3d location = LMath.lerp(this.func_174791_d(), targetPosition, (double)(1.0F / (float)(20 - this.attackTransitionTick)));
            this.func_70107_b(location.field_72450_a, location.field_72448_b, location.field_72449_c);
      }

   }

   protected void attackTick() {
      switch (this.attack) {
         case CHARGE:
            if (this.chargeCooldown == 0) {
               this.chargeCooldown = 16;
               this.chargeStartNode = this.chargeRandomNode;
               if (this.chargeStartNode == null) {
                  Vec3d randomNode = this.func_174791_d();
                  Vec3d randomDirection = LMath.fastNormalize(new Vec3d(this.getRandomDouble((double)1.0F), this.getRandomDouble((double)1.0F), this.getRandomDouble((double)1.0F)));
                  Vec3d randomStartHandle = randomNode.func_178787_e(randomDirection.func_186678_a((double)-20.0F));
                  Vec3d randomEndHandle = randomNode.func_178787_e(randomDirection.func_186678_a((double)20.0F));
                  this.chargeStartNode = new BezierCurve.Node(randomNode, randomStartHandle, randomEndHandle);
               }

               Vec3d targetNode = LMath.getEntityMiddle(this.target);
               Vec3d slideDirection = LMath.fastNormalize(new Vec3d(this.getRandomDouble((double)1.0F) + (targetNode.field_72450_a - this.chargeStartNode.node.field_72450_a) * 0.1, this.getRandomDouble((double)1.0F) + (targetNode.field_72448_b - this.chargeStartNode.node.field_72448_b) * 0.1, this.getRandomDouble((double)1.0F) + (targetNode.field_72449_c - this.chargeStartNode.node.field_72449_c) * 0.1));
               Vec3d targetStartHandle = targetNode.func_178787_e(slideDirection.func_186678_a((double)-10.0F));
               Vec3d targetEndHandle = targetNode.func_178787_e(slideDirection.func_186678_a((double)10.0F));
               this.chargeEndNode = new BezierCurve.Node(targetNode, targetStartHandle, targetEndHandle);
               Vec3d randomNode = targetNode.func_178787_e(LMath.fastNormalize(new Vec3d(targetNode.field_72450_a - this.chargeStartNode.node.field_72450_a, (double)0.0F, targetNode.field_72449_c - this.chargeStartNode.node.field_72449_c)).func_186678_a((double)20.0F)).func_178787_e(new Vec3d(this.getRandomDouble((double)10.0F), this.getRandomDouble((double)10.0F), this.getRandomDouble((double)10.0F)));
               Vec3d randomDirection = LMath.fastNormalize(new Vec3d(this.getRandomDouble((double)1.0F), this.getRandomDouble((double)1.0F), this.getRandomDouble((double)1.0F)));
               Vec3d randomStartHandle = randomNode.func_178787_e(randomDirection.func_186678_a((double)-20.0F));
               Vec3d randomEndHandle = randomNode.func_178787_e(randomDirection.func_186678_a((double)20.0F));
               this.chargeRandomNode = new BezierCurve.Node(randomNode, randomStartHandle, randomEndHandle);
            }

            double half = (double)8.0F;
            if ((double)this.chargeCooldown >= half) {
               double ratio = (double)1.0F - ((double)this.chargeCooldown - half) / half;
               Vec3d pos = BezierCurve.lerpNodes(this.chargeStartNode, this.chargeEndNode, ratio);
               this.func_70107_b(pos.field_72450_a, pos.field_72448_b, pos.field_72449_c);
            } else {
               double ratio = (double)1.0F - (double)this.chargeCooldown / half;
               Vec3d pos = BezierCurve.lerpNodes(this.chargeEndNode, this.chargeRandomNode, ratio);
               this.func_70107_b(pos.field_72450_a, pos.field_72448_b, pos.field_72449_c);
            }

            if ((double)this.chargeCooldown == half) {
               this.func_82167_n(this.target);
            }

            --this.chargeCooldown;
            break;
         case TRACER:
            float x = MathHelper.func_76126_a((float)this.field_70173_aa * 0.15F) * (this.target.field_70130_N + 5.0F);
            float y = MathHelper.func_76126_a((float)this.field_70173_aa * 0.15F) * 0.5F;
            float z = MathHelper.func_76134_b((float)this.field_70173_aa * 0.15F) * (this.target.field_70130_N + 5.0F);
            Vec3d targetPosition = LMath.getEntityMiddle(this.target).func_72441_c((double)x, (double)y, (double)z);
            this.func_70107_b(targetPosition.field_72450_a, targetPosition.field_72448_b, targetPosition.field_72449_c);
            int segId = this.attackCycleTick % this.segments.length;
            Vec3d pos = this.segments[segId].func_174791_d();
            Vec3d dir = LMath.fastNormalize(LMath.getEntityMiddle(this.target).func_178788_d(pos));
            EntityAndromedaChaser chaser = new EntityAndromedaChaser(this.field_70170_p);
            chaser.setTarget(this.target);
            chaser.setThrower(this);
            chaser.setSecondaryThrower(this.owner);
            chaser.func_70107_b(pos.field_72450_a, pos.field_72448_b, pos.field_72449_c);
            chaser.field_70159_w = dir.field_72450_a;
            chaser.field_70181_x = dir.field_72448_b;
            chaser.field_70179_y = dir.field_72449_c;
            this.field_70170_p.func_72838_d(chaser);
            break;
         case BEAM:
            float x = MathHelper.func_76126_a((float)this.field_70173_aa * 0.15F) * (this.target.field_70130_N + 5.0F);
            float y = MathHelper.func_76126_a((float)this.field_70173_aa * 0.5F);
            float z = MathHelper.func_76134_b((float)this.field_70173_aa * 0.15F) * (this.target.field_70130_N + 5.0F);
            Vec3d targetPosition = LMath.getEntityMiddle(this.target).func_72441_c((double)x, (double)y, (double)z);
            this.func_70107_b(targetPosition.field_72450_a, targetPosition.field_72448_b, targetPosition.field_72449_c);
      }

   }

   protected void resetCharge() {
      this.chargeStartNode = null;
      this.chargeEndNode = null;
      this.chargeRandomNode = null;
      this.chargeCooldown = 0;
   }

   public float getKnockbackResistance(CustomDamageResult damageResult) {
      return 1.0F;
   }

   public boolean attackEntityFromPart(EntityLivingBase part, DamageSource source, float damage) {
      return false;
   }

   public World func_82194_d() {
      return this.field_70170_p;
   }

   private void updatePosition() {
      float x = MathHelper.func_76126_a((float)this.field_70173_aa * 0.05F) * 5.0F;
      float y = MathHelper.func_76126_a((float)this.field_70173_aa * 0.05F) * 0.5F;
      float z = MathHelper.func_76134_b((float)this.field_70173_aa * 0.05F) * 5.0F;
      this.func_70080_a(this.owner.field_70165_t + (double)x, this.owner.field_70163_u + (double)2.0F + (double)y, this.owner.field_70161_v + (double)z, 0.0F, 0.0F);
      this.field_70759_as = 0.0F;
      this.field_70761_aq = 0.0F;
   }

   private void findClosestTarget() {
      List<EntityLivingBase> targets = this.field_70170_p.func_175647_a(EntityLivingBase.class, this.owner.func_174813_aQ().func_186662_g((double)24.0F), this::validateTarget);
      Vec3d pos = this.owner.func_174791_d();
      double targetDist = Double.MAX_VALUE;

      for(EntityLivingBase entity : targets) {
         double dist = LMath.getDistanceSquaredToAABB(pos, entity.func_174813_aQ());
         if (dist < targetDist) {
            targetDist = dist;
            this.target = entity;
         }
      }

   }

   public static enum Attack {
      IDLE,
      CHARGE,
      TRACER,
      BEAM;

      public static Attack nextAttack(Attack attack) {
         int i = attack.ordinal();
         Attack a = values()[(i + 1) % values().length];
         return a == IDLE ? CHARGE : a;
      }
   }
}
