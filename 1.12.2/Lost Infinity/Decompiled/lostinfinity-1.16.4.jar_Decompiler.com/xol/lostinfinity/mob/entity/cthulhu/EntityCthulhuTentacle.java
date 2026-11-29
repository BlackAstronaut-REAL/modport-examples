package xol.lostinfinity.mob.entity.cthulhu;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;
import xol.lostinfinity.common.events.EventsClientRender;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.util.animation.client.AnimationHandler;
import xol.lostinfinity.util.animation.client.AnimationProperty;
import xol.lostinfinity.util.animation.entity.IXolAnimated;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityCthulhuTentacle extends AbstractCthulhuMinion implements IXolAnimated {
   private static final DataParameter<Float> SIZE;
   private static final DataParameter<Boolean> INVERTED;
   private static final double ATTACK_COOLDOWN = (double)400.0F;
   private final AnimationHandler handler = new AnimationHandler();
   private final Map<Entity, Long> attackCooldown = new ConcurrentHashMap();

   public EntityCthulhuTentacle(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.5F * this.getSize(), 9.75F * this.getSize());
      this.func_189654_d(true);
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.livingUpdate();
   }

   protected void livingUpdate() {
      if (this.field_70173_aa > 280) {
         this.takeawayNumLives(this.getLivesCount() + 1);
      }

   }

   protected void func_70609_aI() {
      if (this.field_70170_p.field_72995_K) {
         this.field_70737_aN = 0;
         AnimationProperty property = (AnimationProperty)this.getAnimationHandler().getAnimations().get("death");
         if (property == null) {
            this.playAnimation("death", 0.5F);
         } else if (property.stopped) {
            this.field_70725_aQ = 19;
            super.func_70609_aI();
         }
      } else {
         super.func_70609_aI();
      }

   }

   protected void func_82167_n(Entity entityIn) {
      if (entityIn instanceof EntityPlayer) {
         EntityPlayer player = (EntityPlayer)entityIn;
         Long time = (Long)this.attackCooldown.get(player);
         if (time == null || (double)(System.currentTimeMillis() - time) >= (double)400.0F) {
            IMaxAttack.dealTrueDamage(this, player, player.func_110138_aP() * 0.5F);
            this.attackCooldown.put(entityIn, System.currentTimeMillis());
            this.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundInit.GENERIC_WHACK, SoundCategory.HOSTILE, 1.0F, 1.0F);
         }
      }

   }

   public boolean func_70067_L() {
      return false;
   }

   public boolean func_70104_M() {
      return false;
   }

   public void func_184206_a(DataParameter<?> key) {
      super.func_184206_a(key);
      if (SIZE.equals(key)) {
         this.func_70105_a(1.5F * this.getSize(), 9.75F * this.getSize());
      }

   }

   protected void func_184651_r() {
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(SIZE, 3.0F);
      this.field_70180_af.func_187214_a(INVERTED, true);
   }

   protected void doDamageTint() {
   }

   protected void damageTint() {
      super.doDamageTint();
   }

   protected boolean func_70692_ba() {
      return false;
   }

   public void onAddedToWorld() {
      super.onAddedToWorld();
      this.playAnimation("spawn", 0.5F);
      this.playAnimation("idle", 0.5F);
      if (this.field_70170_p.field_72995_K) {
         EventsClientRender.renderForce.put(this.func_145782_y(), this);
      }

   }

   public AnimationHandler getAnimationHandler() {
      return this.handler;
   }

   public void setSize(float size) {
      this.field_70180_af.func_187227_b(SIZE, size);
   }

   public float getSize() {
      return (Float)this.field_70180_af.func_187225_a(SIZE);
   }

   public void setInverted(boolean flag) {
      this.field_70180_af.func_187227_b(INVERTED, flag);
   }

   public boolean isInverted() {
      return (Boolean)this.field_70180_af.func_187225_a(INVERTED);
   }

   static {
      SIZE = EntityDataManager.func_187226_a(EntityCthulhuTentacle.class, DataSerializers.field_187193_c);
      INVERTED = EntityDataManager.func_187226_a(EntityCthulhuTentacle.class, DataSerializers.field_187198_h);
   }
}
