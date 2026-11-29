package xol.lostinfinity.common.events;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.fluids.BlockFluidBase;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xol.lostinfinity.block.basic.BlockBasicCrop;
import xol.lostinfinity.block.basic.ISpecialMurkMeta;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.DimensionInit;

public class EventsMurk {
   private Random rand = new Random();

   @SubscribeEvent
   public void ChunkLoad(ChunkEvent.Load event) {
      World world = event.getWorld();
      if (world != null && !world.field_72995_K && world.field_73011_w.func_186058_p() == DimensionInit.infiniteMurk) {
         Chunk chunk = event.getChunk();
         World overworld = world.func_73046_m().func_71218_a(0);
         Chunk overChunk = overworld.func_72964_e(chunk.field_76635_g, chunk.field_76647_h);

         for(int x = 0; x < 16; ++x) {
            for(int z = 0; z < 16; ++z) {
               for(int y = 0; y < 256; ++y) {
                  IBlockState state = overChunk.func_186032_a(x, y, z);
                  IBlockState placeState = getBlockToPlace(state, y);
                  chunk.func_177436_a(new BlockPos(x, y, z), placeState);
               }
            }
         }

         chunk.func_177427_f(true);
      }

   }

   public static IBlockState getBlockToPlace(IBlockState state, int height) {
      Block block = state.func_177230_c();
      String regName = block.getRegistryName().toString();
      Material material = state.func_185904_a();
      Random rand = new Random();
      if (!block.func_149686_d(state)) {
         if (block instanceof BlockStairs) {
            return material == Material.field_151575_d ? BlockInit.murkplankStairs.func_176203_a(block.func_176201_c(state)) : BlockInit.murkbrickStairs.func_176203_a(block.func_176201_c(state));
         } else if (block instanceof BlockSlab) {
            return material == Material.field_151575_d ? BlockInit.murkplankHalf.func_176203_a(block.func_176201_c(state)) : BlockInit.murkbrickHalf.func_176203_a(block.func_176201_c(state));
         } else if (regName.contains("glass") && material == Material.field_151592_s) {
            return BlockInit.murkglass.func_176223_P();
         } else if (!(block instanceof BlockFluidBase) && !(block instanceof BlockLiquid)) {
            if (block == BlockInit.moonFlower) {
               BlockBasicCrop flower = (BlockBasicCrop)block;
               if (flower.func_185526_g() == flower.getCropAge(state)) {
                  return BlockInit.voidFlower.func_176223_P();
               }
            }

            return Blocks.field_150350_a.func_176223_P();
         } else {
            return state;
         }
      } else if (block instanceof ISpecialMurkMeta) {
         int meta = ((ISpecialMurkMeta)block).getMurkMeta(state);
         return block.func_176203_a(meta);
      } else if (regName.contains("leaves") && material == Material.field_151584_j) {
         return BlockInit.leavesMurk.func_176223_P();
      } else if (regName.contains("log") && material == Material.field_151575_d) {
         return BlockInit.logsMurk.func_176223_P();
      } else if (regName.toString().contains("planks") && material == Material.field_151575_d) {
         return BlockInit.murkplanks.func_176223_P();
      } else if (regName.contains("ice") && material == Material.field_151588_w) {
         return BlockInit.murkice.func_176223_P();
      } else if (material == Material.field_151577_b) {
         return BlockInit.murksoil.func_176223_P();
      } else if (material == Material.field_151578_c) {
         return BlockInit.murkdirt.func_176223_P();
      } else if (regName.contains("brick")) {
         return BlockInit.murkbricks.func_176223_P();
      } else if (regName.contains("obsidian")) {
         return BlockInit.igneousMurkstone.func_176223_P();
      } else if (regName.contains("bedrock")) {
         return height < 15 && rand.nextInt(20) == 0 ? BlockInit.multiversiteMurk.func_176223_P() : BlockInit.murkcore.func_176223_P();
      } else if (height < 25 && rand.nextInt(100) == 0) {
         return BlockInit.darksteelOre.func_176223_P();
      } else {
         return height < 65 && rand.nextInt(150) == 0 ? BlockInit.atomiteOre.func_176203_a(0) : BlockInit.murkstone.func_176223_P();
      }
   }
}
