package xol.lostinfinity.mob.entity.boss;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMoveThroughVillage;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWanderAvoidWater;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.SoundEvents;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.play.server.SPacketEntityTeleport;
import net.minecraft.network.play.server.SPacketEntityVelocity;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.common.BiomeDictionary.Type;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.projectile.entity.EntityElaraShot;
import xol.lostinfinity.stone.EntityInfinityStone;

public class EntityElara extends EntityMob {
   private static final DataParameter<Byte> TYPE;
   private static final DataParameter<Float> spawnX;
   private static final DataParameter<Float> spawnY;
   private static final DataParameter<Float> spawnZ;

   public EntityElara(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.5F, 7.0F);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(TYPE, (byte)0);
      this.field_70180_af.func_187214_a(spawnX, 0.0F);
      this.field_70180_af.func_187214_a(spawnY, -10.0F);
      this.field_70180_af.func_187214_a(spawnZ, 0.0F);
   }

   public byte getForm() {
      return (Byte)this.field_70180_af.func_187225_a(TYPE);
   }

   public void setForm(byte f) {
      this.field_70180_af.func_187227_b(TYPE, f);
   }

   public void resetSpawnCoords(float xp, float yp, float zp) {
      this.field_70180_af.func_187227_b(spawnX, xp);
      this.field_70180_af.func_187227_b(spawnY, yp);
      this.field_70180_af.func_187227_b(spawnZ, zp);
   }

   public void func_70014_b(NBTTagCompound tag) {
      super.func_70014_b(tag);
      tag.func_74774_a("BossType", this.getForm());
      tag.func_74776_a("SpawnX", (Float)this.field_70180_af.func_187225_a(spawnX));
      tag.func_74776_a("SpawnY", (Float)this.field_70180_af.func_187225_a(spawnY));
      tag.func_74776_a("SpawnZ", (Float)this.field_70180_af.func_187225_a(spawnZ));
   }

   public void func_70037_a(NBTTagCompound tag) {
      super.func_70037_a(tag);
      this.setForm(tag.func_74771_c("BossType"));
      this.resetSpawnCoords(tag.func_74760_g("SpawnX"), tag.func_74760_g("SpawnY"), tag.func_74760_g("SpawnZ"));
   }

   public void func_70645_a(DamageSource cause) {
      super.func_70645_a(cause);
      if (!this.field_70170_p.field_72995_K) {
         switch (this.getForm()) {
            case 0:
               EntityInfinityStone ocstone = new EntityInfinityStone(this.field_70170_p);
               ocstone.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
               this.field_70170_p.func_72838_d(ocstone);
               break;
            case 1:
               EntityInfinityStone mtstone = new EntityInfinityStone(this.field_70170_p);
               mtstone.setStoneNum((byte)1);
               mtstone.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
               this.field_70170_p.func_72838_d(mtstone);
         }
      }

   }

   protected void func_184651_r() {
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(2, new EntityAIAttackMelee(this, (double)1.0F, true));
      this.field_70714_bg.func_75776_a(5, new EntityAIMoveTowardsRestriction(this, (double)1.0F));
      this.field_70714_bg.func_75776_a(7, new EntityAIWanderAvoidWater(this, (double)1.0F));
      this.field_70714_bg.func_75776_a(8, new EntityAIWatchClosest(this, EntityPlayer.class, 16.0F));
      this.field_70714_bg.func_75776_a(8, new EntityAILookIdle(this));
      this.func_175456_n();
   }

   protected void func_175456_n() {
      this.field_70714_bg.func_75776_a(6, new EntityAIMoveThroughVillage(this, (double)1.0F, false));
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, true, new Class[]{EntityPigZombie.class}));
      this.field_70715_bh.func_75776_a(2, new EntityAINearestAttackableTarget(this, EntityPlayer.class, true));
      this.field_70715_bh.func_75776_a(3, new EntityAINearestAttackableTarget(this, EntityVillager.class, false));
      this.field_70715_bh.func_75776_a(3, new EntityAINearestAttackableTarget(this, EntityIronGolem.class, true));
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)5.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.5F);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)5000.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a((double)30.0F);
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      if ((Float)this.field_70180_af.func_187225_a(spawnY) == -10.0F) {
         this.field_70180_af.func_187227_b(spawnY, (float)this.field_70163_u);
         this.field_70180_af.func_187227_b(spawnX, (float)this.field_70165_t);
         this.field_70180_af.func_187227_b(spawnZ, (float)this.field_70161_v);
      }

      EntityLivingBase target = this.func_70638_az();
      if (this.getForm() == 0) {
         if (!this.field_70170_p.field_72995_K && this.field_70173_aa % 60 == 0 && target != null) {
            EntityElaraShot shot = new EntityElaraShot(this.field_70170_p, this);
            double d0 = target.field_70165_t - this.field_70165_t;
            double d1 = target.func_174813_aQ().field_72338_b + (double)(target.field_70131_O / 3.0F) - shot.field_70163_u;
            double d2 = target.field_70161_v - this.field_70161_v;
            double d3 = (double)MathHelper.func_76133_a(d0 * d0 + d2 * d2);
            shot.func_70186_c(d0, d1 + d3 * (double)0.2F, d2, 2.0F, 0.0F);
            this.field_70170_p.func_184133_a(this.field_70717_bb, this.func_180425_c(), SoundEvents.field_187609_F, SoundCategory.HOSTILE, 1.0F, 1.0F);
            this.field_70170_p.func_72838_d(shot);
         }

         if (!this.field_70170_p.field_72995_K && this.field_70173_aa % 140 == 0 && target != null && target instanceof EntityPlayer && !BiomeDictionary.getBiomes(Type.OCEAN).contains(target.field_70170_p.func_180494_b(target.func_180425_c()))) {
            target.field_70165_t = (double)(Float)this.field_70180_af.func_187225_a(spawnX);
            target.field_70163_u = (double)(Float)this.field_70180_af.func_187225_a(spawnY) + (double)10.0F;
            target.field_70161_v = (double)(Float)this.field_70180_af.func_187225_a(spawnZ);
            ((EntityPlayerMP)target).field_71135_a.func_147359_a(new SPacketEntityTeleport(target));
            target.func_145747_a(new TextComponentString(TextFmt.Blue + "Elara: Back to the ocean!"));
         }

         if (this.field_70173_aa % 100 == 0 && !this.field_70170_p.field_72995_K) {
            this.pushPlayersAway(this.field_70170_p, this);
         }

         if (this.field_70173_aa % 250 == 0) {
            this.func_70024_g((double)0.0F, (double)3.0F, (double)0.0F);
            this.field_70133_I = true;
         }

         if (this.field_70181_x > 0.3 && !this.field_70703_bu && !this.field_70170_p.field_72995_K) {
            EntityElaraShot shot = new EntityElaraShot(this.field_70170_p, this, 12);
            shot.func_70186_c((double)-1.0F + this.field_70170_p.field_73012_v.nextDouble() * (double)2.0F, (double)-1.0F, (double)-1.0F + this.field_70170_p.field_73012_v.nextDouble() * (double)2.0F, 2.0F, 0.0F);
            this.field_70170_p.func_184133_a(this.field_70717_bb, this.func_180425_c(), SoundEvents.field_187612_G, SoundCategory.HOSTILE, 1.0F, 1.0F);
            this.field_70170_p.func_72838_d(shot);
         }

         if (!this.field_70170_p.field_72995_K && this.field_70173_aa % 400 == 0) {
            for(int i = 0; i < 4 + this.field_70170_p.field_73012_v.nextInt(2); ++i) {
               EntityGuardian guardian = new EntityGuardian(this.field_70170_p);
               guardian.func_70107_b(this.field_70165_t - (double)4.0F + (double)8.0F * this.field_70170_p.field_73012_v.nextDouble(), this.field_70163_u + (double)2.0F, this.field_70161_v - (double)4.0F + (double)8.0F * this.field_70170_p.field_73012_v.nextDouble());
               this.field_70170_p.func_72838_d(guardian);
            }

            if (target != null && target instanceof EntityPlayer) {
               target.func_145747_a(new TextComponentString(TextFmt.Gray + "Elara: Guardians, to me!"));
            }
         }
      } else {
         if (!this.field_70170_p.field_72995_K && this.field_70173_aa % 60 == 0 && target != null) {
            EntityElaraShot shot = new EntityElaraShot(this.field_70170_p, this);
            double d0 = target.field_70165_t - this.field_70165_t;
            double d1 = target.func_174813_aQ().field_72338_b + (double)(target.field_70131_O / 3.0F) - shot.field_70163_u;
            double d2 = target.field_70161_v - this.field_70161_v;
            double d3 = (double)MathHelper.func_76133_a(d0 * d0 + d2 * d2);
            shot.func_70186_c(d0, d1 + d3 * (double)0.2F, d2, 2.0F, 0.0F);
            this.field_70170_p.func_184133_a(this.field_70717_bb, this.func_180425_c(), SoundEvents.field_187534_aX, SoundCategory.HOSTILE, 1.0F, 1.0F);
            this.field_70170_p.func_72838_d(shot);
         }

         if (this.field_70173_aa % 100 == 0 && !this.field_70170_p.field_72995_K) {
            this.pushPlayersAway(this.field_70170_p, this);
         }

         if (this.field_70173_aa % 150 == 0 && this.func_70638_az() != null && this.func_70638_az() instanceof EntityPlayer) {
            EntityPlayer pl = (EntityPlayer)this.func_70638_az();
            this.func_70024_g((pl.field_70165_t - this.field_70165_t) * 0.145, (double)1.0F, (pl.field_70161_v - this.field_70161_v) * 0.145);
            this.field_70133_I = true;
         }

         if (this.field_70173_aa % 120 == 0 && !this.field_70170_p.field_72995_K && target != null && target instanceof EntityPlayer) {
            for(int i = 0; i < 8 + this.field_70170_p.field_73012_v.nextInt(4); ++i) {
               EntityElaraShot shot = new EntityElaraShot(this.field_70170_p, target.field_70165_t - (double)4.0F + this.field_70170_p.field_73012_v.nextDouble() * (double)8.0F, target.field_70163_u + (double)20.0F, target.field_70161_v - (double)4.0F + this.field_70170_p.field_73012_v.nextDouble() * (double)8.0F);
               shot.setThrower(this);
               shot.setDenom(6);
               shot.func_70186_c((double)0.0F, -0.05, (double)0.0F, 0.3F, 0.0F);
               this.field_70170_p.func_184133_a(this.field_70717_bb, this.func_180425_c(), SoundEvents.field_187528_aR, SoundCategory.HOSTILE, 1.0F, 1.0F);
               this.field_70170_p.func_72838_d(shot);
            }

            target.func_145747_a(new TextComponentString(TextFmt.Light_Purple + "Elara: Look up!"));
         }
      }

   }

   private void pushPlayersAway(World worldIn, EntityLiving creature) {
      for(EntityPlayer e : worldIn.func_72872_a(EntityPlayer.class, creature.func_174813_aQ().func_72314_b((double)7.0F, (double)7.0F, (double)7.0F))) {
         e.func_70024_g(Math.signum(creature.field_70165_t - e.field_70165_t) * -1.39, 0.65, Math.signum(creature.field_70161_v - e.field_70161_v) * -1.39);
         ((EntityPlayerMP)e).field_71135_a.func_147359_a(new SPacketEntityVelocity(e));
         e.func_145747_a(new TextComponentString(TextFmt.Dark_Aqua + "Elara: Stand back!"));
      }

   }

   protected SoundEvent func_184615_bR() {
      return SoundEvents.field_187798_ea;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundEvents.field_187800_eb;
   }

   protected SoundEvent func_184639_G() {
      return null;
   }

   static {
      TYPE = EntityDataManager.func_187226_a(EntityElara.class, DataSerializers.field_187191_a);
      spawnX = EntityDataManager.func_187226_a(EntityElara.class, DataSerializers.field_187193_c);
      spawnY = EntityDataManager.func_187226_a(EntityElara.class, DataSerializers.field_187193_c);
      spawnZ = EntityDataManager.func_187226_a(EntityElara.class, DataSerializers.field_187193_c);
   }
}
