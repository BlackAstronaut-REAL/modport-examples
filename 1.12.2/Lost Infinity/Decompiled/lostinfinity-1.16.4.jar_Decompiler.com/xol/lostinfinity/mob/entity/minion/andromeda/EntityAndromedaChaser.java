package xol.lostinfinity.mob.entity.minion.andromeda;

import java.util.Collections;
import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult.Type;
import net.minecraft.world.World;
import xol.lostinfinity.projectile.entity.EntityBaseThrowable;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.math.LMath;

public class EntityAndromedaChaser extends EntityBaseThrowable {
   private static final List<String> DAMAGE_TYPE = Collections.singletonList("Aquatic");
   private EntityLivingBase target;

   public EntityAndromedaChaser(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.5F, 2.5F);
   }

   public void setTarget(EntityLivingBase target) {
      this.target = target;
   }

   public void setThrower(EntityLivingBase throwset) {
      super.setThrower(throwset);
      this.field_184539_c = throwset;
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (result.field_72313_a != Type.BLOCK && result.field_72308_g instanceof EntityLivingBase) {
            EntityLivingBase impact = (EntityLivingBase)result.field_72308_g;
            if (impact == this.target && impact != this.field_70192_c && impact != this.getSecondaryThrower()) {
               if (!(this.field_70192_c instanceof EntityAndromedaController) || ((EntityAndromedaController)this.field_70192_c).validateTarget(impact)) {
                  double dX = impact.field_70159_w;
                  double dY = impact.field_70181_x;
                  double dZ = impact.field_70179_y;
                  IMaxAttack.dealTrueDamage(this.getSecondaryThrower(), impact, impact.func_110138_aP() * 1.25F, DAMAGE_TYPE);
                  impact.field_70159_w = dX;
                  impact.field_70181_x = dY;
                  impact.field_70179_y = dZ;
                  this.func_70106_y();
               }
            }
         }
      }
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70173_aa > 140) {
         this.func_70106_y();
      } else if (!this.field_70170_p.field_72995_K) {
         if (this.target == null) {
            this.func_70106_y();
         } else if (!this.target.field_70128_L) {
            this.field_70159_w *= 0.95;
            this.field_70181_x *= 0.95;
            this.field_70179_y *= 0.95;
            Vec3d dir = LMath.fastNormalize(LMath.getEntityMiddle(this.target).func_178788_d(this.func_174791_d())).func_186678_a(0.2);
            this.func_70024_g(dir.field_72450_a, dir.field_72448_b, dir.field_72449_c);
         }
      }
   }

   protected float func_70185_h() {
      return 0.0F;
   }
}
