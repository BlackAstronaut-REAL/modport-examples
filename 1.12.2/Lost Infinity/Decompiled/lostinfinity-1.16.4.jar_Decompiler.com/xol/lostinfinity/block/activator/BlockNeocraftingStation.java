package xol.lostinfinity.block.activator;

import java.util.ArrayList;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.block.basic.BlockBasic;
import xol.lostinfinity.dimension.data.TetrisMap;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;

public class BlockNeocraftingStation extends BlockBasic {
   private static int[][][] linePiece = new int[][][]{{{0, 1, 2, 3}, {0, 0, 0, 0}}, {{0, 0, 0, 0}, {0, 1, 2, 3}}};
   private static int[][][] lPiece = new int[][][]{{{0, 1, 2, 2}, {0, 0, 0, 1}}, {{0, 0, 0, 1}, {0, 1, 2, 2}}, {{0, 0, 0, -1}, {0, 1, 2, 2}}, {{-1, 0, 0, 0}, {0, 0, 1, 2}}, {{1, 0, 0, 0}, {0, 0, 1, 2}}, {{0, 1, 2, 2}, {0, 0, 0, -1}}, {{0, 0, 1, 2}, {-1, 0, 0, 0}}, {{0, 0, 1, 2}, {1, 0, 0, 0}}};
   private static int[][][] tPiece = new int[][][]{{{0, 1, 1, 2}, {0, 0, -1, 0}}, {{0, 1, 1, 1}, {0, 1, 0, -1}}, {{0, 0, 0, 1}, {1, 0, -1, 0}}, {{0, 1, 1, 2}, {0, 0, 1, 0}}};
   private static int[][][] zigPiece = new int[][][]{{{0, 0, 1, 1}, {-1, 0, 0, 1}}, {{1, 1, 0, 0}, {1, 0, 0, -1}}, {{0, 1, 1, 2}, {0, 0, 1, 1}}, {{0, 1, 1, 2}, {0, 0, -1, -1}}};
   private static int[][][] squarePiece = new int[][][]{{{0, 0, 1, 1}, {0, 1, 0, 1}}};

   public BlockNeocraftingStation(String name) {
      super(name);
   }

