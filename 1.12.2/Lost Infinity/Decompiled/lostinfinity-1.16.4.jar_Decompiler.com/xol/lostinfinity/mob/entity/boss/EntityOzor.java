package xol.lostinfinity.mob.entity.boss;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.projectile.entity.EntityLaserBlast;
import xol.lostinfinity.stone.EntityInfinityStone;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityOzor extends EntityMultipleLives implements IMaxAttack {
   private static final DataParameter<Integer> ILLUSION_PHASE;
   private BlockPos hoverTo = null;
   private int fireMode = 0;
   private int nextFormTimer = 200;
   private int illusionCooldown = 300;
   private float ozorAlpha = 1.0F;

   public EntityOzor(World worldIn) {
      super(worldIn);
      this.func_70105_a(7.5F, 7.5F);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(ILLUSION_PHASE, 0);
   }

   public int getIllusionPhase() {
      return (Integer)this.field_70180_af.func_187225_a(ILLUSION_PHASE);
   }

   public void setIllusionPhase(int f) {
      this.field_70180_af.func_187227_b(ILLUSION_PHASE, f);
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

   public float getAlpha() {
      return this.ozorAlpha;
   }

   private AxisAlignedBB getArenaAABB() {
      return new AxisAlignedBB(new BlockPos((double)-3.0F, (double)60.0F, (double)-149.0F), new BlockPos((double)52.0F, (double)85.0F, (double)-36.0F));
   }

   private void fireLaser(int attackType) {
      if (!this.field_70170_p.field_72995_K) {
         boolean fired = false;
         Iterator var3 = this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB()).iterator();
         if (var3.hasNext()) {
            EntityPlayer near_pl = (EntityPlayer)var3.next();
            if (!near_pl.func_184812_l_()) {
               fired = true;
               Vec3d vec3d = this.func_70676_i(1.0F);
               double makeX = (this.func_174813_aQ().field_72340_a + this.func_174813_aQ().field_72336_d) / (double)2.0F;
               double makeY = this.field_70163_u + (double)(this.field_70131_O / 2.0F) + (double)0.5F;
               double makeZ = (this.func_174813_aQ().field_72339_c + this.func_174813_aQ().field_72334_f) / (double)2.0F;
               double d2 = near_pl.field_70165_t - makeX;
               double d3 = near_pl.func_174813_aQ().field_72338_b + (double)(near_pl.field_70131_O / 2.0F) - makeY;
               double d4 = near_pl.field_70161_v - makeZ;
               EntityLaserBlast shot = new EntityLaserBlast(this.field_70170_p, this);
               float speed = 2.0F;
               if (attackType == 1) {
                  speed = 3.0F;
               } else if (attackType == 2) {
                  speed = 2.5F;
               }

               shot.func_70186_c(d2, d3, d4, speed, attackType == 2 ? 8.0F : 0.0F);
               shot.setForm(attackType);
               shot.setThrower(this);
               this.field_70170_p.func_72838_d(shot);
               ((WorldServer)this.field_70170_p).func_175739_a(EnumParticleTypes.LAVA, shot.field_70165_t, shot.field_70163_u, shot.field_70161_v, 2, this.field_70146_Z.nextDouble() * (double)3.0F, 0.3, this.field_70146_Z.nextDouble() * (double)3.0F, (double)0.15F, new int[0]);
            }
         }

         if (fired) {
            SoundEvent wepSound = SoundInit.LASER_WEAPON_5;
            if (attackType == 1) {
               wepSound = SoundInit.LASER_WEAPON_4;
            } else if (attackType == 2) {
               wepSound = SoundInit.LASER_WEAPON_3;
            }

            this.soundPlayers(wepSound, attackType == 2 ? 0.25F : 0.75F);
         }
      }

   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      if (!this.field_70170_p.field_72995_K) {
         int phase = this.getIllusionPhase();
         if (phase == 0) {
            if (this.hoverTo != null) {
               if (this.func_70011_f((double)this.hoverTo.func_177958_n(), (double)this.hoverTo.func_177956_o(), (double)this.hoverTo.func_177952_p()) > (double)1.0F && this.field_70159_w > (double)-0.7F && this.field_70159_w < (double)0.7F && this.field_70179_y > (double)-0.7F && this.field_70179_y < (double)0.7F) {
                  this.func_70024_g(((double)this.hoverTo.func_177958_n() - this.field_70165_t) * 0.03, ((double)this.hoverTo.func_177956_o() - this.field_70163_u) * 0.02, ((double)this.hoverTo.func_177952_p() - this.field_70161_v) * 0.03);
                  this.field_70133_I = true;
               }
            } else {
               this.findNewMove();
            }

            if (this.field_70173_aa % 70 == 0) {
               this.findNewMove();
            }

            --this.nextFormTimer;
            switch (this.fireMode) {
               case 0:
                  if (this.field_70173_aa % 30 == 0) {
                     this.fireLaser(0);
                  }

                  if (this.nextFormTimer == 0) {
                     this.fireMode = 1;
                     this.nextFormTimer = 300;
                  } else if (this.nextFormTimer == 20) {
                     this.messagePlayers(TextFmt.Red + "Ozor: High Powdered Lasers!");
                     this.soundPlayers(SoundInit.OZOR_MESSAGE, 1.0F);
                  }
                  break;
               case 1:
                  if (this.field_70173_aa % 50 == 0) {
                     this.fireLaser(1);
                  }

                  if (this.nextFormTimer == 0) {
                     this.fireMode = 2;
                     this.nextFormTimer = 120;
                  } else if (this.nextFormTimer == 20) {
                     this.messagePlayers(TextFmt.Red + "Ozor: Rapid Fire!");
                     this.soundPlayers(SoundInit.OZOR_MESSAGE, 1.0F);
                  }
                  break;
               case 2:
                  if (this.field_70173_aa % 2 == 0) {
                     this.fireLaser(2);
                  }

                  if (this.nextFormTimer == 0) {
                     this.fireMode = 0;
                     this.nextFormTimer = 200;
                  } else if (this.nextFormTimer == 20) {
                     this.messagePlayers(TextFmt.Red + "Ozor: Standard Fire!");
                     this.soundPlayers(SoundInit.OZOR_MESSAGE, 1.0F);
                  }
            }

            --this.illusionCooldown;
            if (this.illusionCooldown == 0) {
               this.setIllusionPhase(1);
               this.illusionCooldown = 100;
               this.messagePlayers(TextFmt.Aqua + "Ozor: Embrace Illusion...");
               this.soundPlayers(SoundInit.OZOR_VANISH, 1.5F);
               this.field_70714_bg.field_75782_a.clear();
               this.field_70715_bh.field_75782_a.clear();
            }
         } else if (phase == 1) {
            --this.illusionCooldown;
            if (this.illusionCooldown == 0) {
               this.setIllusionPhase(2);
               this.performIllusion();
            }

            this.func_70690_d(new PotionEffect(PotionInit.PROTECTED, 10));
         } else if (phase == 2) {
         }
      } else {
         int phase = this.getIllusionPhase();
         if (phase == 0) {
            this.ozorAlpha = 1.0F;
         } else if (phase == 1) {
            if (this.ozorAlpha > 0.0F) {
               this.ozorAlpha -= 0.025F;
            }
         } else {
            this.ozorAlpha += 0.025F;
         }
      }

   }

   private void findNewMove() {
      AxisAlignedBB aabb = this.getArenaAABB();
      int length = (int)Math.round(aabb.field_72336_d - aabb.field_72340_a) - 6;
      int width = (int)Math.round(aabb.field_72334_f - aabb.field_72339_c) - 6;
      this.hoverTo = new BlockPos(aabb.field_72340_a + (double)3.0F + (double)this.field_70146_Z.nextInt(length), aabb.field_72338_b + (double)this.field_70146_Z.nextInt(getMaxFly()), aabb.field_72339_c + (double)3.0F + (double)this.field_70146_Z.nextInt(width));
   }

   private static int getMaxFly() {
      return 10;
   }

   private void clearDecoys() {
      for(EntityOzorDecoy decoy : this.field_70170_p.func_72872_a(EntityOzorDecoy.class, this.getArenaAABB())) {
         decoy.setFading(true);
      }

   }

   private void performIllusion() {
      this.func_184589_d(PotionInit.PROTECTED);
      List<BlockPos> locations = new ArrayList();
      AxisAlignedBB aabb = this.getArenaAABB();
      int length = (int)Math.round(aabb.field_72336_d - aabb.field_72340_a) - 16;
      int width = (int)Math.round(aabb.field_72334_f - aabb.field_72339_c) - 16;

      for(int i = 0; i < 12; ++i) {
         locations.add(new BlockPos(aabb.field_72340_a + (double)8.0F + (double)this.field_70146_Z.nextInt(length), aabb.field_72338_b + (double)2.0F, aabb.field_72339_c + (double)8.0F + (double)this.field_70146_Z.nextInt(width)));
      }

      BlockPos first = (BlockPos)locations.get(0);
      this.func_70634_a((double)first.func_177958_n(), (double)first.func_177956_o(), (double)first.func_177952_p());

      for(int i = 1; i < 12; ++i) {
         BlockPos current = (BlockPos)locations.get(i);
         EntityOzorDecoy decoy = new EntityOzorDecoy(this.field_70170_p);
         decoy.func_70107_b((double)current.func_177958_n(), (double)current.func_177956_o(), (double)current.func_177952_p());
         this.field_70170_p.func_72838_d(decoy);
      }

      this.soundPlayers(SoundInit.OZOR_REAPPEAR, 1.0F);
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
      return 150;
   }

   protected void updateLifeAction() {
      int lifePercent = Math.round((float)(100 * (this.numberOfLives() - this.getLivesCount()) / this.numberOfLives()));
      this.messagePlayers(TextFmt.Gold + "Ozor is at " + lifePercent + "% health.");
      if (this.getIllusionPhase() == 2) {
         this.setIllusionPhase(0);
         this.clearDecoys();
         this.func_184651_r();
         this.illusionCooldown = 500;
      }

   }

   protected void messagePlayers(String message) {
      for(EntityPlayer contender : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
         contender.func_145747_a(new TextComponentString(message));
      }

   }

   protected void soundPlayers(SoundEvent sound, float vol) {
      for(EntityPlayer contender : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
         this.field_70170_p.func_184133_a((EntityPlayer)null, contender.func_180425_c(), sound, SoundCategory.MASTER, vol, 0.9F + this.field_70146_Z.nextFloat() * 0.2F);
      }

   }

   public void trueDeathAction() {
      if (!this.field_70170_p.field_72995_K) {
         EntityInfinityStone stone = new EntityInfinityStone(this.field_70170_p);
         stone.setStoneNum((byte)11);
         stone.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
         this.field_70170_p.func_72838_d(stone);
         this.func_145779_a(ItemInit.arenaCard, 1);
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
      ILLUSION_PHASE = EntityDataManager.func_187226_a(EntityOzor.class, DataSerializers.field_187192_b);
   }
}
