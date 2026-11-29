package xol.lostinfinity.mob.entity.starforge;

import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.ai.IBasicAI;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.mob.entity.base.IConditionalDamage;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityLeer extends EntityMultipleLives implements IMaxAttack, IBasicAI, IConditionalDamage {
   private static final DataParameter<Boolean> REVEALED;
   private int revealedTimer = 200;
   private float revealedAlph = 0.0F;

   public EntityLeer(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.2F, 2.2F);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(REVEALED, false);
   }

   public boolean isRevealed() {
      return (Boolean)this.field_70180_af.func_187225_a(REVEALED);
   }

   public void setRevealed(boolean rev) {
      this.field_70180_af.func_187227_b(REVEALED, rev);
   }

   public float getAlpha() {
      return this.revealedAlph;
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 3);
         if (!this.isRevealed() && entity instanceof EntityPlayer) {
            entity.func_145747_a(new TextComponentString(TextFmt.Light_Purple + "You feel something scratch you."));
         }

         return true;
      } else {
         return false;
      }
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         if (this.isRevealed()) {
            --this.revealedTimer;
            if (this.revealedTimer == 0) {
               this.setRevealed(false);
            }
         } else {
            this.revealedTimer = 200;
         }
      } else if (this.isRevealed()) {
         if (this.revealedAlph < 1.0F) {
            this.revealedAlph += 0.02F;
         }
      } else if (this.revealedAlph > 0.0F) {
         this.revealedAlph -= 0.02F;
      }

   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)1000.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.25F);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.LEER_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.LEER_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.LEER_AMBIENT;
   }

   protected int numberOfLives() {
      return 3;
   }

   protected ResourceLocation func_184647_J() {
      return LootTableRegistry.ENTITIES_LEER;
   }

   public boolean canBeDamaged(Entity attacker) {
      return this.isRevealed();
   }

   static {
      REVEALED = EntityDataManager.func_187226_a(EntityLeer.class, DataSerializers.field_187198_h);
   }
}
