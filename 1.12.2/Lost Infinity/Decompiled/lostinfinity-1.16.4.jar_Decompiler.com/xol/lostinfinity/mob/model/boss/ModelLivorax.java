package xol.lostinfinity.mob.model.boss;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelLivorax extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer Face;
   private final ModelRenderer WingLT;
   private final ModelRenderer WingRT;
   private final ModelRenderer WingLB;
   private final ModelRenderer WingRB;

   public ModelLivorax() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 7.0F, 0.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 0, -8.0F, -5.0F, -4.0F, 16, 16, 8, 0.0F, false));
      this.Face = new ModelRenderer(this);
      this.Face.func_78793_a(0.0F, 3.0F, -5.0F);
      this.Body.func_78792_a(this.Face);
      this.Face.field_78804_l.add(new ModelBox(this.Face, 0, 32, -10.0F, -10.0F, -6.0F, 20, 20, 12, -4.0F, false));
      this.WingLT = new ModelRenderer(this);
      this.WingLT.func_78793_a(7.0F, 3.0F, 0.0F);
      this.WingLT.field_78804_l.add(new ModelBox(this.WingLT, 51, 0, -2.0F, -3.0F, -3.0F, 14, 6, 6, 0.0F, false));
      this.WingLT.field_78804_l.add(new ModelBox(this.WingLT, 56, 14, 12.0F, -2.0F, -2.0F, 8, 4, 4, 0.0F, false));
      this.WingLT.field_78804_l.add(new ModelBox(this.WingLT, 54, 26, 4.0F, -8.0F, 0.0F, 26, 16, 1, 0.0F, false));
      this.WingRT = new ModelRenderer(this);
      this.WingRT.func_78793_a(-7.0F, 3.0F, 0.0F);
      this.WingRT.field_78804_l.add(new ModelBox(this.WingRT, 51, 0, -12.0F, -3.0F, -3.0F, 14, 6, 6, 0.0F, true));
      this.WingRT.field_78804_l.add(new ModelBox(this.WingRT, 56, 14, -20.0F, -2.0F, -2.0F, 8, 4, 4, 0.0F, true));
      this.WingRT.field_78804_l.add(new ModelBox(this.WingRT, 54, 26, -30.0F, -8.0F, 0.0F, 26, 16, 1, 0.0F, true));
      this.WingLB = new ModelRenderer(this);
      this.WingLB.func_78793_a(7.0F, 18.0F, 0.0F);
      this.WingLB.field_78804_l.add(new ModelBox(this.WingLB, 51, 0, -2.0F, -3.0F, -3.0F, 14, 6, 6, 0.0F, false));
      this.WingLB.field_78804_l.add(new ModelBox(this.WingLB, 56, 14, 12.0F, -2.0F, -2.0F, 8, 4, 4, 0.0F, false));
      this.WingLB.field_78804_l.add(new ModelBox(this.WingLB, 54, 26, 4.0F, -8.0F, 0.0F, 26, 16, 1, 0.0F, false));
      this.WingRB = new ModelRenderer(this);
      this.WingRB.func_78793_a(-7.0F, 18.0F, 0.0F);
      this.WingRB.field_78804_l.add(new ModelBox(this.WingRB, 51, 0, -12.0F, -3.0F, -3.0F, 14, 6, 6, 0.0F, true));
      this.WingRB.field_78804_l.add(new ModelBox(this.WingRB, 56, 14, -20.0F, -2.0F, -2.0F, 8, 4, 4, 0.0F, true));
      this.WingRB.field_78804_l.add(new ModelBox(this.WingRB, 54, 26, -30.0F, -8.0F, 0.0F, 26, 16, 1, 0.0F, true));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Body.func_78785_a(f5);
      this.WingLT.func_78785_a(f5);
      this.WingRT.func_78785_a(f5);
      this.WingLB.func_78785_a(f5);
      this.WingRB.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.WingLT.field_78808_h = -0.6F + 0.3F * MathHelper.func_76126_a(ageInTicks * 0.2F);
      this.WingLB.field_78808_h = -this.WingLT.field_78808_h;
      this.WingRB.field_78808_h = this.WingLT.field_78808_h;
      this.WingRT.field_78808_h = -this.WingLT.field_78808_h;
      this.WingLT.field_78796_g = 0.8F * MathHelper.func_76126_a(ageInTicks * 0.3F);
      this.WingRT.field_78796_g = -this.WingLT.field_78796_g;
      this.WingLB.field_78796_g = this.WingLT.field_78796_g;
      this.WingRB.field_78796_g = -this.WingLT.field_78796_g;
      this.Face.field_78796_g = 0.15F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.Face.field_78795_f = 0.15F * MathHelper.func_76134_b(ageInTicks * 0.075F);
   }
}
