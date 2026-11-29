package xol.lostinfinity.mob.entity.misc;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class EntityUnstableRift extends EntityBaseRift implements IMaxAttack {
   private EntityPlayer owner = null;

   public EntityUnstableRift(World worldIn) {
      super(worldIn);
   }

   public void setOwner(EntityPlayer play) {
      this.owner = play;
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70159_w = (double)0.0F;
      this.field_70181_x = (double)0.0F;
      this.field_70179_y = (double)0.0F;
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa >= 120) {
            CustomParticleConfig config1 = new CustomParticleConfig();
            config1.createInstance().setParticle(ParticleInit.ION_BLAST).setSpread((double)6.0F, (double)4.0F, (double)6.0F).setCount(10).setIgnoreRange(true);
            CustomParticleConfig config2 = new CustomParticleConfig();
            config2.createInstance().setParticle(ParticleInit.EXPLOSION_LAVENDER).setSpread((double)5.0F, (double)1.0F, (double)5.0F).setCount(10).setIgnoreRange(true);
            IParticleSpawner.spawnParticle(this.field_70170_p, config1, this.field_70165_t, this.field_70163_u, this.field_70161_v);
            IParticleSpawner.spawnParticle(this.field_70170_p, config2, this.field_70165_t, this.field_70163_u, this.field_70161_v);
            this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.GENERIC_WEAPON_4, SoundCategory.PLAYERS, 1.0F, 0.9F + this.field_70146_Z.nextFloat() * 0.2F);

            for(EntityLivingBase target : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_72314_b((double)20.0F, (double)20.0F, (double)20.0F))) {
               if (!target.equals(this.owner) && !target.func_110124_au().equals(this.func_110124_au())) {
                  IMaxAttack.dealMaxHealth(this, target, 1, 1.0F);
               }
            }

            this.func_70106_y();
         }
      } else if (this.field_70146_Z.nextInt(2) == 0) {
         this.field_70170_p.func_175682_a(ParticleInit.FLAME_MEDIUM, true, this.field_70165_t + this.getROD(8), this.field_70163_u + (double)2.0F, this.field_70161_v + this.getROD(8), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
      }

   }
}
