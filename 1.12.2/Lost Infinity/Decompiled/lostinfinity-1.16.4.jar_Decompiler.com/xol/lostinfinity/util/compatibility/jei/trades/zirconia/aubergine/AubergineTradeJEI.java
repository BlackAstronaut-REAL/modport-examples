package xol.lostinfinity.util.compatibility.jei.trades.zirconia.aubergine;

import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Table;
import java.util.Map;
import net.minecraft.item.ItemStack;
import xol.lostinfinity.init.ItemInit;

public class AubergineTradeJEI {
   private static final AubergineTradeJEI INSTANCE = new AubergineTradeJEI();
   private final Table<ItemStack, ItemStack, ItemStack> zirconiaTradeList = HashBasedTable.create();

   public AubergineTradeJEI() {
      ItemStack celestialDiamond10 = new ItemStack(ItemInit.celestialDiamond);
      celestialDiamond10.func_190920_e(10);
      this.addAubergineTradeRecipe(celestialDiamond10, ItemStack.field_190927_a, new ItemStack(ItemInit.contenderPass));
      ItemStack celestialDiamond15 = new ItemStack(ItemInit.celestialDiamond);
      celestialDiamond15.func_190920_e(15);
      this.addAubergineTradeRecipe(celestialDiamond15, ItemStack.field_190927_a, new ItemStack(ItemInit.mysteryBox));
      ItemStack zirconia20 = new ItemStack(ItemInit.zirconiaAubergine);
      zirconia20.func_190920_e(20);
      this.addAubergineTradeRecipe(zirconia20, ItemStack.field_190927_a, new ItemStack(ItemInit.dangerousAccelerant));
      ItemStack zirconia50 = new ItemStack(ItemInit.zirconiaAubergine);
      zirconia50.func_190920_e(50);
      this.addAubergineTradeRecipe(zirconia50, zirconia50, new ItemStack(ItemInit.energySplitter));
   }

   public static AubergineTradeJEI getInstance() {
      return INSTANCE;
   }

   public void addAubergineTradeRecipe(ItemStack input1, ItemStack input2, ItemStack result) {
      if (this.getAubergineTradeResult(input1, input2) == ItemStack.field_190927_a) {
         this.zirconiaTradeList.put(input1, input2, result);
      }
   }

   public ItemStack getAubergineTradeResult(ItemStack input1, ItemStack input2) {
      for(Map.Entry<ItemStack, Map<ItemStack, ItemStack>> entry : this.zirconiaTradeList.columnMap().entrySet()) {
         if (this.compareItemStacks(input1, (ItemStack)entry.getKey())) {
            for(Map.Entry<ItemStack, ItemStack> ent : ((Map)entry.getValue()).entrySet()) {
               if (this.compareItemStacks(input2, (ItemStack)ent.getKey())) {
                  return (ItemStack)ent.getValue();
               }
            }
         }
      }

      return ItemStack.field_190927_a;
   }

   private boolean compareItemStacks(ItemStack stack1, ItemStack stack2) {
      return stack1.func_77973_b() == stack2.func_77973_b() && stack1.func_77960_j() == stack2.func_77960_j();
   }

   public Table<ItemStack, ItemStack, ItemStack> getZirconiaTradeList() {
      return this.zirconiaTradeList;
   }
}
