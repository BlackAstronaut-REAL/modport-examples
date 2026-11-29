package xol.lostinfinity.mob.entity.galaxy;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.init.SoundEvents;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.ai.IBasicAI;
import xol.lostinfinity.projectile.entity.EntityGalaxySpell;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityGalaxySorcerer extends EntityMob implements IMaxAttack, IBasicAI {
   private static final DataParameter<Byte> COLOR;

   public EntityGalaxySorcerer(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.0F, 4.0F);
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
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.22);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)500.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 8);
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

      EntityLivingBase target = this.func_70638_az();
      if (this.field_70173_aa % 20 == 0 && target != null) {
         if (!this.field_70170_p.field_72995_K) {
            EntityGalaxySpell shot = new EntityGalaxySpell(this.field_70170_p, this);
            double d0 = target.field_70165_t - this.field_70165_t;
            double d1 = target.func_174813_aQ().field_72338_b + (double)(target.field_70131_O / 6.0F) - shot.field_70163_u;
            double d2 = target.field_70161_v - this.field_70161_v;
            double d3 = (double)MathHelper.func_76133_a(d0 * d0 + d2 * d2);
            shot.func_70186_c(d0, d1 + d3 * (double)0.2F, d2, 0.5F, 0.0F);
            this.field_70170_p.func_72838_d(shot);
         }

         this.func_184185_a(SoundEvents.field_193784_dd, 1.0F, 1.0F);
      }

   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.GALAXYCREATURE_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.GALAXYCREATURE_DEATH;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.GALAXYCREATURE_AMBIENT;
   }

   protected ResourceLocation func_184647_J() {
      ResourceLocation result = null;
      switch (this.getColor()) {
         case 1:
            result = LootTableRegistry.ENTITIES_GALAXYSORCERER_BLUE;
            break;
         case 2:
            result = LootTableRegistry.ENTITIES_GALAXYSORCERER_GREEN;
            break;
         case 3:
            result = LootTableRegistry.ENTITIES_GALAXYSORCERER_YELLOW;
            break;
         case 4:
            result = LootTableRegistry.ENTITIES_GALAXYSORCERER_PURPLE;
      }

      return result;
   }

   static {
      COLOR = EntityDataManager.func_187226_a(EntityGalaxySorcerer.class, DataSerializers.field_187191_a);
   }
}
