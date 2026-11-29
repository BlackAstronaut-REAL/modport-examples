package xol.lostinfinity.block.harvest;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xol.lostinfinity.block.basic.BlockBasic;
import xol.lostinfinity.block.basic.ISpecialHarvest;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;

public class BlockMultiversiteMurk extends BlockBasic implements ISpecialHarvest {
   public BlockMultiversiteMurk(String name) {
      super(name);
      this.func_149711_c(2.0F);
   }

   public void failedHarvest(World world, BlockPos pos, EntityPlayer harvester) {
   }

   public Item getHarvestResult(World world, BlockPos pos) {
      return null;
   }

   public Item getToolNeeded() {
      return ItemInit.nightmarePickaxe;
   }

   public void worldHarvestEffect(World world, BlockPos pos, EntityPlayer harvester) {
      if (!world.field_72995_K) {
         World overworld = world.func_73046_m().func_71218_a(0);
         overworld.func_175656_a(pos, BlockInit.multiversiteOverworld.func_176223_P());
      }

   }

   public boolean isHarvestable(World world, BlockPos pos, EntityPlayer harvester) {
      return true;
   }
}
