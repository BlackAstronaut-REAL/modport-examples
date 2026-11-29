package xol.lostinfinity.projectile.entity;

import java.util.Arrays;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.cthulhu.EntityCthulhu;
import xol.lostinfinity.mob.entity.cthulhu.EntityCthulhuTurret;
import xol.lostinfinity.mob.entity.misc.EntityRift;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityWhirlpool extends Entity {
   private static final double RANGE = (double)15.0F;
   private float growth = 0.0F;
   private float rotation = 0.0F;
   private float angle = 0.0F;
   private Entity owner;
   private static final int LIFESPAN_TICKS = 200;

   public EntityWhirlpool(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.5F, 0.5F);
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70173_aa < 100) {
         this.growth += 0.1F;
      } else {
         this.growth -= 0.075F;
      }

      this.rotation += 0.2F;
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa % 5 == 0) {
            this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.WATER_ECHO, SoundCategory.PLAYERS, 1.5F, 0.5F + this.field_70146_Z.nextFloat() * 0.6F);
         }

         if (this.field_70173_aa >= 200) {
            this.func_70106_y();
            return;
         }

         for(EntityLivingBase entity : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_186662_g((double)15.0F))) {
            if (!entity.equals(this.owner) && !(entity instanceof EntityCthulhuTurret) && !(entity instanceof EntityRift) && !(entity instanceof EntityCthulhu)) {
               entity.func_70024_g((this.field_70165_t - entity.field_70165_t) / (double)30.0F, (this.field_70163_u - entity.field_70163_u) / (double)20.0F, (this.field_70161_v - entity.field_70161_v) / (double)30.0F);
               entity.field_70133_I = true;
               if (entity.func_174813_aQ().func_72326_a(this.func_174813_aQ().func_186662_g((double)this.growth)) && this.field_70173_aa % 10 == 0) {
                  IMaxAttack.dealTrueDamage(this.owner, entity, entity.func_110138_aP() * 0.1F, Arrays.asList("Aquatic"));
               }
            }
         }
      } else {
         for(int i = 0; i < 4; ++i) {
            float growthDist = this.growth * 1.06F;
            this.angle += 0.15F;
            double velocity_x = (double)growthDist * Math.cos((double)this.angle);
            double velocity_z = (double)growthDist * Math.sin((double)this.angle);
            this.field_70170_p.func_175688_a(ParticleInit.STATIONARY_BUBBLE, this.field_70165_t - velocity_x / (double)2.0F, this.field_70163_u - (double)0.25F, this.field_70161_v - velocity_z / (double)2.0F, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
            this.field_70170_p.func_175688_a(ParticleInit.STATIONARY_BUBBLE, this.field_70165_t + velocity_x / (double)2.0F, this.field_70163_u - (double)0.25F, this.field_70161_v + velocity_z / (double)2.0F, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
            this.field_70170_p.func_175688_a(this.field_70146_Z.nextBoolean() ? ParticleInit.GENERIC_DOT_AQUA : ParticleInit.GENERIC_DOT_BLUE, this.field_70165_t + velocity_x / (double)2.0F, this.field_70163_u, this.field_70161_v + velocity_z / (double)2.0F, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
         }
      }

   }

   public void func_70037_a(NBTTagCompound compound) {
      this.growth = compound.func_74760_g("growth");
      this.rotation = compound.func_74760_g("rotation");
      this.angle = compound.func_74760_g("angle");
      if (compound.func_74764_b("owner")) {
         this.owner = this.field_70170_p.func_73045_a(compound.func_74762_e("owner"));
      }

   }

   public void func_70014_b(NBTTagCompound compound) {
      compound.func_74776_a("growth", this.growth);
      compound.func_74776_a("rotation", this.rotation);
      compound.func_74776_a("angle", this.angle);
      if (this.owner != null) {
         compound.func_74768_a("owner", this.owner.func_145782_y());
      }

   }

   protected void func_70088_a() {
   }

   public float getGrowth() {
      return this.growth;
   }

   public float getRotation() {
      return this.rotation;
   }

   public void setOwner(Entity owner) {
      this.owner = owner;
   }

   public void func_70106_y() {
      this.field_70170_p.func_72876_a(this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 5.0F, false);

      for(EntityLivingBase entity : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_186662_g((double)5.0F))) {
         entity.func_70690_d(new PotionEffect(PotionInit.PLAGUE, 200, 3, false, false));
         entity.func_70690_d(new PotionEffect(MobEffects.field_76436_u, 200, 3, false, false));
         entity.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 200, 3, false, false));
         IMaxAttack.dealTrueDamage(this, entity, entity.func_110138_aP());
      }

      super.func_70106_y();
   }
}
