package xol.lostinfinity.item.weapon;

import java.util.List;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.TabsInit;
import xol.lostinfinity.item.classify.IHeldTick;
import xol.lostinfinity.util.PotionBasic;

public class ItemHexbreaker extends Item implements IHeldTick {
   public ItemHexbreaker(String regName) {
      this.func_77637_a(TabsInit.TAB_INFINITYWEP);
      this.setRegistryName(regName);
      this.func_77655_b(regName);
      ItemInit.ITEMS.add(this);
   }

   public void heldTick(EntityPlayer player, EnumHand hand, ItemStack stack) {
      for(Potion potion : (List)player.func_70651_bq().stream().map(PotionEffect::func_188419_a).collect(Collectors.toList())) {
         if (potion instanceof PotionBasic) {
            PotionBasic lost_potion = (PotionBasic)potion;
            if (!lost_potion.negativeLostEffect()) {
               player.func_184589_d(potion);
            }
         } else {
            player.func_184589_d(potion);
         }
      }

   }

   @SideOnly(Side.CLIENT)
   public void func_77624_a(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      tooltip.add(TextFmt.Light_Purple + "When held, constantly removes ALL curable potion effects.");
   }
}
