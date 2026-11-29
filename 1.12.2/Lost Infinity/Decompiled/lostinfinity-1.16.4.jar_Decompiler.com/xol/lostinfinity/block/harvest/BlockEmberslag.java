package xol.lostinfinity.block.harvest;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xol.lostinfinity.block.basic.BlockBasicLight;
import xol.lostinfinity.block.basic.ISpecialHarvest;
import xol.lostinfinity.init.ItemInit;

public class BlockEmberslag extends BlockBasicLight implements ISpecialHarvest {
   public BlockEmberslag(String name) {
      super(name);
      this.func_149711_c(2.0F);
   }

   public void failedHarvest(World world, BlockPos pos, EntityPlayer harvester) {
   }

   public Item getHarvestResult(World world, BlockPos pos) {
      return Items.field_151145_ak;
   }

   public Item getToolNeeded() {
      return ItemInit.forgeFirePickaxe;
   }

   public void worldHarvestEffect(World world, BlockPos pos, EntityPlayer harvester) {
      if (!world.field_72995_K) {
         world.func_175698_g(pos);
      }

   }

   public boolean isHarvestable(World world, BlockPos pos, EntityPlayer harvester) {
      return true;
   }
}
