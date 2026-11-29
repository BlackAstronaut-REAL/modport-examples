package xol.lostinfinity.mob.entity.misc;

import com.google.common.base.Optional;
import java.util.ArrayList;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.mob.entity.base.EntityImmaterial;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityPlasmaSlicer extends Entity {
   protected static final DataParameter<Optional<UUID>> EMITTER_ID;
   protected static final DataParameter<Optional<UUID>> RECEIVER_ID;
   private static final float collapseDist = 2.5F;
   private int collapseTimer = 60;
   private static final float distRange = 25.0F;
   protected static final DataParameter<Float> STABLE_DIST;

   public EntityPlasmaSlicer(World worldIn) {
      super(worldIn);
      this.func_184224_h(true);
   }

   public float getCollapseDist() {
      return 2.5F;
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      EntityPlayer emitter = this.getEmitter();
      EntityPlayer receiver = this.getReceiver();
      if ((this.field_70173_aa <= 2 || emitter != null) && receiver != null) {
         if (!this.field_70170_p.field_72995_K) {
            if (emitter.func_184614_ca().func_77973_b() != ItemInit.plasmaEmitter || receiver.func_184614_ca().func_77973_b() != ItemInit.plasmaReceiver) {
               this.func_70106_y();
               return;
            }

            if (this.field_70173_aa % 80 == 0) {
               float curDist = this.getStableDist();

               float newDist;
               for(newDist = Math.max(this.field_70146_Z.nextFloat() * 25.0F, 8.0F); Math.abs(curDist - newDist) > 6.0F; newDist = Math.max(this.field_70146_Z.nextFloat() * 25.0F, 8.0F)) {
               }

               this.setStableDist(newDist);
            }

            float dist = emitter.func_70032_d(receiver);
            this.func_70634_a(emitter.field_70165_t, emitter.field_70163_u + (double)emitter.field_70131_O / (double)2.0F, emitter.field_70161_v);
            if (this.field_70173_aa % 4 == 0) {
               ArrayList<EntityLivingBase> hitEntities = new ArrayList();
               Vec3d start = this.func_174791_d();
               Vec3d end = receiver.func_174791_d().func_72441_c((double)0.0F, (double)receiver.field_70131_O / (double)2.0F, (double)0.0F);
               Vec3d dir = end.func_178788_d(start).func_72432_b();

               for(double i = (double)0.0F; i < (double)dist; i += (double)0.5F) {
                  Vec3d pos = start.func_72441_c(dir.field_72450_a * i, dir.field_72448_b * i, dir.field_72449_c * i);
                  double radius = (double)1.0F;
                  AxisAlignedBB checkBox = new AxisAlignedBB(pos.field_72450_a - radius, pos.field_72448_b - radius, pos.field_72449_c - radius, pos.field_72450_a + radius, pos.field_72448_b + radius, pos.field_72449_c + radius);

                  for(EntityLivingBase entity : this.field_70170_p.func_72872_a(EntityLivingBase.class, checkBox)) {
                     if (!(entity instanceof EntityImmaterial) && !entity.func_110124_au().equals(emitter.func_110124_au()) && !entity.func_110124_au().equals(receiver.func_110124_au()) && !hitEntities.contains(entity)) {
                        if (IMaxAttack.dealTrueDamage(emitter, entity, entity.func_110138_aP() * 0.1F).wasTargetKilled() && entity instanceof EntityPlayer) {
                           EntityItem reward = new EntityItem(this.field_70170_p, entity.field_70165_t, entity.field_70163_u + 0.4, entity.field_70161_v, new ItemStack(ItemInit.plasmaticCranium));
                           reward.field_70159_w = (double)0.0F;
                           reward.field_70181_x = (double)0.0F;
                           reward.field_70179_y = (double)0.0F;
                           this.field_70170_p.func_72838_d(reward);
                        }

                        hitEntities.add(entity);
                     }
                  }
               }
            }

            if (Math.abs(dist - this.getStableDist()) > 2.5F) {
               if (this.field_70173_aa % 20 == 0) {
                  if (dist - this.getStableDist() < -1.25F) {
                     emitter.func_145747_a(new TextComponentString("You are too close together, move apart to stabilize the plasma!"));
                     receiver.func_145747_a(new TextComponentString("You are too close together, move apart to stabilize the plasma!"));
                  } else if (dist - this.getStableDist() > 1.25F) {
                     emitter.func_145747_a(new TextComponentString("You are too far apart, move closer to stabilize the plasma!"));
                     receiver.func_145747_a(new TextComponentString("You are too far apart, move closer to stabilize the plasma!"));
                  }
               }

               if (this.collapseTimer > 0) {
                  --this.collapseTimer;
               } else {
                  emitter.func_145747_a(new TextComponentString(TextFmt.Dark_Red + "Plasma Destabilized"));
                  receiver.func_145747_a(new TextComponentString(TextFmt.Dark_Red + "Plasma Destabilized"));
                  this.func_70106_y();
               }
            } else {
               this.collapseTimer = 60;
            }
         }
      } else if (!this.field_70170_p.field_72995_K) {
         this.func_70106_y();
      }

   }

   public EntityPlayer getEmitter() {
      return ((Optional)this.field_70180_af.func_187225_a(EMITTER_ID)).orNull() != null ? this.field_70170_p.func_152378_a((UUID)((Optional)this.field_70180_af.func_187225_a(EMITTER_ID)).get()) : null;
   }

   public void setEmitter(EntityPlayer player) {
      this.field_70180_af.func_187227_b(EMITTER_ID, Optional.fromNullable(player.func_110124_au()));
   }

   public EntityPlayer getReceiver() {
      return ((Optional)this.field_70180_af.func_187225_a(RECEIVER_ID)).orNull() != null ? this.field_70170_p.func_152378_a((UUID)((Optional)this.field_70180_af.func_187225_a(RECEIVER_ID)).get()) : null;
   }

   public void setReceiver(EntityPlayer player) {
      this.field_70180_af.func_187227_b(RECEIVER_ID, Optional.fromNullable(player.func_110124_au()));
   }

   public void setStableDist(float dist) {
      this.field_70180_af.func_187227_b(STABLE_DIST, dist);
   }

   public float getStableDist() {
      return (Float)this.field_70180_af.func_187225_a(STABLE_DIST);
   }

   protected void func_70088_a() {
      this.field_70180_af.func_187214_a(EMITTER_ID, Optional.absent());
      this.field_70180_af.func_187214_a(RECEIVER_ID, Optional.absent());
      this.field_70180_af.func_187214_a(STABLE_DIST, 0.0F);
   }

   protected void func_70037_a(NBTTagCompound compound) {
   }

   protected void func_70014_b(NBTTagCompound compound) {
   }

   static {
      EMITTER_ID = EntityDataManager.func_187226_a(EntityPlasmaSlicer.class, DataSerializers.field_187203_m);
      RECEIVER_ID = EntityDataManager.func_187226_a(EntityPlasmaSlicer.class, DataSerializers.field_187203_m);
      STABLE_DIST = EntityDataManager.func_187226_a(EntityPlasmaSlicer.class, DataSerializers.field_187193_c);
   }
}
