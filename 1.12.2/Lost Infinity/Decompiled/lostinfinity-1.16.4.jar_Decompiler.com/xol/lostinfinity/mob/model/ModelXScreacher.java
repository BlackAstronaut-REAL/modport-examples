package xol.lostinfinity.mob.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelXScreacher extends ModelBase {
   private final ModelRenderer mouth;
   private final ModelRenderer body;
   private final ModelRenderer eyesocket1;
   private final ModelRenderer eye1;
   private final ModelRenderer eye2;
   private final ModelRenderer eyesocket2;
   private final ModelRenderer eyesocket3;
   private final ModelRenderer eyesocket4;
   private final ModelRenderer eye3;
   private final ModelRenderer eye4;
   private final ModelRenderer wingl1;
   private final ModelRenderer wingl2;
   private final ModelRenderer wingl3;
   private final ModelRenderer wingr3;
   private final ModelRenderer wingr2;
   private final ModelRenderer wingr1;
   private final ModelRenderer body3;
   private final ModelRenderer body2;

   public ModelXScreacher() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.mouth = new ModelRenderer(this);
      this.mouth.func_78793_a(0.0F, 12.0F, -3.0F);
      this.mouth.field_78804_l.add(new ModelBox(this.mouth, 0, 32, -5.0F, -5.0F, -3.0F, 10, 10, 3, 0.0F, false));
      this.body = new ModelRenderer(this);
      this.body.func_78793_a(0.0F, 12.0F, -3.0F);
      this.body.field_78804_l.add(new ModelBox(this.body, 0, 0, -5.0F, -5.0F, 0.0F, 10, 10, 20, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 20, 52, -5.0F, -6.0F, 4.0F, 10, 1, 11, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 28, 45, -4.0F, -6.0F, 0.0F, 3, 1, 4, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 28, 45, 1.0F, -6.0F, 0.0F, 3, 1, 4, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 10, 1, -6.0F, -6.0F, 5.0F, 1, 2, 1, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 10, 1, -6.0F, -6.0F, 13.0F, 1, 2, 1, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 10, 1, 5.0F, -6.0F, 13.0F, 1, 2, 1, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 10, 1, 5.0F, -6.0F, 5.0F, 1, 2, 1, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 41, 14, 6.0F, -5.0F, 2.0F, 1, 1, 4, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 0, 15, 5.0F, -5.0F, 1.0F, 4, 3, 1, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 0, 15, -9.0F, -5.0F, 1.0F, 4, 3, 1, 0.0F, true));
      this.body.field_78804_l.add(new ModelBox(this.body, 0, 15, 5.0F, 2.0F, 1.0F, 4, 3, 1, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 0, 15, -9.0F, 2.0F, 1.0F, 4, 3, 1, 0.0F, true));
      this.body.field_78804_l.add(new ModelBox(this.body, 41, 14, -7.0F, -5.0F, 2.0F, 1, 1, 4, 0.0F, true));
      this.body.field_78804_l.add(new ModelBox(this.body, 28, 32, -5.0F, -16.0F, 14.0F, 10, 10, 1, 0.0F, false));
      this.eyesocket1 = new ModelRenderer(this);
      this.eyesocket1.func_78793_a(-6.5F, 11.0F, -3.0F);
      this.eyesocket1.field_78804_l.add(new ModelBox(this.eyesocket1, 0, 7, -2.0F, -3.5F, 0.5F, 4, 4, 2, 0.0F, false));
      this.eye1 = new ModelRenderer(this);
      this.eye1.func_78793_a(6.5F, 11.0F, -3.0F);
      this.eye1.field_78804_l.add(new ModelBox(this.eye1, 0, 0, -1.5F, -3.0F, 0.0F, 3, 3, 1, 0.0F, false));
      this.eye2 = new ModelRenderer(this);
      this.eye2.func_78793_a(-6.5F, 11.0F, -3.0F);
      this.eye2.field_78804_l.add(new ModelBox(this.eye2, 0, 0, -1.5F, -3.0F, 0.0F, 3, 3, 1, 0.0F, false));
      this.eyesocket2 = new ModelRenderer(this);
      this.eyesocket2.func_78793_a(6.5F, 11.0F, -3.0F);
      this.eyesocket2.field_78804_l.add(new ModelBox(this.eyesocket2, 0, 7, -2.0F, -3.5F, 0.5F, 4, 4, 2, 0.0F, true));
      this.eyesocket3 = new ModelRenderer(this);
      this.eyesocket3.func_78793_a(6.5F, 16.0F, -3.0F);
      this.eyesocket3.field_78804_l.add(new ModelBox(this.eyesocket3, 0, 7, -2.0F, -3.5F, 0.5F, 4, 4, 2, 0.0F, true));
      this.eyesocket4 = new ModelRenderer(this);
      this.eyesocket4.func_78793_a(-6.5F, 16.0F, -3.0F);
      this.eyesocket4.field_78804_l.add(new ModelBox(this.eyesocket4, 0, 7, -2.0F, -3.5F, 0.5F, 4, 4, 2, 0.0F, false));
      this.eye3 = new ModelRenderer(this);
      this.eye3.func_78793_a(-6.5F, 16.0F, -3.0F);
      this.eye3.field_78804_l.add(new ModelBox(this.eye3, 0, 0, -1.5F, -3.0F, 0.0F, 3, 3, 1, 0.0F, false));
      this.eye4 = new ModelRenderer(this);
      this.eye4.func_78793_a(6.5F, 16.0F, -3.0F);
      this.eye4.field_78804_l.add(new ModelBox(this.eye4, 0, 0, -1.5F, -3.0F, 0.0F, 3, 3, 1, 0.0F, false));
      this.wingl1 = new ModelRenderer(this);
      this.wingl1.func_78793_a(4.5F, 15.0F, 5.0F);
      this.wingl1.field_78804_l.add(new ModelBox(this.wingl1, 51, 0, 0.0F, 0.0F, -5.0F, 12, 1, 16, 0.0F, false));
      this.wingl2 = new ModelRenderer(this);
      this.wingl2.func_78793_a(4.5F, 12.0F, 5.0F);
      this.wingl2.field_78804_l.add(new ModelBox(this.wingl2, 51, 20, 0.0F, 0.0F, -5.0F, 9, 1, 16, 0.0F, false));
      this.wingl3 = new ModelRenderer(this);
      this.wingl3.func_78793_a(4.5F, 9.0F, 5.0F);
      this.wingl3.field_78804_l.add(new ModelBox(this.wingl3, 52, 39, 0.0F, 0.0F, -5.0F, 6, 1, 16, 0.0F, false));
      this.wingr3 = new ModelRenderer(this);
      this.wingr3.func_78793_a(-4.5F, 9.0F, 5.0F);
      this.wingr3.field_78804_l.add(new ModelBox(this.wingr3, 52, 39, -6.0F, 0.0F, -5.0F, 6, 1, 16, 0.0F, true));
      this.wingr2 = new ModelRenderer(this);
      this.wingr2.func_78793_a(-4.5F, 12.0F, 5.0F);
      this.wingr2.field_78804_l.add(new ModelBox(this.wingr2, 51, 20, -9.0F, 0.0F, -5.0F, 9, 1, 16, 0.0F, true));
      this.wingr1 = new ModelRenderer(this);
      this.wingr1.func_78793_a(-4.5F, 15.0F, 5.0F);
      this.wingr1.field_78804_l.add(new ModelBox(this.wingr1, 51, 0, -12.0F, 0.0F, -5.0F, 12, 1, 16, 0.0F, true));
      this.body3 = new ModelRenderer(this);
      this.body3.func_78793_a(0.0F, 12.0F, -3.0F);
      this.body3.field_78804_l.add(new ModelBox(this.body3, 45, 1, -3.0F, -3.0F, 26.0F, 6, 8, 4, 0.0F, false));
      this.body2 = new ModelRenderer(this);
      this.body2.func_78793_a(0.0F, 12.0F, -3.0F);
      this.body2.field_78804_l.add(new ModelBox(this.body2, 0, 46, -4.0F, -4.0F, 20.0F, 8, 9, 6, 0.0F, false));
      this.body2.field_78804_l.add(new ModelBox(this.body2, 0, 46, 2.0F, -8.0F, 22.0F, 1, 4, 1, 0.0F, false));
      this.body2.field_78804_l.add(new ModelBox(this.body2, 45, 41, 2.0F, -9.0F, 15.0F, 1, 1, 8, 0.0F, false));
      this.body2.field_78804_l.add(new ModelBox(this.body2, 45, 41, -3.0F, -9.0F, 15.0F, 1, 1, 8, 0.0F, false));
      this.body2.field_78804_l.add(new ModelBox(this.body2, 107, 20, -6.0F, -5.0F, 14.0F, 1, 1, 6, 0.0F, false));
      this.body2.field_78804_l.add(new ModelBox(this.body2, 103, 35, -7.0F, -6.0F, 20.0F, 3, 3, 1, 0.0F, false));
      this.body2.field_78804_l.add(new ModelBox(this.body2, 103, 35, 4.0F, -6.0F, 20.0F, 3, 3, 1, 0.0F, false));
      this.body2.field_78804_l.add(new ModelBox(this.body2, 107, 20, 5.0F, -5.0F, 14.0F, 1, 1, 6, 0.0F, false));
      this.body2.field_78804_l.add(new ModelBox(this.body2, 0, 46, -3.0F, -8.0F, 22.0F, 1, 4, 1, 0.0F, false));
      this.body2.field_78804_l.add(new ModelBox(this.body2, 0, 46, -3.0F, -11.0F, 15.0F, 1, 4, 1, 0.1F, false));
      this.body2.field_78804_l.add(new ModelBox(this.body2, 0, 46, 2.0F, -11.0F, 15.0F, 1, 4, 1, 0.1F, false));
      this.body2.field_78804_l.add(new ModelBox(this.body2, 92, 3, -4.0F, -4.0F, 21.0F, 8, 9, 3, 0.2F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.mouth.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.eyesocket1.func_78785_a(f5);
      this.eye1.func_78785_a(f5);
      this.eye2.func_78785_a(f5);
      this.eyesocket2.func_78785_a(f5);
      this.eyesocket3.func_78785_a(f5);
      this.eyesocket4.func_78785_a(f5);
      this.eye3.func_78785_a(f5);
      this.eye4.func_78785_a(f5);
      this.wingl1.func_78785_a(f5);
      this.wingl2.func_78785_a(f5);
      this.wingl3.func_78785_a(f5);
      this.wingr3.func_78785_a(f5);
      this.wingr2.func_78785_a(f5);
      this.wingr1.func_78785_a(f5);
      this.body3.func_78785_a(f5);
      this.body2.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.wingl1.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.15F;
      this.wingr1.field_78808_h = -this.wingl1.field_78808_h;
      this.wingl2.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.15F;
      this.wingr2.field_78808_h = -this.wingl1.field_78808_h;
      this.wingl3.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.15F;
      this.wingr3.field_78808_h = -this.wingl1.field_78808_h;
   }
}
