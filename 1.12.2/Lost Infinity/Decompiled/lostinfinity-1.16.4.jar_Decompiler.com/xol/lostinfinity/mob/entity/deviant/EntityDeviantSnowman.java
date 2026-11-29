package xol.lostinfinity.mob.entity.deviant;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import xol.lostinfinity.mob.entity.base.EntityDeviantMob;
import xol.lostinfinity.projectile.entity.EntityDeviantSnowball;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityDeviantSnowman extends EntityDeviantMob {
   public EntityDeviantSnowman(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.2F, 5.0F);
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.35);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)800.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 5);
         return true;
      } else {
         return false;
      }
   }

   protected SoundEvent func_184615_bR() {
      return SoundEvents.field_187801_fC;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundEvents.field_187803_fD;
   }

   protected SoundEvent func_184639_G() {
      return SoundEvents.field_187799_fB;
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      EntityLivingBase target = this.func_70638_az();
      if (!this.field_70170_p.field_72995_K && this.field_70173_aa % (8 - this.getMutation()) == 0 && this.field_70181_x > (double)0.0F) {
         for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_72314_b((double)24.0F, (double)24.0F, (double)24.0F))) {
            EntityDeviantSnowball shot = new EntityDeviantSnowball(this.field_70170_p, this);
            double d0 = near_pl.field_70165_t - this.field_70165_t;
            double d1 = near_pl.func_174813_aQ().field_72338_b + (double)(near_pl.field_70131_O / 6.0F) - shot.field_70163_u;
            double d2 = near_pl.field_70161_v - this.field_70161_v;
            double d3 = (double)MathHelper.func_76133_a(d0 * d0 + d2 * d2);
            shot.func_70186_c(d0, d1 + d3 * (double)0.2F, d2, 2.0F, 0.0F);
            this.field_70170_p.func_72838_d(shot);
         }

         this.func_184185_a(SoundEvents.field_187797_fA, 1.0F, 1.0F);
      }

      if (this.field_70173_aa % 60 == 0 && this.func_70638_az() != null && this.func_70638_az() instanceof EntityLivingBase) {
         EntityLivingBase pl = this.func_70638_az();
         this.func_70024_g((pl.field_70165_t - this.field_70165_t) * 0.145, 2.2, (pl.field_70161_v - this.field_70161_v) * 0.145);
         this.field_70133_I = true;
      }

   }

   protected ResourceLocation deviantDrop() {
      return LootTableRegistry.ENTITIES_DEVIANTSNOWMAN;
   }

   protected ResourceLocation superMutatedDrop() {
      return LootTableRegistry.ENTITIES_SUPERMUTANT_SNOWMAN;
   }
}
