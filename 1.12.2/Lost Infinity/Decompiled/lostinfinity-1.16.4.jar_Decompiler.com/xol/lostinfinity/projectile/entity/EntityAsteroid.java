package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.util.data.CustomDamageResult;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class EntityAsteroid extends EntityBaseThrowable {
   public EntityAsteroid(World par1World) {
      super(par1World);
      this.func_70105_a(6.0F, 6.0F);
   }

   public EntityAsteroid(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
      this.func_70105_a(6.0F, 6.0F);
   }

   public EntityAsteroid(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
      this.func_70105_a(6.0F, 6.0F);
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa % 12 == 0) {
            for(int i = 0; i < 2; ++i) {
               double randYaw = this.field_70146_Z.nextDouble() * Math.PI / (double)2.0F - (Math.PI / 4D);
               double randPitch = this.field_70146_Z.nextDouble() * Math.PI / (double)2.0F - (Math.PI / 4D);
               Vec3d dir = (new Vec3d(this.field_70159_w, this.field_70181_x, this.field_70179_y)).func_72432_b().func_178789_a((float)randPitch).func_178785_b((float)randYaw);
               if (this.field_70192_c != null) {
                  EntityMeteor meteor = new EntityMeteor(this.field_70170_p, this.field_70192_c);
                  meteor.setThrower(this.field_70192_c);
                  meteor.func_70107_b(this.field_70165_t + dir.field_72450_a * 1.3 + this.field_70146_Z.nextDouble() * (double)2.0F - (double)1.0F, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)2.0F - (double)1.0F, this.field_70161_v + dir.field_72449_c * 1.3 + this.field_70146_Z.nextDouble() * (double)2.0F - (double)1.0F);
                  meteor.func_70186_c(dir.field_72450_a, dir.field_72448_b, dir.field_72449_c, 2.8F, 1.0F);
                  this.field_70170_p.func_72838_d(meteor);
               }
            }
         }
      } else {
         for(int i = 0; i < 3; ++i) {
            this.field_70170_p.func_175688_a(this.field_70146_Z.nextBoolean() ? ParticleInit.EXPLOSION_RED : ParticleInit.EXPLOSION_ORANGE, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70146_Z.nextDouble(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
            this.field_70170_p.func_175688_a(ParticleInit.FLAME_LARGE, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70146_Z.nextDouble(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
         }
      }

   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (this.func_85052_h() != null) {
            for(EntityLivingBase target : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_186662_g((double)20.0F))) {
               if (!target.func_110124_au().equals(this.field_70192_c.func_110124_au())) {
                  CustomDamageResult dr;
                  if (this.func_70032_d(target) < 6.0F) {
                     dr = IMaxAttack.dealTrueDamage(this, target, target.func_110138_aP() * 1.25F);
                  } else {
                     dr = IMaxAttack.dealTrueDamage(this, target, target.func_110138_aP() * 0.75F);
                  }

                  if (!dr.wasTargetKilled() && target instanceof EntityMultipleLives) {
                     EntityMultipleLives multi = (EntityMultipleLives)target;
                     ((EntityMultipleLives)target).takeawayNumLives(8);
                  }
               }
            }

            this.func_184185_a(SoundInit.ASTEROID_IMPACT, 2.0F, 0.5F + 0.7F * this.field_70146_Z.nextFloat());
            CustomParticleConfig config1 = new CustomParticleConfig();
            config1.setCount(15);
            config1.createInstance().setParticle(ParticleInit.EXPLOSION_RED).setSpread((double)25.0F, (double)4.0F, (double)25.0F).setIgnoreRange(true);
            config1.createInstance().setParticle(ParticleInit.EXPLOSION_ORANGE).setSpread((double)25.0F, (double)4.0F, (double)25.0F).setIgnoreRange(true);
            IParticleSpawner.spawnParticle(this.field_70170_p, config1, this.field_70165_t, this.field_70163_u, this.field_70161_v);
         }

         this.func_70106_y();
      }

   }

   protected float func_70185_h() {
      return 0.0F;
   }
}
