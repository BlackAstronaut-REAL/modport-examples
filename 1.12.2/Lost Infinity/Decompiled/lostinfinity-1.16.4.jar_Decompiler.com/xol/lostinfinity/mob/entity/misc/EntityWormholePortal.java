package xol.lostinfinity.mob.entity.misc;

import com.google.common.base.Optional;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.item.basics.ItemChanneling;
import xol.lostinfinity.projectile.entity.EntityWormholeShot;

public class EntityWormholePortal extends Entity {
   protected static final DataParameter<Optional<UUID>> CASTER_ID;
   protected static final DataParameter<Float> LOOK_X;
   protected static final DataParameter<Float> LOOK_Y;
   protected static final DataParameter<Float> LOOK_Z;
   protected static final DataParameter<Boolean> SHOOT;

   public EntityWormholePortal(World worldIn) {
      super(worldIn);
      this.func_184224_h(true);
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.getCaster() == null) {
         this.func_70106_y();
      } else if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa % 5 == 0) {
            this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.GENERIC_WEAPON_23, SoundCategory.PLAYERS, 0.5F, 0.6F + this.field_70146_Z.nextFloat() * 0.8F);
         }

         EntityPlayer caster = this.getCaster();
         ItemStack stack = caster.func_184614_ca();
         if (stack.func_77973_b() == ItemInit.wormholeRifle && stack.func_77942_o()) {
            int range = (stack.func_77978_p().func_74762_e("usetype_data") + 1) * 10;
            Vec3d look = caster.func_70040_Z().func_72432_b();
            Vec3d sideVec = caster.func_70040_Z().func_178785_b(((float)Math.PI / 2F));
            Vec3d firstPortalPos = caster.func_174791_d().func_72441_c(-sideVec.field_72450_a / (double)4.0F, (double)caster.field_70131_O / 1.1, -sideVec.field_72449_c / (double)4.0F).func_72441_c(look.field_72450_a, (double)0.0F, look.field_72449_c);
            Vec3d secondPortalPos = firstPortalPos.func_178787_e(look.func_186678_a((double)range));
            if (ItemChanneling.isChanneling(caster, stack)) {
               if (this.getShoot()) {
                  this.func_70634_a(secondPortalPos.field_72450_a, secondPortalPos.field_72448_b, secondPortalPos.field_72449_c);
                  if (this.field_70173_aa % 5 == 0) {
                     Vec3d normLook = caster.func_70040_Z().func_72432_b().func_186678_a((double)1.0F);
                     EntityWormholeShot shot = new EntityWormholeShot(this.field_70170_p, caster);
                     shot.func_70634_a(this.field_70165_t + normLook.field_72450_a, this.field_70163_u + normLook.field_72448_b, this.field_70161_v + normLook.field_72449_c);
                     shot.func_184538_a(caster, caster.field_70125_A, caster.field_70177_z, 0.0F, 1.5F, 0.5F);
                     this.field_70170_p.func_72838_d(shot);
                  }
               } else {
                  this.func_70634_a(firstPortalPos.field_72450_a, firstPortalPos.field_72448_b, firstPortalPos.field_72449_c);
               }
            } else {
               this.func_70106_y();
            }
         } else {
            this.func_70106_y();
         }
      }

   }

   public EntityPlayer getCaster() {
      return ((Optional)this.field_70180_af.func_187225_a(CASTER_ID)).orNull() != null ? this.field_70170_p.func_152378_a((UUID)((Optional)this.field_70180_af.func_187225_a(CASTER_ID)).get()) : null;
   }

   public void setCaster(EntityPlayer player) {
      this.field_70180_af.func_187227_b(CASTER_ID, Optional.fromNullable(player.func_110124_au()));
   }

   protected void func_70088_a() {
      this.field_70180_af.func_187214_a(CASTER_ID, Optional.absent());
      this.field_70180_af.func_187214_a(LOOK_X, 0.0F);
      this.field_70180_af.func_187214_a(LOOK_Y, 0.0F);
      this.field_70180_af.func_187214_a(LOOK_Z, 0.0F);
      this.field_70180_af.func_187214_a(SHOOT, false);
   }

   public void setPlayerLook(Vec3d lookVec) {
      this.field_70180_af.func_187227_b(LOOK_X, (float)lookVec.field_72450_a);
      this.field_70180_af.func_187227_b(LOOK_Y, (float)lookVec.field_72448_b);
      this.field_70180_af.func_187227_b(LOOK_Z, (float)lookVec.field_72449_c);
   }

   protected void func_70037_a(NBTTagCompound compound) {
   }

   protected void func_70014_b(NBTTagCompound compound) {
   }

   public Vec3d getPlayerLook() {
      return new Vec3d((double)(Float)this.field_70180_af.func_187225_a(LOOK_X), (double)(Float)this.field_70180_af.func_187225_a(LOOK_Y), (double)(Float)this.field_70180_af.func_187225_a(LOOK_Z));
   }

   public void setShoot() {
      this.field_70180_af.func_187227_b(SHOOT, true);
   }

   private boolean getShoot() {
      return (Boolean)this.field_70180_af.func_187225_a(SHOOT);
   }

   static {
      CASTER_ID = EntityDataManager.func_187226_a(EntityWormholePortal.class, DataSerializers.field_187203_m);
      LOOK_X = EntityDataManager.func_187226_a(EntityWormholePortal.class, DataSerializers.field_187193_c);
      LOOK_Y = EntityDataManager.func_187226_a(EntityWormholePortal.class, DataSerializers.field_187193_c);
      LOOK_Z = EntityDataManager.func_187226_a(EntityWormholePortal.class, DataSerializers.field_187193_c);
      SHOOT = EntityDataManager.func_187226_a(EntityWormholePortal.class, DataSerializers.field_187198_h);
   }
}
