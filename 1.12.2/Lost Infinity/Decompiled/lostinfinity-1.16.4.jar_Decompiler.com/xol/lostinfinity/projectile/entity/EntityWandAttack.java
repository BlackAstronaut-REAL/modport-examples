package xol.lostinfinity.projectile.entity;

import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec2f;
import net.minecraft.world.World;

public class EntityWandAttack extends Entity {
   private UUID caster;
   private static final DataParameter<Float> AIM_X;
   private static final DataParameter<Float> AIM_Y;
   private static final DataParameter<Float> AIM_Z;
   private static final DataParameter<Float> PLAYER_X;
   private static final DataParameter<Float> PLAYER_Y;
   private static final DataParameter<Float> PLAYER_Z;
   private static final DataParameter<Float> YAW;
   private static final DataParameter<Float> PITCH;

   public EntityWandAttack(World worldIn) {
      super(worldIn);
   }

   public void setCaster(EntityPlayer playerIn) {
      this.caster = playerIn.func_110124_au();
   }

   public void setAimBlock(BlockPos pos) {
      float xpos = (float)pos.func_177958_n();
      float ypos = (float)pos.func_177956_o();
      float zpos = (float)pos.func_177952_p();
      this.field_70180_af.func_187227_b(AIM_X, xpos);
      this.field_70180_af.func_187227_b(AIM_Y, ypos);
      this.field_70180_af.func_187227_b(AIM_Z, zpos);
   }

   public BlockPos getAimBlock() {
      double xpos = (double)(Float)this.field_70180_af.func_187225_a(AIM_X);
      double ypos = (double)(Float)this.field_70180_af.func_187225_a(AIM_Y);
      double zpos = (double)(Float)this.field_70180_af.func_187225_a(AIM_Z);
      return new BlockPos(xpos, ypos, zpos);
   }

   public void setPlayerXYZ(BlockPos pos) {
      float xpos = (float)pos.func_177958_n();
      float ypos = (float)pos.func_177956_o();
      float zpos = (float)pos.func_177952_p();
      this.field_70180_af.func_187227_b(PLAYER_X, xpos);
      this.field_70180_af.func_187227_b(PLAYER_Y, ypos);
      this.field_70180_af.func_187227_b(PLAYER_Z, zpos);
   }

   public BlockPos getPlayerPos() {
      double xpos = (double)(Float)this.field_70180_af.func_187225_a(PLAYER_X);
      double ypos = (double)(Float)this.field_70180_af.func_187225_a(PLAYER_Y);
      double zpos = (double)(Float)this.field_70180_af.func_187225_a(PLAYER_Z);
      return new BlockPos(xpos, ypos, zpos);
   }

   public Vec2f func_189653_aC() {
      float playerYaw = (Float)this.field_70180_af.func_187225_a(YAW);
      float playerPitch = (Float)this.field_70180_af.func_187225_a(PITCH);
      Vec2f pitchYaw = new Vec2f(playerYaw, playerPitch);
      return pitchYaw;
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa == 30) {
            this.func_70106_y();
         }

         EntityPlayer play = this.field_70170_p.func_152378_a(this.caster);
         if (play != null) {
            this.setPlayerXYZ(play.func_180425_c().func_177982_a(0, 1, 0));
            this.setPlayerYawPitch(play.func_189653_aC());
         } else {
            this.func_70106_y();
         }
      } else {
         BlockPos playerPos = this.getPlayerPos();

         for(int i = 0; i < 5; ++i) {
            this.field_70170_p.func_175688_a(EnumParticleTypes.FIREWORKS_SPARK, (double)playerPos.func_177958_n(), (double)playerPos.func_177956_o(), (double)playerPos.func_177952_p(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70146_Z.nextDouble(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
         }
      }

   }

   private void setPlayerYawPitch(Vec2f pitchYaw) {
      float playerYaw = pitchYaw.field_189982_i;
      float playerPitch = pitchYaw.field_189983_j;
      this.field_70180_af.func_187227_b(YAW, playerYaw);
      this.field_70180_af.func_187227_b(PITCH, playerPitch);
   }

   protected void func_70088_a() {
      this.field_70180_af.func_187214_a(AIM_X, 0.0F);
      this.field_70180_af.func_187214_a(AIM_Y, 0.0F);
      this.field_70180_af.func_187214_a(AIM_Z, 0.0F);
      this.field_70180_af.func_187214_a(PLAYER_X, 0.0F);
      this.field_70180_af.func_187214_a(PLAYER_Y, 0.0F);
      this.field_70180_af.func_187214_a(PLAYER_Z, 0.0F);
      this.field_70180_af.func_187214_a(YAW, 0.0F);
      this.field_70180_af.func_187214_a(PITCH, 0.0F);
   }

   protected void func_70037_a(NBTTagCompound compound) {
   }

   protected void func_70014_b(NBTTagCompound compound) {
   }

   static {
      AIM_X = EntityDataManager.func_187226_a(EntityWandAttack.class, DataSerializers.field_187193_c);
      AIM_Y = EntityDataManager.func_187226_a(EntityWandAttack.class, DataSerializers.field_187193_c);
      AIM_Z = EntityDataManager.func_187226_a(EntityWandAttack.class, DataSerializers.field_187193_c);
      PLAYER_X = EntityDataManager.func_187226_a(EntityWandAttack.class, DataSerializers.field_187193_c);
      PLAYER_Y = EntityDataManager.func_187226_a(EntityWandAttack.class, DataSerializers.field_187193_c);
      PLAYER_Z = EntityDataManager.func_187226_a(EntityWandAttack.class, DataSerializers.field_187193_c);
      YAW = EntityDataManager.func_187226_a(EntityWandAttack.class, DataSerializers.field_187193_c);
      PITCH = EntityDataManager.func_187226_a(EntityWandAttack.class, DataSerializers.field_187193_c);
   }
}
