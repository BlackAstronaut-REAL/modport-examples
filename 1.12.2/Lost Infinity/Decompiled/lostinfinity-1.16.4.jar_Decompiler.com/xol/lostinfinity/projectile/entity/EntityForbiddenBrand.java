package xol.lostinfinity.projectile.entity;

import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.util.data.CustomDamageResult;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityForbiddenBrand extends Entity implements IMaxAttack {
   private EntityPlayer creator = null;
   private EntityLivingBase target = null;
   private float rotation = 0.0F;
   private UUID targetID = null;

   public EntityForbiddenBrand(World worldIn) {
      super(worldIn);
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (!this.field_70170_p.field_72995_K) {
         if (this.targetID != null) {
            this.target = this.field_70170_p.func_152378_a(this.targetID);
            this.targetID = null;
         }

         if (this.creator != null && this.target != null) {
            if (this.field_70173_aa % 3 == 0) {
               this.func_70634_a(this.target.field_70165_t, this.target.field_70163_u + (double)(this.target.field_70131_O / 2.0F), this.target.field_70161_v);
            }

            if (this.field_70173_aa % 10 == 0) {
               CustomDamageResult dr = IMaxAttack.dealMaxHealth(this.creator, this.target, 3);
               if (dr.wasTargetKilled() && this.target instanceof EntityPlayer) {
                  this.targetID = this.target.func_110124_au();
               }
            }

            if (this.field_70173_aa % 20 == 0) {
               this.func_184185_a(SoundInit.GENERIC_WEAPON_12, 1.0F, 0.8F + this.field_70146_Z.nextFloat() * 0.4F);
            }
         } else if (this.field_70173_aa > 5) {
            this.func_70106_y();
         }

         if (this.field_70173_aa >= 800) {
            this.func_70106_y();
         }
      } else {
         float growthDist = 8.0F;
         this.rotation += 0.15F;
         double velocity_x = (double)growthDist * Math.cos((double)this.rotation);
         double velocity_z = (double)growthDist * Math.sin((double)this.rotation);

         for(int i = 0; i < 3; ++i) {
            if (this.field_70173_aa % 80 < 40) {
               this.field_70170_p.func_175688_a(ParticleInit.BLIGHT_SPELL_PINK, this.field_70165_t + velocity_x / (double)2.0F, this.field_70163_u, this.field_70161_v + velocity_z / (double)2.0F, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
            } else {
               this.field_70170_p.func_175688_a(ParticleInit.BLIGHT_SPELL_GREEN, this.field_70165_t + velocity_x / (double)2.0F, this.field_70163_u, this.field_70161_v + velocity_z / (double)2.0F, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
            }
         }
      }

   }

   public void setTarget(EntityLivingBase target) {
      this.target = target;
   }

   public void setCreator(EntityPlayer creator) {
      this.creator = creator;
   }

   protected void func_70037_a(NBTTagCompound compound) {
   }

   protected void func_70014_b(NBTTagCompound compound) {
   }

   protected void func_70088_a() {
   }
}
