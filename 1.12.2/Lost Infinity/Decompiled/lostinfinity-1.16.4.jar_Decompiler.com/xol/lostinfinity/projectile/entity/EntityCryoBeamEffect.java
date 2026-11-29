package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.mob.entity.boss.EntityCryonus;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityCryoBeamEffect extends Entity implements IMaxAttack {
   private static final DataParameter<Float> PLAYER_X;
   private static final DataParameter<Float> PLAYER_Y;
   private static final DataParameter<Float> PLAYER_Z;
   private static final DataParameter<Boolean> ICE_BLAST;
   private EntityPlayer target = null;
   private EntityCryonus owner = null;
   private Vec3d stopPos = null;
   private float growth = 1.0F;
   private float alpha = 1.0F;
   private boolean hasDamaged = false;

   public void setIceBlast(boolean mode) {
      this.field_70180_af.func_187227_b(ICE_BLAST, mode);
   }

   public boolean isIceBlast() {
      return (Boolean)this.field_70180_af.func_187225_a(ICE_BLAST);
   }

   public Vec3d getPlayerPos() {
      double x = (double)(Float)this.field_70180_af.func_187225_a(PLAYER_X);
      double y = (double)(Float)this.field_70180_af.func_187225_a(PLAYER_Y);
      double z = (double)(Float)this.field_70180_af.func_187225_a(PLAYER_Z);
      return new Vec3d(x, y, z);
   }

   public void setPlayerXYZ(Vec3d pos) {
      float xpos = (float)pos.field_72450_a;
      float ypos = (float)pos.field_72448_b;
      float zpos = (float)pos.field_72449_c;
      this.field_70180_af.func_187227_b(PLAYER_X, xpos);
      this.field_70180_af.func_187227_b(PLAYER_Y, ypos);
      this.field_70180_af.func_187227_b(PLAYER_Z, zpos);
   }

   public EntityCryoBeamEffect(World worldIn) {
      super(worldIn);
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      boolean isIceBlast = this.isIceBlast();
      if (isIceBlast) {
         if (this.growth < 40.0F) {
            this.growth += 0.9F;
         } else {
            this.growth += 0.05F;
            if (this.alpha > 0.04F) {
               this.alpha -= 0.1F;
            } else {
               this.func_70106_y();
            }
         }

         if (!this.field_70170_p.field_72995_K) {
            if (this.target != null && this.owner != null && !this.owner.field_70128_L && !this.target.field_70128_L) {
               this.func_70634_a(this.owner.field_70165_t, this.owner.field_70163_u, this.owner.field_70161_v);
               this.setPlayerXYZ(new Vec3d(this.target.field_70165_t, this.target.field_70163_u, this.target.field_70161_v));
            } else {
               this.func_70106_y();
            }

            Vec3d playerPos = this.getPlayerPos();
            double dist = playerPos.func_72438_d(this.func_174791_d());
            double yDiff = Math.abs(playerPos.field_72448_b - this.field_70163_u);
            if (Math.abs(dist - (double)this.growth / (double)2.0F) < (double)0.2F && yDiff < (double)10.0F && !this.hasDamaged) {
               this.hasDamaged = true;
               if (IMaxAttack.dealMaxHealth(this.owner, this.target, 2).didSuccessfulHit()) {
                  this.target.func_70690_d(new PotionEffect(PotionInit.VULNERABILITY, 200));
               }
            }
         }
      } else {
         Vec3d playerPos = this.getPlayerPos();
         Vec3d dir = playerPos.func_178788_d(this.func_174791_d());
         dir = dir.func_72432_b();
         int dist = (int)playerPos.func_72438_d(this.func_174791_d());
         Vec3d nextPos = this.func_174791_d().func_178787_e(dir);
         int steps = 1;
         boolean foundBlock = false;

         while(!foundBlock && steps < dist) {
            if (this.field_70170_p.func_175623_d(new BlockPos(nextPos.field_72450_a, nextPos.field_72448_b, nextPos.field_72449_c))) {
               ++steps;
               nextPos = nextPos.func_178787_e(dir);
            } else {
               foundBlock = true;
            }
         }

         if (foundBlock) {
            this.stopPos = nextPos;
         } else {
            this.stopPos = null;
         }

         if (!this.field_70170_p.field_72995_K) {
            if ((this.field_70173_aa <= 4 || this.target != null) && this.owner != null) {
               this.func_70634_a(this.owner.field_70165_t, this.owner.field_70163_u, this.owner.field_70161_v);
               this.setPlayerXYZ(new Vec3d(this.target.field_70165_t, this.target.field_70163_u, this.target.field_70161_v));
            } else {
               this.func_70106_y();
            }

            if (this.stopPos == null && this.field_70173_aa % 10 == 0) {
               IMaxAttack.dealMaxHealth(this.owner, this.target, 3);
            }
         }
      }

   }

   public Vec3d getStopPos() {
      return this.stopPos;
   }

   protected void func_70037_a(NBTTagCompound compound) {
   }

   protected void func_70014_b(NBTTagCompound compound) {
   }

   protected void func_70088_a() {
      this.field_70180_af.func_187214_a(ICE_BLAST, false);
      this.field_70180_af.func_187214_a(PLAYER_X, 0.0F);
      this.field_70180_af.func_187214_a(PLAYER_Y, 0.0F);
      this.field_70180_af.func_187214_a(PLAYER_Z, 0.0F);
   }

   public void setOwner(EntityCryonus owner) {
      this.owner = owner;
   }

   public void setTarget(EntityPlayer target) {
      this.target = target;
   }

   public float getGrowth() {
      return this.growth;
   }

   public float getAlpha() {
      return this.alpha;
   }

   static {
      PLAYER_X = EntityDataManager.func_187226_a(EntityCryoBeamEffect.class, DataSerializers.field_187193_c);
      PLAYER_Y = EntityDataManager.func_187226_a(EntityCryoBeamEffect.class, DataSerializers.field_187193_c);
      PLAYER_Z = EntityDataManager.func_187226_a(EntityCryoBeamEffect.class, DataSerializers.field_187193_c);
      ICE_BLAST = EntityDataManager.func_187226_a(EntityCryoBeamEffect.class, DataSerializers.field_187198_h);
   }
}
