package xol.lostinfinity.block.activator;

import java.util.ArrayList;
import java.util.Random;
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
import xol.lostinfinity.block.basic.BlockBasic;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;

public class BlockRingGame extends BlockBasic {
   public BlockRingGame(String name) {
      super(name);
   }

   private boolean validInput(ItemStack stack) {
      return stack.func_77973_b().equals(ItemInit.highToleranceWire);
   }

   public boolean func_180639_a(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      if (!playerIn.func_70093_af()) {
         if (this.validInput(playerIn.func_184586_b(hand))) {
            if (!worldIn.field_72995_K) {
               this.reset(worldIn, pos, state, playerIn, hand, facing, hitX, hitY, hitZ);
            }

            playerIn.func_184586_b(hand).func_190918_g(1);
         } else if (!worldIn.field_72995_K) {
            BlockPos ref = pos.func_177982_a(0, -2, 0);
            Vec3i dir = findTileDir(worldIn, ref);
            int xDir = dir.func_177958_n();
            int zDir = dir.func_177952_p();
            int count = 0;
            ref = ref.func_177971_a(dir);

            for(BlockPos temp = ref; worldIn.func_180495_p(temp).func_177230_c().equals(BlockInit.ringTile); temp = ref.func_177982_a(xDir * count, 0, 0)) {
               ++count;
            }

            int dimension = count;
            boolean flag = true;

            for(int i = 0; i < dimension; ++i) {
               for(int j = 0; j < dimension; ++j) {
                  BlockPos tile = ref.func_177982_a(xDir * i, 0, zDir * j);
                  if (!worldIn.func_180495_p(tile).equals(BlockInit.ringTile.func_176203_a(1))) {
                     flag = false;
                     break;
                  }
               }
            }

            if (flag) {
               EntityItem item = new EntityItem(worldIn, (double)pos.func_177958_n(), (double)(pos.func_177956_o() + 2), (double)pos.func_177952_p(), new ItemStack(ItemInit.highSpeedWire, 1));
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
      BlockPos ref = pos.func_177982_a(0, -2, 0);
      Vec3i dir = findTileDir(worldIn, ref);
      int xDir = dir.func_177958_n();
      int zDir = dir.func_177952_p();
      int iterations = 10;
      ref = ref.func_177971_a(dir);
      int count = 0;

      for(BlockPos temp = ref; worldIn.func_180495_p(temp).func_177230_c().equals(BlockInit.ringTile); temp = ref.func_177982_a(xDir * count, 0, 0)) {
         ++count;
      }

      int dimension = count;

      for(int i = 0; i < dimension; ++i) {
         for(int j = 0; j < dimension; ++j) {
            BlockPos tile = ref.func_177982_a(xDir * i, 0, zDir * j);
            if (worldIn.func_180495_p(tile).func_177230_c().equals(BlockInit.ringTile)) {
               worldIn.func_175656_a(tile, BlockInit.ringTile.func_176203_a(1));
            }
         }
      }

      Random rand = new Random();

      for(int k = 0; k < iterations; ++k) {
         int randx = rand.nextInt(dimension);
         int randz = rand.nextInt(dimension);
         BlockPos tile = ref.func_177982_a(xDir * randx, 0, zDir * randz);
         if (worldIn.func_180495_p(tile).func_177230_c().equals(BlockInit.ringTile)) {
            ((BlockRingTile)worldIn.func_180495_p(tile).func_177230_c()).func_180639_a(worldIn, tile, state, playerIn, hand, facing, hitX, hitY, hitZ);
         }
      }

      for(int x = 1; x < dimension + 1; ++x) {
         if (iterations > 0) {
            Block block = worldIn.func_180495_p(pos.func_177982_a(xDir * x, 0, 0)).func_177230_c();
            if (block instanceof BlockRowSlideButton) {
               for(int i = 0; i <= iterations; ++i) {
                  ((BlockRingSlideButton)block).func_180639_a(worldIn, pos.func_177982_a(xDir * x, 0, 0), state, playerIn, hand, facing, hitX, hitY, hitZ);
               }
            }
         }
      }

      for(int z = 1; z < dimension + 1; ++z) {
         if (iterations > 0) {
            Block block = worldIn.func_180495_p(pos.func_177982_a(0, 0, zDir * z)).func_177230_c();
            if (block instanceof BlockRowSlideButton) {
               for(int i = 0; i <= iterations; ++i) {
                  ((BlockRingSlideButton)block).func_180639_a(worldIn, pos.func_177982_a(0, 0, zDir * z), state, playerIn, hand, facing, hitX, hitY, hitZ);
               }
            }
         }
      }

   }

   private static Vec3i findTileDir(World worldIn, BlockPos pos) {
      ArrayList<Vec3i> dirs = new ArrayList();
      dirs.add(new Vec3i(1, 0, 1));
      dirs.add(new Vec3i(-1, 0, 1));
      dirs.add(new Vec3i(-1, 0, -1));
      dirs.add(new Vec3i(1, 0, -1));

      for(Vec3i dir : dirs) {
         if (worldIn.func_180495_p(pos.func_177971_a(dir)).func_177230_c().equals(BlockInit.ringTile)) {
            return dir;
         }
      }

      return null;
   }
}