   public boolean func_180639_a(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      ItemStack stack = playerIn.func_184586_b(hand);
      if (stack.func_77973_b() == ItemInit.polychargeSolution) {
         if (!worldIn.field_72995_K) {
            int randN = worldIn.field_73012_v.nextInt(3) + 1;
            int randM = worldIn.field_73012_v.nextInt(3) + 1;
            TetrisMap map = new TetrisMap(randN * 4, randM * 4);
            playerIn.func_145747_a(new TextComponentString("Fill in an " + randN * 4 + " by " + randM * 4 + " area with the pieces shown."));
            int[] pieceList = map.getPieceList();
            int linePieces = pieceList[0];
            int lPieces = pieceList[1];
            int tPieces = pieceList[2];
            int zigPieces = pieceList[3];
            int squarePieces = pieceList[4];
            Vec3i upDir = new Vec3i(0, 0, 0);
            Vec3i rightDir = new Vec3i(0, 0, 0);
            Vec3i offset = new Vec3i(-7, -2, 13);
            BlockPos ref = pos.func_177971_a(offset);
            if (worldIn.func_180495_p(ref.func_177982_a(-1, 0, 0)).func_177230_c() instanceof BlockNeocraft) {
               upDir = new Vec3i(1, 0, 0);
               rightDir = new Vec3i(0, 0, 1);
            } else if (worldIn.func_180495_p(ref.func_177982_a(1, 0, 0)).func_177230_c() instanceof BlockNeocraft) {
               upDir = new Vec3i(-1, 0, 0);
               rightDir = new Vec3i(0, 0, -1);
            } else if (worldIn.func_180495_p(ref.func_177982_a(0, 0, 1)).func_177230_c() instanceof BlockNeocraft) {
               upDir = new Vec3i(0, 0, -1);
               rightDir = new Vec3i(1, 0, 0);
            } else if (worldIn.func_180495_p(ref.func_177982_a(0, 0, -1)).func_177230_c() instanceof BlockNeocraft) {
               upDir = new Vec3i(0, 0, 1);
               rightDir = new Vec3i(-1, 0, 0);
            }

            BlockPos linePos = ref.func_177982_a(rightDir.func_177958_n() * 1, 1, rightDir.func_177952_p() * 1);
            BlockPos lPos = ref.func_177982_a(rightDir.func_177958_n() * 3, 1, rightDir.func_177952_p() * 3);
            BlockPos tPos = ref.func_177982_a(rightDir.func_177958_n() * 5, 1, rightDir.func_177952_p() * 5);
            BlockPos zigPos = ref.func_177982_a(rightDir.func_177958_n() * 7, 1, rightDir.func_177952_p() * 7);
            BlockPos squarePos = ref.func_177982_a(rightDir.func_177958_n() * 9, 1, rightDir.func_177952_p() * 9);
            this.reset(upDir, rightDir, worldIn, ref);

            for(int i = 0; i < linePieces; ++i) {
               worldIn.func_175656_a(linePos.func_177982_a(0, i, 0), BlockInit.neocraftGoalBlue.func_176223_P());
            }

            for(int i = 0; i < lPieces; ++i) {
               worldIn.func_175656_a(lPos.func_177982_a(0, i, 0), BlockInit.neocraftGoalOrange.func_176223_P());
            }

            for(int i = 0; i < tPieces; ++i) {
               worldIn.func_175656_a(tPos.func_177982_a(0, i, 0), BlockInit.neocraftGoalPink.func_176223_P());
            }

            for(int i = 0; i < zigPieces; ++i) {
               worldIn.func_175656_a(zigPos.func_177982_a(0, i, 0), BlockInit.neocraftGoalGreen.func_176223_P());
            }

            for(int i = 0; i < squarePieces; ++i) {
               worldIn.func_175656_a(squarePos.func_177982_a(0, i, 0), BlockInit.neocraftGoalYellow.func_176223_P());
            }
         }

         stack.func_190918_g(1);
      } else if (!worldIn.field_72995_K) {
         new ArrayList();
         Vec3i upDir = new Vec3i(0, 0, 0);
         Vec3i rightDir = new Vec3i(0, 0, 0);
         Vec3i offset = new Vec3i(-7, -2, 13);
         BlockPos ref = pos.func_177971_a(offset);
         if (worldIn.func_180495_p(ref.func_177982_a(-1, 0, 0)).func_177230_c() instanceof BlockNeocraft) {
            upDir = new Vec3i(1, 0, 0);
            rightDir = new Vec3i(0, 0, 1);
         } else if (worldIn.func_180495_p(ref.func_177982_a(1, 0, 0)).func_177230_c() instanceof BlockNeocraft) {
            upDir = new Vec3i(-1, 0, 0);
            rightDir = new Vec3i(0, 0, -1);
         } else if (worldIn.func_180495_p(ref.func_177982_a(0, 0, 1)).func_177230_c() instanceof BlockNeocraft) {
            upDir = new Vec3i(0, 0, -1);
            rightDir = new Vec3i(1, 0, 0);
         } else if (worldIn.func_180495_p(ref.func_177982_a(0, 0, -1)).func_177230_c() instanceof BlockNeocraft) {
            upDir = new Vec3i(0, 0, 1);
            rightDir = new Vec3i(-1, 0, 0);
         }

         BlockPos linePos = ref.func_177982_a(rightDir.func_177958_n() * 1, 1, rightDir.func_177952_p() * 1);
         BlockPos lPos = ref.func_177982_a(rightDir.func_177958_n() * 3, 1, rightDir.func_177952_p() * 3);
         BlockPos tPos = ref.func_177982_a(rightDir.func_177958_n() * 5, 1, rightDir.func_177952_p() * 5);
         BlockPos zigPos = ref.func_177982_a(rightDir.func_177958_n() * 7, 1, rightDir.func_177952_p() * 7);
         BlockPos squarePos = ref.func_177982_a(rightDir.func_177958_n() * 9, 1, rightDir.func_177952_p() * 9);
         int lineCount = 0;
         int lCount = 0;
         int tCount = 0;
         int zigCount = 0;
         int squareCount = 0;

         for(BlockPos checkPos = new BlockPos(linePos); worldIn.func_180495_p(checkPos).func_177230_c() == BlockInit.neocraftGoalBlue; checkPos = checkPos.func_177982_a(0, 1, 0)) {
            ++lineCount;
         }

         for(BlockPos var53 = new BlockPos(lPos); worldIn.func_180495_p(var53).func_177230_c() == BlockInit.neocraftGoalOrange; var53 = var53.func_177982_a(0, 1, 0)) {
            ++lCount;
         }

         for(BlockPos var54 = new BlockPos(tPos); worldIn.func_180495_p(var54).func_177230_c() == BlockInit.neocraftGoalPink; var54 = var54.func_177982_a(0, 1, 0)) {
            ++tCount;
         }

         for(BlockPos var55 = new BlockPos(zigPos); worldIn.func_180495_p(var55).func_177230_c() == BlockInit.neocraftGoalGreen; var55 = var55.func_177982_a(0, 1, 0)) {
            ++zigCount;
         }

         for(BlockPos var56 = new BlockPos(squarePos); worldIn.func_180495_p(var56).func_177230_c() == BlockInit.neocraftGoalYellow; var56 = var56.func_177982_a(0, 1, 0)) {
            ++squareCount;
         }

         if (lineCount + squareCount + zigCount + lCount + tCount == 0) {
            playerIn.func_145747_a(new TextComponentString("No Goal Blocks Present. Cannot craft"));
            return true;
         }

         BlockPos var57;
         for(var57 = ref.func_177973_b(upDir); worldIn.func_180495_p(var57).func_177230_c() instanceof BlockNeocraft; var57 = var57.func_177973_b(upDir)) {
         }

         for(var57 = var57.func_177971_a(upDir); worldIn.func_180495_p(var57).func_177230_c() instanceof BlockNeocraft; var57 = var57.func_177973_b(rightDir)) {
         }

         var57 = var57.func_177971_a(rightDir);
         BlockPos startPos = var57;
         int blueCount = 0;
         int greenCount = 0;
         int orangeCount = 0;
         int pinkCount = 0;
         int yellowCount = 0;
         boolean notFound = false;

         label153:
         for(int i = 0; i < 12; ++i) {
            for(int j = 0; j < 12; ++j) {
               BlockPos countPos = startPos.func_177982_a(rightDir.func_177958_n() * i + upDir.func_177958_n() * j, 0, rightDir.func_177952_p() * i + upDir.func_177952_p() * j);
               Block block = worldIn.func_180495_p(countPos).func_177230_c();
               if (block == BlockInit.neocraftBlue) {
                  ++blueCount;
                  notFound = !this.findPiece(worldIn, countPos, "line");
               } else if (block == BlockInit.neocraftGreen) {
                  ++greenCount;
                  notFound = !this.findPiece(worldIn, countPos, "zig");
               } else if (block == BlockInit.neocraftPink) {
                  ++pinkCount;
                  notFound = !this.findPiece(worldIn, countPos, "t");
               } else if (block == BlockInit.neocraftYellow) {
                  ++yellowCount;
                  notFound = !this.findPiece(worldIn, countPos, "square");
               } else if (block == BlockInit.neocraftOrange) {
                  ++orangeCount;
                  notFound = !this.findPiece(worldIn, countPos, "l");
               }

               if (notFound) {
                  break label153;
               }
            }
         }

         if (blueCount / 4 < lineCount || pinkCount / 4 < tCount || greenCount / 4 < zigCount || yellowCount / 4 < squareCount || orangeCount / 4 < lCount) {
            notFound = true;
         }

         if (notFound) {
            playerIn.func_145747_a(new TextComponentString("You have failed to input the correct configuration."));
         } else {
            playerIn.func_145747_a(new TextComponentString("Craft Successful!"));
            playerIn.func_191521_c(new ItemStack(ItemInit.solarumVial, 1));
            worldIn.func_184133_a((EntityPlayer)null, pos, SoundInit.MACHINE_CRAFT, SoundCategory.MASTER, 1.0F, 1.0F);
            this.reset(upDir, rightDir, worldIn, ref);
         }
      }

      return true;
   }

