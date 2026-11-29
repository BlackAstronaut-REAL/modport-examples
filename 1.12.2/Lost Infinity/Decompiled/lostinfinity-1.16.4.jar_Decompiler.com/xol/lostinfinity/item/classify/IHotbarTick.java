package xol.lostinfinity.item.classify;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public interface IHotbarTick {
   void hotbarTick(EntityPlayer var1, int var2, ItemStack var3);
}
