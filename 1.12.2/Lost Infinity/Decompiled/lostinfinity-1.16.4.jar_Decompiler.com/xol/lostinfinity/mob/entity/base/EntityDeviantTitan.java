package xol.lostinfinity.mob.entity.base;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityDeviantTitan extends EntityMultipleLives implements IMaxAttack {
   public EntityDeviantTitan(World worldIn) {
      super(worldIn);
   }

   protected AxisAlignedBB getArenaAABB() {
      return new AxisAlignedBB(new BlockPos((double)-493.0F, (double)60.0F, (double)407.0F), new BlockPos((double)548.0F, (double)85.0F, (double)460.0F));
   }

   protected boolean func_70692_ba() {
      return false;
   }

   protected int numberOfLives() {
      return 25;
   }

   public void trueDeathAction() {
      if (!this.field_70170_p.field_72995_K) {
         this.func_145779_a(ItemInit.arenaCard, 1);
      }

   }
}
