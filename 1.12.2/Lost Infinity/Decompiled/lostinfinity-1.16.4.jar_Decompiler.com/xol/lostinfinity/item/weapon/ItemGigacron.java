package xol.lostinfinity.item.weapon;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.TabsInit;
import xol.lostinfinity.item.classify.IMaxNullable;
import xol.lostinfinity.item.classify.IMaxReducible;

public class ItemGigacron extends Item implements IMaxReducible, IMaxNullable {
   public ItemGigacron(String regName) {
      this.func_77637_a(TabsInit.TAB_INFINITYWEP);
      this.setRegistryName(regName);
      this.func_77655_b(regName);
      ItemInit.ITEMS.add(this);
   }

   public float reduceMaxDamage(EntityPlayer player, boolean isMainHand, float damage, float reductionMultiplier, ItemStack stack) {
      float reversePercentage = 1.0F - player.func_110143_aJ() / player.func_110138_aP();
      float newMulti = reductionMultiplier - (0.1F - 0.4F * reversePercentage);
      return newMulti;
   }

   public float nullableReaction(EntityPlayer player, boolean isMainHand, float originalDamage, float newDamage, ItemStack stack) {
      return player.func_110143_aJ() <= player.func_110138_aP() / 3.0F ? 0.0F : newDamage;
   }

   @SideOnly(Side.CLIENT)
   public void func_77624_a(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      tooltip.add(TextFmt.Light_Purple + "When held, reduces max health damage taken by 10%.");
      tooltip.add(TextFmt.Gold + "Reduce max health damage taken by up to 50% total, depending on missing health.");
      tooltip.add(TextFmt.Aqua + "Provides immunity to sonic attacks.");
   }
}
