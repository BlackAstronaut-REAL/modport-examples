package xol.lostinfinity.projectile.entity;

import java.util.Arrays;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityWormholeShot extends EntityBaseThrowable {
   public EntityWormholeShot(World par1World) {
      super(par1World);
      this.func_70105_a(0.7F, 0.7F);
   }

   public EntityWormholeShot(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
   }

   public EntityWormholeShot(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (result.field_72308_g != null && this.func_85052_h() != null && result.field_72308_g != this.func_85052_h() && result.field_72308_g instanceof EntityLivingBase) {
            if (((EntityLivingBase)result.field_72308_g).func_110143_aJ() <= ((EntityLivingBase)result.field_72308_g).func_110138_aP() * 0.25F) {
               IMaxAttack.dealTrueDamage(this, (EntityLivingBase)result.field_72308_g, ((EntityLivingBase)result.field_72308_g).func_110138_aP() * 0.5F, Arrays.asList("Darkborn"));
            } else {
               IMaxAttack.dealMaxHealth(this, (EntityLivingBase)result.field_72308_g, 2, Arrays.asList("Darkborn"));
            }
         }

         this.func_70106_y();
      }

   }

   protected float func_70185_h() {
      return 0.01F;
   }

   @SideOnly(Side.CLIENT)
   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70170_p.field_72995_K) {
         this.field_70170_p.func_175688_a(ParticleInit.ION_FUEL, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70146_Z.nextDouble(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
      }

   }
}
