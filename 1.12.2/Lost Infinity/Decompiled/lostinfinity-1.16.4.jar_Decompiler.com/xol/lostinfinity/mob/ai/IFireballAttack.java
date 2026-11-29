package xol.lostinfinity.mob.ai;

import javax.annotation.Nonnull;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

@FunctionalInterface
public interface IFireballAttack {
   @Nonnull
   Entity createFireball(World var1, EntityLivingBase var2, double var3, double var5, double var7, int var9);

   default Entity createFireball(EntityLivingBase parent, Entity target) {
      Vec3d vec3d = parent.func_70676_i(1.0F);
      double d2 = target.field_70165_t - (parent.field_70165_t + vec3d.field_72450_a * (double)4.0F);
      double d3 = target.func_174813_aQ().field_72338_b + (double)(target.field_70131_O / 2.0F) - ((double)0.5F + parent.field_70163_u + (double)(parent.field_70131_O / 2.0F));
      double d4 = target.field_70161_v - (parent.field_70161_v + vec3d.field_72449_c * (double)4.0F);
      Entity fireball = this.createFireball(parent.field_70170_p, parent, d2, d3, d4, parent.func_70681_au().nextInt(6));
      fireball.field_70165_t = parent.field_70165_t + vec3d.field_72450_a * (double)4.0F;
      fireball.field_70163_u = parent.field_70163_u + (double)(parent.field_70131_O / 2.0F) + (double)0.5F;
      fireball.field_70161_v = parent.field_70161_v + vec3d.field_72449_c * (double)4.0F;
      return fireball;
   }
}
