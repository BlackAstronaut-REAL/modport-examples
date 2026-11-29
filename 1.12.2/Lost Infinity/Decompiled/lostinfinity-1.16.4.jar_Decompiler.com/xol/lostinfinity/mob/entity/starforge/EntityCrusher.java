package xol.lostinfinity.mob.entity.starforge;

import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityCrusher extends EntityMultipleLives implements IMaxAttack {
   private float speed = 0.0F;
   private boolean movingUpwards = true;
   private int timer = 100;

   public EntityCrusher(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.2F, 2.5F);
      this.func_189654_d(true);
   }

   protected void func_184651_r() {
   }

   protected void func_82167_n(Entity entityIn) {
      if (entityIn instanceof EntityPlayer && this.field_70173_aa % 5 == 0) {
         EntityPlayer play = (EntityPlayer)entityIn;
         if (!play.func_184812_l_()) {
            IMaxAttack.dealMaxHealth(this, play, 3);
         }
      }

      entityIn.func_70108_f(this);
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa % this.timer == 0) {
            this.reverseDirection();
         }

         if (this.speed < 0.5F) {
            this.speed += 0.02F;
         }

         if (this.movingUpwards) {
            this.field_70181_x = (double)this.speed;
         } else {
            this.field_70181_x = (double)(-this.speed);
         }

         this.field_70133_I = true;
      }

   }

   private void reverseDirection() {
      this.movingUpwards = !this.movingUpwards;
      this.speed = 0.0F;
      this.timer = 80 + this.field_70146_Z.nextInt(60);
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)1000.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.25F);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.CRUSHER_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.CRUSHER_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.CRUSHER_DEATH;
   }

   protected int numberOfLives() {
      return 3;
   }

   public boolean func_70601_bi() {
      return this.field_70170_p.func_175659_aa() != EnumDifficulty.PEACEFUL;
   }

   protected ResourceLocation func_184647_J() {
      return LootTableRegistry.ENTITIES_CRUSHER;
   }
}
