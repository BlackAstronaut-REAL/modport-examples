package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelTerrorFly extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer AntennaL;
   private final ModelRenderer AntennaR;
   private final ModelRenderer MouthL;
   private final ModelRenderer MouthR;
   private final ModelRenderer WingR;
   private final ModelRenderer WingL;
   private final ModelRenderer WingL2;
   private final ModelRenderer WingR2;

   public ModelTerrorFly() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 7.0F, 0.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 0, -5.0F, 5.0F, -12.0F, 10, 10, 4, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 36, -7.0F, 4.0F, -8.0F, 14, 8, 20, 0.0F, false));
      this.AntennaL = new ModelRenderer(this);
      this.AntennaL.func_78793_a(3.0F, 6.0F, -10.0F);
      this.Body.func_78792_a(this.AntennaL);
      this.AntennaL.field_78804_l.add(new ModelBox(this.AntennaL, 1, 16, -1.0F, -6.0F, -1.0F, 2, 6, 2, 0.0F, false));
      this.AntennaL.field_78804_l.add(new ModelBox(this.AntennaL, 10, 16, -1.0F, -8.0F, -1.0F, 6, 2, 2, 0.0F, false));
      this.AntennaL.field_78804_l.add(new ModelBox(this.AntennaL, 10, 20, 5.0F, -8.5F, -1.5F, 3, 3, 3, 0.0F, false));
      this.AntennaR = new ModelRenderer(this);
      this.AntennaR.func_78793_a(-3.0F, 6.0F, -10.0F);
      this.Body.func_78792_a(this.AntennaR);
      this.AntennaR.field_78804_l.add(new ModelBox(this.AntennaR, 1, 16, -1.0F, -6.0F, -1.0F, 2, 6, 2, 0.0F, true));
      this.AntennaR.field_78804_l.add(new ModelBox(this.AntennaR, 10, 16, -5.0F, -8.0F, -1.0F, 6, 2, 2, 0.0F, true));
      this.AntennaR.field_78804_l.add(new ModelBox(this.AntennaR, 10, 20, -8.0F, -8.5F, -1.5F, 3, 3, 3, 0.0F, true));
      this.MouthL = new ModelRenderer(this);
      this.MouthL.func_78793_a(7.0F, 12.0F, 2.0F);
      this.Body.func_78792_a(this.MouthL);
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 10, 6, -7.0F, 0.0F, -10.0F, 7, 6, 20, 0.0F, false));
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 45, 23, -8.1F, 4.0F, -9.0F, 8, 1, 1, 0.0F, false));
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 45, 23, -8.1F, 4.0F, -7.0F, 8, 1, 1, 0.0F, false));
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 45, 23, -8.1F, 4.0F, -5.0F, 8, 1, 1, 0.0F, false));
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 45, 23, -8.1F, 4.0F, -3.0F, 8, 1, 1, 0.0F, false));
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 45, 23, -8.1F, 4.0F, -1.0F, 8, 1, 1, 0.0F, false));
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 45, 23, -8.1F, 4.0F, 1.0F, 8, 1, 1, 0.0F, false));
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 45, 23, -8.1F, 4.0F, 3.0F, 8, 1, 1, 0.0F, false));
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 45, 23, -8.1F, 4.0F, 5.0F, 8, 1, 1, 0.0F, false));
      this.MouthL.field_78804_l.add(new ModelBox(this.MouthL, 45, 23, -8.1F, 4.0F, 7.0F, 8, 1, 1, 0.0F, false));
      this.MouthR = new ModelRenderer(this);
      this.MouthR.func_78793_a(-7.0F, 12.0F, 2.0F);
      this.Body.func_78792_a(this.MouthR);
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 10, 6, 0.0F, 0.0F, -10.0F, 7, 6, 20, 0.0F, true));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 45, 23, 0.1F, 4.0F, -8.0F, 8, 1, 1, 0.0F, true));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 45, 23, 0.1F, 4.0F, -6.0F, 8, 1, 1, 0.0F, true));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 45, 23, 0.1F, 4.0F, -4.0F, 8, 1, 1, 0.0F, true));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 45, 23, 0.1F, 4.0F, -2.0F, 8, 1, 1, 0.0F, true));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 45, 23, 0.1F, 4.0F, 0.0F, 8, 1, 1, 0.0F, true));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 45, 23, 0.1F, 4.0F, 2.0F, 8, 1, 1, 0.0F, true));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 45, 23, 0.1F, 4.0F, 4.0F, 8, 1, 1, 0.0F, true));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 45, 23, 0.1F, 4.0F, 6.0F, 8, 1, 1, 0.0F, true));
      this.MouthR.field_78804_l.add(new ModelBox(this.MouthR, 45, 23, 0.1F, 4.0F, 8.0F, 8, 1, 1, 0.0F, true));
      this.WingR = new ModelRenderer(this);
      this.WingR.func_78793_a(-5.0F, 13.5F, -2.0F);
      this.setRotationAngle(this.WingR, 0.0F, -0.4363F, 0.0F);
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 56, 37, -20.0F, -3.5F, -4.0F, 20, 8, 8, 0.0F, true));
      this.WingL = new ModelRenderer(this);
      this.WingL.func_78793_a(5.0F, 13.5F, -2.0F);
      this.setRotationAngle(this.WingL, 0.0F, 0.4363F, 0.0F);
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 56, 37, 0.0F, -3.5F, -4.0F, 20, 8, 8, 0.0F, false));
      this.WingL2 = new ModelRenderer(this);
      this.WingL2.func_78793_a(5.0F, 13.5F, 6.0F);
      this.setRotationAngle(this.WingL2, 0.0F, -0.4363F, 0.0F);
      this.WingL2.field_78804_l.add(new ModelBox(this.WingL2, 56, 37, 0.0F, -3.5F, -4.0F, 20, 8, 8, 0.0F, false));
      this.WingR2 = new ModelRenderer(this);
      this.WingR2.func_78793_a(-5.0F, 13.5F, 6.0F);
      this.setRotationAngle(this.WingR2, 0.0F, 0.4363F, 0.0F);
      this.WingR2.field_78804_l.add(new ModelBox(this.WingR2, 56, 37, -20.0F, -3.5F, -4.0F, 20, 8, 8, 0.0F, true));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Body.func_78785_a(f5);
      this.WingR.func_78785_a(f5);
      this.WingL.func_78785_a(f5);
      this.WingL2.func_78785_a(f5);
      this.WingR2.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.WingL.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.7F) * 0.5F;
      this.WingL2.field_78808_h = MathHelper.func_76126_a(ageInTicks * 0.7F) * 0.5F;
      this.WingR.field_78808_h = -this.WingL.field_78808_h;
      this.WingR2.field_78808_h = -this.WingL2.field_78808_h;
      this.MouthL.field_78808_h = -0.5F + 0.5F * MathHelper.func_76126_a(ageInTicks * 0.2F);
      this.MouthR.field_78808_h = -this.MouthL.field_78808_h;
      this.AntennaL.field_78808_h = 0.15F + 0.3F * MathHelper.func_76126_a(0.2F * ageInTicks);
      this.AntennaL.field_78796_g = 0.15F + 0.3F * MathHelper.func_76134_b(0.15F * ageInTicks);
      this.AntennaR.field_78808_h = -this.AntennaL.field_78808_h;
      this.AntennaR.field_78796_g = -this.AntennaL.field_78796_g;
   }
}
