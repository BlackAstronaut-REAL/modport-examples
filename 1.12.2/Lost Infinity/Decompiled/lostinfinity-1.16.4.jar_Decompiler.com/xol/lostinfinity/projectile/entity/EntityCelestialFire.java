package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityCelestialFire extends EntityBaseThrowable {
   public EntityCelestialFire(World par1World) {
      super(par1World);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntityCelestialFire(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
   }

   public EntityCelestialFire(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (result.field_72308_g != null && this.func_85052_h() != null && result.field_72308_g != this.func_85052_h() && result.field_72308_g instanceof EntityLivingBase) {
            IMaxAttack.dealMaxHealth(this, (EntityLivingBase)result.field_72308_g, 2);
         }

         this.func_70106_y();
      } else if (this.field_70173_aa > 4) {
         this.field_70170_p.func_175688_a(EnumParticleTypes.LAVA, this.field_70165_t, this.field_70163_u, this.field_70161_v, (this.field_70170_p.field_73012_v.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70170_p.field_73012_v.nextDouble(), (this.field_70170_p.field_73012_v.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
      }

   }

   protected float func_70185_h() {
      return 0.05F;
   }
}