   private void reset(Vec3i upDir, Vec3i rightDir, World worldIn, BlockPos ref) {
      int count = 0;

      for(int i = 0; i <= 5; ++i) {
         for(BlockPos clearPos = ref.func_177982_a(rightDir.func_177958_n() * (i * 2 + 1), 1, rightDir.func_177952_p() * (i * 2 + 1)); worldIn.func_180495_p(clearPos).func_177230_c() != BlockInit.neocraftGoalEmpty && count <= 9; clearPos = clearPos.func_177982_a(0, 1, 0)) {
            ++count;
            worldIn.func_175656_a(clearPos, BlockInit.neocraftGoalEmpty.func_176223_P());
         }

         count = 0;
      }

      BlockPos checkPos;
      for(checkPos = ref.func_177973_b(upDir); worldIn.func_180495_p(checkPos).func_177230_c() instanceof BlockNeocraft; checkPos = checkPos.func_177973_b(upDir)) {
      }

      for(checkPos = checkPos.func_177971_a(upDir); worldIn.func_180495_p(checkPos).func_177230_c() instanceof BlockNeocraft; checkPos = checkPos.func_177973_b(rightDir)) {
      }

      checkPos = checkPos.func_177971_a(rightDir);
      BlockPos startPos = checkPos;

      for(int i = 0; i < 12; ++i) {
         for(int j = 0; j < 12; ++j) {
            BlockPos countPos = startPos.func_177982_a(rightDir.func_177958_n() * i + upDir.func_177958_n() * j, 0, rightDir.func_177952_p() * i + upDir.func_177952_p() * j);
            Block block = worldIn.func_180495_p(countPos).func_177230_c();
            if (block instanceof BlockNeocraft) {
               worldIn.func_175656_a(countPos, BlockInit.neocraftUnpowered.func_176223_P());
            }
         }
      }

   }

