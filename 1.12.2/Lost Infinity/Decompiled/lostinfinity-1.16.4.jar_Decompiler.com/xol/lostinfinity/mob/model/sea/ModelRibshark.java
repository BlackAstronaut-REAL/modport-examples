package xol.lostinfinity.mob.model.sea;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelRibshark extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer cube_r1;
   private final ModelRenderer MiddleBody;
   private final ModelRenderer cube_r2;
   private final ModelRenderer cube_r3;
   private final ModelRenderer FinL;
   private final ModelRenderer FinL2;
   private final ModelRenderer TailEnd;
   private final ModelRenderer cube_r4;
   private final ModelRenderer cube_r5;

   public ModelRibshark() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(2.0F, 24.0F, 9.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 39, 37, -4.25F, -4.0F, -18.25F, 5, 3, 4, 0.0F, true));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 7, 10, -5.25F, -8.0F, -14.25F, 7, 7, 5, 0.0F, false));
      this.cube_r1 = new ModelRenderer(this);
      this.cube_r1.func_78793_a(-1.8F, -5.25F, -16.725F);
      this.Body.func_78792_a(this.cube_r1);
      this.setRotationAngle(this.cube_r1, 0.1745F, 0.0F, 0.0F);
      this.cube_r1.field_78804_l.add(new ModelBox(this.cube_r1, 0, 31, -3.0F, -2.5F, -3.0F, 6, 5, 6, 0.0F, false));
      this.MiddleBody = new ModelRenderer(this);
      this.MiddleBody.func_78793_a(-2.0F, -4.5F, -3.5F);
      this.Body.func_78792_a(this.MiddleBody);
      this.MiddleBody.field_78804_l.add(new ModelBox(this.MiddleBody, 11, 1, -2.25F, -2.5F, 5.25F, 5, 4, 4, 0.0F, true));
      this.MiddleBody.field_78804_l.add(new ModelBox(this.MiddleBody, 56, 1, -4.25F, -4.0F, 3.25F, 2, 8, 2, 0.0F, false));
      this.MiddleBody.field_78804_l.add(new ModelBox(this.MiddleBody, 26, 0, -2.25F, -4.0F, -6.75F, 4, 2, 12, 0.0F, false));
      this.MiddleBody.field_78804_l.add(new ModelBox(this.MiddleBody, 26, 0, -2.3F, 2.0F, 3.25F, 4, 2, 2, 0.0F, true));
      this.MiddleBody.field_78804_l.add(new ModelBox(this.MiddleBody, 56, 1, -4.25F, -4.0F, 0.25F, 2, 8, 2, 0.0F, true));
      this.MiddleBody.field_78804_l.add(new ModelBox(this.MiddleBody, 26, 0, -2.3F, 2.0F, 0.25F, 4, 2, 2, 0.0F, true));
      this.MiddleBody.field_78804_l.add(new ModelBox(this.MiddleBody, 56, 1, -4.25F, -4.0F, -2.75F, 2, 8, 2, 0.0F, false));
      this.MiddleBody.field_78804_l.add(new ModelBox(this.MiddleBody, 26, 0, -2.3F, 2.0F, -2.75F, 4, 2, 2, 0.0F, true));
      this.MiddleBody.field_78804_l.add(new ModelBox(this.MiddleBody, 56, 1, -4.25F, -4.0F, -5.75F, 2, 8, 2, 0.0F, true));
      this.MiddleBody.field_78804_l.add(new ModelBox(this.MiddleBody, 56, 1, 2.25F, -4.0F, -5.75F, 2, 8, 2, 0.0F, false));
      this.MiddleBody.field_78804_l.add(new ModelBox(this.MiddleBody, 56, 1, 2.25F, -4.0F, -2.75F, 2, 8, 2, 0.0F, true));
      this.MiddleBody.field_78804_l.add(new ModelBox(this.MiddleBody, 56, 1, 2.25F, -4.0F, 0.25F, 2, 8, 2, 0.0F, false));
      this.MiddleBody.field_78804_l.add(new ModelBox(this.MiddleBody, 56, 1, 2.25F, -4.0F, 3.25F, 2, 8, 2, 0.0F, true));
      this.MiddleBody.field_78804_l.add(new ModelBox(this.MiddleBody, 26, 0, -2.3F, 2.0F, -5.75F, 4, 2, 2, 0.0F, true));
      this.cube_r2 = new ModelRenderer(this);
      this.cube_r2.func_78793_a(-0.25F, -4.8558F, -0.2031F);
      this.MiddleBody.func_78792_a(this.cube_r2);
      this.setRotationAngle(this.cube_r2, -0.2618F, 0.0F, 0.0F);
      this.cube_r2.field_78804_l.add(new ModelBox(this.cube_r2, 0, 1, -0.5F, -4.5F, -2.0F, 1, 9, 4, -0.1F, true));
      this.cube_r3 = new ModelRenderer(this);
      this.cube_r3.func_78793_a(-0.25F, -6.1627F, 0.912F);
      this.MiddleBody.func_78792_a(this.cube_r3);
      this.setRotationAngle(this.cube_r3, -0.6109F, 0.0F, 0.0F);
      this.cube_r3.field_78804_l.add(new ModelBox(this.cube_r3, 54, 27, -0.5F, -3.5F, -4.0F, 1, 9, 4, 0.0F, false));
      this.FinL = new ModelRenderer(this);
      this.FinL.func_78793_a(4.5F, 2.0F, -0.5F);
      this.MiddleBody.func_78792_a(this.FinL);
      this.setRotationAngle(this.FinL, 0.3491F, -1.5708F, 0.0F);
      this.FinL.field_78804_l.add(new ModelBox(this.FinL, 20, 28, -2.5F, -0.5F, -5.0F, 5, 1, 6, 0.0F, true));
      this.FinL2 = new ModelRenderer(this);
      this.FinL2.func_78793_a(-4.5F, 2.0F, -0.5F);
      this.MiddleBody.func_78792_a(this.FinL2);
      this.setRotationAngle(this.FinL2, 0.3491F, 1.5708F, 0.0F);
      this.FinL2.field_78804_l.add(new ModelBox(this.FinL2, 20, 28, -2.5F, -0.5F, -5.0F, 5, 1, 6, 0.0F, false));
      this.TailEnd = new ModelRenderer(this);
      this.TailEnd.func_78793_a(-0.75F, 0.0F, 8.75F);
      this.MiddleBody.func_78792_a(this.TailEnd);
      this.TailEnd.field_78804_l.add(new ModelBox(this.TailEnd, 46, 19, -1.25F, -2.0F, -0.5F, 4, 3, 4, 0.0F, false));
      this.TailEnd.field_78804_l.add(new ModelBox(this.TailEnd, 10, 24, -0.75F, -1.5F, 3.5F, 3, 2, 4, 0.0F, false));
      this.TailEnd.field_78804_l.add(new ModelBox(this.TailEnd, 35, 15, -0.25F, -1.0F, 7.5F, 2, 2, 5, 0.0F, false));
      this.cube_r4 = new ModelRenderer(this);
      this.cube_r4.func_78793_a(1.25F, 2.0F, 14.25F);
      this.TailEnd.func_78792_a(this.cube_r4);
      this.setRotationAngle(this.cube_r4, -0.6981F, 0.0F, 0.0F);
      this.cube_r4.field_78804_l.add(new ModelBox(this.cube_r4, 37, 23, -1.05F, -1.0F, -3.5F, 1, 4, 5, 0.0F, false));
      this.cube_r5 = new ModelRenderer(this);
      this.cube_r5.func_78793_a(1.0F, -0.5F, 12.75F);
      this.TailEnd.func_78792_a(this.cube_r5);
      this.setRotationAngle(this.cube_r5, 0.7854F, 0.0F, 0.0F);
      this.cube_r5.field_78804_l.add(new ModelBox(this.cube_r5, 25, 16, -0.75F, -3.0F, -1.5F, 1, 4, 7, 0.0F, false));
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
      float bodySpeed = 0.3F;
      float bodyRange = 0.3F;
      this.MiddleBody.field_78796_g = MathHelper.func_76134_b(ageInTicks * bodySpeed) * bodyRange;
      this.TailEnd.field_78796_g = MathHelper.func_76126_a(ageInTicks * bodySpeed) * bodyRange;
   }
}
