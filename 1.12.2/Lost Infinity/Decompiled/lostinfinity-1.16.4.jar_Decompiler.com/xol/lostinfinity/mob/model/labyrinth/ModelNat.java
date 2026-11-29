package xol.lostinfinity.mob.model.labyrinth;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelNat extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer WingL;
   private final ModelRenderer WingL2;
   private final ModelRenderer WingR;
   private final ModelRenderer WingR2;
   private final ModelRenderer Leg1;
   private final ModelRenderer Leg2;

   public ModelNat() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 1.0F, 0.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 36, -7.0F, -15.0F, -7.0F, 14, 14, 14, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 38, 10, 7.0F, -14.0F, -6.0F, 1, 12, 12, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 38, 10, -8.0F, -14.0F, -6.0F, 1, 12, 12, 0.0F, true));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 1, 23, -6.0F, -16.0F, -6.0F, 12, 1, 12, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 9, 10, -6.0F, -14.0F, -8.0F, 12, 12, 1, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 9, 10, -6.0F, -14.0F, 7.0F, 12, 12, 1, 0.0F, false));
      this.WingL = new ModelRenderer(this);
      this.WingL.func_78793_a(6.0F, -12.5F, 4.0F);
      this.Body.func_78792_a(this.WingL);
      this.setRotationAngle(this.WingL, 0.0F, -0.7854F, 0.0F);
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 8, 0, -1.0F, -0.5F, -4.0F, 20, 1, 8, 0.0F, false));
      this.WingL2 = new ModelRenderer(this);
      this.WingL2.func_78793_a(6.0F, -3.5F, 4.0F);
      this.Body.func_78792_a(this.WingL2);
      this.setRotationAngle(this.WingL2, 0.0F, -0.7854F, 0.0F);
      this.WingL2.field_78804_l.add(new ModelBox(this.WingL2, 8, 0, -1.0F, -0.5F, -4.0F, 20, 1, 8, 0.0F, false));
      this.WingR = new ModelRenderer(this);
      this.WingR.func_78793_a(-6.0F, -12.5F, 4.0F);
      this.Body.func_78792_a(this.WingR);
      this.setRotationAngle(this.WingR, 0.0F, 0.7854F, 0.0F);
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 8, 0, -19.0F, -0.5F, -4.0F, 20, 1, 8, 0.0F, true));
      this.WingR2 = new ModelRenderer(this);
      this.WingR2.func_78793_a(-6.0F, -3.5F, 4.0F);
      this.Body.func_78792_a(this.WingR2);
      this.setRotationAngle(this.WingR2, 0.0F, 0.7854F, 0.0F);
      this.WingR2.field_78804_l.add(new ModelBox(this.WingR2, 8, 0, -19.0F, -0.5F, -4.0F, 20, 1, 8, 0.0F, true));
      this.Leg1 = new ModelRenderer(this);
      this.Leg1.func_78793_a(5.0F, -2.0F, 0.0F);
      this.Body.func_78792_a(this.Leg1);
      this.Leg1.field_78804_l.add(new ModelBox(this.Leg1, 0, 8, -1.0F, 0.0F, -1.0F, 2, 24, 2, 0.0F, false));
      this.Leg2 = new ModelRenderer(this);
      this.Leg2.func_78793_a(-5.0F, -2.0F, 0.0F);
      this.Body.func_78792_a(this.Leg2);
      this.Leg2.field_78804_l.add(new ModelBox(this.Leg2, 0, 8, -1.0F, 0.0F, -1.0F, 2, 24, 2, 0.0F, true));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Body.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.Body.field_78808_h = 0.3F * MathHelper.func_76126_a(ageInTicks * 0.05F);
      this.Leg1.field_78795_f = 0.45F + 0.3F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.Leg2.field_78795_f = this.Leg1.field_78795_f;
      this.WingL.field_78795_f = 0.5F * MathHelper.func_76126_a(ageInTicks * 0.4F);
      this.WingL.field_78808_h = this.WingL.field_78795_f;
      this.WingL2.field_78795_f = this.WingL.field_78795_f;
      this.WingL2.field_78808_h = this.WingL.field_78795_f;
      this.WingR.field_78795_f = this.WingL.field_78795_f;
      this.WingR.field_78808_h = -this.WingL.field_78795_f;
      this.WingR2.field_78795_f = this.WingL.field_78795_f;
      this.WingR2.field_78808_h = -this.WingL.field_78795_f;
   }
}
