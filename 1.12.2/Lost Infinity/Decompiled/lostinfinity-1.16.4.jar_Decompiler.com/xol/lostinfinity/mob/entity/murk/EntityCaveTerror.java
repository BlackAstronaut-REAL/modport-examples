package xol.lostinfinity.mob.entity.murk;

import java.util.Arrays;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.ai.IBasicAI;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityCaveTerror extends EntityMultipleLives implements IMaxAttack, IBasicAI {
   public EntityCaveTerror(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.25F, 4.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 1, Arrays.asList("Darkborn"));
         return true;
      } else {
         return false;
      }
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)3000.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.35);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.CAVE_TERROR_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.CAVE_TERROR_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.CAVE_TERROR_AMBIENT;
   }

   protected int numberOfLives() {
      return 15;
   }

   public boolean func_70601_bi() {
      return super.func_70601_bi() && this.field_70163_u < (double)40.0F;
   }

   protected ResourceLocation func_184647_J() {
      return LootTableRegistry.ENTITIES_CAVETERROR;
   }
}
