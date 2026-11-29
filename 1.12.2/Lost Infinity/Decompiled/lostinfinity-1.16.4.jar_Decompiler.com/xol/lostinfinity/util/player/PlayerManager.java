package xol.lostinfinity.util.player;

import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import xol.lostinfinity.init.ArmorInit;
import xol.lostinfinity.item.armor.ItemLostArmor;

public class PlayerManager {
   public static boolean isPlayerWearingFullSet(EntityPlayer player, ArmorInit.ArmorSet set) {
      List<ItemStack> equipment = (List)player.func_184193_aE();
      if (((ItemStack)equipment.get(EntityEquipmentSlot.HEAD.func_188454_b())).func_77973_b() != set.helmet) {
         return false;
      } else if (((ItemStack)equipment.get(EntityEquipmentSlot.CHEST.func_188454_b())).func_77973_b() != set.chestplate) {
         return false;
      } else if (((ItemStack)equipment.get(EntityEquipmentSlot.LEGS.func_188454_b())).func_77973_b() != set.leggings) {
         return false;
      } else {
         return ((ItemStack)equipment.get(EntityEquipmentSlot.FEET.func_188454_b())).func_77973_b() == set.boots;
      }
   }

   public static boolean isWearingAnySet(EntityPlayer playerIn) {
      Item helmet_item = ((ItemStack)playerIn.field_71071_by.field_70460_b.get(3)).func_77973_b();
      if (!(helmet_item instanceof ItemLostArmor)) {
         return false;
      } else {
         ItemLostArmor helmet = (ItemLostArmor)helmet_item;
         ArmorInit.ArmorSet set = helmet.getArmorSet();
         return isPlayerWearingFullSet(playerIn, set);
      }
   }
}
