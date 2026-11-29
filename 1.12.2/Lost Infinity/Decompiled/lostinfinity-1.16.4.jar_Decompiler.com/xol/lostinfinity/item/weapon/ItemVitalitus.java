package xol.lostinfinity.item.weapon;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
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

public class ItemVitalitus extends ItemSword implements IMaxAttack {
   public ItemVitalitus(String regName) {
      super(ToolMaterial.WOOD);
      this.func_77637_a(TabsInit.TAB_DEVIANTWEP);
      this.setRegistryName(regName);
      this.func_77655_b(regName);
      ItemInit.ITEMS.add(this);
   }

   public boolean func_77644_a(ItemStack stack, EntityLivingBase target, EntityLivingBase attacker) {
      if (target instanceof EntityPlayer && !attacker.field_70170_p.field_72995_K) {
         int target_percentage = Math.round(target.func_110143_aJ() / target.func_110138_aP() * 100.0F);
         int attacker_percentage = Math.round(attacker.func_110143_aJ() / attacker.func_110138_aP() * 100.0F);
         target.func_70606_j(target.func_110138_aP() * (float)attacker_percentage / 100.0F);
         attacker.func_70606_j(attacker.func_110138_aP() * (float)target_percentage / 100.0F);
         if (attacker.func_110143_aJ() < 0.0F && attacker instanceof EntityPlayer) {
            ((EntityPlayer)attacker).field_71071_by.func_70436_m();
         }

         if (target.func_110143_aJ() < 0.0F && target instanceof EntityPlayer) {
            ((EntityPlayer)target).field_71071_by.func_70436_m();
         }
      }

      return true;
   }

   @SideOnly(Side.CLIENT)
   public void func_77624_a(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      tooltip.add(TextFmt.Light_Purple + "On player hit:");
      tooltip.add(TextFmt.Gold + "Swaps your health percentage with the enemy.");
   }
}
