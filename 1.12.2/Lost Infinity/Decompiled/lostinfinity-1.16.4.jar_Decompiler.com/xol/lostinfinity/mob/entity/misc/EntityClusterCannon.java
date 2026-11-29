package xol.lostinfinity.mob.entity.misc;

import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.projectile.entity.EntityBlightBomb;

public class EntityClusterCannon extends EntityBaseCannon {
   public EntityClusterCannon(World worldIn) {
      super(worldIn);
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K && this.field_70173_aa % 7 == 0) {
         EntityBlightBomb shot = new EntityBlightBomb(this.field_70170_p, this);
         shot.func_70107_b(this.field_70165_t, this.field_70163_u + (double)this.field_70131_O / 1.6, this.field_70161_v);
         shot.setSecondaryThrower(this.getOwner());
         double x = Math.cos((double)this.getRotation() + (Math.PI / 2D));
         double y = 0.6;
         double z = Math.sin((double)this.getRotation() + (Math.PI / 2D));
         shot.func_70186_c(x, y, z, 1.5F, 0.0F);
         this.field_70170_p.func_72838_d(shot);
         this.func_184185_a(SoundInit.GENERIC_WEAPON_7, 1.0F, 0.8F + this.field_70146_Z.nextFloat() * 0.4F);
      }

   }
}
