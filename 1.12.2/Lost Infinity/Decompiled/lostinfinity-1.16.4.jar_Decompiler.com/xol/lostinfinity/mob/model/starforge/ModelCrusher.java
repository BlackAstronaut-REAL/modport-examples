package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelCrusher extends ModelBase {
   private final ModelRenderer body;
   private final ModelRenderer spiral;

   public ModelCrusher() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.body = new ModelRenderer(this);
      this.body.func_78793_a(0.0F, -2.0F, 0.0F);
      this.body.field_78804_l.add(new ModelBox(this.body, 0, 0, -8.0F, 23.0F, -8.0F, 16, 2, 16, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 44, 19, 2.0F, 25.0F, -7.0F, 5, 1, 5, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 44, 19, 2.0F, 25.0F, 2.0F, 5, 1, 5, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 44, 19, -7.0F, 25.0F, 2.0F, 5, 1, 5, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 0, 18, -7.0F, 21.0F, -7.0F, 14, 2, 14, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 0, 34, -3.0F, 7.0F, -3.0F, 6, 14, 6, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 0, 6, -2.0F, 3.0F, -2.0F, 4, 4, 4, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 44, 19, -7.0F, 25.0F, -7.0F, 5, 1, 5, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 64, 0, -8.0F, -15.0F, -8.0F, 16, 2, 16, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 108, 19, 2.0F, -16.0F, -7.0F, 5, 1, 5, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 108, 19, 2.0F, -16.0F, 2.0F, 5, 1, 5, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 64, 18, -7.0F, -13.0F, -7.0F, 14, 2, 14, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 108, 19, -7.0F, -16.0F, 2.0F, 5, 1, 5, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 64, 34, -3.0F, -11.0F, -3.0F, 6, 14, 6, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 108, 19, -7.0F, -16.0F, -7.0F, 5, 1, 5, 0.0F, false));
      this.spiral = new ModelRenderer(this);
      this.spiral.func_78793_a(0.0F, 12.0F, 0.0F);
      this.spiral.field_78804_l.add(new ModelBox(this.spiral, 26, 36, 5.0F, 1.0F, 5.0F, 2, 6, 2, 0.0F, false));
      this.spiral.field_78804_l.add(new ModelBox(this.spiral, 26, 46, -7.0F, -1.0F, 5.0F, 14, 2, 2, 0.0F, false));
      this.spiral.field_78804_l.add(new ModelBox(this.spiral, 26, 52, -7.0F, -5.0F, -7.0F, 14, 2, 2, 0.0F, false));
      this.spiral.field_78804_l.add(new ModelBox(this.spiral, 26, 52, -7.0F, -15.0F, 5.0F, 14, 2, 2, 0.0F, true));
      this.spiral.field_78804_l.add(new ModelBox(this.spiral, 26, 46, -7.0F, -19.0F, -7.0F, 14, 2, 2, 0.0F, false));
      this.spiral.field_78804_l.add(new ModelBox(this.spiral, 45, 46, 5.0F, -17.0F, -7.0F, 2, 2, 14, 0.0F, false));
      this.spiral.field_78804_l.add(new ModelBox(this.spiral, 45, 46, -7.0F, -3.0F, -7.0F, 2, 2, 14, 0.0F, false));
      this.spiral.field_78804_l.add(new ModelBox(this.spiral, 36, 36, -7.0F, -25.0F, -7.0F, 2, 6, 2, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.body.func_78785_a(f5);
      this.spiral.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.spiral.field_78796_g = ageInTicks * 0.1F;
   }
}
