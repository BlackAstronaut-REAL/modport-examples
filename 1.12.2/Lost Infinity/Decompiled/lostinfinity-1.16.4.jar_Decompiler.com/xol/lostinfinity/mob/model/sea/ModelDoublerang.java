package xol.lostinfinity.mob.model.sea;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDoublerang extends ModelBase {
   private final ModelRenderer BodyFront;
   private final ModelRenderer HeadFinTop;
   private final ModelRenderer HeadFinBottom;
   private final ModelRenderer BodyMiddle;
   private final ModelRenderer BodyBack;
   private final ModelRenderer BackTop1;
   private final ModelRenderer cube_r1;
   private final ModelRenderer BackTop2;
   private final ModelRenderer cube_r2;
   private final ModelRenderer cube_r3;
   private final ModelRenderer BackBot1;
   private final ModelRenderer cube_r4;
   private final ModelRenderer BackBot2;
   private final ModelRenderer cube_r5;
   private final ModelRenderer cube_r6;

   public ModelDoublerang() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.BodyFront = new ModelRenderer(this);
      this.BodyFront.func_78793_a(0.0F, 7.0F, -4.0F);
      this.BodyFront.field_78804_l.add(new ModelBox(this.BodyFront, 0, 0, -2.0F, -5.0F, -4.0F, 4, 10, 8, 0.0F, false));
      this.HeadFinTop = new ModelRenderer(this);
      this.HeadFinTop.func_78793_a(-0.5F, -4.0F, -0.5F);
      this.BodyFront.func_78792_a(this.HeadFinTop);
      this.setRotationAngle(this.HeadFinTop, -0.4363F, 0.0F, 0.0F);
      this.HeadFinTop.field_78804_l.add(new ModelBox(this.HeadFinTop, 52, 24, -0.5F, -16.0F, -2.5F, 1, 16, 5, 0.0F, false));
      this.HeadFinBottom = new ModelRenderer(this);
      this.HeadFinBottom.func_78793_a(-0.5F, 4.0F, -0.5F);
      this.BodyFront.func_78792_a(this.HeadFinBottom);
      this.setRotationAngle(this.HeadFinBottom, -2.7053F, 0.0F, 0.0F);
      this.HeadFinBottom.field_78804_l.add(new ModelBox(this.HeadFinBottom, 52, 24, -0.5F, -16.0F, -2.5F, 1, 16, 5, 0.0F, false));
      this.BodyMiddle = new ModelRenderer(this);
      this.BodyMiddle.func_78793_a(0.0F, 0.0F, 4.0F);
      this.BodyFront.func_78792_a(this.BodyMiddle);
      this.BodyMiddle.field_78804_l.add(new ModelBox(this.BodyMiddle, 24, 6, -2.0F, -4.0F, 0.0F, 4, 8, 12, 0.0F, false));
      this.BodyBack = new ModelRenderer(this);
      this.BodyBack.func_78793_a(0.0F, -1.0F, 12.0F);
      this.BodyMiddle.func_78792_a(this.BodyBack);
      this.BodyBack.field_78804_l.add(new ModelBox(this.BodyBack, 19, 26, -3.0F, -6.0F, 0.0F, 6, 12, 8, 0.0F, false));
      this.BackTop1 = new ModelRenderer(this);
      this.BackTop1.func_78793_a(0.0F, -6.0F, 4.0F);
      this.BodyBack.func_78792_a(this.BackTop1);
      this.cube_r1 = new ModelRenderer(this);
      this.cube_r1.func_78793_a(0.0F, -6.0F, 2.0F);
      this.BackTop1.func_78792_a(this.cube_r1);
      this.setRotationAngle(this.cube_r1, 0.1745F, 0.0F, 0.0F);
      this.cube_r1.field_78804_l.add(new ModelBox(this.cube_r1, 0, 18, -2.5F, -3.0F, -6.0F, 5, 10, 6, 0.0F, false));
      this.BackTop2 = new ModelRenderer(this);
      this.BackTop2.func_78793_a(0.0F, -8.0F, -2.0F);
      this.BackTop1.func_78792_a(this.BackTop2);
      this.cube_r2 = new ModelRenderer(this);
      this.cube_r2.func_78793_a(0.0F, 2.0F, 4.0F);
      this.BackTop2.func_78792_a(this.cube_r2);
      this.setRotationAngle(this.cube_r2, 0.1745F, 0.0F, 0.0F);
      this.cube_r2.field_78804_l.add(new ModelBox(this.cube_r2, 37, 34, -1.0F, -11.0F, -4.0F, 1, 18, 12, 0.0F, false));
      this.cube_r3 = new ModelRenderer(this);
      this.cube_r3.func_78793_a(0.0F, 2.0F, 4.0F);
      this.BackTop2.func_78792_a(this.cube_r3);
      this.setRotationAngle(this.cube_r3, 0.5236F, 0.0F, 0.0F);
      this.cube_r3.field_78804_l.add(new ModelBox(this.cube_r3, 44, 1, -2.0F, -12.5F, -5.0F, 4, 10, 6, 0.0F, false));
      this.BackBot1 = new ModelRenderer(this);
      this.BackBot1.func_78793_a(0.0F, 6.0F, 4.0F);
      this.BodyBack.func_78792_a(this.BackBot1);
      this.cube_r4 = new ModelRenderer(this);
      this.cube_r4.func_78793_a(0.0F, -18.0F, 2.0F);
      this.BackBot1.func_78792_a(this.cube_r4);
      this.setRotationAngle(this.cube_r4, -0.1745F, 0.0F, 0.0F);
      this.cube_r4.field_78804_l.add(new ModelBox(this.cube_r4, 0, 18, -2.5F, 17.0F, -2.0F, 5, 10, 6, 0.0F, false));
      this.BackBot2 = new ModelRenderer(this);
      this.BackBot2.func_78793_a(0.0F, 8.0F, -2.0F);
      this.BackBot1.func_78792_a(this.BackBot2);
      this.cube_r5 = new ModelRenderer(this);
      this.cube_r5.func_78793_a(0.0F, -26.0F, 4.0F);
      this.BackBot2.func_78792_a(this.cube_r5);
      this.setRotationAngle(this.cube_r5, -0.5236F, 0.0F, 0.0F);
      this.cube_r5.field_78804_l.add(new ModelBox(this.cube_r5, 44, 1, -2.0F, 23.5F, 7.0F, 4, 10, 6, 0.0F, false));
      this.cube_r6 = new ModelRenderer(this);
      this.cube_r6.func_78793_a(0.0F, -26.0F, 4.0F);
      this.BackBot2.func_78792_a(this.cube_r6);
      this.setRotationAngle(this.cube_r6, -0.1745F, 0.0F, 0.0F);
      this.cube_r6.field_78804_l.add(new ModelBox(this.cube_r6, 0, 34, -1.0F, 17.0F, 1.0F, 1, 18, 12, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.BodyFront.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      float tailSpeed = 0.2F;
      float tailRange = 0.35F;
      float tendrilSpeed = 0.1F;
      float tendrilRange = 0.6F;
      float tipRange = 0.29F;
      float finSpeedY = 0.35F;
      float finRangeY = 0.35F;
      float finSpeedZ = 0.15F;
      float finRangeZ = 0.2F;
      float swingScalar = 2.0E-4F;
      int ageOffset = 4;
      if (limbSwing > 0.0F) {
         tailSpeed += limbSwing * swingScalar;
         tendrilSpeed += limbSwing * swingScalar;
      }

      this.BodyBack.field_78796_g = MathHelper.func_76126_a(ageInTicks * tailSpeed) * tailRange;
      this.BodyMiddle.field_78796_g = -MathHelper.func_76126_a(ageInTicks * tailSpeed) * tailRange;
      this.BackTop1.field_78795_f = MathHelper.func_76126_a(ageInTicks * tendrilSpeed) * tendrilRange;
      this.BackBot1.field_78795_f = -MathHelper.func_76126_a((ageInTicks + (float)ageOffset) * tendrilSpeed) * tendrilRange;
      this.BackTop2.field_78795_f = MathHelper.func_76126_a(ageInTicks * tendrilSpeed) * tipRange;
      this.BackBot2.field_78795_f = -MathHelper.func_76126_a((ageInTicks + (float)ageOffset) * tendrilSpeed) * tipRange;
      this.HeadFinTop.field_78796_g = MathHelper.func_76126_a(ageInTicks * finSpeedY) * finRangeY;
      this.HeadFinBottom.field_78796_g = MathHelper.func_76126_a((ageInTicks + (float)ageOffset) * finSpeedY) * finRangeY;
      this.HeadFinTop.field_78808_h = MathHelper.func_76126_a(ageInTicks * finSpeedZ) * finRangeZ;
      this.HeadFinBottom.field_78808_h = MathHelper.func_76126_a((ageInTicks + (float)ageOffset) * finSpeedZ) * finRangeZ;
   }
}
