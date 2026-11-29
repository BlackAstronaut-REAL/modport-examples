package xol.lostinfinity.projectile.entity;

import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class EntityChainOfVenomsAttack extends Entity {
   private static final DataParameter<Float> PLAYER_X;
   private static final DataParameter<Float> PLAYER_Y;
   private static final DataParameter<Float> PLAYER_Z;
   private static final DataParameter<Float> ORIGIN_X;
   private static final DataParameter<Float> ORIGIN_Y;
   private static final DataParameter<Float> ORIGIN_Z;
   private static final DataParameter<Float> TARGET_X;
   private static final DataParameter<Float> TARGET_Y;
   private static final DataParameter<Float> TARGET_Z;
   private static final DataParameter<Float> ORIGIN_HEIGHT;
   private static final DataParameter<Float> TARGET_HEIGHT;
   private UUID caster;
   private int origin;
   private int target;

   public double getOriginHeight() {
      return (double)(Float)this.field_70180_af.func_187225_a(ORIGIN_HEIGHT);
   }

   public double getTargetHeight() {
      return (double)(Float)this.field_70180_af.func_187225_a(TARGET_HEIGHT);
   }

   public void setOriginHeight(double height) {
      this.field_70180_af.func_187227_b(ORIGIN_HEIGHT, (float)height);
   }

   public void setTargetHeight(double height) {
      this.field_70180_af.func_187227_b(TARGET_HEIGHT, (float)height);
   }

   public Vec3d getOriginPos() {
      double x = (double)(Float)this.field_70180_af.func_187225_a(ORIGIN_X);
      double y = (double)(Float)this.field_70180_af.func_187225_a(ORIGIN_Y);
      double z = (double)(Float)this.field_70180_af.func_187225_a(ORIGIN_Z);
      return new Vec3d(x, y, z);
   }

   public void setOriginPos(Vec3d pos) {
      float xpos = (float)pos.field_72450_a;
      float ypos = (float)pos.field_72448_b;
      float zpos = (float)pos.field_72449_c;
      this.field_70180_af.func_187227_b(ORIGIN_X, xpos);
      this.field_70180_af.func_187227_b(ORIGIN_Y, ypos);
      this.field_70180_af.func_187227_b(ORIGIN_Z, zpos);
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

   public void setCaster(EntityPlayer playerIn) {
      this.caster = playerIn.func_110124_au();
   }

   public void setOrigin(int origin) {
      this.origin = origin;
   }

   public void setTarget(int target) {
      this.target = target;
   }

   public Entity getOrigin() {
      return this.field_70170_p.func_73045_a(this.origin);
   }

   public Entity getTarget() {
      return this.field_70170_p.func_73045_a(this.target);
   }

   public EntityChainOfVenomsAttack(World worldIn) {
      super(worldIn);
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (!this.field_70170_p.field_72995_K) {
         if (this.caster == null) {
            this.func_70106_y();
         } else {
            EntityPlayer player = this.field_70170_p.func_152378_a(this.caster);
            EntityLivingBase originEntity = (EntityLivingBase)this.field_70170_p.func_73045_a(this.origin);
            EntityLivingBase targetEntity = (EntityLivingBase)this.field_70170_p.func_73045_a(this.target);
            if (player != null && originEntity != null && targetEntity != null) {
               this.setPlayerXYZ(new Vec3d(player.field_70165_t, player.field_70163_u, player.field_70161_v));
               this.setOriginPos(new Vec3d(originEntity.field_70165_t, originEntity.field_70163_u, originEntity.field_70161_v));
               this.setTargetPos(new Vec3d(targetEntity.field_70165_t, targetEntity.field_70163_u, targetEntity.field_70161_v));
               this.setOriginHeight((double)originEntity.field_70131_O);
               this.setTargetHeight((double)targetEntity.field_70131_O);
            }

            if (this.field_70173_aa == 20) {
               this.func_70106_y();
            }
         }
      }

   }

   protected void func_70037_a(NBTTagCompound compound) {
   }

   protected void func_70014_b(NBTTagCompound compound) {
   }

   protected void func_70088_a() {
      this.field_70180_af.func_187214_a(ORIGIN_HEIGHT, 0.0F);
      this.field_70180_af.func_187214_a(TARGET_HEIGHT, 0.0F);
      this.field_70180_af.func_187214_a(PLAYER_X, 0.0F);
      this.field_70180_af.func_187214_a(PLAYER_Y, 0.0F);
      this.field_70180_af.func_187214_a(PLAYER_Z, 0.0F);
      this.field_70180_af.func_187214_a(ORIGIN_X, 0.0F);
      this.field_70180_af.func_187214_a(ORIGIN_Y, 0.0F);
      this.field_70180_af.func_187214_a(ORIGIN_Z, 0.0F);
      this.field_70180_af.func_187214_a(TARGET_X, 0.0F);
      this.field_70180_af.func_187214_a(TARGET_Y, 0.0F);
      this.field_70180_af.func_187214_a(TARGET_Z, 0.0F);
   }

   public EntityPlayer getCaster() {
      return this.field_70170_p.func_152378_a(this.caster);
   }

   static {
      PLAYER_X = EntityDataManager.func_187226_a(EntityChainOfVenomsAttack.class, DataSerializers.field_187193_c);
      PLAYER_Y = EntityDataManager.func_187226_a(EntityChainOfVenomsAttack.class, DataSerializers.field_187193_c);
      PLAYER_Z = EntityDataManager.func_187226_a(EntityChainOfVenomsAttack.class, DataSerializers.field_187193_c);
      ORIGIN_X = EntityDataManager.func_187226_a(EntityChainOfVenomsAttack.class, DataSerializers.field_187193_c);
      ORIGIN_Y = EntityDataManager.func_187226_a(EntityChainOfVenomsAttack.class, DataSerializers.field_187193_c);
      ORIGIN_Z = EntityDataManager.func_187226_a(EntityChainOfVenomsAttack.class, DataSerializers.field_187193_c);
      TARGET_X = EntityDataManager.func_187226_a(EntityChainOfVenomsAttack.class, DataSerializers.field_187193_c);
      TARGET_Y = EntityDataManager.func_187226_a(EntityChainOfVenomsAttack.class, DataSerializers.field_187193_c);
      TARGET_Z = EntityDataManager.func_187226_a(EntityChainOfVenomsAttack.class, DataSerializers.field_187193_c);
      ORIGIN_HEIGHT = EntityDataManager.func_187226_a(EntityChainOfVenomsAttack.class, DataSerializers.field_187193_c);
      TARGET_HEIGHT = EntityDataManager.func_187226_a(EntityChainOfVenomsAttack.class, DataSerializers.field_187193_c);
   }
}
