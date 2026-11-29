package xol.lostinfinity.mob.entity.boss;

import java.util.ArrayList;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.projectile.entity.EntityBlightedComet;
import xol.lostinfinity.projectile.entity.EntityBossPortalEffect;
import xol.lostinfinity.projectile.entity.EntityHomingBlight;
import xol.lostinfinity.projectile.entity.EntityTentacleSeed;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityTempTentacle extends EntityMultipleLives implements IMaxAttack {
   private int phase;
   private int nextFormTimer = 80;
   private Vec3d homePos = null;
   private ArrayList<EntityLivingBase> targets = null;
   private EntityLivingBase swoopTarget = null;
   private static final double radius = (double)50.0F;
   private static final double circleSpeed = (double)2.0F;
   private double theta = (double)0.0F;
   private boolean swooped = false;
   private static final double swoopHeight = (double)1.0F;
   private static final double swoopSpeed = (double)3.0F;
   private ArrayList<EntityLivingBase> offsetMobs = null;
   private boolean pulled = false;

   public EntityTempTentacle(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.0F, 7.0F);
   }

   protected void func_82167_n(Entity entityIn) {
      if (entityIn instanceof EntityPlayer) {
         EntityPlayer play = (EntityPlayer)entityIn;
         if (!play.func_184812_l_()) {
            IMaxAttack.dealMaxHealth(this, play, 5);
            play.func_70024_g(this.field_70159_w * (double)1.5F, (double)2.0F, this.field_70179_y * (double)1.5F);
            play.field_70133_I = true;
         }
      }

      entityIn.func_70108_f(this);
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.32);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)15000.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 2);
         return true;
      } else {
         return false;
      }
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.getLivesCount() >= this.numberOfLives() / 2) {
      }

      if (this.field_70173_aa > 5) {
         this.circle();
      }

      if (this.phase == 0) {
         this.charge();
         this.launchSeeds();
      } else if (this.phase == 1) {
         this.rainComets();
         this.summonPortals();
      } else if (this.phase == 2) {
         this.launchSeeds();
         this.rainComets();
      } else if (this.phase == 3) {
         this.charge();
         this.warpReality();
      } else if (this.phase == 4) {
         this.rainComets();
         this.groupPlayers();
      } else if (this.phase == 5) {
         this.fireHomingBlights();
         this.groupPlayers();
      }

      this.updatePhase(this.phase);
   }

   private void fireHomingBlights() {
      if (!this.field_70170_p.field_72995_K && this.field_70173_aa % 80 == 20) {
         this.targetPlayers();
         if (this.targets != null) {
            for(EntityLivingBase entity : this.targets) {
               EntityHomingBlight homer = new EntityHomingBlight(this.field_70170_p, this);
               homer.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
               homer.setTarget(entity);
               homer.func_70186_c((double)0.0F, (double)0.0F, (double)0.0F, 0.0F, 0.0F);
               this.field_70170_p.func_72838_d(homer);
            }
         }
      }

   }

   private void groupPlayers() {
      if (!this.field_70170_p.field_72995_K && !this.pulled) {
         this.targetPlayers();
         if (this.targets != null) {
            double minDist = (double)99999.0F;
            EntityLivingBase closest = null;

            for(EntityLivingBase entity : this.targets) {
               double dist = this.func_174791_d().func_72438_d(entity.func_174791_d());
               if (dist < minDist) {
                  minDist = dist;
                  closest = entity;
               }
            }

            for(EntityLivingBase target : this.targets) {
               target.func_70634_a(closest.field_70165_t, closest.field_70163_u, closest.field_70161_v);
            }

            this.pulled = true;
         }
      }

   }

   private void warpReality() {
      double particleDiv = (double)0.5F;
      this.targetMobs();
      if (this.offsetMobs == null && this.targets != null) {
         this.offsetMobs = new ArrayList();

         for(EntityLivingBase target : this.targets) {
            if (!target.equals(this)) {
               double x = this.field_70170_p.field_73012_v.nextDouble() * (double)5.0F - (double)2.5F;
               double y = this.field_70170_p.field_73012_v.nextDouble() * (double)5.0F - (double)2.5F;
               double z = this.field_70170_p.field_73012_v.nextDouble() * (double)5.0F - (double)2.5F;
               AxisAlignedBB entityBox = target.func_174813_aQ().func_72317_d(x, y, z);
               target.func_174826_a(entityBox);
               this.offsetMobs.add(target);
            }
         }

         this.targets = null;
      } else if (this.field_70170_p.field_72995_K && this.offsetMobs != null && this.field_70173_aa % 10 == 0) {
         for(EntityLivingBase offsetMob : this.offsetMobs) {
            AxisAlignedBB entityBox = offsetMob.func_174813_aQ();

            for(double i = entityBox.field_72340_a; i <= entityBox.field_72336_d; i += particleDiv) {
               for(double j = entityBox.field_72338_b; j <= entityBox.field_72337_e; j += particleDiv) {
                  for(double k = entityBox.field_72339_c; k <= entityBox.field_72334_f; k += particleDiv) {
                     this.field_70170_p.func_175688_a(ParticleInit.CLAW_MARKS, i, j, k, ((double)-0.5F + this.field_70146_Z.nextDouble()) * (double)3.0F, 0.3, ((double)-0.5F + this.field_70146_Z.nextDouble()) * (double)3.0F, new int[0]);
                  }
               }
            }
         }
      }

      this.targets = null;
   }

   private void charge() {
      if (!this.field_70170_p.field_72995_K) {
         if (this.swoopTarget == null) {
            double minDist = (double)99999.0F;
            EntityLivingBase swoop = null;
            if (this.targets == null) {
               this.targetPlayers();
            }

            for(EntityLivingBase entity : this.targets) {
               double dist = this.func_174791_d().func_72438_d(entity.func_174791_d());
               if (dist < minDist) {
                  minDist = dist;
                  swoop = entity;
               }
            }

            this.swoopTarget = swoop;
            this.swooped = false;
         } else if (!this.swooped && !this.swoopTarget.field_70128_L) {
            Vec3d dest = this.swoopTarget.func_174791_d().func_72441_c((double)0.0F, (double)1.0F, (double)0.0F);
            Vec3d dir = dest.func_178788_d(this.func_174791_d());
            dir = dir.func_72432_b();
            double dist = this.func_174791_d().func_72438_d(dest);
            if (dist < (double)0.5F) {
               this.swooped = true;
               return;
            }

            if (dist < (double)5.0F) {
               this.calculateVelocity(dir.field_72450_a * (double)3.0F / (double)3.0F, dir.field_72448_b * (double)3.0F / (double)3.0F, dir.field_72449_c * (double)3.0F / (double)3.0F);
            } else {
               this.calculateVelocity(dir.field_72450_a * (double)3.0F, dir.field_72448_b * (double)3.0F, dir.field_72449_c * (double)3.0F);
            }

            this.field_70133_I = true;
         } else if (this.field_70173_aa % 140 == 20) {
            this.swoopTarget = null;
            this.swooped = false;
         }
      }

   }

   private void launchSeeds() {
      if (!this.field_70170_p.field_72995_K && this.field_70173_aa % 40 == 10) {
         EntityTentacleSeed seed = new EntityTentacleSeed(this.field_70170_p);
         seed.setThrower(this);
         seed.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
         seed.func_70186_c(this.field_70170_p.field_73012_v.nextDouble() * 0.2 - 0.1, this.field_70170_p.field_73012_v.nextDouble() * 0.05 - 0.1, this.field_70170_p.field_73012_v.nextDouble() * 0.2 - 0.1, 1.0F, 4.0F);
         this.field_70170_p.func_72838_d(seed);
      }

   }

   private void rainComets() {
      if (!this.field_70170_p.field_72995_K) {
         if (this.targets == null) {
            this.targetPlayers();
         }

         for(EntityLivingBase entity : this.targets) {
            if (this.field_70173_aa % 10 == 5) {
               EntityBlightedComet comet = new EntityBlightedComet(this.field_70170_p, this);
               comet.func_70107_b(entity.field_70165_t + this.field_70170_p.field_73012_v.nextDouble() * (double)5.0F - (double)2.5F, entity.field_70163_u + (double)40.0F, entity.field_70161_v + this.field_70170_p.field_73012_v.nextDouble() * (double)5.0F - (double)2.5F);
               comet.func_70186_c((double)0.0F, (double)-0.5F, (double)0.0F, 2.0F, 4.0F);
               this.field_70170_p.func_72838_d(comet);
            }
         }
      }

   }

   private void summonPortals() {
      if (!this.field_70170_p.field_72995_K) {
         if (this.targets == null) {
            this.targetPlayers();
         }

         for(EntityLivingBase entity : this.targets) {
            if (this.field_70173_aa % 80 == 20) {
               EntityBossPortalEffect portal = new EntityBossPortalEffect(this.field_70170_p);
               portal.func_70107_b(entity.field_70165_t, entity.field_70163_u + (double)entity.field_70131_O + (double)2.0F, entity.field_70161_v);
               portal.setCreator(this);
               this.field_70170_p.func_72838_d(portal);
               this.field_70170_p.func_184133_a((EntityPlayer)null, entity.func_180425_c(), SoundInit.PORTAL_OPEN, SoundCategory.PLAYERS, 1.0F, 1.0F);
            }
         }
      }

   }

   private void targetMobs() {
      this.targets = new ArrayList();

      for(EntityLivingBase entity : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_72314_b((double)9.0F, (double)9.0F, (double)9.0F))) {
         if (!(entity instanceof EntityPlayer) && !entity.equals(this)) {
            this.targets.add(entity);
         }
      }

   }

   private void targetPlayers() {
      this.targets = new ArrayList();

      for(EntityPlayerMP playerMP : this.field_70170_p.func_73046_m().func_184103_al().func_181057_v()) {
         if (playerMP.func_70011_f(this.field_70165_t, this.field_70163_u, this.field_70161_v) < (double)100.0F) {
            this.targets.add(playerMP);
         }
      }

   }

   private void circle() {
      if (!this.field_70170_p.field_72995_K && this.swoopTarget == null) {
         if (this.homePos == null) {
            this.homePos = new Vec3d((double)-120.0F, (double)108.0F, (double)746.0F);
            this.theta = (Math.PI / 2D);
         }

         double yDiff = this.field_70163_u - this.homePos.field_72448_b;
         double xDiff = this.field_70165_t - this.homePos.field_72450_a;
         double zDiff = this.field_70161_v - this.homePos.field_72449_c;
         double distToCircle = Math.sqrt(Math.pow(xDiff, (double)2.0F) + Math.pow(zDiff, (double)2.0F)) - (double)50.0F;
         if (Math.abs(yDiff) > (double)1.0F) {
            Vec3d YVec = new Vec3d((double)0.0F, -yDiff, (double)0.0F);
            YVec = YVec.func_72432_b();
            this.calculateVelocity(YVec.field_72450_a, YVec.field_72448_b, YVec.field_72449_c);
            this.field_70133_I = true;
         } else if (Math.abs(distToCircle) > (double)50.0F) {
            Vec3d toHome = new Vec3d(-xDiff + (double)50.0F, (double)0.0F, -zDiff);
            toHome = toHome.func_72432_b();
            this.calculateVelocity(toHome.field_72450_a, toHome.field_72448_b, toHome.field_72449_c);
            this.field_70133_I = true;
            this.theta = (double)((float)Math.PI / 2F);
         } else {
            this.theta += 0.06283185307179587;
            if (this.theta >= (Math.PI * 2D)) {
               this.theta -= (Math.PI * 2D);
            }

            double x1 = (double)50.0F * (double)MathHelper.func_76126_a((float)this.theta) + this.homePos.field_72450_a;
            double z1 = (double)50.0F * (double)MathHelper.func_76134_b((float)this.theta) + this.homePos.field_72449_c;
            Vec3d dir = new Vec3d(x1 - this.field_70165_t, (double)0.0F, z1 - this.field_70161_v);
            dir = dir.func_72432_b();
            this.calculateVelocity(dir.field_72450_a * (double)2.0F, dir.field_72448_b * (double)2.0F, dir.field_72449_c * (double)2.0F);
            this.field_70133_I = true;
         }
      }

   }

   private void calculateVelocity(double x, double y, double z) {
      this.field_70159_w = x;
      this.field_70181_x = y;
      this.field_70179_y = z;
   }

   private void updatePhase(int phase) {
      --this.nextFormTimer;
      if (this.nextFormTimer == 0) {
         this.nextFormTimer = 80;
         this.swoopTarget = null;
         this.swooped = false;
         this.pulled = false;
         if (phase < 5) {
            ++this.phase;
         } else {
            this.phase = 0;
         }
      }

   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.GENERIC_STYLE3_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.GENERIC_STYLE3_HURT;
   }

   protected SoundEvent func_184639_G() {
      return null;
   }

   protected int numberOfLives() {
      return 2000;
   }

   protected void updateLifeAction() {
      int lifePercent = Math.round((float)(100 * (this.numberOfLives() - this.getLivesCount()) / this.numberOfLives()));
   }

   public void trueDeathAction() {
   }

   protected boolean func_70692_ba() {
      return false;
   }
}
