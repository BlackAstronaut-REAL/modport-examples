package xol.lostinfinity.mob.entity.boss;

import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.stone.EntityInfinityStone;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityDarrio extends EntityMultipleLives implements IMaxAttack {
   private static final DataParameter<Boolean> SPINNING;

   public EntityDarrio(World worldIn) {
      super(worldIn);
      this.func_70105_a(3.5F, 5.5F);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(SPINNING, false);
   }

   public boolean isSpinning() {
      return (Boolean)this.field_70180_af.func_187225_a(SPINNING);
   }

   public void setSpinning(boolean f) {
      this.field_70180_af.func_187227_b(SPINNING, f);
   }

   public void func_70014_b(NBTTagCompound tag) {
      super.func_70014_b(tag);
      tag.func_74757_a("SpinningAttack", this.isSpinning());
   }

   public void func_70037_a(NBTTagCompound tag) {
      super.func_70037_a(tag);
      this.setSpinning(tag.func_74767_n("SpinningAttack"));
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.35);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)5000.0F);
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

   private AxisAlignedBB getArenaAABB() {
      return new AxisAlignedBB(new BlockPos((double)-3.0F, (double)60.0F, (double)-145.0F), new BlockPos((double)52.0F, (double)85.0F, (double)-40.0F));
   }

   private void spawnCrystals(int count) {
      for(int crystal = 0; crystal < count; ++crystal) {
         EntitySentryCrystal crystal_spawn = new EntitySentryCrystal(this.field_70170_p);
         boolean inAir = false;
         int x_pos = 0;
         int z_pos = 0;

         while(!inAir) {
            x_pos = this.field_70146_Z.nextInt(30);
            z_pos = this.field_70146_Z.nextInt(80);
            if (this.field_70170_p.func_175623_d(new BlockPos(0 + x_pos, 63, -140 + z_pos))) {
               inAir = true;
            }
         }

         crystal_spawn.func_70107_b((double)(0 + x_pos), (double)63.0F, (double)(-140 + z_pos));
         this.field_70170_p.func_72838_d(crystal_spawn);
      }

      for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
         near_pl.func_145747_a(new TextComponentString(TextFmt.Red + "Darrio: Behold my sentry crystals!"));
      }

   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      this.func_70024_g((double)0.0F, this.field_70173_aa % 60 < 20 ? (double)0.1F : (double)0.0F, (double)0.0F);
      if (!this.field_70170_p.field_72995_K) {
         if (this.func_70638_az() != null) {
            this.setSpinning(true);
         } else {
            boolean found_target = false;
            AxisAlignedBB aabb = this.getArenaAABB();

            for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, aabb)) {
               if (!near_pl.func_184812_l_()) {
                  if (this.field_70159_w > (double)-0.7F && this.field_70159_w < (double)0.7F && this.field_70179_y > (double)-0.7F && this.field_70179_y < (double)0.7F) {
                     this.func_70024_g((near_pl.field_70165_t - this.field_70165_t) * 0.03, (near_pl.field_70163_u - this.field_70163_u) * 0.02, (near_pl.field_70161_v - this.field_70161_v) * 0.03);
                     this.field_70133_I = true;
                  }

                  found_target = true;
                  this.setSpinning(true);
                  break;
               }
            }

            if (!found_target) {
               this.setSpinning(false);
            }
         }

         if ((this.field_70173_aa + 1) % 120 == 0) {
            int crystals = this.field_70146_Z.nextInt(2) + 1;
            if (this.getLivesCount() > 3) {
               crystals += 2;
               if (this.getLivesCount() > 6) {
                  crystals += 3;
               }
            }

            this.spawnCrystals(crystals);
         }
      }

   }

   protected void updateLifeAction() {
      for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
         near_pl.func_145747_a(new TextComponentString(TextFmt.Gold + "Darrio: I cannot be killed so easily mortal."));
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
      return 10;
   }

   public void trueDeathAction() {
      if (!this.field_70170_p.field_72995_K) {
         EntityInfinityStone stone = new EntityInfinityStone(this.field_70170_p);
         stone.setStoneNum((byte)7);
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

   static {
      SPINNING = EntityDataManager.func_187226_a(EntityDarrio.class, DataSerializers.field_187198_h);
   }
}
