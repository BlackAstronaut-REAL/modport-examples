package xol.lostinfinity.item.weapon;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.TabsInit;
import xol.lostinfinity.item.classify.IMaxNullable;
import xol.lostinfinity.item.classify.IModeSelect;
import xol.lostinfinity.item.classify.ISwitchModels;
import xol.lostinfinity.util.data.CustomDamageResult;
import xol.lostinfinity.util.data.IMaxAttack;

public class ItemDawnOfEternity extends ItemSword implements IMaxAttack, IMaxNullable, ISwitchModels, IModeSelect {
   private static final String MODE_DATA = "mode_data";
   private static final int ASC_MODE = 0;
   private static final float ASC_HIT_DAMAGE = 3.0F;
   private static final float ASC_AIR_DAMAGE = 1.5F;
   private static final int RES_MODE = 1;
   private static final float RES_HIT_DAMAGE = 0.5F;
   private static final float RES_OH_BLOCK_CHANCE = 0.5F;

   public ItemDawnOfEternity(String regName) {
      super(ToolMaterial.DIAMOND);
      this.func_77637_a(TabsInit.TAB_AUXWEP);
      this.setRegistryName(regName);
      this.func_77655_b(regName);
      ItemInit.ITEMS.add(this);
      this.setModelSwitch("mode", this, 2);
   }

   public boolean func_77644_a(ItemStack stack, EntityLivingBase target, EntityLivingBase attacker) {
      if (!this.isPaired(attacker, EnumHand.OFF_HAND)) {
         return true;
      } else {
         switch (this.getMode(stack)) {
            case 0:
               if (target.field_70122_E) {
                  IMaxAttack.dealMaxHealth(attacker, target, 2, 3.0F);
               } else {
                  IMaxAttack.dealTrueDamage(attacker, target, target.func_110138_aP() * 1.5F);
               }
               break;
            case 1:
               IMaxAttack.dealTrueDamage(attacker, target, target.func_110138_aP() * 0.5F);
               attacker.func_70691_i(attacker.func_110138_aP());
         }

         ItemStack other = attacker.func_184592_cb();
         attacker.func_184611_a(EnumHand.MAIN_HAND, other);
         attacker.func_184611_a(EnumHand.OFF_HAND, stack);
         return true;
      }
   }

   public float nullableReaction(EntityPlayer player, boolean isMainHand, float originalDamage, float newDamage, ItemStack stack) {
      if (!player.field_70170_p.field_72995_K && !isMainHand && this.isPaired(player, EnumHand.MAIN_HAND)) {
         if (this.getMode(stack) == 1 && player.field_70170_p.field_73012_v.nextFloat() > 0.5F) {
            player.func_70691_i(player.func_110138_aP());
            return 0.0F;
         } else {
            return newDamage;
         }
      } else {
         return newDamage;
      }
   }

   public float trueNullableReaction(EntityPlayer player, boolean isMainHand, float originalDamage, float newDamage, ItemStack stack, CustomDamageResult result) {
      if (!player.field_70170_p.field_72995_K && !isMainHand && this.isPaired(player, EnumHand.MAIN_HAND)) {
         if (this.getMode(stack) == 0 && !result.getAttacker().field_70122_E && player.field_70170_p.field_73012_v.nextBoolean()) {
            result.setHitMissed();
            return 0.0F;
         } else {
            return newDamage;
         }
      } else {
         return newDamage;
      }
   }

   public void modeUpdate(ItemStack stack, EntityPlayer player) {
      this.toggleMode(stack);
   }

   @SideOnly(Side.CLIENT)
   public void func_77624_a(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      tooltip.add("Twin sword of the " + TextFmt.Light_Purple + "Dusk of Eternity" + TextFmt.Reset + ".");
      EntityPlayer player = Minecraft.func_71410_x().field_71439_g;
      if (player != null) {
         if ((player.func_184586_b(EnumHand.MAIN_HAND) != stack || !this.isPaired(player, EnumHand.OFF_HAND)) && (player.func_184586_b(EnumHand.OFF_HAND) != stack || !this.isPaired(player, EnumHand.MAIN_HAND))) {
            tooltip.add(TextFmt.Dark_Gray + "Without its twins, the sword feels strangely heavier...");
         } else {
            tooltip.add(TextFmt.getFormatting(TextFmt.Dark_Purple, TextFmt.Bold) + "You can feel their power resonating!");
         }
      }

      switch (this.getMode(stack)) {
         case 0:
            tooltip.add(TextFmt.Aqua + "Current mode: Ascentrum");
            tooltip.add(TextFmt.Red + "Main hand: If your target is airborne. deals true damage.");
            tooltip.add(TextFmt.Red + "Deals 150% Health Damage");
            tooltip.add(TextFmt.Blue + "Off hand: 50% chance dodging (infinity) damage dealt by airborne enemies.");
            break;
         case 1:
            tooltip.add(TextFmt.Green + "Current mode: Restorum");
            tooltip.add(TextFmt.Red + "Main hand: Restore all your health on hit.");
            tooltip.add(TextFmt.Red + "Deal 50% Health True Damage");
            tooltip.add(TextFmt.Blue + "Off hand: 50% chance to block max health damage, and restore all your health.");
      }

   }

   private void toggleMode(ItemStack stack) {
      if (!stack.func_77942_o()) {
         stack.func_77982_d(new NBTTagCompound());
      }

      NBTTagCompound compound = stack.func_77978_p();
      compound.func_74768_a("mode_data", (compound.func_74762_e("mode_data") + 1) % 2);
   }

   private int getMode(ItemStack stack) {
      if (!stack.func_77942_o()) {
         stack.func_77982_d(new NBTTagCompound());
      }

      return stack.func_77978_p().func_74762_e("mode_data");
   }

   private boolean isPaired(EntityLivingBase player, EnumHand other) {
      return player.func_184586_b(other).func_77973_b() instanceof ItemDuskOfEternity;
   }
}
