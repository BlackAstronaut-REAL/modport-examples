package xol.lostinfinity.block.activator;

import java.util.ArrayList;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import xol.lostinfinity.block.basic.BlockBasic;
import xol.lostinfinity.block.tileentity.TileEntityPowerConduit;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;

public class BlockPowerConduit extends BlockBasic implements ITileEntityProvider {
   private static final Vec3i offset = new Vec3i(0, -2, 0);

   public BlockPowerConduit(String name) {
      super(name);
   }

   private boolean validInput(ItemStack stack) {
      return stack.func_77973_b().equals(ItemInit.blankOpticalDisc);
   }

   public boolean func_180639_a(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      if (!playerIn.func_70093_af()) {
         if (this.validInput(playerIn.func_184586_b(hand))) {
            if (!worldIn.field_72995_K) {
               this.reset(worldIn, pos, state, false);
            }

            playerIn.func_184586_b(hand).func_190918_g(1);
         } else if (!worldIn.field_72995_K) {
            BlockPos ref = pos.func_177971_a(offset);
            Vec3i dir = findTileDir(worldIn, ref);
            Vec3i upDir = new Vec3i(0, 0, 1);
            Vec3i leftDir = new Vec3i(1, 0, 0);
            if (dir.func_177958_n() < 0) {
               if (dir.func_177952_p() < 0) {
                  upDir = new Vec3i(0, 0, -1);
                  leftDir = new Vec3i(-1, 0, 0);
               } else {
                  upDir = new Vec3i(-1, 0, 0);
                  leftDir = new Vec3i(0, 0, 1);
               }
            } else if (dir.func_177952_p() < 0) {
               upDir = new Vec3i(1, 0, 0);
               leftDir = new Vec3i(0, 0, -1);
            }

            ref = ref.func_177971_a(dir);
            int upCount = 0;

            for(BlockPos temp = ref; worldIn.func_180495_p(temp).func_177230_c().equals(BlockInit.powerNodule); temp = ref.func_177982_a(upDir.func_177958_n() * upCount, 0, upDir.func_177952_p() * upCount)) {
               ++upCount;
            }

            int leftCount = 0;

            for(BlockPos var22 = ref; worldIn.func_180495_p(var22).func_177230_c().equals(BlockInit.powerNodule); var22 = ref.func_177982_a(leftDir.func_177958_n() * leftCount, 0, leftDir.func_177952_p() * leftCount)) {
               ++leftCount;
            }

            boolean reachedEnd = false;
            BlockPos lastRow = ref.func_177982_a(upDir.func_177958_n() * (upCount - 1), 0, upDir.func_177952_p() * (upCount - 1));

            for(int i = 0; i < leftCount; ++i) {
               BlockPos check = lastRow.func_177982_a(leftDir.func_177958_n() * i, 0, leftDir.func_177952_p() * i);
               if (BlockInit.powerNodule.func_176201_c(worldIn.func_180495_p(check)) == 3) {
                  reachedEnd = true;
                  break;
               }
            }

            if (reachedEnd) {
               EntityItem item = new EntityItem(worldIn, (double)pos.func_177958_n(), (double)(pos.func_177956_o() + 2), (double)pos.func_177952_p(), new ItemStack(ItemInit.powerControlDisc, 1));
               item.field_70159_w = (double)0.0F;
               item.field_70181_x = (double)0.0F;
               item.field_70179_y = (double)0.0F;
               worldIn.func_72838_d(item);
               this.reset(worldIn, pos, state, true);
            }
         }
      }

      return true;
   }

   private void reset(World worldIn, BlockPos pos, IBlockState state, boolean end) {
      BlockPos ref = pos.func_177971_a(offset);
      Vec3i dir = findTileDir(worldIn, ref);
      Vec3i upDir = new Vec3i(0, 0, 1);
      Vec3i leftDir = new Vec3i(1, 0, 0);
      if (dir.func_177958_n() < 0) {
         if (dir.func_177952_p() < 0) {
            upDir = new Vec3i(0, 0, -1);
            leftDir = new Vec3i(-1, 0, 0);
         } else {
            upDir = new Vec3i(-1, 0, 0);
            leftDir = new Vec3i(0, 0, 1);
         }
      } else if (dir.func_177952_p() < 0) {
         upDir = new Vec3i(1, 0, 0);
         leftDir = new Vec3i(0, 0, -1);
      }

      ref = ref.func_177971_a(dir);
      int upCount = 11;
      int leftCount = 11;
      ArrayList<BlockPos> tiles = new ArrayList();
      boolean foundAllTiles = true;

      for(int i = 0; i < upCount; ++i) {
         for(int j = 0; j < leftCount; ++j) {
            BlockPos tile = ref.func_177982_a(upDir.func_177958_n() * i + leftDir.func_177958_n() * j, 0, upDir.func_177952_p() * i + leftDir.func_177952_p() * j);
            worldIn.func_175656_a(tile, BlockInit.powerNodule.func_176203_a(0));
            tiles.add(tile);
         }
      }

      if (foundAllTiles && worldIn.func_180495_p(pos).func_177230_c() instanceof BlockPowerConduit) {
         TileEntity tileEntity = worldIn.func_175625_s(pos);
         if (tileEntity != null && tileEntity instanceof TileEntityPowerConduit) {
            TileEntityPowerConduit TE = (TileEntityPowerConduit)tileEntity;
            TE.setDirs(upDir, leftDir);
            TE.setTiles(tiles);
            TE.reset(upCount, leftCount);
            if (end) {
               TE.endGame();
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
         if (worldIn.func_180495_p(pos.func_177971_a(dir)).func_177230_c().equals(BlockInit.powerNodule)) {
            return dir;
         }
      }

      return null;
   }

   public TileEntity func_149915_a(World worldIn, int meta) {
      return null;
   }

   public boolean func_149716_u() {
      return true;
   }

   public TileEntity createTileEntity(World world, IBlockState state) {
      return new TileEntityPowerConduit();
   }
}
