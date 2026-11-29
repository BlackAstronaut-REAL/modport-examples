package xol.lostinfinity.mob.entity.sea.seaserpent;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.ai.EntityMoveHelper.Action;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.ai.EntityAIFloatAttack;
import xol.lostinfinity.mob.entity.base.EntityFloatingBase;
import xol.lostinfinity.mob.entity.classify.IKnockbackImmunity;
import xol.lostinfinity.mob.entity.classify.ILostMultiPart;
import xol.lostinfinity.mob.entity.sea.EntityFish;
import xol.lostinfinity.mob.entity.sea.EntitySeaCreature;
import xol.lostinfinity.util.data.CustomDamageResult;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;
import xol.lostinfinity.util.math.LMath;

public class EntitySeaSerpentController extends EntityFloatingBase implements ILostMultiPart, IKnockbackImmunity, IMaxAttack {
   private static final DataParameter<Integer> SIZE;
   private static final DataParameter<Integer> ANIMATION_DATA;
   public final EntitySeaSerpentSegment[] segments = new EntitySeaSerpentSegment[7];
   private final SeaSerpentMoveHelper serpentMoveHelper;
   protected int attackCooldown = 0;
   protected int attackGracePeriod = 15;

   public EntitySeaSerpentController(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.0F, 0.0F);
      this.field_70145_X = true;
      this.rawFlySpeed = 0.9F;
      this.serpentMoveHelper = (SeaSerpentMoveHelper)this.field_70765_h;
      EntitySeaSerpentSegment lastSegment = new EntitySeaSerpentHead(this);
      lastSegment.updatePosition();
      lastSegment.setId(0);
      this.segments[0] = lastSegment;

      for(int i = 1; i < this.segments.length - 1; ++i) {
         EntitySeaSerpentSegment segment = new EntitySeaSerpentSegment(this, lastSegment);
         segment.updatePosition();
         lastSegment = segment;
         segment.setId(i);
         this.segments[i] = segment;
      }

