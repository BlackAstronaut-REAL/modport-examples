package xol.lostinfinity.block.misc;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xol.lostinfinity.block.basic.BlockCappedPlant;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;

public class BlockEtherstock extends BlockCappedPlant {
   public BlockEtherstock(String name) {
      super(name);
      this.func_149675_a(true);
   }

   public boolean func_180639_a(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      ItemStack stack = playerIn.func_184586_b(hand);
      if (stack.func_77973_b() == ItemInit.magicBiopowder) {
         this.grow(worldIn, pos);
         if (!worldIn.field_72995_K) {
            worldIn.func_184133_a((EntityPlayer)null, pos, SoundInit.MAGIC_POWDER, SoundCategory.MASTER, 1.0F, 1.0F);
         }

         stack.func_190918_g(1);
      } else if (!worldIn.field_72995_K && this.func_176201_c(worldIn.func_180495_p(pos)) == 1) {
         for(BlockPos down = pos; worldIn.func_180495_p(down).func_177230_c() instanceof BlockEtherstock; down = down.func_177977_b()) {
            worldIn.func_175698_g(down);
         }

         EntityItem ether = new EntityItem(worldIn, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), new ItemStack(ItemInit.etherflower, 1));
         ether.field_70159_w = (double)0.0F;
         ether.field_70181_x = (double)0.0F;
         ether.field_70179_y = (double)0.0F;
         worldIn.func_72838_d(ether);
      }

      return true;
   }

   private void grow(World worldIn, BlockPos pos) {
      if (!worldIn.field_72995_K) {
         if (this.func_176201_c(worldIn.func_180495_p(pos)) == 1) {
            return;
         }

         if (worldIn.func_175623_d(pos.func_177984_a())) {
            int radius = 48;
            boolean tallest = true;

            for(BlockPos checkPos : BlockPos.func_177980_a(pos.func_177982_a(-radius, 0, -radius), pos.func_177982_a(radius, 0, radius))) {
               if (!checkPos.equals(pos) && !worldIn.func_175623_d(checkPos)) {
                  tallest = false;
                  break;
               }
            }

            if (tallest) {
               worldIn.func_175656_a(pos, this.func_176203_a(1));
            } else {
               worldIn.func_175656_a(pos.func_177984_a(), this.func_176203_a(0));
            }
         }
      }

   }

   public void func_180650_b(World worldIn, BlockPos pos, IBlockState state, Random rand) {
      this.grow(worldIn, pos);
   }
}
