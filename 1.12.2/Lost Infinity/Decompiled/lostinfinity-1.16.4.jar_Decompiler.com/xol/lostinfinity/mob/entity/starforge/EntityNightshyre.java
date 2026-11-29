package xol.lostinfinity.mob.entity.starforge;

import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.ai.EntityAIFloatAttack;
import xol.lostinfinity.mob.entity.base.EntityFloatingBase;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class EntityNightshyre extends EntityFloatingBase implements IMaxAttack {
   public EntityNightshyre(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.25F, 1.0F);
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)300.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.NIGHTSHYRE_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.NIGHTSHYRE_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.NIGHTSHYRE_AMBIENT;
   }

   protected boolean func_70692_ba() {
      return false;
   }

   public void func_70636_d() {
      super.func_70636_d();
      if ((!this.field_70170_p.field_72995_K || this.field_70173_aa % 5 != 0) && !this.field_70170_p.field_72995_K && this.field_70173_aa % 20 == 0) {
         Iterable<BlockPos> nearblocks = BlockPos.func_177980_a(this.func_180425_c().func_177982_a(-4, -4, -4), this.func_180425_c().func_177982_a(4, 4, 4));
         boolean darkened = false;

         for(BlockPos pos : nearblocks) {
            if (this.field_70170_p.func_180495_p(pos).func_177230_c() == BlockInit.myriteOre) {
               this.field_70170_p.func_175656_a(pos, BlockInit.myriteOreDark.func_176223_P());
               darkened = true;
            }
         }

         if (darkened) {
            this.func_184185_a(SoundInit.NIGHTSHYRE_DARKEN, 1.0F, 1.0F);
            CustomParticleConfig config1 = new CustomParticleConfig();
            config1.createInstance().setParticle(ParticleInit.DARK_FLASH).setSpread((double)4.0F, (double)1.0F, (double)4.0F).setCount(10).setIgnoreRange(true);
            IParticleSpawner.spawnParticle(this.field_70170_p, config1, this.field_70165_t, this.field_70163_u + (double)(this.field_70131_O / 2.0F), this.field_70161_v);
         }
      }

   }

   public int func_70641_bl() {
      return 1;
   }

   public boolean func_70601_bi() {
      return this.field_70170_p.func_175659_aa() != EnumDifficulty.PEACEFUL;
   }

   protected EntityAIFloatAttack createShootAI() {
      return null;
   }
}
