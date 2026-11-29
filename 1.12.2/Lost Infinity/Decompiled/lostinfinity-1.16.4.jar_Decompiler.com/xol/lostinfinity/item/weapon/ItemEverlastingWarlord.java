package xol.lostinfinity.item.weapon;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.init.TabsInit;
import xol.lostinfinity.item.classify.ICustomRaytrace;
import xol.lostinfinity.util.PotionBasic;
import xol.lostinfinity.util.data.CustomDamageResult;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.CustomRayTraceResult;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class ItemEverlastingWarlord extends ItemCooldownSword implements IMaxAttack, ICustomRaytrace {
   public ItemEverlastingWarlord(String regName) {
      super(regName);
      this.func_77637_a(TabsInit.TAB_INFINITYWEP);
   }

   public boolean func_77644_a(ItemStack stack, EntityLivingBase target, EntityLivingBase attacker) {
      CustomDamageResult dr = IMaxAttack.dealTrueDamage(attacker, target, target.func_110138_aP() * 0.5F);
      float damageDealt = dr.getDamageDealt();
      if (dr.wasTargetKilled()) {
         this.killReward(attacker);
      } else {
         attacker.func_70691_i(damageDealt);
      }

      attacker.field_70170_p.func_184133_a((EntityPlayer)null, attacker.func_180425_c(), SoundInit.SWING_HIT, SoundCategory.PLAYERS, 1.5F, 0.6F + attacker.field_70170_p.field_73012_v.nextFloat() * 0.4F);
      return true;
   }

   public ActionResult<ItemStack> func_77659_a(World worldIn, EntityPlayer playerIn, EnumHand handIn) {
      if (handIn == EnumHand.MAIN_HAND) {
         ItemStack stack = playerIn.func_184586_b(handIn);
         if (!this.showDurabilityBar(stack)) {
            if (!worldIn.field_72995_K) {
               CustomRayTraceResult trace_result = this.entityTrace(worldIn, playerIn, 30, EntityLivingBase.class);
               if (trace_result != null && trace_result.getResultEntity() != null) {
                  EntityLivingBase tracedEntity = (EntityLivingBase)trace_result.getResultEntity();
                  playerIn.func_70634_a(tracedEntity.field_70165_t, tracedEntity.field_70163_u, tracedEntity.field_70161_v);
                  IMaxAttack.dealTrueDamage(playerIn, tracedEntity, tracedEntity.func_110138_aP() * 0.5F);
                  worldIn.func_184133_a((EntityPlayer)null, tracedEntity.func_180425_c(), SoundInit.RAPID_TELEPORT, SoundCategory.PLAYERS, 1.5F, 0.8F + worldIn.field_73012_v.nextFloat() * 0.4F);
                  if (tracedEntity.func_110143_aJ() <= 0.0F) {
                     this.killReward(playerIn);
                  }

                  CustomParticleConfig config1 = new CustomParticleConfig();
                  config1.createInstance().setParticle(ParticleInit.CLAW_MARKS).setSpread((double)4.0F, (double)1.0F, (double)4.0F).setCount(8).setIgnoreRange(true);
                  IParticleSpawner.spawnParticle(worldIn, config1, tracedEntity.field_70165_t, tracedEntity.field_70163_u + (double)(tracedEntity.field_70131_O / 2.0F), tracedEntity.field_70161_v);
               }
            }

            playerIn.func_184586_b(handIn).func_77978_p().func_74772_a("lastUse", System.currentTimeMillis());
         }
      }

      return super.func_77659_a(worldIn, playerIn, handIn);
   }

   protected int getCooldown() {
      return 2000;
   }

   private void killReward(EntityLivingBase player) {
      List<PotionEffect> potionsToAdd = new ArrayList();

      for(Potion potion : (List)player.func_70651_bq().stream().map(PotionEffect::func_188419_a).collect(Collectors.toList())) {
         if (potion instanceof PotionBasic) {
            PotionBasic lost_potion = (PotionBasic)potion;
            PotionEffect scaledEffect = this.scalePotionEffect(player.func_70660_b(potion), lost_potion.negativeLostEffect());
            if (scaledEffect != null) {
               potionsToAdd.add(scaledEffect);
            }
         } else {
            PotionEffect scaledEffect = this.scalePotionEffect(player.func_70660_b(potion), potion.func_76398_f());
            if (scaledEffect != null) {
               potionsToAdd.add(scaledEffect);
            }
         }
      }

      player.func_70674_bp();

      for(PotionEffect pe : potionsToAdd) {
         player.func_70690_d(pe);
      }

      player.func_70691_i(player.func_110138_aP());
   }

   private PotionEffect scalePotionEffect(PotionEffect effect, boolean bad) {
      if (!bad) {
         return effect;
      } else {
         int level = effect.func_76458_c() - 1;
         int duration = effect.func_76459_b();
         return level >= 0 ? new PotionEffect(effect.func_188419_a(), duration, level) : null;
      }
   }

   @SideOnly(Side.CLIENT)
   public void func_77624_a(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      tooltip.add(TextFmt.Light_Purple + "Deals 50% Health True Damage");
      tooltip.add(TextFmt.Green + "Lifesteals for 100% of (melee) Damage Dealt");
      tooltip.add(TextFmt.Italic + "Right Click to dash to a target, dealing an instant ranged hit.");
      tooltip.add(TextFmt.Gold + "Killing a target heals you to full and reduces the level of negative effects.");
   }
}
