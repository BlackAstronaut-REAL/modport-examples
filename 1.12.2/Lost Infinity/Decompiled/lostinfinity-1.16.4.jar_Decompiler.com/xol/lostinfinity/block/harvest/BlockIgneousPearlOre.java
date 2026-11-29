package xol.lostinfinity.block.harvest;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.block.basic.BlockBasic;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ItemInit;

public class BlockIgneousPearlOre extends BlockBasic {
   public BlockIgneousPearlOre(String name) {
      super(name);
      this.func_149711_c(3.0F);
      this.func_149752_b(5.0F);
   }

   public Item func_180660_a(IBlockState state, Random rand, int fortune) {
      return ItemStack.field_190927_a.func_77973_b();
   }

   public void func_176206_d(World worldIn, BlockPos pos, IBlockState state) {
      if (!worldIn.field_72995_K) {
         EntityPlayer player = worldIn.func_184137_a((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), (double)3.0F, false);
         if (player != null) {
            boolean found = false;

            for(int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
               ItemStack playerStack = player.field_71071_by.func_70301_a(i);
               if (playerStack.func_77973_b() == ItemInit.pearlIgneous) {
                  found = true;
                  break;
               }
            }

            if (found) {
               player.func_145747_a(new TextComponentString(TextFmt.Red + "A strange magical property in the pearl prevents you from collecting another."));
            } else {
               player.func_191521_c(new ItemStack(ItemInit.pearlIgneous));
            }
         }
      }

   }
}
