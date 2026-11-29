package xol.lostinfinity.mob.entity.murk;

import java.util.Arrays;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.ai.EntityAIFloatAttack;
import xol.lostinfinity.mob.entity.base.EntityFloatingBase;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntitySkyre extends EntityFloatingBase implements IMaxAttack {
   private EntityLivingBase darkTarget = null;
   private boolean canIgnoreHeight = false;

   public EntitySkyre(World worldIn) {
      super(worldIn);
      this.func_70105_a(4.0F, 10.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 2, 3.0F, Arrays.asList("Darkborn"));
         if (this.darkTarget != null && entity.func_110124_au().equals(this.darkTarget.func_110124_au())) {
            this.func_145779_a(ItemInit.chewedSkull, 1);
            this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.CRUNCHING, SoundCategory.HOSTILE, 2.0F, 1.0F);
         }

         return true;
      } else {
         return false;
      }
   }

   public void setMyDarkTarget(EntityLivingBase t) {
      this.darkTarget = t;
      this.func_70624_b(t);
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         if (this.darkTarget != null) {
            if (this.darkTarget.field_70128_L) {
               this.darkTarget = null;
            } else {
               this.rawFlySpeed = 0.98F;
               this.func_70605_aq().func_75642_a(this.darkTarget.field_70165_t, this.darkTarget.field_70163_u, this.darkTarget.field_70161_v, (double)1.0F);
            }
         } else {
            this.rawFlySpeed = 0.91F;
            boolean found = false;
            if (this.field_70173_aa % 10 == 0) {
               for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_186662_g((double)20.0F))) {
                  if (near_pl.func_184614_ca().func_77973_b() == ItemInit.beaconOfDarkness) {
                     this.func_70605_aq().func_75642_a(near_pl.field_70165_t, near_pl.field_70163_u, near_pl.field_70161_v, (double)1.0F);
                     found = true;
                     this.canIgnoreHeight = true;
                     break;
                  }
               }

               if (!found) {
                  this.canIgnoreHeight = false;
               }
            }

            if (!found) {
               if (this.func_70638_az() != null) {
                  EntityLivingBase target = this.func_70638_az();
                  this.func_70605_aq().func_75642_a(target.field_70165_t, target.field_70163_u, target.field_70161_v, (double)1.0F);
               } else if (this.field_70163_u < (double)120.0F && !this.canIgnoreHeight) {
                  this.field_70181_x = (double)0.25F;
                  this.field_70133_I = true;
               }
            }
         }
      }

   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)4000.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.25F);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.SKYRE_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.SKYRE_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.SKYRE_AMBIENT;
   }

   protected int numberOfLives() {
      return 15;
   }

   protected void func_82167_n(Entity entityIn) {
      super.func_82167_n(entityIn);
      if (this.darkTarget != null && entityIn.func_110124_au().equals(this.darkTarget.func_110124_au()) && this.attackCooldown == 0) {
         this.func_70652_k(entityIn);
         this.attackCooldown = this.attackGracePeriod;
      }

   }

   public boolean func_70601_bi() {
      return super.func_70601_bi() && this.nothingInRadius(45);
   }

   protected EntityAIFloatAttack createShootAI() {
      return null;
   }

   protected ResourceLocation func_184647_J() {
      return LootTableRegistry.ENTITIES_SKYRE;
   }
}
