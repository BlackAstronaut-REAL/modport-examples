package xol.lostinfinity.mob.entity.starforge;

import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.ai.EntityAIFloatAttack;
import xol.lostinfinity.mob.entity.base.EntityFloatingBase;
import xol.lostinfinity.projectile.entity.EntityFirePellet;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityDrippler extends EntityFloatingBase implements IMaxAttack {
   public EntityDrippler(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.75F, 1.75F);
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)300.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.DRIPPLER_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.DRIPPLER_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.DRIPPLER_AMBIENT;
   }

   protected boolean func_70692_ba() {
      return false;
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K && this.field_70173_aa % 40 == 0) {
         EntityFirePellet shot = new EntityFirePellet(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v);
         shot.setThrower(this);
         shot.func_70186_c((double)0.0F, (double)-0.5F, (double)0.0F, 0.5F, 0.0F);
         this.field_70170_p.func_72838_d(shot);
         this.func_184185_a(SoundInit.DRIPPLER_FIRE, 1.0F, 0.8F + this.field_70146_Z.nextFloat() * 0.4F);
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

   protected ResourceLocation func_184647_J() {
      return LootTableRegistry.ENTITIES_DRIPPLER;
   }
}
