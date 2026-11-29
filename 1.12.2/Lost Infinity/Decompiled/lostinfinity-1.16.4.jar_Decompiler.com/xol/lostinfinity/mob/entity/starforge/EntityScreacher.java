package xol.lostinfinity.mob.entity.starforge;

import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.ai.EntityAIFloatAttack;
import xol.lostinfinity.mob.entity.base.EntityFloatingBase;
import xol.lostinfinity.projectile.entity.EntitySonicAttack;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityScreacher extends EntityFloatingBase implements IMaxAttack {
   public EntityScreacher(World worldIn) {
      super(worldIn);
      this.func_70105_a(6.0F, 3.0F);
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)10000.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K && !this.field_70128_L) {
         this.func_70606_j(this.func_110138_aP());
      }

      if (this.field_70173_aa % 20 == 0) {
         boolean did_shot = false;

         for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_72314_b((double)45.0F, (double)45.0F, (double)45.0F))) {
            if (!near_pl.func_184812_l_() && !this.field_70170_p.field_72995_K) {
               Vec3d vec3d = this.func_70676_i(1.0F);
               double makeX = (this.func_174813_aQ().field_72340_a + this.func_174813_aQ().field_72336_d) / (double)2.0F;
               double makeY = this.field_70163_u + (double)(this.field_70131_O / 2.0F) + (double)0.5F;
               double makeZ = (this.func_174813_aQ().field_72339_c + this.func_174813_aQ().field_72334_f) / (double)2.0F;
               double d2 = near_pl.field_70165_t - makeX;
               double d3 = near_pl.func_174813_aQ().field_72338_b + (double)(near_pl.field_70131_O / 2.0F) - makeY;
               double d4 = near_pl.field_70161_v - makeZ;
               EntitySonicAttack shot = new EntitySonicAttack(this.field_70170_p, this);
               shot.func_70186_c(d2, d3, d4, 2.0F, 0.0F);
               this.field_70170_p.func_72838_d(shot);
               did_shot = true;
            }
         }

         if (did_shot) {
            this.func_184185_a(SoundInit.STARFORGE_SCREACHER_ATTACK, 2.0F, 0.5F + this.field_70146_Z.nextFloat());
         }
      }

   }

   protected SoundEvent func_184615_bR() {
      return null;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return null;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.STARFORGE_SCREACHER_AMBIENT;
   }

   protected boolean func_70692_ba() {
      return false;
   }

   public int func_70641_bl() {
      return 1;
   }

   public boolean func_70601_bi() {
      return this.field_70170_p.func_175659_aa() != EnumDifficulty.PEACEFUL;
   }

   protected EntityAIFloatAttack createShootAI() {
      return null;
   }
}
