package xol.lostinfinity.mob.entity.murk;

import java.util.Arrays;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.ai.IBasicAI;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityWhisper extends EntityMultipleLives implements IMaxAttack, IBasicAI {
   private EntityLivingBase followingTarget = null;
   private static final DataParameter<Boolean> SACRIFICED;
   private static final DataParameter<Boolean> RITUAL_LEADER;
   private int timer = 200;
   private float pitch = 0.0F;

   public EntityWhisper(World worldIn) {
      super(worldIn);
      this.func_70105_a(4.0F, 5.0F);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.func_184212_Q().func_187214_a(SACRIFICED, false);
      this.func_184212_Q().func_187214_a(RITUAL_LEADER, false);
   }

   public boolean func_70652_k(Entity entity) {
      if (this.func_70638_az() != null) {
         if (this.followingTarget == null) {
            IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 2, Arrays.asList("Darkborn"));
            return true;
         }

         if (this.func_70638_az().equals(this.followingTarget)) {
            this.func_70624_b((EntityLivingBase)null);
            return false;
         }
      }

      return false;
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)3000.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.35);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.WHISPER_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.WHISPER_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.WHISPER_AMBIENT;
   }

   public boolean func_70601_bi() {
      return super.func_70601_bi() && this.nothingInRadius(45);
   }

   protected int numberOfLives() {
      return 15;
   }

   public boolean isSacrificed() {
      return (Boolean)this.field_70180_af.func_187225_a(SACRIFICED);
   }

   public void setSacrificed(boolean sacrificed) {
      this.field_70180_af.func_187227_b(SACRIFICED, sacrificed);
      this.followingTarget = null;
   }

   public boolean isLeader() {
      return (Boolean)this.field_70180_af.func_187225_a(RITUAL_LEADER);
   }

   public void setLeader(boolean leader) {
      this.field_70180_af.func_187227_b(RITUAL_LEADER, leader);
   }

   public void setFollowingTarget(EntityLivingBase t) {
      this.followingTarget = t;
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.field_70170_p.field_72995_K) {
         if (this.isLeader() && this.field_70173_aa % 4 == 0) {
            for(EntityWhisper sacrifice : this.field_70170_p.func_72872_a(EntityWhisper.class, (new AxisAlignedBB(this.func_180425_c())).func_186662_g((double)50.0F))) {
               if (!sacrifice.func_110124_au().equals(this.func_110124_au())) {
                  Vec3d dir = sacrifice.func_174791_d().func_178788_d(this.func_174791_d());
                  dir = dir.func_72432_b();
                  double dist = sacrifice.func_70011_f(this.field_70165_t, this.field_70163_u, this.field_70161_v);

                  for(double i = (double)0.0F; i < dist; i += 0.9) {
                     if (this.field_70146_Z.nextBoolean()) {
                        this.field_70170_p.func_175688_a(ParticleInit.GENERIC_DOT_PURPLE, this.field_70165_t + dir.field_72450_a * i, this.field_70163_u + dir.field_72448_b * i + (double)this.field_70131_O / 1.8, this.field_70161_v + dir.field_72449_c * i, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                     }
                  }
               }
            }
         }
      } else {
         if (this.isLeader()) {
            if (this.timer == 0) {
               for(EntityWhisper sacrifice : this.field_70170_p.func_72872_a(EntityWhisper.class, (new AxisAlignedBB(this.func_180425_c())).func_186662_g((double)50.0F))) {
                  if (!sacrifice.func_110124_au().equals(this.func_110124_au())) {
                     sacrifice.func_70106_y();
                  }
               }

               EntityScreamer screamer = new EntityScreamer(this.field_70170_p);
               screamer.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
               screamer.setInOcean(false);
               this.field_70170_p.func_72838_d(screamer);
               this.func_70106_y();
            } else {
               --this.timer;
               if (this.field_70173_aa % 10 == 0) {
                  this.pitch += 0.1F;
                  this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.BIOENERGIZE, SoundCategory.HOSTILE, 1.0F, this.pitch);
               }
            }
         }

         if (this.followingTarget != null) {
            this.func_70624_b((EntityLivingBase)null);
            this.func_70671_ap().func_75650_a(this.followingTarget.field_70165_t, this.followingTarget.field_70163_u + (double)2.0F, this.followingTarget.field_70161_v, 10.0F, 10.0F);
            if (this.followingTarget.field_70128_L) {
               this.followingTarget = null;
               return;
            }

            if (this.func_70068_e(this.followingTarget) > (double)1750.0F) {
               this.followingTarget = null;
               return;
            }

            if (this.followingTarget.field_70163_u > this.field_70163_u && (this.field_70159_w == (double)0.0F || this.field_70179_y == (double)0.0F) && !this.isSacrificed()) {
               this.field_70181_x = (double)0.5F;
            }

            if (!this.isSacrificed()) {
               this.func_70605_aq().func_75642_a(this.followingTarget.field_70165_t, this.followingTarget.field_70163_u, this.followingTarget.field_70161_v, (double)0.75F);
            } else {
               this.func_70605_aq().func_75642_a(this.followingTarget.field_70165_t, this.followingTarget.field_70163_u, this.followingTarget.field_70161_v, (double)0.5F);
            }
         }

         if (this.isSacrificed() && this.field_70146_Z.nextInt(15) == 0) {
            this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), this.randomWhisper(this.field_70146_Z.nextInt(5)), SoundCategory.PLAYERS, 1.25F, 0.7F + this.field_70146_Z.nextFloat() * 0.6F);
         }
      }

   }

   private SoundEvent randomWhisper(int i) {
      switch (i) {
         case 0:
            return SoundInit.WHISPER_1;
         case 1:
            return SoundInit.WHISPER_2;
         case 2:
            return SoundInit.WHISPER_3;
         case 3:
            return SoundInit.WHISPER_4;
         case 4:
            return SoundInit.WHISPER_5;
         default:
            return SoundInit.WHISPER_5;
      }
   }

   static {
      SACRIFICED = EntityDataManager.func_187226_a(EntityWhisper.class, DataSerializers.field_187198_h);
      RITUAL_LEADER = EntityDataManager.func_187226_a(EntityWhisper.class, DataSerializers.field_187198_h);
   }
}
