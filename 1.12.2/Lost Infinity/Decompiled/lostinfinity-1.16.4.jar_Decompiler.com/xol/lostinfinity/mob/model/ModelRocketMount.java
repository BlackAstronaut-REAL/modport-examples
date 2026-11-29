package xol.lostinfinity.mob.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelRocketMount extends ModelBase {
   private final ModelRenderer Rocket;
   private final ModelRenderer fin_r1;
   private final ModelRenderer fin_r2;

   public ModelRocketMount() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Rocket = new ModelRenderer(this);
      this.Rocket.func_78793_a(0.0F, 19.0F, 1.0F);
      this.Rocket.field_78804_l.add(new ModelBox(this.Rocket, 0, 0, -5.0F, -5.0F, -10.0F, 10, 10, 20, 0.0F, false));
      this.Rocket.field_78804_l.add(new ModelBox(this.Rocket, 46, 5, 0.0F, -12.0F, 5.0F, 1, 7, 8, 0.0F, false));
      this.Rocket.field_78804_l.add(new ModelBox(this.Rocket, 42, 30, -5.0F, -5.0F, -9.0F, 10, 10, 1, 0.1F, false));
      this.Rocket.field_78804_l.add(new ModelBox(this.Rocket, 42, 41, -5.0F, -5.0F, -7.0F, 10, 10, 1, 0.1F, false));
      this.Rocket.field_78804_l.add(new ModelBox(this.Rocket, 42, 53, -5.0F, -5.0F, -5.0F, 10, 10, 1, 0.1F, false));
      this.Rocket.field_78804_l.add(new ModelBox(this.Rocket, 0, 0, -4.0F, -4.0F, -12.0F, 8, 8, 2, 0.0F, false));
      this.Rocket.field_78804_l.add(new ModelBox(this.Rocket, 0, 11, -3.0F, -3.0F, -14.0F, 6, 6, 2, 0.0F, false));
      this.Rocket.field_78804_l.add(new ModelBox(this.Rocket, 42, 0, -2.0F, -2.0F, -16.0F, 4, 4, 2, 0.0F, false));
      this.Rocket.field_78804_l.add(new ModelBox(this.Rocket, 55, 1, -1.0F, -1.0F, -18.0F, 2, 2, 2, 0.0F, false));
      this.Rocket.field_78804_l.add(new ModelBox(this.Rocket, 41, 7, -0.5F, -0.5F, -22.0F, 1, 1, 4, 0.0F, false));
      this.Rocket.field_78804_l.add(new ModelBox(this.Rocket, 0, 45, -5.0F, -5.0F, 14.0F, 10, 10, 4, 0.6F, false));
      this.Rocket.field_78804_l.add(new ModelBox(this.Rocket, 0, 31, -5.0F, -5.0F, 10.0F, 10, 10, 3, 0.5F, false));
      this.fin_r1 = new ModelRenderer(this);
      this.fin_r1.func_78793_a(0.5F, -8.0F, 8.5F);
      this.Rocket.func_78792_a(this.fin_r1);
      this.setRotationAngle(this.fin_r1, 0.0F, 0.0F, -2.3562F);
      this.fin_r1.field_78804_l.add(new ModelBox(this.fin_r1, 46, 5, -5.5F, -19.0F, -3.5F, 1, 7, 8, 0.0F, true));
      this.fin_r2 = new ModelRenderer(this);
      this.fin_r2.func_78793_a(-0.5F, -8.0F, 8.5F);
      this.Rocket.func_78792_a(this.fin_r2);
      this.setRotationAngle(this.fin_r2, 0.0F, 0.0F, 2.3562F);
      this.fin_r2.field_78804_l.add(new ModelBox(this.fin_r2, 46, 5, 4.5F, -19.0F, -3.5F, 1, 7, 8, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Rocket.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }
}
