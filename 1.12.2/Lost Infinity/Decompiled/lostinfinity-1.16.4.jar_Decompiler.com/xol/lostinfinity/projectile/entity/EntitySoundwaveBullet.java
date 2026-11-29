package xol.lostinfinity.projectile.entity;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class EntitySoundwaveBullet extends EntityBaseThrowable implements IMaxAttack {
   private static final long HIT_COOLDOWN = 10L;
   private static final int MAX_BOUNCE_CHECK = 4;
   private boolean hasBouncedBefore = false;
   private final Map<Entity, Long> damageLog = new ConcurrentHashMap();

   public EntitySoundwaveBullet(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.5F, 0.5F);
   }

   public EntitySoundwaveBullet(World worldIn, EntityLivingBase entityIn) {
      super(worldIn, entityIn);
      this.func_70105_a(0.5F, 0.5F);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         switch (result.field_72313_a) {
            case ENTITY:
               Entity entity = result.field_72308_g;
               if (entity instanceof EntityLivingBase && !entity.equals(this.func_85052_h())) {
                  Long lastHitTime = (Long)this.damageLog.get(entity);
                  Long currentTime = System.currentTimeMillis();
                  if (lastHitTime == null || currentTime - lastHitTime >= 10L) {
                     if (this.hasBouncedBefore) {
                        IMaxAttack.dealTrueDamage(this, (EntityLivingBase)entity, ((EntityLivingBase)entity).func_110138_aP() * 0.33F);
                     } else {
                        IMaxAttack.dealMaxHealth(this, (EntityLivingBase)entity, 3);
                     }

                     this.damageLog.put(entity, currentTime);
                  }
               }

               this.checkBounce();
               break;
            case BLOCK:
               EnumFacing facing = result.field_178784_b;

               for(int i = 0; i < 4; ++i) {
                  this.bounce(facing);
                  facing = this.raytraceFace();
                  if (facing == null) {
                     break;
                  }
               }

               this.hasBouncedBefore = true;
               IParticleSpawner.spawnParticle((World)this.field_70170_p, 62, 0, this.field_70165_t, this.field_70163_u, this.field_70161_v);
               this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.SOUND_BOUNCE, SoundCategory.NEUTRAL, 0.5F, 0.8F + this.field_70170_p.field_73012_v.nextFloat() * 0.4F);
         }

      }
   }

   public void func_70071_h_() {
      this.field_70122_E = false;
      super.func_70071_h_();
      this.field_184539_c = null;
      if (this.field_70173_aa >= 140) {
         this.func_70106_y();
      }

   }

   protected float func_70185_h() {
      return 0.0F;
   }

   private void checkBounce() {
      boolean hasBounced = false;

      for(int i = 0; i < 4; ++i) {
         EnumFacing facing = this.raytraceFace();
         if (facing == null) {
            break;
         }

         this.bounce(facing);
         hasBounced = true;
      }

      if (hasBounced) {
         this.hasBouncedBefore = true;
         IParticleSpawner.spawnParticle((World)this.field_70170_p, 62, 0, this.field_70165_t, this.field_70163_u, this.field_70161_v);
         this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.SOUND_BOUNCE, SoundCategory.NEUTRAL, 0.5F, 0.8F + this.field_70170_p.field_73012_v.nextFloat() * 0.4F);
      }

   }

   private void bounce(EnumFacing facing) {
      switch (facing) {
         case DOWN:
            this.field_70181_x = -Math.abs(this.field_70181_x);
            break;
         case UP:
            this.field_70181_x = Math.abs(this.field_70181_x);
            break;
         case NORTH:
            this.field_70179_y = -Math.abs(this.field_70179_y);
            break;
         case SOUTH:
            this.field_70179_y = Math.abs(this.field_70179_y);
            break;
         case WEST:
            this.field_70159_w = -Math.abs(this.field_70159_w);
            break;
         case EAST:
            this.field_70159_w = Math.abs(this.field_70159_w);
      }

      this.field_70133_I = true;
   }

   private EnumFacing raytraceFace() {
      Vec3d currPos = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
      Vec3d nextPos = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
      RayTraceResult raytraceresult = this.field_70170_p.func_72933_a(currPos, nextPos);
      return raytraceresult != null ? raytraceresult.field_178784_b : null;
   }
}
