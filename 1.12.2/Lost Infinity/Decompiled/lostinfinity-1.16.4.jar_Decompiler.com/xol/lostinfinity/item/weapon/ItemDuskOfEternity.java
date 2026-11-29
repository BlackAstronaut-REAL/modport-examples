package xol.lostinfinity.item.weapon;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.projectile.EntityShulkerBullet;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.TabsInit;
import xol.lostinfinity.item.classify.IHitReactive;
import xol.lostinfinity.item.classify.IModeSelect;
import xol.lostinfinity.item.classify.IPotionReactive;
import xol.lostinfinity.item.classify.ISwitchModels;
import xol.lostinfinity.mob.entity.base.EntityImmaterial;
import xol.lostinfinity.util.PotionBasic;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;
import xol.lostinfinity.util.math.LMath;

public class ItemDuskOfEternity extends ItemSword implements IMaxAttack, IHitReactive, IPotionReactive, ISwitchModels, IModeSelect {
   private static final String MODE_DATA = "mode_data";
   private static final int HEX_MODE = 0;
   private static final float HEX_HIT_DAMAGE = 0.5F;
   private static final int SEN_MODE = 1;
   private static final float SEN_HIT_DAMAGE = 0.75F;
   private static final float SEN_SWEEP_ANGLE = 120.0F;
   private static final float SEN_SWEEP_RANGE = 10.0F;
   private static final float SEN_SWEEP_VELOCITY = 5.0F;
   private static final float SEN_SWEEP_DAMAGE = 0.33F;

   public ItemDuskOfEternity(String regName) {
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
               IMaxAttack.dealTrueDamage(attacker, target, target.func_110138_aP() * 0.5F);

               for(PotionEffect effect : attacker.func_70651_bq()) {
                  Potion potion = effect.func_188419_a();
                  if (this.isBadPotion(potion)) {
                     target.func_70690_d(new PotionEffect(potion, effect.func_76459_b(), effect.func_76458_c(), effect.func_82720_e(), effect.func_188418_e()));
                  }
               }
               break;
            case 1:
               IMaxAttack.dealTrueDamage(attacker, target, target.func_110138_aP() * 0.75F);
               float yaw = attacker.field_70177_z;
               Vec3d attackerPos = attacker.func_174791_d();

               for(Entity entity : attacker.field_70170_p.func_72872_a(Entity.class, attacker.func_174813_aQ().func_72314_b((double)10.0F, (double)5.0F, (double)10.0F))) {
                  if (entity != attacker && entity != target && entity instanceof EntityLivingBase && !(entity instanceof EntityImmaterial)) {
                     Vec3d dir = entity.func_174791_d().func_178788_d(attackerPos);
                     if (!(dir.func_189985_c() > (double)100.0F)) {
                        float angle = (float)(MathHelper.func_181159_b(-dir.field_72450_a, dir.field_72449_c) * (double)57.29578F);
                        float dif = MathHelper.func_76135_e(LMath.degreeDifference(yaw, angle));
                        if (!(dif > 60.0F)) {
                           Vec3d loc = entity.func_174791_d();
                           CustomParticleConfig config = new CustomParticleConfig();
                           config.createInstance().setParticle(ParticleInit.GRAVITY_RING).setSpread((double)1.5F, (double)1.5F, (double)1.5F).setIgnoreRange(true);
                           IParticleSpawner.spawnParticle(entity.field_70170_p, config, loc);
                           IMaxAttack.dealTrueDamage(attacker, (EntityLivingBase)entity, ((EntityLivingBase)entity).func_110138_aP() * 0.33F);
                           dir = LMath.fastNormalize(dir).func_186678_a((double)5.0F);
                           entity.func_70024_g(dir.field_72450_a, dir.field_72448_b, dir.field_72449_c);
                           entity.field_70133_I = true;
                        }
                     }
                  }
               }
         }

         ItemStack other = attacker.func_184592_cb();
         attacker.func_184611_a(EnumHand.MAIN_HAND, other);
         attacker.func_184611_a(EnumHand.OFF_HAND, stack);
         return true;
      }
   }

   public void hitReaction(EntityPlayer player, Entity attacker, float damage, ItemStack stack) {
      if (!player.field_70170_p.field_72995_K) {
         if (player.func_184586_b(EnumHand.OFF_HAND) == stack) {
            if (this.getMode(stack) == 1) {
               if (this.isPaired(player, EnumHand.MAIN_HAND)) {
                  for(Entity entity : player.field_70170_p.func_72872_a(Entity.class, player.func_174813_aQ().func_72314_b((double)10.0F, (double)5.0F, (double)10.0F))) {
                     if (this.isProjectile(entity) && entity != attacker) {
                        entity.func_70106_y();
                        Vec3d loc = entity.func_174791_d();
                        CustomParticleConfig config = new CustomParticleConfig();
                        config.createInstance().setParticle(ParticleInit.GRAVITY_RING).setIgnoreRange(true);
                        IParticleSpawner.spawnParticle(entity.field_70170_p, config, loc);
                     }
                  }

               }
            }
         }
      }
   }

   public void potionAddReaction(EntityPlayer player, ItemStack stack, EnumHand hand, PotionEffect newEffect, PotionEffect prevEffect) {
      if (hand == EnumHand.OFF_HAND) {
         if (this.getMode(stack) == 0) {
            if (this.isPaired(player, EnumHand.MAIN_HAND)) {
               Potion newPotion = newEffect.func_188419_a();
               if (this.isBadPotion(newPotion)) {
                  List<Potion> removed = new ArrayList();

                  for(PotionEffect effect : player.func_70651_bq()) {
                     Potion potion = effect.func_188419_a();
                     if (this.isBadPotion(potion)) {
                        removed.add(potion);
                     }
                  }

                  if (!removed.isEmpty()) {
                     player.func_184589_d((Potion)removed.get(player.field_70170_p.field_73012_v.nextInt(removed.size())));
                  }

               }
            }
         }
      }
   }

   public void modeUpdate(ItemStack stack, EntityPlayer player) {
      this.toggleMode(stack);
   }

   @SideOnly(Side.CLIENT)
   public void func_77624_a(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      tooltip.add("Twin sword of the " + TextFmt.Light_Purple + "Dawn of Eternity" + TextFmt.Reset + ".");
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
            tooltip.add(TextFmt.Light_Purple + "Current mode: Hexcorum");
            tooltip.add(TextFmt.Red + "Main hand: Copy all negative effects to your target.");
            tooltip.add(TextFmt.Red + "50% Health True Damage");
            tooltip.add(TextFmt.Blue + "Off hand: When receiving a negative effect, cleanse a random negative effect you have.");
            break;
         case 1:
            tooltip.add(TextFmt.Gold + "Current mode: Sentinum");
            tooltip.add(TextFmt.Red + "Main hand: Send a shockwave behind your target and blast anything away.");
            tooltip.add(TextFmt.Red + "75% Health True Damage To Target, 33% Health True Damage Shockwave");
            tooltip.add(TextFmt.Blue + "Off hand: When damaged, destroy all nearby projectiles.");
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

   private boolean isBadPotion(Potion potion) {
      return potion.func_76398_f() || potion instanceof PotionBasic && ((PotionBasic)potion).negativeLostEffect();
   }

   private boolean isProjectile(Entity entity) {
      return entity instanceof EntityThrowable || entity instanceof EntityArrow || entity instanceof EntityFireball || entity instanceof EntityShulkerBullet;
   }

   private boolean isPaired(EntityLivingBase player, EnumHand other) {
      return player.func_184586_b(other).func_77973_b() instanceof ItemDawnOfEternity;
   }
}
