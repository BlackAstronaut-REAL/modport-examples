package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class EntityDebtCollectorEffect extends Entity implements IMaxAttack {
   private boolean playedExecuteSound = false;
   private boolean didKill = false;
   private static final DataParameter<Float> TARGET_X;
   private static final DataParameter<Float> TARGET_Y;
   private static final DataParameter<Float> TARGET_Z;
   private static final DataParameter<Float> TARGET_LOOK_X;
   private static final DataParameter<Float> TARGET_LOOK_Y;
   private static final DataParameter<Float> TARGET_LOOK_Z;
   private static final DataParameter<Float> TARGET_HEIGHT;
   private EntityPlayer creator = null;
   private EntityLivingBase target = null;
   private float rotation = 0.0F;
   private float alpha = 1.0F;
   private float rotationIncreaser = 0.025F;

   public EntityDebtCollectorEffect(World worldIn) {
      super(worldIn);
   }

   public Vec3d getTargetPos() {
      double x = (double)(Float)this.field_70180_af.func_187225_a(TARGET_X);
      double y = (double)(Float)this.field_70180_af.func_187225_a(TARGET_Y);
      double z = (double)(Float)this.field_70180_af.func_187225_a(TARGET_Z);
      return new Vec3d(x, y, z);
   }

   public Vec3d getTargetVec() {
      double x = (double)(Float)this.field_70180_af.func_187225_a(TARGET_LOOK_X);
      double y = (double)(Float)this.field_70180_af.func_187225_a(TARGET_LOOK_Y);
      double z = (double)(Float)this.field_70180_af.func_187225_a(TARGET_LOOK_Z);
      return new Vec3d(x, y, z);
   }

   public void setTargetVec(Vec3d vec) {
      this.field_70180_af.func_187227_b(TARGET_LOOK_X, (float)vec.field_72450_a);
      this.field_70180_af.func_187227_b(TARGET_LOOK_Y, (float)vec.field_72448_b);
      this.field_70180_af.func_187227_b(TARGET_LOOK_Z, (float)vec.field_72449_c);
   }

   public void setTargetPos(Vec3d vec) {
      this.field_70180_af.func_187227_b(TARGET_X, (float)vec.field_72450_a);
      this.field_70180_af.func_187227_b(TARGET_Y, (float)vec.field_72448_b);
      this.field_70180_af.func_187227_b(TARGET_Z, (float)vec.field_72449_c);
   }

   public void setTargetHeight(double height) {
      this.field_70180_af.func_187227_b(TARGET_HEIGHT, (float)height);
   }

   public double getTargetHeight() {
      return (double)(Float)this.field_70180_af.func_187225_a(TARGET_HEIGHT);
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (!this.field_70170_p.field_72995_K) {
         if ((this.creator == null || this.target == null) && this.field_70173_aa > 2) {
            this.func_70106_y();
         } else {
            if (this.target != null) {
               this.setTargetPos(this.target.func_174791_d());
               this.setTargetVec(this.target.func_70040_Z());
               this.setTargetHeight((double)this.target.field_70131_O);
            }

            if (this.field_70173_aa >= 45) {
               if (!this.playedExecuteSound) {
                  this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.EXECUTE_EFFECT_3, SoundCategory.PLAYERS, 1.5F, 0.9F + 0.2F * this.field_70146_Z.nextFloat());
                  this.playedExecuteSound = true;
               }

               if (this.field_70173_aa >= 50 && !this.didKill) {
                  IMaxAttack.dealTrueDamage(this.creator, this.target, this.target.func_110138_aP() * 2.0F);
                  if (this.target instanceof EntityMultipleLives) {
                     ((EntityMultipleLives)this.target).takeawayNumLives(5);
                  }

                  this.didKill = true;
                  Vec3d vecPos = this.getTargetPos();
                  CustomParticleConfig config1 = new CustomParticleConfig();
                  config1.createInstance().setParticle(ParticleInit.PURPLE_SKULL).setSpread((double)4.0F, (double)1.0F, (double)4.0F).setCount(12).setIgnoreRange(true);
                  IParticleSpawner.spawnParticle(this.field_70170_p, config1, vecPos.field_72450_a, vecPos.field_72448_b + this.getTargetHeight() / (double)2.0F, vecPos.field_72449_c);
               }
            }
         }

         if (this.field_70173_aa >= 140) {
            this.func_70106_y();
         }
      } else {
         this.rotation += this.rotationIncreaser;
         if (this.field_70173_aa > 30) {
            this.rotationIncreaser += 0.015F;
            if ((double)this.rotation >= Math.PI) {
               this.alpha -= 0.07F;
            }
         }
      }

   }

   public void setTarget(EntityLivingBase target) {
      this.target = target;
   }

   public void setCreator(EntityPlayer creator) {
      this.creator = creator;
   }

   protected void func_70037_a(NBTTagCompound compound) {
   }

   protected void func_70014_b(NBTTagCompound compound) {
   }

   protected void func_70088_a() {
      this.field_70180_af.func_187214_a(TARGET_X, 0.0F);
      this.field_70180_af.func_187214_a(TARGET_Y, 0.0F);
      this.field_70180_af.func_187214_a(TARGET_Z, 0.0F);
      this.field_70180_af.func_187214_a(TARGET_LOOK_X, 0.0F);
      this.field_70180_af.func_187214_a(TARGET_LOOK_Y, 0.0F);
      this.field_70180_af.func_187214_a(TARGET_LOOK_Z, 0.0F);
      this.field_70180_af.func_187214_a(TARGET_HEIGHT, 0.0F);
   }

   public float getRotation() {
      return this.rotation;
   }

   public float getAlpha() {
      return this.alpha;
   }

   static {
      TARGET_X = EntityDataManager.func_187226_a(EntityDebtCollectorEffect.class, DataSerializers.field_187193_c);
      TARGET_Y = EntityDataManager.func_187226_a(EntityDebtCollectorEffect.class, DataSerializers.field_187193_c);
      TARGET_Z = EntityDataManager.func_187226_a(EntityDebtCollectorEffect.class, DataSerializers.field_187193_c);
      TARGET_LOOK_X = EntityDataManager.func_187226_a(EntityDebtCollectorEffect.class, DataSerializers.field_187193_c);
      TARGET_LOOK_Y = EntityDataManager.func_187226_a(EntityDebtCollectorEffect.class, DataSerializers.field_187193_c);
      TARGET_LOOK_Z = EntityDataManager.func_187226_a(EntityDebtCollectorEffect.class, DataSerializers.field_187193_c);
      TARGET_HEIGHT = EntityDataManager.func_187226_a(EntityDebtCollectorEffect.class, DataSerializers.field_187193_c);
   }
}
