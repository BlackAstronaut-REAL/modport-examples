package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityShulkerBullet;
import net.minecraft.util.EnumFacing.Axis;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.deviant.prime.EntityLivorax;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class EntityLivoraxBullet extends EntityShulkerBullet implements IMaxAttack {
   public EntityLivoraxBullet(World worldIn) {
      super(worldIn);
   }

   public EntityLivoraxBullet(World worldIn, EntityLivingBase ownerIn, Entity targetIn) {
      super(worldIn, ownerIn, targetIn, Axis.X);
   }

   protected void func_184567_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (result.field_72308_g != null && result.field_72308_g instanceof EntityLivingBase) {
            IMaxAttack.dealMaxHealth(this, (EntityLivingBase)result.field_72308_g, 1);
         }

         this.func_70106_y();
      }

   }

   public void func_70071_h_() {
      super.func_70071_h_();
      this.field_70159_w *= (double)1.2F;
      this.field_70181_x *= (double)1.2F;
      this.field_70179_y *= (double)1.2F;
      this.field_70133_I = true;
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa >= 100 && !this.field_70128_L) {
            for(EntityLivingBase target : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_72314_b((double)2.0F, (double)2.0F, (double)2.0F))) {
               if (!(target instanceof EntityLivorax)) {
                  IMaxAttack.dealMaxHealth(this, target, 1);
               }
            }

            CustomParticleConfig config1 = new CustomParticleConfig();
            config1.createInstance().setParticle(ParticleInit.EXPLOSION_RING).setSpread((double)2.0F, (double)1.0F, (double)2.0F).setCount(3).setIgnoreRange(true);
            IParticleSpawner.spawnParticle(this.field_70170_p, config1, this.field_70165_t, this.field_70163_u, this.field_70161_v);
            this.func_184185_a(SoundInit.GENERIC_WEAPON_6, 1.0F, 0.8F + 0.4F * this.field_70146_Z.nextFloat());
            this.func_70106_y();
         }
      } else {
         this.field_70170_p.func_175688_a(ParticleInit.COMET_BLUE, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70146_Z.nextDouble(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
      }

   }
}
