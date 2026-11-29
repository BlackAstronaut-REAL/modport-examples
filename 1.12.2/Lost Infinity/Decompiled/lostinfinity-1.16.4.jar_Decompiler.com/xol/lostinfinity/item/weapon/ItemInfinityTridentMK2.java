package xol.lostinfinity.item.weapon;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.TabsInit;
import xol.lostinfinity.item.classify.ISwitchModels;
import xol.lostinfinity.projectile.entity.EntityInfinityTrident;
import xol.lostinfinity.projectile.entity.EntityInfinityTridentMK2;

public class ItemInfinityTridentMK2 extends Item implements ISwitchModels {
   public ItemInfinityTridentMK2(String regName) {
      this.func_77637_a(TabsInit.TAB_AUXWEP);
      this.setRegistryName(regName);
      this.func_77655_b(regName);
      this.func_77625_d(1);
      this.setModelSwitch("empty", this, 2);
      ItemInit.ITEMS.add(this);
   }

   public ActionResult<ItemStack> func_77659_a(World worldIn, EntityPlayer playerIn, EnumHand handIn) {
      ItemStack stack = playerIn.func_184586_b(handIn);
      if (!stack.func_77942_o()) {
         stack.func_77982_d(new NBTTagCompound());
      }

      int mode = stack.func_77978_p().func_74762_e("empty_data");
      int essence = stack.func_77978_p().func_74762_e("essence");
      if (mode == 0) {
         if (essence >= 10) {
            stack.func_77978_p().func_74768_a("essence", 0);
            if (!worldIn.field_72995_K) {
               EntityInfinityTridentMK2 shot = new EntityInfinityTridentMK2(worldIn, playerIn);
               shot.setThrower(playerIn);
               shot.func_184538_a(playerIn, playerIn.field_70125_A, playerIn.field_70177_z, 0.0F, 2.0F, 0.0F);
               worldIn.func_72838_d(shot);
               worldIn.func_184133_a((EntityPlayer)null, playerIn.func_180425_c(), SoundEvents.field_187737_v, SoundCategory.PLAYERS, 1.0F, 1.0F);
            }
         } else if (!worldIn.field_72995_K) {
            EntityInfinityTrident shot = new EntityInfinityTrident(worldIn, playerIn);
            shot.setThrower(playerIn);
            shot.setUpgraded();
            shot.setEssence(essence);
            shot.func_184538_a(playerIn, playerIn.field_70125_A, playerIn.field_70177_z, 0.0F, 2.0F, 0.0F);
            worldIn.func_72838_d(shot);
            worldIn.func_184133_a((EntityPlayer)null, playerIn.func_180425_c(), SoundEvents.field_187737_v, SoundCategory.PLAYERS, 1.0F, 1.0F);
         }

         stack.func_77978_p().func_74768_a("empty_data", 1);
      }

      return super.func_77659_a(worldIn, playerIn, handIn);
   }

   @SideOnly(Side.CLIENT)
   public void func_77624_a(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      if (!stack.func_77942_o()) {
         stack.func_77982_d(new NBTTagCompound());
      }

      tooltip.add(TextFmt.Aqua + "Throws out a returning trident.");
      tooltip.add(TextFmt.Red + "Deals 100% Health True Damage");
      tooltip.add(TextFmt.Green + "Builds up essence on each hit. At full essence, the next attack will chain between all nearby enemies");
      tooltip.add(TextFmt.Dark_Purple + String.format("%d essence stored", stack.func_77978_p().func_74762_e("essence")));
      tooltip.add(TextFmt.Dark_Aqua + "Aquatic");
   }
}
