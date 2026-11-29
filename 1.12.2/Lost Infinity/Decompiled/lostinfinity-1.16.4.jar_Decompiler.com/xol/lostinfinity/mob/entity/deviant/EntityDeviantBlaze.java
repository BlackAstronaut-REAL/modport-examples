package xol.lostinfinity.mob.entity.deviant;

import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIWanderAvoidWater;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.mob.entity.base.EntityDeviantMob;
import xol.lostinfinity.projectile.entity.EntityDeviantFireball;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityDeviantBlaze extends EntityDeviantMob implements IMaxAttack {
   public EntityDeviantBlaze(World worldIn) {
      super(worldIn);
      this.func_70105_a(3.5F, 6.0F);
   }

   protected void func_184651_r() {
      this.field_70714_bg.func_75776_a(5, new EntityAIMoveTowardsRestriction(this, (double)1.0F));
      this.field_70714_bg.func_75776_a(7, new EntityAIWanderAvoidWater(this, (double)1.0F, 0.0F));
      this.field_70714_bg.func_75776_a(8, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
      this.field_70714_bg.func_75776_a(8, new EntityAILookIdle(this));
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, true, new Class[0]));
      this.field_70715_bh.func_75776_a(2, new EntityAINearestAttackableTarget(this, EntityPlayer.class, true));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)0.5F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.23F);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)600.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 4 - (this.getMutation() > 0 ? 2 : 0));
         return true;
      } else {
         return false;
      }
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.field_70173_aa % (80 - 10 * this.getMutation()) <= 20 && this.field_70173_aa % 10 == 0) {
         boolean did_shot = false;

         for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_72314_b((double)30.0F, (double)30.0F, (double)30.0F))) {
            if (!near_pl.func_184812_l_() && !this.field_70170_p.field_72995_K) {
               Vec3d vec3d = this.func_70676_i(1.0F);
               double makeX = (this.func_174813_aQ().field_72340_a + this.func_174813_aQ().field_72336_d) / (double)2.0F;
               double makeY = this.field_70163_u + (double)(this.field_70131_O / 2.0F) + (double)0.5F;
               double makeZ = (this.func_174813_aQ().field_72339_c + this.func_174813_aQ().field_72334_f) / (double)2.0F;
               double d2 = near_pl.field_70165_t - makeX;
               double d3 = near_pl.func_174813_aQ().field_72338_b + (double)(near_pl.field_70131_O / 2.0F) - makeY;
               double d4 = near_pl.field_70161_v - makeZ;
               EntityDeviantFireball shot = new EntityDeviantFireball(this.field_70170_p, this, d2, d3, d4, 4, 0.5F);
               shot.field_70165_t = makeX;
               shot.field_70163_u = makeY;
               shot.field_70161_v = makeZ;
               this.field_70170_p.func_72838_d(shot);
               did_shot = true;
            }
         }

         if (did_shot) {
            this.func_184185_a(SoundEvents.field_187606_E, 2.0F, 0.5F + this.field_70146_Z.nextFloat());
         }
      }

   }

   protected SoundEvent func_184615_bR() {
      return SoundEvents.field_187600_C;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundEvents.field_187603_D;
   }

   protected SoundEvent func_184639_G() {
      return SoundEvents.field_187594_A;
   }

   protected Item playerInput() {
      return ItemInit.organicCalcium;
   }

   protected Item mutantOutput() {
      return ItemInit.prismaticCalcium;
   }

   protected boolean func_70692_ba() {
      int time = (int)(this.field_70170_p.func_72820_D() % 24000L);
      return time > 13000 && time < 18000;
   }

   public boolean func_70814_o() {
      return true;
   }

   public boolean func_70601_bi() {
      return this.field_70170_p.func_175659_aa() != EnumDifficulty.PEACEFUL;
   }

   protected ResourceLocation deviantDrop() {
      return LootTableRegistry.ENTITIES_DEVIANTBLAZE;
   }

   protected ResourceLocation superMutatedDrop() {
      return LootTableRegistry.ENTITIES_SUPERMUTANT_BLAZE;
   }
}
