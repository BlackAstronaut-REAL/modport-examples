package xol.lostinfinity.block.activator;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xol.lostinfinity.block.misc.BlockTrackTrigger;
import xol.lostinfinity.dimension.data.MazeMap;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.init.TabsInit;
import xol.lostinfinity.util.coordinates.CelestialCoordinates;

public class BlockMazeCreator extends Block {
   public BlockMazeCreator(String name) {
      super(Material.field_151573_f);
      this.func_149663_c(name);
      this.setRegistryName(name);
      this.func_149711_c(3.0F);
      this.func_149647_a(TabsInit.TAB_BLOCKS);
      this.func_149672_a(SoundType.field_185851_d);
      this.func_149715_a(1.0F);
      BlockInit.BLOCKS.add(this);
      ItemInit.ITEMS.add((new ItemBlock(this)).setRegistryName(this.getRegistryName()));
   }

   public boolean func_180639_a(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      ItemStack held = playerIn.func_184586_b(hand);
      if (held.func_77973_b() == ItemInit.mazeToken) {
         if (!worldIn.field_72995_K) {
            BlockPos mazeStartPos = CelestialCoordinates.mazeReferencePos();
            int col = 29;
            int row = 29;
            MazeMap maze = new MazeMap(col, row);

            for(int c = 0; c < col; ++c) {
               for(int r = 0; r < row; ++r) {
                  BlockPos mazeReferencePos = mazeStartPos.func_177982_a(c, 0, r);
                  worldIn.func_175656_a(mazeReferencePos, BlockInit.blockTrack.func_176223_P());
                  worldIn.func_175698_g(mazeReferencePos.func_177984_a());
               }
            }

            for(int c = 0; c < col; ++c) {
               for(int r = 0; r < row; ++r) {
                  BlockPos mazeReferencePos = mazeStartPos.func_177982_a(c, 0, r);
                  if (c == 0 && r == 0) {
                     worldIn.func_175656_a(mazeReferencePos.func_177984_a(), BlockInit.guideBlock.func_176223_P());
                  } else if (c == col - 1 && r == row - 1) {
                     worldIn.func_175656_a(mazeReferencePos, BlockInit.blockTrackWin.func_176223_P());
                  } else if (maze.getNodeAtLocation(c, r).getType().equals("path") && maze.getNodeAtLocation(c, r).isVisited()) {
                     worldIn.func_175656_a(mazeReferencePos, BlockInit.blockTrack.func_176223_P());
                  } else if (maze.getNodeAtLocation(c, r).getType().equals("trigger") && maze.getNodeAtLocation(c, r).isVisited()) {
                     worldIn.func_175656_a(mazeReferencePos, BlockTrackTrigger.randomTriggerBlock(worldIn.field_73012_v).func_176223_P());
                  } else {
                     worldIn.func_175656_a(mazeReferencePos.func_177984_a(), BlockInit.trackWall.func_176223_P());
                  }
               }
            }

            worldIn.func_184133_a((EntityPlayer)null, pos, SoundInit.MAZE_BUILD, SoundCategory.MASTER, 1.0F, 1.0F);
         }

         held.func_190918_g(1);
      }

      return true;
   }
}
