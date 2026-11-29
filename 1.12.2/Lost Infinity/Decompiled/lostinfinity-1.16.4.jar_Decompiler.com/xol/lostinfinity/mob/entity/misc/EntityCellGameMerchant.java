package xol.lostinfinity.mob.entity.misc;

import java.util.ArrayList;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xol.lostinfinity.block.activator.BlockCellContainer;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;

public class EntityCellGameMerchant extends EntityLiving {
   private boolean game = false;
   private boolean win = false;
   private boolean lose = false;
   private int cell1 = -1;
   private int cell2 = -1;
   private static int numSteps = 30;
   private boolean sentWinMessage = false;
   private ArrayList<BlockPos> cells = null;
   private ArrayList<Integer> amounts = null;
   private ArrayList<Integer> winningAmounts = null;
   private ArrayList<Integer> capacities = null;

   public void setCellPositions(BlockPos ref, int radius, World world, EntityPlayer playerIn) {
      this.cells = new ArrayList();
      this.amounts = new ArrayList();
      this.capacities = new ArrayList();
      this.winningAmounts = new ArrayList();

      for(int i = -radius; i <= radius; ++i) {
         for(int k = -radius; k <= radius; ++k) {
            if (world.func_180495_p(ref.func_177982_a(i, 1, k)).func_177230_c() instanceof BlockCellContainer) {
               this.cells.add(ref.func_177982_a(i, 1, k));
               IBlockState state = this.getRandomCell();
               this.field_70170_p.func_175656_a(ref.func_177982_a(i, 1, k), state);
               Block cell = state.func_177230_c();
               int capacity = this.getBlockCapacity(cell);
               int randAmount = world.field_73012_v.nextInt(capacity + 1);
               this.capacities.add(capacity);
               this.amounts.add(randAmount);
               this.setCellState(this.cells.size() - 1, randAmount, world);
            }
         }
      }

      this.setGoalAmounts(world, playerIn);
      this.startGame();
   }

   public IBlockState getRandomCell() {
      Random rand = new Random();
      int randCell = rand.nextInt(4);
      switch (randCell) {
         case 0:
            return BlockInit.cellContainer3.func_176223_P();
         case 1:
            return BlockInit.cellContainer5.func_176223_P();
         case 2:
            return BlockInit.cellContainer7.func_176223_P();
         case 3:
            return BlockInit.cellContainer9.func_176223_P();
         default:
            return BlockInit.cellContainer3.func_176223_P();
      }
   }

   private int getBlockCapacity(Block block) {
      if (block.equals(BlockInit.cellContainer3)) {
         return 3;
      } else if (block.equals(BlockInit.cellContainer5)) {
         return 5;
      } else if (block.equals(BlockInit.cellContainer7)) {
         return 7;
      } else {
         return block.equals(BlockInit.cellContainer9) ? 9 : 0;
      }
   }

   private void setGoalAmounts(World world, EntityPlayer playerIn) {
      ArrayList<Integer> tempAmounts = new ArrayList();
      tempAmounts.addAll(this.amounts);

      for(int i = 0; i < numSteps; ++i) {
         int first = world.field_73012_v.nextInt(this.cells.size());

         int second;
         for(second = world.field_73012_v.nextInt(this.cells.size()); second == first; second = world.field_73012_v.nextInt(this.cells.size())) {
         }

         int amount1 = (Integer)tempAmounts.get(first);
         int amount2 = (Integer)tempAmounts.get(second);
         int capacity = (Integer)this.capacities.get(second);
         int space = capacity - amount2;
         if (amount1 <= space) {
            amount2 += amount1;
            amount1 = 0;
         } else if (amount1 > space) {
            amount1 -= space;
            amount2 += space;
         }

         tempAmounts.set(first, amount1);
         tempAmounts.set(second, amount2);
      }

      this.winningAmounts.addAll(tempAmounts);
   }

   public EntityCellGameMerchant(World worldIn) {
      super(worldIn);
   }

   public void selectCell1(BlockPos pos, World world, EntityPlayer playerIn) {
      for(int i = 0; i < this.cells.size(); ++i) {
         BlockPos cellPos = (BlockPos)this.cells.get(i);
         if (pos.equals(cellPos)) {
            if (this.cell1 != i) {
               this.cell1 = i;
               playerIn.func_145747_a(new TextComponentString(TextFmt.getFormatting(TextFmt.Bold, TextFmt.Green) + String.format("Container %d selected to transfer from", i + 1)));
            }

            if (this.cell1 != -1 && this.cell2 != -1) {
               this.pour(world, playerIn);
            }

            return;
         }
      }

   }

   public void selectCell2(BlockPos pos, World world, EntityPlayer playerIn) {
      for(int i = 0; i < this.cells.size(); ++i) {
         BlockPos cellPos = (BlockPos)this.cells.get(i);
         if (pos.equals(cellPos)) {
            if (this.cell2 != i) {
               this.cell2 = i;
               playerIn.func_145747_a(new TextComponentString(TextFmt.getFormatting(TextFmt.Bold, TextFmt.Green) + String.format("Container %d selected as receptacle", i + 1)));
            }

            if (this.cell1 != -1 && this.cell2 != -1) {
               this.pour(world, playerIn);
            }

            return;
         }
      }

   }

