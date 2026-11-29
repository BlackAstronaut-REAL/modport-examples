package xol.lostinfinity.mob.entity.galaxy;

import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.ai.IBasicAI;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityGalaxyBeast extends EntityMob implements IMaxAttack, IBasicAI {
   private static final DataParameter<Byte> COLOR;

   public EntityGalaxyBeast(World worldIn) {
      super(worldIn);
      this.func_70105_a(3.5F, 3.0F);
   }

   protected void func_184651_r() {
      this.initBasicTasks(this);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(COLOR, (byte)0);
   }

   public byte getColor() {
      return (Byte)this.field_70180_af.func_187225_a(COLOR);
   }

   public void setColor(byte f) {
      this.field_70180_af.func_187227_b(COLOR, f);
   }

   public void func_70014_b(NBTTagCompound tag) {
      super.func_70014_b(tag);
      tag.func_74774_a("CreatureType", this.getColor());
   }

   public void func_70037_a(NBTTagCompound tag) {
      super.func_70037_a(tag);
      this.setColor(tag.func_74771_c("CreatureType"));
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.4);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)1000.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 5);
         return true;
      } else {
         return false;
      }
   }

   public boolean func_70814_o() {
      return true;
   }

   public boolean func_70601_bi() {
      return this.field_70170_p.func_175659_aa() != EnumDifficulty.PEACEFUL;
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K && this.field_70173_aa == 1 && this.getColor() == 0) {
         this.setColor((byte)(this.field_70146_Z.nextInt(4) + 1));
      }

      if (this.field_70173_aa % 20 < 10) {
         this.field_70181_x += 0.1;
      }

      this.field_70143_R = -1.0F;
      if (this.field_70170_p.field_72995_K) {
         this.field_70170_p.func_175688_a(EnumParticleTypes.SPELL_MOB_AMBIENT, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70146_Z.nextDouble(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
      }

      if (this.func_70638_az() != null) {
         if (this.func_70638_az().field_70163_u > this.field_70163_u) {
            this.field_70181_x += 0.1;
            this.field_70133_I = true;
         }

         if (this.field_70159_w > (double)-0.07F && this.field_70159_w < (double)0.07F) {
            this.func_70024_g((this.func_70638_az().field_70165_t - this.field_70165_t) * 0.1, (double)0.0F, (double)0.0F);
            this.field_70133_I = true;
         }

         if (this.field_70179_y > (double)-0.07F && this.field_70179_y < (double)0.07F) {
            this.func_70024_g((double)0.0F, (double)0.0F, (this.func_70638_az().field_70161_v - this.field_70161_v) * 0.1);
            this.field_70133_I = true;
         }
      }

   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.GALAXYBEAST_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.GALAXYBEAST_HIT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.GALAXYBEAST_AMBIENT;
   }

   protected ResourceLocation func_184647_J() {
      ResourceLocation result = null;
      switch (this.getColor()) {
         case 1:
            result = LootTableRegistry.ENTITIES_GALAXYBEAST_BLUE;
            break;
         case 2:
            result = LootTableRegistry.ENTITIES_GALAXYBEAST_GREEN;
            break;
         case 3:
            result = LootTableRegistry.ENTITIES_GALAXYBEAST_YELLOW;
            break;
         case 4:
            result = LootTableRegistry.ENTITIES_GALAXYBEAST_PURPLE;
      }

      return result;
   }

   static {
      COLOR = EntityDataManager.func_187226_a(EntityGalaxyBeast.class, DataSerializers.field_187191_a);
   }
}
