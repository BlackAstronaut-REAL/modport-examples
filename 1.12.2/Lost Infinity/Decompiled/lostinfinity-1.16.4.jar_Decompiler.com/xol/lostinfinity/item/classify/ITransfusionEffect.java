package xol.lostinfinity.item.classify;

import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.util.EnumHand;

public interface ITransfusionEffect {
   void transfuse(EntityPlayer var1, EntityLivingBase var2, EnumHand var3, ItemStack var4, List<Potion> var5);
}
