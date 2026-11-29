package xol.lostinfinity.mob.entity.misc;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xol.lostinfinity.dimension.data.FlightCurve;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultiLivesTameable;
import xol.lostinfinity.projectile.entity.EntitySkycrabAttack;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntitySkycrab extends EntityMultiLivesTameable implements IMaxAttack {
   private EntityLivingBase target = null;
   private Double moveSpeed = (double)5.0F;
   private static final double radius = (double)50.0F;
   private static BlockPos homePos;
   private BlockPos goalPosition = null;
   private FlightCurve flightCurve = null;
   public static float radians = 0.0F;
   private boolean targeting = false;
   private int time = 0;
   private boolean aggressive = false;
   private static final double closeChaseSpeed = (double)0.2F;
   private static final double mediumChaseSpeed = (double)0.077F;
   private static final double swoopSpeed = (double)2.0F;

   public EntitySkycrab(World worldIn) {
      super(worldIn);
      this.func_70105_a(12.0F, 12.0F);
      this.func_189654_d(true);
   }

   protected void func_184651_r() {
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)35000.0F);
   }

   public boolean func_70652_k(Entity entity) {
      return false;
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      EntityLivingBase owner = this.func_70902_q();
      if (!this.field_70170_p.field_72995_K) {
         if (owner == null) {
            this.func_70106_y();
            return;
         }

         if (!this.isAggressive()) {
            this.circle();
         } else {
            BlockPos goalPosition = this.getGoalPosition();
            EntityLivingBase targetEntity = this.getTarget();
            if (goalPosition != null && targetEntity != null) {
               this.updateGoalPosition(targetEntity);
               BlockPos pos = this.func_180425_c();
               BlockPos goalPos = this.getGoalPosition();
               double x = (double)pos.func_177958_n();
               double y = (double)pos.func_177956_o();
               double z = (double)pos.func_177952_p();
               double goalX = (double)goalPos.func_177958_n();
               double goalY = (double)goalPos.func_177956_o();
               double goalZ = (double)goalPos.func_177952_p();
               double xDiff = Math.abs(goalX - x);
               double yDiff = Math.abs(goalY - y);
               double zDiff = Math.abs(goalZ - z);
               if (xDiff + yDiff + zDiff > (double)10.0F) {
                  this.swoopToPosition();
               } else if (xDiff + yDiff + zDiff < (double)5.0F) {
                  if (this.field_70173_aa % 3 == 0) {
                     this.fire();
                  }

                  if (targetEntity.field_70128_L || this.time > 1000) {
                     this.time = 0;
                     this.setTarget((EntityLivingBase)null);
                     this.setGoalPosition((BlockPos)null);
                  }
               } else {
                  Vec3d toTarget = new Vec3d(goalX - x, goalY - y, goalZ - z);
                  toTarget.func_72432_b();
                  if (goalX - x < (double)5.0F && goalZ - z < (double)5.0F) {
                     this.calculateVelocity(toTarget.field_72450_a * (double)0.2F, toTarget.field_72448_b * (double)0.077F, toTarget.field_72449_c * (double)0.2F);
                  } else {
                     this.calculateVelocity(toTarget.field_72450_a * (double)0.077F, toTarget.field_72448_b * (double)0.077F, toTarget.field_72449_c * (double)0.077F);
                  }

                  this.field_70133_I = true;
               }
            } else {
               for(EntityLivingBase target : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_72314_b((double)50.0F, (double)50.0F, (double)50.0F))) {
                  if (!target.func_110124_au().equals(owner.func_110124_au()) && !target.func_110124_au().equals(this.func_110124_au()) && this.field_70173_aa % 20 == 0 && !this.isTargeting()) {
                     this.setTarget(target);
                     this.updateGoalPosition(target);
                  }
               }

               if (this.getGoalPosition() == null) {
                  double centreX = (double)this.getHomePos().func_177958_n();
                  double centreZ = (double)this.getHomePos().func_177952_p();
                  double X = (double)this.func_180425_c().func_177958_n();
                  double Y = (double)this.func_180425_c().func_177956_o();
                  double Z = (double)this.func_180425_c().func_177952_p();
                  double xDiff = X - centreX;
                  double zDiff = Z - centreZ;
                  double distToCircle = Math.sqrt(Math.pow(xDiff, (double)2.0F) + Math.pow(zDiff, (double)2.0F)) - (double)50.0F;
                  if (distToCircle > (double)50.0F) {
                     this.moveToOrbit((double)this.func_180425_c().func_177958_n(), (double)this.func_180425_c().func_177952_p(), (double)this.getHomePos().func_177958_n(), (double)this.getHomePos().func_177952_p());
                     radians = ((float)Math.PI / 2F);
                  } else {
                     this.circle();
                  }
               }
            }
         }

         if (this.field_70170_p.func_175659_aa() == EnumDifficulty.PEACEFUL) {
            this.func_70106_y();
         }

         ++this.time;
      }

   }

   private boolean isTargeting() {
      return this.targeting;
   }

   public void setTargeting(boolean targeting) {
      this.targeting = targeting;
   }

   private void updateGoalPosition(EntityLivingBase target) {
      BlockPos targetPos = target.func_180425_c().func_177963_a((double)0.0F, (double)(target.field_70131_O + 10.0F), (double)0.0F);
      this.goalPosition = targetPos;
   }

   private EntityLivingBase getTarget() {
      return this.target;
   }

   public void setTarget(EntityLivingBase target) {
      this.target = target;
   }

   public BlockPos getGoalPosition() {
      return this.goalPosition;
   }

   public void circle() {
      if (this.getHomePos() != null) {
         double centreX = (double)this.getHomePos().func_177958_n();
         double centreY = (double)this.getHomePos().func_177956_o();
         double centreZ = (double)this.getHomePos().func_177952_p();
         double X = (double)this.func_180425_c().func_177958_n();
         double Y = (double)this.func_180425_c().func_177956_o();
         double Z = (double)this.func_180425_c().func_177952_p();
         double xDiff = X - centreX;
         double yDiff = Y - centreY;
         double zDiff = Z - centreZ;
         if (Math.abs(yDiff) > (double)1.0F) {
            Vec3d YVec = new Vec3d((double)0.0F, -yDiff, (double)0.0F);
            YVec = YVec.func_72432_b();
            this.calculateVelocity(YVec.field_72450_a, YVec.field_72448_b, YVec.field_72449_c);
            this.field_70133_I = true;
         } else {
            double distToCircle = Math.sqrt(Math.pow(xDiff, (double)2.0F) + Math.pow(zDiff, (double)2.0F)) - (double)50.0F;
            if (Math.abs(distToCircle) > (double)50.0F) {
               this.moveToOrbit(X, Z, centreX, centreZ);
            } else {
               float rads = 0.06283186F;
               radians += rads;
               if ((double)radians >= (Math.PI * 2D)) {
                  radians = 0.0F;
               }

               double x1 = (double)50.0F * (double)MathHelper.func_76126_a(radians) + centreX;
               double z1 = (double)50.0F * (double)MathHelper.func_76134_b(radians) + centreZ;
               Vec3d dir = new Vec3d(x1 - X, (double)0.0F, z1 - Z);
               dir = dir.func_72432_b();
               this.calculateVelocity(dir.field_72450_a * (double)2.0F, dir.field_72448_b * (double)2.0F, dir.field_72449_c * (double)2.0F);
               this.field_70133_I = true;
            }
         }
      }

   }

   public void calculateVelocity(double x, double y, double z) {
      this.field_70159_w = x;
      this.field_70181_x = y;
      this.field_70179_y = z;
   }

   public void moveToOrbit(double X, double Z, double centreX, double centreZ) {
      double startX = centreX + (double)50.0F;
      Vec3d toCentre = new Vec3d(startX - X, (double)0.0F, centreZ - Z);
      toCentre = toCentre.func_72432_b();
      this.calculateVelocity(toCentre.field_72450_a, toCentre.field_72448_b, toCentre.field_72449_c);
      this.field_70133_I = true;
      radians = ((float)Math.PI / 2F);
   }

   public void swoopToPosition() {
      int remainder = this.field_70173_aa % 20;
      if (remainder == 0) {
         this.flightCurve = new FlightCurve(this.func_180425_c(), this.getGoalPosition(), this.moveSpeed);
      } else if (this.flightCurve != null) {
         Vec3d toTarget = new Vec3d((double)(this.getGoalPosition().func_177958_n() - this.func_180425_c().func_177958_n()), (double)(this.getGoalPosition().func_177956_o() - this.func_180425_c().func_177956_o()), (double)(this.getGoalPosition().func_177952_p() - this.func_180425_c().func_177952_p()));
         toTarget = toTarget.func_72432_b();
         System.out.println(String.format("%f", this.flightCurve.getYVelocity((double)remainder / (double)100.0F) * this.moveSpeed / (double)200.0F));
         double xVel = toTarget.field_72450_a / (double)2.0F;
         double yVel = toTarget.field_72448_b / (double)2.0F + this.flightCurve.getYVelocity((double)remainder / (double)20.0F) * this.moveSpeed / (double)200.0F;
         double zVel = toTarget.field_72449_c / (double)2.0F;
         System.out.println(String.format("X: %f Y: %f Z: %f", xVel, yVel, zVel));
         this.calculateVelocity(xVel * (double)5.0F, yVel * (double)5.0F, zVel * (double)5.0F);
         this.field_70133_I = true;
      }

   }

   protected int numberOfLives() {
      return 10;
   }

   protected void updateLifeAction() {
   }

   public void trueDeathAction() {
      if (this.field_70170_p.field_72995_K) {
         ;
      }
   }

   public void fire() {
      if (this.func_70902_q() != null) {
         EntitySkycrabAttack attack = new EntitySkycrabAttack(this.field_70170_p);
         attack.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
         attack.func_70186_c((this.field_70146_Z.nextDouble() - (double)0.5F) * (double)0.1F, -0.1, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)0.1F, 0.4F, 0.0F);
         attack.setThrower(this);
         attack.setCrabOwner((EntityPlayer)this.func_70902_q());
         ((WorldServer)this.field_70170_p).func_175739_a(EnumParticleTypes.LAVA, this.field_70165_t, this.field_70163_u, this.field_70161_v, 2, this.field_70146_Z.nextDouble() * (double)3.0F, 0.3, this.field_70146_Z.nextDouble() * (double)3.0F, (double)0.15F, new int[0]);
         this.field_70170_p.func_72838_d(attack);
         this.func_184185_a(SoundInit.LASER_WEAPON_1, 1.5F, 0.7F + this.field_70146_Z.nextFloat() * 0.6F);
      }

   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.SKYCRAB_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.SKYCRAB_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.SKYCRAB_AMBIENT;
   }

   public void playTargetSound() {
      this.func_184185_a(SoundInit.SKYCRAB_TARGET, 2.0F, 1.0F);
   }

   protected boolean func_70692_ba() {
      return this.func_70902_q() == null;
   }

   public boolean func_70601_bi() {
      return this.field_70170_p.func_175659_aa() != EnumDifficulty.PEACEFUL;
   }

   public EntityAgeable func_90011_a(EntityAgeable ageable) {
      return null;
   }

   public void setHomePos(BlockPos hpos) {
      homePos = hpos;
   }

   public BlockPos getHomePos() {
      return homePos;
   }

   public void func_70014_b(NBTTagCompound tag) {
      super.func_70014_b(tag);
      tag.func_74768_a("HomePositionX", this.getHomePos().func_177958_n());
      tag.func_74768_a("HomePositionZ", this.getHomePos().func_177952_p());
      tag.func_74768_a("HomePositionY", this.getHomePos().func_177956_o());
      tag.func_74757_a("Aggressive", this.isAggressive());
   }

   public boolean isAggressive() {
      return this.aggressive;
   }

   public void setAggressive(boolean aggressive) {
      this.aggressive = aggressive;
   }

   public void func_70037_a(NBTTagCompound tag) {
      super.func_70037_a(tag);
      BlockPos homePosition = new BlockPos(tag.func_74762_e("HomePositionX"), tag.func_74762_e("HomePositionY"), tag.func_74762_e("HomePositionZ"));
      this.setHomePos(homePosition);
      this.setAggressive(tag.func_74767_n("Aggressive"));
   }

   public void setGoalPosition(BlockPos targetPos) {
      this.goalPosition = targetPos;
   }
}
