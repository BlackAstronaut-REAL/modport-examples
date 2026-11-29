package xol.lostinfinity.item.weapon;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.TabsInit;
import xol.lostinfinity.util.data.IMaxAttack;

public class ItemDominator extends ItemSword implements IMaxAttack {
   public ItemDominator(String regName) {
      super(ToolMaterial.WOOD);
      this.func_77637_a(TabsInit.TAB_AUXWEP);
      this.setRegistryName(regName);
      this.func_77655_b(regName);
      ItemInit.ITEMS.add(this);
   }

   public boolean func_77644_a(ItemStack stack, EntityLivingBase target, EntityLivingBase attacker) {
      float damageMulti = 3.0F + 3.0F * (1.0F - target.func_110143_aJ() / target.func_110138_aP());
      if (attacker.func_110143_aJ() == attacker.func_110138_aP()) {
         float amount = target.func_110138_aP() / 4.0F * damageMulti;
         IMaxAttack.dealTrueDamage(attacker, target, amount);
      } else {
         IMaxAttack.dealMaxHealth(attacker, target, 4, damageMulti);
      }

      return true;
   }

   @SideOnly(Side.CLIENT)
   public void func_77624_a(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      tooltip.add(TextFmt.Gold + "Deals 75% max health damage per hit.");
      tooltip.add(TextFmt.Red + "Deals up 150% max health damage depending on your target's missing health.");
      tooltip.add(TextFmt.Italic + "(Lower health deals more damage)");
      tooltip.add(TextFmt.Green + "Deals true damage while you are on full life.");
   }
}
