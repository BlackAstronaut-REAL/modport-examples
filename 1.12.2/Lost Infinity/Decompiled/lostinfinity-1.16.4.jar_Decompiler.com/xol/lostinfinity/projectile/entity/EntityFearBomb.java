package xol.lostinfinity.projectile.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityParticleTrojan;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class EntityFearBomb extends EntityBaseThrowable {
   private boolean splitting = false;

   public EntityFearBomb(World par1World) {
      super(par1World);
   }

   public EntityFearBomb(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
   }

   public EntityFearBomb(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
   }

   public void setSplitting() {
      this.splitting = true;
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         UUID thrower_uuid = null;
         if (this.func_85052_h() != null) {
            thrower_uuid = this.func_85052_h().func_110124_au();
         }

         List<EntityLivingBase> caughtCreatures = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_72314_b((double)4.0F, (double)4.0F, (double)4.0F));
         List<EntityLivingBase> damageableCreatures = new ArrayList();

         for(EntityLivingBase creature : caughtCreatures) {
            if (!(creature instanceof EntityParticleTrojan) && !creature.equals(this.func_85052_h())) {
               damageableCreatures.add(creature);
            }
         }

         for(EntityLivingBase target : damageableCreatures) {
            if (!target.func_110124_au().equals(thrower_uuid)) {
               IMaxAttack.dealMaxHealth(this, target, 10, (float)(4 + 3 * (damageableCreatures.size() - 1)));
            }
         }

         CustomParticleConfig config1 = new CustomParticleConfig();
         config1.createInstance().setParticle(ParticleInit.EXPLOSION_RING).setSpread((double)2.0F, (double)1.0F, (double)2.0F).setCount(3).setIgnoreRange(true);
         IParticleSpawner.spawnParticle(this.field_70170_p, config1, this.field_70165_t, this.field_70163_u, this.field_70161_v);
         this.func_184185_a(SoundInit.GENERIC_WEAPON_6, 1.0F, 0.8F + 0.4F * this.field_70146_Z.nextFloat());
         this.func_70106_y();
      }

   }

   protected float func_70185_h() {
      return 0.05F;
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70170_p.field_72995_K) {
         for(int i = 0; i < 2; ++i) {
            this.field_70170_p.func_175688_a(ParticleInit.FLAME_LARGE, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70146_Z.nextDouble(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
         }
      } else if (!this.field_70128_L && this.splitting && this.field_70173_aa >= 15 && this.func_85052_h() != null) {
         for(int i = 0; i < 12; ++i) {
            EntityFearBomb split = new EntityFearBomb(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v);
            split.setThrower(this.func_85052_h());
            split.func_70186_c(this.field_70159_w, this.field_70181_x, this.field_70179_y, 1.5F, 20.0F);
            this.field_70170_p.func_72838_d(split);
         }

         this.func_184185_a(SoundInit.GENERIC_POP, 1.5F, 1.0F);
         this.func_70106_y();
      }

   }
}
