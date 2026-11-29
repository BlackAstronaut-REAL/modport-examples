package xol.lostinfinity.mob.model.contest;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelBloodhunter extends ModelBase {
   private final ModelRenderer bipedHead;
   private final ModelRenderer jaw_bottom;
   private final ModelRenderer bipedBody;
   private final ModelRenderer tail;
   private final ModelRenderer bipedRightLeg;
   private final ModelRenderer right_foot_bone;
   private final ModelRenderer bipedLeftLeg;
   private final ModelRenderer left_foot_bone;

   public ModelBloodhunter() {
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.bipedHead = new ModelRenderer(this);
      this.bipedHead.func_78793_a(0.0F, 8.0F, -2.0F);
      this.bipedHead.field_78804_l.add(new ModelBox(this.bipedHead, 0, 0, -4.5F, -6.0F, -5.0F, 9, 6, 10, 0.1F, false));
      this.bipedHead.field_78804_l.add(new ModelBox(this.bipedHead, 40, 11, -2.5F, -5.0F, -5.5F, 5, 3, 1, 0.1F, false));
      this.bipedHead.field_78804_l.add(new ModelBox(this.bipedHead, 0, 0, -4.0F, -0.5F, -5.25F, 1, 2, 1, -0.25F, false));
      this.bipedHead.field_78804_l.add(new ModelBox(this.bipedHead, 0, 0, -3.0F, -0.5F, -5.25F, 1, 2, 1, -0.25F, false));
      this.bipedHead.field_78804_l.add(new ModelBox(this.bipedHead, 0, 0, 3.0F, -0.5F, -5.25F, 1, 2, 1, -0.25F, false));
      this.bipedHead.field_78804_l.add(new ModelBox(this.bipedHead, 0, 0, 2.0F, -0.5F, -5.25F, 1, 2, 1, -0.25F, false));
      this.bipedHead.field_78804_l.add(new ModelBox(this.bipedHead, 0, 0, 0.0F, -0.5F, -5.25F, 1, 2, 1, -0.25F, false));
      this.bipedHead.field_78804_l.add(new ModelBox(this.bipedHead, 0, 0, -1.0F, -0.5F, -5.25F, 1, 2, 1, -0.25F, false));
      this.bipedHead.field_78804_l.add(new ModelBox(this.bipedHead, 0, 0, -2.0F, -0.5F, -5.25F, 1, 2, 1, -0.25F, false));
      this.bipedHead.field_78804_l.add(new ModelBox(this.bipedHead, 0, 0, 1.0F, -0.5F, -5.25F, 1, 2, 1, -0.25F, false));
      this.jaw_bottom = new ModelRenderer(this);
      this.jaw_bottom.func_78793_a(0.0F, 1.0F, -2.0F);
      this.bipedHead.func_78792_a(this.jaw_bottom);
      this.setRotationAngle(this.jaw_bottom, 0.829F, 0.0F, 0.0F);
      this.jaw_bottom.field_78804_l.add(new ModelBox(this.jaw_bottom, 29, 3, -4.5F, -1.0F, -3.5F, 9, 2, 5, 0.0F, false));
      this.jaw_bottom.field_78804_l.add(new ModelBox(this.jaw_bottom, 29, 3, 3.5F, -2.5F, -3.5F, 1, 2, 1, -0.25F, false));
      this.jaw_bottom.field_78804_l.add(new ModelBox(this.jaw_bottom, 29, 3, 2.5F, -2.5F, -3.5F, 1, 2, 1, -0.25F, false));
      this.jaw_bottom.field_78804_l.add(new ModelBox(this.jaw_bottom, 29, 3, 1.5F, -2.5F, -3.5F, 1, 2, 1, -0.25F, false));
      this.jaw_bottom.field_78804_l.add(new ModelBox(this.jaw_bottom, 29, 3, -4.5F, -2.5F, -3.5F, 1, 2, 1, -0.25F, false));
      this.jaw_bottom.field_78804_l.add(new ModelBox(this.jaw_bottom, 29, 3, -3.5F, -2.5F, -3.5F, 1, 2, 1, -0.25F, false));
      this.jaw_bottom.field_78804_l.add(new ModelBox(this.jaw_bottom, 29, 3, -2.5F, -2.5F, -3.5F, 1, 2, 1, -0.25F, false));
      this.jaw_bottom.field_78804_l.add(new ModelBox(this.jaw_bottom, 29, 3, -1.5F, -2.5F, -3.5F, 1, 2, 1, -0.25F, false));
      this.jaw_bottom.field_78804_l.add(new ModelBox(this.jaw_bottom, 29, 3, 0.5F, -2.5F, -3.5F, 1, 2, 1, -0.25F, false));
      this.jaw_bottom.field_78804_l.add(new ModelBox(this.jaw_bottom, 29, 3, -0.5F, -2.5F, -3.5F, 1, 2, 1, -0.25F, false));
      this.bipedBody = new ModelRenderer(this);
      this.bipedBody.func_78793_a(0.0F, 0.0F, 0.0F);
      this.bipedBody.field_78804_l.add(new ModelBox(this.bipedBody, 18, 16, -4.0F, 8.0F, -4.0F, 8, 8, 8, 0.0F, false));
      this.tail = new ModelRenderer(this);
      this.tail.func_78793_a(0.0F, 11.5F, 4.5F);
      this.bipedBody.func_78792_a(this.tail);
      this.setRotationAngle(this.tail, 0.3491F, 0.0F, 0.0F);
      this.tail.field_78804_l.add(new ModelBox(this.tail, 51, 22, -2.0F, -0.5F, -1.5F, 4, 9, 1, 0.0F, false));
      this.tail.field_78804_l.add(new ModelBox(this.tail, 54, 16, 1.0F, 8.5F, -1.5F, 1, 3, 1, 0.0F, false));
      this.tail.field_78804_l.add(new ModelBox(this.tail, 54, 16, -2.0F, 8.5F, -1.5F, 1, 3, 1, 0.0F, false));
      this.bipedRightLeg = new ModelRenderer(this);
      this.bipedRightLeg.func_78793_a(-1.9F, 12.0F, 0.0F);
      this.bipedRightLeg.field_78804_l.add(new ModelBox(this.bipedRightLeg, 1, 17, -3.1F, 3.0F, -2.0F, 4, 9, 4, 0.0F, false));
      this.right_foot_bone = new ModelRenderer(this);
      this.right_foot_bone.func_78793_a(0.9F, 12.0F, 0.0F);
      this.bipedRightLeg.func_78792_a(this.right_foot_bone);
      this.right_foot_bone.field_78804_l.add(new ModelBox(this.right_foot_bone, 14, 17, -1.5F, -4.0F, -4.0F, 1, 1, 2, 0.0F, true));
      this.right_foot_bone.field_78804_l.add(new ModelBox(this.right_foot_bone, 1, 17, -1.5F, -3.0F, -4.0F, 1, 2, 1, 0.0F, true));
      this.right_foot_bone.field_78804_l.add(new ModelBox(this.right_foot_bone, 1, 17, -3.5F, -2.0F, -4.0F, 1, 2, 1, 0.0F, true));
      this.right_foot_bone.field_78804_l.add(new ModelBox(this.right_foot_bone, 14, 17, -3.5F, -3.0F, -4.0F, 1, 1, 2, 0.0F, true));
      this.bipedLeftLeg = new ModelRenderer(this);
      this.bipedLeftLeg.func_78793_a(2.9F, 12.0F, 0.0F);
      this.bipedLeftLeg.field_78804_l.add(new ModelBox(this.bipedLeftLeg, 1, 17, -1.9F, 3.0F, -2.0F, 4, 9, 4, 0.0F, false));
      this.left_foot_bone = new ModelRenderer(this);
      this.left_foot_bone.func_78793_a(-1.9F, 12.0F, 0.0F);
      this.bipedLeftLeg.func_78792_a(this.left_foot_bone);
      this.left_foot_bone.field_78804_l.add(new ModelBox(this.left_foot_bone, 14, 17, 0.5F, -4.0F, -4.0F, 1, 1, 2, 0.0F, false));
      this.left_foot_bone.field_78804_l.add(new ModelBox(this.left_foot_bone, 1, 17, 0.5F, -3.0F, -4.0F, 1, 2, 1, 0.0F, false));
      this.left_foot_bone.field_78804_l.add(new ModelBox(this.left_foot_bone, 1, 17, 2.5F, -2.0F, -4.0F, 1, 2, 1, 0.0F, false));
      this.left_foot_bone.field_78804_l.add(new ModelBox(this.left_foot_bone, 14, 17, 2.5F, -3.0F, -4.0F, 1, 1, 2, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.bipedHead.func_78785_a(f5);
      this.bipedBody.func_78785_a(f5);
      this.bipedRightLeg.func_78785_a(f5);
      this.bipedLeftLeg.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.bipedHead.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.bipedHead.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.jaw_bottom.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.2F) * 0.35F + 0.4F;
      this.tail.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.1F) * 0.25F + 0.3491F;
      this.bipedRightLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
      this.bipedLeftLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
   }
}
