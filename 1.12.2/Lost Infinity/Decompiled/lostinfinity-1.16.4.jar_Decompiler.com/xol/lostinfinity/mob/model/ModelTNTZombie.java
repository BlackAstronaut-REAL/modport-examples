package xol.lostinfinity.mob.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelTNTZombie extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer Body_r1;
   private final ModelRenderer Body_r2;
   private final ModelRenderer head;
   private final ModelRenderer LeftArm;
   private final ModelRenderer RightLeg;
   private final ModelRenderer LeftLeg;
   private final ModelRenderer RightArm;

   public ModelTNTZombie() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 0.0F, 0.0F);
      this.Body_r1 = new ModelRenderer(this);
      this.Body_r1.func_78793_a(0.0F, 6.0F, 0.0F);
      this.Body.func_78792_a(this.Body_r1);
      this.setRotationAngle(this.Body_r1, 0.2618F, 0.0F, 0.0F);
      this.Body_r1.field_78804_l.add(new ModelBox(this.Body_r1, 0, 32, -8.0F, -8.0F, -4.0F, 16, 16, 16, -4.0F, false));
      this.Body_r1.field_78804_l.add(new ModelBox(this.Body_r1, 16, 16, -4.0F, -6.0F, -4.0F, 8, 12, 4, 0.1F, false));
      this.Body_r2 = new ModelRenderer(this);
      this.Body_r2.func_78793_a(0.0F, 6.0F, 0.0F);
      this.Body.func_78792_a(this.Body_r2);
      this.setRotationAngle(this.Body_r2, -1.309F, 0.0F, 0.0F);
      this.Body_r2.field_78804_l.add(new ModelBox(this.Body_r2, 41, 0, -3.5F, -9.0F, 2.0F, 7, 1, 1, 0.0F, false));
      this.Body_r2.field_78804_l.add(new ModelBox(this.Body_r2, 41, 0, -3.5F, -9.0F, -3.0F, 7, 1, 1, 0.0F, false));
      this.Body_r2.field_78804_l.add(new ModelBox(this.Body_r2, 58, 0, 3.5F, -9.0F, -3.0F, 1, 10, 1, 0.0F, false));
      this.Body_r2.field_78804_l.add(new ModelBox(this.Body_r2, 58, 0, -4.5F, -9.0F, -3.0F, 1, 10, 1, 0.0F, false));
      this.Body_r2.field_78804_l.add(new ModelBox(this.Body_r2, 58, 0, -4.5F, -9.0F, 2.0F, 1, 10, 1, 0.0F, false));
      this.Body_r2.field_78804_l.add(new ModelBox(this.Body_r2, 58, 0, 3.5F, -9.0F, 2.0F, 1, 10, 1, 0.0F, false));
      this.head = new ModelRenderer(this);
      this.head.func_78793_a(0.0F, 2.0F, -4.0F);
      this.head.field_78804_l.add(new ModelBox(this.head, 0, 0, -4.0F, -8.0F, -4.0F, 8, 8, 8, 0.0F, false));
      this.LeftArm = new ModelRenderer(this);
      this.LeftArm.func_78793_a(5.0F, 2.0F, -3.0F);
      this.LeftArm.field_78804_l.add(new ModelBox(this.LeftArm, 40, 16, -1.0F, -1.0F, -2.0F, 4, 12, 4, 0.0F, true));
      this.RightLeg = new ModelRenderer(this);
      this.RightLeg.func_78793_a(-1.9F, 12.0F, 0.0F);
      this.RightLeg.field_78804_l.add(new ModelBox(this.RightLeg, 0, 16, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F, false));
      this.LeftLeg = new ModelRenderer(this);
      this.LeftLeg.func_78793_a(1.9F, 12.0F, 0.0F);
      this.LeftLeg.field_78804_l.add(new ModelBox(this.LeftLeg, 0, 16, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F, true));
      this.RightArm = new ModelRenderer(this);
      this.RightArm.func_78793_a(-5.0F, 2.0F, -3.0F);
      this.RightArm.field_78804_l.add(new ModelBox(this.RightArm, 40, 16, -3.0F, -1.0F, -2.0F, 4, 12, 4, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Body.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.LeftArm.func_78785_a(f5);
      this.RightLeg.func_78785_a(f5);
      this.LeftLeg.func_78785_a(f5);
      this.RightArm.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.RightArm.field_78795_f = -((float)((Math.PI / 2D) + (double)(MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.15F)));
      this.LeftArm.field_78795_f = -((float)((Math.PI / 2D) + (double)(MathHelper.func_76134_b((ageInTicks + 100.0F) * 0.1F) * (float)Math.PI * 0.15F)));
      this.RightLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
      this.LeftLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
   }
}
