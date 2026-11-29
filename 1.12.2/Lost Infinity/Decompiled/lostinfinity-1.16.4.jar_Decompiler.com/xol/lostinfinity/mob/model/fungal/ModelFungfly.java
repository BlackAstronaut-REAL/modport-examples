package xol.lostinfinity.mob.model.fungal;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelFungfly extends ModelBase {
   private final ModelRenderer WingL;
   private final ModelRenderer Body;
   private final ModelRenderer WingR;

   public ModelFungfly() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.WingL = new ModelRenderer(this);
      this.WingL.func_78793_a(8.0F, 15.5F, -5.0F);
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 0, 31, 0.0F, -0.5F, -2.0F, 20, 1, 12, 0.0F, false));
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 7.0F, 0.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 0, -8.0F, 3.0F, -8.0F, 16, 14, 16, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 0, -2.0F, -3.0F, -2.0F, 4, 6, 4, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 44, -6.0F, -11.0F, -6.0F, 12, 8, 12, 0.0F, false));
      this.WingR = new ModelRenderer(this);
      this.WingR.func_78793_a(-8.0F, 15.5F, -5.0F);
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 0, 31, -20.0F, -0.5F, -2.0F, 20, 1, 12, 0.0F, true));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.WingL.func_78785_a(f5);
      this.Body.func_78785_a(f5);
      this.WingR.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.WingL.field_78808_h = MathHelper.func_76134_b(ageInTicks * 1.5F) * (float)Math.PI * 0.15F;
      this.WingR.field_78808_h = -this.WingL.field_78808_h;
   }
}
