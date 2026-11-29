package xol.lostinfinity.mob.entity.starforge;

import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.block.misc.BlockNeoshocker;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.ai.EntityAIFloatAttack;
import xol.lostinfinity.mob.entity.base.EntityFloatingBase;
import xol.lostinfinity.util.coordinates.GalaxyCoordinates;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityGalacticTerror extends EntityFloatingBase implements IMaxAttack {
   private static final DataParameter<Boolean> STEALTH;
   private int floorStyle = 0;
   private float renderAlpha = 1.0F;

   public EntityGalacticTerror(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.5F, 2.25F);
      this.rawFlySpeed = 0.97F;
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(STEALTH, false);
   }

   public boolean isInStealth() {
      return (Boolean)this.field_70180_af.func_187225_a(STEALTH);
   }

   public void setStealtActive(boolean s) {
      this.field_70180_af.func_187227_b(STEALTH, s);
   }

   public float getRenderAlpha() {
      return this.renderAlpha;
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

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa % 180 == 0) {
            this.floorIncrement();
         }

         if (this.field_70173_aa % 10 == 0) {
            for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
               if (!near_pl.func_184812_l_() && near_pl.field_71075_bZ.field_75100_b) {
                  IMaxAttack.dealTrueDamage(this, near_pl, near_pl.func_110138_aP() * 0.3F);
               }
            }
         }

         if (this.field_70173_aa % 200 == 0 && this.getLivesCount() >= this.numberOfLives() / 2) {
            if (this.isInStealth()) {
               this.setStealtActive(false);
            } else {
               this.setStealtActive(true);
               this.soundPlayers(SoundInit.GALACTIC_TERROR_SCREACH, 1.0F);
               this.messagePlayers(TextFmt.Red + "SCCCREEEAAACCCCHHHH!");
            }
         }

         if (this.func_70638_az() != null) {
            EntityLivingBase target = this.func_70638_az();
            this.func_70605_aq().func_75642_a(target.field_70165_t, target.field_70163_u, target.field_70161_v, (double)1.0F);
            if (this.field_70173_aa % 40 == 0 && this.func_70638_az().field_70163_u < this.field_70163_u) {
               this.field_70181_x = (double)-0.5F;
               this.field_70133_I = true;
            }
         } else if (this.field_70173_aa % 40 == 0) {
            Iterator var4 = this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB()).iterator();
            if (var4.hasNext()) {
               EntityPlayer near_pl = (EntityPlayer)var4.next();
               this.func_70624_b(near_pl);
            }
         }
      } else if (this.isInStealth()) {
         if (this.renderAlpha > 0.0F) {
            this.renderAlpha -= 0.05F;
         }
      } else if (this.renderAlpha < 1.0F) {
         this.renderAlpha += 0.05F;
      }

   }

   private void floorIncrement() {
      ++this.floorStyle;
      if (this.floorStyle == 3) {
         this.floorStyle = 0;
      }

      AxisAlignedBB aabb = this.getArenaAABB();
      double blockY = aabb.field_72338_b;
      switch (this.floorStyle) {
         case 0:
            this.soundPlayers(SoundInit.GENERIC_POP, 1.0F);

            for(double blockX = aabb.field_72340_a; blockX < aabb.field_72336_d; ++blockX) {
               for(double blockZ = aabb.field_72339_c; blockZ < aabb.field_72334_f; ++blockZ) {
                  BlockPos checkPos = new BlockPos(blockX, blockY, blockZ);
                  IBlockState floorState = this.field_70170_p.func_180495_p(checkPos);
                  if (floorState.func_177230_c() == BlockInit.neoshocker) {
                     BlockNeoshocker shock = (BlockNeoshocker)floorState.func_177230_c();
                     this.field_70170_p.func_175656_a(checkPos, shock.func_176203_a(0));
                  }
               }
            }
            break;
         case 1:
            this.soundPlayers(SoundInit.GENERIC_POP, 1.0F);

            for(double blockX = aabb.field_72340_a; blockX < aabb.field_72336_d; ++blockX) {
               for(double blockZ = aabb.field_72339_c; blockZ < aabb.field_72334_f; ++blockZ) {
                  BlockPos checkPos = new BlockPos(blockX, blockY, blockZ);
                  IBlockState floorState = this.field_70170_p.func_180495_p(checkPos);
                  if (floorState.func_177230_c() == BlockInit.neoshocker && this.field_70146_Z.nextInt(5) == 0) {
                     BlockNeoshocker shock = (BlockNeoshocker)floorState.func_177230_c();
                     this.field_70170_p.func_175656_a(checkPos, shock.func_176203_a(1));
                  }
               }
            }
            break;
         case 2:
            this.soundPlayers(SoundInit.ELECTRIC_SHOCK, 1.0F);

            for(double blockX = aabb.field_72340_a; blockX < aabb.field_72336_d; ++blockX) {
               for(double blockZ = aabb.field_72339_c; blockZ < aabb.field_72334_f; ++blockZ) {
                  BlockPos checkPos = new BlockPos(blockX, blockY, blockZ);
                  IBlockState floorState = this.field_70170_p.func_180495_p(checkPos);
                  if (floorState.func_177230_c() == BlockInit.neoshocker) {
                     BlockNeoshocker shock = (BlockNeoshocker)floorState.func_177230_c();
                     int meta = shock.func_176201_c(floorState);
                     if (meta == 1) {
                        this.field_70170_p.func_175656_a(checkPos, shock.func_176203_a(2));
                     }
                  }
               }
            }
      }

   }

   private AxisAlignedBB getArenaAABB() {
      return GalaxyCoordinates.getShockArenaAABB();
   }

   protected void updateLifeAction() {
      int lifePercent = Math.round((float)(100 * (this.numberOfLives() - this.getLivesCount()) / this.numberOfLives()));
      this.messagePlayers(TextFmt.Gold + "The Galactic Terror is at " + lifePercent + "% health.");
   }

   protected void messagePlayers(String message) {
      for(EntityPlayer contender : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
         contender.func_145747_a(new TextComponentString(message));
      }

   }

   protected void soundPlayers(SoundEvent sound, float vol) {
      for(EntityPlayer contender : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
         this.field_70170_p.func_184133_a((EntityPlayer)null, contender.func_180425_c(), sound, SoundCategory.MASTER, vol, 0.9F + this.field_70146_Z.nextFloat() * 0.2F);
      }

   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)10000.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.25F);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.GALACTIC_TERROR_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.GALACTIC_TERROR_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.GALACTIC_TERROR_AMBIENT;
   }

   protected int numberOfLives() {
      return 250;
   }

   public void trueDeathAction() {
      if (!this.field_70170_p.field_72995_K) {
         this.func_145779_a(ItemInit.multigalacticPowerCrystal, 1);
      }

   }

   protected EntityAIFloatAttack createShootAI() {
      return null;
   }

   static {
      STEALTH = EntityDataManager.func_187226_a(EntityGalacticTerror.class, DataSerializers.field_187198_h);
   }
}
