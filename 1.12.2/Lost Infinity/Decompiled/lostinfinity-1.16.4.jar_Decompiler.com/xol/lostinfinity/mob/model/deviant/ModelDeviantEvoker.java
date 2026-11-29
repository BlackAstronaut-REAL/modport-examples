package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDeviantEvoker extends ModelBase {
   private final ModelRenderer body;
   private final ModelRenderer head;
   private final ModelRenderer nose;
   private final ModelRenderer leg0;
   private final ModelRenderer arms;
   private final ModelRenderer leg1;
   private final ModelRenderer rightarm;
   private final ModelRenderer rightarm2;
   private final ModelRenderer leftarm;
   private final ModelRenderer leftarm2;

   public ModelDeviantEvoker() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.body = new ModelRenderer(this);
      this.body.func_78793_a(0.0F, 0.0F, 0.0F);
      this.body.field_78804_l.add(new ModelBox(this.body, 16, 20, -4.0F, 0.0F, -3.0F, 8, 12, 6, 0.0F, true));
      this.body.field_78804_l.add(new ModelBox(this.body, 0, 38, -4.0F, 0.0F, -3.0F, 8, 18, 6, 0.5F, true));
      this.head = new ModelRenderer(this);
      this.head.func_78793_a(0.0F, 0.0F, 0.0F);
      this.body.func_78792_a(this.head);
      this.head.field_78804_l.add(new ModelBox(this.head, 0, 0, -4.0F, -10.0F, -4.0F, 8, 10, 8, 0.0F, true));
      this.nose = new ModelRenderer(this);
      this.nose.func_78793_a(0.0F, -2.0F, 0.0F);
      this.head.func_78792_a(this.nose);
      this.nose.field_78804_l.add(new ModelBox(this.nose, 24, 0, -1.0F, -1.0F, -6.0F, 2, 4, 2, 0.0F, true));
      this.leg0 = new ModelRenderer(this);
      this.leg0.func_78793_a(2.0F, 12.0F, 0.0F);
      this.body.func_78792_a(this.leg0);
      this.leg0.field_78804_l.add(new ModelBox(this.leg0, 0, 22, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F, true));
      this.arms = new ModelRenderer(this);
      this.arms.func_78793_a(0.0F, 2.0F, 0.0F);
      this.body.func_78792_a(this.arms);
      this.setRotationAngle(this.arms, -0.5236F, 0.0F, 0.0F);
      this.arms.field_78804_l.add(new ModelBox(this.arms, 40, 38, -4.0F, 2.0F, -2.0F, 8, 4, 4, 0.0F, true));
      this.arms.field_78804_l.add(new ModelBox(this.arms, 44, 22, 4.0F, -2.0F, -2.0F, 4, 8, 4, 0.0F, true));
      this.arms.field_78804_l.add(new ModelBox(this.arms, 44, 22, -8.0F, -2.0F, -2.0F, 4, 8, 4, 0.0F, true));
      this.leg1 = new ModelRenderer(this);
      this.leg1.func_78793_a(-2.0F, 12.0F, 0.0F);
      this.body.func_78792_a(this.leg1);
      this.leg1.field_78804_l.add(new ModelBox(this.leg1, 0, 22, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F, false));
      this.rightarm = new ModelRenderer(this);
      this.rightarm.func_78793_a(5.0F, 2.0F, 0.0F);
      this.body.func_78792_a(this.rightarm);
      this.setRotationAngle(this.rightarm, 0.0F, 0.0F, -1.8762F);
      this.rightarm.field_78804_l.add(new ModelBox(this.rightarm, 40, 46, -1.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F, true));
      this.rightarm2 = new ModelRenderer(this);
      this.rightarm2.func_78793_a(5.0F, 6.0F, 0.0F);
      this.body.func_78792_a(this.rightarm2);
      this.setRotationAngle(this.rightarm2, 0.0F, 0.0F, -1.0472F);
      this.rightarm2.field_78804_l.add(new ModelBox(this.rightarm2, 40, 46, -1.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F, true));
      this.leftarm = new ModelRenderer(this);
      this.leftarm.func_78793_a(-5.0F, 2.0F, 0.0F);
      this.body.func_78792_a(this.leftarm);
      this.setRotationAngle(this.leftarm, 0.0F, 0.0F, 1.9199F);
      this.leftarm.field_78804_l.add(new ModelBox(this.leftarm, 40, 46, -3.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F, false));
      this.leftarm2 = new ModelRenderer(this);
      this.leftarm2.func_78793_a(-5.0F, 6.0F, 0.0F);
      this.body.func_78792_a(this.leftarm2);
      this.setRotationAngle(this.leftarm2, 0.0F, 0.0F, 0.8727F);
      this.leftarm2.field_78804_l.add(new ModelBox(this.leftarm2, 40, 46, -3.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F, false));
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
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.leg0.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
      this.leg1.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
      this.leftarm.field_78796_g = 0.3F * MathHelper.func_76126_a(ageInTicks * 0.2F);
      this.leftarm.field_78808_h = 1.9199F + 0.3F * MathHelper.func_76126_a(ageInTicks * 0.2F);
      this.leftarm2.field_78796_g = -0.3F * MathHelper.func_76126_a(ageInTicks * 0.2F);
      this.leftarm2.field_78808_h = 0.8727F - 0.3F * MathHelper.func_76126_a(ageInTicks * 0.2F);
      this.rightarm.field_78796_g = 0.3F * MathHelper.func_76126_a(ageInTicks * 0.2F);
      this.rightarm.field_78808_h = -1.8762F + 0.3F * MathHelper.func_76126_a(ageInTicks * 0.2F);
      this.rightarm2.field_78796_g = -0.3F * MathHelper.func_76126_a(ageInTicks * 0.2F);
      this.rightarm2.field_78808_h = -1.0472F - 0.3F * MathHelper.func_76126_a(ageInTicks * 0.2F);
   }
}
