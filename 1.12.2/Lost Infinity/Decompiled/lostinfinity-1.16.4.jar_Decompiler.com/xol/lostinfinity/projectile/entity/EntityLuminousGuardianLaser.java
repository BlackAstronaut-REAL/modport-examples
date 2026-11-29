package xol.lostinfinity.projectile.entity;

import java.util.ArrayList;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityImmaterial;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.math.LMath;

public class EntityLuminousGuardianLaser extends Entity implements IMaxAttack {
   private EntityLivingBase owner = null;
   private static final DataParameter<Float> TARGET_X;
   private static final DataParameter<Float> TARGET_Y;
   private static final DataParameter<Float> TARGET_Z;
   private static final DataParameter<Integer> OWNER_ID;
   private static final int duration = 10;
   EntityPlayer playerOwner = null;
   private final double dist = (double)20.0F;
   public int counter = 0;

   public EntityLuminousGuardianLaser(World worldIn) {
      super(worldIn);
   }

   protected void func_70088_a() {
      this.field_70180_af.func_187214_a(TARGET_X, 0.0F);
      this.field_70180_af.func_187214_a(TARGET_Y, 0.0F);
      this.field_70180_af.func_187214_a(TARGET_Z, 0.0F);
      this.field_70180_af.func_187214_a(OWNER_ID, 0);
   }

   public void setOwnerID(int id) {
      this.field_70180_af.func_187227_b(OWNER_ID, id);
   }

   public int getOwnerID() {
      return (Integer)this.field_70180_af.func_187225_a(OWNER_ID);
   }

   public Vec3d getTargetPos() {
      double x = (double)(Float)this.field_70180_af.func_187225_a(TARGET_X);
      double y = (double)(Float)this.field_70180_af.func_187225_a(TARGET_Y);
      double z = (double)(Float)this.field_70180_af.func_187225_a(TARGET_Z);
      return new Vec3d(x, y, z);
   }

   public void setTargetPos(Vec3d pos) {
      float xpos = (float)pos.field_72450_a;
      float ypos = (float)pos.field_72448_b;
      float zpos = (float)pos.field_72449_c;
      this.field_70180_af.func_187227_b(TARGET_X, xpos);
      this.field_70180_af.func_187227_b(TARGET_Y, ypos);
      this.field_70180_af.func_187227_b(TARGET_Z, zpos);
   }

   public EntityLivingBase getOwner() {
      return this.owner;
   }

   public void setOwner(EntityLivingBase owner) {
      this.owner = owner;
   }

   public void func_70030_z() {
      super.func_70030_z();
      ++this.counter;
      if (!this.field_70170_p.field_72995_K) {
         if (this.owner == null) {
            this.func_70106_y();
            return;
         }

         if (this.counter % 5 == 0 && this.counter < 6) {
            this.field_70170_p.func_184133_a((EntityPlayer)null, this.owner.func_180425_c(), SoundInit.MAGIC_WEAPON_22, SoundCategory.MASTER, 0.1F, 0.7F + (float)this.counter / 10.0F);
         }

         this.func_70634_a(this.owner.field_70165_t, this.owner.field_70163_u, this.owner.field_70161_v);
         if (this.counter == 6) {
            this.damageTarget();
         } else if (this.counter >= 10) {
            this.counter = 0;
            this.func_70106_y();
         }
      } else {
         this.spawnParticles();
      }

   }

   private void damageTarget() {
      Vec3d dir = this.getTargetPos().func_178788_d(this.owner.func_174791_d()).func_72432_b();
      ArrayList<EntityLivingBase> hitEntities = new ArrayList();

      for(double i = (double)0.0F; i <= (double)20.0F; i += 0.4) {
         Vec3d pos = this.owner.func_174791_d().func_72441_c(dir.field_72450_a * i, dir.field_72448_b * i, dir.field_72449_c * i);
         double radius = 1.8;
         AxisAlignedBB checkBox = new AxisAlignedBB(pos.field_72450_a - radius, pos.field_72448_b - radius, pos.field_72449_c - radius, pos.field_72450_a + radius, pos.field_72448_b + radius, pos.field_72449_c + radius);

         for(EntityLivingBase entity : this.field_70170_p.func_72872_a(EntityLivingBase.class, checkBox)) {
            if (!(entity instanceof EntityImmaterial) && !entity.func_110124_au().equals(this.owner.func_110124_au()) && !hitEntities.contains(entity) && (this.playerOwner == null || !this.playerOwner.func_110124_au().equals(entity.func_110124_au()))) {
               IMaxAttack.dealTrueDamage(this.owner, entity, entity.func_110138_aP() * 0.35F);
               hitEntities.add(entity);
            }
         }
      }

      this.field_70170_p.func_184133_a((EntityPlayer)null, this.owner.func_180425_c(), SoundInit.MAGIC_WEAPON_22, SoundCategory.MASTER, 0.1F, 1.0F);
   }

   private void spawnParticles() {
      int id = this.getOwnerID();
      Entity owner = this.field_70170_p.func_73045_a(id);
      if (owner != null) {
         if (this.counter >= 10) {
            return;
         }

         Vec3d dir = LMath.fastNormalize(this.getTargetPos().func_178788_d(owner.func_174791_d()));

         for(double i = (double)0.0F; i <= (double)20.0F; ++i) {
            if (this.field_70146_Z.nextInt(8) == 0) {
               Vec3d pos = owner.func_174791_d().func_178787_e(dir.func_186678_a(i));
               this.field_70170_p.func_175688_a(this.counter < 5 ? ParticleInit.GALAXY_YELLOW : ParticleInit.GALAXY_PURPLE, pos.field_72450_a, pos.field_72448_b + 0.4, pos.field_72449_c, (this.field_70146_Z.nextDouble() - (double)0.5F) * 0.2, (this.field_70146_Z.nextDouble() - (double)0.5F) * 0.2, (this.field_70146_Z.nextDouble() - (double)0.5F) * 0.2, new int[0]);
            }
         }
      }

   }

   public double getDist() {
      return (double)20.0F;
   }

   protected void func_70037_a(NBTTagCompound compound) {
   }

   protected void func_70014_b(NBTTagCompound compound) {
   }

   public void setPlayerOwner(EntityPlayer player) {
      this.playerOwner = player;
   }

   static {
      TARGET_X = EntityDataManager.func_187226_a(EntityLuminousGuardianLaser.class, DataSerializers.field_187193_c);
      TARGET_Y = EntityDataManager.func_187226_a(EntityLuminousGuardianLaser.class, DataSerializers.field_187193_c);
      TARGET_Z = EntityDataManager.func_187226_a(EntityLuminousGuardianLaser.class, DataSerializers.field_187193_c);
      OWNER_ID = EntityDataManager.func_187226_a(EntityLuminousGuardianLaser.class, DataSerializers.field_187192_b);
   }
}
