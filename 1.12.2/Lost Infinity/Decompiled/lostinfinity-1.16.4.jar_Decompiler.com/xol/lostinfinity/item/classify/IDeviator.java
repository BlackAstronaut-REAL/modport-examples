package xol.lostinfinity.item.classify;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntityCaveSpider;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntityEvoker;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.entity.monster.EntityHusk;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntityPolarBear;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntitySnowman;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.monster.EntityStray;
import net.minecraft.entity.monster.EntityVex;
import net.minecraft.entity.monster.EntityWitch;
import net.minecraft.entity.monster.EntityWitherSkeleton;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityLlama;
import net.minecraft.entity.passive.EntityMooshroom;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.DimensionInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityDeviantMob;
import xol.lostinfinity.mob.entity.base.EntityDeviantPrime;
import xol.lostinfinity.mob.entity.boss.EntityDeviantWither;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantBat;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantBear;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantBlaze;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantCaveSpider;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantChicken;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantCow;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantCreeper;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantDimTrader;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantEnderman;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantEvoker;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantGhast;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantGolem;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantGuardian;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantHorse;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantHusk;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantLlama;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantMagmacube;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantMooshroom;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantOcelote;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantPig;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantPiglin;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantSheep;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantSkeleton;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantSlime;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantSlimeStrider;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantSnowman;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantSpider;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantSquid;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantStray;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantVex;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantWitch;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantWitherSkeleton;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantWolf;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantZombie;
import xol.lostinfinity.mob.entity.misc.EntityDimensionalMerchant;
import xol.lostinfinity.mob.entity.misc.EntitySlimeStrider;

