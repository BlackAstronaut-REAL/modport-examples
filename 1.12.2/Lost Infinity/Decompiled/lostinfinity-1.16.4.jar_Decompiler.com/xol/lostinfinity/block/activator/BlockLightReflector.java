package xol.lostinfinity.block.activator;

import java.util.ArrayList;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.block.basic.BlockBasicRotational;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.init.TabsInit;

public class BlockLightReflector extends BlockBasicRotational {
   public BlockLightReflector(String name) {
      this(name, 60.0F, Material.field_151576_e);
      this.func_149715_a(0.7F);
   }

   public BlockLightReflector(String name, float hardness, Material material) {
      this(name, hardness, material, TabsInit.TAB_BLOCKS);
   }

   public BlockLightReflector(String name, float hardness, Material material, CreativeTabs tab) {
      super(name, hardness, material, tab);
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

   public boolean func_180639_a(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      if (!worldIn.field_72995_K) {
         worldIn.func_175656_a(pos, this.getStateNextRotation(state));
         worldIn.func_184133_a((EntityPlayer)null, pos, SoundInit.GEAR_MACHINE, SoundCategory.BLOCKS, 0.75F, 0.8F + 0.4F * worldIn.field_73012_v.nextFloat());
      }

      return true;
   }

   public IBlockState getStateWithFacing(EnumFacing facing) {
      return this.func_176223_P().func_177226_a(field_185512_D, facing);
   }

   public ArrayList<Vec3d> getBeamDirs(IBlockState state) {
      EnumFacing facing = (EnumFacing)state.func_177229_b(field_185512_D);
      ArrayList<Vec3d> beamDirs = new ArrayList();
      switch (facing) {
         case NORTH:
            beamDirs.add(new Vec3d((double)0.0F, (double)0.0F, (double)-1.0F));
            beamDirs.add(new Vec3d((double)1.0F, (double)0.0F, (double)0.0F));
            break;
         case EAST:
            beamDirs.add(new Vec3d((double)1.0F, (double)0.0F, (double)0.0F));
            beamDirs.add(new Vec3d((double)0.0F, (double)0.0F, (double)1.0F));
            break;
         case SOUTH:
            beamDirs.add(new Vec3d((double)0.0F, (double)0.0F, (double)1.0F));
            beamDirs.add(new Vec3d((double)-1.0F, (double)0.0F, (double)0.0F));
            break;
         case WEST:
            beamDirs.add(new Vec3d((double)-1.0F, (double)0.0F, (double)0.0F));
            beamDirs.add(new Vec3d((double)0.0F, (double)0.0F, (double)-1.0F));
            break;
         default:
            beamDirs.add(new Vec3d((double)0.0F, (double)0.0F, (double)-1.0F));
            beamDirs.add(new Vec3d((double)1.0F, (double)0.0F, (double)0.0F));
      }

      return beamDirs;
   }
}
