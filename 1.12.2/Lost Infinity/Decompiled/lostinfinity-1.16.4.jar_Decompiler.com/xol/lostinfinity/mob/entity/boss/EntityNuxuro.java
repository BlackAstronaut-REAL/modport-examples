package xol.lostinfinity.mob.entity.boss;

import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.projectile.entity.EntityVeloMagic;
import xol.lostinfinity.stone.EntityInfinityStone;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityNuxuro extends EntityMultipleLives implements IMaxAttack {
   public EntityNuxuro(World worldIn) {
      super(worldIn);
      this.func_70105_a(3.5F, 5.5F);
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.32);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)5000.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 2);
         return true;
      } else {
         return false;
      }
   }

   private AxisAlignedBB getArenaAABB() {
      return new AxisAlignedBB(new BlockPos((double)-3.0F, (double)60.0F, (double)-145.0F), new BlockPos((double)52.0F, (double)85.0F, (double)-40.0F));
   }

   private void playSoundToPlayers(SoundEvent sound) {
      for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
         this.field_70170_p.func_184133_a((EntityPlayer)null, near_pl.func_180425_c(), sound, SoundCategory.MASTER, 0.35F + this.field_70146_Z.nextFloat() * 0.2F, 0.5F + this.field_70146_Z.nextFloat());
      }

   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;

      for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_72314_b((double)3.0F, (double)3.0F, (double)3.0F))) {
         near_pl.func_70024_g(Math.signum(this.field_70165_t - near_pl.field_70165_t) * -1.1, (double)0.5F, Math.signum(this.field_70161_v - near_pl.field_70161_v) * -1.1);
         near_pl.field_70133_I = true;
      }

      if (!this.field_70170_p.field_72995_K && (this.field_70173_aa % 30 == 0 || this.field_70173_aa % 120 < 20 && this.field_70173_aa % 7 == 0)) {
         boolean didSound = false;

         for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
            if (this.func_70638_az() == null) {
               this.func_70624_b(near_pl);
               this.func_70024_g((near_pl.field_70165_t - this.field_70165_t) * 0.2, (near_pl.field_70163_u - this.field_70163_u) * 0.1, (near_pl.field_70161_v - this.field_70161_v) * 0.2);
               this.field_70133_I = true;
            }

            double makeX = (this.func_174813_aQ().field_72340_a + this.func_174813_aQ().field_72336_d) / (double)2.0F;
            double makeY = this.field_70163_u + (double)(this.field_70131_O / 2.0F) + (double)0.5F;
            double makeZ = (this.func_174813_aQ().field_72339_c + this.func_174813_aQ().field_72334_f) / (double)2.0F;
            double d2 = near_pl.field_70165_t - makeX;
            double d3 = near_pl.func_174813_aQ().field_72338_b + (double)(near_pl.field_70131_O / 4.0F) - makeY;
            double d4 = near_pl.field_70161_v - makeZ;
            EntityVeloMagic shot = new EntityVeloMagic(this.field_70170_p, this);
            shot.func_70186_c(d2, d3, d4, 2.0F, 0.0F);
            shot.setDenom(5);
            shot.setGravity(0.0F);
            this.field_70170_p.func_72838_d(shot);
            didSound = true;
         }

         if (didSound) {
            this.playSoundToPlayers(SoundInit.MAGIC_WEAPON_4);
         }
      }

      if (!this.field_70170_p.field_72995_K && this.field_70173_aa % 70 == 50) {
         double x0 = this.field_70165_t;
         double y0 = this.field_70163_u + (double)2.5F;
         double z0 = this.field_70161_v;
         double radius = (double)5.0F;
         this.playSoundToPlayers(SoundInit.MAGIC_WEAPON_3);

         for(float angle = 0.0F; (double)angle <= (Math.PI * 2D); angle = (float)((double)angle + (Math.PI / 10D))) {
            EntityVeloMagic shot = new EntityVeloMagic(this.field_70170_p, this);
            shot.func_70107_b(x0, y0, z0);
            double velocity_x = radius * Math.cos((double)angle);
            double velocity_z = radius * Math.sin((double)angle);
            shot.setThrower(this);
            shot.calculateVelocity(velocity_x, (double)-1.5F, velocity_z);
            shot.func_184538_a(this, shot.field_70125_A, shot.field_70177_z, 0.0F, 1.5F, 0.0F);
            shot.setGravity(0.05F);
            this.field_70170_p.func_72838_d(shot);
         }
      }

   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.GENERIC_STYLE1_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.GENERIC_STYLE1_HURT;
   }

   protected SoundEvent func_184639_G() {
      return null;
   }

   protected int numberOfLives() {
      return 6;
   }

   public void trueDeathAction() {
      if (!this.field_70170_p.field_72995_K) {
         EntityInfinityStone stone = new EntityInfinityStone(this.field_70170_p);
         stone.setStoneNum((byte)5);
         stone.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
         this.field_70170_p.func_72838_d(stone);
         this.func_145779_a(ItemInit.arenaCard, 1);
      }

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
}
