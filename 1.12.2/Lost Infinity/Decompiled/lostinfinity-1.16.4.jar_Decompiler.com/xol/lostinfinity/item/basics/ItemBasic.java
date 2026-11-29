package xol.lostinfinity.item.basics;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import xol.lostinfinity.init.ItemInit;

public class ItemBasic extends Item {
   public ItemBasic(String regName, CreativeTabs tab) {
      this.setRegistryName(regName);
      this.func_77655_b(regName);
      this.func_77637_a(tab);
      ItemInit.ITEMS.add(this);
   }
}