   private boolean findPiece(World worldIn, BlockPos pos, String pieceName) {
      int[][][] orientations = (int[][][])null;
      Block block = null;
      switch (pieceName) {
         case "line":
            orientations = linePiece;
            block = BlockInit.neocraftBlue;
            break;
         case "l":
            orientations = lPiece;
            block = BlockInit.neocraftOrange;
            break;
         case "t":
            orientations = tPiece;
            block = BlockInit.neocraftPink;
            break;
         case "square":
            orientations = squarePiece;
            block = BlockInit.neocraftYellow;
            break;
         case "zig":
            orientations = zigPiece;
            block = BlockInit.neocraftGreen;
      }

      if (orientations != null && block != null) {
         for(int i = 0; i < orientations.length; ++i) {
            int[][] orientation = orientations[i];

            for(int n = 0; n < orientation[0].length; ++n) {
               int startX = orientation[0][n];
               int startZ = orientation[1][n];
               boolean orientationFits = true;

               for(int k = 0; k < orientation[0].length; ++k) {
                  int relX = orientation[0][k] - startX;
                  int relZ = orientation[1][k] - startZ;
                  BlockPos checkPos = pos.func_177982_a(relX, 0, relZ);
                  if (worldIn.func_180495_p(checkPos).func_177230_c() != block) {
                     orientationFits = false;
                  }
               }

               if (orientationFits) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }
}
