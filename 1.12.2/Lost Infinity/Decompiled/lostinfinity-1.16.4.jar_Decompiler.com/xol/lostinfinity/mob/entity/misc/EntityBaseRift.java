package xol.lostinfinity.mob.entity.misc;

import net.minecraft.world.World;
import xol.lostinfinity.mob.entity.base.EntityImmaterial;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityBaseRift extends EntityImmaterial implements IMaxAttack {
   private float alpha = 0.0F;

   public EntityBaseRift(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.2F, 0.2F);
      this.func_184224_h(true);
      this.func_82142_c(true);
      this.func_189654_d(true);
   }

   public float getAlpha() {
      return this.alpha;
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70159_w = (double)0.0F;
      this.field_70181_x = (double)0.0F;
      this.field_70179_y = (double)0.0F;
      if (this.field_70170_p.field_72995_K && this.alpha < 0.85F) {
         this.alpha += 0.025F;
      }

   }

   protected double getROD(int multi) {
      return ((double)-0.5F + this.field_70146_Z.nextDouble()) * (double)multi;
   }
}
