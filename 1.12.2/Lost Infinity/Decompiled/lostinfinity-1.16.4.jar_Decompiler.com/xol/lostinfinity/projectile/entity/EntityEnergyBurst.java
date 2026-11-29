package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityEnergyBurst extends EntityBaseThrowable {
   public EntityEnergyBurst(World par1World) {
      super(par1World);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntityEnergyBurst(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntityEnergyBurst(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
      this.func_70105_a(0.75F, 0.75F);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (result.field_72308_g != null && result.field_72308_g instanceof EntityLivingBase && this.func_85052_h() != null) {
            EntityLivingBase hit = (EntityLivingBase)result.field_72308_g;
            if (!hit.equals(this.func_85052_h())) {
               if (hit.func_110143_aJ() <= hit.func_110138_aP() / 3.0F) {
                  IMaxAttack.dealTrueDamage(this, hit, hit.func_110138_aP() * 0.33F);
               } else {
                  IMaxAttack.dealMaxHealth(this, hit, 3);
               }
            }
         }

         this.func_70106_y();
      }

   }

   protected float func_70185_h() {
      return 0.0F;
   }
}
