package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityAcidRainDrop extends EntityBaseThrowable {
   public EntityAcidRainDrop(World par1World) {
      super(par1World);
      this.func_70105_a(0.95F, 0.95F);
   }

   public EntityAcidRainDrop(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
      this.func_70105_a(0.95F, 0.95F);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (result.field_72308_g != null && result.field_72308_g instanceof EntityLivingBase) {
            IMaxAttack.dealTrueDamage(this, (EntityLivingBase)result.field_72308_g, ((EntityLivingBase)result.field_72308_g).func_110138_aP() * 0.5F);
         }

         this.func_70106_y();
      }

   }

   protected float func_70185_h() {
      return 0.02F;
   }
}
