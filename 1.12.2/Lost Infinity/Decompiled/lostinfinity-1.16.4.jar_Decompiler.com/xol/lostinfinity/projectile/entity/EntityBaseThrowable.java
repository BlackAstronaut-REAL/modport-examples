package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityBaseThrowable extends EntityThrowable implements IMaxAttack {
   private EntityLivingBase secondarThrower;

   public EntityBaseThrowable(World worldIn) {
      super(worldIn);
   }

   public EntityBaseThrowable(World worldIn, EntityLivingBase entityIn) {
      super(worldIn, entityIn);
   }

   public EntityBaseThrowable(World worldIn, double x, double y, double z) {
      super(worldIn, x, y, z);
   }

   public EntityBaseThrowable(World par1World, EntityLivingBase thrower, double par2, double par4, double par6, float speedMulti) {
      super(par1World, par2, par4, par6);
      this.func_70105_a(0.75F, 0.75F);
      this.setThrower(thrower);
      this.calculateTrajectory(thrower, par2, par4, par6, speedMulti);
   }

   public void setThrower(EntityLivingBase throwset) {
      this.field_70192_c = throwset;
   }

   public void setSecondaryThrower(EntityLivingBase entity) {
      this.secondarThrower = entity;
   }

   public EntityLivingBase getSecondaryThrower() {
      return this.secondarThrower;
   }

   protected void calculateTrajectory(EntityLivingBase shooter, double accelX, double accelY, double accelZ, float speedMulti) {
      this.func_70012_b(shooter.field_70165_t, shooter.field_70163_u, shooter.field_70161_v, shooter.field_70177_z, shooter.field_70125_A);
      this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
      this.field_70159_w = (double)0.0F;
      this.field_70181_x = (double)0.0F;
      this.field_70179_y = (double)0.0F;
      accelX += this.field_70146_Z.nextGaussian() * 0.4;
      accelY += this.field_70146_Z.nextGaussian() * 0.4;
      accelZ += this.field_70146_Z.nextGaussian() * 0.4;
      double d0 = (double)MathHelper.func_76133_a(accelX * accelX + accelY * accelY + accelZ * accelZ);
      this.field_70159_w = (double)speedMulti * accelX / d0 * 0.1;
      this.field_70181_x = (double)speedMulti * accelY / d0 * 0.1;
      this.field_70179_y = (double)speedMulti * accelZ / d0 * 0.1;
      this.field_70133_I = true;
   }

   protected void func_70184_a(RayTraceResult result) {
      this.func_70106_y();
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70173_aa == 300 && this.willDespawn()) {
         this.func_70106_y();
      }

   }

   protected boolean willDespawn() {
      return true;
   }

   public void calculateVelocity(double x, double y, double z) {
      this.field_70159_w = x;
      this.field_70181_x = y;
      this.field_70179_y = z;
      if (this.field_70127_C == 0.0F && this.field_70126_B == 0.0F) {
         float f = MathHelper.func_76133_a(x * x + z * z);
         this.field_70177_z = (float)(MathHelper.func_181159_b(x, z) * (180D / Math.PI));
         this.field_70125_A = (float)(MathHelper.func_181159_b(y, (double)f) * (180D / Math.PI));
         this.field_70126_B = this.field_70177_z;
         this.field_70127_C = this.field_70125_A;
      }

   }

   public void shootNoVel(Entity entityThrower, float rotationPitchIn, float rotationYawIn, float pitchOffset, float velocity, float inaccuracy) {
      float f = -MathHelper.func_76126_a(rotationYawIn * ((float)Math.PI / 180F)) * MathHelper.func_76134_b(rotationPitchIn * ((float)Math.PI / 180F));
      float f1 = -MathHelper.func_76126_a((rotationPitchIn + pitchOffset) * ((float)Math.PI / 180F));
      float f2 = MathHelper.func_76134_b(rotationYawIn * ((float)Math.PI / 180F)) * MathHelper.func_76134_b(rotationPitchIn * ((float)Math.PI / 180F));
      this.func_70186_c((double)f, (double)f1, (double)f2, velocity, inaccuracy);
   }

   protected double getROD(int multi) {
      return ((double)-0.5F + this.field_70146_Z.nextDouble()) * (double)multi;
   }
}
