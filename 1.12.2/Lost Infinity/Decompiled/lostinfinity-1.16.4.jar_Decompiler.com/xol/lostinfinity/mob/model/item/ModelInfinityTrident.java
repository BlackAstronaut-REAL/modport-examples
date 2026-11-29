package xol.lostinfinity.mob.model.item;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelInfinityTrident extends ModelBase {
   private final ModelRenderer Trident;

   public ModelInfinityTrident() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Trident = new ModelRenderer(this);
      this.Trident.func_78793_a(0.0F, 23.0F, 5.0F);
      this.Trident.field_78804_l.add(new ModelBox(this.Trident, 0, 0, -2.0F, -2.0F, -14.0F, 4, 4, 28, -1.0F, false));
      this.Trident.field_78804_l.add(new ModelBox(this.Trident, 0, 43, -2.0F, -2.0F, 9.0F, 4, 4, 4, -0.75F, false));
      this.Trident.field_78804_l.add(new ModelBox(this.Trident, 16, 43, -2.0F, -2.0F, 5.0F, 4, 4, 4, -0.75F, false));
      this.Trident.field_78804_l.add(new ModelBox(this.Trident, 32, 43, -2.0F, -2.0F, 1.0F, 4, 4, 4, -0.75F, false));
      this.Trident.field_78804_l.add(new ModelBox(this.Trident, 48, 43, -2.0F, -2.0F, -3.0F, 4, 4, 4, -0.75F, false));
      this.Trident.field_78804_l.add(new ModelBox(this.Trident, 0, 0, -7.0F, -2.0F, 14.0F, 4, 4, 8, -1.0F, false));
      this.Trident.field_78804_l.add(new ModelBox(this.Trident, 36, 0, -2.0F, -2.0F, 14.0F, 4, 4, 10, -1.0F, false));
      this.Trident.field_78804_l.add(new ModelBox(this.Trident, 0, 0, 3.0F, -2.0F, 14.0F, 4, 4, 8, -1.0F, false));
      this.Trident.field_78804_l.add(new ModelBox(this.Trident, 0, 13, -6.0F, -1.0F, 20.0F, 2, 2, 4, -0.5F, false));
      this.Trident.field_78804_l.add(new ModelBox(this.Trident, 0, 13, -1.0F, -1.0F, 22.0F, 2, 2, 4, -0.5F, false));
      this.Trident.field_78804_l.add(new ModelBox(this.Trident, 0, 13, 4.0F, -1.0F, 20.0F, 2, 2, 4, -0.5F, false));
      this.Trident.field_78804_l.add(new ModelBox(this.Trident, 0, 33, -8.0F, -2.5F, 12.0F, 16, 5, 4, -1.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Trident.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }
}
