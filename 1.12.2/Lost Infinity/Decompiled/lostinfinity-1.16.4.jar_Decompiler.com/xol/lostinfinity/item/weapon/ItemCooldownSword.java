package xol.lostinfinity.item.weapon;

import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.nbt.NBTTagCompound;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.item.classify.ICooldown;

public class ItemCooldownSword extends ItemSword implements ICooldown {
   public ItemCooldownSword(String regName) {
      super(ToolMaterial.DIAMOND);
      this.setRegistryName(regName);
      this.func_77655_b(regName);
      ItemInit.ITEMS.add(this);
   }

   public boolean showDurabilityBar(ItemStack stack) {
      if (!stack.func_77942_o()) {
         stack.func_77982_d(new NBTTagCompound());
         stack.func_77978_p().func_74772_a("lastUse", 0L);
      }

      long lastUse = stack.func_77978_p().func_74763_f("lastUse");
      long maxDelay = this.hasSimpleCooldown() ? (long)this.getCooldown() : (long)stack.func_77978_p().func_74762_e("ComplexCooldown");
      return System.currentTimeMillis() - lastUse <= maxDelay;
   }

   protected int getCooldown() {
      return 5000;
   }

   protected boolean hasSimpleCooldown() {
      return true;
   }

   public double getDurabilityForDisplay(ItemStack stack) {
      if (this.showDurabilityBar(stack)) {
         double result = (double)(System.currentTimeMillis() - stack.func_77978_p().func_74763_f("lastUse"));
         int denominator = this.hasSimpleCooldown() ? this.getCooldown() : stack.func_77978_p().func_74762_e("ComplexCooldown");
         double fin = result / (double)denominator;
         return (double)1.0F - Math.pow(fin, (double)1.0F);
      } else {
         return (double)1.0F;
      }
   }
}
