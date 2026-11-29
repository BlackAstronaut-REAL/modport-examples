package xol.lostinfinity.mob.entity.starforge;

import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.projectile.entity.EntityExplosiveGoo;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityGiantFyreweed extends EntityMultipleLives implements IMaxAttack {
   public EntityGiantFyreweed(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.5F, 3.9F);
   }

   public boolean func_180427_aV() {
      return true;
   }

   protected void func_184651_r() {
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 3, 2.0F);
         return true;
      } else {
         return false;
      }
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)5000.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.3);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70159_w = (double)0.0F;
      this.field_70179_y = (double)0.0F;
      this.field_70181_x += (double)0.1F;
      if (!this.field_70170_p.field_72995_K && this.field_70173_aa <= 2) {
         for(EntityGiantFyreweed near_weed : this.field_70170_p.func_72872_a(EntityGiantFyreweed.class, this.func_174813_aQ().func_72314_b((double)35.0F, (double)35.0F, (double)35.0F))) {
            if (!near_weed.func_110124_au().equals(this.func_110124_au())) {
               this.func_70106_y();
            }
         }
      }

      if (this.field_70173_aa % 90 < 40 && this.field_70173_aa % 5 == 0) {
         boolean did_shot = false;

         for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_72314_b((double)45.0F, (double)45.0F, (double)45.0F))) {
            if (!near_pl.func_184812_l_() && !this.field_70170_p.field_72995_K) {
               Vec3d vec3d = this.func_70676_i(1.0F);
               double makeX = (this.func_174813_aQ().field_72340_a + this.func_174813_aQ().field_72336_d) / (double)2.0F;
               double makeY = this.field_70163_u + 0.3;
               double makeZ = (this.func_174813_aQ().field_72339_c + this.func_174813_aQ().field_72334_f) / (double)2.0F;
               double d2 = near_pl.field_70165_t - makeX;
               double d3 = near_pl.func_174813_aQ().field_72338_b + (double)(near_pl.field_70131_O / 2.0F) - makeY;
               double d4 = near_pl.field_70161_v - makeZ;
               EntityExplosiveGoo shot = new EntityExplosiveGoo(this.field_70170_p, makeX, makeY, makeZ);
               shot.setThrower(this);
               shot.setDenomAndSize(5, 3);
               shot.func_70186_c(d2, d3, d4, 1.5F, 0.0F);
               this.field_70170_p.func_72838_d(shot);
               did_shot = true;
               CustomParticleConfig config1 = new CustomParticleConfig();
               config1.createInstance().setParticle(ParticleInit.FIREGOO).setSpread((double)1.0F, (double)1.0F, (double)1.0F).setSpeed((double)1.0F, (double)1.0F, (double)1.0F).setVelSpread((double)1.0F, (double)1.0F, (double)1.0F).setCount(8).setIgnoreRange(true);
               IParticleSpawner.spawnParticle(this.field_70170_p, config1, makeX, makeY, makeZ);
            }
         }

         if (did_shot) {
            this.func_184185_a(SoundInit.GALAXYFIRE, 2.0F, 1.0F);
         }
      }

   }

   protected int numberOfLives() {
      return 15;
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

   protected ResourceLocation func_184647_J() {
      return LootTableRegistry.ENTITIES_GIANTFYREWEED;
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

   public boolean func_70601_bi() {
      return this.field_70170_p.func_175659_aa() != EnumDifficulty.PEACEFUL;
   }
}
