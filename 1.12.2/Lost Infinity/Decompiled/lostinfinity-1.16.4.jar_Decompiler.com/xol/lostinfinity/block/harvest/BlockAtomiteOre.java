package xol.lostinfinity.block.harvest;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xol.lostinfinity.block.basic.BlockBasicBoolState;
import xol.lostinfinity.block.basic.ISpecialHarvest;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;

public class BlockAtomiteOre extends BlockBasicBoolState implements ISpecialHarvest {
   public BlockAtomiteOre(String name) {
      super(name);
   }

   public void failedHarvest(World world, BlockPos pos, EntityPlayer harvester) {
   }

   public Item getHarvestResult(World world, BlockPos pos) {
      return ItemInit.atomiteFragments;
   }

   public Item getToolNeeded() {
      return ItemInit.nightmarePickaxe;
   }

   public void worldHarvestEffect(World world, BlockPos pos, EntityPlayer harvester) {
      if (world.field_73012_v.nextInt(10) == 0) {
         world.func_175656_a(pos, BlockInit.murkstone.func_176223_P());
      }

   }

   public boolean isHarvestable(World world, BlockPos pos, EntityPlayer harvester) {
      return this.func_176201_c(world.func_180495_p(pos)) == 1;
   }
}
