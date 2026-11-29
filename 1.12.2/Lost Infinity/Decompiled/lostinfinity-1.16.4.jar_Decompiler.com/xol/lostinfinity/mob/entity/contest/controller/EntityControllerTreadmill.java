package xol.lostinfinity.mob.entity.contest.controller;

import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.mob.entity.contest.misc.EntityTreadmillObstacle;
import xol.lostinfinity.mob.entity.contest.misc.EntityTreadmillObstacleJumpable;
import xol.lostinfinity.util.coordinates.ContestCoordinates;

public class EntityControllerTreadmill extends EntityControllerBase {
   private static final int treadHeight = 45;

   public EntityControllerTreadmill(World worldIn) {
      super(worldIn);
      this.func_70105_a(5.0F, 12.0F);
   }

   protected AxisAlignedBB getArenaAABB() {
      return ContestCoordinates.treadmillArenaAABB();
   }

   protected BlockPos getSnapPos() {
      return ContestCoordinates.treadmillControllerPos();
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         AxisAlignedBB treadmillBB = ContestCoordinates.treadmillGridAABB();
         int maxX = (int)treadmillBB.field_72336_d;
         int minZ = (int)treadmillBB.field_72339_c + 1;
         int maxZ = (int)treadmillBB.field_72334_f - 1;
         int y = 46;
         int count = 0;
         if (this.field_70173_aa % 40 == 0) {
            for(int i = minZ; i <= maxZ; ++i) {
               BlockPos obsPos = new BlockPos(maxX, y, i);
               if (count < 6 && this.field_70146_Z.nextInt(3) == 0) {
                  ++count;
                  if (this.field_70146_Z.nextBoolean()) {
                     EntityTreadmillObstacle obs = new EntityTreadmillObstacle(this.field_70170_p);
                     obs.setVisual(this.field_70146_Z.nextInt(5) + 1);
                     obs.setSpeed(0.2F + this.field_70146_Z.nextFloat() * 0.1F);
                     obs.func_70634_a((double)obsPos.func_177958_n() - (double)0.5F, (double)obsPos.func_177956_o(), (double)obsPos.func_177952_p() + (double)0.5F);
                     this.field_70170_p.func_72838_d(obs);
                  } else {
                     EntityTreadmillObstacleJumpable obs = new EntityTreadmillObstacleJumpable(this.field_70170_p);
                     obs.setVisual(this.field_70146_Z.nextInt(5) + 1);
                     obs.setSpeed(0.2F + this.field_70146_Z.nextFloat() * 0.1F);
                     obs.func_70634_a((double)obsPos.func_177958_n() - (double)0.5F, (double)obsPos.func_177956_o(), (double)obsPos.func_177952_p() + (double)0.5F);
                     this.field_70170_p.func_72838_d(obs);
                  }
               }
            }
         }

         this.field_70170_p.func_72872_a(EntityTreadmillObstacle.class, treadmillBB);
         List<EntityPlayer> arenaPlayers = this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB());
         List<EntityPlayer> inPlayers = this.field_70170_p.func_72872_a(EntityPlayer.class, treadmillBB);

         for(EntityPlayer player : arenaPlayers) {
            if (!inPlayers.contains(player)) {
               this.removePlayer(player);
            } else if (player.field_71075_bZ.field_75100_b) {
               this.removePlayer(player);
            }
         }
      }

   }

   protected void rewardPlayer(EntityPlayer player, int placement) {
      BlockPos teleTo = ContestCoordinates.treadmillLobbyPos();
      player.func_70634_a((double)teleTo.func_177958_n(), (double)teleTo.func_177956_o(), (double)teleTo.func_177952_p());
      int reward_count = 10 + 20 * placement + (placement == this.contenderCount - 1 ? this.contenderCount * 10 : 0);
      player.func_191521_c(new ItemStack(ItemInit.zirconiaMythic, reward_count));
   }
}
