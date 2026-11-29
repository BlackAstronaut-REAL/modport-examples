package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityFractureBomb extends EntityBaseThrowable {
   public EntityFractureBomb(World par1World) {
      super(par1World);
   }

   public EntityFractureBomb(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
   }

   public EntityFractureBomb(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (this.func_85052_h() != null) {
            if (result.field_72308_g != null) {
               if (result.field_72308_g instanceof EntityLivingBase) {
                  IMaxAttack.dealMaxHealth(this.func_85052_h(), (EntityLivingBase)result.field_72308_g, 4);
               }
            } else {
               double x0 = this.field_70165_t;
               double y0 = this.field_70163_u + (double)0.5F;
               double z0 = this.field_70161_v;
               double radius = (double)5.0F;

               for(float angle = 0.0F; (double)angle <= (Math.PI * 2D); angle = (float)((double)angle + (Math.PI / 8D))) {
                  EntityGenericBomb shot = new EntityGenericBomb(this.field_70170_p);
                  shot.func_70107_b(x0, y0, z0);
                  double velocity_x = (double)0.06F * radius * Math.cos((double)angle);
                  double velocity_z = (double)0.06F * radius * Math.sin((double)angle);
                  shot.setThrower(this.func_85052_h());
                  shot.calculateVelocity(velocity_x, (double)0.8F, velocity_z);
                  this.field_70170_p.func_72838_d(shot);
               }

               this.func_184185_a(SoundInit.GENERIC_WEAPON_6, 1.0F, 1.0F);
            }
         }

         this.func_70106_y();
      }

   }

   @SideOnly(Side.CLIENT)
   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70170_p.field_72995_K) {
         for(int k = 0; k < 2; ++k) {
            this.field_70170_p.func_175688_a(ParticleInit.CRESCENT_MOON, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70146_Z.nextDouble(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
         }
      }

   }

   protected float func_70185_h() {
      return 0.05F;
   }
}
