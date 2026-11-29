package xol.lostinfinity.item.classify;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import xol.lostinfinity.util.data.CustomDamageResult;

public interface IHotbarHit {
   void hitReaction(EntityPlayer var1, Entity var2, CustomDamageResult var3, ItemStack var4);
}
