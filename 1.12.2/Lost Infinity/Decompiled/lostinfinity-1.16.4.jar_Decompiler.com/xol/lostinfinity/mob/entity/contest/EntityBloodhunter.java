package xol.lostinfinity.mob.entity.contest;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import xol.lostinfinity.init.DimensionInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.ai.IBasicAI;
import xol.lostinfinity.mob.entity.contest.controller.EntityControllerHunters;
import xol.lostinfinity.projectile.entity.EntityBloodhunterBlast;
import xol.lostinfinity.util.coordinates.ContestCoordinates;

public class EntityBloodhunter extends EntityMob implements IBasicAI {
   private boolean ranged = false;

   public EntityBloodhunter(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.5F, 2.2F);
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)0.5F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.4);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)10000.0F);
   }

   public void setRanged() {
      this.ranged = true;
   }

   protected void func_184651_r() {
      this.initBasicTasks(this);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null && !this.field_70170_p.field_72995_K) {
         if (this.field_70170_p.field_73011_w.func_186058_p() == DimensionInit.grandmasterOutpost && this.func_70638_az() instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer)this.func_70638_az();

            for(EntityControllerHunters search_cont : this.field_70170_p.func_72872_a(EntityControllerHunters.class, this.getArenaAABB())) {
               search_cont.removePlayer(player);
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa % 10 == 0 && this.func_70638_az() == null) {
            float closest = 99999.0F;
            EntityPlayer close_pl = null;

            for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_72314_b((double)12.0F, (double)12.0F, (double)12.0F))) {
               if (!near_pl.func_70093_af() && (near_pl.field_70159_w != (double)0.0F || near_pl.field_70179_y == (double)0.0F)) {
                  float test_dist = this.func_70032_d(near_pl);
                  if (close_pl == null || test_dist < closest) {
                     close_pl = near_pl;
                     closest = test_dist;
                  }
               }
            }

            if (close_pl != null) {
               this.func_70624_b(close_pl);
            }
         }

         if (this.ranged && this.field_70173_aa % 20 == 0 && this.func_70638_az() != null) {
            this.func_184185_a(SoundEvents.field_191255_dF, 1.0F, 0.5F + this.field_70146_Z.nextFloat());
            EntityLivingBase target = this.func_70638_az();
            EntityBloodhunterBlast shot = new EntityBloodhunterBlast(this.field_70170_p, this);
            double d0 = target.field_70165_t - this.field_70165_t;
            double d1 = target.func_174813_aQ().field_72338_b + (double)(target.field_70131_O / 6.0F) - shot.field_70163_u;
            double d2 = target.field_70161_v - this.field_70161_v;
            double d3 = (double)MathHelper.func_76133_a(d0 * d0 + d2 * d2);
            shot.func_70186_c(d0, d1 + d3 * (double)0.2F, d2, 2.0F, 0.0F);
            this.field_70170_p.func_72838_d(shot);
         }
      }

   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.STARFORGE_CRAWKER_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.STARFORGE_CRAWKER_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.STARFORGE_CRAWKER_AMBIENT;
   }

   protected boolean func_70692_ba() {
      return false;
   }

   public boolean func_70814_o() {
      return true;
   }

   protected AxisAlignedBB getArenaAABB() {
      return ContestCoordinates.huntersArenaAABB();
   }
}
