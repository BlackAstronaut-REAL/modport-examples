package xol.lostinfinity.block.tileentity;

import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ITickable;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.util.damagesource.DeathMessage;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class TileEntityVoidVacuum extends TileEntity implements ITickable {
   boolean active = false;
   EntityLivingBase target = null;
   boolean hasPulled = false;

   public void resetPulled() {
      this.hasPulled = false;
   }

   public void setTarget(EntityLivingBase target) {
      this.target = target;
   }

   public EntityLivingBase getTarget() {
      return this.target;
   }

   public void setActive(boolean active) {
      this.active = active;
   }

   public boolean getActive() {
      return this.active;
   }

   public boolean shouldRenderInPass(int pass) {
      return true;
   }

   public AxisAlignedBB getRenderBoundingBox() {
      AxisAlignedBB bb = INFINITE_EXTENT_AABB;
      return bb;
   }

   @SideOnly(Side.CLIENT)
   public double func_145833_n() {
      return (double)65536.0F;
   }

   public void func_73660_a() {
      if (!this.field_145850_b.field_72995_K) {
         this.field_145850_b.func_184138_a(this.func_174877_v(), this.field_145850_b.func_180495_p(this.func_174877_v()), this.field_145850_b.func_180495_p(this.func_174877_v()), 2);
         if (this.active && !this.hasPulled && this.target != null) {
            Vec3d vecPos = new Vec3d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p());
            double dist = this.target.func_174791_d().func_72438_d(vecPos);
            if (dist < (double)1.5F) {
               this.hasPulled = true;
               this.active = false;
               this.target.func_70606_j(0.0F);
               DeathMessage.broadcastDeathMessage(this.target.func_184102_h(), TextFmt.Red + this.target.func_70005_c_() + " was sucked into the void.");
               this.target = null;
               EntityItem bone = new EntityItem(this.field_145850_b, (double)this.field_174879_c.func_177958_n(), (double)(this.field_174879_c.func_177956_o() + 1), (double)this.field_174879_c.func_177952_p(), new ItemStack(ItemInit.voidsplitBone));
               bone.field_70159_w = (double)0.0F;
               bone.field_70181_x = (double)0.0F;
               bone.field_70179_y = (double)0.0F;
               this.field_145850_b.func_72838_d(bone);
               CustomParticleConfig config1 = new CustomParticleConfig();
               config1.createInstance().setParticle(ParticleInit.CORRUPTION_MAGIC).setSpread((double)4.0F, (double)1.0F, (double)4.0F).setCount(10).setIgnoreRange(true);
               IParticleSpawner.spawnParticle(this.field_145850_b, config1, (double)this.field_174879_c.func_177958_n(), (double)(this.field_174879_c.func_177956_o() + 1), (double)this.field_174879_c.func_177952_p());
               this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SoundInit.ELECTRIC_WOOSH, SoundCategory.BLOCKS, 1.5F, 1.0F);
            } else {
               Vec3d pullDir = vecPos.func_178788_d(this.target.func_174791_d());
               pullDir = pullDir.func_72432_b();
               this.target.func_70024_g(pullDir.field_72450_a / (double)5.0F, pullDir.field_72448_b / (double)5.0F + (double)0.1F, pullDir.field_72449_c / (double)5.0F);
               this.target.field_70133_I = true;
            }
         }
      }

   }

   public NBTTagCompound func_189517_E_() {
      NBTTagCompound compound = super.func_189517_E_();
      if (this.target != null) {
         compound.func_186854_a("PlayerID", this.target.func_110124_au());
      } else {
         compound.func_82580_o("PlayerID");
      }

      return compound;
   }

   public void handleUpdateTag(NBTTagCompound tag) {
      if (tag.func_186855_b("PlayerID") && tag.func_186857_a("PlayerID") != null) {
         this.target = this.entityByID(tag.func_186857_a("PlayerID"));
         if (this.target != null && !this.target.field_70128_L) {
            this.active = true;
         } else {
            System.out.println("failed");
            this.active = false;
         }
      } else {
         this.active = false;
      }

      super.handleUpdateTag(tag);
   }

   public SPacketUpdateTileEntity func_189518_D_() {
      return new SPacketUpdateTileEntity(this.func_174877_v(), 1, this.func_189517_E_());
   }

   public void onDataPacket(NetworkManager net, SPacketUpdateTileEntity pkt) {
      this.handleUpdateTag(pkt.func_148857_g());
   }

   private EntityLivingBase entityByID(UUID id) {
      for(Entity e : this.field_145850_b.func_72910_y()) {
         if (e.func_110124_au().equals(id) && e instanceof EntityLivingBase) {
            return (EntityLivingBase)e;
         }
      }

      return null;
   }
}
