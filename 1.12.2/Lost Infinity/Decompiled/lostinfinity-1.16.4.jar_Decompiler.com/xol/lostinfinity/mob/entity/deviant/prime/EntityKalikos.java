package xol.lostinfinity.mob.entity.deviant.prime;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityDeviantPrime;
import xol.lostinfinity.mob.entity.base.IConditionalDamage;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class EntityKalikos extends EntityDeviantPrime implements IMaxAttack, IConditionalDamage {
   public EntityKalikos(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.0F, 4.5F);
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.4);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)4000.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealTrueDamage(this, this.func_70638_az(), this.func_70638_az().func_110138_aP() * 0.15F);
         return true;
      } else {
         return false;
      }
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      if (!this.field_70170_p.field_72995_K) {
         int tickOffset = this.field_70173_aa % 300;
         if (this.func_70638_az() != null) {
            if (tickOffset == 100) {
               if (this.field_70170_p.func_175623_d(this.func_70638_az().func_180425_c())) {
                  this.field_70170_p.func_175656_a(this.func_70638_az().func_180425_c(), Blocks.field_150358_i.func_176223_P());
               }

               if (this.field_70170_p.func_175623_d(this.func_180425_c())) {
                  this.field_70170_p.func_175656_a(this.func_180425_c(), Blocks.field_150358_i.func_176223_P());
               }
            } else if (tickOffset == 150) {
               this.func_70634_a(this.func_70638_az().field_70165_t, this.func_70638_az().field_70163_u, this.func_70638_az().field_70161_v);
               this.func_184185_a(SoundInit.RAPID_TELEPORT, 1.0F, 0.8F + this.field_70146_Z.nextFloat() * 0.3F);
            }
         }

         if (tickOffset <= 60) {
            if (tickOffset == 60) {
               for(EntityLivingBase near_pl : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_186662_g((double)12.0F))) {
                  if (!near_pl.equals(this)) {
                     IMaxAttack.dealTrueDamage(this, near_pl, near_pl.func_110138_aP());
                  }
               }

               this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.LASER_WEAPON_11, SoundCategory.HOSTILE, 2.0F, 1.0F);
               CustomParticleConfig config1 = new CustomParticleConfig();
               config1.createInstance().setParticle(ParticleInit.POWER_FIELD).setIgnoreRange(true);
               CustomParticleConfig config2 = new CustomParticleConfig();
               config2.setCount(12);
               config2.createInstance().setParticle(ParticleInit.EXPLOSION_BLUE).setSpread((double)18.0F, (double)2.0F, (double)18.0F).setIgnoreRange(true);
               config2.createInstance().setParticle(ParticleInit.EXPLOSION_LAVENDER).setSpread((double)18.0F, (double)2.0F, (double)18.0F).setIgnoreRange(true);
               IParticleSpawner.spawnParticle(this.field_70170_p, config1, this.field_70165_t, this.field_70163_u + (double)1.5F, this.field_70161_v);
               IParticleSpawner.spawnParticle(this.field_70170_p, config2, this.field_70165_t, this.field_70163_u + (double)1.5F, this.field_70161_v);
            } else if (tickOffset % 10 == 0) {
               this.func_184185_a(SoundInit.CHARGING_POWER, 1.2F + 0.1F * (float)MathHelper.func_76141_d((float)(tickOffset / 10)), 0.6F + 0.2F * (float)MathHelper.func_76141_d((float)(tickOffset / 10)));
               CustomParticleConfig config1 = new CustomParticleConfig();
               config1.createInstance().setParticle(ParticleInit.PLASMA_RIFT).setSpread((double)3.0F, (double)1.0F, (double)3.0F).setCount(8).setIgnoreRange(true);
               IParticleSpawner.spawnParticle(this.field_70170_p, config1, this.field_70165_t, this.field_70163_u, this.field_70161_v);
            }
         }
      }

   }

   protected float func_189749_co() {
      return 1.25F;
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.KALIKOS_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.KALIKOS_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.KALIKOS_AMBIENT;
   }

   protected String primeName() {
      return "Kalikos";
   }

   protected Item primeDrop() {
      return ItemInit.deviantFragmentTL;
   }

   public boolean canBeDamaged(Entity attacker) {
      return !this.func_70090_H();
   }

   protected int numberOfLives() {
      return 40;
   }
}
