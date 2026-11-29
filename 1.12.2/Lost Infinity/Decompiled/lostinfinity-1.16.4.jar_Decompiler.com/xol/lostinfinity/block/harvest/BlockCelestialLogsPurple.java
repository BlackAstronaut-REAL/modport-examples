package xol.lostinfinity.block.harvest;

import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xol.lostinfinity.block.basic.BlockBasic;
import xol.lostinfinity.block.basic.ISpecialHarvest;
import xol.lostinfinity.init.ItemInit;

public class BlockCelestialLogsPurple extends BlockBasic implements ISpecialHarvest {
   public BlockCelestialLogsPurple(String name) {
      super(name, Material.field_151575_d);
      this.func_149711_c(2.0F);
   }

   public void failedHarvest(World world, BlockPos pos, EntityPlayer harvester) {
   }

   public Item getHarvestResult(World world, BlockPos pos) {
      return world.field_73012_v.nextInt(10) == 0 ? ItemInit.moonflowerSeeds : ItemInit.inverseMagnecronite;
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
