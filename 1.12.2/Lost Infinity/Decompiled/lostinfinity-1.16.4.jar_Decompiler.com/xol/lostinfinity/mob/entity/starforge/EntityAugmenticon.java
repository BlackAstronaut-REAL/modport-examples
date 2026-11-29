package xol.lostinfinity.mob.entity.starforge;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.ai.IBasicAI;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.projectile.entity.EntityClusterBlast;
import xol.lostinfinity.projectile.entity.EntityExplosiveGoo;
import xol.lostinfinity.projectile.entity.EntityTetherBall;
import xol.lostinfinity.util.coordinates.GalaxyCoordinates;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityAugmenticon extends EntityMultipleLives implements IMaxAttack, IBasicAI {
   private List<String> abilities = new ArrayList();
   private String lastAbility = "none";
   private boolean lastTextBlue = false;

   public EntityAugmenticon(World worldIn) {
      super(worldIn);
      this.func_70105_a(3.0F, 3.0F);
   }

   protected void func_184651_r() {
      this.initBasicTasks(this);
   }

   private int getAbilityTimer() {
      return Math.max(80 - 5 * this.abilities.size(), 20);
   }

   public void addAbility(String ability) {
      this.abilities.add(ability);
   }

   private String getRandomAbility() {
      int pick = this.field_70146_Z.nextInt(this.abilities.size());
      return (String)this.abilities.get(pick);
   }

   private AxisAlignedBB getArenaAABB() {
      return GalaxyCoordinates.getAugmenticonAABB();
   }

   protected void updateLifeAction() {
      int lifePercent = Math.round((float)(100 * (this.numberOfLives() - this.getLivesCount()) / this.numberOfLives()));
      AxisAlignedBB pullBox = (new AxisAlignedBB(this.func_180425_c())).func_186662_g((double)45.0F);

      for(EntityPlayer entity : this.field_70170_p.func_72872_a(EntityPlayer.class, pullBox)) {
         entity.func_145747_a(new TextComponentString(TextFmt.Gold + "The Augmenticon is at " + lifePercent + "% health."));
      }

   }

   private void doAbility(String abilityName) {
      this.lastAbility = abilityName;
      switch (abilityName) {
         case "dash":
            this.abilityDash();
            break;
         case "slam":
            this.abilitySlam();
            break;
         case "invisibility":
            this.abilityInvisibility();
            break;
         case "forcefield":
            this.abilityForcefield();
            break;
         case "teleport":
            this.abilityTeleport();
            break;
         case "heal":
            this.abilityHeal();
            break;
         case "hurt":
            this.abilityHurt();
            break;
         case "summon":
            this.abilitySummon();
            break;
         case "blight":
            this.abilityBlight();
            break;
         case "plague":
            this.abilityPlague();
            break;
         case "emp":
            this.abilityEMP();
            break;
         case "shatter":
            this.abilityShatter();
            break;
         case "tether":
            this.abilityTether();
            break;
         case "unleash":
            this.abilityUnleash();
            break;
         case "gravity":
            this.abilityGravity();
            break;
         case "nightmares":
            this.abilityNightmares();
            break;
         case "explosive":
            this.abilityExplosive();
            break;
         case "trailing":
            this.abilityTrailing();
            break;
         case "destructive":
            this.abilityDestructive();
            break;
         case "regenerative":
            this.abilityRegenerative();
      }

   }

   private void abilityRegenerative() {
      this.messagePlayers("REGENERATIVE");
      int maxLives = this.numberOfLives();
      int curLives = this.remainingLives();
      if (maxLives / 10 + curLives < maxLives) {
         this.setLivesCount(maxLives / 10 + curLives);
      } else {
         this.setLivesCount(maxLives);
      }

   }

   private void abilityDestructive() {
      this.messagePlayers("DESTRUCTIVE");
   }

   private void abilityTrailing() {
      this.messagePlayers("TRAILING");
   }

   private void abilityExplosive() {
      this.messagePlayers("EXPLOSIVE");
      if (this.func_70638_az() != null) {
         EntityLivingBase target = this.func_70638_az();
         this.func_70024_g((target.field_70165_t - this.field_70165_t) * 0.145, 0.6, (target.field_70161_v - this.field_70161_v) * 0.145);
         this.field_70133_I = true;
      }

   }

   private void abilityNightmares() {
      this.messagePlayers("NIGHTMARES");
      BlockPos spawn1 = new BlockPos(1575, 10, -540);
      BlockPos spawn2 = new BlockPos(1565, 10, -556);
      BlockPos spawn3 = new BlockPos(1578, 10, -563);
      EntitySightwalker walker1 = new EntitySightwalker(this.field_70170_p);
      walker1.func_70634_a((double)spawn1.func_177958_n(), (double)spawn1.func_177956_o(), (double)spawn1.func_177952_p());
      this.field_70170_p.func_72838_d(walker1);
      EntitySightwalker walker2 = new EntitySightwalker(this.field_70170_p);
      walker2.func_70634_a((double)spawn2.func_177958_n(), (double)spawn2.func_177956_o(), (double)spawn2.func_177952_p());
      this.field_70170_p.func_72838_d(walker2);
      EntityRavager ravager = new EntityRavager(this.field_70170_p);
      ravager.func_70634_a((double)spawn3.func_177958_n(), (double)spawn3.func_177956_o(), (double)spawn3.func_177952_p());
      this.field_70170_p.func_72838_d(ravager);
   }

   private void abilityGravity() {
      this.messagePlayers("GRAVITY");
      this.func_70690_d(new PotionEffect(PotionInit.GRAVITATIONAL, 100, 4));
   }

   private void abilityUnleash() {
      this.messagePlayers("UNLEASH");
      this.func_70690_d(new PotionEffect(PotionInit.UNLEASHING, 200, 4));
   }

   private void abilityTether() {
      this.messagePlayers("TETHER");
   }

   private void abilityShatter() {
      this.messagePlayers("SHATTER");

      for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
         near_pl.func_70690_d(new PotionEffect(PotionInit.SHATTERED, 200, 3));
      }

   }

   private void abilityEMP() {
      this.messagePlayers("EMP");

      for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
         near_pl.func_70690_d(new PotionEffect(PotionInit.NULLIFIED, 200));
      }

   }

   private void abilityPlague() {
      this.messagePlayers("PLAGUE");

      for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
         near_pl.func_70690_d(new PotionEffect(PotionInit.PLAGUE, this.getAbilityTimer(), 4));
      }

   }

   private void abilityBlight() {
      this.messagePlayers("BLIGHT");

      for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
         near_pl.func_70690_d(new PotionEffect(PotionInit.BLIGHTED, 200, 5));
      }

   }

   private void abilityTeleport() {
      this.messagePlayers("TELEPORT");
      Iterator var1 = this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB()).iterator();
      if (var1.hasNext()) {
         EntityPlayer near_pl = (EntityPlayer)var1.next();
         this.func_70634_a(near_pl.field_70165_t, near_pl.field_70163_u, near_pl.field_70161_v);
      }

   }

   private void abilityHeal() {
      this.messagePlayers("HEAL");
      this.setLivesCount(Math.max(this.getLivesCount() - 5, 0));
   }

   private void abilityHurt() {
      this.messagePlayers("HURT");

      for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
         IMaxAttack.dealMaxHealth(this, near_pl, 2);
      }

   }

   private void abilitySummon() {
      this.messagePlayers("SUMMON");
      EntityGloboon globoon = new EntityGloboon(this.field_70170_p);
      globoon.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
      this.field_70170_p.func_72838_d(globoon);
   }

   private void abilityDash() {
      this.messagePlayers("DASH");
      if (this.func_70638_az() != null) {
         EntityLivingBase target = this.func_70638_az();
         this.func_70024_g((target.field_70165_t - this.field_70165_t) * 0.145, 0.6, (target.field_70161_v - this.field_70161_v) * 0.145);
         this.field_70133_I = true;
      }

   }

   private void abilitySlam() {
      this.messagePlayers("GROUND SLAM");
      this.func_70024_g((double)0.0F, (double)2.0F, (double)0.0F);
      this.field_70133_I = true;
   }

   private void abilityInvisibility() {
      this.messagePlayers("INVISIBLE");
      this.func_70690_d(new PotionEffect(MobEffects.field_76441_p, this.getAbilityTimer()));
   }

   private void abilityForcefield() {
      this.messagePlayers("DESTROY PROJECTILES");
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 3);
         return true;
      } else {
         return false;
      }
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K && this.field_70173_aa > 5) {
         if (this.func_70638_az() == null) {
            Iterator var1 = this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB()).iterator();
            if (var1.hasNext()) {
               EntityPlayer near_pl = (EntityPlayer)var1.next();
               this.func_70624_b(near_pl);
            }
         }

         if (this.abilities.isEmpty()) {
            this.func_70106_y();
         } else {
            if (this.field_70173_aa % this.getAbilityTimer() == 0) {
               this.doAbility(this.getRandomAbility());
            }

            if (this.lastAbility.equals("forcefield")) {
               for(Entity detected : this.field_70170_p.func_72872_a(Entity.class, this.func_174813_aQ().func_72314_b((double)15.0F, (double)10.0F, (double)15.0F))) {
                  if (detected instanceof EntityThrowable || detected instanceof EntityArrow) {
                     detected.func_70106_y();
                     detected.func_184185_a(SoundInit.ITEM_AXIOMAVORUM, 1.0F, 0.5F + this.field_70146_Z.nextFloat());
                     ((WorldServer)this.field_70170_p).func_175739_a(EnumParticleTypes.LAVA, detected.field_70165_t, detected.field_70163_u, detected.field_70161_v, 2, ((double)-0.5F + this.field_70146_Z.nextDouble()) * (double)3.0F, 0.3, ((double)-0.5F + this.field_70146_Z.nextDouble()) * (double)3.0F, (double)0.15F, new int[0]);

                     for(EntityPlayer target : this.field_70170_p.func_72872_a(EntityPlayer.class, detected.func_174813_aQ().func_72314_b((double)5.0F, (double)5.0F, (double)5.0F))) {
                        IMaxAttack.dealMaxHealth(this, target, 1);
                     }
                  }
               }
            }

            if (this.lastAbility.equals("tether") && (this.field_70173_aa % this.getAbilityTimer() == 0 || this.field_70173_aa % this.getAbilityTimer() == this.getAbilityTimer() / 3 || this.field_70173_aa % this.getAbilityTimer() == 2 * this.getAbilityTimer() / 3)) {
               float speed = 1.0F;

               for(double i = (double)0.0F; i < (Math.PI * 2D); i += (Math.PI / 4D)) {
                  double x = Math.cos(i);
                  double z = Math.sin(i);
                  double makeX = (this.func_174813_aQ().field_72340_a + this.func_174813_aQ().field_72336_d) / (double)2.0F;
                  double makeY = this.field_70163_u + (double)1.0F;
                  double makeZ = (this.func_174813_aQ().field_72339_c + this.func_174813_aQ().field_72334_f) / (double)2.0F;
                  EntityTetherBall shot = new EntityTetherBall(this.field_70170_p, makeX, makeY, makeZ);
                  shot.setThrower(this);
                  shot.func_70186_c(x, (double)0.0F, z, speed, 0.0F);
                  this.field_70170_p.func_72838_d(shot);
               }
            }

            if (this.lastAbility.equals("explosive") && this.field_70173_aa % this.getAbilityTimer() == this.getAbilityTimer() / 4) {
               for(EntityPlayer target : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_72314_b((double)8.0F, (double)8.0F, (double)8.0F))) {
                  IMaxAttack.dealTrueDamage(this, target, target.func_110138_aP() * 0.75F);
               }

               CustomParticleConfig config1 = new CustomParticleConfig();
               config1.createInstance().setParticle(ParticleInit.EXPLOSION_RING).setSpread((double)7.0F, (double)1.0F, (double)7.0F).setCount(4).setIgnoreRange(true);
               IParticleSpawner.spawnParticle(this.field_70170_p, config1, this.field_70165_t, this.field_70163_u, this.field_70161_v);
               this.field_70170_p.func_184148_a((EntityPlayer)null, this.field_70165_t, this.field_70163_u, this.field_70161_v, SoundInit.GENERIC_WEAPON_6, SoundCategory.HOSTILE, 1.0F, 0.8F + 0.4F * this.field_70146_Z.nextFloat());
            }

            if (this.lastAbility.equals("trailing") && this.field_70173_aa % 3 == 0 && this.field_70170_p.func_180495_p(this.func_180425_c().func_177977_b()).func_185914_p() && this.field_70170_p.func_180495_p(this.func_180425_c()).func_185904_a().func_76222_j()) {
               this.field_70170_p.func_175656_a(this.func_180425_c(), BlockInit.acidicGel.func_176223_P());
            }

            if (this.lastAbility.equals("destructive") && this.field_70173_aa % 10 == 0) {
               EntityLivingBase target = this.func_70638_az();
               if (target != null) {
                  double makeX = (this.func_174813_aQ().field_72340_a + this.func_174813_aQ().field_72336_d) / (double)2.0F;
                  double makeY = this.field_70163_u + 0.6;
                  double makeZ = (this.func_174813_aQ().field_72339_c + this.func_174813_aQ().field_72334_f) / (double)2.0F;
                  double d2 = target.field_70165_t - makeX;
                  double d3 = target.func_174813_aQ().field_72338_b + (double)(target.field_70131_O / 2.0F) - makeY;
                  double d4 = target.field_70161_v - makeZ;
                  if (this.field_70146_Z.nextBoolean()) {
                     EntityExplosiveGoo shot = new EntityExplosiveGoo(this.field_70170_p, makeX, makeY, makeZ);
                     shot.setThrower(this);
                     shot.setDenomAndSize(5, 3);
                     shot.func_70186_c(d2, d3, d4, 1.5F, 0.0F);
                     this.field_70170_p.func_72838_d(shot);
                     CustomParticleConfig config1 = new CustomParticleConfig();
                     config1.createInstance().setParticle(ParticleInit.FIREGOO).setSpread((double)1.0F, (double)1.0F, (double)1.0F).setSpeed((double)1.0F, (double)1.0F, (double)1.0F).setVelSpread((double)1.0F, (double)1.0F, (double)1.0F).setCount(8).setIgnoreRange(true);
                     IParticleSpawner.spawnParticle(this.field_70170_p, config1, makeX, makeY, makeZ);
                     this.field_70170_p.func_184148_a((EntityPlayer)null, this.field_70165_t, this.field_70163_u, this.field_70161_v, SoundInit.GALAXYFIRE, SoundCategory.HOSTILE, 2.0F, 1.0F);
                  } else {
                     EntityClusterBlast shot = new EntityClusterBlast(this.field_70170_p, makeX, makeY, makeZ);
                     shot.setThrower(this);
                     shot.func_70186_c(d2, d3 + (double)7.0F, d4, 1.5F, 0.0F);
                     this.field_70170_p.func_72838_d(shot);
                     CustomParticleConfig config1 = new CustomParticleConfig();
                     config1.createInstance().setParticle(ParticleInit.CRYSTAL_MAGIC).setSpread((double)4.0F, (double)1.0F, (double)4.0F).setCount(10).setIgnoreRange(true);
                     IParticleSpawner.spawnParticle(this.field_70170_p, config1, makeX, makeY, makeZ);
                     this.field_70170_p.func_184148_a((EntityPlayer)null, this.field_70165_t, this.field_70163_u, this.field_70161_v, SoundInit.CLUSTER_FIRE, SoundCategory.HOSTILE, 2.0F, 0.8F + this.field_70146_Z.nextFloat() * 0.4F);
                  }
               }
            }
         }
      }

   }

   public void func_180430_e(float distance, float damageMultiplier) {
      if (!this.field_70170_p.field_72995_K && this.lastAbility.equals("slam")) {
         for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_72314_b((double)6.0F, (double)6.0F, (double)6.0F))) {
            IMaxAttack.dealMaxHealth(this, near_pl, 2);
         }

         ((WorldServer)this.field_70170_p).func_175739_a(EnumParticleTypes.SWEEP_ATTACK, this.field_70165_t - (double)1.0F + this.field_70146_Z.nextDouble() * (double)2.0F, this.field_70163_u + (double)0.5F, this.field_70161_v - (double)1.0F + this.field_70146_Z.nextDouble() * (double)2.0F, 5, ((double)-0.5F + this.field_70146_Z.nextDouble()) * (double)3.0F, 0.3, ((double)-0.5F + this.field_70146_Z.nextDouble()) * (double)3.0F, (double)0.15F, new int[0]);
      }

   }

   private void messagePlayers(String message) {
      this.lastTextBlue = !this.lastTextBlue;
      this.func_184185_a(this.lastTextBlue ? SoundInit.AUGMENTICON_TALK1 : SoundInit.AUGMENTICON_TALK2, 1.0F, 0.75F + this.field_70146_Z.nextFloat() * 0.5F);

      for(EntityPlayer contender : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_186662_g((double)30.0F))) {
         contender.func_145747_a(new TextComponentString((this.lastTextBlue ? TextFmt.Dark_Aqua : TextFmt.Gold) + "Augmenticon: " + message));
      }

   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)5000.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.25F);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.AUGMENTICON_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.AUGMENTICON_HURT;
   }

   protected SoundEvent func_184639_G() {
      return null;
   }

   protected int numberOfLives() {
      return 100;
   }

   protected boolean func_70692_ba() {
      return false;
   }

   protected ResourceLocation func_184647_J() {
      return this.onFinalLife() ? this.lootTableQuality() : null;
   }

   private ResourceLocation lootTableQuality() {
      int abilityCount = this.abilities.size();
      if (abilityCount < 4) {
         return LootTableRegistry.ENTITIES_AUGMENTICON_0;
      } else if (abilityCount < 8) {
         return LootTableRegistry.ENTITIES_AUGMENTICON_1;
      } else if (abilityCount < 12) {
         return LootTableRegistry.ENTITIES_AUGMENTICON_2;
      } else if (abilityCount < 16) {
         return LootTableRegistry.ENTITIES_AUGMENTICON_3;
      } else {
         return abilityCount < 20 ? LootTableRegistry.ENTITIES_AUGMENTICON_4 : LootTableRegistry.ENTITIES_AUGMENTICON_5;
      }
   }
}
