package xol.lostinfinity.projectile.entity;

import java.util.ArrayList;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.item.basics.ItemChanneling;
import xol.lostinfinity.mob.entity.base.EntityImmaterial;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.math.LMath;

public class EntityLaserGunBeam extends Entity implements IMaxAttack {
   private EntityPlayer owner = null;
   private static final DataParameter<Float> TARGET_X;
   private static final DataParameter<Float> TARGET_Y;
   private static final DataParameter<Float> TARGET_Z;
   private static final DataParameter<ItemStack> STACK;
   private static final DataParameter<Boolean> CHARGING;
   private static final int duration = 40;
   private final double dist = (double)90.0F;
   public int counter;
   private boolean wasCharging = false;

   public EntityLaserGunBeam(World worldIn) {
      super(worldIn);
   }

   public ItemStack getStack() {
      return (ItemStack)this.field_70180_af.func_187225_a(STACK);
   }

   public void setStack(ItemStack stack) {
      this.field_70180_af.func_187227_b(STACK, stack);
   }

   protected void func_70088_a() {
      this.field_70180_af.func_187214_a(TARGET_X, 0.0F);
      this.field_70180_af.func_187214_a(TARGET_Y, 0.0F);
      this.field_70180_af.func_187214_a(TARGET_Z, 0.0F);
      this.field_70180_af.func_187214_a(STACK, ItemStack.field_190927_a);
      this.field_70180_af.func_187214_a(CHARGING, false);
   }

   public Vec3d getTargetPos() {
      double x = (double)(Float)this.field_70180_af.func_187225_a(TARGET_X);
      double y = (double)(Float)this.field_70180_af.func_187225_a(TARGET_Y);
      double z = (double)(Float)this.field_70180_af.func_187225_a(TARGET_Z);
      return new Vec3d(x, y, z);
   }

   public void setTargetPos(Vec3d pos) {
      float xpos = (float)pos.field_72450_a;
      float ypos = (float)pos.field_72448_b;
      float zpos = (float)pos.field_72449_c;
      this.field_70180_af.func_187227_b(TARGET_X, xpos);
      this.field_70180_af.func_187227_b(TARGET_Y, ypos);
      this.field_70180_af.func_187227_b(TARGET_Z, zpos);
   }

   public EntityPlayer getOwner() {
      return this.owner;
   }

   public void setOwner(EntityPlayer owner) {
      this.owner = owner;
   }

   public void func_70030_z() {
      super.func_70030_z();
      ItemStack stack = this.getStack();
      if (stack.func_77973_b() == ItemInit.laserGun) {
         if (!this.field_70170_p.field_72995_K) {
            if (this.owner == null || this.owner.func_184614_ca().func_77973_b() != ItemInit.laserGun) {
               this.func_70106_y();
               return;
            }

            this.updatePosition();
            boolean charging = ItemChanneling.isChanneling(this.owner, stack);
            this.setCharging(charging);
            if (charging) {
               if (this.counter < 34) {
                  ++this.counter;
               }
            } else {
               if (this.counter < 34) {
                  this.func_70106_y();
                  return;
               }

               ++this.counter;
               if (this.counter == 36) {
                  this.damageTarget();
               }
            }

            if (this.counter >= 40) {
               this.func_70106_y();
            }
         } else {
            boolean charging = (Boolean)this.field_70180_af.func_187225_a(CHARGING);
            if (charging) {
               if (this.counter < 34) {
                  ++this.counter;
               }
            } else {
               ++this.counter;
            }

            this.spawnParticles();
         }

      }
   }

