package xol.lostinfinity.projectile.entity;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Rotations;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult.Type;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.math.LMath;

public class EntityCreepingVinePod extends EntityBaseThrowable {
   private final Set<EntityLivingBase> pierced = new HashSet();
   private Vec3d initDirection;
   private Rotations currentDir;
   private Rotations randomDir;
   private int turnTick;

   public EntityCreepingVinePod(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.75F, 0.75F);
   }

   public void setThrower(EntityLivingBase throwset) {
      super.setThrower(throwset);
      this.field_184539_c = throwset;
   }

   public void setInitDirection(Vec3d initDirection) {
      this.initDirection = initDirection;
      this.currentDir = LMath.toPitchYaw(initDirection);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (result.field_72313_a == Type.ENTITY) {
            if (result.field_72308_g instanceof EntityLivingBase) {
               EntityLivingBase target = (EntityLivingBase)result.field_72308_g;
               if (target != this.field_70192_c && !this.pierced.contains(target)) {
                  if (!IMaxAttack.dealTrueDamage(this.field_70192_c, target, target.func_110138_aP() * 0.75F).wasTargetKilled() && target instanceof EntityMultipleLives) {
                     EntityMultipleLives multiLifer = (EntityMultipleLives)target;
                     ((EntityMultipleLives)target).takeawayNumLives(5);
                  }

                  this.pierced.add(target);
               }
            }
         }
      }
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70170_p.field_72995_K) {
         this.field_70170_p.func_175682_a(ParticleInit.GALAXY_GREEN, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
      } else {
         if (this.initDirection == null) {
            this.setInitDirection(LMath.fastNormalize(new Vec3d(this.field_70159_w, this.field_70181_x, this.field_70179_y)));
         }

         if (--this.turnTick <= 0) {
            this.turnTick = 30;
            Vec3d motion = LMath.fastNormalize(new Vec3d((double)this.field_70146_Z.nextFloat() - (double)0.5F + this.initDirection.field_72450_a * 0.2, (double)this.field_70146_Z.nextFloat() - (double)0.5F + this.initDirection.field_72448_b * 0.2, (double)this.field_70146_Z.nextFloat() - (double)0.5F + this.initDirection.field_72449_c * 0.2));
            this.randomDir = LMath.toPitchYaw(motion);
         }

         this.currentDir = LMath.lerp(this.currentDir, this.randomDir, (double)(1.0F / (float)this.turnTick));
         Vec3d motion = LMath.toLookVec(this.currentDir.func_179415_b(), this.currentDir.func_179416_c());
         this.field_70159_w = motion.field_72450_a * (double)0.25F;
         this.field_70181_x = motion.field_72448_b * (double)0.25F;
         this.field_70179_y = motion.field_72449_c * (double)0.25F;
         this.field_70133_I = true;
      }
   }

   protected float func_70185_h() {
      return 0.0F;
   }
}
