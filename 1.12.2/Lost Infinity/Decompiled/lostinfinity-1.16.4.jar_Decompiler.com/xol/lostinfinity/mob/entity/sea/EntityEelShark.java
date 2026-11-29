package xol.lostinfinity.mob.entity.sea;

import java.util.Arrays;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityEelShark extends EntitySeaCreature {
   public EntityEelShark(World worldIn) {
      super(worldIn);
      this.func_70105_a(3.0F, 3.0F);
      this.rawFlySpeed = 0.95F;
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 1, Arrays.asList("Aquatic"));
         return true;
      } else {
         return false;
      }
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.EELSHARK_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.EELSHARK_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.EELSHARK_AMBIENT;
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         if (this.func_70638_az() != null) {
            EntityLivingBase target = this.func_70638_az();
            this.func_70605_aq().func_75642_a(target.field_70165_t, target.field_70163_u, target.field_70161_v, (double)1.0F);
         }

         if (this.field_70173_aa % 100 == 20) {
            this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.ELECTRIC_SHOCK, SoundCategory.HOSTILE, 1.75F, 0.8F + this.field_70146_Z.nextFloat() * 0.4F);

            for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_72314_b((double)8.0F, (double)8.0F, (double)8.0F))) {
               near_pl.func_70690_d(new PotionEffect(PotionInit.NULLIFIED, 300));
            }

            for(int i = 0; i < 3; ++i) {
               CustomParticleConfig config1 = new CustomParticleConfig();
               config1.setCount(3);
               config1.createInstance().setParticle(ParticleInit.ELECTRIC_EXPLOSION_BLUE).setSpread((double)2.0F, (double)1.0F, (double)2.0F).setIgnoreRange(true);
               config1.createInstance().setParticle(ParticleInit.ELECTRIC_EXPLOSION_YELLOW).setSpread((double)2.0F, (double)1.0F, (double)2.0F).setIgnoreRange(true);
               IParticleSpawner.spawnParticle(this.field_70170_p, config1, this.field_70165_t, this.field_70163_u + (double)(this.field_70131_O / 2.0F), this.field_70161_v);
            }
         }
      }

   }

   private double getROD(int multi) {
      return ((double)-0.5F + this.field_70146_Z.nextDouble()) * (double)multi;
   }

   protected int numberOfLives() {
      return 25;
   }

   protected ResourceLocation func_184647_J() {
      return LootTableRegistry.ENTITIES_EELSHARK;
   }
}
