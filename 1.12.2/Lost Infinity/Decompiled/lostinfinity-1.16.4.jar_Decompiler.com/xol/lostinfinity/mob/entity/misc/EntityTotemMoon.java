package xol.lostinfinity.mob.entity.misc;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.projectile.entity.EntityGenericBomb;

public class EntityTotemMoon extends EntityLiving {
   private EntityPlayer owner = null;
   private int timer = 150;

   public EntityTotemMoon(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.0F, 1.0F);
      this.func_184224_h(true);
   }

   public void setOwner(EntityPlayer play) {
      this.owner = play;
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)3000.0F);
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      if (!this.field_70170_p.field_72995_K) {
         if (this.timer >= 40 && this.timer % 40 == 0 || this.timer <= 40 && this.timer % 10 == 0) {
            double x0 = this.field_70165_t;
            double y0 = this.field_70163_u + (double)0.5F;
            double z0 = this.field_70161_v;
            double radius = (double)5.0F;

            for(float angle = 0.0F; (double)angle <= (Math.PI * 2D); angle = (float)((double)angle + (Math.PI / 8D))) {
               EntityGenericBomb shot = new EntityGenericBomb(this.field_70170_p);
               shot.func_70107_b(x0, y0, z0);
               double velocity_x = (double)0.06F * radius * Math.cos((double)angle);
               double velocity_z = (double)0.06F * radius * Math.sin((double)angle);
               shot.setThrower(this);
               shot.calculateVelocity(velocity_x, (double)0.8F, velocity_z);
               this.field_70170_p.func_72838_d(shot);
            }

            this.func_184185_a(SoundInit.GENERIC_WEAPON_7, 1.0F, 1.0F);
         }

         if (this.timer <= 0) {
            this.func_70106_y();
         }

         --this.timer;
      }

   }
}
