package xol.lostinfinity.item.misc;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.item.basics.ItemBasic;

public class ItemShipmentBox extends ItemBasic {
   public ItemShipmentBox(String regName, CreativeTabs tab) {
      super(regName, tab);
      this.func_77637_a(tab);
      this.func_77625_d(1);
   }

   public static int getNewWeight(Item item, int weightIn) {
      weightIn += getItemWeight(item);
      return weightIn;
   }

   public static int getItemWeight(Item item) {
      if (item == ItemInit.azureLeaf) {
         return 3;
      } else if (item == ItemInit.constrictingVines) {
         return 7;
      } else if (item == ItemInit.lucientIngot) {
         return 15;
      } else {
         return item == ItemInit.bumbleBlossom ? 10 : 0;
      }
   }

   public static ItemStack[] getItemArray() {
      ItemStack[] items = new ItemStack[5];
      items[0] = ItemStack.field_190927_a;
      items[1] = new ItemStack(ItemInit.azureLeaf, 1);
      items[2] = new ItemStack(ItemInit.constrictingVines, 1);
      items[3] = new ItemStack(ItemInit.lucientIngot, 1);
      items[4] = new ItemStack(ItemInit.bumbleBlossom, 1);
      return items;
   }

   public void func_77624_a(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      if (!stack.func_77942_o()) {
         stack.func_77982_d(new NBTTagCompound());
      }

      int weight = stack.func_77978_p().func_74762_e("weight");
      tooltip.add("Box Weight: " + weight + " lbs");
   }
}
