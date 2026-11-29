package xol.lostinfinity.block.activator;

import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.block.basic.BlockBasicRotational;
import xol.lostinfinity.block.tileentity.TileEntityLightEmitter;
import xol.lostinfinity.init.SoundInit;

public class BlockLightEmitter extends BlockBasicRotational implements ITileEntityProvider {
   public BlockLightEmitter(String name) {
      super(name);
      this.func_149715_a(1.0F);
   }

   public IBlockState getStateNextRotation(IBlockState state) {
      EnumFacing facing = (EnumFacing)state.func_177229_b(field_185512_D);
      switch (facing) {
         case NORTH:
            return this.func_176223_P().func_177226_a(field_185512_D, EnumFacing.EAST);
         case EAST:
            return this.func_176223_P().func_177226_a(field_185512_D, EnumFacing.SOUTH);
         case SOUTH:
            return this.func_176223_P().func_177226_a(field_185512_D, EnumFacing.WEST);
         case WEST:
            return this.func_176223_P().func_177226_a(field_185512_D, EnumFacing.NORTH);
         default:
            return state;
      }
   }

   public IBlockState getStateWithFacing(EnumFacing facing) {
      return this.func_176223_P().func_177226_a(field_185512_D, facing);
   }

   public Vec3d getBeamDir(IBlockState state) {
      EnumFacing facing = (EnumFacing)state.func_177229_b(field_185512_D);
      switch (facing) {
         case NORTH:
            return new Vec3d((double)0.0F, (double)0.0F, (double)-1.0F);
         case EAST:
            return new Vec3d((double)1.0F, (double)0.0F, (double)0.0F);
         case SOUTH:
            return new Vec3d((double)0.0F, (double)0.0F, (double)1.0F);
         case WEST:
            return new Vec3d((double)-1.0F, (double)0.0F, (double)0.0F);
         default:
            return new Vec3d((double)0.0F, (double)0.0F, (double)-1.0F);
      }
   }

   public boolean func_180639_a(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      if (!worldIn.field_72995_K) {
         worldIn.func_175656_a(pos, this.getStateNextRotation(state));
         worldIn.func_184133_a((EntityPlayer)null, pos, SoundInit.GEAR_MACHINE, SoundCategory.BLOCKS, 0.75F, 0.8F + 0.4F * worldIn.field_73012_v.nextFloat());
      }

      return true;
   }

   public TileEntity createTileEntity(World world, IBlockState state) {
      return new TileEntityLightEmitter();
   }

   public boolean hasTileEntity(IBlockState state) {
      return true;
   }

   private TileEntityLightEmitter getTE(World world, BlockPos pos) {
      return (TileEntityLightEmitter)world.func_175625_s(pos);
   }

   public TileEntity func_149915_a(World worldIn, int meta) {
      return null;
   }
}
