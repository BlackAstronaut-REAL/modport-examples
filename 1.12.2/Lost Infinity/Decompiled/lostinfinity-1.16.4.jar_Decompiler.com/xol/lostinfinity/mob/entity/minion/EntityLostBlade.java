package xol.lostinfinity.mob.entity.minion;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.item.weapon.ItemLostBladesOfInfinity;
import xol.lostinfinity.mob.entity.base.EntityImmaterial;
import xol.lostinfinity.util.data.CustomDamageResult;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;
import xol.lostinfinity.util.math.LMath;

public class EntityLostBlade extends EntityMinion {
   private static final DataParameter<Integer> POSE;
   private static final double VELOCITY = (double)2.0F;
   private static final double ATTACK_COOLDOWN = (double)400.0F;
   private final Map<Entity, Long> attackCooldown = new ConcurrentHashMap();
   private EntityLivingBase target;

   public EntityLostBlade(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.5F, 0.5F);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(POSE, -1);
   }

   public void setTarget(EntityLivingBase livingBase) {
      this.target = livingBase;
   }

   public void setPose(int pose) {
      this.field_70180_af.func_187227_b(POSE, pose);
      this.setLocation();
   }

   public int getPose() {
      return (Integer)this.field_70180_af.func_187225_a(POSE);
   }

   public void livingUpdate() {
      EntityPlayer owner = this.getOwner();
      if (owner != null && !owner.field_70128_L) {
         if (!this.field_70170_p.field_72995_K) {
            ItemLostBladesOfInfinity.BladeMode bladeMode = this.getMode(this.trackedItemStack);
            if (bladeMode == ItemLostBladesOfInfinity.BladeMode.STANDBY) {
               this.setActive(false);
               this.target = null;
               this.setLocation();
               return;
            }

            if (this.target != null) {
               if (!this.target.field_70128_L && !(this.target.func_110143_aJ() <= 0.0F)) {
                  double dist = this.target.func_174791_d().func_178788_d(owner.func_174791_d()).func_189985_c();
                  if (dist > (double)1000.0F) {
                     this.target = null;
                  }
               } else {
                  this.target = null;
               }
            }

            int randomTick = this.field_70173_aa + this.getPose();
            if (randomTick % 20 == 0) {
               switch (bladeMode) {
                  case GENOCIDE:
                     this.findClosestTarget();
                     break;
                  case TARGET:
                     this.target = owner.func_110144_aD();
               }
            }

            if (randomTick % 6 == 0) {
               if (this.target != null) {
                  Vec3d targetVec = new Vec3d(this.target.field_70165_t, this.target.field_70163_u + (double)(this.target.field_70131_O * this.field_70146_Z.nextFloat()), this.target.field_70161_v);
                  Vec3d motion = LMath.fastNormalize(targetVec.func_178788_d(this.func_174791_d())).func_186678_a((double)2.0F);
                  this.field_70159_w = motion.field_72450_a;
                  this.field_70181_x = motion.field_72448_b;
                  this.field_70179_y = motion.field_72449_c;
                  this.field_70133_I = true;
                  this.setActive(true);
               } else {
                  this.setActive(false);
               }
            } else if (randomTick % 6 == 3 && this.target != null) {
               Vec3d motion = LMath.fastNormalize(new Vec3d(this.field_70159_w + this.getRandomDouble((double)3.0F), this.field_70181_x, this.field_70179_y + this.getRandomDouble((double)3.0F))).func_186678_a((double)2.0F);
               this.field_70159_w = motion.field_72450_a;
               this.field_70181_x = motion.field_72448_b;
               this.field_70179_y = motion.field_72449_c;
               this.field_70133_I = true;
            }
         } else if (this.isActive()) {
            for(int i = 0; i < 4; ++i) {
               this.field_70170_p.func_175682_a(this.field_70146_Z.nextBoolean() ? ParticleInit.GENERIC_DOT_ORANGE : ParticleInit.GENERIC_DOT_WHITE, true, MathHelper.func_151238_b(this.field_70169_q, this.field_70165_t, (double)((float)i / 4.0F)), MathHelper.func_151238_b(this.field_70167_r, this.field_70163_u, (double)((float)i / 4.0F)), MathHelper.func_151238_b(this.field_70166_s, this.field_70161_v, (double)((float)i / 4.0F)), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
            }
         }

         if (!this.isActive()) {
            this.setLocation();
         } else {
            this.field_70126_B = 0.0F;
            this.field_70177_z = 0.0F;
            this.field_70759_as = 0.0F;
            this.field_70761_aq = 0.0F;
         }

      } else {
         this.func_70106_y();
      }
   }

   protected void func_82167_n(Entity entityIn) {
      if (!this.field_70170_p.field_72995_K && this.isActive()) {
         if (entityIn instanceof EntityLivingBase && !(entityIn instanceof EntityImmaterial) && entityIn != this.getOwner()) {
            Long time = (Long)this.attackCooldown.get(entityIn);
            if (time == null || (double)(System.currentTimeMillis() - time) >= (double)400.0F) {
               double dX = entityIn.field_70159_w;
               double dY = entityIn.field_70181_x;
               double dZ = entityIn.field_70179_y;
               CustomDamageResult damageResult = IMaxAttack.dealMaxHealth(this.getOwner(), (EntityLivingBase)entityIn, 5, Arrays.asList("Aquatic"));
               if (damageResult.didSuccessfulHit() && damageResult.targetHealthChanged()) {
                  entityIn.field_70159_w = dX;
                  entityIn.field_70181_x = dY;
                  entityIn.field_70179_y = dZ;
               }

               this.attackCooldown.put(entityIn, System.currentTimeMillis());
               CustomParticleConfig config = new CustomParticleConfig();
               config.createInstance().setParticle(EnumParticleTypes.SWEEP_ATTACK).setCount(2).setSpread((double)(entityIn.field_70130_N / 2.0F), (double)(entityIn.field_70131_O / 2.0F), (double)(entityIn.field_70130_N / 2.0F)).setIgnoreRange(true);
               IParticleSpawner.spawnParticle(this.field_70170_p, config, entityIn.field_70165_t, entityIn.field_70163_u + (double)(entityIn.field_70131_O / 2.0F), entityIn.field_70161_v);
               if (this.field_70146_Z.nextInt(6) == 0) {
                  this.field_70170_p.func_184148_a((EntityPlayer)null, this.field_70165_t, this.field_70163_u, this.field_70161_v, SoundInit.GENERIC_SLICE, SoundCategory.NEUTRAL, 1.0F, 1.5F + this.field_70146_Z.nextFloat());
               }
            }
         }

      }
   }

   protected void func_70665_d(DamageSource damageSrc, float damageAmount) {
      super.func_70665_d(damageSrc, damageAmount);
   }

   protected void setLocation() {
      Vec3d pos;
      float yaw;
      switch (this.getPose()) {
         case 0:
            pos = new Vec3d((double)0.25F, (double)1.0F, (double)-0.5F);
            yaw = this.owner.field_70761_aq + 10.0F;
            break;
         case 1:
            pos = new Vec3d((double)0.5F, 1.1, -0.55);
            yaw = this.owner.field_70761_aq + 20.0F;
            break;
         case 2:
            pos = new Vec3d((double)0.75F, 1.2, -0.6);
            yaw = this.owner.field_70761_aq + 30.0F;
            break;
         case 3:
            pos = new Vec3d((double)-0.25F, (double)1.0F, (double)-0.5F);
            yaw = this.owner.field_70761_aq - 10.0F;
            break;
         case 4:
            pos = new Vec3d((double)-0.5F, 1.1, -0.55);
            yaw = this.owner.field_70761_aq - 20.0F;
            break;
         case 5:
            pos = new Vec3d((double)-0.75F, 1.2, -0.6);
            yaw = this.owner.field_70761_aq - 30.0F;
            break;
         default:
            return;
      }

      pos = pos.func_178785_b(-yaw * ((float)Math.PI / 180F));
      this.func_70080_a(this.owner.field_70165_t + pos.field_72450_a, this.owner.field_70163_u + pos.field_72448_b, this.owner.field_70161_v + pos.field_72449_c, yaw, 0.0F);
      this.field_70759_as = yaw;
      this.field_70761_aq = yaw;
   }

   private ItemLostBladesOfInfinity.BladeMode getMode(ItemStack stack) {
      if (!stack.func_77942_o()) {
         stack.func_77982_d(new NBTTagCompound());
         return ItemLostBladesOfInfinity.BladeMode.STANDBY;
      } else {
         return ItemLostBladesOfInfinity.BladeMode.values()[stack.func_77978_p().func_74762_e("blade_mode")];
      }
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

   static {
      POSE = EntityDataManager.func_187226_a(EntityLostBlade.class, DataSerializers.field_187192_b);
   }
}
