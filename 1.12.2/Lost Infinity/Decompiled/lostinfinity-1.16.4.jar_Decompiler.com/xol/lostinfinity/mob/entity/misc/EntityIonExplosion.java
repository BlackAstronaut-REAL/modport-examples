package xol.lostinfinity.mob.entity.misc;

import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityImmaterial;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityIonExplosion extends EntityImmaterial implements IMaxAttack {
   private UUID creator_UUID;
   private boolean hasExploded = false;

   public EntityIonExplosion(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.001F, 0.001F);
      this.func_184224_h(true);
      this.func_82142_c(true);
      this.func_189654_d(true);
   }

   public void func_70014_b(NBTTagCompound tag) {
      super.func_70014_b(tag);
      tag.func_186854_a("CreatorUUID", this.creator_UUID);
   }

   public void func_70037_a(NBTTagCompound tag) {
      super.func_70037_a(tag);
      this.creator_UUID = tag.func_186857_a("CreatorUUID");
   }

   public void setCreator(UUID uuid) {
      this.creator_UUID = uuid;
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.field_70170_p.field_72995_K) {
         double radius = (double)(5 + this.field_70173_aa);

         for(float angle = 0.0F; (double)angle <= (Math.PI * 2D); angle = (float)((double)angle + (Math.PI / 8D))) {
            double velocity_x = radius * Math.cos((double)angle);
            double velocity_z = radius * Math.sin((double)angle);
            this.field_70170_p.func_175682_a(ParticleInit.ION_BLAST, true, this.field_70165_t + velocity_x, this.field_70163_u + (double)3.0F, this.field_70161_v + velocity_z, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
            this.field_70170_p.func_175682_a(ParticleInit.NUCLEAR_BLAST, true, this.field_70165_t + velocity_x / (double)2.0F, this.field_70163_u + (double)6.0F, this.field_70161_v + velocity_z / (double)2.0F, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
         }
      }

      if (!this.field_70170_p.field_72995_K) {
         if (!this.hasExploded && this.field_70173_aa >= 1 && this.creator_UUID != null) {
            this.explosion();
         }

         if (this.field_70173_aa >= 20) {
            this.func_70106_y();
         }
      }

   }

   private void explosion() {
      this.hasExploded = true;
      Entity attacker = this;
      EntityPlayer ownerPlayer = this.field_70170_p.func_73046_m().func_184103_al().func_177451_a(this.creator_UUID);
      if (ownerPlayer != null) {
         attacker = ownerPlayer;
      }

      for(EntityLivingBase target : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_72314_b((double)24.0F, (double)24.0F, (double)24.0F))) {
         if (!target.func_110124_au().equals(this.creator_UUID) && !target.func_110124_au().equals(this.func_110124_au())) {
            IMaxAttack.dealMaxHealth(attacker, target, 1, 2.0F);
         }
      }

      for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_72314_b((double)70.0F, (double)70.0F, (double)70.0F))) {
         this.field_70170_p.func_184133_a((EntityPlayer)null, near_pl.func_180425_c(), SoundInit.GENERIC_EXPLOSION, SoundCategory.MASTER, 1.5F, 0.75F + this.field_70146_Z.nextFloat() * 0.5F);
      }

   }
}
