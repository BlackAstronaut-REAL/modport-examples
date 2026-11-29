package xol.lostinfinity.item.classify;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import xol.lostinfinity.util.data.CustomDamageResult;

public interface IMaxNullable {
   float nullableReaction(EntityPlayer var1, boolean var2, float var3, float var4, ItemStack var5);

   default float trueNullableReaction(EntityPlayer player, boolean isMainHand, float originalDamage, float newDamage, ItemStack stack, CustomDamageResult result) {
      return newDamage;
   }
}
