package xol.lostinfinity.item.weapon;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.init.TabsInit;
import xol.lostinfinity.item.basics.ItemCooldown;
import xol.lostinfinity.item.classify.IMaxNullable;
import xol.lostinfinity.item.classify.IMaxReducible;
import xol.lostinfinity.projectile.entity.EntityArcBlast;

public class ItemArcOfTheForbidden extends ItemCooldown implements IMaxReducible, IMaxNullable {
   public ItemArcOfTheForbidden(String regName) {
      super(regName);
      this.func_77637_a(TabsInit.TAB_INFINITYWEP);
   }

   protected int getCooldown() {
      return 2000;
   }

   public float reduceMaxDamage(EntityPlayer player, boolean isMainHand, float damage, float reductionMultiplier, ItemStack stack) {
      float newMulti = reductionMultiplier;
      if (this.showDurabilityBar(stack)) {
         newMulti = reductionMultiplier - 0.25F;
      }

      return newMulti;
   }

   public float nullableReaction(EntityPlayer player, boolean isMainHand, float originalDamage, float newDamage, ItemStack stack) {
      if (this.showDurabilityBar(stack)) {
         return newDamage;
      } else {
         World world = player.field_70170_p;
         if (!world.field_72995_K) {
            double x0 = player.field_70165_t;
            double y0 = player.field_70163_u + (double)1.0F;
            double z0 = player.field_70161_v;
            double radius = (double)5.0F;

            for(float angle = 0.0F; (double)angle <= (Math.PI * 2D); angle = (float)((double)angle + (Math.PI / 8D))) {
               EntityArcBlast shot = new EntityArcBlast(world, player);
               shot.func_70107_b(x0, y0, z0);
               double velocity_x = radius * Math.cos((double)angle);
               double velocity_z = radius * Math.sin((double)angle);
               shot.setThrower(player);
               shot.calculateVelocity(velocity_x * (double)0.25F, (double)0.1F, velocity_z * (double)0.25F);
               world.func_72838_d(shot);
            }
         }

         player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundInit.SHIELD_BLOCK, SoundCategory.PLAYERS, 1.0F, 0.8F + player.field_70170_p.field_73012_v.nextFloat() * 0.4F);
         stack.func_77978_p().func_74772_a("lastUse", System.currentTimeMillis());
         return 0.0F;
      }
   }

   @SideOnly(Side.CLIENT)
   public void func_77624_a(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      tooltip.add(TextFmt.Bold + "Reflects 70% of Max Health Damage Taken");
      tooltip.add(TextFmt.Italic + "Ocasionally Blocks a Full Max Health Hit");
      tooltip.add(TextFmt.Aqua + "Fires a Ring of Arc Blasts When Blocking a Hit");
      tooltip.add(TextFmt.Gold + "Counts as an Arc Blaster");
      tooltip.add(TextFmt.Red + "Grants 30% Max Health Damage Reduction While on Cooldown");
   }
}
