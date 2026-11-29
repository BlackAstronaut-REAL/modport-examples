package xol.lostinfinity.mob.entity.cthulhu;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.common.events.EventsClientRender;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.mob.entity.base.IConditionalDamage;
import xol.lostinfinity.mob.entity.classify.ILostMultiPart;
import xol.lostinfinity.projectile.cthulhu.EntityCthulhuBeam;
import xol.lostinfinity.projectile.cthulhu.EntityCthulhuMeteor;
import xol.lostinfinity.projectile.cthulhu.EntityCthulhuMissile;
import xol.lostinfinity.projectile.entity.EntityBaseThrowable;
import xol.lostinfinity.util.animation.client.AnimationHandler;
import xol.lostinfinity.util.animation.entity.IXolAnimated;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;
import xol.lostinfinity.util.math.LMath;

public class EntityCthulhu extends EntityMultipleLives implements IConditionalDamage, IMaxAttack, IXolAnimated, ILostMultiPart {
   public static final Map<Integer, EntityCthulhu> CTHULHUS = new HashMap();
   private static final DataParameter<Boolean> BARRIER;
   private static final DataParameter<Integer> BARRIER_CD_1;
   private static final DataParameter<Integer> BARRIER_CD_2;
   private static final DataParameter<Integer> BARRIER_CD_3;
   private static final DataParameter<Integer> BARRIER_CD_4;
   private static final DataParameter<Integer> PHASE;
   private static final DataParameter<Boolean> FIRST_SPAWN;
   private static final DataParameter<Boolean> ACTIVATED;
   private static final double AGGRO_RANGE = (double)9216.0F;
   private static final double DAMAGEABLE_RANGE = (double)4096.0F;
   private static final double PUNISH_RANGE = (double)4096.0F;
   private static final double MAX_PUNISH_RANGE = (double)10000.0F;
   private final EntityCthulhuPart[] parts = new EntityCthulhuPart[5];
   private final List<List<Runnable>> attacks = new ArrayList();
   private final AnimationHandler handler = new AnimationHandler();
   private int currentAttack = 0;
   private boolean canChangeAttack = false;
   private int attackTimer = 0;
   private final List<EntityPlayer> inRangePlayers = new ArrayList();
   private final List<EntityCthulhuRift> rifts = new ArrayList();
   private final List<EntityCthulhuBlackHole> blackHoles = new ArrayList();
   private final List<EntityCthulhuTurret> turrets = new ArrayList();
   private final List<EntityCthulhuMissile> missiles = new ArrayList();
   private final List<EntityCthulhuCloud> clouds = new ArrayList();
   private final List<EntityCthulhuHealingOrb> healingOrbs = new ArrayList();
   private final List<EntityCthulhuTentacle> tentacles = new ArrayList();
   private final List<EntityCthulhuTentaclePersist> tentaclePersists = new ArrayList();
   private final List<EntityCelestialStatue> statues = new ArrayList();
   private final List<BlockPos> strikeLocations = new ArrayList();
   private boolean essenceCharged = false;

   public EntityCthulhu(World worldIn) {
      super(worldIn);
      this.attacks.add(new ArrayList());
      this.attacks.add(new ArrayList());
      this.attacks.add(new ArrayList());
      ((List)this.attacks.get(0)).add(this::knockbackWave);
      ((List)this.attacks.get(0)).add(this::tentacleWave);
      ((List)this.attacks.get(0)).add(this::summonTurret);
      ((List)this.attacks.get(0)).add(this::missileAttack);
      ((List)this.attacks.get(1)).add(this::lightningStrike);
      ((List)this.attacks.get(1)).add(this::openRifts);
      ((List)this.attacks.get(1)).add(this::summonHealingOrb);
      ((List)this.attacks.get(1)).add(this::beamAttack);
      ((List)this.attacks.get(2)).add(this::toxicCloud);
      ((List)this.attacks.get(2)).add(this::blackHole);
      ((List)this.attacks.get(2)).add(this::summonLargeTentacle);
      ((List)this.attacks.get(2)).add(this::meteorShower);
      this.func_70105_a(15.0F, 15.0F);

      for(int i = 0; i < this.parts.length; ++i) {
         this.parts[i] = new EntityCthulhuPart(this, 24.0F, 5.0F, (float)(i * 5 + 15));
         this.parts[i].updatePosition();
      }

   }

   protected void func_184651_r() {
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(BARRIER, false);
      this.field_70180_af.func_187214_a(BARRIER_CD_1, 0);
      this.field_70180_af.func_187214_a(BARRIER_CD_2, 0);
      this.field_70180_af.func_187214_a(BARRIER_CD_3, 0);
      this.field_70180_af.func_187214_a(BARRIER_CD_4, 0);
      this.field_70180_af.func_187214_a(PHASE, 1);
      this.field_70180_af.func_187214_a(FIRST_SPAWN, true);
      this.field_70180_af.func_187214_a(ACTIVATED, false);
   }

   protected void updateLifeAction() {
      if (!this.isBarrierActive()) {
         float ratio = (float)this.remainingLives() / (float)this.numberOfLives();
         if (ratio < 0.6666F && this.getPhase() == 1) {
            this.setPhase(2);
            this.setBarrierActive(true);
         } else if (ratio < 0.3333F && this.getPhase() == 2) {
            this.setPhase(3);
            this.setBarrierActive(true);
         }

      }
   }

   public void func_70071_h_() {
      double x = this.field_70165_t;
      double y = this.field_70163_u;
      double z = this.field_70161_v;
      super.func_70071_h_();
      this.field_70165_t = x;
      this.field_70163_u = y;
      this.field_70161_v = z;

      for(EntityCthulhuPart part : this.parts) {
         this.field_70170_p.func_72866_a(part, true);
         part.updatePosition();
      }

   }

