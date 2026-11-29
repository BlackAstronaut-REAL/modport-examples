package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDeviantOcelote extends ModelBase {
   private final ModelRenderer body;
   private final ModelRenderer belly;
   private final ModelRenderer WingL;
   private final ModelRenderer WingR;
   private final ModelRenderer head;
   private final ModelRenderer mouth;
   private final ModelRenderer tail;
   private final ModelRenderer tail2;
   private final ModelRenderer tail3;
   private final ModelRenderer tail4;
   private final ModelRenderer tail5;
   private final ModelRenderer tail6;
   private final ModelRenderer backLegL;
   private final ModelRenderer backLegR;
   private final ModelRenderer frontLegL;
   private final ModelRenderer frontLegR;

   public ModelDeviantOcelote() {
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.body = new ModelRenderer(this);
      this.body.func_78793_a(0.0F, 17.0F, 1.0F);
      this.belly = new ModelRenderer(this);
      this.belly.func_78793_a(0.0F, 0.0F, 0.0F);
      this.body.func_78792_a(this.belly);
      this.setRotationAngle(this.belly, 1.5708F, 0.0F, 0.0F);
      this.belly.field_78804_l.add(new ModelBox(this.belly, 20, 0, -2.0F, -8.0F, -3.0F, 4, 16, 6, 0.0F, false));
      this.WingL = new ModelRenderer(this);
      this.WingL.func_78793_a(2.0F, -3.5F, 2.25F);
      this.belly.func_78792_a(this.WingL);
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 16, 22, 0.0F, -1.0F, 0.25F, 14, 2, 1, 0.0F, false));
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 11, 25, 0.0F, -0.5F, -5.75F, 14, 1, 6, 0.0F, false));
      this.WingR = new ModelRenderer(this);
      this.WingR.func_78793_a(-2.0F, -3.5F, 2.25F);
      this.belly.func_78792_a(this.WingR);
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 16, 22, -14.0F, -1.0F, 0.25F, 14, 2, 1, 0.0F, true));
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 11, 25, -14.0F, -0.5F, -5.75F, 14, 1, 6, 0.0F, true));
      this.head = new ModelRenderer(this);
      this.head.func_78793_a(0.0F, -2.0F, -10.0F);
      this.body.func_78792_a(this.head);
      this.head.field_78804_l.add(new ModelBox(this.head, 0, 0, -2.5F, -2.0F, -3.0F, 5, 4, 5, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 0, 24, -1.5F, -0.0156F, -4.0F, 3, 2, 2, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 0, 10, -2.0F, -3.0F, 0.0F, 1, 1, 2, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 6, 10, 1.0F, -3.0F, 0.0F, 1, 1, 2, 0.0F, false));
      this.mouth = new ModelRenderer(this);
      this.mouth.func_78793_a(0.0F, 2.0F, 2.0F);
      this.head.func_78792_a(this.mouth);
      this.setRotationAngle(this.mouth, 0.5236F, 0.0F, 0.0F);
      this.mouth.field_78804_l.add(new ModelBox(this.mouth, 44, 15, -2.5F, 0.0F, -5.0F, 5, 1, 5, 0.0F, false));
      this.mouth.field_78804_l.add(new ModelBox(this.mouth, 44, 15, -2.0F, -2.0F, -4.5F, 1, 2, 1, 0.0F, false));
      this.mouth.field_78804_l.add(new ModelBox(this.mouth, 44, 15, 1.0F, -2.0F, -4.5F, 1, 2, 1, 0.0F, false));
      this.tail = new ModelRenderer(this);
      this.tail.func_78793_a(0.0F, -2.0F, 7.0F);
      this.body.func_78792_a(this.tail);
      this.setRotationAngle(this.tail, 0.7854F, 0.0F, 0.0F);
      this.tail.field_78804_l.add(new ModelBox(this.tail, 0, 15, -0.5F, 0.0F, 0.0F, 1, 8, 1, 0.0F, false));
      this.tail2 = new ModelRenderer(this);
      this.tail2.func_78793_a(0.0F, 8.0F, 0.0F);
      this.tail.func_78792_a(this.tail2);
      this.setRotationAngle(this.tail2, 0.7854F, 0.0F, 0.0F);
      this.tail2.field_78804_l.add(new ModelBox(this.tail2, 4, 15, -0.5F, 0.0F, 0.0F, 1, 8, 1, 0.0F, false));
      this.tail3 = new ModelRenderer(this);
      this.tail3.func_78793_a(1.0F, -1.0F, 7.0F);
      this.body.func_78792_a(this.tail3);
      this.setRotationAngle(this.tail3, 0.7854F, 0.5236F, 0.0F);
      this.tail3.field_78804_l.add(new ModelBox(this.tail3, 0, 15, -0.5F, 0.0F, 0.0F, 1, 8, 1, 0.0F, false));
      this.tail4 = new ModelRenderer(this);
      this.tail4.func_78793_a(0.0F, 8.0F, 0.0F);
      this.tail3.func_78792_a(this.tail4);
      this.setRotationAngle(this.tail4, 0.7854F, 0.0F, 0.0F);
      this.tail4.field_78804_l.add(new ModelBox(this.tail4, 4, 15, -0.5F, 0.0F, 0.0F, 1, 8, 1, 0.0F, false));
      this.tail5 = new ModelRenderer(this);
      this.tail5.func_78793_a(-1.0F, -1.0F, 7.0F);
      this.body.func_78792_a(this.tail5);
      this.setRotationAngle(this.tail5, 0.7854F, -0.5236F, 0.0F);
      this.tail5.field_78804_l.add(new ModelBox(this.tail5, 0, 15, -0.5F, 0.0F, 0.0F, 1, 8, 1, 0.0F, true));
      this.tail6 = new ModelRenderer(this);
      this.tail6.func_78793_a(0.0F, 8.0F, 0.0F);
      this.tail5.func_78792_a(this.tail6);
      this.setRotationAngle(this.tail6, 0.7854F, 0.0F, 0.0F);
      this.tail6.field_78804_l.add(new ModelBox(this.tail6, 4, 15, -0.5F, 0.0F, 0.0F, 1, 8, 1, 0.0F, true));
      this.backLegL = new ModelRenderer(this);
      this.backLegL.func_78793_a(1.1F, 1.0F, 6.0F);
      this.body.func_78792_a(this.backLegL);
      this.backLegL.field_78804_l.add(new ModelBox(this.backLegL, 8, 13, -1.0F, 0.0F, -1.0F, 2, 6, 2, 0.0F, false));
      this.backLegR = new ModelRenderer(this);
      this.backLegR.func_78793_a(-1.1F, 1.0F, 6.0F);
      this.body.func_78792_a(this.backLegR);
      this.backLegR.field_78804_l.add(new ModelBox(this.backLegR, 8, 13, -1.0F, 0.0F, -1.0F, 2, 6, 2, 0.0F, false));
      this.frontLegL = new ModelRenderer(this);
      this.frontLegL.func_78793_a(1.2F, -3.0F, -5.0F);
      this.body.func_78792_a(this.frontLegL);
      this.frontLegL.field_78804_l.add(new ModelBox(this.frontLegL, 40, 0, -1.0F, -0.2F, -1.0F, 2, 10, 2, 0.0F, false));
      this.frontLegR = new ModelRenderer(this);
      this.frontLegR.func_78793_a(-1.2F, -3.0F, -5.0F);
      this.body.func_78792_a(this.frontLegR);
      this.frontLegR.field_78804_l.add(new ModelBox(this.frontLegR, 40, 0, -1.0F, -0.2F, -1.0F, 2, 10, 2, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.body.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.WingL.field_78808_h = 0.45F + 0.45F * MathHelper.func_76126_a(ageInTicks * 0.2F);
      this.WingL.field_78796_g = -0.2F + 0.25F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.WingR.field_78808_h = -this.WingL.field_78808_h;
      this.WingR.field_78796_g = -this.WingL.field_78796_g;
      this.tail.field_78795_f = 1.25F + 0.3F * MathHelper.func_76126_a(ageInTicks * 0.2F);
      this.tail2.field_78795_f = 0.1F + 0.3F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.tail3.field_78795_f = 1.25F - 0.3F * MathHelper.func_76126_a(ageInTicks * 0.2F);
      this.tail4.field_78795_f = 0.1F + 0.3F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.tail5.field_78795_f = 1.25F + 0.3F * MathHelper.func_76134_b(ageInTicks * 0.2F);
      this.tail6.field_78795_f = 0.1F + 0.3F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.backLegL.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * limbSwingAmount;
      this.backLegR.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * limbSwingAmount;
      this.frontLegL.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * limbSwingAmount;
      this.frontLegR.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * limbSwingAmount;
      this.mouth.field_78795_f = 0.35F + 0.35F * MathHelper.func_76126_a(ageInTicks * 0.05F);
   }
}
