package xol.lostinfinity.mob.entity.deviant;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.mob.entity.base.EntityDeviantMob;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityDeviantSpider extends EntityDeviantMob {
   public EntityDeviantSpider(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.0F, 2.2F);
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)0.5F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.43200000000000005);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)500.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 5 - this.getMutation());
         return true;
      } else {
         return false;
      }
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      if (this.field_70173_aa % 40 == 0 && this.func_70638_az() != null && this.func_70638_az() instanceof EntityPlayer) {
         EntityPlayer pl = (EntityPlayer)this.func_70638_az();
         BlockPos pos = this.func_180425_c().func_177977_b();
         IBlockState block = this.field_70170_p.func_180495_p(pos);
         if (!this.field_70170_p.field_72995_K && block.func_177230_c().equals(Blocks.field_150482_ag)) {
            this.field_70170_p.func_72838_d(new EntityItem(this.field_70170_p, (double)pos.func_177958_n(), (double)(pos.func_177956_o() + 1), (double)pos.func_177952_p(), new ItemStack(ItemInit.envenomedDiamond)));
            this.field_70170_p.func_175698_g(pos);
         }

         this.func_70024_g((pl.field_70165_t - this.field_70165_t) * 0.145, (double)1.0F + (double)this.getMutation() * 0.3, (pl.field_70161_v - this.field_70161_v) * 0.145);
         this.field_70133_I = true;
      }

   }

   protected SoundEvent func_184615_bR() {
      return SoundEvents.field_187819_fL;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundEvents.field_187821_fM;
   }

   protected SoundEvent func_184639_G() {
      return SoundEvents.field_187817_fK;
   }

   protected ResourceLocation deviantDrop() {
      return LootTableRegistry.ENTITIES_DEVIANTSPIDER;
   }

   protected ResourceLocation superMutatedDrop() {
      return LootTableRegistry.ENTITIES_SUPERMUTANT_SPIDER;
   }
}
