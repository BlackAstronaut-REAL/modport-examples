package xol.lostinfinity.mob.entity.misc;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityImmaterial;
import xol.lostinfinity.mob.entity.base.EntityParticleTrojan;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class EntityNitroExplosion extends EntityImmaterial implements IMaxAttack {
   private boolean hasExploded = false;
   private static final int range = 5;
   private int numBlocks = 0;
   private EntityPlayer thrower = null;

   public void setThrower(EntityPlayer thrower) {
      this.thrower = thrower;
   }

   public EntityNitroExplosion(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.001F, 0.001F);
      this.func_184224_h(true);
      this.func_82142_c(true);
      this.func_189654_d(true);
   }

   public void setNumBlocks(int numBlocks) {
      this.numBlocks = numBlocks;
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.field_70170_p.field_72995_K && this.field_70173_aa >= 3 && this.field_70173_aa <= 5) {
         for(int i = 0; i < 3; ++i) {
            this.field_70170_p.func_175682_a(ParticleInit.NATURE_RING, true, this.field_70165_t - (double)1.0F + this.field_70146_Z.nextDouble() * (double)2.0F, this.field_70163_u + this.field_70146_Z.nextDouble(), this.field_70161_v - (double)1.0F + this.field_70146_Z.nextDouble() * (double)2.0F, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
         }
      }

      if (!this.field_70170_p.field_72995_K) {
         if (!this.hasExploded && this.field_70173_aa >= 2) {
            this.func_184185_a(SoundInit.GENERIC_WEAPON_5, 2.0F, 1.0F);
            this.explosion();
         }

         if (this.field_70173_aa >= 40) {
            this.func_70106_y();
         }
      }

   }

   private void explosion() {
      this.hasExploded = true;
      Entity attacker = this;

      for(EntityLivingBase target : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_72314_b((double)5.0F, (double)5.0F, (double)5.0F))) {
         if ((!(target instanceof EntityPlayer) || !((EntityPlayer)target).equals(this.thrower)) && !(target instanceof EntityParticleTrojan)) {
            IMaxAttack.dealTrueDamage(attacker, target, target.func_110138_aP() / 20.0F * (float)this.numBlocks);
            CustomParticleConfig config1 = new CustomParticleConfig();
            config1.createInstance().setParticle(ParticleInit.CLAW_MARKS).setSpread((double)4.0F, (double)1.0F, (double)4.0F).setCount(8).setIgnoreRange(true);
            IParticleSpawner.spawnParticle(this.field_70170_p, config1, target.field_70165_t, target.field_70163_u + (double)(target.field_70131_O / 2.0F), target.field_70161_v);
         }
      }

   }
}
