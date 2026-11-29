package xol.lostinfinity.mob.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

@FunctionalInterface
public interface IThrowableAttack {
   EntityThrowable createThowable(World var1, EntityLivingBase var2, double var3, double var5, double var7);

   default float getVelocity() {
      return 1.6F;
   }

   default float getInaccuracy(World world) {
      return (float)(3 - world.func_175659_aa().func_151525_a());
   }

   default Entity createFireball(EntityLivingBase parent, Entity target) {
      EntityThrowable fireball = this.createThowable(parent.field_70170_p, parent, parent.field_70165_t, parent.field_70163_u, parent.field_70161_v);
      double d0 = target.field_70163_u + (double)target.func_70047_e() - (double)1.1F;
      double d1 = target.field_70165_t - parent.field_70165_t;
      double d2 = d0 - fireball.field_70163_u;
      double d3 = target.field_70161_v - parent.field_70161_v;
      float f = MathHelper.func_76133_a(d1 * d1 + d3 * d3) * 0.2F;
      fireball.func_70186_c(d1, d2 + (double)f, d3, this.getVelocity(), this.getInaccuracy(parent.field_70170_p));
      return fireball;
   }
}
