package xol.lostinfinity.mob.model.item;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelAvengerHammer extends ModelBase {
   private final ModelRenderer Hammer;

   public ModelAvengerHammer() {
      this.field_78090_t = 128;
      this.field_78089_u = 128;
      this.Hammer = new ModelRenderer(this);
      this.Hammer.func_78793_a(0.0F, 17.5F, 0.0F);
      this.setRotationAngle(this.Hammer, 0.0F, 0.0F, 1.5708F);
      this.Hammer.field_78804_l.add(new ModelBox(this.Hammer, 0, 0, -2.0F, -1.5F, -2.0F, 4, 19, 4, 0.0F, false));
      this.Hammer.field_78804_l.add(new ModelBox(this.Hammer, 75, 63, -3.0F, -1.5F, -5.0F, 6, 2, 10, 0.0F, false));
      this.Hammer.field_78804_l.add(new ModelBox(this.Hammer, 58, 59, -3.0F, 9.5F, -2.0F, 1, 4, 4, 0.0F, false));
      this.Hammer.field_78804_l.add(new ModelBox(this.Hammer, 58, 59, 2.0F, 9.5F, -2.0F, 1, 4, 4, 0.0F, false));
      this.Hammer.field_78804_l.add(new ModelBox(this.Hammer, 53, 69, -2.5F, 1.5F, -2.5F, 5, 1, 5, 0.0F, false));
      this.Hammer.field_78804_l.add(new ModelBox(this.Hammer, 53, 69, -2.5F, 3.5F, -2.5F, 5, 1, 5, 0.0F, false));
      this.Hammer.field_78804_l.add(new ModelBox(this.Hammer, 45, 7, -10.5F, -17.0F, -15.5F, 9, 19, 31, -4.0F, false));
      this.Hammer.field_78804_l.add(new ModelBox(this.Hammer, 45, 7, 1.5F, -17.0F, -15.5F, 9, 19, 31, -4.0F, false));
      this.Hammer.field_78804_l.add(new ModelBox(this.Hammer, 0, 0, -6.0F, -13.5F, -12.0F, 12, 12, 24, 0.0F, false));
      this.Hammer.field_78804_l.add(new ModelBox(this.Hammer, 0, 37, 4.0F, -14.0F, -12.5F, 1, 13, 25, 0.0F, false));
      this.Hammer.field_78804_l.add(new ModelBox(this.Hammer, 0, 37, -5.0F, -14.0F, -12.5F, 1, 13, 25, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Hammer.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }
}
