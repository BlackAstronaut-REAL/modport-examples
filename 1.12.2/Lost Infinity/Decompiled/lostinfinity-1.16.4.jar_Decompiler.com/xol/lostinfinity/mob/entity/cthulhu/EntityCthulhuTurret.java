package xol.lostinfinity.mob.entity.cthulhu;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.projectile.cthulhu.EntityCthulhuTurretBullet;

public class EntityCthulhuTurret extends AbstractCthulhuMinion {
   public EntityCthulhuTurret(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.0F, 1.5F);
   }

   protected void func_184651_r() {
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.func_110143_aJ() <= 0.0F && this.didDeathAction()) {
         this.func_70106_y();
      }

      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa % 4 == 0 && this.field_70122_E) {
            EntityPlayer player = this.findClosestPlayer();
            if (player == null) {
               return;
            }

            EntityCthulhuTurretBullet bullet = new EntityCthulhuTurretBullet(this.field_70170_p);
            bullet.setThrower(this);
            bullet.setSecondaryThrower(this.owner);
            bullet.func_70107_b(this.field_70165_t, this.field_70163_u + (double)2.0F, this.field_70161_v);
            bullet.func_70186_c(player.field_70165_t - bullet.field_70165_t, player.field_70163_u + (double)1.0F - bullet.field_70163_u, player.field_70161_v - bullet.field_70161_v, 2.0F, 0.0F);
            this.field_70170_p.func_72838_d(bullet);

            for(EntityPlayer contender : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_186662_g((double)7.0F))) {
               this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.LASER_WEAPON_7, SoundCategory.HOSTILE, 1.0F, 1.0F);
            }
         }

      }
   }

   protected boolean func_70692_ba() {
      return false;
   }

   public boolean func_70097_a(DamageSource source, float amount) {
      return source != DamageSource.field_76379_h && super.func_70097_a(source, amount);
   }

   private EntityPlayer findClosestPlayer() {
      double dist = (double)2304.0F;
      EntityPlayer closest = null;

      for(EntityPlayer player : this.field_70170_p.func_73046_m().func_184103_al().func_181057_v()) {
         double d = player.func_70068_e(this);
         if (dist > d) {
            dist = d;
            closest = player;
         }
      }

      return closest;
   }
}
