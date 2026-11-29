package xol.lostinfinity.mob.entity.misc;

import java.util.UUID;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityOwnable;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityImmaterial;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class EntityStormBomb extends EntityImmaterial implements IMaxAttack {
   private UUID creator_UUID = null;

   public EntityStormBomb(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.25F, 0.25F);
      this.func_189654_d(false);
   }

   public void setCreator(UUID uuid) {
      this.creator_UUID = uuid;
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K && this.field_70173_aa >= 3 && !this.field_70128_L) {
         this.explosionEffect();
      }

   }

   public void explosionEffect() {
      if (this.creator_UUID != null) {
         CustomParticleConfig config1 = new CustomParticleConfig();
         config1.setCount(3);
         config1.createInstance().setParticle(ParticleInit.ELECTRIC_EXPLOSION_BLUE).setSpread((double)2.0F, (double)1.0F, (double)2.0F).setIgnoreRange(true);
         config1.createInstance().setParticle(ParticleInit.ELECTRIC_EXPLOSION_YELLOW).setSpread((double)2.0F, (double)1.0F, (double)2.0F).setIgnoreRange(true);
         IParticleSpawner.spawnParticle(this.field_70170_p, config1, this.field_70165_t, this.field_70163_u, this.field_70161_v);
         this.func_184185_a(SoundInit.GENERIC_WEAPON_13, 1.0F, 0.7F + 0.6F * this.field_70146_Z.nextFloat());

         for(EntityLivingBase target : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_72314_b((double)5.0F, (double)3.0F, (double)5.0F))) {
            if (!target.func_110124_au().equals(this.creator_UUID) && (!(target instanceof IEntityOwnable) || ((IEntityOwnable)target).func_184753_b() == null || !((IEntityOwnable)target).func_184753_b().equals(this.creator_UUID))) {
               IMaxAttack.dealTrueDamage(this, target, target.func_110138_aP() * 0.5F);
            }
         }
      }

      this.func_70106_y();
   }
}
