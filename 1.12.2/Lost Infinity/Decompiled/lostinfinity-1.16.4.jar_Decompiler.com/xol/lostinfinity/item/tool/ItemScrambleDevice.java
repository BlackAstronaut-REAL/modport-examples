package xol.lostinfinity.item.tool;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.init.TabsInit;
import xol.lostinfinity.item.basics.ItemCooldown;

public class ItemScrambleDevice extends ItemCooldown {
   public ItemScrambleDevice(String regName) {
      super(regName);
      this.func_77637_a(TabsInit.TAB_AUXWEP);
   }

   public ActionResult<ItemStack> func_77659_a(World worldIn, EntityPlayer playerIn, EnumHand handIn) {
      if (!this.showDurabilityBar(playerIn.func_184586_b(handIn)) && !worldIn.field_72995_K) {
         for(Entity entity : worldIn.func_72872_a(Entity.class, playerIn.func_174813_aQ().func_72314_b((double)30.0F, (double)30.0F, (double)30.0F))) {
            if (entity instanceof EntityThrowable || entity instanceof EntityArrow || entity instanceof EntityFireball) {
               entity.field_70159_w *= (double)-1.0F;
               entity.field_70181_x *= (double)-1.0F;
               entity.field_70179_y *= (double)-1.0F;
               entity.field_70133_I = true;
               if (entity instanceof EntityFireball) {
                  ((EntityFireball)entity).field_70232_b *= (double)-1.0F;
                  ((EntityFireball)entity).field_70233_c *= (double)-1.0F;
                  ((EntityFireball)entity).field_70230_d *= (double)-1.0F;
               }
            }
         }

         worldIn.func_184133_a((EntityPlayer)null, playerIn.func_180425_c(), SoundInit.MAGIC_WEAPON_2, SoundCategory.MASTER, 1.0F, 1.0F);
         playerIn.func_184586_b(handIn).func_77978_p().func_74772_a("lastUse", System.currentTimeMillis());
      }

      return super.func_77659_a(worldIn, playerIn, handIn);
   }

   protected int getCooldown() {
      return 500;
   }

   @SideOnly(Side.CLIENT)
   public void func_77624_a(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      tooltip.add(TextFmt.Gold + "Deflects projectiles in a 30 block radius.");
   }
}
