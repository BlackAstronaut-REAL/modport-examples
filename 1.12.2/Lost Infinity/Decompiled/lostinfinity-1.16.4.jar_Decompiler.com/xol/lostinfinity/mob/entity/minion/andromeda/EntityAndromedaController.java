package xol.lostinfinity.mob.entity.minion.andromeda;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.ai.EntityMoveHelper.Action;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Rotations;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.mob.entity.classify.IKnockbackImmunity;
import xol.lostinfinity.mob.entity.classify.ILostMultiPart;
import xol.lostinfinity.mob.entity.minion.EntityMinion;
import xol.lostinfinity.util.data.CustomDamageResult;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.math.LMath;

public class EntityAndromedaController extends EntityMinion implements ILostMultiPart, IKnockbackImmunity {
   private static final List<String> DAMAGE_TYPE = Collections.singletonList("Aquatic");
   private static final int CHARGE_COOLDOWN = 30;
   private static final int TURN_TIME = 30;
   private final EntityAndromedaSegment[] segments = new EntityAndromedaSegment[60];
   private final AndromedaMoveHelper andromedaMoveHelper;
   private EntityLivingBase target;
   private int syncTick;
   private Vec3d syncPos;
   private Attack attack;
   private int chargeCooldown;
   private int turnTick;
   private Vec3d chargeDir;

   public EntityAndromedaController(World worldIn) {
      super(worldIn);
      this.attack = EntityAndromedaController.Attack.CHARGE;
      this.func_70105_a(0.25F, 0.25F);
      this.field_70145_X = true;
      this.andromedaMoveHelper = new AndromedaMoveHelper(this);
      this.field_70765_h = this.andromedaMoveHelper;
      this.func_110163_bv();
      this.populateSegments();
   }

   protected boolean func_70692_ba() {
      return false;
   }

   protected void onDeath() {
      for(int i = 0; i < this.segments.length; ++i) {
         EntityAndromedaSegment segment = this.segments[i];
         segment.func_70106_y();
         this.field_70170_p.func_72973_f(segment);
         segment.cleanUp();
         this.segments[i] = null;
      }

   }

   protected void livingUpdate() {
      if (!this.field_70170_p.field_72995_K && !this.field_70128_L) {
         if (this.field_70173_aa % 400 == 0) {
            this.attack = EntityAndromedaController.Attack.cycle(this.attack);
         }

         if (this.target == null || this.target.field_70128_L || this.target.func_70068_e(this.owner) > (double)9216.0F || !this.isInRangeOfOwner()) {
            this.findClosestTarget();
         }

         if (this.target != null) {
            switch (this.attack) {
               case CHARGE:
                  if (this.chargeCooldown <= 0) {
                     Vec3d targetPos = LMath.getEntityMiddle(this.target);
                     Vec3d delta = LMath.fastNormalize(targetPos.func_178788_d(this.func_174791_d()));
                     Vec3d motion = LMath.fastNormalize(new Vec3d(this.field_70159_w, this.field_70181_x, this.field_70179_y));
                     Rotations rotations = LMath.lerp(LMath.toPitchYaw(motion), LMath.toPitchYaw(delta), (double)(1.0F / (float)this.turnTick));
                     Vec3d finalMotion = LMath.toLookVec(rotations.func_179415_b(), rotations.func_179416_c());
                     double speed = Math.max(LMath.fastLength(this.target.field_70159_w, this.target.field_70181_x, this.target.field_70179_y) * (double)1.5F, (double)2.0F);
                     this.field_70159_w = finalMotion.field_72450_a * speed;
                     this.field_70181_x = finalMotion.field_72448_b * speed;
                     this.field_70179_y = finalMotion.field_72449_c * speed;
                     this.field_70133_I = true;
                     if (this.func_70092_e(targetPos.field_72450_a, targetPos.field_72448_b, targetPos.field_72449_c) < (double)9.0F) {
                        this.chargeCooldown = 30;
                     }

                     if (--this.turnTick <= 0) {
                        this.turnTick = 30;
                     }
                  } else {
                     this.turnTick = 30;
                     if (this.chargeDir == null) {
                        this.chargeDir = new Vec3d(this.field_70159_w, this.field_70181_x, this.field_70179_y);
                     }

                     this.field_70159_w = this.chargeDir.field_72450_a;
                     this.field_70181_x = this.chargeDir.field_72448_b;
                     this.field_70179_y = this.chargeDir.field_72449_c;
                     this.field_70133_I = true;
                     if (--this.chargeCooldown == 0) {
                        this.chargeDir = null;
                     }
                  }
                  break;
               case TRACER:
                  int tick = this.field_70173_aa / 4;
                  if (this.field_70173_aa % 4 == 0) {
                     int segId = tick % this.segments.length;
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
                  }
            }
         }

         if ((this.target == null || this.attack != EntityAndromedaController.Attack.CHARGE) && (!this.isInRangeOfOwner() || this.andromedaMoveHelper.hasArrived())) {
            double dX = this.owner.field_70165_t + this.getRandomDouble((double)128.0F);
            double dY = this.owner.field_70163_u + (double)60.0F + this.getRandomDouble((double)16.0F);
            double dZ = this.owner.field_70161_v + this.getRandomDouble((double)128.0F);
            this.andromedaMoveHelper.func_75642_a(dX, dY, dZ, (double)1.0F);
         }

         if (!this.isInRangeOfOwner((double)96.0F)) {
            this.syncTick = 10;
            this.syncPos = new Vec3d(this.getRandomDouble((double)32.0F), (double)0.0F, this.getRandomDouble((double)32.0F));
         }

         if (this.syncTick > 0) {
            float f = 1.0F / (float)this.syncTick;
            this.func_70634_a(MathHelper.func_151238_b(this.field_70165_t, this.owner.field_70165_t + this.syncPos.field_72450_a, (double)f), this.field_70163_u, MathHelper.func_151238_b(this.field_70161_v, this.owner.field_70161_v + this.syncPos.field_72449_c, (double)f));
            --this.syncTick;
         }

         if (this.field_70173_aa % 10 == 0) {
            Set<Entity> targets = new HashSet();

            for(EntityAndromedaSegment segment : this.segments) {
               List<Entity> segList = this.field_70170_p.func_175674_a(segment, segment.func_174813_aQ(), this::validateTarget);
               targets.addAll(segList);
            }

            if (targets.isEmpty()) {
               return;
            }

            targets.forEach((entity) -> {
               EntityLivingBase livingBase = (EntityLivingBase)entity;
               IMaxAttack.dealTrueDamage(this.owner, livingBase, livingBase.func_110138_aP() * 2.0F, DAMAGE_TYPE);
            });
         }

      }
   }

