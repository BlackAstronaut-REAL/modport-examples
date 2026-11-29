package xol.lostinfinity.projectile.cthulhu;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Rotations;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.mob.entity.base.EntityImmaterial;
import xol.lostinfinity.util.data.CustomRayTraceResult;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.data.RayTraceBuilder;
import xol.lostinfinity.util.math.LMath;

public class EntityCthulhuBeam extends EntityImmaterial {
   private static final DataParameter<Float> DIR_X;
   private static final DataParameter<Float> DIR_Y;
   private static final DataParameter<Float> DIR_Z;
   public float pitch;
   public float yaw;

   public EntityCthulhuBeam(World worldIn) {
      super(worldIn);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(DIR_X, 0.0F);
      this.field_70180_af.func_187214_a(DIR_Y, 0.0F);
      this.field_70180_af.func_187214_a(DIR_Z, 0.0F);
   }

   public Vec3d getDirection() {
      return new Vec3d((double)(Float)this.field_70180_af.func_187225_a(DIR_X), (double)(Float)this.field_70180_af.func_187225_a(DIR_Y), (double)(Float)this.field_70180_af.func_187225_a(DIR_Z));
   }

   public void setDirection(float x, float y, float z) {
      float a = (float)MathHelper.func_181161_i((double)(x * x + y * y + z * z));
      this.field_70180_af.func_187227_b(DIR_X, x * a);
      this.field_70180_af.func_187227_b(DIR_Y, y * a);
      this.field_70180_af.func_187227_b(DIR_Z, z * a);
   }

   public void func_70071_h_() {
      if (this.field_70173_aa > 45) {
         this.func_70106_y();
      } else if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa >= 15 && this.field_70173_aa < 30 && this.field_70173_aa % 3 == 0) {
            this.damagePlayer();
         }

      }
   }

   public void func_184206_a(DataParameter<?> key) {
      super.func_184206_a(key);
      if (this.field_70170_p.field_72995_K) {
         Rotations rot = LMath.toPitchYaw(this.getDirection());
         this.pitch = rot.func_179415_b();
         this.yaw = rot.func_179416_c();
      }

   }

   private void damagePlayer() {
      CustomRayTraceResult result = RayTraceBuilder.entity(EntityPlayer.class, 64).maxEntity(0).trace(this.field_70170_p, this, this.func_174791_d(), this.getDirection());
      if (result != null && !result.getResultEntities().isEmpty()) {
         for(Entity entity : result.getResultEntities()) {
            EntityPlayer player = (EntityPlayer)entity;
            IMaxAttack.dealTrueDamage(this, player, player.func_110138_aP() * 0.08F);
         }

      }
   }

   static {
      DIR_X = EntityDataManager.func_187226_a(EntityCthulhuBeam.class, DataSerializers.field_187193_c);
      DIR_Y = EntityDataManager.func_187226_a(EntityCthulhuBeam.class, DataSerializers.field_187193_c);
      DIR_Z = EntityDataManager.func_187226_a(EntityCthulhuBeam.class, DataSerializers.field_187193_c);
   }
}
