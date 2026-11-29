package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDoublejaw extends ModelBase {
   private final ModelRenderer bottom;
   private final ModelRenderer MouthR;
   private final ModelRenderer MouthL;
   private final ModelRenderer LeafR;
   private final ModelRenderer LeafL;
   private final ModelRenderer Body;
   private final ModelRenderer top;
   private final ModelRenderer MouthR2;
   private final ModelRenderer MouthL2;
   private final ModelRenderer LeafR2;
   private final ModelRenderer LeafL2;
   private final ModelRenderer Body2;

   public ModelDoublejaw() {
      this.field_78090_t = 128;
      this.field_78089_u = 128;
      this.bottom = new ModelRenderer(this);
      this.bottom.func_78793_a(0.0F, -18.0F, 0.0F);
      this.MouthR = new ModelRenderer(this);
      this.MouthR.func_78793_a(-6.0F, 28.0F, 0.0F);
      this.bottom.func_78792_a(this.MouthR);
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 4, 33, -6.0F, -1.0F, -12.0F, 2, 14, 24, -0.1F, true));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 0, 40, -5.0F, -1.0F, -12.0F, 11, 14, 2, -0.15F, true));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 61, 36, -5.0F, 11.0F, -10.5F, 8, 2, 21, -0.2F, true));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 99, 52, -5.0F, 8.0F, -9.5F, 11, 2, 2, 0.0F, true));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 99, 52, -5.0F, 8.0F, -5.5F, 11, 2, 2, 0.0F, true));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 99, 52, -5.0F, 8.0F, 7.5F, 11, 2, 2, 0.0F, true));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 99, 52, -5.0F, 8.0F, 3.5F, 11, 2, 2, 0.0F, true));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 99, 52, -5.0F, 8.0F, 0.5F, 11, 2, 2, 0.0F, true));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 99, 52, -5.0F, 8.0F, -2.5F, 11, 2, 2, 0.0F, true));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 38, 40, -5.0F, -1.0F, 10.0F, 11, 14, 2, -0.15F, true));
      this.MouthL = new ModelRenderer(this);
      this.MouthL.func_78793_a(6.0F, 28.0F, 0.0F);
      this.bottom.func_78792_a(this.MouthL);
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 4, 33, 4.0F, -1.0F, -12.0F, 2, 14, 24, -0.1F, false));
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 0, 40, -6.0F, -1.0F, -12.0F, 11, 14, 2, -0.15F, false));
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 61, 36, -3.0F, 11.0F, -10.5F, 8, 2, 21, -0.2F, false));
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 99, 52, -6.0F, 8.0F, -9.5F, 11, 2, 2, 0.0F, false));
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 99, 52, -6.0F, 8.0F, -5.5F, 11, 2, 2, 0.0F, false));
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 99, 52, -6.0F, 8.0F, 7.5F, 11, 2, 2, 0.0F, false));
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 99, 52, -6.0F, 8.0F, 3.5F, 11, 2, 2, 0.0F, false));
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 99, 52, -6.0F, 8.0F, 0.5F, 11, 2, 2, 0.0F, false));
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 99, 52, -6.0F, 8.0F, -2.5F, 11, 2, 2, 0.0F, false));
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 38, 40, -6.0F, -1.0F, 10.0F, 11, 14, 2, -0.15F, false));
      this.LeafR = new ModelRenderer(this);
      this.LeafR.func_78793_a(-1.0F, 8.5F, 0.0F);
      this.bottom.func_78792_a(this.LeafR);
      this.LeafL = new ModelRenderer(this);
      this.LeafL.func_78793_a(1.0F, 8.5F, 0.0F);
      this.bottom.func_78792_a(this.LeafL);
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 19.0F, 0.0F);
      this.bottom.func_78792_a(this.Body);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 0, -12.0F, 4.0F, -12.0F, 24, 8, 24, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 48, 61, -10.0F, 0.0F, -10.0F, 20, 4, 20, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 72, -8.0F, -8.0F, -8.0F, 16, 8, 16, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 100, 29, -3.0F, -19.0F, -3.0F, 6, 11, 6, 0.0F, false));
      this.top = new ModelRenderer(this);
      this.top.func_78793_a(0.0F, -18.0F, 0.0F);
      this.setRotationAngle(this.top, 0.0F, 0.0F, -3.1416F);
      this.MouthR2 = new ModelRenderer(this);
      this.MouthR2.func_78793_a(-6.0F, 28.0F, 0.0F);
      this.top.func_78792_a(this.MouthR2);
      this.MouthR2.field_78804_l.add(new ModelBox(this.MouthR2, 4, 33, -6.0F, -1.0F, -12.0F, 2, 14, 24, -0.1F, true));
      this.MouthR2.field_78804_l.add(new ModelBox(this.MouthR2, 0, 40, -5.0F, -1.0F, -12.0F, 11, 14, 2, -0.15F, true));
      this.MouthR2.field_78804_l.add(new ModelBox(this.MouthR2, 61, 36, -5.0F, 11.0F, -10.5F, 8, 2, 21, -0.2F, true));
      this.MouthR2.field_78804_l.add(new ModelBox(this.MouthR2, 99, 52, -5.0F, 8.0F, -9.5F, 11, 2, 2, 0.0F, true));
      this.MouthR2.field_78804_l.add(new ModelBox(this.MouthR2, 99, 52, -5.0F, 8.0F, -5.5F, 11, 2, 2, 0.0F, true));
      this.MouthR2.field_78804_l.add(new ModelBox(this.MouthR2, 99, 52, -5.0F, 8.0F, 7.5F, 11, 2, 2, 0.0F, true));
      this.MouthR2.field_78804_l.add(new ModelBox(this.MouthR2, 99, 52, -5.0F, 8.0F, 3.5F, 11, 2, 2, 0.0F, true));
      this.MouthR2.field_78804_l.add(new ModelBox(this.MouthR2, 99, 52, -5.0F, 8.0F, 0.5F, 11, 2, 2, 0.0F, true));
      this.MouthR2.field_78804_l.add(new ModelBox(this.MouthR2, 99, 52, -5.0F, 8.0F, -2.5F, 11, 2, 2, 0.0F, true));
      this.MouthR2.field_78804_l.add(new ModelBox(this.MouthR2, 38, 40, -5.0F, -1.0F, 10.0F, 11, 14, 2, -0.15F, true));
      this.MouthL2 = new ModelRenderer(this);
      this.MouthL2.func_78793_a(6.0F, 28.0F, 0.0F);
      this.top.func_78792_a(this.MouthL2);
      this.MouthL2.field_78804_l.add(new ModelBox(this.MouthL2, 4, 33, 4.0F, -1.0F, -12.0F, 2, 14, 24, -0.1F, false));
      this.MouthL2.field_78804_l.add(new ModelBox(this.MouthL2, 0, 40, -6.0F, -1.0F, -12.0F, 11, 14, 2, -0.15F, false));
      this.MouthL2.field_78804_l.add(new ModelBox(this.MouthL2, 61, 36, -3.0F, 11.0F, -10.5F, 8, 2, 21, -0.2F, false));
      this.MouthL2.field_78804_l.add(new ModelBox(this.MouthL2, 99, 52, -6.0F, 8.0F, -9.5F, 11, 2, 2, 0.0F, false));
      this.MouthL2.field_78804_l.add(new ModelBox(this.MouthL2, 99, 52, -6.0F, 8.0F, -5.5F, 11, 2, 2, 0.0F, false));
      this.MouthL2.field_78804_l.add(new ModelBox(this.MouthL2, 99, 52, -6.0F, 8.0F, 7.5F, 11, 2, 2, 0.0F, false));
      this.MouthL2.field_78804_l.add(new ModelBox(this.MouthL2, 99, 52, -6.0F, 8.0F, 3.5F, 11, 2, 2, 0.0F, false));
      this.MouthL2.field_78804_l.add(new ModelBox(this.MouthL2, 99, 52, -6.0F, 8.0F, 0.5F, 11, 2, 2, 0.0F, false));
      this.MouthL2.field_78804_l.add(new ModelBox(this.MouthL2, 99, 52, -6.0F, 8.0F, -2.5F, 11, 2, 2, 0.0F, false));
      this.MouthL2.field_78804_l.add(new ModelBox(this.MouthL2, 38, 40, -6.0F, -1.0F, 10.0F, 11, 14, 2, -0.15F, false));
      this.LeafR2 = new ModelRenderer(this);
      this.LeafR2.func_78793_a(-1.0F, 8.5F, 0.0F);
      this.top.func_78792_a(this.LeafR2);
      this.LeafL2 = new ModelRenderer(this);
      this.LeafL2.func_78793_a(1.0F, 8.5F, 0.0F);
      this.top.func_78792_a(this.LeafL2);
      this.Body2 = new ModelRenderer(this);
      this.Body2.func_78793_a(0.0F, 19.0F, 0.0F);
      this.top.func_78792_a(this.Body2);
      this.Body2.field_78804_l.add(new ModelBox(this.Body2, 0, 0, -12.0F, 4.0F, -12.0F, 24, 8, 24, 0.0F, false));
      this.Body2.field_78804_l.add(new ModelBox(this.Body2, 48, 61, -10.0F, 0.0F, -10.0F, 20, 4, 20, 0.0F, false));
      this.Body2.field_78804_l.add(new ModelBox(this.Body2, 0, 72, -8.0F, -8.0F, -8.0F, 16, 8, 16, 0.0F, false));
      this.Body2.field_78804_l.add(new ModelBox(this.Body2, 100, 29, -3.0F, -19.0F, -3.0F, 6, 11, 6, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.bottom.func_78785_a(f5);
      this.top.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.MouthL.field_78808_h = -0.35F + 0.35F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.MouthR.field_78808_h = -this.MouthL.field_78808_h;
      this.MouthL2.field_78808_h = this.MouthL.field_78808_h;
      this.MouthR2.field_78808_h = this.MouthR.field_78808_h;
      this.top.field_78795_f = 3.0F * MathHelper.func_76126_a(ageInTicks * 0.01F);
      this.top.field_78796_g = 2.0F * MathHelper.func_76126_a(ageInTicks * 0.02F);
      this.bottom.field_78795_f = -this.top.field_78795_f;
      this.bottom.field_78796_g = -this.top.field_78796_g;
   }
}
