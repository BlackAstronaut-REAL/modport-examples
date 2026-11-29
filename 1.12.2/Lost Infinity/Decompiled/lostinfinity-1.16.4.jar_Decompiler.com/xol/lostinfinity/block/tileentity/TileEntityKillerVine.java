package xol.lostinfinity.block.tileentity;

import java.util.ArrayList;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityOwnable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ITickable;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.block.misc.BlockKillerVine;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.mob.entity.base.EntityImmaterial;
import xol.lostinfinity.util.data.IMaxAttack;

public class TileEntityKillerVine extends TileEntity implements ITickable, IMaxAttack {
   private int ticks = 0;
   private boolean killer = false;
   private UUID placer = null;
   private ArrayList<VineNode> nodes = new ArrayList();

   public void func_73660_a() {
      ++this.ticks;
      if (this.killer) {
         int radius = 15;

         for(EntityLivingBase entity : this.field_145850_b.func_72872_a(EntityLivingBase.class, new AxisAlignedBB(this.field_174879_c.func_177982_a(-radius, -1, -radius), this.field_174879_c.func_177982_a(radius, radius, radius)))) {
            if (entity != null && !entity.field_70128_L && !(entity instanceof EntityImmaterial) && (this.placer == null || !this.placer.equals(entity.func_110124_au())) && (!(entity instanceof IEntityOwnable) || ((IEntityOwnable)entity).func_184753_b() == null || !((IEntityOwnable)entity).func_184753_b().equals(this.placer))) {
               ArrayList<VineNode> toRemove = new ArrayList();
               boolean found = false;
               int growth = 0;

               for(VineNode node : this.nodes) {
                  if (node.getEntity() != null && !node.getEntity().field_70128_L) {
                     if (node.getEntity() == entity) {
                        node.grow();
                        growth = node.getGrowth();
                        found = true;
                        break;
                     }
                  } else {
                     toRemove.add(node);
                  }
               }

               this.nodes.removeAll(toRemove);
               if (!found) {
                  this.nodes.add(new VineNode(entity));
               }

               if (!this.field_145850_b.field_72995_K && growth >= 20) {
                  double xDiff = -entity.field_70165_t + (double)this.field_174879_c.func_177958_n() + (double)0.5F;
                  double yDiff = -entity.field_70163_u + (double)this.field_174879_c.func_177956_o() + (double)1.0F;
                  double zDiff = -entity.field_70161_v + (double)this.field_174879_c.func_177952_p() + (double)0.5F;
                  Vec3d pullDir = new Vec3d(xDiff, yDiff, zDiff);
                  pullDir = pullDir.func_72432_b();
                  double dist = entity.func_174791_d().func_72438_d(new Vec3d((double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p()));
                  if (dist > (double)10.0F) {
                     entity.func_70024_g(pullDir.field_72450_a / (double)3.0F, pullDir.field_72448_b / (double)3.0F + 0.05, pullDir.field_72449_c / (double)3.0F);
                  } else {
                     entity.func_70024_g(pullDir.field_72450_a / (double)10.0F, pullDir.field_72448_b / (double)10.0F + 0.05, pullDir.field_72449_c / (double)10.0F);
                     if (dist < (double)3.0F) {
                        if (this.placer != null) {
                           EntityPlayer placerPlayer = this.field_145850_b.func_152378_a(this.placer);
                           if (placerPlayer != null) {
                              boolean killed = IMaxAttack.dealTrueDamage(placerPlayer, entity, entity.func_110138_aP() * 0.1F).wasTargetKilled();
                              if (killed && entity instanceof EntityPlayer) {
                                 placerPlayer.func_191521_c(new ItemStack(ItemInit.entangledHeart));
                              }
                           }
                        } else {
                           IMaxAttack.dealPotionDamage(entity, entity.func_110138_aP() * 0.1F);
                        }
                     }
                  }

                  entity.field_70133_I = true;
               }
            }
         }
      }

      if (!this.field_145850_b.field_72995_K) {
         if (this.placer == null) {
            EntityPlayer placerEntity = this.field_145850_b.func_184137_a((double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), (double)10.0F, false);
            if (placerEntity != null) {
               this.placer = placerEntity.func_110124_au();
            }
         }

         if (this.ticks % 10 == 0) {
            this.doBlockUpdate();
            if (!this.killer && ((BlockKillerVine)BlockInit.killerVine).getCropAge(this.field_145850_b.func_180495_p(this.field_174879_c)) == 7) {
               this.killer = true;
            }
         }
      }

   }

   public boolean isKiller() {
      return this.killer;
   }

   public ArrayList<VineNode> getNodes() {
      return this.nodes;
   }

   public UUID getPlacer() {
      return this.getPlacer();
   }

   public NBTTagCompound func_189515_b(NBTTagCompound compound) {
      super.func_189515_b(compound);
      compound.func_74757_a("killer", this.killer);
      if (this.placer != null) {
         compound.func_186854_a("Placer", this.placer);
      }

      return compound;
   }

   public void func_145839_a(NBTTagCompound compound) {
      super.func_145839_a(compound);
      this.killer = compound.func_74767_n("killer");
      this.placer = compound.func_186857_a("Placer");
   }

   @Nullable
   public SPacketUpdateTileEntity func_189518_D_() {
      return new SPacketUpdateTileEntity(this.func_174877_v(), 0, this.func_189517_E_());
   }

   public NBTTagCompound func_189517_E_() {
      return this.func_189515_b(new NBTTagCompound());
   }

   public void onDataPacket(NetworkManager net, SPacketUpdateTileEntity pkt) {
      this.handleUpdateTag(pkt.func_148857_g());
   }

   protected void doBlockUpdate() {
      IBlockState state = this.field_145850_b.func_180495_p(this.func_174877_v());
      this.field_145850_b.func_184138_a(this.func_174877_v(), state, state, 3);
   }

   public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newSate) {
      return world.func_180495_p(pos).func_177230_c() != BlockInit.killerVine;
   }

   public void setPlacer(EntityPlayer placer) {
      this.placer = placer.func_110124_au();
   }

   public class VineNode {
      private EntityLivingBase entity;
      private int growth;

      public VineNode(EntityLivingBase entity) {
         this.entity = entity;
         this.growth = 0;
      }

      public EntityLivingBase getEntity() {
         return this.entity;
      }

      public int getGrowth() {
         return this.growth;
      }

      public void grow() {
         ++this.growth;
      }
   }
}
