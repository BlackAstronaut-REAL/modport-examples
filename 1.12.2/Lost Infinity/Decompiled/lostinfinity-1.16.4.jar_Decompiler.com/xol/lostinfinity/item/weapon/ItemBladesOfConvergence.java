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

public class ItemBladesOfConvergence extends ItemSword implements IMaxAttack {
   private static final String MODE = "mode";

   public ItemBladesOfConvergence(String regName) {
      super(ToolMaterial.WOOD);
      this.func_77637_a(TabsInit.TAB_INFINITYWEP);
      this.setRegistryName(regName);
      this.func_77655_b(regName);
      ItemInit.ITEMS.add(this);
      this.func_185043_a(new ResourceLocation("lostinfinity", "mode"), (stack, worldIn, entityIn) -> this.isMode(stack) ? 1.0F : 0.0F);
   }

   public boolean func_77644_a(ItemStack stack, EntityLivingBase target, EntityLivingBase attacker) {
      if (this.isMode(stack)) {
         for(EntityLivingBase nearPl : attacker.field_70170_p.func_72872_a(EntityLivingBase.class, attacker.func_174813_aQ().func_72314_b((double)15.0F, (double)15.0F, (double)15.0F))) {
            if (nearPl.func_110124_au() != attacker.func_110124_au() && nearPl.field_70163_u > (double)100.0F) {
               boolean killed = IMaxAttack.dealMaxHealth(attacker, nearPl, 1).wasTargetKilled();
               if (killed && nearPl instanceof EntityPlayer && !attacker.field_70170_p.field_72995_K) {
                  attacker.func_145747_a(new TextComponentString(TextFmt.Green + "Your blade has consumed " + nearPl.func_70005_c_()));
               }
            }
         }
      } else if (attacker instanceof EntityPlayerMP) {
         attacker.field_70159_w = (double)0.0F;
         attacker.field_70181_x = (double)4.0F;
         attacker.field_70179_y = (double)0.0F;
         attacker.field_70133_I = true;
         ((EntityPlayerMP)attacker).field_71135_a.func_147359_a(new SPacketEntityVelocity(attacker));

         for(EntityLivingBase nearPl : attacker.field_70170_p.func_72872_a(EntityLivingBase.class, attacker.func_174813_aQ().func_72314_b((double)15.0F, (double)15.0F, (double)15.0F))) {
            if (nearPl.func_70005_c_() != attacker.func_70005_c_()) {
               nearPl.field_70159_w = (double)0.0F;
               nearPl.field_70181_x = (double)4.0F;
               nearPl.field_70179_y = (double)0.0F;
               nearPl.field_70133_I = true;
               if (nearPl instanceof EntityPlayer) {
                  ((EntityPlayerMP)attacker).field_71135_a.func_147359_a(new SPacketEntityVelocity(nearPl));
                  ((EntityPlayerMP)nearPl).field_71135_a.func_147359_a(new SPacketEntityVelocity(attacker));
                  ((EntityPlayerMP)nearPl).field_71135_a.func_147359_a(new SPacketEntityVelocity(nearPl));
               }
            }
         }
      }

      this.toggleMode(stack);
      return true;
   }

   @SideOnly(Side.CLIENT)
   public void func_77624_a(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      tooltip.add(TextFmt.Gold + "A weapon that switches sides when you attack.");
      tooltip.add(TextFmt.Green + "Blade of Destiny: All nearby players are pulled into the air with you.");
      tooltip.add(TextFmt.Red + "Blade of Ultimatum: Kills all nearby targets over 100 height.");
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
