package xol.lostinfinity.block.misc;

import java.util.ArrayList;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.DimensionType;
import net.minecraft.world.World;
import xol.lostinfinity.block.basic.BlockBasic;
import xol.lostinfinity.block.basic.ISpecialMurkMeta;
import xol.lostinfinity.init.DimensionInit;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;

public class BlockRiftEntangledTile extends BlockBasic implements ISpecialMurkMeta {
   public static final PropertyInteger AMOUNT = PropertyInteger.func_177719_a("amount", 0, 15);

   public BlockRiftEntangledTile(String name) {
      super(name);
   }

   public boolean func_180639_a(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      if (!worldIn.field_72995_K && playerIn.func_184586_b(hand).func_77973_b().equals(ItemInit.powerAnalyzer)) {
         if (worldIn.field_73011_w.func_186058_p() == DimensionInit.infiniteMurk) {
            int radius = 5;
            BlockPos zeroPos = null;

            label99:
            for(int i = -radius; i <= radius; ++i) {
               for(int j = -radius; j <= radius; ++j) {
                  BlockPos check = pos.func_177982_a(i, 0, j);
                  IBlockState checkState = worldIn.func_180495_p(check);
                  if (checkState.func_177230_c() instanceof BlockRiftEntangledTile && this.func_176201_c(checkState) == 0) {
                     zeroPos = check;
                     break label99;
                  }
               }
            }

            if (zeroPos != null) {
               ArrayList<Vec3i> positions = new ArrayList();
               positions.add(new Vec3i(0, 0, 1));
               positions.add(new Vec3i(0, 0, -1));
               positions.add(new Vec3i(1, 0, 0));
               positions.add(new Vec3i(-1, 0, 0));
               Vec3i dirRight = null;
               Vec3i dirDown = null;

               for(Vec3i position : positions) {
                  IBlockState checkState = worldIn.func_180495_p(zeroPos.func_177971_a(position));
                  if (checkState.func_177230_c() instanceof BlockRiftEntangledTile) {
                     if (this.func_176201_c(checkState) == 1 && dirRight == null) {
                        dirRight = position;
                     }

                     if (this.func_176201_c(checkState) == 4 && dirDown == null) {
                        dirDown = position;
                     }
                  }
               }

               boolean complete = true;
               int meta = 0;
               ArrayList<BlockPos> tiles = new ArrayList();

               label77:
               for(int i = 0; i < 4; ++i) {
                  for(int j = 0; j < 4; ++j) {
                     BlockPos check = zeroPos.func_177982_a(dirRight.func_177958_n() * j + dirDown.func_177958_n() * i, 0, dirRight.func_177952_p() * j + dirDown.func_177952_p() * i);
                     IBlockState checkState = worldIn.func_180495_p(check);
                     if (!(checkState.func_177230_c() instanceof BlockRiftEntangledTile)) {
                        complete = false;
                        break label77;
                     }

                     if (this.func_176201_c(checkState) != meta) {
                        complete = false;
                        break label77;
                     }

                     tiles.add(check);
                     ++meta;
                  }
               }

               if (complete) {
                  worldIn.func_184133_a((EntityPlayer)null, pos, SoundInit.MACHINE_CRAFT, SoundCategory.BLOCKS, 1.0F, 1.0F);
                  EntityItem item = new EntityItem(worldIn, (double)pos.func_177958_n(), (double)(pos.func_177956_o() + 2), (double)pos.func_177952_p(), new ItemStack(ItemInit.alignedDisc));
                  item.field_70159_w = (double)0.0F;
                  item.field_70181_x = (double)0.0F;
                  item.field_70179_y = (double)0.0F;
                  worldIn.func_72838_d(item);

                  for(BlockPos tilePos : tiles) {
                     worldIn.func_175698_g(tilePos);
                     World overworld = worldIn.func_73046_m().func_71218_a(0);
                     overworld.func_175698_g(tilePos);
                  }
               }
            }
         } else if (worldIn.field_73011_w.func_186058_p() == DimensionType.OVERWORLD) {
            int meta = this.func_176201_c(state);
            if (meta < 15) {
               ++meta;
            } else {
               meta = 0;
            }

            playerIn.func_145747_a(new TextComponentString(String.format("This block is showing: Tile %d", meta)));
            worldIn.func_175656_a(pos, this.func_176203_a(meta));
            worldIn.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187750_dc, SoundCategory.BLOCKS, 1.0F, 1.0F);
         }
      }

      return true;
   }

   public IBlockState func_180642_a(World worldIn, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer) {
      return this.func_176223_P().func_177226_a(AMOUNT, 0);
   }

   public IBlockState func_176203_a(int meta) {
      return this.func_176223_P().func_177226_a(AMOUNT, meta);
   }

   public int func_176201_c(IBlockState state) {
      return (Integer)state.func_177229_b(AMOUNT);
   }

   protected BlockStateContainer func_180661_e() {
      return new BlockStateContainer(this, new IProperty[]{AMOUNT});
   }

   public IBlockState getStateWithAmount(int amount) {
      return this.func_176223_P().func_177226_a(AMOUNT, amount);
   }

   public int getMurkMeta(IBlockState state) {
      int meta = this.func_176201_c(state);
      switch (meta) {
         case 0:
            return 13;
         case 1:
            return 6;
         case 2:
            return 11;
         case 3:
            return 15;
         case 4:
            return 5;
         case 5:
            return 0;
         case 6:
            return 3;
         case 7:
            return 12;
         case 8:
            return 1;
         case 9:
            return 7;
         case 10:
            return 14;
         case 11:
            return 2;
         case 12:
            return 8;
         case 13:
            return 4;
         case 14:
            return 9;
         case 15:
            return 10;
         default:
            return 0;
      }
   }
}
