package xol.lostinfinity.block.basic;

import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemBlock;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.TabsInit;

public class BlockBasicPillar extends BlockRotatedPillar {
   public BlockBasicPillar(String name) {
      this(name, Material.field_151576_e);
   }

   public BlockBasicPillar(String name, Material material) {
      this(name, material, TabsInit.TAB_BLOCKS);
   }

   public BlockBasicPillar(String name, Material material, CreativeTabs tab) {
      super(material);
      this.func_149663_c(name);
      this.setRegistryName(name);
      this.func_149711_c(60.0F);
      this.func_149752_b(60.0F);
      this.func_149647_a(tab);
      this.func_149672_a(SoundType.field_185851_d);
      BlockInit.BLOCKS.add(this);
      ItemInit.ITEMS.add((new ItemBlock(this)).setRegistryName(this.getRegistryName()));
   }
}
