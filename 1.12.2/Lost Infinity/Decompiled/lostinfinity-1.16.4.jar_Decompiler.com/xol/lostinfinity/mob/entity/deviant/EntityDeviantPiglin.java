package xol.lostinfinity.mob.entity.deviant;

import java.util.Iterator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.mob.entity.base.EntityDeviantMob;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityDeviantPiglin extends EntityDeviantMob implements IMaxAttack {
   public EntityDeviantPiglin(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.5F, 4.2F);
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.4);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)800.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 4 - this.getMutation());
         return true;
      } else {
         return false;
      }
   }

   protected Item playerInput() {
      return ItemInit.syntheticFibre;
   }

   protected Item mutantOutput() {
      return ItemInit.elasticFibre;
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70122_E && this.field_70173_aa % 60 == 10) {
            this.field_70181_x = 1.2;
         } else if (this.field_70173_aa % 60 == 30) {
            EntityPlayer dashto = null;
            if (this.func_70638_az() != null && this.func_70638_az() instanceof EntityPlayer) {
               dashto = (EntityPlayer)this.func_70638_az();
            } else {
               Iterator var2 = this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_72314_b((double)15.0F, (double)15.0F, (double)15.0F)).iterator();
               if (var2.hasNext()) {
                  EntityPlayer near_pl = (EntityPlayer)var2.next();
                  dashto = near_pl;
                  this.func_70624_b(near_pl);
               }
            }

            if (dashto != null) {
               this.func_70024_g((dashto.field_70165_t - this.field_70165_t) * 0.245, (dashto.field_70163_u - this.field_70163_u) * 0.145, (dashto.field_70161_v - this.field_70161_v) * 0.245);
            }
         }
      }

   }

   protected SoundEvent func_184615_bR() {
      return SoundEvents.field_187937_hk;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundEvents.field_187938_hl;
   }

   protected SoundEvent func_184639_G() {
      return SoundEvents.field_187935_hi;
   }

   protected boolean func_70692_ba() {
      int time = (int)(this.field_70170_p.func_72820_D() % 24000L);
      return time > 13000 && time < 18000;
   }

   protected ResourceLocation deviantDrop() {
      return LootTableRegistry.ENTITIES_DEVIANTPIGLIN;
   }

   protected ResourceLocation superMutatedDrop() {
      return LootTableRegistry.ENTITIES_SUPERMUTANT_PIGLIN;
   }
}
