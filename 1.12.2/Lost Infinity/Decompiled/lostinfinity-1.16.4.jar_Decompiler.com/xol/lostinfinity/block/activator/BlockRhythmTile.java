package xol.lostinfinity.block.activator;

import net.minecraft.block.state.IBlockState;
import xol.lostinfinity.block.basic.BlockBasicBoolState;

public class BlockRhythmTile extends BlockBasicBoolState {
   public BlockRhythmTile(String name) {
      super(name);
      this.func_149715_a(1.0F);
   }

   public IBlockState getActiveState() {
      return this.func_176223_P().func_177226_a(ACTIVE, true);
   }

   public IBlockState getInactiveState() {
      return this.func_176223_P().func_177226_a(ACTIVE, false);
   }
}