   private void damageTarget() {
      Vec3d dir = this.getTargetPos().func_178788_d(this.func_174791_d()).func_72432_b();
      ArrayList<EntityLivingBase> hitEntities = new ArrayList();

      for(double i = (double)0.0F; i <= (double)90.0F; i += 0.4) {
         Vec3d pos = this.func_174791_d().func_72441_c(dir.field_72450_a * i, dir.field_72448_b * i, dir.field_72449_c * i);
         double radius = 1.8;
         AxisAlignedBB checkBox = new AxisAlignedBB(pos.field_72450_a - radius, pos.field_72448_b - radius, pos.field_72449_c - radius, pos.field_72450_a + radius, pos.field_72448_b + radius, pos.field_72449_c + radius);

         for(EntityLivingBase entity : this.field_70170_p.func_72872_a(EntityLivingBase.class, checkBox)) {
            if (!(entity instanceof EntityImmaterial) && !entity.func_110124_au().equals(this.owner.func_110124_au()) && !hitEntities.contains(entity)) {
               if (!IMaxAttack.dealTrueDamage(this.owner, entity, entity.func_110138_aP() * 0.5F).wasTargetKilled() && entity instanceof EntityMultipleLives) {
                  EntityMultipleLives multiLifer = (EntityMultipleLives)entity;
                  int lives = multiLifer.remainingLives();
                  if (lives >= 2) {
                     multiLifer.takeawayNumLives(MathHelper.func_76141_d((float)Math.min(lives / 2, 10)));
                  }
               }

               hitEntities.add(entity);
            }
         }
      }

      this.field_70170_p.func_184133_a((EntityPlayer)null, this.owner.func_180425_c(), SoundInit.LASER_WEAPON_9, SoundCategory.MASTER, 1.0F, 1.0F);
   }

   private void updatePosition() {
      if (this.owner != null) {
         if (this.counter % 5 == 0 && this.counter < 36) {
            this.field_70170_p.func_184133_a((EntityPlayer)null, this.owner.func_180425_c(), SoundInit.LASER_WEAPON_8, SoundCategory.MASTER, 1.0F, 0.7F + (float)this.counter / 10.0F);
         }

         Vec3d dir = this.owner.func_70040_Z();
         Vec3d offset = dir.func_178785_b(((float)Math.PI / 2F));
         this.func_70634_a(this.owner.field_70165_t - offset.field_72450_a / (double)2.0F, this.owner.field_70163_u + (double)this.owner.field_70131_O / 1.8, this.owner.field_70161_v - offset.field_72449_c / (double)2.0F);
         Vec3d targetPos = dir.func_186678_a((double)90.0F).func_178787_e(this.owner.func_174791_d());
         this.setTargetPos(targetPos);
      }
   }

   private void spawnParticles() {
      if (this.counter < 40) {
         Vec3d dir = LMath.fastNormalize(this.getTargetPos().func_178788_d(this.func_174791_d()));

         for(double i = (double)0.0F; i <= (double)90.0F; ++i) {
            if (this.field_70146_Z.nextInt(4) == 0) {
               Vec3d pos = this.func_174791_d().func_178787_e(dir.func_186678_a(i));
               this.field_70170_p.func_175688_a(this.counter < 35 ? ParticleInit.FLAME_SMALL : ParticleInit.SPECTRAL, pos.field_72450_a, pos.field_72448_b + 0.4, pos.field_72449_c, (this.field_70146_Z.nextDouble() - (double)0.5F) * 0.2, (this.field_70146_Z.nextDouble() - (double)0.5F) * 0.2, (this.field_70146_Z.nextDouble() - (double)0.5F) * 0.2, new int[0]);
            }
         }

      }
   }

   public double getDist() {
      return (double)90.0F;
   }

   protected void func_70037_a(NBTTagCompound compound) {
   }

   protected void func_70014_b(NBTTagCompound compound) {
   }

   private void setCharging(boolean charging) {
      if (this.wasCharging != charging) {
         this.wasCharging = charging;
         this.field_70180_af.func_187227_b(CHARGING, this.wasCharging);
      }
   }

   static {
      TARGET_X = EntityDataManager.func_187226_a(EntityLaserGunBeam.class, DataSerializers.field_187193_c);
      TARGET_Y = EntityDataManager.func_187226_a(EntityLaserGunBeam.class, DataSerializers.field_187193_c);
      TARGET_Z = EntityDataManager.func_187226_a(EntityLaserGunBeam.class, DataSerializers.field_187193_c);
      STACK = EntityDataManager.func_187226_a(EntityLaserGunBeam.class, DataSerializers.field_187196_f);
      CHARGING = EntityDataManager.func_187226_a(EntityLaserGunBeam.class, DataSerializers.field_187198_h);
   }
}