   public boolean shouldRender() {
      return true;
   }

   protected boolean validateTarget(Entity input) {
      return !(input instanceof EntityAndromedaController) && !(input instanceof EntityAndromedaSegment) ? super.validateTarget(input) : false;
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (!this.field_70128_L) {
         for(EntityAndromedaSegment segment : this.segments) {
            this.field_70170_p.func_72866_a(segment, true);
            segment.updatePosition();
         }

      }
   }

   public boolean func_70072_I() {
      return false;
   }

   public boolean func_180799_ab() {
      return false;
   }

   @Nullable
   public Entity[] func_70021_al() {
      return this.field_70128_L ? null : this.segments;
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

   protected boolean isInRangeOfOwner() {
      return this.isInRangeOfOwner((double)96.0F);
   }

   protected boolean isInRangeOfOwner(double dist) {
      return this.func_70092_e(this.owner.field_70165_t, this.field_70163_u, this.owner.field_70161_v) <= dist * dist;
   }

   private void populateSegments() {
      EntityAndromedaSegment lastSegment = new EntityAndromedaSegment.Head(this.field_70170_p, this);
      lastSegment.updatePosition();
      lastSegment.setId(0);
      this.segments[0] = lastSegment;

      for(int i = 1; i < this.segments.length - 1; ++i) {
         EntityAndromedaSegment segment = new EntityAndromedaSegment(this.field_70170_p, this, lastSegment);
         segment.updatePosition();
         lastSegment = segment;
         segment.setId(i);
         this.segments[i] = segment;
      }

      EntityAndromedaSegment.Tail tail = new EntityAndromedaSegment.Tail(this.field_70170_p, this, lastSegment);
      tail.updatePosition();
      tail.setId(this.segments.length - 1);
      this.segments[this.segments.length - 1] = tail;

      for(EntityAndromedaSegment segment : this.segments) {
         segment.setSize(15);
      }

   }

   private void findClosestTarget() {
      this.target = null;
      List<EntityLivingBase> targets = this.field_70170_p.func_175647_a(EntityLivingBase.class, this.owner.func_174813_aQ().func_186662_g((double)96.0F), this::validateTarget);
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

   private static class AndromedaMoveHelper extends EntityMoveHelper {
      private final EntityAndromedaController parentEntity;
      private int turnTick = 20;

      public AndromedaMoveHelper(EntityAndromedaController andromeda) {
         super(andromeda);
         this.parentEntity = andromeda;
      }

      protected boolean hasArrived() {
         double d0 = this.func_179917_d() - this.parentEntity.field_70165_t;
         double d1 = this.func_179919_e() - this.parentEntity.field_70163_u;
         double d2 = this.func_179918_f() - this.parentEntity.field_70161_v;
         double d3 = d0 * d0 + d1 * d1 + d2 * d2;
         return d3 < (double)36.0F || d3 > (double)9216.0F;
      }

      public void func_75641_c() {
         if (this.parentEntity.target == null || this.parentEntity.attack != EntityAndromedaController.Attack.CHARGE) {
            if (this.field_188491_h == Action.MOVE_TO) {
               Vec3d delta = this.getMoveDir(new Vec3d(this.func_179917_d(), this.func_179919_e(), this.func_179918_f()));
               this.parentEntity.field_70159_w = delta.field_72450_a * this.field_75645_e;
               this.parentEntity.field_70181_x = delta.field_72448_b * this.field_75645_e;
               this.parentEntity.field_70179_y = delta.field_72449_c * this.field_75645_e;
            }

         }
      }

      private Vec3d getMoveDir(Vec3d targetPos) {
         Vec3d delta = LMath.fastNormalize(targetPos.func_178788_d(this.parentEntity.func_174791_d()));
         Vec3d motion = LMath.fastNormalize(new Vec3d(this.parentEntity.field_70159_w, this.parentEntity.field_70181_x, this.parentEntity.field_70179_y));
         Rotations rotations = LMath.lerp(LMath.toPitchYaw(motion), LMath.toPitchYaw(delta), (double)(1.0F / (float)this.turnTick));
         if (--this.turnTick <= 0) {
            this.turnTick = 20;
         }

         return LMath.toLookVec(rotations.func_179415_b(), rotations.func_179416_c());
      }
   }

   private static enum Attack {
      CHARGE,
      TRACER;

      private static Attack cycle(Attack attack) {
         return values()[(attack.ordinal() + 1) % values().length];
      }
   }
}
