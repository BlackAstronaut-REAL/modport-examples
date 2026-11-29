package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDeviantEnderman extends ModelBase {
   public ModelRenderer rightarm;
   public ModelRenderer rightleg;
   public ModelRenderer head;
   public ModelRenderer body;
   public ModelRenderer leftarm;
   public ModelRenderer leftleg;
   public ModelRenderer head2;
   public ModelRenderer body_1;
   public ModelRenderer crown;
   public ModelRenderer horn1;
   public ModelRenderer horn2;

   public ModelDeviantEnderman() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.leftarm = new ModelRenderer(this, 56, 0);
      this.leftarm.field_78809_i = true;
      this.leftarm.func_78793_a(5.0F, -12.0F, 0.0F);
      this.leftarm.func_78790_a(-1.0F, -2.0F, -1.0F, 2, 30, 2, 0.0F);
      this.setRotateAngle(this.leftarm, 0.0F, 0.0F, -0.10000736F);
      this.crown = new ModelRenderer(this, 14, 32);
      this.crown.func_78793_a(0.0F, -13.0F, -0.0F);
      this.crown.func_78790_a(-4.0F, -11.0F, -4.0F, 8, 3, 8, 0.0F);
      this.body = new ModelRenderer(this, 65, 0);
      this.body.func_78793_a(0.0F, -14.0F, -0.0F);
      this.body.func_78790_a(-3.0F, 0.0F, 0.0F, 6, 29, 12, 0.0F);
      this.body_1 = new ModelRenderer(this, 32, 16);
      this.body_1.func_78793_a(0.0F, -14.0F, -0.0F);
      this.body_1.func_78790_a(-4.0F, 0.0F, -2.0F, 8, 12, 4, 0.0F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, -13.0F, -0.0F);
      this.head.func_78790_a(-4.0F, -8.0F, -4.0F, 8, 8, 8, 0.0F);
      this.horn1 = new ModelRenderer(this, 0, 34);
      this.horn1.func_78793_a(0.0F, -13.0F, -0.0F);
      this.horn1.func_78790_a(-5.0F, -12.0F, -2.0F, 3, 6, 3, 0.0F);
      this.head2 = new ModelRenderer(this, 0, 16);
      this.head2.func_78793_a(0.0F, -13.0F, -0.0F);
      this.head2.func_78790_a(-4.0F, -8.0F, -4.0F, 8, 8, 8, -0.5F);
      this.rightarm = new ModelRenderer(this, 56, 0);
      this.rightarm.func_78793_a(-5.0F, -12.0F, 0.0F);
      this.rightarm.func_78790_a(-1.0F, -2.0F, -1.0F, 2, 30, 2, 0.0F);
      this.setRotateAngle(this.rightarm, 0.0F, 0.0F, 0.10000736F);
      this.rightleg = new ModelRenderer(this, 56, 0);
      this.rightleg.func_78793_a(-2.0F, -5.0F, 0.0F);
      this.rightleg.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 30, 2, 0.0F);
      this.leftleg = new ModelRenderer(this, 56, 0);
      this.leftleg.field_78809_i = true;
      this.leftleg.func_78793_a(2.0F, -5.0F, 0.0F);
      this.leftleg.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 30, 2, 0.0F);
      this.horn2 = new ModelRenderer(this, 0, 34);
      this.horn2.func_78793_a(0.0F, -13.0F, -0.0F);
      this.horn2.func_78790_a(2.0F, -12.0F, -2.0F, 3, 6, 3, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.leftarm.func_78785_a(f5);
      this.crown.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.body_1.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.horn1.func_78785_a(f5);
      this.head2.func_78785_a(f5);
      this.rightarm.func_78785_a(f5);
      this.rightleg.func_78785_a(f5);
      this.leftleg.func_78785_a(f5);
      this.horn2.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.crown.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.crown.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.horn1.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.horn1.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.horn2.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.horn2.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.rightleg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
      this.leftleg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
      this.rightarm.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 2.0F * limbSwingAmount * 0.5F;
      this.leftarm.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 2.0F * limbSwingAmount * 0.5F;
      this.body.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.05F + 0.3F;
   }
}
