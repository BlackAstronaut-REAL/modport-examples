package xol.lostinfinity.block.harvest;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xol.lostinfinity.block.basic.BlockBasicBoolState;
import xol.lostinfinity.block.basic.ISpecialHarvest;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;

public class BlockExothermiteOre extends BlockBasicBoolState implements ISpecialHarvest {
   public BlockExothermiteOre(String name) {
      super(name);
      this.func_149675_a(true);
   }

   public void failedHarvest(World world, BlockPos pos, EntityPlayer harvester) {
   }

   public Item getHarvestResult(World world, BlockPos pos) {
      return ItemInit.impureExothermite;
   }

   public Item getToolNeeded() {
      return ItemInit.forgeFirePickaxe;
   }

   public void worldHarvestEffect(World world, BlockPos pos, EntityPlayer harvester) {
      world.func_175656_a(pos, this.func_176203_a(0));
   }

   public boolean isHarvestable(World world, BlockPos pos, EntityPlayer harvester) {
      return this.func_176201_c(world.func_180495_p(pos)) == 1;
   }

   public void func_180650_b(World world, BlockPos pos, IBlockState state, Random rand) {
      if (!world.field_72995_K) {
         if (this.func_176201_c(state) == 1) {
            if (world.func_180495_p(pos.func_177984_a()).func_177230_c() != BlockInit.concentratedAcid) {
               world.func_175656_a(pos, this.func_176203_a(0));
            }
         } else if (world.func_180495_p(pos.func_177984_a()).func_177230_c() == BlockInit.concentratedAcid) {
            world.func_175656_a(pos, this.func_176203_a(1));
         }
      }

   }
}