   protected void soundPlayers(SoundEvent sound, float vol, float pitch) {
      for(EntityPlayer contender : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_186662_g((double)64.0F))) {
         contender.field_70170_p.func_184133_a((EntityPlayer)null, contender.func_180425_c(), sound, SoundCategory.MASTER, vol + 0.3F, pitch);
      }

   }

   protected void soundClosePlayers(SoundEvent sound, float vol, float pitch, BlockPos pos) {
      for(EntityPlayer contender : this.field_70170_p.func_72872_a(EntityPlayer.class, (new AxisAlignedBB(pos)).func_186662_g((double)15.0F))) {
         contender.field_70170_p.func_184133_a((EntityPlayer)null, contender.func_180425_c(), sound, SoundCategory.MASTER, vol + 0.3F, pitch);
      }

   }

   protected SoundEvent func_184615_bR() {
      return null;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return null;
   }

   protected SoundEvent func_184639_G() {
      return null;
   }

   private SoundEvent randomAmbient() {
      switch (this.field_70146_Z.nextInt(5)) {
         case 0:
            return SoundInit.TT_AMBIENT_1;
         case 1:
            return SoundInit.TT_AMBIENT_2;
         case 2:
            return SoundInit.TT_AMBIENT_3;
         case 3:
            return SoundInit.TT_AMBIENT_4;
         case 4:
            return SoundInit.TT_AMBIENT_5;
         default:
            return SoundInit.TT_AMBIENT_1;
      }
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K && !(this.func_110143_aJ() <= 0.0F)) {
         this.checkBarrierDisable();
         this.decrementBarrierTimers();
         if (!this.isBarrierActive() && this.isActivated() && this.field_70173_aa % 140 == 0) {
            this.soundPlayers(this.randomAmbient(), 1.0F, 0.7F + this.field_70146_Z.nextFloat() * 0.4F);
         }

         if (this.isBarrierActive()) {
            this.barrierKnockback();
         } else {
            if (this.field_70173_aa == 190 && !this.isActivated()) {
               this.soundPlayers(SoundInit.TT_RISEUP, 1.75F, 1.0F);
            }

            if (this.field_70173_aa >= 280 || this.isActivated()) {
               this.setActivated(true);
               this.inRangePlayers.clear();

               for(EntityPlayer player : this.field_70170_p.field_73010_i) {
                  if (player.func_70068_e(this) <= (double)9216.0F) {
                     this.inRangePlayers.add(player);
                  }
               }

               if (this.field_70173_aa % 4 == 1) {
                  this.punishRange();
               }

               this.canChangeAttack = true;
               ++this.attackTimer;

               for(int i = 0; i < this.getPhase(); ++i) {
                  ((Runnable)((List)this.attacks.get(i)).get(this.currentAttack)).run();
               }

               if (this.canChangeAttack) {
                  this.sendMessage("attack change");
                  this.playAnimation("cast_" + (this.field_70146_Z.nextInt(2) + 1), 1.0F);
                  this.canChangeAttack = false;
                  this.currentAttack = (this.currentAttack + 1) % 4;
                  this.attackTimer = 0;
               }

               this.rifts.removeIf((rift) -> rift.field_70128_L);
               this.blackHoles.removeIf((blackHole) -> blackHole.field_70128_L);
               this.turrets.removeIf((turret) -> turret.field_70128_L);
               this.missiles.removeIf((missile) -> missile.field_70128_L);
               this.clouds.removeIf((cloud) -> cloud.field_70128_L);
               this.healingOrbs.removeIf((orb) -> orb.field_70128_L);
               this.tentacles.removeIf((tentacle) -> tentacle.field_70128_L);
               this.tentaclePersists.removeIf((tentaclePersist) -> tentaclePersist.field_70128_L);
               this.statues.removeIf((statue) -> statue.field_70128_L);
            }
         }
      }
   }

   public boolean func_70097_a(DamageSource source, float amount) {
      return super.func_70097_a(source, amount);
   }

   protected void func_82167_n(Entity entityIn) {
   }

   public boolean func_70104_M() {
      return false;
   }

   protected boolean func_70692_ba() {
      return false;
   }

   private void punishRange() {
      for(EntityPlayer player : this.field_70170_p.field_73010_i) {
         if (player.func_70068_e(this) > (double)4096.0F && player.func_70068_e(this) <= (double)10000.0F) {
            IMaxAttack.dealTrueDamage(this, player, player.func_110138_aP() * 0.05F);
         }
      }

   }

   private void knockbackWave() {
      this.setAttackEnded(this.attackTimer >= 60);
      if (this.attackTimer == 1) {
         if (this.tentaclePersists.size() == 0) {
            this.sendMessage("knockbackWave");
         } else {
            this.sendMessage("knockbackWave + tentacle buffed");
         }

         this.tentaclePersists.forEach(EntityCthulhuTentaclePersist::cast);

         for(EntityPlayer player : this.inRangePlayers) {
            double x = player.field_70165_t - this.field_70165_t;
            double y = player.field_70163_u - this.field_70163_u;
            double z = player.field_70161_v - this.field_70161_v;
            double distance = MathHelper.func_181161_i(x * x + y * y + z * z);
            x *= distance;
            z *= distance;
            player.field_70159_w = x * (double)8.0F * (double)(this.tentaclePersists.size() + 1);
            player.field_70181_x = (double)(4.5F * (float)(this.tentaclePersists.size() + 1));
            player.field_70179_y = z * (double)8.0F * (double)(this.tentaclePersists.size() + 1);
            player.field_70133_I = true;
            if (this.field_70170_p.field_72995_K) {
               this.soundPlayers(SoundInit.ELECTRIC_WOOSH, 1.0F, 1.0F);
            }
         }
      }

   }

   private void barrierKnockback() {
      for(EntityPlayerMP player : (List)this.field_70170_p.func_73046_m().func_184103_al().func_181057_v().stream().filter((playerx) -> this.func_70011_f(playerx.field_70165_t, this.field_70163_u, playerx.field_70161_v) <= 47.8).collect(Collectors.toList())) {
         double x = player.field_70165_t - this.field_70165_t;
         double y = player.field_70163_u - this.field_70163_u;
         double z = player.field_70161_v - this.field_70161_v;
         double distance = MathHelper.func_181161_i(x * x + y * y + z * z);
         x *= distance;
         z *= distance;
         player.field_70159_w = x * (double)2.0F;
         player.field_70181_x = (double)1.5F;
         player.field_70179_y = z * (double)2.0F;
         player.field_70133_I = true;
      }

   }

   private void tentacleWave() {
      if (this.attackTimer == 1) {
         this.sendMessage("tentacleWave");
      }

      this.setAttackEnded(this.attackTimer >= 150);
      if (this.attackTimer % 5 == 1 && this.attackTimer <= 101) {
         EntityCthulhuTentacle tentacle = new EntityCthulhuTentacle(this.field_70170_p);
         tentacle.setSize(3.0F + this.field_70170_p.field_73012_v.nextFloat() * (4.0F + (float)this.getPhase() * 0.75F));
         tentacle.setOwner(this);
         tentacle.field_70177_z = this.field_70170_p.field_73012_v.nextFloat() * 360.0F;
         tentacle.field_70759_as = tentacle.field_70177_z;
         tentacle.func_70107_b(this.field_70165_t + (double)this.getRandom(64.0F), this.field_70163_u + (double)this.func_70047_e() + (double)this.getRandom(10.0F), this.field_70161_v + (double)this.getRandom(64.0F));
         this.soundClosePlayers(SoundInit.APPARITION_4, 1.0F, 0.7F + this.field_70146_Z.nextFloat() * 0.6F, tentacle.func_180425_c());
         this.field_70170_p.func_72838_d(tentacle);
         this.tentacles.add(tentacle);
      }

   }

   private void summonTurret() {
      if (this.attackTimer == 1) {
         this.sendMessage("summonTurret");
      }

      this.setAttackEnded(this.attackTimer >= 100);
      if (this.attackTimer % 15 == 0 && this.attackTimer <= 45) {
         this.turrets.removeIf((entityCthulhuTurret) -> entityCthulhuTurret.field_70128_L);
         if (this.turrets.size() < 5) {
            EntityCthulhuTurret turret = new EntityCthulhuTurret(this.field_70170_p);
            turret.setOwner(this);
            turret.func_70107_b(this.field_70165_t, this.field_70163_u + (double)this.func_70047_e(), this.field_70161_v);
            Vec3d mot = LMath.fastNormalize(new Vec3d((double)this.getRandom(1.0F), (double)0.0F, (double)this.getRandom(1.0F))).func_186678_a((double)5.0F);
            turret.field_70159_w = mot.field_72450_a;
            turret.field_70181_x = mot.field_72448_b;
            turret.field_70179_y = mot.field_72449_c;
            turret.field_70133_I = true;
            this.field_70170_p.func_72838_d(turret);
            this.turrets.add(turret);
            this.soundClosePlayers(SoundInit.EXECUTE_EFFECT, 1.0F, 0.7F + this.field_70146_Z.nextFloat() * 0.5F, turret.func_180425_c());
         }
      }

   }

   private void missileAttack() {
      if (this.attackTimer == 1) {
         if (this.tentaclePersists.size() == 0) {
            this.sendMessage("missileAttack");
         } else {
            this.sendMessage("missileAttack + tentacle buffed");
         }

         this.tentaclePersists.forEach(EntityCthulhuTentaclePersist::cast);
      }

      this.setAttackEnded(this.attackTimer >= 400);
      if (this.attackTimer % 10 == 0) {
         this.missiles.removeIf((missile) -> missile.field_70128_L);
         if (this.missiles.size() < 50 && !this.inRangePlayers.isEmpty()) {
            this.spawnMissileAt(this.field_70165_t + (double)this.getRandom(24.0F), this.field_70163_u, this.field_70161_v + (double)this.getRandom(24.0F));
            this.tentaclePersists.forEach((ent) -> this.spawnMissileAt(ent.field_70165_t + (double)this.getRandom(9.0F), ent.field_70163_u, ent.field_70161_v + (double)this.getRandom(9.0F)));
         }
      }

   }

   private void spawnMissileAt(double x, double y, double z) {
      EntityCthulhuMissile missile = new EntityCthulhuMissile(this.field_70170_p);
      missile.setThrower(this);
      missile.setTarget(this.getRandomPlayer());
      missile.func_70107_b(x, y, z);
      missile.func_70186_c((double)0.0F, (double)1.0F, (double)0.0F, 2.0F, 0.0F);
      this.field_70170_p.func_72838_d(missile);
      this.soundClosePlayers(SoundInit.LASER_WEAPON_2, 1.0F, 0.6F + this.field_70146_Z.nextFloat() * 0.8F, missile.func_180425_c());
      this.missiles.add(missile);
   }

   private void lightningStrike() {
      if (this.attackTimer == 1) {
         this.sendMessage("lightningStrike");
      }

      this.setAttackEnded(this.attackTimer >= 200);
      if (this.field_70170_p.func_73046_m() != null) {
         if (this.attackTimer % 40 > 0 && this.attackTimer % 40 <= 25) {
            if (this.strikeLocations.isEmpty()) {
               List<EntityPlayerMP> nearbyPlayers = (List)this.field_70170_p.func_73046_m().func_184103_al().func_181057_v().stream().filter((playerx) -> playerx.func_70068_e(this) <= (double)12288.0F).collect(Collectors.toList());
               if (nearbyPlayers.isEmpty()) {
                  int strikeCount = this.field_70170_p.field_73012_v.nextInt(4) + 3;

                  for(int i = 0; i < strikeCount; ++i) {
                     double x = this.field_70165_t + (double)this.field_70170_p.field_73012_v.nextInt(100) - (double)50.0F;
                     double z = this.field_70161_v + (double)this.field_70170_p.field_73012_v.nextInt(100) - (double)50.0F;
                     double y = (double)(this.field_70170_p.func_175672_r(new BlockPos(x, (double)0.0F, z)).func_177956_o() + this.field_70170_p.field_73012_v.nextInt(20) + 5);
                     this.strikeLocations.add(new BlockPos(x, y, z));

                     for(int j = 0; j < 3; ++j) {
                        double x2 = x + (double)this.field_70170_p.field_73012_v.nextInt(20) - (double)10.0F;
                        double z2 = z + (double)this.field_70170_p.field_73012_v.nextInt(20) - (double)10.0F;
                        double y2 = (double)(this.field_70170_p.func_175672_r(new BlockPos(x2, (double)0.0F, z2)).func_177956_o() + this.field_70170_p.field_73012_v.nextInt(20) + 5);
                        this.strikeLocations.add(new BlockPos(x2, y2, z2));
                     }
                  }
               } else {
                  int strikeCount1 = this.field_70170_p.field_73012_v.nextInt(nearbyPlayers.size()) + 1;

                  for(int i = 0; i < strikeCount1; ++i) {
                     EntityPlayer player = (EntityPlayer)nearbyPlayers.get(i);
                     if (!player.field_70128_L && !player.func_175149_v()) {
                        this.strikeLocations.add(new BlockPos(player.field_70165_t + (double)this.field_70170_p.field_73012_v.nextInt(11) - (double)5.0F, player.field_70163_u, player.field_70161_v + (double)this.field_70170_p.field_73012_v.nextInt(11) - (double)5.0F));

                        for(int j = 0; j < 3; ++j) {
                           double x = player.field_70165_t + (double)this.field_70170_p.field_73012_v.nextInt(20) - (double)10.0F;
                           double z = player.field_70161_v + (double)this.field_70170_p.field_73012_v.nextInt(20) - (double)10.0F;
                           double y = (double)(this.field_70170_p.func_175672_r(new BlockPos(x, (double)0.0F, z)).func_177956_o() + this.field_70170_p.field_73012_v.nextInt(20) + 5);
                           this.strikeLocations.add(new BlockPos(x, y, z));
                        }
                     }
                  }

                  int strikeCount2 = 3;

                  for(int i = 0; i < strikeCount2; ++i) {
                     double x = this.field_70165_t + (double)this.field_70170_p.field_73012_v.nextInt(100) - (double)50.0F;
                     double z = this.field_70161_v + (double)this.field_70170_p.field_73012_v.nextInt(100) - (double)50.0F;
                     double y = (double)(this.field_70170_p.func_175672_r(new BlockPos(x, (double)0.0F, z)).func_177956_o() + this.field_70170_p.field_73012_v.nextInt(20) + 5);
                     this.strikeLocations.add(new BlockPos(x, y, z));

                     for(int j = 0; j < 3; ++j) {
                        double x2 = x + (double)this.field_70170_p.field_73012_v.nextInt(20) - (double)10.0F;
                        double z2 = z + (double)this.field_70170_p.field_73012_v.nextInt(20) - (double)10.0F;
                        double y2 = (double)(this.field_70170_p.func_175672_r(new BlockPos(x2, (double)0.0F, z2)).func_177956_o() + this.field_70170_p.field_73012_v.nextInt(20) + 5);
                        this.strikeLocations.add(new BlockPos(x2, y2, z2));
                     }
                  }
               }
            } else if (this.attackTimer % 4 == 1) {
               for(BlockPos pos : this.strikeLocations) {
                  CustomParticleConfig config = new CustomParticleConfig();
                  config.createInstance().setParticle(ParticleInit.LIGHTNING_INDICATOR).setCount(1).setSpread((double)0.5F, (double)0.0F, (double)0.5F).setIgnoreRange(true);

                  for(int i = 0; i <= 5; ++i) {
                     IParticleSpawner.spawnParticle(this.field_70170_p, config, (double)pos.func_177958_n() + (double)0.5F, (double)(pos.func_177956_o() + i), (double)pos.func_177952_p() + (double)0.5F);
                  }
               }
            }
         } else if (this.attackTimer % 40 == 31) {
            for(BlockPos pos : this.strikeLocations) {
               int x = pos.func_177958_n();
               int y = pos.func_177956_o();
               int z = pos.func_177952_p();
               this.field_70170_p.func_72942_c(new EntityLightningBolt(this.field_70170_p, (double)x, (double)y, (double)z, true));

               for(EntityLivingBase entity : this.field_70170_p.func_72872_a(EntityLivingBase.class, new AxisAlignedBB((double)(x - 5), (double)(y - 5), (double)(z - 5), (double)(x + 5), (double)(y + 5), (double)(z + 5)))) {
                  if (!entity.equals(this) && !(entity instanceof ICthulhuMinion)) {
                     IMaxAttack.dealTrueDamage(this, entity, entity.func_110138_aP() * 0.3F);
                     entity.func_70015_d(10);
                  }
               }
            }

            this.strikeLocations.clear();
         }

      }
   }

   private void openRifts() {
      if (this.attackTimer == 1) {
         this.sendMessage("openRifts");
      }

      this.setAttackEnded(this.attackTimer >= 200);
      if (this.attackTimer == 1) {
         if (this.rifts.size() >= 10) {
            return;
         }

         int spawnCount = this.field_70170_p.field_73012_v.nextInt(5) + 4;

         for(int i = 0; i < spawnCount && this.rifts.size() < 10; ++i) {
            double x = this.field_70165_t + (double)this.field_70170_p.field_73012_v.nextInt(100) - (double)50.0F;
            double z = this.field_70161_v + (double)this.field_70170_p.field_73012_v.nextInt(100) - (double)50.0F;

            double y;
            for(y = (double)this.field_70170_p.func_175672_r(new BlockPos(x, (double)0.0F, z)).func_177956_o(); y <= (double)256.0F && this.field_70170_p.func_180495_p(new BlockPos(x, y, z)).func_177230_c() != Blocks.field_150350_a; ++y) {
            }

            y += (double)(this.field_70170_p.field_73012_v.nextInt(25) + 5);
            EntityCthulhuRift rift = new EntityCthulhuRift(this.field_70170_p);
            rift.setOwner(this);
            rift.func_70107_b(x, y, z);
            if (rift.func_174813_aQ().func_72326_a(this.func_174813_aQ())) {
               --i;
            } else {
               boolean shouldContinue = false;

               for(EntityCthulhuRift other : this.rifts) {
                  if (rift.func_174813_aQ().func_72326_a(other.func_174813_aQ())) {
                     --i;
                     shouldContinue = true;
                     break;
                  }
               }

               if (!shouldContinue) {
                  this.field_70170_p.func_72838_d(rift);
                  this.soundClosePlayers(SoundInit.RIFT_CREATE, 1.0F, 0.6F + this.field_70146_Z.nextFloat() * 0.7F, rift.func_180425_c());
                  this.rifts.add(rift);
               }
            }
         }
      }

   }

   private void summonHealingOrb() {
      if (this.attackTimer == 1) {
         this.sendMessage("summonHealingOrb");
      }

      this.setAttackEnded(this.attackTimer >= 100);
      if (this.attackTimer == 1 && this.healingOrbs.size() < 3) {
         int amountToSpawn = this.field_70170_p.field_73012_v.nextInt(2) + 2;

         for(int i = 0; i < amountToSpawn && this.healingOrbs.size() < 3; ++i) {
            EntityCthulhuHealingOrb orb = new EntityCthulhuHealingOrb(this.field_70170_p, this);
            orb.updatePos();
            this.field_70170_p.func_72838_d(orb);
            this.healingOrbs.add(orb);
         }

         this.soundPlayers(SoundInit.MAGIC_WEAPON_3, 1.0F, 0.5F + this.field_70146_Z.nextFloat() * 0.6F);
      }

   }

   private void beamAttack() {
      if (this.attackTimer == 1) {
         this.sendMessage("beamAttack");
      }

      this.setAttackEnded(this.attackTimer >= 200);
      if (this.attackTimer < 200) {
         EntityPlayer player = this.getRandomPlayer();
         if (player == null) {
            return;
         }

         EntityCthulhuBeam beam = new EntityCthulhuBeam(this.field_70170_p);
         double x = (double)this.getRandom(24.0F);
         double z = (double)this.getRandom(24.0F);
         beam.func_70107_b(this.field_70165_t + x + Math.signum(x) * (double)24.0F, this.field_70163_u + (double)this.field_70131_O * (double)0.5F + (double)this.getRandom(this.field_70131_O * 0.5F), this.field_70161_v + z + Math.signum(z) * (double)24.0F);
         beam.setDirection((float)((double)this.getRandom(10.0F) + player.field_70165_t - beam.field_70165_t), (float)((double)this.getRandom(10.0F) + player.field_70163_u - beam.field_70163_u), (float)((double)this.getRandom(10.0F) + player.field_70161_v - beam.field_70161_v));
         this.field_70170_p.func_72838_d(beam);
         if (this.field_70146_Z.nextBoolean()) {
            this.soundClosePlayers(SoundInit.LASER_WEAPON_9, 1.0F, 0.7F + this.field_70146_Z.nextFloat() * 0.6F, beam.func_180425_c());
         }
      }

   }

   private void toxicCloud() {
      if (this.attackTimer == 1) {
         this.sendMessage("toxicCloud");
      }

      this.setAttackEnded(this.attackTimer >= 300);
      if (this.clouds.size() < 5) {
         if (this.field_70170_p.func_73046_m() != null) {
            List<EntityPlayerMP> nearbyPlayers = (List)this.field_70170_p.func_73046_m().func_184103_al().func_181057_v().stream().filter((playerx) -> playerx.func_70068_e(this) <= (double)12288.0F).collect(Collectors.toList());
            if (nearbyPlayers.isEmpty()) {
               for(int i = 0; i < 3 && this.clouds.size() < 5; ++i) {
                  EntityCthulhuCloud cloud = new EntityCthulhuCloud(this.field_70170_p);
                  cloud.setOwner(this);
                  cloud.func_70107_b(this.field_70165_t + this.func_70040_Z().field_72450_a * (double)2.0F, this.field_70163_u + (double)this.func_70047_e(), this.field_70161_v + this.func_70040_Z().field_72449_c * (double)2.0F);
                  this.field_70170_p.func_72838_d(cloud);
                  this.clouds.add(cloud);
                  this.field_70170_p.func_184133_a((EntityPlayer)null, cloud.func_180425_c(), SoundInit.MAGIC_WEAPON_13, SoundCategory.HOSTILE, 1.0F, 0.7F + this.field_70146_Z.nextFloat() * 0.6F);
               }
            } else {
               for(EntityPlayer player : nearbyPlayers) {
                  boolean shouldContinue = false;

                  for(EntityCthulhuCloud cloud : this.clouds) {
                     if (cloud.func_70638_az() != null && cloud.func_70638_az().equals(player)) {
                        shouldContinue = true;
                        break;
                     }
                  }

                  if (!shouldContinue) {
                     EntityCthulhuCloud cloud = new EntityCthulhuCloud(this.field_70170_p);
                     cloud.func_70624_b(player);
                     cloud.func_70107_b(this.field_70165_t + this.func_70040_Z().field_72450_a * (double)2.0F, this.field_70163_u + (double)this.func_70047_e(), this.field_70161_v + this.func_70040_Z().field_72449_c * (double)2.0F);
                     cloud.setOwner(this);
                     this.field_70170_p.func_72838_d(cloud);
                     this.clouds.add(cloud);
                     this.field_70170_p.func_184133_a((EntityPlayer)null, cloud.func_180425_c(), SoundInit.MAGIC_WEAPON_13, SoundCategory.HOSTILE, 1.0F, 0.7F + this.field_70146_Z.nextFloat() * 0.6F);
                  }
               }
            }

         }
      }
   }

   private void blackHole() {
      if (this.attackTimer == 1) {
         if (this.tentaclePersists.size() == 0) {
            this.sendMessage("blackHole");
         } else {
            this.sendMessage("blackHole + tentacle buffed");
         }

         this.tentaclePersists.forEach(EntityCthulhuTentaclePersist::cast);
      }

      this.setAttackEnded(this.attackTimer >= 300);
      if (this.attackTimer % 40 == 1) {
         if (this.blackHoles.size() >= 8 + this.tentaclePersists.size() * 2) {
            return;
         }

         int spawnCount = this.field_70170_p.field_73012_v.nextInt(3) + 1 + this.tentaclePersists.size() * 2;

         for(int i = 0; i < spawnCount && this.blackHoles.size() < 8 + this.tentaclePersists.size() * 2; ++i) {
            double x = this.field_70165_t + (double)this.field_70170_p.field_73012_v.nextInt(100) - (double)50.0F;
            double z = this.field_70161_v + (double)this.field_70170_p.field_73012_v.nextInt(100) - (double)50.0F;

            double y;
            for(y = (double)this.field_70170_p.func_175672_r(new BlockPos(x, (double)0.0F, z)).func_177956_o(); y <= (double)256.0F && this.field_70170_p.func_180495_p(new BlockPos(x, y, z)).func_177230_c() != Blocks.field_150350_a; ++y) {
            }

            y += (double)(this.field_70170_p.field_73012_v.nextInt(25) + 5);
            EntityCthulhuBlackHole whirlpool = new EntityCthulhuBlackHole(this.field_70170_p);
            whirlpool.setOwner(this);
            whirlpool.func_70107_b(x, y, z);
            if (whirlpool.func_174813_aQ().func_72326_a(this.func_174813_aQ())) {
               --i;
            } else {
               boolean shouldContinue = false;

               for(EntityCthulhuBlackHole other : this.blackHoles) {
                  if (whirlpool.func_174813_aQ().func_72326_a(other.func_174813_aQ())) {
                     --i;
                     shouldContinue = true;
                     break;
                  }
               }

               if (!shouldContinue) {
                  this.field_70170_p.func_72838_d(whirlpool);
                  this.soundClosePlayers(SoundInit.PORTAL_OPEN, 1.0F, 0.7F + this.field_70146_Z.nextFloat() * 0.3F, whirlpool.func_180425_c());
                  this.blackHoles.add(whirlpool);
               }
            }
         }
      }

   }

   private void summonLargeTentacle() {
      if (this.attackTimer == 1) {
         this.sendMessage("summonLargeTentacle");

         for(int i = 0; i < 2 && this.tentaclePersists.size() < 2; ++i) {
            EntityCthulhuTentaclePersist tentacle = new EntityCthulhuTentaclePersist(this.field_70170_p);
            tentacle.setOwner(this);
            tentacle.teleportRandom();
            this.tentaclePersists.add(tentacle);
            this.field_70170_p.func_72838_d(tentacle);
            this.soundClosePlayers(SoundInit.APPARITION_4, 1.0F, 0.7F + this.field_70146_Z.nextFloat() * 0.6F, tentacle.func_180425_c());
         }
      }

      this.setAttackEnded(this.attackTimer >= 100);
   }

   private void meteorShower() {
      if (this.attackTimer == 1) {
         this.sendMessage("meteorShower");
      }

      this.setAttackEnded(this.attackTimer >= 200);
      if (this.attackTimer % 20 == 1 && this.attackTimer <= 101) {
         for(int i = 0; i < 3; ++i) {
            double tx = (double)this.getRandom(1.0F);
            double tz = (double)this.getRandom(1.0F);
            double s = MathHelper.func_181161_i(tx * tx + tz * tz) * (double)this.getRandom(48.0F);
            tx *= s;
            tz *= s;
            tx += this.field_70165_t;
            tz += this.field_70161_v;
            double ty = (double)this.field_70170_p.func_189649_b((int)tx, (int)tz);
            EntityCthulhuMeteor meteor = new EntityCthulhuMeteor(this.field_70170_p);
            meteor.setThrower(this);
            meteor.func_70107_b(tx + (double)64.0F, ty + (double)128.0F, tz + (double)64.0F);
            meteor.func_70186_c((double)-1.0F, (double)-2.0F, (double)-1.0F, 3.0F, 0.0F);
            this.field_70170_p.func_72838_d(meteor);
         }
      }

   }

   private void sendMessage(String string) {
   }

   private void setAttackEnded(boolean flag) {
      this.canChangeAttack &= flag;
   }

   public boolean canBeDamaged(Entity attacker) {
      if (this.isBarrierActive()) {
         return false;
      } else if (!(attacker instanceof EntityThrowable)) {
         return LMath.getDistanceSquaredToAABB(attacker.func_174791_d(), this.func_174813_aQ()) < (double)4096.0F;
      } else {
         Entity thrower = ((EntityThrowable)attacker).func_85052_h();
         if (thrower != null) {
            return LMath.getDistanceSquaredToAABB(thrower.func_174791_d(), this.func_174813_aQ()) < (double)4096.0F;
         } else {
            if (attacker instanceof EntityBaseThrowable) {
               thrower = ((EntityBaseThrowable)attacker).getSecondaryThrower();
            }

            if (thrower != null) {
               return LMath.getDistanceSquaredToAABB(thrower.func_174791_d(), this.func_174813_aQ()) < (double)4096.0F;
            } else {
               return LMath.getDistanceSquaredToAABB(attacker.func_174791_d(), this.func_174813_aQ()) < (double)4096.0F;
            }
         }
      }
   }

   public void func_70106_y() {
      this.turrets.forEach(Entity::func_70106_y);
      this.rifts.forEach(Entity::func_70106_y);
      this.blackHoles.forEach(Entity::func_70106_y);
      this.missiles.forEach(Entity::func_70106_y);
      this.clouds.forEach(Entity::func_70106_y);
      this.healingOrbs.forEach(Entity::func_70106_y);
      this.tentacles.forEach(Entity::func_70106_y);
      this.tentaclePersists.forEach(Entity::func_70106_y);
      this.statues.forEach(Entity::func_70106_y);
      this.turrets.clear();
      this.missiles.clear();
      this.rifts.clear();
      this.blackHoles.clear();
      this.clouds.clear();
      this.healingOrbs.clear();
      this.tentacles.clear();
      this.tentaclePersists.clear();
      this.statues.clear();

      for(EntityCthulhuPart part : this.parts) {
         this.field_70170_p.func_72973_f(part);
      }

      if (!this.field_70170_p.field_72995_K) {
         EntityCthulhuDeathFX fx = new EntityCthulhuDeathFX(this.field_70170_p);
         fx.func_70107_b(this.field_70165_t, this.field_70163_u + (double)this.field_70131_O * (double)0.5F, this.field_70161_v);
         this.field_70170_p.func_72838_d(fx);
         this.soundPlayers(SoundInit.TT_DEATH, 1.0F, 1.0F);
      }

      super.func_70106_y();
   }

   public void essenceKill() {
      this.essenceCharged = true;
      this.func_70106_y();
   }

   public boolean isEssenceCharged() {
      return this.essenceCharged;
   }

   private void decrementBarrierTimers() {
      if (this.getBarrierCd1() > 0) {
         this.setBarrierCd1(this.getBarrierCd1() - 1);
      }

      if (this.getBarrierCd2() > 0) {
         this.setBarrierCd2(this.getBarrierCd2() - 1);
      }

      if (this.getBarrierCd3() > 0) {
         this.setBarrierCd3(this.getBarrierCd3() - 1);
      }

      if (this.getBarrierCd4() > 0) {
         this.setBarrierCd4(this.getBarrierCd4() - 1);
      }

   }

   public void checkBarrierDisable() {
      if (this.isBarrierActive()) {
         if (this.getBarrierCd1() != 0 && this.getBarrierCd2() != 0 && this.getBarrierCd3() != 0 && this.getBarrierCd4() != 0) {
            this.setBarrierActive(false);
            this.setAllBarrierCd(0);
         }

      }
   }

   public void setBarrierActive(boolean flag) {
      this.field_70180_af.func_187227_b(BARRIER, flag);
      if (flag) {
         this.func_70690_d(new PotionEffect(PotionInit.PROTECTED, Integer.MAX_VALUE, 0, false, false));
         this.knockbackWave();

         for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_186662_g((double)60.0F))) {
            this.field_70170_p.func_184133_a((EntityPlayer)null, near_pl.func_180425_c(), SoundInit.MAGIC_WEAPON_12, SoundCategory.HOSTILE, 1.0F, 1.0F);
         }

         EntityCelestialStatue statue = new EntityCelestialStatue(this.field_70170_p);
         statue.setOwner(this);
         statue.setType(this.getPhase() == 2 ? 0 : 2);
         statue.func_70634_a(this.field_70165_t + (double)80.0F, this.field_70163_u, this.field_70161_v);
         this.field_70170_p.func_72838_d(statue);
         this.statues.add(statue);
         statue = new EntityCelestialStatue(this.field_70170_p);
         statue.setOwner(this);
         statue.setType(this.getPhase() == 2 ? 1 : 3);
         statue.func_70634_a(this.field_70165_t - (double)80.0F, this.field_70163_u, this.field_70161_v);
         this.field_70170_p.func_72838_d(statue);
         this.statues.add(statue);
         this.playAnimation("break", 0.33F);
         this.playAnimation("break_idle", 1.0F);
      } else {
         this.func_184589_d(PotionInit.PROTECTED);

         for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_186662_g((double)60.0F))) {
            this.field_70170_p.func_184133_a((EntityPlayer)null, near_pl.func_180425_c(), SoundInit.MAGIC_WEAPON_14, SoundCategory.HOSTILE, 1.0F, 1.0F);
         }

         this.statues.forEach(Entity::func_70106_y);
         this.statues.clear();
         this.sendMessage("Barrier deactivated!");
         this.stopAnimation("break");
         this.stopAnimation("break_idle");
         this.playAnimation("recover", 1.0F);
      }

   }

   public boolean isBarrierActive() {
      return (Boolean)this.field_70180_af.func_187225_a(BARRIER);
   }

   public void setBarrierCd1(int cd) {
      this.field_70180_af.func_187227_b(BARRIER_CD_1, cd);
   }

   public int getBarrierCd1() {
      return (Integer)this.field_70180_af.func_187225_a(BARRIER_CD_1);
   }

   public void setBarrierCd2(int cd) {
      this.field_70180_af.func_187227_b(BARRIER_CD_2, cd);
   }

   public int getBarrierCd2() {
      return (Integer)this.field_70180_af.func_187225_a(BARRIER_CD_2);
   }

   public void setBarrierCd3(int cd) {
      this.field_70180_af.func_187227_b(BARRIER_CD_3, cd);
   }

   public int getBarrierCd3() {
      return (Integer)this.field_70180_af.func_187225_a(BARRIER_CD_3);
   }

   public void setBarrierCd4(int cd) {
      this.field_70180_af.func_187227_b(BARRIER_CD_4, cd);
   }

   public int getBarrierCd4() {
      return (Integer)this.field_70180_af.func_187225_a(BARRIER_CD_4);
   }

   public void setAllBarrierCd(int cd) {
      this.setBarrierCd1(cd);
      this.setBarrierCd2(cd);
      this.setBarrierCd3(cd);
      this.setBarrierCd4(cd);
   }

   private float getRandom(float mul) {
      return (this.field_70170_p.field_73012_v.nextFloat() - 0.5F) * 2.0F * mul;
   }

   private EntityPlayer getRandomPlayer() {
      return this.inRangePlayers.isEmpty() ? null : (EntityPlayer)this.inRangePlayers.get(this.field_70146_Z.nextInt(this.inRangePlayers.size()));
   }

   public void func_70014_b(NBTTagCompound tag) {
      super.func_70014_b(tag);
      tag.func_74768_a("phase", this.getPhase());
      tag.func_74757_a("barrier", this.isBarrierActive());
      tag.func_74757_a("activated", this.isActivated());
      tag.func_74768_a("currentAttack", this.currentAttack);
      tag.func_74768_a("attackTimer", this.attackTimer);
      NBTTagList list = new NBTTagList();
      this.rifts.forEach((entity) -> list.func_74742_a(NBTUtil.func_186862_a(entity.func_110124_au())));
      this.blackHoles.forEach((entity) -> list.func_74742_a(NBTUtil.func_186862_a(entity.func_110124_au())));
      this.turrets.forEach((entity) -> list.func_74742_a(NBTUtil.func_186862_a(entity.func_110124_au())));
      this.missiles.forEach((entity) -> list.func_74742_a(NBTUtil.func_186862_a(entity.func_110124_au())));
      this.clouds.forEach((entity) -> list.func_74742_a(NBTUtil.func_186862_a(entity.func_110124_au())));
      this.healingOrbs.forEach((entity) -> list.func_74742_a(NBTUtil.func_186862_a(entity.func_110124_au())));
      this.tentacles.forEach((entity) -> list.func_74742_a(NBTUtil.func_186862_a(entity.func_110124_au())));
      this.tentaclePersists.forEach((entity) -> list.func_74742_a(NBTUtil.func_186862_a(entity.func_110124_au())));
      this.statues.forEach((entity) -> list.func_74742_a(NBTUtil.func_186862_a(entity.func_110124_au())));
      tag.func_74782_a("minions", list);
   }

   @Nullable
   public Entity[] func_70021_al() {
      return this.parts;
   }

   public void trueDeathAction() {
      this.func_70106_y();
   }

   public void onAddedToWorld() {
      super.onAddedToWorld();
      CTHULHUS.put(this.func_145782_y(), this);
      if (this.field_70170_p.field_72995_K) {
         EventsClientRender.renderForce.put(this.func_145782_y(), this);
         if ((Boolean)this.field_70180_af.func_187225_a(FIRST_SPAWN)) {
            this.playAnimation("spawn", 1.0F);
         }

         this.playAnimation("idle", 1.0F);
         if (this.isBarrierActive()) {
            this.playAnimation("break_idle", 1.0F);
         }
      } else {
         this.func_70690_d(new PotionEffect(PotionInit.PROTECTED, 320, 0, false, false));
      }

      if ((Boolean)this.field_70180_af.func_187225_a(FIRST_SPAWN)) {
         this.field_70180_af.func_187227_b(FIRST_SPAWN, false);
      }

   }

   public void onRemovedFromWorld() {
      super.onRemovedFromWorld();
      CTHULHUS.remove(this.func_145782_y());
   }

   public void func_70037_a(NBTTagCompound tag) {
      super.func_70037_a(tag);
      this.setPhase(tag.func_74762_e("phase"));
      this.setBarrierActive(tag.func_74767_n("barrier"));
      this.setActivated(tag.func_74767_n("activated"));
      this.currentAttack = tag.func_74762_e("currentAttack");
      this.attackTimer = tag.func_74762_e("attackTimer");
      if (!this.field_70170_p.field_72995_K) {
         for(NBTBase base : tag.func_150295_c("minions", 10)) {
            if (base instanceof NBTTagCompound) {
               UUID uuid = NBTUtil.func_186860_b((NBTTagCompound)base);
               Entity entity = this.field_70170_p.func_73046_m().func_175576_a(uuid);
               this.registerMinion(entity);
            }
         }
      }

   }

   public AnimationHandler getAnimationHandler() {
      return this.handler;
   }

   public void registerMinion(Entity entity) {
      if (entity instanceof EntityCthulhuRift) {
         this.rifts.add((EntityCthulhuRift)entity);
      } else if (entity instanceof EntityCthulhuBlackHole) {
         this.blackHoles.add((EntityCthulhuBlackHole)entity);
      } else if (entity instanceof EntityCthulhuTurret) {
         this.turrets.add((EntityCthulhuTurret)entity);
      } else if (entity instanceof EntityCthulhuMissile) {
         this.missiles.add((EntityCthulhuMissile)entity);
      } else if (entity instanceof EntityCthulhuCloud) {
         this.clouds.add((EntityCthulhuCloud)entity);
      } else if (entity instanceof EntityCthulhuHealingOrb) {
         this.healingOrbs.add((EntityCthulhuHealingOrb)entity);
      } else if (entity instanceof EntityCthulhuTentaclePersist) {
         this.tentaclePersists.add((EntityCthulhuTentaclePersist)entity);
      } else if (entity instanceof EntityCthulhuTentacle) {
         this.tentacles.add((EntityCthulhuTentacle)entity);
      } else if (entity instanceof EntityCelestialStatue) {
         this.statues.add((EntityCelestialStatue)entity);
      }

   }

   public void setPhase(int phase) {
      this.field_70180_af.func_187227_b(PHASE, phase);
   }

   public int getPhase() {
      return (Integer)this.field_70180_af.func_187225_a(PHASE);
   }

   public void setActivated(boolean flag) {
      this.field_70180_af.func_187227_b(ACTIVATED, flag);
   }

   public boolean isActivated() {
      return (Boolean)this.field_70180_af.func_187225_a(ACTIVATED);
   }

   public int numberOfLives() {
      return 15000;
   }

   public boolean attackEntityFromPart(EntityLivingBase part, DamageSource source, float damage) {
      return this.func_70097_a(source, damage);
   }

   public World func_82194_d() {
      return this.field_70170_p;
   }

   static {
      BARRIER = EntityDataManager.func_187226_a(EntityCthulhu.class, DataSerializers.field_187198_h);
      BARRIER_CD_1 = EntityDataManager.func_187226_a(EntityCthulhu.class, DataSerializers.field_187192_b);
      BARRIER_CD_2 = EntityDataManager.func_187226_a(EntityCthulhu.class, DataSerializers.field_187192_b);
      BARRIER_CD_3 = EntityDataManager.func_187226_a(EntityCthulhu.class, DataSerializers.field_187192_b);
      BARRIER_CD_4 = EntityDataManager.func_187226_a(EntityCthulhu.class, DataSerializers.field_187192_b);
      PHASE = EntityDataManager.func_187226_a(EntityCthulhu.class, DataSerializers.field_187192_b);
      FIRST_SPAWN = EntityDataManager.func_187226_a(EntityCthulhu.class, DataSerializers.field_187198_h);
      ACTIVATED = EntityDataManager.func_187226_a(EntityCthulhu.class, DataSerializers.field_187198_h);
   }
}
