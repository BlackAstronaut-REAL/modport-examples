package xol.lostinfinity.block.activator;

import java.util.ArrayList;
import net.minecraft.block.Block;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import xol.lostinfinity.block.basic.BlockBasic;
import xol.lostinfinity.block.tileentity.TileEntityAncientSymbolInterpreter;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;

public class BlockAncientSymbolInterpreter extends BlockBasic implements ITileEntityProvider {
   public BlockAncientSymbolInterpreter(String name) {
      super(name);
   }

   private boolean validInput(ItemStack stack) {
      return stack.func_77973_b().equals(ItemInit.magicalBook);
   }

   public boolean func_180639_a(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      if (!playerIn.func_70093_af()) {
         if (this.validInput(playerIn.func_184586_b(hand))) {
            if (!worldIn.field_72995_K) {
               this.reset(worldIn, pos, state);
            }

            playerIn.func_184586_b(hand).func_190918_g(1);
         } else if (!worldIn.field_72995_K) {
            BlockPos ref = pos.func_177982_a(0, -3, 0);
            Vec3i dir = findTileDir(worldIn, ref);
            int xDir = dir.func_177958_n();
            int zDir = dir.func_177952_p();
            ref = ref.func_177971_a(dir);
            int count = 0;

            for(BlockPos temp = ref; worldIn.func_180495_p(temp).func_177230_c().equals(BlockInit.ancientSymbol); temp = ref.func_177982_a(xDir * count, 0, 0)) {
               ++count;
            }

            int dimension = count + 1;
            boolean allFlipped = true;

            label40:
            for(int i = 0; i < dimension; ++i) {
               for(int j = 0; j < dimension; ++j) {
                  BlockPos tile = ref.func_177982_a(xDir * i, 0, zDir * j);
                  IBlockState tileState = worldIn.func_180495_p(tile);
                  Block block = tileState.func_177230_c();
                  if (block instanceof BlockAncientSymbol) {
                     int meta = ((BlockAncientSymbol)block).func_176201_c(tileState);
                     if (meta == 0) {
                        allFlipped = false;
                        break label40;
                     }
                  }
               }
            }

            if (allFlipped) {
               worldIn.func_184133_a((EntityPlayer)null, pos.func_177984_a(), SoundInit.CHIP_FORMAT, SoundCategory.BLOCKS, 2.0F, 1.0F);
               EntityItem item = new EntityItem(worldIn, (double)pos.func_177958_n(), (double)(pos.func_177956_o() + 2), (double)pos.func_177952_p(), new ItemStack(ItemInit.bookOfTranslation, 1));
               item.field_70159_w = (double)0.0F;
               item.field_70181_x = (double)0.0F;
               item.field_70179_y = (double)0.0F;
               worldIn.func_72838_d(item);
               this.reset(worldIn, pos, state);
            }
         }
      }

      return true;
   }

   private void reset(World worldIn, BlockPos pos, IBlockState state) {
      BlockPos ref = pos.func_177982_a(0, -3, 0);
      Vec3i dir = findTileDir(worldIn, ref);
      int xDir = dir.func_177958_n();
      int zDir = dir.func_177952_p();
      ref = ref.func_177971_a(dir);
      int count = 0;

      for(BlockPos temp = ref; worldIn.func_180495_p(temp).func_177230_c().equals(BlockInit.ancientSymbol); temp = ref.func_177982_a(xDir * count, 0, 0)) {
         ++count;
      }

      int dimension = count + 1;
      ArrayList<BlockPos> tiles = new ArrayList();
      boolean foundAllTiles = true;

      for(int i = 0; i < dimension; ++i) {
         for(int j = 0; j < dimension; ++j) {
            BlockPos tile = ref.func_177982_a(xDir * i, 0, zDir * j);
            if (worldIn.func_180495_p(tile).func_177230_c().equals(BlockInit.ancientSymbol)) {
               worldIn.func_175656_a(tile, BlockInit.ancientSymbol.func_176203_a(0));
               tiles.add(tile);
            }
         }
      }

      if (foundAllTiles && worldIn.func_180495_p(pos).func_177230_c() instanceof BlockAncientSymbolInterpreter) {
         TileEntity tileEntity = worldIn.func_175625_s(pos);
         if (tileEntity != null && tileEntity instanceof TileEntityAncientSymbolInterpreter) {
            TileEntityAncientSymbolInterpreter TE = (TileEntityAncientSymbolInterpreter)tileEntity;
            TE.setDir(dir);
            TE.setTiles(tiles);
            TE.reset(dimension);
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
         if (worldIn.func_180495_p(pos.func_177971_a(dir)).func_177230_c().equals(BlockInit.ancientSymbol)) {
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
      return new TileEntityAncientSymbolInterpreter();
   }
}
