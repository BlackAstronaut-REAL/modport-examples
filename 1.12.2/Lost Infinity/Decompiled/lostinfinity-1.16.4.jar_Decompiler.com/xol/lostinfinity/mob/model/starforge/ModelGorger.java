package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelGorger extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer MouthL;
   private final ModelRenderer MouthR;
   private final ModelRenderer LeafL;
   private final ModelRenderer LeafR;

   public ModelGorger() {
      this.field_78090_t = 128;
      this.field_78089_u = 128;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 1.0F, 0.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 0, -12.0F, 4.0F, -12.0F, 24, 8, 24, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 48, 61, -10.0F, 2.0F, -10.0F, 20, 2, 20, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 72, -8.0F, -2.0F, -8.0F, 16, 4, 16, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 100, 34, -3.0F, -12.0F, -3.0F, 6, 10, 6, 0.0F, false));
      this.MouthL = new ModelRenderer(this);
      this.MouthL.func_78793_a(6.0F, 10.0F, 0.0F);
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
      this.MouthR = new ModelRenderer(this);
      this.MouthR.func_78793_a(-6.0F, 10.0F, 0.0F);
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
      this.LeafL = new ModelRenderer(this);
      this.LeafL.func_78793_a(1.0F, -9.5F, 0.0F);
      this.LeafL.field_78804_l.add(new ModelBox(this.LeafL, 52, 85, -1.0F, -0.5F, -7.0F, 24, 1, 14, 0.0F, false));
      this.LeafR = new ModelRenderer(this);
      this.LeafR.func_78793_a(-1.0F, -9.5F, 0.0F);
      this.LeafR.field_78804_l.add(new ModelBox(this.LeafR, 52, 85, -23.0F, -0.5F, -7.0F, 24, 1, 14, 0.0F, true));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Body.func_78785_a(f5);
      this.MouthL.func_78785_a(f5);
      this.MouthR.func_78785_a(f5);
      this.LeafL.func_78785_a(f5);
      this.LeafR.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.MouthL.field_78808_h = -0.35F + 0.35F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.MouthR.field_78808_h = -this.MouthL.field_78808_h;
      this.LeafL.field_78808_h = 0.5F * MathHelper.func_76126_a(ageInTicks * 0.2F);
      this.LeafR.field_78808_h = -this.LeafL.field_78808_h;
   }
}
