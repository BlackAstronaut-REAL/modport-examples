package xol.lostinfinity.mob.entity.boss;

import java.util.Iterator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityWitherSkullling extends EntityMultipleLives implements IMaxAttack {
   public EntityWitherSkullling(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.3F, 3.25F);
   }

   protected void func_184651_r() {
      this.initBasicTasks(this);
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)1500.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)3.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.3);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 4);
         ((WorldServer)this.field_70170_p).func_175739_a(EnumParticleTypes.SMOKE_LARGE, entity.field_70165_t, entity.field_70163_u + (double)1.0F, entity.field_70161_v, 2, (double)-0.5F + this.field_70146_Z.nextDouble(), 0.3 * ((double)-0.5F + this.field_70146_Z.nextDouble()), (double)-0.5F + this.field_70146_Z.nextDouble(), (double)0.15F, new int[0]);
         return true;
      } else {
         return false;
      }
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      if (this.field_70173_aa % 200 > 120) {
         this.func_189654_d(true);
         if (this.field_70181_x < (double)0.5F) {
            this.func_70024_g((double)0.0F, (double)0.01F, (double)0.0F);
         }

         this.field_70133_I = true;
      } else {
         this.func_189654_d(false);
      }

      if (!this.field_70170_p.field_72995_K && this.func_70638_az() == null) {
         Iterator var1 = this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB()).iterator();
         if (var1.hasNext()) {
            EntityPlayer near_pl = (EntityPlayer)var1.next();
            this.func_70624_b(near_pl);
         }
      }

   }

   private AxisAlignedBB getArenaAABB() {
      return new AxisAlignedBB(new BlockPos((double)958.0F, (double)60.0F, (double)877.0F), new BlockPos((double)1012.0F, (double)82.0F, (double)924.0F));
   }

   protected SoundEvent func_184615_bR() {
      return SoundEvents.field_190037_hb;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundEvents.field_190038_hc;
   }

   protected SoundEvent func_184639_G() {
      return SoundEvents.field_190036_ha;
   }
}
