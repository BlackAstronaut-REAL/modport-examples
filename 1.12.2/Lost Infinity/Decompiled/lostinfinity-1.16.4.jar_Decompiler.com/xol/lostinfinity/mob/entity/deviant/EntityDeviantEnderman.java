package xol.lostinfinity.mob.entity.deviant;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.MobEffects;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.mob.entity.base.EntityDeviantMob;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityDeviantEnderman extends EntityDeviantMob {
   public EntityDeviantEnderman(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.5F, 8.0F);
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.378);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)500.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 8 - 2 * this.getMutation());
         return true;
      } else {
         return false;
      }
   }

   protected Entity findPlayerToAttack() {
      EntityPlayer entityPlayer = this.field_70170_p.func_72890_a(this, (double)16.0F);
      return entityPlayer != null && this.func_70685_l(entityPlayer) ? entityPlayer : null;
   }

   protected SoundEvent func_184615_bR() {
      return SoundEvents.field_187530_aT;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundEvents.field_187531_aU;
   }

   protected SoundEvent func_184639_G() {
      return SoundEvents.field_187529_aS;
   }

   protected Item playerInput() {
      return ItemInit.cursedEmerald;
   }

   protected Item mutantOutput() {
      return ItemInit.lifeboundEmerald;
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.field_70173_aa % (120 + 20 * this.getMutation()) == 0) {
         if (this.field_70170_p.field_72995_K) {
            for(int i = 0; i < 14; ++i) {
               this.field_70170_p.func_175688_a(EnumParticleTypes.SPELL_WITCH, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70146_Z.nextDouble(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
            }
         }

         this.field_70170_p.func_184134_a(this.field_70165_t, this.field_70163_u, this.field_70161_v, SoundEvents.field_187534_aX, SoundCategory.HOSTILE, 1.5F, 0.5F + this.field_70170_p.field_73012_v.nextFloat(), true);
         this.func_70690_d(new PotionEffect(MobEffects.field_76441_p, 40 + 20 * this.getMutation()));
         BlockPos pos = this.func_180425_c().func_177977_b();
         IBlockState block = this.field_70170_p.func_180495_p(pos);
         if (!this.field_70170_p.field_72995_K && (block.func_177230_c().equals(Blocks.field_150450_ax) || block.func_177230_c().equals(Blocks.field_150439_ay))) {
            this.field_70170_p.func_72838_d(new EntityItem(this.field_70170_p, (double)pos.func_177958_n(), (double)(pos.func_177956_o() + 1), (double)pos.func_177952_p(), new ItemStack(ItemInit.ghostlyRedstone)));
            this.field_70170_p.func_175698_g(pos);
         }
      }

      if (this.func_82150_aj() && this.field_70170_p.field_72995_K) {
         this.field_70170_p.func_175688_a(EnumParticleTypes.SPELL, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N * (double)3.0F, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N * (double)3.0F, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70146_Z.nextDouble(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
      }

   }

   protected ResourceLocation deviantDrop() {
      return LootTableRegistry.ENTITIES_DEVIANTENDERMAN;
   }

   protected ResourceLocation superMutatedDrop() {
      return LootTableRegistry.ENTITIES_SUPERMUTANT_ENDERMAN;
   }
}
