package xol.lostinfinity.projectile.entity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.minion.EntityMinion;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;
import xol.lostinfinity.util.math.LMath;

public class EntityDeathShot extends EntityBaseThrowable implements IMaxAttack {
   private static final int MARK_RANGE = 15;
   private static final float GRAVITY = 0.01F;
   private static final SoundEvent DAMAGE_SOUND;
   private static final EnumParticleTypes MARK_PARTICLE;
   private static final EnumParticleTypes DAMAGE_PARTICLE;
   private List<EntityLivingBase> markedEntities = new ArrayList();

   public EntityDeathShot(World par1World) {
      super(par1World);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntityDeathShot(World worldIn, EntityLivingBase entityIn) {
      super(worldIn, entityIn);
      this.func_70105_a(0.75F, 0.75F);
      this.setThrower(entityIn);
      double spawnX = entityIn.field_70165_t;
      double spawnY = entityIn.field_70163_u + (double)entityIn.func_70047_e();
      double spawnZ = entityIn.field_70161_v;
      switch (entityIn.func_174811_aO()) {
         case NORTH:
            --spawnZ;
            break;
         case SOUTH:
            ++spawnZ;
            break;
         case EAST:
            ++spawnX;
            break;
         case WEST:
            --spawnX;
      }

      this.func_70634_a(spawnX, spawnY, spawnZ);
   }

   public EntityDeathShot(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
      this.func_70105_a(0.75F, 0.75F);
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa % 10 == 1 && this.func_85052_h() != null) {
            for(EntityLivingBase nearEntity : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_186662_g((double)15.0F))) {
               if (!this.markedEntities.contains(nearEntity) && !nearEntity.equals(this.func_85052_h())) {
                  if (nearEntity instanceof EntityTameable) {
                     EntityTameable tameable = (EntityTameable)nearEntity;
                     if (tameable.func_70909_n() && tameable.func_70902_q().equals(this.func_85052_h())) {
                        continue;
                     }
                  }

                  if (nearEntity instanceof EntityMinion) {
                     EntityMinion minion = (EntityMinion)nearEntity;
                     if (minion.func_184753_b().equals(this.func_85052_h().func_110124_au())) {
                        continue;
                     }
                  }

                  this.markedEntities.add(nearEntity);
               }
            }
         }

         if (this.field_70173_aa % 10 == 1) {
            CustomParticleConfig config = new CustomParticleConfig();
            config.createInstance().setParticle(MARK_PARTICLE).setSpread((double)0.0F, (double)0.0F, (double)0.0F).setCount(1).setIgnoreRange(true);

            for(EntityLivingBase markedEntity : this.markedEntities) {
               if (!markedEntity.field_70128_L) {
                  IParticleSpawner.spawnParticle(this.field_70170_p, config, markedEntity.field_70165_t, markedEntity.field_70163_u + (double)markedEntity.field_70131_O + (double)0.65F, markedEntity.field_70161_v);
               }
            }
         }

      }
   }

   protected void func_70184_a(RayTraceResult result) {
      if (result.field_72308_g == null || this.func_85052_h() == null || !result.field_72308_g.equals(this.func_85052_h())) {
         if (!this.field_70170_p.field_72995_K) {
            CustomParticleConfig config = new CustomParticleConfig();
            config.createInstance().setParticle(ParticleInit.GENERIC_DOT_RED).setSpread((double)0.0F, (double)0.0F, (double)0.0F).setCount(1).setSpeed((double)0.0F, (double)0.0F, (double)0.0F).setIgnoreRange(true);
            Vec3d impactPos = this.func_174791_d();

            for(EntityLivingBase entity : this.markedEntities) {
               if (!entity.field_70128_L) {
                  IMaxAttack.dealTrueDamage(this, entity, entity.func_110138_aP() * 0.08F * (float)this.markedEntities.size(), Arrays.asList("Darkborn", "Aquatic"));
                  IParticleSpawner.spawnParticle(this.field_70170_p, config, entity.field_70165_t, entity.field_70163_u + (double)(entity.field_70131_O / 2.0F), entity.field_70161_v);
                  this.field_70170_p.func_184133_a((EntityPlayer)null, entity.func_180425_c(), DAMAGE_SOUND, SoundCategory.PLAYERS, 1.5F, 0.6F + 0.4F * this.field_70146_Z.nextFloat());
                  Vec3d beamDir = impactPos.func_178788_d(entity.func_174791_d().func_72441_c((double)0.0F, (double)(entity.field_70131_O / 2.0F), (double)0.0F));
                  beamDir = LMath.fastNormalize(beamDir);
                  double dist = entity.func_70011_f(this.field_70165_t, this.field_70163_u, this.field_70161_v);

                  for(double i = (double)0.0F; i < dist; i += (double)0.5F) {
                     IParticleSpawner.spawnParticle(this.field_70170_p, config, entity.field_70165_t + beamDir.field_72450_a * i, entity.field_70163_u + (double)(entity.field_70131_O / 2.0F) + beamDir.field_72448_b * i, entity.field_70161_v + beamDir.field_72449_c * i);
                  }
               }
            }

            this.func_70106_y();
         }
      }
   }

   protected float func_70185_h() {
      return 0.01F;
   }

   static {
      DAMAGE_SOUND = SoundInit.MISSILE_EXPLOSION;
      MARK_PARTICLE = ParticleInit.RED_SKULL;
      DAMAGE_PARTICLE = ParticleInit.EXPLOSION;
   }
}
