package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDeviantSkeleton extends ModelBase {
   public ModelRenderer rightarm;
   public ModelRenderer rightleg;
   public ModelRenderer head;
   public ModelRenderer leftarm;
   public ModelRenderer leftleg;
   public ModelRenderer leftarmt;
   public ModelRenderer rightarmt;
   public ModelRenderer leftarmb;
   public ModelRenderer rightarmb;
   public ModelRenderer body;
   public ModelRenderer spinebase;
   public ModelRenderer spine;
   public ModelRenderer spine2;
   public ModelRenderer spine3;
   public ModelRenderer spine4;
   public ModelRenderer staff1;
   public ModelRenderer staff2;

   public ModelDeviantSkeleton() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.rightarmt = new ModelRenderer(this, 40, 0);
      this.rightarmt.func_78793_a(-6.0F, 2.0F, 0.0F);
      this.rightarmt.func_78790_a(-4.0F, -2.0F, -3.0F, 6, 6, 6, 0.0F);
      this.setRotateAngle(this.rightarmt, 0.0F, 0.0F, 0.10000736F);
      this.spine4 = new ModelRenderer(this, 26, 34);
      this.spine4.field_78809_i = true;
      this.spine4.func_78793_a(-3.0F, 2.0F, 7.0F);
      this.spine4.func_78790_a(-1.5F, -14.0F, -2.0F, 1, 8, 4, 0.0F);
      this.setRotateAngle(this.spine4, 0.61086524F, 0.61086524F, 0.0F);
      this.rightleg = new ModelRenderer(this, 0, 16);
      this.rightleg.func_78793_a(-2.0F, 12.0F, 0.1F);
      this.rightleg.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 12, 2, 0.0F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 0.0F, 0.0F);
      this.head.func_78790_a(-4.0F, -8.0F, -4.0F, 8, 8, 8, 0.0F);
      this.leftarmt = new ModelRenderer(this, 40, 0);
      this.leftarmt.field_78809_i = true;
      this.leftarmt.func_78793_a(6.0F, 2.0F, 0.0F);
      this.leftarmt.func_78790_a(-2.0F, -2.0F, -3.0F, 6, 6, 6, 0.0F);
      this.setRotateAngle(this.leftarmt, 0.0F, 0.0F, -0.10000736F);
      this.body = new ModelRenderer(this, 16, 16);
      this.body.func_78793_a(0.0F, 0.0F, 0.0F);
      this.body.func_78790_a(-4.0F, 0.0F, -2.0F, 8, 12, 4, 0.0F);
      this.rightarmb = new ModelRenderer(this, 50, 16);
      this.rightarmb.func_78793_a(-6.0F, 2.0F, 0.0F);
      this.rightarmb.func_78790_a(-3.0F, 4.0F, -1.0F, 1, 8, 2, 0.0F);
      this.setRotateAngle(this.rightarmb, 0.0F, 0.0F, 0.10000736F);
      this.staff2 = new ModelRenderer(this, 35, 48);
      this.staff2.func_78793_a(-6.0F, 2.0F, 0.0F);
      this.staff2.func_78790_a(-3.0F, -9.0F, -12.0F, 6, 6, 6, 0.0F);
      this.setRotateAngle(this.staff2, 0.61086524F, 0.0F, 0.10000736F);
      this.leftarmb = new ModelRenderer(this, 50, 16);
      this.leftarmb.field_78809_i = true;
      this.leftarmb.func_78793_a(6.0F, 2.0F, 0.0F);
      this.leftarmb.func_78790_a(2.0F, 4.0F, -1.0F, 1, 8, 2, 0.0F);
      this.setRotateAngle(this.leftarmb, 0.0F, 0.0F, -0.10000736F);
      this.leftarm = new ModelRenderer(this, 40, 16);
      this.leftarm.field_78809_i = true;
      this.leftarm.func_78793_a(6.0F, 2.0F, 0.0F);
      this.leftarm.func_78790_a(-1.0F, 4.0F, -1.0F, 2, 12, 2, 0.0F);
      this.setRotateAngle(this.leftarm, 0.0F, 0.0F, -0.10000736F);
      this.spine = new ModelRenderer(this, 40, 34);
      this.spine.func_78793_a(3.0F, 2.0F, 7.0F);
      this.spine.func_78790_a(-1.5F, -6.0F, -2.0F, 3, 8, 4, 0.0F);
      this.setRotateAngle(this.spine, 0.61086524F, -0.61086524F, 0.0F);
      this.spine3 = new ModelRenderer(this, 40, 34);
      this.spine3.func_78793_a(-3.0F, 2.0F, 7.0F);
      this.spine3.func_78790_a(-1.5F, -6.0F, -2.0F, 3, 8, 4, 0.0F);
      this.setRotateAngle(this.spine3, 0.61086524F, 0.61086524F, 0.0F);
      this.spinebase = new ModelRenderer(this, 0, 34);
      this.spinebase.func_78793_a(0.0F, 0.5F, 5.0F);
      this.spinebase.func_78790_a(-3.0F, 0.0F, -2.0F, 6, 11, 6, 0.0F);
      this.rightarm = new ModelRenderer(this, 40, 16);
      this.rightarm.func_78793_a(-6.0F, 2.0F, 0.0F);
      this.rightarm.func_78790_a(-1.0F, 4.0F, -1.0F, 2, 12, 2, 0.0F);
      this.setRotateAngle(this.rightarm, 0.0F, 0.0F, 0.10000736F);
      this.spine2 = new ModelRenderer(this, 26, 34);
      this.spine2.func_78793_a(3.0F, 2.0F, 7.0F);
      this.spine2.func_78790_a(0.5F, -14.0F, -2.0F, 1, 8, 4, 0.0F);
      this.setRotateAngle(this.spine2, 0.61086524F, -0.61086524F, 0.0F);
      this.staff1 = new ModelRenderer(this, 58, 23);
      this.staff1.func_78793_a(-6.0F, 2.0F, 0.0F);
      this.staff1.func_78790_a(-0.5F, -3.0F, -9.0F, 1, 18, 1, 0.0F);
      this.setRotateAngle(this.staff1, 0.61086524F, 0.0F, 0.10000736F);
      this.leftleg = new ModelRenderer(this, 0, 16);
      this.leftleg.field_78809_i = true;
      this.leftleg.func_78793_a(2.0F, 12.0F, 0.1F);
      this.leftleg.func_78790_a(-1.0F, 0.0F, -1.0F, 2, 12, 2, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.rightarmt.func_78785_a(f5);
      this.spine4.func_78785_a(f5);
      this.rightleg.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.leftarmt.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.rightarmb.func_78785_a(f5);
      this.staff2.func_78785_a(f5);
      this.leftarmb.func_78785_a(f5);
      this.leftarm.func_78785_a(f5);
      this.spine.func_78785_a(f5);
      this.spine3.func_78785_a(f5);
      this.spinebase.func_78785_a(f5);
      this.rightarm.func_78785_a(f5);
      this.spine2.func_78785_a(f5);
      this.staff1.func_78785_a(f5);
      this.leftleg.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.rightleg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
      this.leftleg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
   }
}
