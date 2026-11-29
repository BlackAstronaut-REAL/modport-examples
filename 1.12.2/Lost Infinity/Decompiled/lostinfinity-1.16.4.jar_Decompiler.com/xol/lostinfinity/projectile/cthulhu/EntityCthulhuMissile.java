package xol.lostinfinity.projectile.cthulhu;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult.Type;
import net.minecraft.world.World;
import xol.lostinfinity.mob.entity.cthulhu.ICthulhuMinion;
import xol.lostinfinity.projectile.entity.EntityBaseThrowable;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.math.LMath;

public class EntityCthulhuMissile extends EntityBaseThrowable {
   private EntityLivingBase target;

   public EntityCthulhuMissile(World worldIn) {
      super(worldIn);
   }

   public void setTarget(EntityLivingBase target) {
      this.target = target;
   }

   protected void func_70184_a(RayTraceResult result) {
      if (result.field_72313_a == Type.ENTITY) {
         if (result.field_72308_g != this.field_70192_c && result.field_72308_g != this.getSecondaryThrower()) {
            if (result.field_72308_g instanceof EntityLivingBase && !(result.field_72308_g instanceof ICthulhuMinion)) {
               EntityLivingBase living = (EntityLivingBase)result.field_72308_g;
               IMaxAttack.dealTrueDamage(this.field_70192_c, living, living.func_110138_aP() * 0.25F);
               this.func_70106_y();
            }

         }
      }
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (!this.field_70170_p.field_72995_K) {
         if (this.target != null && !this.target.field_70128_L) {
            Vec3d mot = LMath.fastNormalize(new Vec3d(this.target.field_70165_t - this.field_70165_t, this.target.field_70163_u - this.field_70163_u, this.target.field_70161_v - this.field_70161_v)).func_186678_a((double)0.5F);
            this.field_70159_w *= (double)0.9F;
            this.field_70181_x *= (double)0.9F;
            this.field_70179_y *= (double)0.9F;
            this.field_70159_w += mot.field_72450_a;
            this.field_70181_x += mot.field_72448_b;
            this.field_70179_y += mot.field_72449_c;
            this.field_70133_I = true;
         }
      }
   }

   protected float func_70185_h() {
      return 0.0F;
   }
}
