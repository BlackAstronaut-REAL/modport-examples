package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class EntityFirePellet extends EntityBaseThrowable {
   public EntityFirePellet(World par1World) {
      super(par1World);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntityFirePellet(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
   }

   public EntityFirePellet(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         CustomParticleConfig config1 = new CustomParticleConfig();
         config1.createInstance().setParticle(ParticleInit.FLAME_MEDIUM).setSpread((double)1.0F, (double)1.0F, (double)1.0F).setCount(9).setIgnoreRange(true);
         IParticleSpawner.spawnParticle(this.field_70170_p, config1, this.field_70165_t, this.field_70163_u + (double)1.0F, this.field_70161_v);
         this.func_184185_a(SoundInit.GENERIC_WEAPON_6, 1.0F, 0.8F + 0.4F * this.field_70146_Z.nextFloat());

         for(EntityPlayer target : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_72314_b((double)2.0F, (double)2.0F, (double)2.0F))) {
            if (IMaxAttack.dealMaxHealth(this, target, 2).didSuccessfulHit()) {
               target.func_70690_d(new PotionEffect(PotionInit.BLIGHTED, 200));
            }
         }

         this.func_70106_y();
      }

   }

   protected float func_70185_h() {
      return 0.2F;
   }
}
