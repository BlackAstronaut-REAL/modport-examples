package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityCrystalShard extends EntityBaseThrowable {
   public EntityCrystalShard(World par1World) {
      super(par1World);
   }

   public EntityCrystalShard(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
   }

   public EntityCrystalShard(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (result.field_72308_g != null && this.func_85052_h() != null && result.field_72308_g != this.func_85052_h() && result.field_72308_g instanceof EntityLivingBase) {
            EntityLivingBase hit = (EntityLivingBase)result.field_72308_g;
            if (hit.func_110143_aJ() >= hit.func_110138_aP() / 2.0F) {
               IMaxAttack.dealMaxHealth(this, (EntityLivingBase)result.field_72308_g, 3, 2.0F);
            } else {
               IMaxAttack.dealMaxHealth(this, (EntityLivingBase)result.field_72308_g, 4);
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
         for(int i = 0; i < 2; ++i) {
            this.field_70170_p.func_175688_a(EnumParticleTypes.DRAGON_BREATH, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (this.field_70146_Z.nextDouble() - (double)0.5F) * 0.2, -this.field_70146_Z.nextDouble() * 0.3, (this.field_70146_Z.nextDouble() - (double)0.5F) * 0.2, new int[0]);
         }
      }

   }
}
