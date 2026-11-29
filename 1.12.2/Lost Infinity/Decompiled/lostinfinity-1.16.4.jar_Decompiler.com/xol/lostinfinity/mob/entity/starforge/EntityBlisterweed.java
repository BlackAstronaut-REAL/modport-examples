package xol.lostinfinity.mob.entity.starforge;

import java.util.Iterator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.projectile.entity.EntityBlightPellet;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityBlisterweed extends EntityMob implements IMaxAttack {
   public EntityBlisterweed(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.0F, 2.2F);
   }

   public boolean func_180427_aV() {
      return true;
   }

   protected void func_184651_r() {
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 3, 2.0F);
         return true;
      } else {
         return false;
      }
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)700.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.3);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70159_w = (double)0.0F;
      this.field_70179_y = (double)0.0F;
      this.field_70181_x += (double)0.3F;
      if (this.field_70173_aa % 4 == 0 && !this.field_70170_p.field_72995_K) {
         boolean playerNearby = false;
         Iterator var2 = this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_186662_g((double)20.0F)).iterator();
         if (var2.hasNext()) {
            EntityPlayer near_pl = (EntityPlayer)var2.next();
            playerNearby = true;
         }

         if (playerNearby) {
            Vec3d vec3d = this.func_70676_i(1.0F);
            double makeX = (this.func_174813_aQ().field_72340_a + this.func_174813_aQ().field_72336_d) / (double)2.0F;
            double makeY = this.field_70163_u;
            double makeZ = (this.func_174813_aQ().field_72339_c + this.func_174813_aQ().field_72334_f) / (double)2.0F;
            EntityBlightPellet shot = new EntityBlightPellet(this.field_70170_p, makeX, makeY, makeZ);
            shot.setThrower(this);
            shot.func_70186_c((double)((-0.5F + this.field_70146_Z.nextFloat()) * 0.5F), (double)-0.2F, (double)((-0.5F + this.field_70146_Z.nextFloat()) * 0.5F), 1.0F, 0.0F);
            this.field_70170_p.func_72838_d(shot);
            this.func_184185_a(SoundInit.BLISTERWEED_ATTACK, 2.0F, 0.8F + this.field_70146_Z.nextFloat() * 0.4F);
         }
      }

   }

   protected SoundEvent func_184615_bR() {
      return null;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return null;
   }

   protected SoundEvent func_184639_G() {
      return null;
   }

   protected ResourceLocation func_184647_J() {
      return LootTableRegistry.ENTITIES_BLISTERWEED;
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
}
