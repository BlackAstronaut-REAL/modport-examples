package xol.lostinfinity.mob.entity.minion;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityOwnable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityImmaterial;
import xol.lostinfinity.mob.entity.base.EntityMultipleLivesMount;
import xol.lostinfinity.mob.entity.base.IConditionalDamage;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class EntityBombDrone extends EntityMultipleLivesMount implements IConditionalDamage {
   private static final DataParameter<Float> OWNER_POS_X;
   private static final DataParameter<Float> OWNER_POS_Y;
   private static final DataParameter<Float> OWNER_POS_Z;
   private static final DataParameter<Float> OWNER_PITCH;
   private static final DataParameter<Float> OWNER_YAW;

   public EntityBombDrone(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.6F, 0.6F);
      this.field_70138_W = 5.0F;
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(OWNER_POS_X, (float)this.field_70165_t);
      this.field_70180_af.func_187214_a(OWNER_POS_Y, (float)this.field_70163_u);
      this.field_70180_af.func_187214_a(OWNER_POS_Z, (float)this.field_70161_v);
      this.field_70180_af.func_187214_a(OWNER_PITCH, this.field_70125_A);
      this.field_70180_af.func_187214_a(OWNER_YAW, this.field_70177_z);
   }

   public void func_70106_y() {
      super.func_70106_y();
      if (!this.field_70170_p.field_72995_K || this.owner == Minecraft.func_71410_x().field_71439_g) {
         this.resetOwnerPosition();
      }

   }

   public void setOwner(EntityPlayer player) {
      super.setOwner(player);
      this.field_70180_af.func_187227_b(OWNER_POS_X, (float)player.field_70165_t);
      this.field_70180_af.func_187227_b(OWNER_POS_Y, (float)player.field_70163_u);
      this.field_70180_af.func_187227_b(OWNER_POS_Z, (float)player.field_70161_v);
      this.field_70180_af.func_187227_b(OWNER_PITCH, player.field_70125_A);
      this.field_70180_af.func_187227_b(OWNER_YAW, player.field_70759_as);
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         if (this.owner != null && this.field_70173_aa % 5 == 0) {
            this.owner.func_70690_d(new PotionEffect(PotionInit.PROTECTED, 8, 0));
         }

         if (this.field_70173_aa % 20 == 0) {
            this.func_184185_a(SoundInit.BOMB_TICK, 1.0F, 1.0F);
         }
      }

      if (!this.field_70170_p.field_72995_K && this.func_184179_bs() == null) {
         this.func_70106_y();
         CustomParticleConfig config = new CustomParticleConfig();
         config.createInstance().setIgnoreRange(true).setParticle(ParticleInit.EXPLOSION_RED).setSpread((double)5.0F, (double)5.0F, (double)5.0F).setCount(5);
         IParticleSpawner.spawnParticle(this.field_70170_p, config, this.field_70165_t, this.field_70163_u, this.field_70161_v);
         CustomParticleConfig config2 = new CustomParticleConfig();
         config2.createInstance().setIgnoreRange(true).setParticle(ParticleInit.EXPLOSION_YELLOW).setSpread((double)5.0F, (double)5.0F, (double)5.0F).setCount(5);
         IParticleSpawner.spawnParticle(this.field_70170_p, config2, this.field_70165_t, this.field_70163_u, this.field_70161_v);
         CustomParticleConfig config3 = new CustomParticleConfig();
         config3.createInstance().setIgnoreRange(true).setParticle(ParticleInit.EXPLOSION_ORANGE).setSpread((double)5.0F, (double)5.0F, (double)5.0F).setCount(5);
         IParticleSpawner.spawnParticle(this.field_70170_p, config3, this.field_70165_t, this.field_70163_u, this.field_70161_v);
         this.func_184185_a(SoundInit.DEEP_EXPLOSION, 1.0F, 1.0F);

         for(EntityLivingBase target : this.field_70170_p.func_175647_a(EntityLivingBase.class, this.func_174813_aQ().func_72314_b((double)5.0F, (double)5.0F, (double)5.0F), this::validateTarget)) {
            IMaxAttack.dealTrueDamage(this.owner, target, target.func_110138_aP() * 1.1F);
         }
      }

   }

   public boolean func_70097_a(DamageSource source, float amount) {
      return source.func_76346_g() != this.owner && super.func_70097_a(source, amount);
   }

   public double func_70042_X() {
      return -0.85;
   }

   public boolean func_184215_y(Entity entityIn) {
      return entityIn != this.owner && super.func_184215_y(entityIn);
   }

   protected void func_184651_r() {
   }

   protected int numberOfLives() {
      return 5;
   }

   public boolean canBeDamaged(Entity attacker) {
      return attacker != this.owner;
   }

   protected void resetOwnerPosition() {
      float posX = (Float)this.field_70180_af.func_187225_a(OWNER_POS_X);
      float posY = (Float)this.field_70180_af.func_187225_a(OWNER_POS_Y);
      float posZ = (Float)this.field_70180_af.func_187225_a(OWNER_POS_Z);
      float pitch = (Float)this.field_70180_af.func_187225_a(OWNER_PITCH);
      float yaw = (Float)this.field_70180_af.func_187225_a(OWNER_YAW);
      this.owner.field_70759_as = yaw;
      this.owner.field_70177_z = yaw;
      this.owner.field_70125_A = pitch;
      this.owner.func_70634_a((double)posX, (double)posY, (double)posZ);
   }

   protected boolean validateTarget(Entity input) {
      if (!(input instanceof EntityLivingBase)) {
         return false;
      } else if (!(input instanceof EntityImmaterial) && input != this.getOwner() && !input.field_70128_L && !(((EntityLivingBase)input).func_110143_aJ() <= 0.0F)) {
         if (!(input instanceof EntityPlayer)) {
            if (input instanceof IEntityOwnable) {
               return ((IEntityOwnable)input).func_70902_q() != this.getOwner();
            } else {
               return true;
            }
         } else {
            return !((EntityPlayer)input).func_184812_l_() && !((EntityPlayer)input).func_175149_v();
         }
      } else {
         return false;
      }
   }

   static {
      OWNER_POS_X = EntityDataManager.func_187226_a(EntityBombDrone.class, DataSerializers.field_187193_c);
      OWNER_POS_Y = EntityDataManager.func_187226_a(EntityBombDrone.class, DataSerializers.field_187193_c);
      OWNER_POS_Z = EntityDataManager.func_187226_a(EntityBombDrone.class, DataSerializers.field_187193_c);
      OWNER_PITCH = EntityDataManager.func_187226_a(EntityBombDrone.class, DataSerializers.field_187193_c);
      OWNER_YAW = EntityDataManager.func_187226_a(EntityBombDrone.class, DataSerializers.field_187193_c);
   }
}
