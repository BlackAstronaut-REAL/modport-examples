package xol.lostinfinity.mob.entity.labyrinth;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntitySentry extends EntityMultipleLives implements IMaxAttack {
   public EntitySentry(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.75F, 1.75F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         if (entity instanceof EntityLivingBase) {
            EntityLivingBase target = (EntityLivingBase)entity;
            if (target.func_70644_a(PotionInit.SHOCKED)) {
               IMaxAttack.dealTrueDamage(this, target, target.func_110138_aP() * 0.5F);
            } else {
               IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 2);
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K && this.field_70173_aa % 120 == 0) {
         this.func_184185_a(SoundInit.SENTRY_ABILITY, 1.0F, 0.8F + 0.4F * this.field_70146_Z.nextFloat());

         for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_186662_g((double)5.0F))) {
            near_pl.func_70690_d(new PotionEffect(PotionInit.SHOCKED, 100));
            CustomParticleConfig config1 = new CustomParticleConfig();
            config1.createInstance().setParticle(ParticleInit.ZAP).setSpread((double)3.0F, (double)1.0F, (double)3.0F).setCount(5).setIgnoreRange(true);
            IParticleSpawner.spawnParticle(this.field_70170_p, config1, this.field_70165_t, this.field_70163_u + (double)(this.field_70131_O / 2.0F), this.field_70161_v);
         }
      }

   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)10000.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.22);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.SENTRY_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.SENTRY_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.SENTRY_AMBIENT;
   }

   protected int numberOfLives() {
      return 5;
   }

   protected ResourceLocation func_184647_J() {
      return this.field_70146_Z.nextInt(7) == 0 ? LootTableRegistry.LABYRINTH_BOTTOM : null;
   }
}
