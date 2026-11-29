package xol.lostinfinity.mob.entity.cthulhu;

import net.minecraft.world.World;
import xol.lostinfinity.common.events.EventsClientRender;
import xol.lostinfinity.mob.entity.base.EntityImmaterial;

public class EntityCthulhuDeathFX extends EntityImmaterial {
   public EntityCthulhuDeathFX(World worldIn) {
      super(worldIn);
   }

   public void onAddedToWorld() {
      super.onAddedToWorld();
      if (this.field_70170_p.field_72995_K) {
         EventsClientRender.renderForce.put(this.func_145782_y(), this);
      }

   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.field_70173_aa > 340) {
         this.func_70106_y();
      }

   }
}
