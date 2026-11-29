package xol.lostinfinity.item.weapon;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.init.TabsInit;
import xol.lostinfinity.item.classify.ICustomRaytrace;
import xol.lostinfinity.item.classify.IModeSelect;
import xol.lostinfinity.item.classify.ISwitchModels;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.CustomRayTraceResult;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class ItemBladeOfConqueror extends ItemCooldownSword implements IMaxAttack, ISwitchModels, IModeSelect, ICustomRaytrace {
   public ItemBladeOfConqueror(String regName) {
      super(regName);
      this.func_77637_a(TabsInit.TAB_GALAXY);
      this.setModelSwitch("attack", this, 3);
   }

   protected int getCooldown() {
      return 1500;
   }

   public ActionResult<ItemStack> func_77659_a(World worldIn, EntityPlayer playerIn, EnumHand handIn) {
      if (!this.showDurabilityBar(playerIn.func_184586_b(handIn))) {
         if (!worldIn.field_72995_K) {
            if (!playerIn.func_70093_af()) {
               CustomRayTraceResult trace = this.forwardTrace(worldIn, playerIn, 10);
               BlockPos start_pos = playerIn.func_180425_c();
               BlockPos result_pos = trace.getResultPos();
               int divisor = 3;
               if (playerIn.field_71075_bZ.field_75100_b) {
                  divisor = 6;
               }

               worldIn.func_184133_a((EntityPlayer)null, start_pos, SoundInit.DASH, SoundCategory.MASTER, 1.0F, 1.0F);
               worldIn.func_184133_a((EntityPlayer)null, result_pos, SoundInit.DASH, SoundCategory.MASTER, 1.0F, 1.0F);
               playerIn.func_70024_g((double)((start_pos.func_177958_n() - result_pos.func_177958_n()) / -divisor), 0.3, (double)((start_pos.func_177952_p() - result_pos.func_177952_p()) / -divisor));
               playerIn.field_70133_I = true;
            } else {
               CustomRayTraceResult trace = this.forwardTrace(worldIn, playerIn, 2);
               BlockPos result_pos = trace.getResultPos();

               for(EntityLivingBase near_pl : worldIn.func_72872_a(EntityLivingBase.class, playerIn.func_174813_aQ().func_72314_b((double)25.0F, (double)3.0F, (double)25.0F))) {
                  if (!near_pl.func_110124_au().equals(playerIn.func_110124_au())) {
                     near_pl.func_70634_a((double)result_pos.func_177958_n(), (double)result_pos.func_177956_o(), (double)result_pos.func_177952_p());
                  }
               }

               CustomParticleConfig config1 = new CustomParticleConfig();
               config1.createInstance().setParticle(ParticleInit.WARP).setIgnoreRange(true);
               IParticleSpawner.spawnParticle(worldIn, config1, (double)result_pos.func_177958_n(), (double)result_pos.func_177956_o() + (double)0.5F, (double)result_pos.func_177952_p());
            }
         }

         playerIn.func_184586_b(handIn).func_77978_p().func_74772_a("lastUse", System.currentTimeMillis());
      }

      return super.func_77659_a(worldIn, playerIn, handIn);
   }

   public boolean func_77644_a(ItemStack stack, EntityLivingBase target, EntityLivingBase attacker) {
      if (!stack.func_77942_o()) {
         stack.func_77982_d(new NBTTagCompound());
      }

      World world = attacker.field_70170_p;
      int attack_style = stack.func_77978_p().func_74762_e("attack_data");
      if (attack_style == 0) {
         if (!world.field_72995_K) {
            if (!attacker.field_70170_p.func_175623_d(attacker.func_180425_c().func_177977_b())) {
               for(EntityLivingBase near_pl : attacker.field_70170_p.func_72872_a(EntityLivingBase.class, target.func_174813_aQ().func_72314_b((double)12.0F, (double)12.0F, (double)12.0F))) {
                  if (!near_pl.func_110124_au().equals(attacker.func_110124_au())) {
                     IMaxAttack.dealTrueDamage(attacker, near_pl, near_pl.func_110138_aP() * 0.6F);
                  }
               }

               double radius = (double)6.0F;

               for(float angle = 0.0F; (double)angle <= (Math.PI * 2D); angle = (float)((double)angle + (Math.PI / 10D))) {
                  double velocity_x = radius * Math.cos((double)angle);
                  double velocity_z = radius * Math.sin((double)angle);
                  CustomParticleConfig config1 = new CustomParticleConfig();
                  config1.createInstance().setParticle(ParticleInit.SLAM).setSpread((double)1.0F, (double)1.0F, (double)1.0F).setCount(2).setIgnoreRange(true);
                  IParticleSpawner.spawnParticle(world, config1, attacker.field_70165_t + velocity_x, attacker.field_70163_u + (double)3.0F, attacker.field_70161_v + velocity_z);
               }

               world.func_184133_a((EntityPlayer)null, target.func_180425_c(), SoundInit.GROUND_SLAM, SoundCategory.MASTER, 2.0F, 1.0F);
            } else {
               IMaxAttack.dealTrueDamage(attacker, target, target.func_110138_aP() * 0.6F);
            }
         }
      } else if (attack_style == 1) {
         if (!world.field_72995_K) {
            attacker.func_70024_g((double)0.0F, (double)4.0F, (double)0.0F);
            attacker.field_70133_I = true;

            for(EntityLivingBase near_pl : attacker.field_70170_p.func_72872_a(EntityLivingBase.class, target.func_174813_aQ().func_72314_b((double)12.0F, (double)12.0F, (double)12.0F))) {
               near_pl.func_70024_g((double)0.0F, (double)4.0F, (double)0.0F);
               near_pl.field_70133_I = true;
            }
         }

         stack.func_77978_p().func_74768_a("attack_data", 2);
      } else {
         stack.func_77978_p().func_74768_a("attack_data", 1);
         if (!world.field_72995_K) {
            for(EntityLivingBase near_pl : attacker.field_70170_p.func_72872_a(EntityLivingBase.class, target.func_174813_aQ().func_72314_b((double)12.0F, (double)12.0F, (double)12.0F))) {
               if (!near_pl.func_110124_au().equals(attacker.func_110124_au()) && near_pl.field_70163_u >= (double)100.0F) {
                  IMaxAttack.dealTrueDamage(attacker, near_pl, near_pl.func_110138_aP() * 3.0F);
               }
            }
         }
      }

      return true;
   }

   @SideOnly(Side.CLIENT)
   public void func_77624_a(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      tooltip.add(TextFmt.Green + "Deals 60% of target's health as True Damage.");
      tooltip.add(TextFmt.Red + "Uses AOE ground slam attack.");
      tooltip.add(TextFmt.Aqua + "Can toggle duality gravity combo instead, dealing 300% health as True Damage.");
      tooltip.add(TextFmt.Gold + "Special activatable abilities:");
      tooltip.add(TextFmt.Gold + "Right Click: Dash");
      tooltip.add(TextFmt.Gold + "Shift-Right Click: Warp nearby enemies in front of you.");
      tooltip.add(TextFmt.Italic + "True damage cannot be blocked or reflected.");
   }

   public void modeUpdate(ItemStack stack, EntityPlayer player) {
      if (!stack.func_77942_o()) {
         stack.func_77982_d(new NBTTagCompound());
      }

      player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187750_dc, SoundCategory.MASTER, 2.0F, 1.0F);
      int attack_style = stack.func_77978_p().func_74762_e("attack_data");
      if (attack_style == 0) {
         stack.func_77978_p().func_74768_a("attack_data", 1);
      } else {
         stack.func_77978_p().func_74768_a("attack_data", 0);
      }

      if (!player.field_70170_p.field_72995_K) {
         player.func_145747_a(new TextComponentString(TextFmt.Aqua + "Gravity combo " + (attack_style == 0 ? "enabled" : "disabled")));
      }

   }
}
