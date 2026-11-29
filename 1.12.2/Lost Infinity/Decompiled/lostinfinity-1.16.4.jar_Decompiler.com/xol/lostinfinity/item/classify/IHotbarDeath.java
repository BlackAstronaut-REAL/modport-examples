package xol.lostinfinity.item.classify;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public interface IHotbarDeath {
   boolean playedKilled(ItemStack var1, EntityPlayer var2, Entity var3, float var4);
}