      EntitySeaSerpentTail tail = new EntitySeaSerpentTail(this, lastSegment);
      tail.updatePosition();
      tail.setId(this.segments.length - 1);
      this.segments[this.segments.length - 1] = tail;
   }

   @Nullable
   public IEntityLivingData func_180482_a(DifficultyInstance difficulty, @Nullable IEntityLivingData livingdata) {
      this.setSize(2);
      return super.func_180482_a(difficulty, livingdata);
   }

   public void func_184206_a(DataParameter<?> key) {
      if (SIZE.equals(key)) {
         int size = this.getSize();

         for(EntitySeaSerpentSegment segment : this.segments) {
            segment.setSize(size);
         }
      }

      super.func_184206_a(key);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(SIZE, 1);
      this.field_70180_af.func_187214_a(ANIMATION_DATA, 0);
   }

   public void func_70014_b(NBTTagCompound tag) {
      super.func_70014_b(tag);
      tag.func_74768_a("Size", this.getSize());
      tag.func_74768_a("AnimationData", this.getAnimation());
   }

   public void func_70037_a(NBTTagCompound tag) {
      super.func_70037_a(tag);
      this.setSize(tag.func_74762_e("Size"));
      this.setAnimation(tag.func_74762_e("AnimationData"));
   }

   public void setSize(int size) {
      this.field_70180_af.func_187227_b(SIZE, size);

      for(EntitySeaSerpentSegment segment : this.segments) {
         segment.setSize(size);
      }

   }

   public int getSize() {
      return (Integer)this.field_70180_af.func_187225_a(SIZE);
   }

   public void setAnimation(int data) {
      this.field_70180_af.func_187227_b(ANIMATION_DATA, data);
   }

   public int getAnimation() {
      return (Integer)this.field_70180_af.func_187225_a(ANIMATION_DATA);
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.32);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a((double)128.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)5000.0F);
   }

   protected void func_184651_r() {
      super.func_184651_r();
      this.field_70715_bh.func_75776_a(2, new EntityAINearestAttackableTarget(this, EntityFish.class, false));
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         --this.attackCooldown;
         EntityLivingBase target = this.func_70638_az();
         if (target != null) {
            if (target.func_110143_aJ() <= 0.0F) {
               this.setAnimation(0);
            }

            if (this.field_70173_aa % 4 == 0) {
               int phaseData = 0;
               Vec3d selfLoc = this.func_174791_d();
               double distSqr = LMath.getDistanceSquaredToAABB(selfLoc, target.func_174813_aQ());
               if (distSqr <= (double)25.0F) {
                  this.serpentMoveHelper.setCorrectionRate(0.8);
                  this.serpentMoveHelper.setCourseChangeChance(1);
                  if (target.func_110143_aJ() > 0.0F) {
                     phaseData = 1;
                  }
               } else {
                  this.serpentMoveHelper.setCorrectionRate(0.1);
                  this.serpentMoveHelper.setCourseChangeChance(5);
               }

               this.serpentMoveHelper.func_75642_a(target.field_70165_t, target.field_70163_u + (double)(target.field_70131_O / 2.0F), target.field_70161_v, (double)1.0F);
               this.setAnimation(phaseData);
            }
         } else {
            this.setAnimation(0);
            this.serpentMoveHelper.setCorrectionRate(0.1);
            this.serpentMoveHelper.setCourseChangeChance(5);
         }

      }
   }

   protected int numberOfLives() {
      return 20;
   }

   protected ResourceLocation func_184647_J() {
      return LootTableRegistry.ENTITIES_SEASERPENT;
   }

   protected void func_85033_bc() {
      if (this.attackCooldown <= 0) {
         this.attackCooldown = this.attackGracePeriod;
         Set<Entity> targets = new HashSet();

         for(EntitySeaSerpentSegment segment : this.segments) {
            List<Entity> segList = this.field_70170_p.func_175674_a(segment, segment.func_174813_aQ(), (input) -> {
               if (input != this && !targets.contains(input) && EntitySelectors.func_188442_a(segment).apply(input)) {
                  return !(input instanceof EntitySeaSerpentSegment) && !(input instanceof EntitySeaSerpentController);
               } else {
                  return false;
               }
            });
            targets.addAll(segList);
         }

         if (!targets.isEmpty()) {
            for(Entity entity : targets) {
               this.func_82167_n(entity);
            }

         }
      }
   }

   @Nullable
   protected EntityAIFloatAttack createShootAI() {
      return null;
   }

   protected void func_82167_n(Entity entityIn) {
      this.func_70652_k(entityIn);
   }

   protected EntityMoveHelper createMoveHelper() {
      return new SeaSerpentMoveHelper(this);
   }

   public void func_70106_y() {
      super.func_70106_y();

      for(EntitySeaSerpentSegment segment : this.segments) {
         this.field_70170_p.func_72973_f(segment);
      }

   }

   @Nullable
   public Entity[] func_70021_al() {
      return this.segments;
   }

   public void func_70071_h_() {
      super.func_70071_h_();

      for(EntitySeaSerpentSegment segment : this.segments) {
         this.field_70170_p.func_72866_a(segment, true);
         segment.updatePosition();
      }

   }

   public boolean func_70072_I() {
      return false;
   }

   public boolean func_180799_ab() {
      return false;
   }

   @Nullable
   protected SoundEvent func_184639_G() {
      return SoundInit.LEVIATHAN_AMBIENT;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.LEVIATHAN_HURT;
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.LEVIATHAN_DEATH;
   }

   protected float func_70599_aP() {
      return 2.0F;
   }

   public boolean func_70652_k(Entity entityIn) {
      super.func_70652_k(entityIn);
      if (!(entityIn instanceof EntityLivingBase)) {
         return false;
      } else if (entityIn instanceof EntityPlayer && ((EntityPlayer)entityIn).func_184812_l_()) {
         return false;
      } else {
         EntityLivingBase target = (EntityLivingBase)entityIn;
         if (target instanceof EntitySeaCreature) {
            EntitySeaCreature seaCreature = (EntitySeaCreature)target;
            seaCreature.takeawayNumLives(seaCreature.remainingLives() + 1);
         } else {
            IMaxAttack.dealMaxHealth(this, target, 1, Collections.singletonList("Aquatic"));
         }

         return true;
      }
   }

   protected boolean func_70692_ba() {
      return false;
   }

   public World func_82194_d() {
      return this.field_70170_p;
   }

   public boolean attackEntityFromPart(EntityLivingBase part, DamageSource source, float damage) {
      return this.func_70097_a(source, damage);
   }

   public float getKnockbackResistance(CustomDamageResult damageResult) {
      return 1.0F;
   }

   public boolean func_70601_bi() {
      return super.func_70601_bi() && this.nothingInRadius(35);
   }

   static {
      SIZE = EntityDataManager.func_187226_a(EntitySeaSerpentController.class, DataSerializers.field_187192_b);
      ANIMATION_DATA = EntityDataManager.func_187226_a(EntitySeaSerpentController.class, DataSerializers.field_187192_b);
   }

   private static class SeaSerpentMoveHelper extends EntityMoveHelper {
      private final EntitySeaSerpentController parentEntity;
      private int courseChangeCooldown;
      private int courseChangeChance = 5;
      private double correctionRate = 0.1;

      public SeaSerpentMoveHelper(EntitySeaSerpentController leviathan) {
         super(leviathan);
         this.parentEntity = leviathan;
      }

      public void func_75642_a(double x, double y, double z, double speedIn) {
         y = this.parentEntity.func_70638_az() == null ? MathHelper.func_151237_a(y, (double)30.0F, (double)220.0F) : y;
         super.func_75642_a(x, y, z, speedIn);
      }

      public void func_75641_c() {
         if (this.field_188491_h == Action.MOVE_TO) {
            double dX = this.field_75646_b - this.parentEntity.field_70165_t;
            double dY = this.field_75647_c - this.parentEntity.field_70163_u;
            double dZ = this.field_75644_d - this.parentEntity.field_70161_v;
            double invMag = MathHelper.func_181161_i(dX * dX + dY * dY + dZ * dZ);
            if (this.courseChangeCooldown-- <= 0) {
               this.courseChangeCooldown += this.parentEntity.func_70681_au().nextInt(this.courseChangeChance) + 2;
               EntitySeaSerpentController var10000 = this.parentEntity;
               var10000.field_70159_w *= (double)1.0F - this.correctionRate;
               var10000 = this.parentEntity;
               var10000.field_70181_x *= (double)1.0F - this.correctionRate;
               var10000 = this.parentEntity;
               var10000.field_70179_y *= (double)1.0F - this.correctionRate;
               var10000 = this.parentEntity;
               var10000.field_70159_w += dX * invMag * this.correctionRate;
               var10000 = this.parentEntity;
               var10000.field_70181_x += dY * invMag * this.correctionRate;
               var10000 = this.parentEntity;
               var10000.field_70179_y += dZ * invMag * this.correctionRate;
            }
         }

      }

      public void setCourseChangeChance(int chance) {
         this.courseChangeChance = chance;
      }

      public void setCorrectionRate(double rate) {
         this.correctionRate = rate;
      }
   }
}
