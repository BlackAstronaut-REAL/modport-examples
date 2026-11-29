package xol.lostinfinity.item.misc;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.DimensionType;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.dimension.util.DimensionActivator;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.init.TabsInit;
import xol.lostinfinity.item.basics.ItemCooldown;
import xol.lostinfinity.item.classify.IHotbarDeath;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class ItemRingOfIllusions extends ItemCooldown implements IHotbarDeath, IMaxAttack {
   public ItemRingOfIllusions(String regName) {
      super(regName);
      this.func_77637_a(TabsInit.TAB_INFINITYWEP);
   }

   public ActionResult<ItemStack> func_77659_a(World worldIn, EntityPlayer playerIn, EnumHand handIn) {
      ItemStack stack = playerIn.func_184586_b(handIn);
      if (!this.showDurabilityBar(stack) && stack.func_77978_p().func_74762_e("PreventedDim") == worldIn.field_73011_w.getDimension() && stack.func_77978_p().func_74767_n("PreventedLast")) {
         if (!worldIn.field_72995_K) {
            double posX = stack.func_77978_p().func_74769_h("PreventedX");
            double posY = stack.func_77978_p().func_74769_h("PreventedY");
            double posZ = stack.func_77978_p().func_74769_h("PreventedZ");
            playerIn.func_70634_a(posX, posY, posZ);
            CustomParticleConfig config1 = new CustomParticleConfig();
            config1.createInstance().setParticle(ParticleInit.WARP).setIgnoreRange(true);
            IParticleSpawner.spawnParticle(worldIn, config1, playerIn.field_70165_t, playerIn.field_70163_u + (double)1.0F, playerIn.field_70161_v);

            for(float angle = 0.0F; (double)angle <= (Math.PI * 2D); angle = (float)((double)angle + (Math.PI / 8D))) {
               double velocity_x = (double)12.0F * Math.cos((double)angle);
               double velocity_z = (double)12.0F * Math.sin((double)angle);
               CustomParticleConfig config2 = new CustomParticleConfig();
               config2.createInstance().setParticle(ParticleInit.SHADOW_BLAST).setSpread((double)1.0F, (double)1.0F, (double)1.0F).setIgnoreRange(true);
               IParticleSpawner.spawnParticle(worldIn, config2, playerIn.field_70165_t + velocity_x / (double)2.0F, playerIn.field_70163_u + (double)6.0F, playerIn.field_70161_v + velocity_z / (double)2.0F);
            }

            worldIn.func_184133_a((EntityPlayer)null, playerIn.func_180425_c(), SoundInit.BIG_WARP, SoundCategory.PLAYERS, 1.5F, 1.0F + worldIn.field_73012_v.nextFloat() * 0.5F);

            for(EntityLivingBase near_pl : worldIn.func_72872_a(EntityLivingBase.class, playerIn.func_174813_aQ().func_72314_b((double)15.0F, (double)15.0F, (double)15.0F))) {
               if (!near_pl.func_110124_au().equals(playerIn.func_110124_au())) {
                  near_pl.func_70690_d(new PotionEffect(PotionInit.VULNERABILITY, 200, 1));
               }
            }
         }

         stack.func_77978_p().func_74757_a("PreventedLast", false);
         stack.func_77978_p().func_74768_a("ComplexCooldown", 8000);
         playerIn.func_184586_b(handIn).func_77978_p().func_74772_a("lastUse", System.currentTimeMillis());
      }

      return super.func_77659_a(worldIn, playerIn, handIn);
   }

   protected boolean hasSimpleCooldown() {
      return false;
   }

   @SideOnly(Side.CLIENT)
   public void func_77624_a(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      tooltip.add(TextFmt.Italic + "While this is in your hotbar:");
      tooltip.add(TextFmt.Gold + "When taking lethal max health damage, teleport home and heal.");
      tooltip.add(TextFmt.Aqua + "The damage you would have taken is reflected to the attacker as true damage.");
      tooltip.add(TextFmt.getFormatting(TextFmt.Italic, TextFmt.Dark_Red) + "Activate this item to teleport back, cursing everything nearby with vulnerability.");
   }

   public boolean playedKilled(ItemStack stack, EntityPlayer player, Entity attacker, float damageDealt) {
      World world = player.field_70170_p;
      if (!this.showDurabilityBar(stack)) {
         stack.func_77978_p().func_74768_a("ComplexCooldown", 1000);
         stack.func_77978_p().func_74757_a("PreventedLast", true);
         stack.func_77978_p().func_74780_a("PreventedX", player.field_70165_t);
         stack.func_77978_p().func_74780_a("PreventedY", player.field_70163_u);
         stack.func_77978_p().func_74780_a("PreventedZ", player.field_70161_v);
         stack.func_77978_p().func_74768_a("PreventedDim", player.field_70170_p.field_73011_w.getDimension());
         stack.func_77978_p().func_74772_a("lastUse", System.currentTimeMillis());
         if (!world.field_72995_K) {
            player.func_70691_i(player.func_110138_aP());
            if (attacker instanceof EntityLivingBase) {
               IMaxAttack.dealTrueDamage(player, (EntityLivingBase)attacker, damageDealt);
            }

            CustomParticleConfig config1 = new CustomParticleConfig();
            config1.createInstance().setParticle(ParticleInit.WARP).setIgnoreRange(true);
            IParticleSpawner.spawnParticle(player.field_70170_p, config1, player.field_70165_t, player.field_70163_u + (double)1.0F, player.field_70161_v);
            player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundInit.BIG_WARP, SoundCategory.PLAYERS, 1.5F, 0.5F + world.field_73012_v.nextFloat() * 0.5F);
            if (player.field_70170_p.field_73011_w.func_186058_p() == DimensionType.OVERWORLD) {
               BlockPos bed = player.func_180470_cg();
               if (bed == null) {
                  bed = world.func_175694_M();
               }

               player.func_70634_a((double)bed.func_177958_n(), (double)bed.func_177956_o() + (double)0.5F, (double)bed.func_177952_p());
            } else {
               DimensionActivator.transferEntity(player, DimensionType.OVERWORLD);
            }
         }

         return false;
      } else {
         return true;
      }
   }
}
