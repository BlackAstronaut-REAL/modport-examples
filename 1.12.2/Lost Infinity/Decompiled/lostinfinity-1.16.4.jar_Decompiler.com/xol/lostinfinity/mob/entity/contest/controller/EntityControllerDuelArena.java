package xol.lostinfinity.mob.entity.contest.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.projectile.entity.EntityFountainPellet;
import xol.lostinfinity.util.coordinates.ContestCoordinates;

public class EntityControllerDuelArena extends EntityControllerBase {
   private ArrayList<BlockPos> heatTraps = null;
   private ArrayList<BlockPos> fountainTraps = null;
   private HashMap<UUID, Integer> playerHits = null;
   private static final int maxHits = 30;

   public void initDuel() {
      this.playerHits = new HashMap();
      this.heatTraps = new ArrayList();
      this.fountainTraps = new ArrayList();

      for(UUID pl_id : this.getPlayerList()) {
         this.playerHits.put(pl_id, 0);
      }

      AxisAlignedBB arena = this.getArenaAABB();

      for(int i = (int)arena.field_72340_a; i <= (int)arena.field_72336_d; ++i) {
         for(int k = (int)arena.field_72339_c; k <= (int)arena.field_72334_f; ++k) {
            BlockPos check = new BlockPos((double)i, arena.field_72338_b, (double)k);
            Block block = this.field_70170_p.func_180495_p(check).func_177230_c();
            if (block.equals(BlockInit.championHeatTrap)) {
               this.heatTraps.add(check);
            } else if (block.equals(BlockInit.championFountainTrap)) {
               this.fountainTraps.add(check);
            }
         }
      }

   }

   public void hitPlayer(EntityPlayer player, int numHits) {
      UUID pl_id = player.func_110124_au();
      int hits = 0;
      if (this.playerHits != null) {
         if (this.playerHits.containsKey(pl_id)) {
            hits = (Integer)this.playerHits.get(pl_id) + numHits;
            if (hits > 30) {
               hits = 30;
            }

            this.playerHits.replace(pl_id, hits);
         }

         this.messageContenders(TextFmt.Red, String.format("%s is at %d hits", player.func_70005_c_(), hits));
      }
   }

   public EntityControllerDuelArena(World worldIn) {
      super(worldIn);
      this.func_70105_a(5.0F, 12.0F);
   }

   public AxisAlignedBB getArenaAABB() {
      return ContestCoordinates.duelArenaAABB();
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa == 1200) {
            this.messageContenders(TextFmt.Red, "A more powerful sword awaits at your spawn point!");
            BlockPos spawn = new BlockPos(99, 33, 256);
            EntityItem sword = new EntityItem(this.field_70170_p, (double)spawn.func_177958_n(), (double)spawn.func_177956_o() + 0.4, (double)spawn.func_177952_p(), new ItemStack(ItemInit.duelingSwordSharp));
            sword.field_70159_w = (double)0.0F;
            sword.field_70181_x = (double)0.0F;
            sword.field_70179_y = (double)0.0F;
            this.field_70170_p.func_72838_d(sword);
         }

         if (this.field_70173_aa == 2400) {
            this.messageContenders(TextFmt.Dark_Red, "THE MOST POWERFUL DUELING WEAPONS HAVE ARRIVED AT YOUR SPAWNS!");
            BlockPos spawn = new BlockPos(155, 33, 256);
            EntityItem sword = new EntityItem(this.field_70170_p, (double)spawn.func_177958_n(), (double)spawn.func_177956_o() + 0.4, (double)spawn.func_177952_p(), new ItemStack(ItemInit.duelingSwordRazorEdged));
            sword.field_70159_w = (double)0.0F;
            sword.field_70181_x = (double)0.0F;
            sword.field_70179_y = (double)0.0F;
            this.field_70170_p.func_72838_d(sword);
         }

         if (this.field_70173_aa > 2 && this.playerHits == null || this.contenderCount < 2) {
            this.func_70106_y();
         }