   private void pour(World world, EntityPlayer playerIn) {
      if (this.cell1 != -1 && this.cell2 != -1 && this.cell1 != this.cell2) {
         int amount1 = (Integer)this.amounts.get(this.cell1);
         int amount2 = (Integer)this.amounts.get(this.cell2);
         int capacity = (Integer)this.capacities.get(this.cell2);
         int space = capacity - amount2;
         if (amount1 <= space) {
            amount2 += amount1;
            amount1 = 0;
         } else if (amount1 > space) {
            amount1 -= space;
            amount2 += space;
         }

         this.amounts.set(this.cell1, amount1);
         this.amounts.set(this.cell2, amount2);
         this.setCellState(this.cell1, amount1, world);
         this.setCellState(this.cell2, amount2, world);
         playerIn.func_145747_a(new TextComponentString(TextFmt.getFormatting(TextFmt.Bold, TextFmt.Green) + String.format("Transferred possible cells from container %d to container %d", this.cell1 + 1, this.cell2 + 1)));
         this.cell1 = -1;
         this.cell2 = -1;
         if (this.game) {
            this.checkWin(playerIn);
         }
      }

   }

   private void checkWin(EntityPlayer playerIn) {
      for(int i = 0; i < this.amounts.size(); ++i) {
         if (this.amounts.get(i) != this.winningAmounts.get(i)) {
            this.win = false;
            return;
         }
      }

      this.win = true;
   }

   private void setCellState(int cell, int amount, World world) {
      Block block = world.func_180495_p((BlockPos)this.cells.get(cell)).func_177230_c();
      if (block instanceof BlockCellContainer) {
         this.field_70170_p.func_175656_a((BlockPos)this.cells.get(cell), ((BlockCellContainer)block).getStateWithAmount(amount));
      }

   }

   protected void func_70088_a() {
      super.func_70088_a();
   }

   public void startGame() {
      for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_72314_b((double)15.0F, (double)15.0F, (double)15.0F))) {
         near_pl.func_145747_a(new TextComponentString(TextFmt.getFormatting(TextFmt.Bold, TextFmt.Green) + "Transfer cells between the containers to balance them to the correct levels, click with power analyzer to select which container to transfer from, click with hand to set the container receiving power."));
      }

      this.game = true;
   }

   public boolean func_184645_a(EntityPlayer player, EnumHand hand) {
      if (!this.field_70170_p.field_72995_K && this.win) {
         if (this.func_110143_aJ() == 69.0F) {
            this.func_145779_a(ItemInit.powerBlade, 1);
         } else if (this.func_110143_aJ() == 420.0F) {
            this.func_145779_a(ItemInit.microstoragePowerCluster, 1);
         }

         this.win = false;
         this.deathEffect();
      }

      return true;
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa % 5 == 0 && this.cells == null) {
            this.deathEffect();
         }

         if (this.field_70173_aa % 140000 == 0 && this.cells != null && !this.win) {
            for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_72314_b((double)25.0F, (double)35.0F, (double)25.0F))) {
               near_pl.func_145747_a(new TextComponentString(TextFmt.getFormatting(TextFmt.Bold, TextFmt.Red) + "Oh no! The levels are still incorrect!"));
               this.game = false;
            }

            this.deathEffect();
         }

         if (this.win && !this.sentWinMessage) {
            for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_72314_b((double)25.0F, (double)32.0F, (double)25.0F))) {
               near_pl.func_145747_a(new TextComponentString(TextFmt.getFormatting(TextFmt.Bold, TextFmt.Green) + "The levels are correct! Come receive your reward!"));
            }

            this.sentWinMessage = true;
         }
      }

   }

   private void deathEffect() {
      ((WorldServer)this.field_70170_p).func_175739_a(EnumParticleTypes.PORTAL, this.field_70165_t, this.field_70163_u, this.field_70161_v, 12, ((double)-0.5F + this.field_70146_Z.nextDouble()) * (double)3.0F, 0.3, ((double)-0.5F + this.field_70146_Z.nextDouble()) * (double)3.0F, (double)0.15F, new int[0]);
      this.func_70106_y();
   }

   protected SoundEvent func_184639_G() {
      return SoundEvents.field_187910_gj;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundEvents.field_187912_gl;
   }

   protected SoundEvent func_184615_bR() {
      return SoundEvents.field_187911_gk;
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.2);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)20.0F);
   }

   public void readPowerLevel(BlockPos pos, World worldIn, EntityPlayer playerIn) {
      for(int i = 0; i < this.cells.size(); ++i) {
         BlockPos cellPos = (BlockPos)this.cells.get(i);
         if (pos.equals(cellPos)) {
            int goalAmount = (Integer)this.winningAmounts.get(i);
            playerIn.func_145747_a(new TextComponentString(TextFmt.getFormatting(TextFmt.Bold, TextFmt.Green) + String.format("This container needs %d cells", goalAmount)));
            return;
         }
      }

   }
}
