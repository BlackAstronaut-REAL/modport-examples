package xol.lostinfinity.mob.entity.boss;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMoveThroughVillage;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWanderAvoidWater;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.DimensionInit;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.projectile.entity.EntityVeloMagic;
import xol.lostinfinity.stone.EntityInfinityStone;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityVelo extends EntityMultipleLives implements IMaxAttack {
   public EntityVelo(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.7F, 3.0F);
      this.field_70178_ae = true;
   }

   protected void func_184651_r() {
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(2, new EntityAIAttackMelee(this, (double)1.0F, true));
      this.field_70714_bg.func_75776_a(5, new EntityAIMoveTowardsRestriction(this, (double)1.0F));
      this.field_70714_bg.func_75776_a(7, new EntityAIWanderAvoidWater(this, (double)1.0F));
      this.field_70714_bg.func_75776_a(8, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
      this.field_70714_bg.func_75776_a(8, new EntityAILookIdle(this));
      this.func_175456_n();
   }

   protected void func_175456_n() {
      this.field_70714_bg.func_75776_a(6, new EntityAIMoveThroughVillage(this, (double)1.0F, false));
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, true, new Class[]{EntityPigZombie.class}));
      this.field_70715_bh.func_75776_a(2, new EntityAINearestAttackableTarget(this, EntityPlayer.class, true));
      this.field_70715_bh.func_75776_a(3, new EntityAINearestAttackableTarget(this, EntityVillager.class, false));
      this.field_70715_bh.func_75776_a(3, new EntityAINearestAttackableTarget(this, EntityIronGolem.class, true));
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.25F);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)4000.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 6);
         return true;
      } else {
         return false;
      }
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      if (this.field_70173_aa % 30 == 0 && this.func_70638_az() != null) {
         if (!this.field_70170_p.field_72995_K) {
            EntityLivingBase target = this.func_70638_az();

            for(int snum = -1; snum < 2; ++snum) {
               EntityVeloMagic shot = new EntityVeloMagic(this.field_70170_p, this);
               double d0 = (target.field_70165_t - this.field_70165_t) * ((double)1.0F + (double)snum * (double)0.75F);
               float var10001 = target.field_70131_O / (3.0F + (float)(snum * 2));
               double d1 = target.func_174813_aQ().field_72338_b + (double)var10001 - shot.field_70163_u;
               double d2 = (target.field_70161_v - this.field_70161_v) * ((double)1.0F + (double)snum * (double)0.75F);
               double d3 = (double)MathHelper.func_76133_a(d0 * d0 + d2 * d2);
               shot.func_70186_c(d0, d1 + d3 * (double)0.2F, d2, 2.0F, 0.0F);
               this.field_70170_p.func_72838_d(shot);
            }
         }

         this.func_184185_a(SoundEvents.field_193784_dd, 1.0F, 1.0F);
      }

      int roomForm = (this.getLivesCount() - 1) % 3;
      if (this.field_70173_aa % 80 == 0 && roomForm == 2) {
         if (!this.field_70170_p.field_72995_K) {
            for(int snum = 0; snum < 12; ++snum) {
               EntityVeloMagic shot = new EntityVeloMagic(this.field_70170_p, this);
               shot.setGravity(0.10000001F);
               shot.func_70186_c((double)-1.0F + this.field_70170_p.field_73012_v.nextDouble() * (double)2.0F, (double)0.0F, (double)-1.0F + this.field_70170_p.field_73012_v.nextDouble() * (double)2.0F, 2.0F, 0.0F);
               this.field_70170_p.func_72838_d(shot);
            }
         }

         this.func_184185_a(SoundEvents.field_187631_bo, 3.0F, 1.0F);
      } else if (this.field_70173_aa % 60 < 30 && this.field_70173_aa % 2 == 0 && roomForm == 1) {
         if (!this.field_70170_p.field_72995_K) {
            EntityVeloMagic shot = new EntityVeloMagic(this.field_70170_p, this);
            shot.setGravity(0.10000001F);
            shot.func_70186_c((double)-1.0F + this.field_70170_p.field_73012_v.nextDouble() * (double)2.0F, (double)0.0F, (double)-1.0F + this.field_70170_p.field_73012_v.nextDouble() * (double)2.0F, 2.0F, 0.0F);
            this.field_70170_p.func_72838_d(shot);
         }

         this.func_184185_a(SoundEvents.field_187775_eP, 3.0F, 0.0F);
      } else if (this.field_70173_aa % 90 <= 30 && this.field_70173_aa % 10 == 0 && roomForm == 0) {
         if (!this.field_70170_p.field_72995_K) {
            for(int snum = 0; snum < 10; ++snum) {
               EntityVeloMagic shot = new EntityVeloMagic(this.field_70170_p, this);
               shot.setGravity(0.10000001F);
               shot.func_70186_c((double)-1.0F + this.field_70170_p.field_73012_v.nextDouble() * (double)2.0F, (double)0.0F + (double)(0.2F * (float)Math.floorDiv(this.field_70173_aa % 90, 10)), (double)-1.0F + this.field_70170_p.field_73012_v.nextDouble() * (double)2.0F, 2.0F, 0.0F);
               this.field_70170_p.func_72838_d(shot);
            }
         }

         this.func_184185_a(SoundEvents.field_187625_bm, 3.0F, 1.0F);
      }

   }

   protected void updateLifeAction() {
      if (this.field_70170_p.field_73011_w.func_186058_p() == DimensionInit.celestialVoid) {
         int stage = this.getLivesCount() - 1;
         if (stage == 0) {
            AxisAlignedBB aabb = new AxisAlignedBB(new BlockPos((double)-3.0F, (double)60.0F, (double)-145.0F), new BlockPos((double)52.0F, (double)85.0F, (double)-40.0F));

            for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, aabb)) {
               near_pl.func_145747_a(new TextComponentString(TextFmt.Dark_Purple + "Velo: And away we go!"));
               near_pl.func_70634_a((double)6.0F, (double)61.0F, (double)-171.0F);
            }

            this.func_70634_a((double)12.0F, (double)61.0F, (double)-171.0F);
         } else {
            int roomGo = (stage - 1) % 3;
            switch (roomGo) {
               case 0:
                  AxisAlignedBB aabb = new AxisAlignedBB(new BlockPos((double)0.0F, (double)59.0F, (double)-180.0F), new BlockPos((double)18.0F, (double)68.0F, (double)-160.0F));

                  for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, aabb)) {
                     near_pl.func_145747_a(new TextComponentString(TextFmt.Dark_Purple + "Velo: To Fire!"));
                     near_pl.func_70634_a((double)26.0F, (double)62.0F, (double)-171.0F);
                  }

                  this.func_70107_b((double)31.0F, (double)62.0F, (double)-171.0F);
                  break;
               case 1:
                  AxisAlignedBB aabb = new AxisAlignedBB(new BlockPos((double)20.0F, (double)59.0F, (double)-180.0F), new BlockPos((double)38.0F, (double)68.0F, (double)-160.0F));

                  for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, aabb)) {
                     near_pl.func_145747_a(new TextComponentString(TextFmt.Dark_Purple + "Velo: To Ender!"));
                     near_pl.func_70634_a((double)43.0F, (double)64.0F, (double)-171.0F);
                  }

                  this.func_70107_b((double)48.0F, (double)64.0F, (double)-171.0F);
                  break;
               case 2:
                  AxisAlignedBB aabb = new AxisAlignedBB(new BlockPos((double)40.0F, (double)59.0F, (double)-180.0F), new BlockPos((double)58.0F, (double)68.0F, (double)-160.0F));

                  for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, aabb)) {
                     near_pl.func_145747_a(new TextComponentString(TextFmt.Dark_Purple + "Velo: To Space!"));
                     near_pl.func_70634_a((double)6.0F, (double)61.0F, (double)-171.0F);
                  }

                  this.func_70107_b((double)12.0F, (double)61.0F, (double)-171.0F);
            }
         }
      }

      this.func_184185_a(SoundEvents.field_187534_aX, 3.0F, 1.0F);
   }

   private void clearPlayersToStart() {
      AxisAlignedBB aabb = new AxisAlignedBB(new BlockPos((double)0.0F, (double)59.0F, (double)-180.0F), new BlockPos((double)18.0F, (double)68.0F, (double)-160.0F));

      for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, aabb)) {
         near_pl.func_70634_a((double)25.5F, 61.2, (double)-73.0F);
         near_pl.func_145779_a(ItemInit.arenaCard, 1);
      }

      aabb = new AxisAlignedBB(new BlockPos((double)20.0F, (double)59.0F, (double)-180.0F), new BlockPos((double)38.0F, (double)68.0F, (double)-160.0F));

      for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, aabb)) {
         near_pl.func_70634_a((double)25.5F, 61.2, (double)-73.0F);
         near_pl.func_145779_a(ItemInit.arenaCard, 1);
      }

      aabb = new AxisAlignedBB(new BlockPos((double)40.0F, (double)59.0F, (double)-180.0F), new BlockPos((double)58.0F, (double)68.0F, (double)-160.0F));

      for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, aabb)) {
         near_pl.func_70634_a((double)25.5F, 61.2, (double)-73.0F);
         near_pl.func_145779_a(ItemInit.arenaCard, 1);
      }

      EntityInfinityStone stone = new EntityInfinityStone(this.field_70170_p);
      stone.setStoneNum((byte)3);
      stone.func_70107_b((double)25.5F, 61.2, (double)-73.0F);
      this.field_70170_p.func_72838_d(stone);
   }

   protected int numberOfLives() {
      return 10;
   }

   public void trueDeathAction() {
      if (!this.field_70170_p.field_72995_K) {
         this.clearPlayersToStart();
      }

   }

   protected SoundEvent func_184615_bR() {
      return null;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundEvents.field_193787_df;
   }

   protected SoundEvent func_184639_G() {
      return null;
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
