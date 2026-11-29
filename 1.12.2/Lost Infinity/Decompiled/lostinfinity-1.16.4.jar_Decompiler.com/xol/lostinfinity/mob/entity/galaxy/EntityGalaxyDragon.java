package xol.lostinfinity.mob.entity.galaxy;

import java.util.Collections;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLivesMount;
import xol.lostinfinity.mob.entity.base.IConditionalDamage;
import xol.lostinfinity.projectile.entity.EntityGalaxyDragonFireball;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.CustomRayTraceResult;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.data.RayTraceBuilder;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class EntityGalaxyDragon extends EntityMultipleLivesMount implements IConditionalDamage {
   private static final Vec3d GROUND_OFFSET = new Vec3d((double)0.0F, 1.3, (double)1.0F);
   private static final Vec3d AIR_OFFSET = new Vec3d((double)0.0F, 0.765, (double)1.0F);
   private long nextFireballAttack;

   public EntityGalaxyDragon(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.0F, 1.53F);
      this.field_70138_W = 5.0F;
   }

   protected void func_184651_r() {
   }

   public float func_70047_e() {
      return this.field_70131_O;
   }

   protected int numberOfLives() {
      return 15;
   }

   public void fireBreathAttack(EntityPlayer driver) {
      CustomRayTraceResult result = RayTraceBuilder.entity(EntityLivingBase.class, 30).maxEntity(0).raySize(2.625F).custom((lastPos, currentPos, distance) -> {
         float spread = distance * distance / 180.0F + 0.25F;
         CustomParticleConfig config = new CustomParticleConfig();
         config.createInstance().setCount((int)distance / 3).setParticle(ParticleInit.DRAGON_FIRE).setSpread((double)spread, (double)spread, (double)spread).setIgnoreRange(true);
         IParticleSpawner.spawnParticle(this.field_70170_p, config, currentPos);
      }).trace(this.field_70170_p, this, this.getHeadOffset(), driver.func_70040_Z());
      if (result != null) {
         for(Entity entity : result.getResultEntities()) {
            if (entity != this && entity != driver) {
               EntityLivingBase livingBase = (EntityLivingBase)entity;
               IMaxAttack.dealTrueDamage(driver, livingBase, livingBase.func_110138_aP() * 0.05F, Collections.singletonList("Aquatic"));
            }
         }

         this.func_184185_a(SoundInit.DRAGON_FIRE_BREATH, 0.7F, 0.8F + 0.4F * this.field_70146_Z.nextFloat());
      }
   }

   public void fireballAttack(EntityPlayer driver) {
      if (System.currentTimeMillis() >= this.nextFireballAttack) {
         Vec3d driverVec = driver.func_70040_Z();
         Vec3d location = this.getHeadOffset();
         EntityGalaxyDragonFireball fireball = new EntityGalaxyDragonFireball(this.field_70170_p, location.field_72450_a, location.field_72448_b, location.field_72449_c);
         fireball.setThrower(this);
         fireball.setSecondaryThrower(driver);
         driverVec = driverVec.func_186678_a((double)3.0F);
         fireball.func_70024_g(driverVec.field_72450_a, driverVec.field_72448_b, driverVec.field_72449_c);
         this.field_70170_p.func_72838_d(fireball);
         this.func_184185_a(SoundInit.DRAGON_FIRE_BALL, 1.0F, 0.8F + 0.4F * this.field_70146_Z.nextFloat());
         this.nextFireballAttack = System.currentTimeMillis() + 500L;
      }
   }

   public Vec3d getHeadOffset() {
      return this.func_174791_d().func_178787_e((this.isActuallyOnGround ? GROUND_OFFSET : AIR_OFFSET).func_178785_b(-this.field_70177_z * ((float)Math.PI / 180F)));
   }

   protected float func_70599_aP() {
      return 0.3F;
   }

   public double func_70042_X() {
      return super.func_70042_X() - (double)0.25F;
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.DRAGON_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.DRAGON_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.DRAGON_AMBIENT;
   }

   public boolean canBeDamaged(Entity attacker) {
      return attacker != this.owner;
   }
}
