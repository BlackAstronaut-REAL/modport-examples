package xol.lostinfinity.mob.entity.starforge;

import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.ai.IBasicAI;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityRockpest extends EntityMob implements IMaxAttack, IBasicAI {
   public EntityRockpest(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.0F, 1.0F);
   }

   protected void func_184651_r() {
      this.initBasicTasks(this);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 3);
         return true;
      } else {
         return false;
      }
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)750.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.5F);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      if (this.field_70173_aa % 90 == 0 && this.func_70638_az() != null && this.func_70638_az() instanceof EntityPlayer) {
         EntityPlayer pl = (EntityPlayer)this.func_70638_az();
         this.func_70024_g((pl.field_70165_t - this.field_70165_t) * 0.145, (double)1.0F, (pl.field_70161_v - this.field_70161_v) * 0.145);
         this.field_70133_I = true;
      }

   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.STARFORGE_ROCKPEST_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.STARFORGE_ROCKPEST_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.STARFORGE_ROCKPEST_AMBIENT;
   }

   protected boolean func_70692_ba() {
      return false;
   }

   public boolean func_70814_o() {
      return true;
   }

   public int func_70641_bl() {
      return 1;
   }

   public boolean func_70601_bi() {
      return this.field_70170_p.func_175659_aa() != EnumDifficulty.PEACEFUL;
   }

   protected ResourceLocation func_184647_J() {
      return LootTableRegistry.ENTITIES_STARFORGE_ROCKPEST;
   }
}