public interface IDeviator {
   default boolean deviateCreature(ItemStack stack, EntityPlayer attacker, Entity target) {
      boolean flag = false;
      if (!attacker.field_70170_p.field_72995_K) {
         EntityDeviantMob newEntity = getDeviant(attacker.field_70170_p, target);
         if (newEntity != null) {
            newEntity.func_70107_b(target.field_70165_t, target.field_70163_u, target.field_70161_v);
            target.func_70106_y();
            attacker.field_70170_p.func_72838_d(newEntity);
            pushPlayersAway(attacker.field_70170_p, (EntityLiving)target, attacker);
            flag = true;
         }
      } else {
         for(int i = 0; i < 12; ++i) {
            attacker.field_70170_p.func_175688_a(EnumParticleTypes.SPELL_MOB, target.field_70165_t + (attacker.field_70170_p.field_73012_v.nextDouble() - (double)0.5F) * (double)target.field_70130_N * (double)2.0F, target.field_70163_u + attacker.field_70170_p.field_73012_v.nextDouble() * (double)target.field_70131_O * (double)2.0F - (double)0.25F, target.field_70161_v + (attacker.field_70170_p.field_73012_v.nextDouble() - (double)0.5F) * (double)target.field_70130_N * (double)2.0F, (attacker.field_70170_p.field_73012_v.nextDouble() - (double)0.5F) * (double)2.0F, -attacker.field_70170_p.field_73012_v.nextDouble(), (attacker.field_70170_p.field_73012_v.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
         }
      }

      return flag;
   }

   default boolean superMutateCreature(ItemStack stack, EntityPlayer attacker, Entity target) {
      boolean flag = false;
      if (target instanceof EntityDeviantMob) {
         EntityDeviantMob deviant = (EntityDeviantMob)target;
         if (deviant.getMutation() == 0) {
            if (!attacker.field_70170_p.field_72995_K) {
               deviant.setMutation(1);
               deviant.updateSupermutationAI();
            }

            flag = true;
         }
      } else if (target instanceof EntityDeviantPrime && !attacker.field_70170_p.field_72995_K) {
         attacker.func_145747_a(new TextComponentString(TextFmt.Red + "The deviant resists the power from the supermutation rod."));
         target.func_184185_a(SoundInit.MIRRORZOMBIE_REFLECT, 3.0F, 1.0F);
      }

      if (flag) {
         if (attacker.field_70170_p.field_72995_K) {
            for(int i = 0; i < 12; ++i) {
               attacker.field_70170_p.func_175688_a(EnumParticleTypes.LAVA, target.field_70165_t + (attacker.field_70170_p.field_73012_v.nextDouble() - (double)0.5F) * (double)target.field_70130_N, target.field_70163_u + attacker.field_70170_p.field_73012_v.nextDouble() * (double)target.field_70131_O - (double)0.25F, target.field_70161_v + (attacker.field_70170_p.field_73012_v.nextDouble() - (double)0.5F) * (double)target.field_70130_N, (attacker.field_70170_p.field_73012_v.nextDouble() - (double)0.5F) * (double)2.0F, -attacker.field_70170_p.field_73012_v.nextDouble(), (attacker.field_70170_p.field_73012_v.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
            }
         } else {
            target.func_184185_a(SoundInit.SUPERMUTATION, 3.0F, 1.0F);
         }
      }

      return flag;
   }

   default boolean ultimatumMutation(ItemStack stack, EntityPlayer attacker, Entity target) {
      boolean flag = false;
      if (attacker.field_70170_p.field_73011_w.func_186058_p() == DimensionInit.celestialVoid) {
         if (target instanceof EntityWither) {
            if (!attacker.field_70170_p.field_72995_K) {
               EntityDeviantWither deviant_replacement = new EntityDeviantWither(attacker.field_70170_p);
               deviant_replacement.func_70107_b(target.field_70165_t, target.field_70163_u, target.field_70161_v);
               target.func_70106_y();
               attacker.field_70170_p.func_72838_d(deviant_replacement);
               pushPlayersAway(attacker.field_70170_p, (EntityLiving)target, attacker);
               target.func_184185_a(SoundInit.DEVIATION, 3.0F, 1.0F);
            }

            flag = true;
         } else if (target instanceof EntityEvoker) {
            if (!attacker.field_70170_p.field_72995_K) {
               EntityDeviantEvoker deviant_replacement = new EntityDeviantEvoker(attacker.field_70170_p);
               deviant_replacement.func_70107_b(target.field_70165_t, target.field_70163_u, target.field_70161_v);
               target.func_70106_y();
               attacker.field_70170_p.func_72838_d(deviant_replacement);
               pushPlayersAway(attacker.field_70170_p, (EntityLiving)target, attacker);
               target.func_184185_a(SoundInit.DEVIATION, 3.0F, 1.0F);
            }

            flag = true;
         }
      }

      return flag;
   }

   static void pushPlayersAway(World worldIn, Entity creature, EntityPlayer playerIn) {
      creature.func_184185_a(SoundInit.DEVIATION, 2.0F, 1.0F);

      for(EntityPlayer e : worldIn.func_72872_a(EntityPlayer.class, creature.func_174813_aQ().func_72314_b((double)4.0F, (double)4.0F, (double)4.0F))) {
         e.func_70024_g(Math.signum(creature.field_70165_t - e.field_70165_t) * -0.89, 0.35, Math.signum(creature.field_70161_v - e.field_70161_v) * -0.89);
         e.field_70133_I = true;
      }

   }

   static EntityDeviantMob getDeviant(World world, Entity entity) {
      if (entity instanceof EntityPolarBear) {
         return new EntityDeviantBear(world);
      } else if (entity instanceof EntityWolf) {
         return new EntityDeviantWolf(world);
      } else if (entity instanceof EntityHorse) {
         return new EntityDeviantHorse(world);
      } else if (entity instanceof EntityPig) {
         return new EntityDeviantPig(world);
      } else if (entity instanceof EntitySheep) {
         return new EntityDeviantSheep(world);
      } else if (entity instanceof EntityHusk) {
         return new EntityDeviantHusk(world);
      } else if (entity instanceof EntityBlaze) {
         return new EntityDeviantBlaze(world);
      } else if (entity instanceof EntityChicken) {
         return new EntityDeviantChicken(world);
      } else if (entity instanceof EntityWitherSkeleton) {
         return new EntityDeviantWitherSkeleton(world);
      } else if (entity instanceof EntityMooshroom) {
         return new EntityDeviantMooshroom(world);
      } else if (entity instanceof EntityCow) {
         return new EntityDeviantCow(world);
      } else if (entity instanceof EntityOcelot) {
         return new EntityDeviantOcelote(world);
      } else if (entity instanceof EntityCreeper) {
         return new EntityDeviantCreeper(world);
      } else if (entity instanceof EntityGuardian) {
         return new EntityDeviantGuardian(world);
      } else if (entity instanceof EntityGhast) {
         return new EntityDeviantGhast(world);
      } else if (entity instanceof EntityEnderman) {
         return new EntityDeviantEnderman(world);
      } else if (entity instanceof EntityLlama) {
         return new EntityDeviantLlama(world);
      } else if (entity instanceof EntityMagmaCube) {
         return new EntityDeviantMagmacube(world);
      } else if (entity instanceof EntityPigZombie) {
         return new EntityDeviantPiglin(world);
      } else if (entity instanceof EntitySkeleton) {
         return new EntityDeviantSkeleton(world);
      } else if (entity instanceof EntitySlime) {
         return new EntityDeviantSlime(world);
      } else if (entity instanceof EntitySquid) {
         return new EntityDeviantSquid(world);
      } else if (entity instanceof EntitySlimeStrider) {
         return new EntityDeviantSlimeStrider(world);
      } else if (entity instanceof EntitySnowman) {
         return new EntityDeviantSnowman(world);
      } else if (entity instanceof EntityCaveSpider) {
         return new EntityDeviantCaveSpider(world);
      } else if (entity instanceof EntitySpider) {
         return new EntityDeviantSpider(world);
      } else if (entity instanceof EntityStray) {
         return new EntityDeviantStray(world);
      } else if (entity instanceof EntityVex) {
         return new EntityDeviantVex(world);
      } else if (entity instanceof EntityWitch) {
         return new EntityDeviantWitch(world);
      } else if (entity instanceof EntityZombie) {
         return new EntityDeviantZombie(world);
      } else if (entity instanceof EntityIronGolem) {
         return new EntityDeviantGolem(world);
      } else if (entity instanceof EntityBat) {
         return new EntityDeviantBat(world);
      } else {
         return entity instanceof EntityDimensionalMerchant ? new EntityDeviantDimTrader(world) : null;
      }
   }
}
