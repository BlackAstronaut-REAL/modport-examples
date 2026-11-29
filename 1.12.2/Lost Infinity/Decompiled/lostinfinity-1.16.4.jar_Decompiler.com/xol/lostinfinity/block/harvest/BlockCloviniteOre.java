package xol.lostinfinity.block.harvest;

import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xol.lostinfinity.block.basic.BlockBasicPillar;
import xol.lostinfinity.block.basic.ISpecialHarvest;
import xol.lostinfinity.init.ItemInit;

public class BlockCloviniteOre extends BlockBasicPillar implements ISpecialHarvest {
   public BlockCloviniteOre(String name) {
      super(name, Material.field_151575_d);
      this.func_149715_a(1.0F);
   }

   public void failedHarvest(World world, BlockPos pos, EntityPlayer harvester) {
   }

   public Item getHarvestResult(World world, BlockPos pos) {
      return ItemInit.clovinite;
   }

   public Item getToolNeeded() {
      return ItemInit.forgefireAxe;
   }

   public void worldHarvestEffect(World world, BlockPos pos, EntityPlayer harvester) {
   }

   public boolean isHarvestable(World world, BlockPos pos, EntityPlayer harvester) {
      return true;
   }
}
