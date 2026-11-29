package xol.lostinfinity.mob.entity.deviant;

import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.mob.entity.base.EntityDeviantMob;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityDeviantMagmacube extends EntityDeviantMob implements IMaxAttack {
   public EntityDeviantMagmacube(World worldIn) {
      super(worldIn);
      this.func_70105_a(4.0F, 4.0F);
      this.func_189654_d(true);
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)0.5F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.35);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)1200.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 4 - this.getMutation());
         return true;
      } else {
         return false;
      }
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.field_70173_aa % (40 - 8 * this.getMutation()) == 0) {
         this.func_70024_g((double)0.0F, (double)1.0F + 0.2 * (double)this.getMutation(), (double)0.0F);
         this.func_184185_a(SoundEvents.field_187762_di, 1.0F, 0.5F + this.field_70146_Z.nextFloat());
      }

      this.field_70181_x -= 0.08 + 0.03 * (double)this.getMutation();
      float scl = 2.5F + MathHelper.func_76126_a((float)this.field_70173_aa * (0.1F + 0.1F * (float)this.getMutation()));
      this.func_70105_a(scl, scl);
   }

   public void func_180430_e(float distance, float damageMultiplier) {
      if (!this.field_70170_p.field_72995_K) {
         for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_72314_b((double)10.0F, (double)10.0F, (double)10.0F))) {
            if (!near_pl.func_184812_l_()) {
               near_pl.func_70024_g(Math.signum(this.field_70165_t - near_pl.field_70165_t) * (double)0.5F, Math.signum(this.field_70163_u - near_pl.field_70163_u) * (double)0.5F, Math.signum(this.field_70161_v - near_pl.field_70161_v) * (double)0.5F);
               near_pl.field_70133_I = true;
            }
         }

         ((WorldServer)this.field_70170_p).func_175739_a(EnumParticleTypes.SWEEP_ATTACK, this.field_70165_t, this.field_70163_u, this.field_70161_v, 5, ((double)-0.5F + this.field_70146_Z.nextDouble()) * (double)3.0F, 0.3, ((double)-0.5F + this.field_70146_Z.nextDouble()) * (double)3.0F, (double)0.15F, new int[0]);
      }

   }

   protected SoundEvent func_184615_bR() {
      return SoundEvents.field_187758_dg;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundEvents.field_187760_dh;
   }

   protected SoundEvent func_184639_G() {
      return SoundEvents.field_187764_dj;
   }

   public void updateSupermutationAI() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.35 + 0.07 * (double)this.getMutation());
   }

   protected Item playerInput() {
      return ItemInit.slipperyIngot;
   }

   protected Item mutantOutput() {
      return ItemInit.unstableIngot;
   }

   protected ResourceLocation deviantDrop() {
      return LootTableRegistry.ENTITIES_DEVIANTMAGMACUBE;
   }

   protected ResourceLocation superMutatedDrop() {
      return LootTableRegistry.ENTITIES_SUPERMUTANT_MAGMACUBE;
   }
}
