package xol.lostinfinity.item.classify;

import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public interface ISwitchModels {
   default void setModelSwitch(final String overrideName, Item item, final int totalValues) {
      item.func_185043_a(new ResourceLocation("lostinfinity", overrideName), new IItemPropertyGetter() {
         public float func_185085_a(ItemStack stack, @Nullable World worldIn, @Nullable EntityLivingBase entityIn) {
            return ISwitchModels.this.getProperty(stack, entityIn, overrideName + "_data", totalValues - 1);
         }
      });
   }

   default float getProperty(ItemStack stack, @Nullable EntityLivingBase entityIn, String name, int divisor) {
      if (entityIn == null) {
         return 0.0F;
      } else if (!stack.func_190926_b() && stack.func_77973_b() instanceof ISwitchModels) {
         if (stack.func_77942_o()) {
            float initial_data = (float)stack.func_77978_p().func_74762_e(name) / (float)divisor;
            int temp = (int)((double)initial_data * (double)100.0F);
            float char_data = (float)((double)temp / (double)100.0F);
            return char_data;
         } else {
            return 0.0F;
         }
      } else {
         return 0.0F;
      }
   }
}
