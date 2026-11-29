package xol.lostinfinity.item.classify;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public interface IMaxReducible {
   float reduceMaxDamage(EntityPlayer var1, boolean var2, float var3, float var4, ItemStack var5);

   default float trueReduceMaxDamage(EntityPlayer player, boolean isMainHand, float damage, float reductionMultiplier, ItemStack stack) {
      return damage;
   }
}
