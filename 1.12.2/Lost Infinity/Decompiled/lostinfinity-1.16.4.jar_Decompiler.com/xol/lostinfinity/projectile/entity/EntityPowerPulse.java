package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.init.ParticleInit;

public class EntityPowerPulse extends EntityBaseThrowable {
   public EntityPowerPulse(World par1World) {
      super(par1World);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntityPowerPulse(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
      this.func_70105_a(0.75F, 0.75F);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (result.field_72308_g != null && this.func_85052_h() != null && !result.field_72308_g.equals(this.func_85052_h()) && result.field_72308_g instanceof EntityLivingBase) {
            result.field_72308_g.func_70024_g(this.field_70159_w * (double)8.0F, this.field_70181_x * (double)8.0F, this.field_70179_y * (double)8.0F);
            result.field_72308_g.field_70133_I = true;
         }

         this.func_70106_y();
      }

   }

   @SideOnly(Side.CLIENT)
   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70170_p.field_72995_K) {
         for(int i = 0; i < 3; ++i) {
            this.field_70170_p.func_175682_a(ParticleInit.POWER_PULSE, true, this.field_70165_t + this.getROD(1), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(1), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
         }
      }

   }

   protected float func_70185_h() {
      return 0.0F;
   }
}
