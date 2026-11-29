package xol.lostinfinity.mob.entity.contest.misc;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class EntityTreadmillObstacleJumpable extends EntityTreadmillObstacle {
   public EntityTreadmillObstacleJumpable(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.1F, 1.0F);
   }

   public void func_70100_b_(EntityPlayer entityIn) {
      if (Math.abs(this.field_70163_u - entityIn.field_70163_u) < 0.001 && this.field_70165_t > entityIn.field_70165_t) {
         super.func_70100_b_(entityIn);
      }

   }
}
