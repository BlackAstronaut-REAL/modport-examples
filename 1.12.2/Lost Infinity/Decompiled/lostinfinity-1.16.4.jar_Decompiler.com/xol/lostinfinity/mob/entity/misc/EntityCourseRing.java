package xol.lostinfinity.mob.entity.misc;

import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.mount.EntityJetMount;

public class EntityCourseRing extends Entity {
   protected static final DataParameter<EnumFacing> FACING;
   protected static final DataParameter<Integer> INDEX;
   protected static final DataParameter<Boolean> NEXT;
   private UUID ownerId = null;

   public EntityCourseRing(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.0F, 1.0F);
   }

   public void func_70030_z() {
      super.func_70030_z();
      if (!this.field_70170_p.field_72995_K && this.field_70173_aa > 10) {
         boolean found = false;

         for(EntityPlayerMP player : this.field_70170_p.func_73046_m().func_184103_al().func_181057_v()) {
            if (player.func_110124_au().equals(this.ownerId)) {
               found = true;
            }
         }

         if (!found) {
            this.func_70106_y();
         }
      }

      if (this.field_70170_p.field_72995_K && this.field_70173_aa % 10 == 0) {
         Vec3d rightDir;
         switch (this.getFacing()) {
            case WEST:
               rightDir = new Vec3d((double)0.0F, (double)0.0F, (double)-1.0F);
               break;
            case NORTH:
               rightDir = new Vec3d((double)1.0F, (double)0.0F, (double)0.0F);
               break;
            case EAST:
               rightDir = new Vec3d((double)0.0F, (double)0.0F, (double)1.0F);
               break;
            case SOUTH:
               rightDir = new Vec3d((double)-1.0F, (double)0.0F, (double)0.0F);
               break;
            default:
               rightDir = new Vec3d((double)-1.0F, (double)0.0F, (double)0.0F);
         }

         double radius = (double)3.0F;

         for(double i = (double)0.0F; i < (Math.PI * 2D); i += 0.2) {
            double x = rightDir.field_72450_a * Math.cos(i) * radius;
            double z = rightDir.field_72449_c * Math.cos(i) * radius;
            double y = Math.sin(i) * radius;
            if (this.getNext()) {
               this.field_70170_p.func_175688_a(ParticleInit.LIGHT_FIZZLE, this.field_70165_t + x, this.field_70163_u + y, this.field_70161_v + z, (this.field_70146_Z.nextDouble() - (double)0.5F) * 0.01, (this.field_70146_Z.nextDouble() - (double)0.5F) * 0.01, (this.field_70146_Z.nextDouble() - (double)0.5F) * 0.01, new int[0]);
            } else {
               this.field_70170_p.func_175688_a(ParticleInit.DARK_FIZZLE, this.field_70165_t + x, this.field_70163_u + y, this.field_70161_v + z, (this.field_70146_Z.nextDouble() - (double)0.5F) * 0.01, (this.field_70146_Z.nextDouble() - (double)0.5F) * 0.01, (this.field_70146_Z.nextDouble() - (double)0.5F) * 0.01, new int[0]);
            }
         }
      }

   }

   private EnumFacing getFacing() {
      return (EnumFacing)this.field_70180_af.func_187225_a(FACING);
   }

   private int getIndex() {
      return (Integer)this.field_70180_af.func_187225_a(INDEX);
   }

   public void func_70100_b_(EntityPlayer entityIn) {
      super.func_70100_b_(entityIn);
      if (!this.field_70170_p.field_72995_K && !this.field_70128_L) {
         Entity mount = entityIn.func_184208_bv();
         if (mount instanceof EntityJetMount) {
            EntityJetMount jetMount = (EntityJetMount)mount;
            if (this.getNext()) {
               jetMount.progressCourse(entityIn);
               this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.GAME_DING, SoundCategory.PLAYERS, 1.0F, 0.8F + this.field_70146_Z.nextFloat() * 0.4F);
               this.func_70106_y();
            }
         }
      }

   }

   protected void func_70088_a() {
      this.field_70180_af.func_187214_a(FACING, EnumFacing.NORTH);
      this.field_70180_af.func_187214_a(INDEX, 0);
      this.field_70180_af.func_187214_a(NEXT, false);
   }

   public void setFacing(EnumFacing facing) {
      this.field_70180_af.func_187227_b(FACING, facing);
   }

   public void setIndex(int i) {
      this.field_70180_af.func_187227_b(INDEX, i);
   }

   protected void func_70037_a(NBTTagCompound compound) {
      this.ownerId = compound.func_186857_a("ownerID");
   }

   protected void func_70014_b(NBTTagCompound compound) {
      compound.func_186854_a("ownerID", this.ownerId);
   }

   private boolean getNext() {
      return (Boolean)this.field_70180_af.func_187225_a(NEXT);
   }

   public void setNext() {
      this.field_70180_af.func_187227_b(NEXT, true);
   }

   public void setOwner(EntityPlayer owner) {
      this.ownerId = owner.func_110124_au();
   }

   static {
      FACING = EntityDataManager.func_187226_a(EntityCourseRing.class, DataSerializers.field_187202_l);
      INDEX = EntityDataManager.func_187226_a(EntityCourseRing.class, DataSerializers.field_187192_b);
      NEXT = EntityDataManager.func_187226_a(EntityCourseRing.class, DataSerializers.field_187198_h);
   }
}
