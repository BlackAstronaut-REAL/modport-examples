package xol.lostinfinity.mob.entity.boss;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantCaveSpider;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantSpider;
import xol.lostinfinity.projectile.entity.EntityGloomSpell;
import xol.lostinfinity.projectile.entity.EntitySpiderBlast;
import xol.lostinfinity.stone.EntityInfinityStone;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class EntityVycellia extends EntityMultipleLives implements IMaxAttack {
   private static final DataParameter<Boolean> EASY_FORM;
   private static final DataParameter<Integer> SUBSTAGE;
   private float secondFormScale = 0.0F;

   public EntityVycellia(World worldIn) {
      super(worldIn);
      this.func_70105_a(3.5F, 4.5F);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(EASY_FORM, true);
      this.field_70180_af.func_187214_a(SUBSTAGE, 0);
   }

   public boolean isEasy() {
      return (Boolean)this.field_70180_af.func_187225_a(EASY_FORM);
   }

   public void setEasy(boolean f) {
      this.field_70180_af.func_187227_b(EASY_FORM, f);
   }

   public int getSubstage() {
      return (Integer)this.field_70180_af.func_187225_a(SUBSTAGE);
   }

   public void setSubstage(int f) {
      this.field_70180_af.func_187227_b(SUBSTAGE, f);
   }

   public float getFormScale() {
      return this.secondFormScale;
   }

   public void func_70014_b(NBTTagCompound tag) {
      super.func_70014_b(tag);
      tag.func_74757_a("EasyForm", this.isEasy());
      tag.func_74768_a("Substage", this.getSubstage());
   }

   public void func_70037_a(NBTTagCompound tag) {
      super.func_70037_a(tag);
      this.setEasy(tag.func_74767_n("EasyForm"));
      this.setSubstage(tag.func_74762_e("Substage"));
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.32);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)5000.0F);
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

   private AxisAlignedBB getArenaAABB() {
      return new AxisAlignedBB(new BlockPos((double)-3.0F, (double)60.0F, (double)-149.0F), new BlockPos((double)52.0F, (double)85.0F, (double)-36.0F));
   }

   private void fireBlast(float speed) {
      boolean fired = false;

      for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
         if (!near_pl.func_184812_l_()) {
            fired = true;
            double makeX = (this.func_174813_aQ().field_72340_a + this.func_174813_aQ().field_72336_d) / (double)2.0F;
            double makeY = this.field_70163_u + (double)(this.field_70131_O / 2.0F) + (double)0.5F;
            double makeZ = (this.func_174813_aQ().field_72339_c + this.func_174813_aQ().field_72334_f) / (double)2.0F;
            double d2 = near_pl.field_70165_t - makeX;
            double d3 = near_pl.func_174813_aQ().field_72338_b + (double)(near_pl.field_70131_O / 2.0F) - makeY;
            if (!this.isEasy()) {
               d3 -= (double)3.0F;
            }

            double d4 = near_pl.field_70161_v - makeZ;
            EntitySpiderBlast shot = new EntitySpiderBlast(this.field_70170_p, this);
            shot.func_70186_c(d2, d3, d4, speed, 0.0F);
            this.field_70170_p.func_72838_d(shot);
         }
      }

      if (fired) {
         this.soundPlayers(SoundInit.MAGIC_WEAPON_6);
      }

   }

   private void fireGloom(float speed, float ydir) {
      EntityGloomSpell shot = new EntityGloomSpell(this.field_70170_p, this);
      shot.func_70186_c(this.randomVeloDouble(), (double)ydir, this.randomVeloDouble(), speed, 0.0F);
      this.field_70170_p.func_72838_d(shot);
      this.soundPlayers(SoundInit.MAGIC_WEAPON_8);
   }

   private double randomVeloDouble() {
      return this.field_70146_Z.nextDouble() - (double)0.5F;
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      if (!this.field_70170_p.field_72995_K && this.field_70173_aa % 10 == 0) {
         this.immunityCheck();
      }

      if (!this.isEasy()) {
         if (this.secondFormScale < 5.0F) {
            this.secondFormScale += 0.05F;
         } else if (!this.field_70170_p.field_72995_K && this.getSubstage() == 0) {
            this.setSubstage(1);
         }

         this.func_70105_a(7.5F * this.secondFormScale / 5.0F, 11.0F * this.secondFormScale / 5.0F);
         if (!this.field_70170_p.field_72995_K) {
            int form = this.getSubstage();
            if (form == 0) {
               if (this.field_70173_aa == 8) {
                  AxisAlignedBB aabb = this.getArenaAABB();
                  double xSpawn = (aabb.field_72340_a + aabb.field_72336_d) / (double)2.0F;
                  double ySpawn = aabb.field_72338_b + (double)5.0F;
                  double zSpawn = (aabb.field_72339_c + aabb.field_72334_f) / (double)2.0F;

                  for(int i = 0; i < 15; ++i) {
                     EntitySpider spider = new EntitySpider(this.field_70170_p);
                     spider.func_70107_b(xSpawn - (double)2.0F + this.field_70146_Z.nextDouble() * (double)4.0F, ySpawn, zSpawn - (double)2.0F + this.field_70146_Z.nextDouble() * (double)4.0F);
                     this.field_70170_p.func_72838_d(spider);
                  }
               }

               if (this.field_70173_aa % 5 == 0) {
                  this.popSpider();
               }
            } else {
               if (this.field_70173_aa % 400 == 150) {
                  this.spawnSpiders(true, true);
               }

               if (this.field_70173_aa % 150 == 0) {
                  if (form == 1) {
                     this.setSubstage(2);
                  } else {
                     this.setSubstage(1);
                  }
               } else if (form == 1) {
                  if (this.field_70173_aa % 15 == 0) {
                     this.fireBlast(2.5F);
                  }
               } else if (this.field_70173_aa % 3 == 0) {
                  this.fireGloom(1.0F, 0.0F);
               }
            }
         }
      } else if (!this.field_70170_p.field_72995_K) {
         int form = this.getSubstage();
         if (this.field_70173_aa % 500 == 250) {
            this.spawnSpiders(false, true);
         }

         if (this.field_70173_aa % 350 == 0) {
            if (form == 0) {
               this.setSubstage(1);
               this.func_189654_d(true);
            } else {
               this.setSubstage(0);
               this.func_189654_d(false);
            }
         } else if (form == 0) {
            if (this.field_70173_aa % 30 == 0) {
               this.fireBlast(1.5F);
            }
         } else {
            if (this.field_70163_u < (double)70.0F) {
               this.field_70181_x = 0.1;
            } else {
               this.field_70181_x = (double)0.0F;
            }

            this.field_70160_al = true;
            this.field_70133_I = true;
            if (this.field_70173_aa % 4 == 0) {
               this.fireGloom(1.0F, -0.1F);
            }
         }
      }

   }

   private void spawnSpiders(boolean cave, boolean sound) {
      if (this.spiderCount() < 15) {
         int repeats = 2 + this.field_70146_Z.nextInt(3);

         for(int i = 0; i < repeats; ++i) {
            if (cave && this.field_70146_Z.nextBoolean()) {
               EntityDeviantCaveSpider devspider = new EntityDeviantCaveSpider(this.field_70170_p);
               devspider.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
               this.field_70170_p.func_72838_d(devspider);
            } else {
               EntityDeviantSpider devspider = new EntityDeviantSpider(this.field_70170_p);
               devspider.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
               this.field_70170_p.func_72838_d(devspider);
            }
         }

         if (sound) {
            this.soundPlayers(SoundInit.SPIDER_UNLEASH);
         }

         this.messagePlayers(TextFmt.Dark_Aqua + "Vycellia: While my spiders live, I cannot die!");
      }

   }

   private int spiderCount() {
      int count = 0;

      for(EntityLivingBase entity : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.getArenaAABB())) {
         if (entity instanceof EntityDeviantSpider || entity instanceof EntityDeviantCaveSpider) {
            ++count;
         }
      }

      return count;
   }

   private void immunityCheck() {
      if (this.spiderCount() > 0) {
         this.func_70690_d(new PotionEffect(PotionInit.PROTECTED, 11));
      }

   }

   private void popSpider() {
      for(EntityLivingBase entity : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.getArenaAABB())) {
         if (entity instanceof EntitySpider) {
            entity.func_70106_y();
            this.soundPlayers(SoundInit.MAGIC_WEAPON_7);
            CustomParticleConfig config1 = new CustomParticleConfig();
            config1.createInstance().setParticle(ParticleInit.GLOOM_BURST).setSpread((double)1.0F, (double)1.0F, (double)1.0F).setCount(3).setIgnoreRange(true);
            IParticleSpawner.spawnParticle(entity.field_70170_p, config1, entity.field_70165_t, entity.field_70163_u + (double)(entity.field_70131_O / 2.0F), entity.field_70161_v);
            return;
         }
      }

   }

   protected SoundEvent func_184615_bR() {
      return SoundEvents.field_187819_fL;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundEvents.field_187821_fM;
   }

   protected SoundEvent func_184639_G() {
      return SoundEvents.field_187817_fK;
   }

   protected int numberOfLives() {
      return 100;
   }

   protected void updateLifeAction() {
      int lifePercent = Math.round((float)(100 * (this.numberOfLives() - this.getLivesCount()) / this.numberOfLives()));
      this.messagePlayers(TextFmt.Gold + "Vycellia is at " + lifePercent + "% health.");
   }

   protected void messagePlayers(String message) {
      for(EntityPlayer contender : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
         contender.func_145747_a(new TextComponentString(message));
      }

   }

   protected void soundPlayers(SoundEvent sound) {
      for(EntityPlayer contender : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
         this.field_70170_p.func_184133_a((EntityPlayer)null, contender.func_180425_c(), sound, SoundCategory.MASTER, 0.75F, 0.9F + this.field_70146_Z.nextFloat() * 0.2F);
      }

   }

   public void trueDeathAction() {
      if (!this.field_70170_p.field_72995_K) {
         if (this.isEasy()) {
            EntityVycellia rematch = new EntityVycellia(this.field_70170_p);
            AxisAlignedBB aabb = this.getArenaAABB();
            rematch.func_70107_b((aabb.field_72340_a + aabb.field_72336_d) / (double)2.0F, aabb.field_72338_b + (double)5.0F, (aabb.field_72339_c + aabb.field_72334_f) / (double)2.0F);
            rematch.setEasy(false);
            this.field_70170_p.func_72838_d(rematch);
            this.messagePlayers(TextFmt.Light_Purple + "Vycellia: I told you, my army is Eteneral!");
         } else {
            EntityInfinityStone stone = new EntityInfinityStone(this.field_70170_p);
            stone.setStoneNum((byte)10);
            stone.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            this.field_70170_p.func_72838_d(stone);
            this.func_145779_a(ItemInit.arenaCard, 1);
         }
      }

   }

   protected boolean func_70692_ba() {
      return false;
   }

   public boolean func_70814_o() {
      return true;
   }

   public int func_70641_bl() {
      return 1;
   }

   static {
      EASY_FORM = EntityDataManager.func_187226_a(EntityVycellia.class, DataSerializers.field_187198_h);
      SUBSTAGE = EntityDataManager.func_187226_a(EntityVycellia.class, DataSerializers.field_187192_b);
   }
}
