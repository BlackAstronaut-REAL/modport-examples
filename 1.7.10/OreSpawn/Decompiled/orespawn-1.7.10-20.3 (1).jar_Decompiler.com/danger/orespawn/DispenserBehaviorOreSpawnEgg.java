package danger.orespawn;

import net.minecraft.block.BlockDispenser;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;

final class DispenserBehaviorOreSpawnEgg extends BehaviorDefaultDispenseItem {
   public ItemStack func_82487_b(IBlockSource par1IBlockSource, ItemStack par2ItemStack) {
      EnumFacing enumfacing = BlockDispenser.func_149937_b(par1IBlockSource.func_82620_h());
      double d0 = par1IBlockSource.func_82615_a() + (double)enumfacing.func_82601_c() * (double)2.0F;
      double d1 = (double)((float)par1IBlockSource.func_82622_e() + 0.2F);
      double d2 = par1IBlockSource.func_82616_c() + (double)enumfacing.func_82599_e() * (double)2.0F;
      Item it = par2ItemStack.func_77973_b();
      if (it instanceof ItemSpawnEgg) {
         ItemSpawnEgg ise = (ItemSpawnEgg)it;
         Entity entity = ItemSpawnEgg.spawn_something(ise.my_id, par1IBlockSource.func_82618_k(), (double)((int)d0), (double)((int)d1), (double)((int)d2));
         if (entity instanceof EntityLivingBase && par2ItemStack.func_82837_s()) {
            ((EntityLiving)entity).func_94058_c(par2ItemStack.func_82833_r());
         }
      }

      par2ItemStack.func_77979_a(1);
      return par2ItemStack;
   }
}