         List<EntityPlayer> inAABB = this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB());
         List<UUID> toRemove = new ArrayList();

         for(UUID pl_id : this.getPlayerList()) {
            if (this.playerHits.containsKey(pl_id) && (Integer)this.playerHits.get(pl_id) >= 30) {
               toRemove.add(pl_id);
            }
         }

         this.removeMultiplePlayers(toRemove);

         for(EntityPlayer near_pl : inAABB) {
            near_pl.field_70143_R = -1.0F;
            near_pl.func_70691_i(2.0F);
            if (near_pl.field_71075_bZ.field_75100_b) {
               this.removePlayer(near_pl);
            }

            BlockPos playerPos = near_pl.func_180425_c().func_177977_b();
            IBlockState state = this.field_70170_p.func_180495_p(playerPos);
            Block block = state.func_177230_c();
            if (block.equals(BlockInit.championLauncher)) {
               if ((double)playerPos.func_177958_n() < (this.getArenaAABB().field_72336_d + this.getArenaAABB().field_72340_a) / (double)2.0F) {
                  near_pl.func_70024_g((double)200.0F, (double)1.0F, (double)0.0F);
               } else {
                  near_pl.func_70024_g((double)-200.0F, (double)1.0F, (double)0.0F);
               }

               near_pl.field_70133_I = true;
            } else if (block.equals(BlockInit.championHeatTrap) && this.field_70173_aa % 20 == 0 && state.equals(BlockInit.championHeatTrap.func_176203_a(1))) {
               this.hitPlayer(near_pl, 2);
            }
         }

         if (this.field_70173_aa % 200 >= 100 && this.field_70173_aa % 3 == 0) {
            for(BlockPos pos : this.fountainTraps) {
               EntityFountainPellet shot = new EntityFountainPellet(this.field_70170_p);
               shot.func_70107_b((double)pos.func_177958_n() + (double)0.5F, (double)pos.func_177956_o(), (double)pos.func_177952_p() + (double)0.5F);
               shot.func_70186_c(-0.15 + this.field_70170_p.field_73012_v.nextDouble() * 0.3, this.field_70170_p.field_73012_v.nextDouble() + (double)2.0F, -0.15 + this.field_70170_p.field_73012_v.nextDouble() * 0.3, 1.5F, 2.0F);
               this.field_70170_p.func_72838_d(shot);
            }
         }

         if (this.field_70173_aa % 200 < 100 && this.field_70173_aa % 20 == 0) {
            for(BlockPos pos : this.heatTraps) {
               if (this.field_70170_p.field_73012_v.nextBoolean()) {
                  this.field_70170_p.func_175656_a(pos, BlockInit.championHeatTrap.func_176203_a(1));
               } else {
                  this.field_70170_p.func_175656_a(pos, BlockInit.championHeatTrap.func_176203_a(0));
               }
            }
         }
      }

   }

   protected BlockPos getSnapPos() {
      return ContestCoordinates.duelControllerPos();
   }

   protected void rewardPlayer(EntityPlayer player, int placement) {
      this.playerHits = null;
      BlockPos teleTo = ContestCoordinates.duelLobbyPos();
      player.func_70634_a((double)teleTo.func_177958_n(), (double)teleTo.func_177956_o(), (double)teleTo.func_177952_p());

      for(int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
         if (player.field_71071_by.func_70301_a(i).func_77973_b() == ItemInit.duelingSwordDull || player.field_71071_by.func_70301_a(i).func_77973_b() == ItemInit.duelingSwordSharp || player.field_71071_by.func_70301_a(i).func_77973_b() == ItemInit.duelingSwordRazorEdged) {
            player.field_71071_by.func_70299_a(i, ItemStack.field_190927_a);
         }
      }

      int reward_count = placement == this.contenderCount - 1 ? 1 : 0;
      if (reward_count > 0) {
         ItemStack stack1 = null;
         ItemStack stack2 = null;
         Iterator var7 = this.field_70170_p.func_72872_a(EntityItemFrame.class, new AxisAlignedBB(ContestCoordinates.duelFrame1Pos())).iterator();
         if (var7.hasNext()) {
            EntityItemFrame frames = (EntityItemFrame)var7.next();
            stack1 = frames.func_82335_i();
         }

         var7 = this.field_70170_p.func_72872_a(EntityItemFrame.class, new AxisAlignedBB(ContestCoordinates.duelFrame2Pos())).iterator();
         if (var7.hasNext()) {
            EntityItemFrame frames = (EntityItemFrame)var7.next();
            stack2 = frames.func_82335_i();
         }

         if (stack1 != null && stack2 != null) {
            player.func_191521_c(stack1.func_77946_l());
            player.func_191521_c(stack2.func_77946_l());
            var7 = this.field_70170_p.func_72872_a(EntityItemFrame.class, new AxisAlignedBB(ContestCoordinates.duelFrame1Pos())).iterator();
            if (var7.hasNext()) {
               EntityItemFrame frames = (EntityItemFrame)var7.next();
               frames.func_82334_a(ItemStack.field_190927_a);
            }

            var7 = this.field_70170_p.func_72872_a(EntityItemFrame.class, new AxisAlignedBB(ContestCoordinates.duelFrame2Pos())).iterator();
            if (var7.hasNext()) {
               EntityItemFrame frames = (EntityItemFrame)var7.next();
               frames.func_82334_a(ItemStack.field_190927_a);
            }
         }
      }

   }
}
