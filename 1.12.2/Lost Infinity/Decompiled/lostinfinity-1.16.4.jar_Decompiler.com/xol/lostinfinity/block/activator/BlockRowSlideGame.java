package xol.lostinfinity.block.activator;

import java.util.ArrayList;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import scala.util.Random;
import xol.lostinfinity.block.basic.BlockBasic;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;

public class BlockRowSlideGame extends BlockBasic {
   public BlockRowSlideGame(String name) {
      super(name);
   }

   private boolean validInput(ItemStack stack) {
      return stack.func_77973_b().equals(ItemInit.holotronDisc);
   }

   public boolean func_180639_a(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      if (!playerIn.func_70093_af()) {
         if (this.validInput(playerIn.func_184586_b(hand))) {
            if (!worldIn.field_72995_K && this.validInput(playerIn.func_184586_b(hand))) {
               this.reset(worldIn, pos, state, playerIn, hand, facing, hitX, hitY, hitZ);
            }

            playerIn.func_184586_b(hand).func_190918_g(1);
         } else if (!worldIn.field_72995_K) {
            BlockPos ref = pos.func_177982_a(0, 0, 0);
            Vec3i dir = findTileDir(worldIn, ref);
            int dirX = dir.func_177958_n();
            int dirZ = dir.func_177952_p();
            ref = ref.func_177971_a(dir);
            int count = 0;

            for(BlockPos temp = ref; worldIn.func_180495_p(temp).func_177230_c().equals(BlockInit.rowSlideTile); temp = ref.func_177982_a(dirX * count, 0, 0)) {
               ++count;
            }

            int dimension = count;
            boolean flag = true;
            int meta1 = BlockInit.rowSlideTile.func_176201_c(worldIn.func_180495_p(ref));

            for(int c = 1; c < dimension / 2; ++c) {
               for(int r = 1; r < dimension / 2; ++r) {
                  if (BlockInit.rowSlideTile.func_176201_c(worldIn.func_180495_p(ref.func_177982_a(dirX * c, 0, dirZ * r))) != meta1) {
                     flag = false;
                     break;
                  }
               }
            }

            int meta2 = BlockInit.rowSlideTile.func_176201_c(worldIn.func_180495_p(ref.func_177982_a(dirX * (dimension / 2), 0, 0)));

            for(int c = dimension / 2 + 1; c < dimension; ++c) {
               for(int r = 1; r < dimension / 2; ++r) {
                  if (BlockInit.rowSlideTile.func_176201_c(worldIn.func_180495_p(ref.func_177982_a(dirX * c, 0, dirZ * r))) != meta2) {
                     flag = false;
                     break;
                  }
               }
            }

            int meta3 = BlockInit.rowSlideTile.func_176201_c(worldIn.func_180495_p(ref.func_177982_a(dirX * (dimension / 2), 0, dirZ * (dimension / 2))));

            for(int c = dimension / 2 + 1; c < dimension; ++c) {
               for(int r = dimension / 2 + 1; r < dimension; ++r) {
                  if (BlockInit.rowSlideTile.func_176201_c(worldIn.func_180495_p(ref.func_177982_a(dirX * c, 0, dirZ * r))) != meta3) {
                     flag = false;
                     break;
                  }
               }
            }

            int meta4 = BlockInit.rowSlideTile.func_176201_c(worldIn.func_180495_p(ref.func_177982_a(0, 0, dirZ * (dimension / 2))));

            for(int c = 1; c < dimension / 2; ++c) {
               for(int r = dimension / 2 + 1; r < dimension; ++r) {
                  if (BlockInit.rowSlideTile.func_176201_c(worldIn.func_180495_p(ref.func_177982_a(dirX * c, 0, dirZ * r))) != meta4) {
                     flag = false;
                     break;
                  }
               }
            }

            if (meta1 == meta2 || meta1 == meta3 || meta1 == meta4) {
               flag = false;
            }

            if (flag) {
               EntityItem item = new EntityItem(worldIn, (double)pos.func_177958_n(), (double)(pos.func_177956_o() + 2), (double)pos.func_177952_p(), new ItemStack(ItemInit.astralPlaneAnalyzer));
               item.field_70159_w = (double)0.0F;
               item.field_70181_x = (double)0.0F;
               item.field_70179_y = (double)0.0F;
               worldIn.func_72838_d(item);
               this.reset(worldIn, pos, state, playerIn, hand, facing, hitX, hitY, hitZ);
            }
         }
      }

      return true;
   }

