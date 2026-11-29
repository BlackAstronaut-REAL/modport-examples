package xol.lostinfinity.common.events;

import java.util.ArrayList;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingHealEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xol.lostinfinity.block.basic.ITetherable;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.DimensionInit;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.item.classify.IHealReactive;
import xol.lostinfinity.item.classify.ITransfusionEffect;
import xol.lostinfinity.mob.entity.base.EntityDeviantMob;
import xol.lostinfinity.mob.entity.base.EntityFloatingDeviant;
import xol.lostinfinity.mob.entity.base.EntityMultiLivesTameable;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.mob.entity.cthulhu.EntityCthulhu;
import xol.lostinfinity.mob.entity.misc.EntityGhostCopy;
import xol.lostinfinity.mob.entity.misc.EntityStarfiend;
import xol.lostinfinity.projectile.entity.EntityEnergyBurst;
import xol.lostinfinity.util.PotionBasic;
import xol.lostinfinity.util.damagesource.DeathMessage;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class EventsCreatureAction implements IMaxAttack {
   @SubscribeEvent
   public void deviantDropEvent(LivingDropsEvent event) {
      if ((event.getEntityLiving() instanceof EntityDeviantMob || event.getEntityLiving() instanceof EntityFloatingDeviant) && event.getEntityLiving().field_70170_p.field_73011_w.func_186058_p() == DimensionInit.celestialVoid) {
         event.setCanceled(true);
      }

   }

   @SubscribeEvent
   public void onEntityHeal(LivingHealEvent event) {
      EntityLivingBase entity = event.getEntityLiving();
      if (!entity.field_70170_p.field_72995_K) {
         if (entity instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer)entity;
            ItemStack main = player.func_184614_ca();
            ItemStack off = player.func_184592_cb();
            ItemStack reactive = null;
            if (main.func_77973_b() instanceof IHealReactive) {
               reactive = main;
            } else if (off.func_77973_b() instanceof IHealReactive) {
               reactive = off;
            }

            if (reactive != null) {
               float newHeal = ((IHealReactive)reactive.func_77973_b()).itemHealReaction(player, event.getAmount(), reactive);
               event.setAmount(newHeal);
            }
         }

         if (entity.func_70644_a(PotionInit.BLOOD_TOXIN)) {
            if (entity.func_110143_aJ() > 0.0F && !entity.field_70128_L) {
               int level = entity.func_70660_b(PotionInit.BLOOD_TOXIN).func_76458_c();
               float changedAmount = event.getAmount() * (0.0F + 0.2F * (float)level);
               IMaxAttack.dealPotionDamage(entity, changedAmount);
               if (entity.func_110143_aJ() <= 0.0F && entity instanceof EntityPlayer) {
                  DeathMessage.broadcastDeathMessage(entity.func_184102_h(), TextFmt.Red + entity.func_70005_c_() + " died of toxins.");
               }
            }

            event.setCanceled(true);
         }

         if (entity.func_70644_a(PotionInit.PLANESPLIT)) {
            float entityHP = entity.func_110143_aJ();
            int level = entity.func_70660_b(PotionInit.PLANESPLIT).func_76458_c();
            float hpCap = entity.func_110138_aP() * (0.9F - 0.1F * (float)level);
            if (entityHP + event.getAmount() > hpCap) {
               event.setAmount(hpCap - entityHP);
            }
         }
      }

   }

   @SubscribeEvent
   public void onTickEvent(LivingEvent.LivingUpdateEvent event) {
      EntityLivingBase entity = event.getEntityLiving();
      if (entity.func_70644_a(PotionInit.LAST_BREATH) && !entity.field_70170_p.field_72995_K && entity.field_70173_aa % 10 == 0) {
         int level = entity.func_70660_b(PotionInit.LAST_BREATH).func_76458_c();
         float entityMaxHp = entity.func_110138_aP();
         IMaxAttack.dealPotionDamage(entity, entityMaxHp / (float)(20 - 2 * level));
         if (entity.func_110143_aJ() <= 0.0F && entity instanceof EntityPlayer) {
            DeathMessage.broadcastDeathMessage(entity.func_184102_h(), TextFmt.Red + entity.func_70005_c_() + " took their final breath.");
         }
      }

      if (entity.func_70644_a(PotionInit.TRANSFUSION) && !entity.field_70170_p.field_72995_K) {
         int amplifier = entity.func_70660_b(PotionInit.TRANSFUSION).func_76458_c();

         for(EntityLivingBase nearPlayer : entity.field_70170_p.func_72872_a(EntityLivingBase.class, (new AxisAlignedBB(entity.func_180425_c())).func_186662_g((double)(2 + amplifier * 3)))) {
            if (!nearPlayer.func_110124_au().equals(entity.func_110124_au()) && !nearPlayer.func_70644_a(PotionInit.TRANSFUSION) && nearPlayer.func_70651_bq().size() > 0) {
               ArrayList<Potion> toRemove = new ArrayList();

               for(PotionEffect effect : nearPlayer.func_70651_bq()) {
                  Potion potion = effect.func_188419_a();
                  if (potion instanceof PotionBasic && !((PotionBasic)potion).negativeLostEffect() || !(potion instanceof PotionBasic) && !potion.func_76398_f()) {
                     toRemove.add(effect.func_188419_a());
                     entity.func_70690_d(effect);
                  }
               }

               for(Potion potion : toRemove) {
                  nearPlayer.func_184589_d(potion);
               }

               if (entity instanceof EntityPlayer) {
                  ItemStack mainHand = entity.func_184614_ca();
                  ItemStack offhand = entity.func_184592_cb();
                  if (mainHand.func_77973_b() instanceof ITransfusionEffect) {
                     ITransfusionEffect transfusible = (ITransfusionEffect)mainHand.func_77973_b();
                     transfusible.transfuse((EntityPlayer)entity, nearPlayer, EnumHand.MAIN_HAND, mainHand, toRemove);
                  }

                  if (offhand.func_77973_b() instanceof ITransfusionEffect) {
                     ITransfusionEffect transfusible = (ITransfusionEffect)offhand.func_77973_b();
                     transfusible.transfuse((EntityPlayer)entity, nearPlayer, EnumHand.OFF_HAND, offhand, toRemove);
                  }
               }
            }
         }
      }

      if (entity.func_70644_a(PotionInit.NITROUS) && entity.field_70173_aa % 20 == 0 && !entity.field_70170_p.field_72995_K) {
         int level = entity.func_70660_b(PotionInit.NITROUS).func_76458_c();

         for(EntityLivingBase near_entity : entity.field_70170_p.func_72872_a(EntityLivingBase.class, entity.func_174813_aQ().func_186662_g((double)7.0F))) {
            if (!near_entity.func_110124_au().equals(entity.func_110124_au())) {
               boolean canDealTrue = level >= 1;
               if (canDealTrue && near_entity.func_70032_d(entity) < 3.0F) {
                  IMaxAttack.dealTrueDamage(entity, near_entity, near_entity.func_110138_aP() * 0.75F);
               } else {
                  IMaxAttack.dealMaxHealth(entity, near_entity, 4, 3.0F);
               }
            }
         }

         entity.field_70170_p.func_184133_a((EntityPlayer)null, entity.func_180425_c(), SoundInit.GENERIC_WEAPON_11, SoundCategory.PLAYERS, 0.5F, 0.7F + 0.6F * entity.field_70170_p.field_73012_v.nextFloat());

         for(float angle = 0.0F; (double)angle <= (Math.PI * 2D); angle = (float)((double)angle + (Math.PI / 8D))) {
            double velocity_x = (double)10.0F * Math.cos((double)angle);
            double velocity_z = (double)10.0F * Math.sin((double)angle);
            CustomParticleConfig config1 = new CustomParticleConfig();
            config1.createInstance().setParticle(ParticleInit.FLAME_LARGE).setSpread((double)1.0F, (double)0.0F, (double)1.0F).setSpeed(0.3, (double)0.0F, 0.3).setVelSpread((double)1.0F, (double)0.0F, (double)1.0F).setCount(9).setIgnoreRange(true);
            IParticleSpawner.spawnParticle(entity.field_70170_p, config1, entity.field_70165_t + velocity_x / (double)2.0F, entity.field_70163_u + (double)1.0F, entity.field_70161_v + velocity_z / (double)2.0F);
         }
      }

      if (entity.func_70644_a(PotionInit.PLANESPLIT) && !entity.field_70170_p.field_72995_K) {
         int level = entity.func_70660_b(PotionInit.PLANESPLIT).func_76458_c();
         float hpCap = entity.func_110138_aP() * (0.9F - 0.1F * (float)level);
         if (entity.func_110143_aJ() > hpCap + 0.1F) {
            entity.func_70606_j(hpCap);
         }

         if (entity.field_70173_aa % 3 == 0 && entity instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer)entity;
            Random rand = player.field_70170_p.field_73012_v;
            float rYaw = player.field_70177_z * ((float)Math.PI / 180F);
            float x = -MathHelper.func_76126_a(rYaw);
            float z = MathHelper.func_76134_b(rYaw);
            Vec3d look = player.func_174791_d().func_178788_d((new Vec3d((double)x * (double)2.5F, (double)0.0F, (double)z * (double)2.5F)).func_178785_b(-0.7F + 1.4F * rand.nextFloat()));
            EntityGhostCopy ghost = new EntityGhostCopy(player.field_70170_p);
            ghost.setCopiedPlay(player);
            ghost.func_70107_b(look.field_72450_a, player.field_70163_u + (double)0.5F, look.field_72449_c);
            player.field_70170_p.func_72838_d(ghost);
            if (entity.field_70173_aa % 18 == 0) {
               switch (rand.nextInt(4)) {
                  case 0:
                     player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundInit.APPARITION_1, SoundCategory.PLAYERS, 0.5F, 0.9F + rand.nextFloat() * 0.2F);
                     break;
                  case 1:
                     player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundInit.APPARITION_2, SoundCategory.PLAYERS, 0.5F, 0.9F + rand.nextFloat() * 0.2F);
                     break;
                  case 2:
                     player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundInit.APPARITION_3, SoundCategory.PLAYERS, 0.5F, 0.9F + rand.nextFloat() * 0.2F);
                     break;
                  case 3:
                     player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundInit.APPARITION_4, SoundCategory.PLAYERS, 0.5F, 0.9F + rand.nextFloat() * 0.2F);
               }
            }
         }
      }

      if (entity.func_70644_a(PotionInit.INTANGIBLE) && !entity.field_70170_p.field_72995_K) {
         ItemStack offhand = entity.func_184592_cb();
         if (!offhand.func_190926_b()) {
            ItemStack droppedCopy = offhand.func_77946_l();
            EntityItem stolenItem = new EntityItem(entity.field_70170_p, entity.field_70165_t, entity.field_70163_u + (double)1.0F, entity.field_70161_v, droppedCopy);
            stolenItem.field_70159_w = (double)0.0F;
            stolenItem.field_70181_x = (double)0.0F;
            stolenItem.field_70179_y = (double)0.0F;
            entity.field_70170_p.func_72838_d(stolenItem);
            entity.func_184611_a(EnumHand.OFF_HAND, ItemStack.field_190927_a);
         }
      }

      if (entity.func_70644_a(PotionInit.GRAVITATIONAL)) {
         int level = entity.func_70660_b(PotionInit.GRAVITATIONAL).func_76458_c();
         double force = 0.05 + 0.05 * (double)level;
         int size = 3 + level * 5;

         for(EntityLivingBase near_entity : entity.field_70170_p.func_72872_a(EntityLivingBase.class, entity.func_174813_aQ().func_72314_b((double)size, (double)size, (double)size))) {
            if (!near_entity.func_110124_au().equals(entity.func_110124_au())) {
               near_entity.func_70024_g(Math.signum(entity.field_70165_t - near_entity.field_70165_t) * force, Math.signum(entity.field_70163_u - near_entity.field_70163_u) * force, Math.signum(entity.field_70161_v - near_entity.field_70161_v) * force);
               near_entity.field_70133_I = true;
            }
         }
      }

      if (entity.func_70644_a(PotionInit.ULTRAHEAVY)) {
         int level = entity.func_70660_b(PotionInit.ULTRAHEAVY).func_76458_c();
         if (entity.field_70181_x > (double)0.7F) {
            entity.func_70024_g((double)0.0F, -((double)0.5F + 0.2 * (double)level), (double)0.0F);
         }
      }

      if (entity.func_70644_a(PotionInit.UNLEASHING)) {
         int level = entity.func_70660_b(PotionInit.UNLEASHING).func_76458_c();
         int duration = entity.func_70660_b(PotionInit.UNLEASHING).func_76459_b();
         if (!entity.field_70170_p.field_72995_K) {
            if (entity.field_70173_aa % 60 == 0) {
               entity.func_70690_d(new PotionEffect(PotionInit.UNLEASHING, duration, Math.min(level + 1, 9)));
            }

            if (entity.field_70173_aa % (21 - level * 2) == 0) {
               EntityEnergyBurst shot = new EntityEnergyBurst(entity.field_70170_p, entity);
               shot.setThrower(entity);
               shot.shootNoVel(entity, entity.field_70125_A, entity.field_70177_z, 0.0F, 2.0F, 0.0F);
               entity.field_70170_p.func_72838_d(shot);
               entity.field_70170_p.func_184133_a((EntityPlayer)null, entity.func_180425_c(), SoundInit.LASER_WEAPON_7, SoundCategory.PLAYERS, 0.4F, 0.8F + entity.field_70170_p.field_73012_v.nextFloat() * 0.4F);
            }
         }
      }

      if (entity.func_70644_a(PotionInit.CONTAGIOUS) && !entity.field_70170_p.field_72995_K && entity.func_70644_a(PotionInit.PLAGUE)) {
         int level = entity.func_70660_b(PotionInit.PLAGUE).func_76458_c();
         if (level < 4 && entity.field_70173_aa % 100 == 0) {
            int duration = entity.func_70660_b(PotionInit.PLAGUE).func_76459_b();
            entity.func_70690_d(new PotionEffect(PotionInit.PLAGUE, duration, level + 1));
         }
      }

      if (entity.func_70644_a(PotionInit.RACING_HEART) && !entity.field_70170_p.field_72995_K) {
         int duration = entity.func_70660_b(PotionInit.RACING_HEART).func_76459_b();
         if (duration <= 1) {
            if (entity.func_110143_aJ() < entity.func_110138_aP() / 2.0F && !entity.field_70128_L) {
               entity.func_70106_y();
               if (entity instanceof EntityPlayer) {
                  DeathMessage.broadcastDeathMessage(entity.func_184102_h(), TextFmt.Red + entity.func_70005_c_() + " had a heart attack.");
               }
            }
         } else if (entity.field_70173_aa % 5 == 0) {
            entity.func_70691_i(entity.func_110138_aP() * 0.1F);
         }
      }

      if (entity.func_70644_a(PotionInit.SUPERCHARGED) && !entity.field_70170_p.field_72995_K && entity.field_70173_aa % 5 == 0) {
         entity.func_70691_i(entity.func_110138_aP() * 0.1F);
      }

      if (entity.func_70644_a(PotionInit.TERRIFIED) && !entity.field_70170_p.field_72995_K && entity instanceof EntityLiving) {
         double radius = (double)8.0F;

         for(EntityLivingBase near : entity.field_70170_p.func_72872_a(EntityLivingBase.class, (new AxisAlignedBB(entity.func_180425_c())).func_186662_g(radius))) {
            if (near.func_70644_a(PotionInit.FEARED)) {
               Vec3d dir = entity.func_174791_d().func_178788_d(near.func_174791_d()).func_72432_b();
               entity.func_70024_g(dir.field_72450_a / (double)10.0F, dir.field_72448_b / (double)10.0F + 0.1, dir.field_72449_c / (double)10.0F);
               entity.field_70133_I = true;
            }
         }
      }

      if (entity.func_70644_a(PotionInit.TETHERED) && !entity.field_70170_p.field_72995_K) {
         this.tether(event);
      }

      if (entity.func_70644_a(PotionInit.PLAGUE) && !entity.field_70170_p.field_72995_K) {
         int level = entity.func_70660_b(PotionInit.PLAGUE).func_76458_c();
         float entityMaxHp = entity.func_110138_aP();
         int tickDiv = Math.max(2, 50 - 5 * level);
         if (entity.field_70173_aa % tickDiv == 0) {
            IMaxAttack.dealPotionDamage(entity, entityMaxHp / 3.0F);
            if (entity.func_110143_aJ() <= 0.0F) {
               this.doContagion(entity, level);
               if (entity instanceof EntityPlayer) {
                  DeathMessage.broadcastDeathMessage(entity.func_184102_h(), TextFmt.Dark_Green + entity.func_70005_c_() + " has succumbed to the plague.");
               }
            }
         }
      }

      if (entity.func_70644_a(PotionInit.MIASMA) && !entity.field_70170_p.field_72995_K) {
         double radius = (double)(5 + entity.func_70660_b(PotionInit.MIASMA).func_76458_c() * 3);

         for(EntityMob nearEntity : entity.field_70170_p.func_72872_a(EntityMob.class, (new AxisAlignedBB(entity.func_180425_c())).func_186662_g(radius))) {
            if (!nearEntity.func_110124_au().equals(entity.func_110124_au())) {
               EntityLivingBase target = nearEntity.func_70638_az();
               if (target != null && target.func_110124_au().equals(entity.func_110124_au())) {
                  EntityLivingBase nearest = null;
                  double minDist = (double)99.0F;

                  for(EntityLivingBase near : entity.field_70170_p.func_72872_a(EntityLivingBase.class, (new AxisAlignedBB(nearEntity.func_180425_c())).func_186662_g(radius))) {
                     if (!near.func_110124_au().equals(entity.func_110124_au()) && !near.func_110124_au().equals(nearEntity.func_110124_au())) {
                        double dist = (double)near.func_70032_d(nearEntity);
                        if (dist < minDist) {
                           minDist = dist;
                           nearest = near;
                        }
                     }
                  }

                  nearEntity.func_70624_b(nearest);
                  CustomParticleConfig config1 = new CustomParticleConfig();
                  config1.createInstance().setParticle(ParticleInit.MIASMA).setSpread((double)4.0F, (double)1.0F, (double)4.0F).setCount(5).setIgnoreRange(true);
                  IParticleSpawner.spawnParticle(entity.field_70170_p, config1, nearEntity.field_70165_t, nearEntity.field_70163_u + (double)(nearEntity.field_70131_O / 2.0F), nearEntity.field_70161_v);
                  entity.field_70170_p.func_184133_a((EntityPlayer)null, nearEntity.func_180425_c(), SoundInit.MIND_CONTROL_POTION, SoundCategory.PLAYERS, 1.5F, 0.7F + entity.field_70170_p.field_73012_v.nextFloat() * 0.6F);
               }
            }
         }
      }

   }

   private void tether(LivingEvent.LivingUpdateEvent event) {
      int radius = 7;
      double pullSpeed = 0.4;
      BlockPos logPos = this.getNearestLog(event, radius);
      if (logPos != null) {
         double x = event.getEntity().field_70165_t;
         double y = event.getEntity().field_70163_u;
         double z = event.getEntity().field_70161_v;
         double diffX = (double)logPos.func_177958_n() - x;
         double diffY = (double)logPos.func_177956_o() - y;
         double diffZ = (double)logPos.func_177952_p() - z;
         Vec3d dir = new Vec3d(diffX, diffY, diffZ);
         dir.func_72432_b();
         event.getEntity().field_70159_w = dir.field_72450_a * pullSpeed;
         event.getEntity().field_70181_x = dir.field_72448_b * pullSpeed;
         event.getEntity().field_70179_y = dir.field_72449_c * pullSpeed;
         event.getEntity().field_70133_I = true;
      }

   }

   private BlockPos getNearestLog(LivingEvent.LivingUpdateEvent event, int radius) {
      double minDist = (double)99.0F;
      BlockPos nearest = null;
      BlockPos entityPos = event.getEntity().func_180425_c();

      for(int x = entityPos.func_177958_n() - radius; x <= entityPos.func_177958_n() + radius; ++x) {
         for(int y = entityPos.func_177956_o() - radius; y <= entityPos.func_177956_o() + radius; ++y) {
            for(int z = entityPos.func_177952_p() - radius; z <= entityPos.func_177952_p() + radius; ++z) {
               BlockPos pos = new BlockPos(x, y, z);
               IBlockState state = event.getEntity().field_70170_p.func_180495_p(pos);
               if (state.func_177230_c() instanceof ITetherable) {
                  double dist = pos.func_185332_f(entityPos.func_177958_n(), entityPos.func_177956_o(), entityPos.func_177952_p());
                  if (dist <= minDist) {
                     minDist = dist;
                     nearest = new BlockPos(pos);
                  }
               }
            }
         }
      }

      return nearest;
   }

   private void doContagion(EntityLivingBase entity, int level) {
      if (entity.func_70644_a(PotionInit.CONTAGIOUS)) {
         for(EntityLivingBase near_pl : entity.field_70170_p.func_72872_a(EntityLivingBase.class, entity.func_174813_aQ().func_72314_b((double)10.0F, (double)4.0F, (double)10.0F))) {
            near_pl.func_70690_d(new PotionEffect(PotionInit.PLAGUE, 300, level));
            near_pl.func_70690_d(new PotionEffect(PotionInit.CONTAGIOUS, 300, level));
         }

         CustomParticleConfig config1 = new CustomParticleConfig();
         config1.createInstance().setParticle(ParticleInit.GLOOM_BURST).setSpread((double)1.0F, (double)1.0F, (double)1.0F).setCount(3).setIgnoreRange(true);
         IParticleSpawner.spawnParticle(entity.field_70170_p, config1, entity.field_70165_t, entity.field_70163_u + (double)(entity.field_70131_O / 2.0F), entity.field_70161_v);
         entity.field_70170_p.func_184133_a((EntityPlayer)null, entity.func_180425_c(), SoundInit.MAGIC_WEAPON_7, SoundCategory.PLAYERS, 1.0F, 1.0F);
         entity.func_70674_bp();
      }

   }

   @SubscribeEvent
   public void onEntityDeath(LivingDeathEvent event) {
      if (!(event.getEntity() instanceof EntityPlayer)) {
         if (event.getEntity() instanceof EntityStarfiend) {
            EntityStarfiend fiend = (EntityStarfiend)event.getEntity();
            if (fiend.getScaleType() != 9) {
               fiend.setScaleType((byte)(fiend.getScaleType() + 1));
               fiend.func_70606_j(Float.MAX_VALUE);
               event.setCanceled(true);
            }
         } else if (event.getEntity() instanceof EntityMultipleLives) {
            EntityMultipleLives creature = (EntityMultipleLives)event.getEntity();
            if (!creature.onFinalLife()) {
               creature.takewayLife();
               creature.func_70606_j(Float.MAX_VALUE);
               event.setCanceled(true);
            } else {
               boolean flag = true;
               if (creature instanceof EntityDeviantMob) {
                  EntityDeviantMob deviant = (EntityDeviantMob)creature;
                  if (deviant.getMutation() != 0 && !deviant.atMaxMutation()) {
                     flag = false;
                     deviant.updateSupermutationAI();
                     deviant.func_70606_j(Float.MAX_VALUE);
                     deviant.increaseMutation();
                     deviant.setLivesCount(0);
                     event.setCanceled(true);
                  }
               }

               if (creature instanceof EntityCthulhu) {
                  EntityCthulhu cthulhu = (EntityCthulhu)creature;
                  if (!cthulhu.isEssenceCharged()) {
                     flag = false;
                     cthulhu.func_70606_j(Float.MAX_VALUE);
                     cthulhu.setLivesCount(cthulhu.numberOfLives());
                     event.setCanceled(true);
                  }
               }

               if (flag && !creature.didDeathAction()) {
                  creature.trueDeathAction();
                  creature.deathActionComplete();
               }
            }
         } else if (event.getEntity() instanceof EntityMultiLivesTameable) {
            EntityMultiLivesTameable creature = (EntityMultiLivesTameable)event.getEntity();
            if (!creature.onFinalLife()) {
               creature.takewayLife();
               creature.func_70606_j(Float.MAX_VALUE);
               event.setCanceled(true);
            } else if (!creature.didDeathAction()) {
               creature.trueDeathAction();
               creature.deathActionComplete();
            }
         }
      }

   }
}
