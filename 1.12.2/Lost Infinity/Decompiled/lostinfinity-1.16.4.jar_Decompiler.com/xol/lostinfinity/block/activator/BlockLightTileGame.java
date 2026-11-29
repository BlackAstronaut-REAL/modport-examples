package xol.lostinfinity.block.activator;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.block.basic.BlockBasic;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.dimension.data.LightTileMap;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;

public class BlockLightTileGame extends BlockBasic {
   public BlockLightTileGame(String name) {
      super(name);
   }

   public boolean func_180639_a(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      boolean isCrafter = false;
      if (worldIn.func_180495_p(pos).func_177230_c() == BlockInit.highPoweredCharger) {
         isCrafter = true;
      }

      if (!playerIn.func_70093_af()) {
         int col = 9;
         int row = 9;
         int checkoffset = isCrafter ? 2 : 1;
         boolean downX = true;
         boolean downZ = true;

         for(int i = 0; i < 4; ++i) {
            int checkX = -checkoffset + i % 2 * checkoffset * 2;
            int checkZ = -checkoffset + MathHelper.func_76141_d((float)(i / 2)) * checkoffset * 2;
            BlockPos checkPos = new BlockPos(pos.func_177982_a(checkX, 0, checkZ));
            if (worldIn.func_180495_p(checkPos).func_177230_c() instanceof BlockLightTile) {
               if (checkX > 0) {
                  downX = false;
               }

               if (checkZ > 0) {
                  downZ = false;
               }
               break;
            }
         }

         BlockPos gridStart = pos.func_177982_a(downX ? -8 - checkoffset : checkoffset, 0, downZ ? -8 - checkoffset : checkoffset);
         if (!isCrafter) {
            if (!worldIn.field_72995_K) {
               LightTileMap lightTileMap = new LightTileMap(col, row, 10);

               for(int c = 0; c < col; ++c) {
                  for(int r = 0; r < row; ++r) {
                     if (lightTileMap.getNodeAtLocation(c, r).isLit()) {
                        worldIn.func_175656_a(gridStart.func_177982_a(c, 0, r), BlockInit.lightTileLit.func_176223_P());
                     } else {
                        worldIn.func_175656_a(gridStart.func_177982_a(c, 0, r), BlockInit.lightTileDark.func_176223_P());
                     }
                  }
               }
            }
         } else if (playerIn.func_184586_b(hand).func_77973_b().equals(ItemInit.superchargedCell)) {
            boolean allLit = true;

            label95:
            for(int c = 0; c < col; ++c) {
               for(int r = 0; r < row; ++r) {
                  if (worldIn.func_180495_p(gridStart.func_177982_a(c, 0, r)).func_177230_c() == BlockInit.lightTileDark) {
                     allLit = false;
                     break label95;
                  }
               }
            }

            if (allLit) {
               if (!worldIn.field_72995_K) {
                  EntityItem cellItem = new EntityItem(worldIn, (double)pos.func_177958_n(), (double)(pos.func_177956_o() + 2), (double)pos.func_177952_p(), new ItemStack(ItemInit.overchargedCell));
                  cellItem.field_70159_w = (double)0.0F;
                  cellItem.field_70181_x = (double)0.0F;
                  cellItem.field_70179_y = (double)0.0F;
                  worldIn.func_72838_d(cellItem);
                  worldIn.func_184133_a((EntityPlayer)null, pos.func_177984_a(), SoundInit.SPECIAL_CRAFT, SoundCategory.BLOCKS, 2.0F, 1.0F);

                  for(int c = 0; c < col; ++c) {
                     for(int r = 0; r < row; ++r) {
                        worldIn.func_175656_a(gridStart.func_177982_a(c, 0, r), BlockInit.lightTileDark.func_176223_P());
                     }
                  }
               }

               playerIn.func_184586_b(hand).func_190918_g(1);
            } else if (!worldIn.field_72995_K) {
               playerIn.func_145747_a(new TextComponentString(TextFmt.Red + "Light tiles not all lit or missing."));
            }
         }
      }

      return true;
   }
}
