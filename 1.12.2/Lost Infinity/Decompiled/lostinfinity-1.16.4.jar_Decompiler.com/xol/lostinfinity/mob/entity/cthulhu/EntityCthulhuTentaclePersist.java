package xol.lostinfinity.mob.entity.cthulhu;

import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import xol.lostinfinity.util.animation.client.blueprint.LoopMode;

public class EntityCthulhuTentaclePersist extends EntityCthulhuTentacle {
   public EntityCthulhuTentaclePersist(World worldIn) {
      super(worldIn);
      this.setInverted(false);
      this.func_189654_d(false);
      this.setSize(9.25F);
   }

   protected void livingUpdate() {
      if (!this.field_70170_p.field_72995_K && this.owner != null) {
         if (this.field_70173_aa % 600 == 580) {
            this.playAnimation("death", LoopMode.NONE, true, 0.5F);
         } else if (this.field_70173_aa % 600 == 0) {
            this.playAnimation("spawn", LoopMode.NONE, false, 0.5F);
            this.teleportRandom();
         }
      }

   }

   protected void doDamageTint() {
      this.damageTint();
   }

   public void cast() {
      this.playAnimation("cast", 1.0F);
   }

   public void teleportRandom() {
      this.field_70177_z = this.field_70170_p.field_73012_v.nextFloat() * 360.0F;
      this.field_70759_as = this.field_70177_z;
      double x = (double)this.field_70170_p.field_73012_v.nextFloat() - (double)0.5F;
      double z = (double)this.field_70170_p.field_73012_v.nextFloat() - (double)0.5F;
      double s = MathHelper.func_181161_i(x * x + z * z) * (double)64.0F;
      x *= s;
      z *= s;
      x += this.owner.field_70165_t;
      z += this.owner.field_70161_v;
      double y = (double)this.field_70170_p.func_189649_b((int)x, (int)z);
      this.func_70107_b(x, y, z);
   }
}
