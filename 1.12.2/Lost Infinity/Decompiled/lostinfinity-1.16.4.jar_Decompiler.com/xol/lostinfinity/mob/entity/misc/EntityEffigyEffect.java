package xol.lostinfinity.mob.entity.misc;

import com.google.common.base.Optional;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.world.World;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityEffigyEffect extends Entity implements IMaxAttack {
   protected static final DataParameter<Optional<UUID>> CASTER_ID;
   protected static final DataParameter<Optional<UUID>> TARGET_ID;

   public EntityEffigyEffect(World worldIn) {
      super(worldIn);
      this.func_184224_h(true);
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      EntityPlayer caster = this.getCaster();
      EntityPlayer target = this.getTarget();
      if ((this.field_70173_aa <= 2 || target != null) && !target.field_70128_L) {
         if (target != null) {
            if (!this.field_70170_p.field_72995_K) {
               this.func_70634_a(target.field_70165_t, target.field_70163_u, target.field_70161_v);
            }

            if (this.field_70173_aa <= 40) {
               if (!this.field_70170_p.field_72995_K) {
                  if (caster != null && this.field_70173_aa % 10 == 0) {
                     IMaxAttack.dealMaxHealth(caster, target, 20);
                  }
               } else {
                  for(double i = (double)0.0F; i <= (double)4.0F; ++i) {
                     this.field_70170_p.func_175688_a(ParticleInit.FLAME_SMALL, target.field_70165_t, target.field_70163_u + 0.4, target.field_70161_v, (this.field_70146_Z.nextDouble() - (double)0.5F) * 0.2, this.field_70146_Z.nextDouble() * 0.2, (this.field_70146_Z.nextDouble() - (double)0.5F) * 0.2, new int[0]);
                  }
               }
            } else if (this.field_70173_aa <= 80) {
               if (!this.field_70170_p.field_72995_K) {
                  if (caster != null && this.field_70173_aa % 10 == 0) {
                     IMaxAttack.dealMaxHealth(caster, target, 10);
                  }
               } else {
                  for(double i = (double)0.0F; i <= (double)4.0F; ++i) {
                     this.field_70170_p.func_175688_a(ParticleInit.FLAME_MEDIUM, target.field_70165_t, target.field_70163_u + 0.4, target.field_70161_v, (this.field_70146_Z.nextDouble() - (double)0.5F) * 0.2, this.field_70146_Z.nextDouble() * 0.2, (this.field_70146_Z.nextDouble() - (double)0.5F) * 0.2, new int[0]);
                  }
               }
            } else if (this.field_70173_aa <= 120) {
               if (!this.field_70170_p.field_72995_K) {
                  if (caster != null && this.field_70173_aa % 10 == 0) {
                     IMaxAttack.dealMaxHealth(caster, target, 5);
                  }
               } else {
                  for(double i = (double)0.0F; i <= (double)4.0F; ++i) {
                     this.field_70170_p.func_175688_a(ParticleInit.FLAME_LARGE, target.field_70165_t, target.field_70163_u + 0.4, target.field_70161_v, (this.field_70146_Z.nextDouble() - (double)0.5F) * 0.2, this.field_70146_Z.nextDouble() * 0.2, (this.field_70146_Z.nextDouble() - (double)0.5F) * 0.2, new int[0]);
                  }
               }
            } else if (!this.field_70170_p.field_72995_K) {
               target.func_70606_j(0.0F);
               this.func_145779_a(ItemInit.lifeSynchronizer, 1);
            } else {
               this.field_70170_p.func_175688_a(ParticleInit.EXPLOSION_RED, target.field_70165_t, target.field_70163_u + 0.4, target.field_70161_v, (double)0.0F, this.field_70146_Z.nextDouble() * 0.2, (double)0.0F, new int[0]);
            }
         }
      } else if (!this.field_70170_p.field_72995_K) {
         this.func_70106_y();
      }

   }

   protected void func_70088_a() {
      this.field_70180_af.func_187214_a(CASTER_ID, Optional.absent());
      this.field_70180_af.func_187214_a(TARGET_ID, Optional.absent());
   }

   protected void func_70037_a(NBTTagCompound compound) {
   }

   protected void func_70014_b(NBTTagCompound compound) {
   }

   public EntityPlayer getCaster() {
      return ((Optional)this.field_70180_af.func_187225_a(CASTER_ID)).orNull() != null ? this.field_70170_p.func_152378_a((UUID)((Optional)this.field_70180_af.func_187225_a(CASTER_ID)).get()) : null;
   }

   public void setCaster(EntityPlayer player) {
      this.field_70180_af.func_187227_b(CASTER_ID, Optional.fromNullable(player.func_110124_au()));
   }

   public EntityPlayer getTarget() {
      return ((Optional)this.field_70180_af.func_187225_a(TARGET_ID)).orNull() != null ? this.field_70170_p.func_152378_a((UUID)((Optional)this.field_70180_af.func_187225_a(TARGET_ID)).get()) : null;
   }

   public void setTarget(UUID id) {
      this.field_70180_af.func_187227_b(TARGET_ID, Optional.fromNullable(id));
   }

   static {
      CASTER_ID = EntityDataManager.func_187226_a(EntityEffigyEffect.class, DataSerializers.field_187203_m);
      TARGET_ID = EntityDataManager.func_187226_a(EntityEffigyEffect.class, DataSerializers.field_187203_m);
   }
}
