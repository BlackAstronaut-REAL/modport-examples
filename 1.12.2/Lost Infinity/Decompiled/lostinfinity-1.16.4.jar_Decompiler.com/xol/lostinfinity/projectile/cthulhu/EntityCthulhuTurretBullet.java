package xol.lostinfinity.projectile.cthulhu;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.RayTraceResult.Type;
import net.minecraft.world.World;
import xol.lostinfinity.mob.entity.cthulhu.ICthulhuMinion;
import xol.lostinfinity.projectile.entity.EntityBaseThrowable;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityCthulhuTurretBullet extends EntityBaseThrowable {
   public EntityCthulhuTurretBullet(World worldIn) {
      super(worldIn);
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
      if (!this.field_70170_p.field_72995_K && this.field_70173_aa > 100) {
         this.func_70106_y();
      } else {
         super.func_70071_h_();
      }
   }

   protected float func_70185_h() {
      return 0.0F;
   }
}
