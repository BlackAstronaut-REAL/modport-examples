package xol.lostinfinity.mob.entity.contest.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import xol.lostinfinity.block.misc.BlockBattleSnake;
import xol.lostinfinity.block.misc.BlockBattleSnakePowerup;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.util.coordinates.ContestCoordinates;

public class EntityControllerBattleSnakes extends EntityControllerBase {
   private static final Vec3i dirRight = new Vec3i(1, 0, 0);
   private static final Vec3i dirUp = new Vec3i(0, 0, 1);
   private static final int powerupTimer = 200;
   private static final int numPowerups = 2;
   ArrayList<BattleSnake> snakes = null;
   HashMap<UUID, BattleSnake> snakeMap = new HashMap();
   HashMap<UUID, BlockPos> controllerMap = null;

   public EntityControllerBattleSnakes(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.0F, 1.0F);
   }

   public void setControllerMap(HashMap<UUID, BlockPos> controllerMap) {
      this.controllerMap = controllerMap;
   }

   public AxisAlignedBB getArenaAABB() {
      return ContestCoordinates.battleSnakesArenaAABB();
   }

   protected AxisAlignedBB getBoardAABB() {
      return ContestCoordinates.battleSnakesBoardAABB();
   }

   public void turnSnake(BlockPos pos, boolean right) {
      if (this.snakeMap != null && this.controllerMap != null) {
         UUID playerID = null;

         label43:
         for(UUID pl_id : this.getPlayerList()) {
            BlockPos controlPos = (BlockPos)this.controllerMap.get(pl_id);
            if (controlPos != null) {
               for(int i = -2; i <= 2; ++i) {
                  for(int j = -2; j <= 2; ++j) {
                     BlockPos checkPos = pos.func_177982_a(i, 0, j);
                     if (checkPos.equals(controlPos)) {
                        playerID = pl_id;
                        break label43;
                     }
                  }
               }
            }
         }

         if (playerID != null) {
            BattleSnake snake = (BattleSnake)this.snakeMap.get(playerID);
            if (snake != null) {
               snake.turn(right);
            }
         }

      }
   }

   public void removePlayerByUUID(UUID playerID) {
      super.removePlayerByUUID(playerID);
      this.snakeMap.remove(playerID);
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa > 2 && this.snakes == null || this.controllerMap == null || this.getPlayerList().isEmpty()) {
            this.func_70106_y();
         }

         if (this.snakes != null) {
            ArrayList<BattleSnake> dead = new ArrayList();

            for(BattleSnake snake : this.snakes) {
               if (snake != null) {
                  if (snake.isDead()) {
                     this.removePlayerByUUID(snake.getPlayerID());
                     dead.add(snake);
                  } else {
                     snake.update(this.field_70170_p);
                     if (!this.inBoard(snake)) {
                        snake.die(this.field_70170_p);
                        this.removePlayerByUUID(snake.getPlayerID());
                        dead.add(snake);
                     }
                  }
               }
            }

            this.snakes.removeAll(dead);
            if (this.field_70173_aa % 200 == 0) {
               AxisAlignedBB board = this.getBoardAABB();
               int col = (int)board.field_72336_d - (int)board.field_72340_a;
               int row = (int)board.field_72334_f - (int)board.field_72339_c;

               for(int i = 0; i < 2; ++i) {
                  int randX = this.field_70170_p.field_73012_v.nextInt(col);
                  int randZ = this.field_70170_p.field_73012_v.nextInt(row);
                  int roll = this.field_70170_p.field_73012_v.nextInt(10);
                  BlockPos powerupPos = new BlockPos((int)board.field_72340_a + randX, (int)board.field_72338_b + 2, (int)board.field_72339_c + randZ);
                  if (this.field_70170_p.func_175623_d(powerupPos)) {
                     if (roll == 0) {
                        this.field_70170_p.func_175656_a(powerupPos, BlockInit.battleSnakePowerup.func_176203_a(2));
                     } else if (roll <= 2) {
                        this.field_70170_p.func_175656_a(powerupPos, BlockInit.battleSnakePowerup.func_176203_a(1));
                     } else {
                        this.field_70170_p.func_175656_a(powerupPos, BlockInit.battleSnakePowerup.func_176203_a(0));
                     }
                  }
               }
            }
         }
      }

   }

   private boolean inBoard(BattleSnake snake) {
      if (snake.getHead() != null) {
         int x = snake.getHead().getPos().func_177958_n();
         int z = snake.getHead().getPos().func_177952_p();
         AxisAlignedBB board = this.getBoardAABB();
         return x >= (int)Math.floor(board.field_72340_a) && x <= (int)board.field_72336_d && z >= (int)board.field_72339_c && z <= (int)board.field_72334_f;
      } else {
         return false;
      }
   }

   protected void endGame() {
      if (this.snakes != null) {
         for(BattleSnake snake : this.snakes) {
            if (!snake.isDead()) {
               snake.die(this.field_70170_p);
            }
         }
      }

      this.func_70106_y();
   }

   protected BlockPos getSnapPos() {
      return ContestCoordinates.battleSnakesControllerPos();
   }

   protected void rewardPlayer(EntityPlayer player, int placement) {
      BlockPos teleTo = ContestCoordinates.battleSnakesLobbyPos();
      player.func_70634_a((double)teleTo.func_177958_n(), (double)teleTo.func_177956_o(), (double)teleTo.func_177952_p());
      int reward_count = Math.min(10 + 20 * placement + (placement == this.contenderCount - 1 ? this.contenderCount * 10 : 0), 50);
      player.func_191521_c(new ItemStack(ItemInit.zirconiaCeladon, reward_count));
   }

   public void setupSnakes() {
      int x1 = (int)this.getBoardAABB().field_72340_a;
      int z1 = (int)this.getBoardAABB().field_72339_c;
      int x2 = (int)this.getBoardAABB().field_72340_a;
      int z2 = (int)this.getBoardAABB().field_72334_f;
      int x3 = (int)this.getBoardAABB().field_72336_d;
      int z3 = (int)this.getBoardAABB().field_72334_f;
      int x4 = (int)this.getBoardAABB().field_72336_d;
      int z4 = (int)this.getBoardAABB().field_72339_c;
      int y = (int)this.getBoardAABB().field_72338_b + 2;
      List<UUID> players = this.getPlayerList();
      if (players.size() == this.contenderCount) {
         this.snakes = new ArrayList();
         BattleSnake snake1 = new BattleSnake((UUID)players.get(0), 1);
         BattleSnake snake2 = new BattleSnake((UUID)players.get(1), 2);
         snake1.createSnake(new BlockPos(x1, y, z1), this.field_70170_p);
         snake2.createSnake(new BlockPos(x2, y, z2), this.field_70170_p);
         this.snakes.add(snake1);
         this.snakes.add(snake2);
         this.snakeMap.put(players.get(0), snake1);
         this.snakeMap.put(players.get(1), snake2);
         if (this.contenderCount > 2) {
            BattleSnake snake3 = new BattleSnake((UUID)players.get(2), 3);
            snake3.createSnake(new BlockPos(x3, y, z3), this.field_70170_p);
            this.snakes.add(snake3);
            this.snakeMap.put(players.get(2), snake3);
         }

         if (this.contenderCount == 4) {
            BattleSnake snake4 = new BattleSnake((UUID)players.get(3), 4);
            snake4.createSnake(new BlockPos(x4, y, z4), this.field_70170_p);
            this.snakes.add(snake4);
            this.snakeMap.put(players.get(3), snake4);
         }

         if (this.snakes.size() != this.snakeMap.size()) {
            System.out.println("Snake mapping does not match number of snakes!");
         }

      }
   }

   private class BattleSnake {
      private UUID playerID;
      private int num;
      private int dir;
      private int timer;
      private int time;
      private SnakeNode head;
      private SnakeNode tail;
      private boolean isDead;
      private boolean turned;

      private BattleSnake(UUID playerID, int num) {
         this.playerID = null;
         this.num = -1;
         this.dir = 0;
         this.timer = 13;
         this.time = 0;
         this.head = null;
         this.tail = null;
         this.isDead = false;
         this.turned = false;
         this.playerID = playerID;
         this.num = num;
         this.dir = num - 1;
      }

      public UUID getPlayerID() {
         return this.playerID;
      }

      public boolean isDead() {
         return this.isDead;
      }

      public void setTimer(int timer) {
         this.timer = timer;
      }

      public int getTimer() {
         return this.timer;
      }

      private Vec3i getDirectionVec() {
         switch (this.dir) {
            case 0:
               return EntityControllerBattleSnakes.dirUp;
            case 1:
               return EntityControllerBattleSnakes.dirRight;
            case 2:
               return new Vec3i(EntityControllerBattleSnakes.dirUp.func_177958_n() * -1, 0, EntityControllerBattleSnakes.dirUp.func_177952_p() * -1);
            case 3:
               return new Vec3i(EntityControllerBattleSnakes.dirRight.func_177958_n() * -1, 0, EntityControllerBattleSnakes.dirRight.func_177952_p() * -1);
            default:
               return EntityControllerBattleSnakes.dirUp;
         }
      }

      public void turn(boolean right) {
         if (!this.turned) {
            if (!right) {
               if (this.dir < 3) {
                  ++this.dir;
               } else {
                  this.dir = 0;
               }
            } else if (this.dir > 0) {
               --this.dir;
            } else {
               this.dir = 4;
            }

            this.turned = true;
         }

      }

      public void createSnake(BlockPos pos, World world) {
         BlockPos centrePos = null;
         BlockPos headPos = null;
         switch (this.num) {
            case 1:
               centrePos = pos.func_177971_a(EntityControllerBattleSnakes.dirUp);
               headPos = centrePos.func_177971_a(EntityControllerBattleSnakes.dirUp);
               break;
            case 2:
               centrePos = pos.func_177971_a(EntityControllerBattleSnakes.dirRight);
               headPos = centrePos.func_177971_a(EntityControllerBattleSnakes.dirRight);
               break;
            case 3:
               centrePos = pos.func_177973_b(EntityControllerBattleSnakes.dirUp);
               headPos = centrePos.func_177973_b(EntityControllerBattleSnakes.dirUp);
               break;
            case 4:
               centrePos = pos.func_177973_b(EntityControllerBattleSnakes.dirRight);
               headPos = centrePos.func_177973_b(EntityControllerBattleSnakes.dirRight);
               break;
            default:
               return;
         }

         if (centrePos != null && headPos != null) {
            SnakeNode tail = new SnakeNode(pos);
            SnakeNode centre = new SnakeNode(centrePos);
            SnakeNode head = new SnakeNode(headPos);
            head.setNext(centre);
            centre.setNext(tail);
            this.head = head;
            this.tail = tail;
            world.func_175656_a(headPos, BlockInit.battleSnake.func_176203_a(this.num - 1));
            world.func_175656_a(centrePos, BlockInit.battleSnake.func_176203_a(this.num - 1));
            world.func_175656_a(pos, BlockInit.battleSnake.func_176203_a(this.num - 1));
         }

      }

      public void advance(World world) {
         if (this.head != null && this.tail != null) {
            BlockPos next = this.head.getPos().func_177971_a(this.getDirectionVec());
            boolean fed = false;
            boolean poisoned = false;
            if (!world.func_175623_d(next)) {
               IBlockState state = world.func_180495_p(next);
               Block block = state.func_177230_c();
               if (block instanceof BlockBattleSnake) {
                  this.die(world);
                  return;
               }

               if (block instanceof BlockBattleSnakePowerup) {
                  int meta = ((BlockBattleSnakePowerup)block).func_176201_c(state);
                  switch (meta) {
                     case 0:
                        fed = true;
                        break;
                     case 1:
                        if (this.getTimer() > 8) {
                           this.setTimer(this.getTimer() - 2);
                        }
                        break;
                     case 2:
                        poisoned = true;
                  }
               }
            }

            SnakeNode oldHead = this.head;
            this.head = null;
            this.head = new SnakeNode(next);
            this.head.setNext(oldHead);
            world.func_175656_a(next, BlockInit.battleSnakeHead.func_176203_a(this.num - 1));
            world.func_175656_a(oldHead.getPos(), BlockInit.battleSnake.func_176203_a(this.num - 1));
            SnakeNode prevTail = this.tail.getPrev();
            if (prevTail != null) {
               SnakeNode prevTail2 = prevTail.getPrev();
               if (prevTail2 != null && poisoned) {
                  world.func_175698_g(this.tail.getPos());
                  world.func_175698_g(prevTail.getPos());
                  SnakeNode var10 = null;
                  this.tail = null;
                  this.tail = prevTail2;
                  prevTail2.setNext((SnakeNode)null);
                  if (this.tail.equals(this.head)) {
                     this.die(world);
                  }
               } else if (!fed) {
                  world.func_175698_g(this.tail.getPos());
                  this.tail = null;
                  this.tail = prevTail;
                  prevTail.setNext((SnakeNode)null);
               }

            }
         }
      }

      private void die(World world) {
         this.isDead = true;

         SnakeNode next;
         for(SnakeNode node = this.head; node != null; node = next) {
            next = node.getNext();
            world.func_175698_g(node.getPos());
            node = null;
         }

      }

      public SnakeNode getHead() {
         return this.head;
      }

      public void update(World world) {
         if (this.time < this.timer) {
            ++this.time;
         } else {
            this.time = 0;
            this.turned = false;
            this.advance(world);
         }

      }

      private class SnakeNode {
         private BlockPos pos;
         private SnakeNode next;
         private SnakeNode prev;

         private SnakeNode(BlockPos pos) {
            this.pos = null;
            this.next = null;
            this.prev = null;
            this.setPos(pos);
         }

         public void setPos(BlockPos pos) {
            this.pos = new BlockPos(pos);
         }

         public BlockPos getPos() {
            return this.pos;
         }

         public void setNext(SnakeNode next) {
            this.next = next;
            if (next != null) {
               next.setPrev(this);
            }

         }

         public void setPrev(SnakeNode prev) {
            this.prev = prev;
         }

         public SnakeNode getPrev() {
            return this.prev;
         }

         public SnakeNode getNext() {
            return this.next;
         }
      }
   }
}
