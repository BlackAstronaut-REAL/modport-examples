package xol.lostinfinity.mob.entity.cthulhu;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class EntityCthulhuCloud extends AbstractCthulhuMinion {
   public EntityCthulhuCloud(World worldIn) {
      super(worldIn);
      this.func_189654_d(true);
      this.func_184224_h(true);
   }

   protected void func_184651_r() {
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         this.func_70015_d(0);
         if (this.field_70173_aa % 4 == 1) {
            EnumParticleTypes type = ParticleInit.CLOUD_GREEN;
            if (this.field_70146_Z.nextBoolean()) {
               type = ParticleInit.CLOUD_PURPLE;
            }

            CustomParticleConfig config = new CustomParticleConfig();
            config.createInstance().setSpread((double)3.5F, (double)1.25F, (double)3.5F).setParticle(type).setCount(50).setIgnoreRange(true);
            IParticleSpawner.spawnParticle(this.field_70170_p, config, this.field_70165_t, this.field_70163_u, this.field_70161_v);
         }

         if (this.field_70173_aa % 20 == 1) {
            for(EntityLivingBase entity : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_186662_g((double)3.0F))) {
               if (entity != this.owner && !(entity instanceof ICthulhuMinion)) {
                  IMaxAttack.dealTrueDamage(this, entity, entity.func_110138_aP() * 0.25F);
                  entity.func_70690_d(new PotionEffect(PotionInit.PLAGUE, 100, 3));
                  entity.func_70690_d(new PotionEffect(PotionInit.CONTAGIOUS, 100, 3));
                  this.field_70170_p.func_184133_a((EntityPlayer)null, entity.func_180425_c(), this.randomWhisper(this.field_70146_Z.nextInt(5)), SoundCategory.PLAYERS, 1.5F, 0.6F + 0.4F * this.field_70146_Z.nextFloat());
               }
            }
         }

         if (this.func_70638_az() != null && this.func_70638_az().field_70128_L) {
            this.func_70624_b((EntityLivingBase)null);
         }

         if (this.func_70638_az() != null) {
            EntityLivingBase target = this.func_70638_az();
            this.field_70159_w = (target.field_70165_t - this.field_70165_t) / (double)25.0F;
            this.field_70181_x = (target.field_70163_u - this.field_70163_u) / (double)25.0F;
            this.field_70179_y = (target.field_70161_v - this.field_70161_v) / (double)25.0F;
            this.field_70133_I = true;
         } else if (this.field_70173_aa % 40 == 1 && this.field_70146_Z.nextBoolean()) {
            this.field_70159_w = (double)((this.field_70146_Z.nextFloat() - 0.5F) * 0.75F);
            this.field_70181_x = (double)((this.field_70146_Z.nextFloat() - 0.5F) * 0.75F);
            this.field_70179_y = (double)((this.field_70146_Z.nextFloat() - 0.5F) * 0.75F);
            this.field_70133_I = true;
         }

         if (this.field_70173_aa == 300) {
            this.func_70106_y();
         }

      }
   }

   private SoundEvent randomWhisper(int i) {
      switch (i) {
         case 0:
            return SoundInit.WHISPER_1;
         case 1:
            return SoundInit.WHISPER_2;
         case 2:
            return SoundInit.WHISPER_3;
         case 3:
            return SoundInit.WHISPER_4;
         case 4:
            return SoundInit.WHISPER_5;
         default:
            return SoundInit.WHISPER_5;
      }
   }
}
