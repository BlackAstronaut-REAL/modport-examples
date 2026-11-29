package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntitySkyStrike extends EntityBaseThrowable {
   private int multiplier = 1;
   private EntityLivingBase followTarget = null;

   public EntitySkyStrike(World par1World) {
      super(par1World);
      this.func_70105_a(1.0F, 1.0F);
   }

   public EntitySkyStrike(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
      this.func_70105_a(1.0F, 1.0F);
   }

   public void setDamageMultiplierAndTarget(int mult, EntityLivingBase target) {
      this.multiplier = mult;
      this.followTarget = target;
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         for(EntityLivingBase target : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_72314_b((double)4.0F, (double)4.0F, (double)4.0F))) {
            IMaxAttack.dealMaxHealth(this, target, 5, (float)this.multiplier);
         }

         this.field_70170_p.func_72876_a(this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 4.0F, false);
         this.func_70106_y();
      }

   }

   protected float func_70185_h() {
      return 0.05F;
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70170_p.field_72995_K) {
         for(int i = 0; i < 3; ++i) {
            this.field_70170_p.func_175688_a(EnumParticleTypes.SPELL_INSTANT, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
         }
      } else if (this.followTarget != null) {
         if (this.followTarget.field_70165_t > this.field_70165_t) {
            this.field_70159_w = (double)1.0F;
         } else if (this.followTarget.field_70165_t < this.field_70165_t) {
            this.field_70159_w = (double)-1.0F;
         }

         if (this.followTarget.field_70161_v > this.field_70161_v) {
            this.field_70179_y = (double)1.0F;
         } else if (this.followTarget.field_70161_v < this.field_70161_v) {
            this.field_70179_y = (double)-1.0F;
         }
      }

   }
}
