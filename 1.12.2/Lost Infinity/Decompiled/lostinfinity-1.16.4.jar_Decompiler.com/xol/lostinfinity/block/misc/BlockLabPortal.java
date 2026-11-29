package xol.lostinfinity.block.misc;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xol.lostinfinity.block.basic.BlockBasicGlass;
import xol.lostinfinity.dimension.util.DimensionActivator;
import xol.lostinfinity.init.DimensionInit;

public class BlockLabPortal extends BlockBasicGlass {
   private int portalLocation = 0;

   public BlockLabPortal(String name, int portal) {
      super(name);
      this.portalLocation = portal;
      this.func_149715_a(1.0F);
   }

   public boolean func_180639_a(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      if (!worldIn.field_72995_K) {
         int bound = 1000;
         int roomRand_X = worldIn.field_73012_v.nextInt(bound) - bound / 2;
         int roomRand_Z = worldIn.field_73012_v.nextInt(bound) - bound / 2;
         double yPlace;
         if (roomRand_X == roomRand_Z) {
            yPlace = (double)16.0F;
         } else {
            yPlace = (double)25.0F;
         }

         if (this.portalLocation == 0) {
            DimensionActivator.transferEntityWithCoords(playerIn, DimensionInit.cartographerRealmMid, (double)(15 + 160 * roomRand_X), yPlace, (double)(15 + 160 * roomRand_Z));
         } else {
            DimensionActivator.transferEntityWithCoords(playerIn, DimensionInit.cartographerRealmBot, (double)(15 + 160 * roomRand_X), yPlace, (double)(15 + 160 * roomRand_Z));
         }
      }

      return true;
   }
}
