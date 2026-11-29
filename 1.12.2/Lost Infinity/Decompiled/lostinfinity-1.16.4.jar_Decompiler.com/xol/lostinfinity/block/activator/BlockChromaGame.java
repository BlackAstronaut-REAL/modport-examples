package xol.lostinfinity.block.activator;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import xol.lostinfinity.block.basic.BlockBasic;
import xol.lostinfinity.block.tileentity.TileEntityChromaGame;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;

public class BlockChromaGame extends BlockBasic implements ITileEntityProvider {
   public BlockChromaGame(String name) {
      super(name);
   }

   private boolean validInput(ItemStack stack) {
      return stack.func_77973_b().equals(ItemInit.frostedLog);
   }

   public boolean func_180639_a(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      if (!playerIn.func_70093_af()) {
         if (this.validInput(playerIn.func_184586_b(hand))) {
            double closest = (double)99999.0F;
            double nextClosest = 99999.1;
            double radius = (double)10.0F;
            AxisAlignedBB checkBox = new AxisAlignedBB(pos.func_177963_a(-radius, -radius, -radius), pos.func_177963_a(radius, radius, radius));
            List<EntityPlayer> players = worldIn.func_72872_a(EntityPlayer.class, checkBox);
            EntityPlayer first = null;
            EntityPlayer second = null;

            for(EntityPlayer player : players) {
               double dist = player.func_174818_b(pos);
               if (player.func_174818_b(pos) < closest) {
                  first = player;
                  closest = dist;
               }
            }

            players.remove(first);

            for(EntityPlayer player : players) {
               double dist = player.func_174818_b(pos);
               if (player.func_174818_b(pos) < nextClosest) {
                  second = player;
                  nextClosest = dist;
               }
            }

            if (first != null && second != null) {
               if (!worldIn.field_72995_K) {
                  this.setPlayers(worldIn, pos, first, second);
                  this.reset(pos, worldIn, playerIn, hand, facing, hitX, hitY, hitZ);
               }

               playerIn.func_184586_b(hand).func_190918_g(1);
            }
         } else if (!worldIn.field_72995_K) {
            BlockPos ref = pos.func_177982_a(0, 0, 0);
            Vec3i dir = findTileDir(worldIn, ref);
            int xDir = dir.func_177958_n();
            int zDir = dir.func_177952_p();
            int dimension = 6;
            ref = ref.func_177971_a(dir);
            boolean flag = true;

            for(int i = 0; i < dimension; ++i) {
               for(int j = 0; j < dimension; ++j) {
                  BlockPos tile = ref.func_177982_a(xDir * i, 0, zDir * j);
                  if (!worldIn.func_180495_p(tile).equals(BlockInit.chromaTile.func_176203_a(3))) {
                     flag = false;
                     break;
                  }
               }
            }

            if (flag) {
               ItemStack mapstack = new ItemStack(ItemInit.resolveMap);
               mapstack.func_77982_d(new NBTTagCompound());
               mapstack.func_77978_p().func_74768_a("MapEntityType", worldIn.field_73012_v.nextInt(8));
               mapstack.func_77978_p().func_74768_a("MapEntityNum", 2 + worldIn.field_73012_v.nextInt(4));
               EntityItem geoloc = new EntityItem(worldIn, playerIn.field_70165_t, playerIn.field_70163_u, playerIn.field_70161_v, mapstack);
               geoloc.field_70159_w = (double)0.0F;
               geoloc.field_70181_x = (double)0.0F;
               geoloc.field_70179_y = (double)0.0F;
               worldIn.func_72838_d(geoloc);
               this.reset(pos, worldIn, playerIn, hand, facing, hitX, hitY, hitZ);
               this.setPlayers(worldIn, pos, (EntityPlayer)null, (EntityPlayer)null);
               worldIn.func_184133_a((EntityPlayer)null, pos, SoundInit.MACHINE_CRAFT, SoundCategory.MASTER, 1.0F, 1.0F);
            }
         }
      }

      return true;
   }

   private void setPlayers(World worldIn, BlockPos pos, EntityPlayer first, EntityPlayer second) {
      if (worldIn.func_175625_s(pos) != null && worldIn.func_175625_s(pos) instanceof TileEntityChromaGame) {
         TileEntityChromaGame tileentity = (TileEntityChromaGame)worldIn.func_175625_s(pos);
         tileentity.setPlayers(first, second);
      }

   }

   private EntityPlayer getRandomPlayer(World worldIn, BlockPos pos) {
      if (worldIn.func_175625_s(pos) != null && worldIn.func_175625_s(pos) instanceof TileEntityChromaGame) {
         TileEntityChromaGame tileentity = (TileEntityChromaGame)worldIn.func_175625_s(pos);
         boolean rand = worldIn.field_73012_v.nextBoolean();
         return rand ? tileentity.getFirst() : tileentity.getSecond();
      } else {
         return null;
      }
   }

   private void reset(BlockPos pos, World worldIn, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      BlockPos ref = pos.func_177982_a(0, 0, 0);
      Vec3i dir = findTileDir(worldIn, ref);
      int xDir = dir.func_177958_n();
      int zDir = dir.func_177952_p();
      int iterations = 40;
      int count = 0;
      ref = ref.func_177971_a(dir);

      for(BlockPos temp = ref; worldIn.func_180495_p(temp).func_177230_c().equals(BlockInit.chromaTile); temp = ref.func_177982_a(xDir * count, 0, 0)) {
         ++count;
      }

      ArrayList<BlockPos> tiles = new ArrayList();

      for(int i = 0; i < count; ++i) {
         for(int j = 0; j < count; ++j) {
            BlockPos tile = ref.func_177982_a(xDir * i, 0, zDir * j);
            if (worldIn.func_180495_p(tile).func_177230_c().equals(BlockInit.chromaTile)) {
               tiles.add(tile);
               worldIn.func_175656_a(tile, BlockInit.chromaTile.func_176203_a(3));
            }
         }
      }

      Random rand = new Random();

      for(int k = 0; k < iterations; ++k) {
         int index = rand.nextInt(tiles.size());
         IBlockState tileState = worldIn.func_180495_p((BlockPos)tiles.get(index));
         Block tileBlock = tileState.func_177230_c();
         if (tileBlock instanceof BlockChromaTile) {
            EntityPlayer presser = this.getRandomPlayer(worldIn, pos);
            if (presser != null) {
               ((BlockChromaTile)tileBlock).func_180639_a(worldIn, (BlockPos)tiles.get(index), tileState, presser, hand, facing, hitX, hitY, hitZ);
            }
         }
      }

   }

   private static Vec3i findTileDir(World worldIn, BlockPos pos) {
      ArrayList<Vec3i> dirs = new ArrayList();
      dirs.add(new Vec3i(1, 0, 1));
      dirs.add(new Vec3i(-1, 0, 1));
      dirs.add(new Vec3i(-1, 0, -1));
      dirs.add(new Vec3i(1, 0, -1));

      for(Vec3i dir : dirs) {
         if (worldIn.func_180495_p(pos.func_177971_a(dir)).func_177230_c().equals(BlockInit.chromaTile)) {
            return dir;
         }
      }

      return null;
   }

   public TileEntity func_149915_a(World worldIn, int meta) {
      return null;
   }

   public boolean func_149716_u() {
      return true;
   }

   public TileEntity createTileEntity(World world, IBlockState state) {
      return new TileEntityChromaGame();
   }
}
