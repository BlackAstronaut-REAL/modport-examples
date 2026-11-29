package xol.lostinfinity.block.harvest;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xol.lostinfinity.block.activator.BlockRadionPillar;
import xol.lostinfinity.block.basic.BlockBasicBoolState;
import xol.lostinfinity.init.SoundInit;

public class BlockRadionOre extends BlockBasicBoolState {
   private static final boolean DEBUG = true;

   public BlockRadionOre(String name) {
      super(name);
      this.func_149675_a(true);
      this.func_149711_c(3.0F);
      this.func_149752_b(5.0F);
   }

   public void func_180650_b(World world, BlockPos pos, IBlockState state, Random rand) {
      if (!world.field_72995_K) {
         int range = 3;

         for(BlockPos nearpos : BlockPos.func_177980_a(pos.func_177982_a(-range, -range, -range), pos.func_177982_a(range, range, range))) {
            if (world.func_180495_p(nearpos).func_177230_c() instanceof BlockRadionOre && world.field_73012_v.nextBoolean()) {
               IBlockState nearState = world.func_180495_p(nearpos);
               int meta = this.func_176201_c(nearState);
               if (meta == 0) {
                  world.func_175656_a(nearpos, this.func_176203_a(1));
               } else {
                  world.func_175656_a(nearpos, this.func_176203_a(0));
               }
            }
         }
      }

   }

   public Item func_180660_a(IBlockState state, Random rand, int fortune) {
      return ItemStack.field_190927_a.func_77973_b();
   }

   public void func_176206_d(World worldIn, BlockPos pos, IBlockState state) {
      if (!worldIn.field_72995_K && !worldIn.func_184137_a((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), (double)15.0F, false).func_184812_l_()) {
         worldIn.func_175656_a(pos, this.func_176203_a(0));
         if (this.func_176201_c(state) == 1) {
            int range = 15;

            for(BlockPos nearPos : BlockPos.func_177980_a(pos.func_177982_a(-range, -range, -range), pos.func_177982_a(range, range, range))) {
               if (worldIn.func_180495_p(nearPos).func_177230_c() instanceof BlockRadionPillar && worldIn.func_180495_p(nearPos).func_177230_c().func_176201_c(worldIn.func_180495_p(nearPos)) == 0) {
                  System.out.println("RadionOre destroyed, charging RadionPillar at " + nearPos);
                  BlockRadionPillar pillarBlock = (BlockRadionPillar)worldIn.func_180495_p(nearPos).func_177230_c();
                  pillarBlock.lightUpPillarSegment(worldIn, nearPos);
                  break;
               }
            }
         }
      }

      if (worldIn.field_72995_K && this.func_176201_c(state) == 1) {
         EntityPlayer player = worldIn.func_184137_a((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), (double)15.0F, false);
         EnumFacing facing = player.func_174811_aO();
         player.func_184185_a(SoundInit.ORE_LIGHT, 0.5F, 1.0F + (worldIn.field_73012_v.nextFloat() - worldIn.field_73012_v.nextFloat()) * 0.2F);
         double centerX = (double)pos.func_177958_n() + (double)0.5F;
         double centerY = (double)pos.func_177956_o() + (double)0.5F;
         double centerZ = (double)pos.func_177952_p() + (double)0.5F;
         switch (facing) {
            case NORTH:
               for(int i = 0; i < 15; ++i) {
                  double offSetX = worldIn.field_73012_v.nextBoolean() ? worldIn.field_73012_v.nextDouble() % 0.8 : -(worldIn.field_73012_v.nextDouble() % 0.8);
                  double offsetY = worldIn.field_73012_v.nextBoolean() ? worldIn.field_73012_v.nextDouble() % (double)0.5F : -(worldIn.field_73012_v.nextDouble() % (double)0.5F);
                  worldIn.func_175688_a(EnumParticleTypes.DRAGON_BREATH, centerX + offSetX, centerY + offsetY, centerZ + (double)worldIn.field_73012_v.nextFloat() % 0.8, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
               }
               break;
            case SOUTH:
               for(int i = 0; i < 15; ++i) {
                  double offSetX = worldIn.field_73012_v.nextBoolean() ? worldIn.field_73012_v.nextDouble() % 0.8 : -(worldIn.field_73012_v.nextDouble() % 0.8);
                  double offsetY = worldIn.field_73012_v.nextBoolean() ? worldIn.field_73012_v.nextDouble() % (double)0.5F : -(worldIn.field_73012_v.nextDouble() % (double)0.5F);
                  worldIn.func_175688_a(EnumParticleTypes.DRAGON_BREATH, centerX + offSetX, centerY + offsetY, centerZ - (double)worldIn.field_73012_v.nextFloat() % 0.8, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
               }
               break;
            case EAST:
               for(int i = 0; i < 15; ++i) {
                  double offSetZ = worldIn.field_73012_v.nextBoolean() ? worldIn.field_73012_v.nextDouble() % 0.8 : -(worldIn.field_73012_v.nextDouble() % 0.8);
                  double offsetY = worldIn.field_73012_v.nextBoolean() ? worldIn.field_73012_v.nextDouble() % (double)0.5F : -(worldIn.field_73012_v.nextDouble() % (double)0.5F);
                  worldIn.func_175688_a(EnumParticleTypes.DRAGON_BREATH, centerX - (double)worldIn.field_73012_v.nextFloat() % 0.8, centerY + offsetY, centerZ + offSetZ, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
               }
               break;
            case WEST:
               for(int i = 0; i < 15; ++i) {
                  double offSetZ = worldIn.field_73012_v.nextBoolean() ? worldIn.field_73012_v.nextDouble() % 0.8 : -(worldIn.field_73012_v.nextDouble() % 0.8);
                  double offsetY = worldIn.field_73012_v.nextBoolean() ? worldIn.field_73012_v.nextDouble() % (double)0.5F : -(worldIn.field_73012_v.nextDouble() % (double)0.5F);
                  worldIn.func_175688_a(EnumParticleTypes.DRAGON_BREATH, centerX + (double)worldIn.field_73012_v.nextFloat() % 0.8, centerY + offsetY, centerZ + offSetZ, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
               }
         }
      }

   }
}
