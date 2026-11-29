package xol.lostinfinity.item.weapon;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketEntityVelocity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.TabsInit;
import xol.lostinfinity.util.data.IMaxAttack;

public class ItemBladesOfDuality extends ItemSword implements IMaxAttack {
   private static final String MODE = "mode";

   public ItemBladesOfDuality(String regName) {
      super(ToolMaterial.WOOD);
      this.func_77637_a(TabsInit.TAB_INFINITYWEP);
      this.setRegistryName(regName);
      this.func_77655_b(regName);
      ItemInit.ITEMS.add(this);
      this.func_185043_a(new ResourceLocation("lostinfinity", "mode"), (stack, worldIn, entityIn) -> this.isMode(stack) ? 1.0F : 0.0F);
   }

   public boolean func_77644_a(ItemStack stack, EntityLivingBase target, EntityLivingBase attacker) {
      if (this.isMode(stack)) {
         if (target.field_70163_u > (double)100.0F) {
            boolean killed = IMaxAttack.dealMaxHealth(attacker, target, 1).wasTargetKilled();
            if (killed && target instanceof EntityPlayer && !attacker.field_70170_p.field_72995_K) {
               attacker.func_145747_a(new TextComponentString(TextFmt.Green + "Your blade has consumed " + target.func_70005_c_()));
            }
         }
      } else if (attacker instanceof EntityPlayerMP) {
         target.field_70159_w = (double)0.0F;
         target.field_70181_x = (double)4.0F;
         target.field_70179_y = (double)0.0F;
         attacker.field_70159_w = (double)0.0F;
         attacker.field_70181_x = (double)4.0F;
         attacker.field_70179_y = (double)0.0F;
         attacker.field_70133_I = true;
         target.field_70133_I = true;
         ((EntityPlayerMP)attacker).field_71135_a.func_147359_a(new SPacketEntityVelocity(attacker));
         ((EntityPlayerMP)attacker).field_71135_a.func_147359_a(new SPacketEntityVelocity(target));
         if (target instanceof EntityPlayerMP) {
            ((EntityPlayerMP)target).field_71135_a.func_147359_a(new SPacketEntityVelocity(attacker));
            ((EntityPlayerMP)target).field_71135_a.func_147359_a(new SPacketEntityVelocity(target));
         }
      }

      this.toggleMode(stack);
      return true;
   }

   @SideOnly(Side.CLIENT)
   public void func_77624_a(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      tooltip.add(TextFmt.Gold + "A weapon that switches sides when you attack.");
      tooltip.add(TextFmt.Aqua + "Blade of Wind: Sends you and the target flying into the sky.");
      tooltip.add(TextFmt.Red + "Blade of Treachery: Kills targets over 100 height.");
   }

   private void toggleMode(ItemStack stack) {
      this.setMode(stack, !this.isMode(stack));
   }

   private void setMode(ItemStack stack, boolean flag) {
      if (!stack.func_77942_o()) {
         stack.func_77982_d(new NBTTagCompound());
      }

      stack.func_77978_p().func_74757_a("mode", flag);
   }

   private boolean isMode(ItemStack stack) {
      if (!stack.func_77942_o()) {
         stack.func_77982_d(new NBTTagCompound());
         stack.func_77978_p().func_74757_a("mode", false);
         return false;
      } else {
         return stack.func_77978_p().func_74767_n("mode");
      }
   }
}
