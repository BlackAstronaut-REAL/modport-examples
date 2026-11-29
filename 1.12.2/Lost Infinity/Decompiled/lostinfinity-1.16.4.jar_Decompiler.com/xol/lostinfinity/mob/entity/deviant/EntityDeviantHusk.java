package xol.lostinfinity.mob.entity.deviant;

import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import xol.lostinfinity.mob.entity.base.EntityDeviantMob;
import xol.lostinfinity.mob.entity.misc.EntitySandAttack;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityDeviantHusk extends EntityDeviantMob {
   public EntityDeviantHusk(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.0F, 3.9F);
   }

   public boolean func_180427_aV() {
      return true;
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.22);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)4000.0F);
   }

   protected SoundEvent func_184615_bR() {
      return SoundEvents.field_190023_cJ;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundEvents.field_190024_cK;
   }

   protected SoundEvent func_184639_G() {
      return SoundEvents.field_190022_cI;
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealTrueDamage(this, this.func_70638_az(), this.func_70638_az().func_110138_aP() * (0.5F + 0.2F * (float)this.getMutation()));
         return true;
      } else {
         return false;
      }
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K && this.field_70173_aa % (30 - this.getMutation() * 5) == 0) {
         for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_186662_g((double)30.0F))) {
            int yOffset = 1;
            boolean canRun = true;

            while(this.field_70170_p.func_175623_d(near_pl.func_180425_c().func_177982_a(0, yOffset, 0)) && canRun) {
               ++yOffset;
               if (yOffset == 35) {
                  canRun = false;
               }
            }

            EntitySandAttack attack = new EntitySandAttack(this.field_70170_p);
            attack.func_70107_b(near_pl.field_70165_t, near_pl.field_70163_u + (double)yOffset, near_pl.field_70161_v);
            this.field_70170_p.func_72838_d(attack);
         }
      }

   }

   protected ResourceLocation deviantDrop() {
      return LootTableRegistry.ENTITIES_DEVIANTHUSK;
   }

   protected ResourceLocation superMutatedDrop() {
      return LootTableRegistry.ENTITIES_SUPERMUTANT_HUSK;
   }
}