   private void reset(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      BlockPos ref = pos.func_177982_a(0, 0, 0);
      Vec3i dir = findTileDir(worldIn, ref);
      int dirX = dir.func_177958_n();
      int dirZ = dir.func_177952_p();
      int maxRolls = 8;
      int count = 0;
      ref = ref.func_177971_a(dir);

      for(BlockPos temp = ref; worldIn.func_180495_p(temp).func_177230_c().equals(BlockInit.rowSlideTile); temp = ref.func_177982_a(dirX * count, 0, 0)) {
         ++count;
      }

      int dimension = count;

      for(int c = 0; c < dimension / 2; ++c) {
         for(int r = 0; r < dimension / 2; ++r) {
            if (worldIn.func_180495_p(ref.func_177982_a(dirX * c, 0, dirZ * r)).func_177230_c() instanceof BlockRowSlideTile) {
               worldIn.func_175656_a(ref.func_177982_a(dirX * c, 0, dirZ * r), BlockInit.rowSlideTile.func_176203_a(0));
            }
         }
      }

      for(int c = dimension / 2; c < dimension; ++c) {
         for(int r = 0; r < dimension / 2; ++r) {
            if (worldIn.func_180495_p(ref.func_177982_a(dirX * c, 0, dirZ * r)).func_177230_c() instanceof BlockRowSlideTile) {
               worldIn.func_175656_a(ref.func_177982_a(dirX * c, 0, dirZ * r), BlockInit.rowSlideTile.func_176203_a(1));
            }
         }
      }

      for(int c = 0; c < dimension / 2; ++c) {
         for(int r = dimension / 2; r < dimension; ++r) {
            if (worldIn.func_180495_p(ref.func_177982_a(dirX * c, 0, dirZ * r)).func_177230_c() instanceof BlockRowSlideTile) {
               worldIn.func_175656_a(ref.func_177982_a(dirX * c, 0, dirZ * r), BlockInit.rowSlideTile.func_176203_a(2));
            }
         }
      }

      for(int c = dimension / 2; c < dimension; ++c) {
         for(int r = dimension / 2; r < dimension; ++r) {
            if (worldIn.func_180495_p(ref.func_177982_a(dirX * c, 0, dirZ * r)).func_177230_c() instanceof BlockRowSlideTile) {
               worldIn.func_175656_a(ref.func_177982_a(dirX * c, 0, dirZ * r), BlockInit.rowSlideTile.func_176203_a(3));
            }
         }
      }

      Random rand = new Random();

      for(int x = 1; x < dimension + 1; ++x) {
         int iterations = rand.nextInt(maxRolls);
         if (iterations > 0) {
            Block block = worldIn.func_180495_p(pos.func_177982_a(dirX * x, 0, 0)).func_177230_c();
            if (block instanceof BlockRowSlideButton) {
               for(int i = 0; i <= iterations; ++i) {
                  ((BlockRowSlideButton)block).func_180639_a(worldIn, pos.func_177982_a(dirX * x, 0, 0), state, playerIn, hand, facing, hitX, hitY, hitZ);
               }
            }
         }
      }

      for(int z = 1; z < dimension + 1; ++z) {
         int iterations = rand.nextInt(maxRolls);
         if (iterations > 0) {
            Block block = worldIn.func_180495_p(pos.func_177982_a(0, 0, dirZ * z)).func_177230_c();
            if (block instanceof BlockRowSlideButton) {
               for(int i = 0; i <= iterations; ++i) {
                  ((BlockRowSlideButton)block).func_180639_a(worldIn, pos.func_177982_a(0, 0, dirZ * z), state, playerIn, hand, facing, hitX, hitY, hitZ);
               }
            }
         }
      }

   }

   private static Vec3i findTileDir(World worldIn, BlockPos pos) {
      ArrayList<Vec3i> dirs = new ArrayList();
      dirs.add(new Vec3i(1, 0, 1));
      dirs.add(new Vec3i(-1, 0, 1));
      dirs.add(new Vec3i(1, 0, -1));
      dirs.add(new Vec3i(-1, 0, -1));

      for(Vec3i dir : dirs) {
         if (worldIn.func_180495_p(pos.func_177971_a(dir)).func_177230_c() instanceof BlockRowSlideTile) {
            return dir;
         }
      }

      return null;
   }
}
