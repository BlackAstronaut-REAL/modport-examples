package xol.lostinfinity.projectile.entity;

import java.util.Arrays;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityAvengerLightning extends Entity implements IMaxAttack {
   private static final DataParameter<Float> TARGET_X;
   private static final DataParameter<Float> TARGET_Y;
   private static final DataParameter<Float> TARGET_Z;
   private static final DataParameter<Float> ORIGIN_X;
   private static final DataParameter<Float> ORIGIN_Y;
   private static final DataParameter<Float> ORIGIN_Z;
   private static final DataParameter<Float> ORIGIN_HEIGHT;
   private static final DataParameter<Float> TARGET_HEIGHT;
   private EntityLivingBase origin;
   private EntityLivingBase target;

   public Vec3d getTargetPos() {
      double x = (double)(Float)this.field_70180_af.func_187225_a(TARGET_X);
      double y = (double)(Float)this.field_70180_af.func_187225_a(TARGET_Y);
      double z = (double)(Float)this.field_70180_af.func_187225_a(TARGET_Z);
      return new Vec3d(x, y, z);
   }

   public double getOriginHeight() {
      return (double)(Float)this.field_70180_af.func_187225_a(ORIGIN_HEIGHT);
   }

   public double getTargetHeight() {
      return (double)(Float)this.field_70180_af.func_187225_a(TARGET_HEIGHT);
   }

   public void setOriginHeight(double height) {
      this.field_70180_af.func_187227_b(ORIGIN_HEIGHT, (float)height);
   }

   public void setTargetHeight(double height) {
      this.field_70180_af.func_187227_b(TARGET_HEIGHT, (float)height);
   }

   public void setTargetPos(Vec3d pos) {
      float xPos = (float)pos.field_72450_a;
      float yPos = (float)pos.field_72448_b;
      float zPos = (float)pos.field_72449_c;
      this.field_70180_af.func_187227_b(TARGET_X, xPos);
      this.field_70180_af.func_187227_b(TARGET_Y, yPos);
      this.field_70180_af.func_187227_b(TARGET_Z, zPos);
   }

   public Vec3d getOriginPos() {
      double x = (double)(Float)this.field_70180_af.func_187225_a(ORIGIN_X);
      double y = (double)(Float)this.field_70180_af.func_187225_a(ORIGIN_Y);
      double z = (double)(Float)this.field_70180_af.func_187225_a(ORIGIN_Z);
      return new Vec3d(x, y, z);
   }

   public void setOriginPos(Vec3d pos) {
      float xPos = (float)pos.field_72450_a;
      float yPos = (float)pos.field_72448_b;
      float zPos = (float)pos.field_72449_c;
      this.field_70180_af.func_187227_b(ORIGIN_X, xPos);
      this.field_70180_af.func_187227_b(ORIGIN_Y, yPos);
      this.field_70180_af.func_187227_b(ORIGIN_Z, zPos);
   }

   public void setOrigin(EntityLivingBase origin) {
      this.origin = origin;
   }

   public void setTarget(EntityLivingBase target) {
      this.target = target;
   }

   public Entity getOrigin() {
      return this.origin;
   }

   public Entity getTarget() {
      return this.target;
   }

   public EntityAvengerLightning(World worldIn) {
      super(worldIn);
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (!this.field_70170_p.field_72995_K) {
         EntityLivingBase originEntity = this.origin;
         EntityLivingBase targetEntity = this.target;
         if (originEntity != null && targetEntity != null) {
            this.setOriginPos(new Vec3d(originEntity.field_70165_t, originEntity.field_70163_u, originEntity.field_70161_v));
            this.setTargetPos(new Vec3d(targetEntity.field_70165_t, targetEntity.field_70163_u, targetEntity.field_70161_v));
            this.setOriginHeight((double)originEntity.field_70131_O);
            this.setTargetHeight((double)targetEntity.field_70131_O);
            if (this.field_70173_aa == 7) {
               IMaxAttack.dealTrueDamage(this, targetEntity, targetEntity.func_110138_aP() * 0.5F, Arrays.asList("Aquatic"));
            }
         }

         if (this.field_70173_aa == 10) {
            this.func_70106_y();
         }
      }

   }

   protected void func_70037_a(NBTTagCompound compound) {
   }

   protected void func_70014_b(NBTTagCompound compound) {
   }

   protected void func_70088_a() {
      this.field_70180_af.func_187214_a(ORIGIN_HEIGHT, 0.0F);
      this.field_70180_af.func_187214_a(TARGET_HEIGHT, 0.0F);
      this.field_70180_af.func_187214_a(TARGET_X, 0.0F);
      this.field_70180_af.func_187214_a(TARGET_Y, 0.0F);
      this.field_70180_af.func_187214_a(TARGET_Z, 0.0F);
      this.field_70180_af.func_187214_a(ORIGIN_X, 0.0F);
      this.field_70180_af.func_187214_a(ORIGIN_Y, 0.0F);
      this.field_70180_af.func_187214_a(ORIGIN_Z, 0.0F);
   }

   static {
      TARGET_X = EntityDataManager.func_187226_a(EntityAvengerLightning.class, DataSerializers.field_187193_c);
      TARGET_Y = EntityDataManager.func_187226_a(EntityAvengerLightning.class, DataSerializers.field_187193_c);
      TARGET_Z = EntityDataManager.func_187226_a(EntityAvengerLightning.class, DataSerializers.field_187193_c);
      ORIGIN_X = EntityDataManager.func_187226_a(EntityAvengerLightning.class, DataSerializers.field_187193_c);
      ORIGIN_Y = EntityDataManager.func_187226_a(EntityAvengerLightning.class, DataSerializers.field_187193_c);
      ORIGIN_Z = EntityDataManager.func_187226_a(EntityAvengerLightning.class, DataSerializers.field_187193_c);
      ORIGIN_HEIGHT = EntityDataManager.func_187226_a(EntityAvengerLightning.class, DataSerializers.field_187193_c);
      TARGET_HEIGHT = EntityDataManager.func_187226_a(EntityAvengerLightning.class, DataSerializers.field_187193_c);
   }
}
