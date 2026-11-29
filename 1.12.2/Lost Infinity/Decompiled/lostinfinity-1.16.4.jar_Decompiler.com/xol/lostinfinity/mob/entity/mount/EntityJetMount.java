package xol.lostinfinity.mob.entity.mount;

import java.util.ArrayList;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.item.classify.IMovingSoundSource;
import xol.lostinfinity.mob.entity.base.EntityMultipleLivesMount;
import xol.lostinfinity.mob.entity.misc.EntityCourseRing;
import xol.lostinfinity.util.math.LMath;

public class EntityJetMount extends EntityMultipleLivesMount implements IMovingSoundSource {
   private static final double ACCELERATION = (double)1.0F;
   private static final double AIR_DRAG = 0.1;
   private static final int NUM_RINGS = 15;
   private int ringCount = 0;
   private ArrayList<UUID> ringIds = new ArrayList();

   public EntityJetMount(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.0F, 1.0F);
   }

   protected void func_184651_r() {
   }

   public void func_70106_y() {
      super.func_70106_y();
      if (!this.field_70170_p.field_72995_K) {
         this.clearRings();
      }

   }

   private void clearRings() {
      if (this.ringIds != null && !this.ringIds.isEmpty()) {
         for(UUID ringId : this.ringIds) {
            Entity entity = this.field_70170_p.func_73046_m().func_175576_a(ringId);
            if (entity != null) {
               ((EntityCourseRing)entity).func_70106_y();
            }
         }

         this.ringIds.clear();
      }

   }

   public void func_191986_a(float strafe, float vertical, float forward) {
      if (!this.field_70170_p.field_72995_K && this.field_70173_aa % 30 == 0) {
         this.playSoundAround(SoundInit.DRAGON_FIRE_BREATH, SoundCategory.PLAYERS, this, 5.0F, 0.3F, false, 0);
      }

      if (this.func_184207_aI() && this.func_82171_bF() && !this.field_70128_L) {
         EntityLivingBase entitylivingbase = (EntityLivingBase)this.func_184179_bs();
         if (entitylivingbase != null) {
            this.func_70101_b(entitylivingbase.field_70177_z, entitylivingbase.field_70125_A * 0.5F);
            this.field_70126_B = this.field_70177_z;
            this.field_70761_aq = this.field_70177_z;
            this.field_70759_as = this.field_70761_aq;
            if (this.field_70170_p.field_72995_K && entitylivingbase == Minecraft.func_71410_x().field_71439_g) {
               Vec3d accel = Minecraft.func_71410_x().field_71439_g.func_70040_Z().func_186678_a((double)1.0F);
               Vec3d trail = (new Vec3d((double)0.0F, (double)0.0F, (double)0.0F)).func_178788_d(accel);
               trail = LMath.fastNormalize(trail);
               if (this.field_70173_aa % 2 == 0) {
                  for(double i = (double)0.0F; i < (double)6.0F; i += 0.2) {
                     this.field_70170_p.func_175688_a(ParticleInit.FLAME_LARGE, this.field_70146_Z.nextDouble() * (double)0.5F - (double)0.25F + this.field_70165_t + trail.field_72450_a * i - this.func_189651_aD().field_72450_a * (double)2.0F, this.field_70146_Z.nextDouble() * (double)0.5F - (double)0.25F + this.field_70163_u + (double)this.field_70131_O / (double)2.0F + trail.field_72448_b * i - this.func_189651_aD().field_72448_b * (double)2.0F, this.field_70146_Z.nextDouble() * (double)0.5F - (double)0.25F + this.field_70161_v + trail.field_72449_c - this.func_189651_aD().field_72449_c * (double)2.0F, (double)0.0F, 0.1, (double)0.0F, new int[0]);
                  }
               }

               this.field_70159_w += accel.field_72450_a * 0.05;
               this.field_70181_x += accel.field_72448_b * 0.05;
               this.field_70179_y += accel.field_72449_c * 0.05;
               this.field_70159_w += -0.1 * this.field_70159_w * 0.05;
               this.field_70181_x += -0.1 * this.field_70181_x * 0.05;
               this.field_70179_y += -0.1 * this.field_70179_y * 0.05;
            } else {
               this.field_70159_w = (double)0.0F;
               this.field_70181_x = (double)0.0F;
               this.field_70179_y = (double)0.0F;
            }

            this.func_70659_e((float)this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111126_e());
            boolean prevGround = this.field_70122_E;
            this.field_70122_E = true;
            double velX = this.field_70159_w;
            double velY = this.field_70181_x;
            double velZ = this.field_70179_y;
            this.originalTravel(0.0F, 0.0F, 0.0F);
            this.field_70159_w = velX;
            this.field_70181_x = velY;
            this.field_70179_y = velZ;
            this.field_70122_E = prevGround;
            this.prevSpeed = this.speed;
            this.speed = (float)LMath.fastLength(this.field_70159_w, (double)0.0F, this.field_70179_y);
         }
      } else {
         this.originalTravel(strafe, vertical, forward);
      }

      this.updateOnGroundState();
   }

   public void startCourse(EntityPlayer player) {
      this.ringCount = 0;
      this.placeRings(player.func_174811_aO(), this.func_180425_c(), 0);
      Entity entity = this.field_70170_p.func_73046_m().func_175576_a((UUID)this.ringIds.get(0));
      if (entity != null) {
         ((EntityCourseRing)entity).setNext();
      }

      player.func_145747_a(new TextComponentString(TextFmt.Gold + "Navigate through the rings!"));
   }

   private void placeRings(EnumFacing facing, BlockPos pos, int i) {
      if (i != 15) {
         EnumFacing nextFacing;
         Vec3i forwardDir;
         switch (facing) {
            case WEST:
               forwardDir = new Vec3i(-1, 0, 0);
               nextFacing = EnumFacing.NORTH;
               break;
            case NORTH:
               forwardDir = new Vec3i(0, 0, -1);
               nextFacing = EnumFacing.EAST;
               break;
            case EAST:
               forwardDir = new Vec3i(1, 0, 0);
               nextFacing = EnumFacing.SOUTH;
               break;
            case SOUTH:
               forwardDir = new Vec3i(0, 0, 1);
               nextFacing = EnumFacing.WEST;
               break;
            default:
               forwardDir = new Vec3i(0, 0, 1);
               nextFacing = EnumFacing.WEST;
         }

         int randForward = this.field_70146_Z.nextInt(20) + 40;
         int randX = this.field_70146_Z.nextInt(17) - 8;
         int randZ = this.field_70146_Z.nextInt(17) - 8;
         int randY = this.field_70146_Z.nextInt(7);
         BlockPos chunkPos = new BlockPos(pos.func_177958_n() + randX + forwardDir.func_177958_n() * randForward, 0, pos.func_177952_p() + randZ + forwardDir.func_177952_p() * randForward);
         if (!this.field_70170_p.func_175726_f(chunkPos).func_177410_o()) {
            this.field_70170_p.func_175726_f(chunkPos).func_76631_c();
         }

         int height = this.field_70170_p.func_189649_b(pos.func_177958_n() + randX + forwardDir.func_177958_n() * randForward, pos.func_177952_p() + randZ + forwardDir.func_177952_p() * randForward) + randY + 10;
         BlockPos curPos = new BlockPos(pos.func_177958_n() + randX + forwardDir.func_177958_n() * randForward, height, pos.func_177952_p() + randZ + forwardDir.func_177952_p() * randForward);
         EntityCourseRing ring = new EntityCourseRing(this.field_70170_p);
         ring.setOwner((EntityPlayer)this.func_184179_bs());
         ring.func_70634_a((double)curPos.func_177958_n(), (double)curPos.func_177956_o(), (double)curPos.func_177952_p());
         ring.setFacing(facing);
         ring.setIndex(i);
         this.field_70170_p.func_72838_d(ring);
         if (ring != null && !ring.field_70128_L) {
            this.ringIds.add(ring.func_110124_au());
            if (this.field_70146_Z.nextInt(3) == 0) {
               this.placeRings(nextFacing, curPos, i + 1);
            } else {
               this.placeRings(facing, curPos, i + 1);
            }

         } else {
            this.placeRings(facing, pos, height);
         }
      }
   }

   public int getRingIndex() {
      return this.ringCount;
   }

   public void progressCourse(EntityPlayer player) {
      ++this.ringCount;
      if (this.ringCount == 15) {
         this.ringCount = 0;
         player.func_145747_a(new TextComponentString(TextFmt.Green + "Course Complete!"));
         player.func_191521_c(new ItemStack(ItemInit.navigationMechanism, 1));
         this.func_70106_y();
      } else if (this.ringIds != null && this.ringIds.size() > this.ringCount) {
         Entity entity = this.field_70170_p.func_73046_m().func_175576_a((UUID)this.ringIds.get(this.ringCount));
         if (entity != null && !entity.field_70128_L && this.field_70170_p.field_72996_f.contains(entity)) {
            if (!this.field_70170_p.func_72964_e(entity.field_70176_ah, entity.field_70164_aj).func_177410_o()) {
               this.field_70170_p.func_72964_e(entity.field_70176_ah, entity.field_70164_aj).func_76631_c();
            }

            ((EntityCourseRing)entity).setNext();
         }
      }

   }

   public void func_70014_b(NBTTagCompound tag) {
      super.func_70014_b(tag);

      for(int i = 0; i < this.ringIds.size(); ++i) {
         tag.func_186854_a("ringId" + i, (UUID)this.ringIds.get(i));
      }

   }

   public void func_70037_a(NBTTagCompound tag) {
      super.func_70037_a(tag);
      this.ringIds.clear();

      for(int i = 0; i < 15; ++i) {
         this.ringIds.add(tag.func_186857_a("ringId" + i));
      }

   }
}
