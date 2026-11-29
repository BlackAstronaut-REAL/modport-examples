package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityBlightedComet extends EntityBaseThrowable {
   public EntityBlightedComet(World par1World) {
      super(par1World);
      this.func_70105_a(1.0F, 1.0F);
   }

   public EntityBlightedComet(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
      this.func_70105_a(1.0F, 1.0F);
   }

   public EntityBlightedComet(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
      this.func_70105_a(1.0F, 1.0F);
   }

   public void setThrower(EntityLivingBase throwset) {
      this.field_70192_c = throwset;
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         for(EntityLivingBase target : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_72314_b((double)4.0F, (double)4.0F, (double)4.0F))) {
            if (IMaxAttack.dealMaxHealth(this, target, 4, 3.0F).didSuccessfulHit()) {
               target.func_70690_d(new PotionEffect(PotionInit.BLIGHTED, 200));
            }
         }

         this.field_70170_p.func_72876_a(this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 4.0F, false);
         this.func_70106_y();
      }

   }

   protected float func_70185_h() {
      return 0.0366F;
   }
}
