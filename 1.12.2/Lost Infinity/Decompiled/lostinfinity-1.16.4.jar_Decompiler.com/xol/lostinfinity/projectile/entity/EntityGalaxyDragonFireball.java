package xol.lostinfinity.projectile.entity;

import java.util.Collections;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import xol.lostinfinity.client.fx.ClientParticleRenderer;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.mob.entity.base.EntityImmaterial;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class EntityGalaxyDragonFireball extends EntityBaseThrowable {
   public EntityGalaxyDragonFireball(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.25F, 0.25F);
   }

   public EntityGalaxyDragonFireball(World worldIn, double x, double y, double z) {
      super(worldIn, x, y, z);
      this.func_70105_a(0.25F, 0.25F);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         switch (result.field_72313_a) {
            case BLOCK:
               this.func_70106_y();
               break;
            case ENTITY:
               Entity hitResult = result.field_72308_g;
               if (hitResult != null) {
                  if (hitResult == this.field_70192_c || hitResult == this.getSecondaryThrower()) {
                     return;
                  }

                  this.func_70106_y();
               }
         }

         for(Entity entity : this.field_70170_p.func_175647_a(EntityLivingBase.class, this.func_174813_aQ().func_186662_g((double)5.0F), (input) -> !(input instanceof EntityImmaterial))) {
            if (entity != this.field_70192_c && entity != this.getSecondaryThrower()) {
               IMaxAttack.dealTrueDamage(this, (EntityLivingBase)entity, ((EntityLivingBase)entity).func_110138_aP() * 0.5F, Collections.singletonList("Aquatic"));
            }
         }

         CustomParticleConfig config = new CustomParticleConfig();
         config.setCount(10);
         config.createInstance().setParticle(ParticleInit.COSMIC_EXPLOSION_TYPE1).setSpread((double)10.0F, (double)10.0F, (double)10.0F).setIgnoreRange(true);
         config.createInstance().setParticle(ParticleInit.COSMIC_EXPLOSION_TYPE2).setSpread((double)10.0F, (double)10.0F, (double)10.0F).setIgnoreRange(true);
         config.createInstance().setParticle(ParticleInit.COSMIC_EXPLOSION_TYPE3).setSpread((double)10.0F, (double)10.0F, (double)10.0F).setIgnoreRange(true);
         config.createInstance().setParticle(ParticleInit.COSMIC_EXPLOSION_TYPE4).setSpread((double)10.0F, (double)10.0F, (double)10.0F).setIgnoreRange(true);
         IParticleSpawner.spawnParticle(this.field_70170_p, config, this.func_174791_d());
      }
   }

   public void func_70071_h_() {
      double mX = this.field_70159_w;
      double mY = this.field_70181_x;
      double mZ = this.field_70179_y;
      super.func_70071_h_();
      this.field_70159_w = mX;
      this.field_70181_x = mY;
      this.field_70179_y = mZ;
      if (this.field_70170_p.field_72995_K) {
         CustomParticleConfig config = new CustomParticleConfig();
         config.setOrigin(this.field_70165_t, this.field_70163_u, this.field_70161_v);
         config.createInstance().setParticle(ParticleInit.FLAME_LARGE).setCount(10).setSpread((double)0.5F, (double)0.5F, (double)0.5F).setIgnoreRange(true);
         ClientParticleRenderer.renderComplex(config);
      }

   }

   protected float func_70185_h() {
      return 0.0F;
   }
}
