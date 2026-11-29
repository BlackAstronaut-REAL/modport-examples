package xol.lostinfinity.block.activator;

import java.util.ArrayList;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import xol.lostinfinity.block.basic.BlockBasic;
import xol.lostinfinity.block.tileentity.TileEntityMelodicSequencer;
import xol.lostinfinity.init.BlockInit;

public class BlockMelodyButton extends BlockBasic {
   public static final PropertyInteger AMOUNT = PropertyInteger.func_177719_a("amount", 0, 4);

   public BlockMelodyButton(String name) {
      super(name);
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

   public boolean func_180639_a(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      if (!worldIn.field_72995_K && !playerIn.func_70093_af()) {
         boolean played = false;
         int radius = 7;
         Vec3i offset = new Vec3i(0, 2, 0);

         for(int i = -radius; i <= radius; ++i) {
            for(int k = -radius; k <= radius; ++k) {
               BlockPos check = new BlockPos(pos.func_177971_a(offset).func_177982_a(i, 0, k));
               IBlockState checkState = worldIn.func_180495_p(check);
               Block checkBlock = checkState.func_177230_c();
               if (checkBlock == BlockInit.melodicSequencer) {
                  TileEntity tileEntity = worldIn.func_175625_s(check);
                  if (tileEntity != null && tileEntity instanceof TileEntityMelodicSequencer) {
                     TileEntityMelodicSequencer sequencer = (TileEntityMelodicSequencer)tileEntity;
                     int meta = this.func_176201_c(state);
                     played = sequencer.playNote(meta, pos, playerIn);
                  }
               }
            }
         }

         if (!played) {
            int meta = this.func_176201_c(state);
            ArrayList<SoundEvent> notes = TileEntityMelodicSequencer.getNotes();
            if (notes.size() > meta) {
               worldIn.func_184133_a((EntityPlayer)null, pos, (SoundEvent)notes.get(meta), SoundCategory.BLOCKS, 0.8F, 1.0F);
            }
         }
      }

      return true;
   }
}
