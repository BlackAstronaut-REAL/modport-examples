package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelFlapper extends ModelBase {
   public ModelRenderer body;
   public ModelRenderer wingL;
   public ModelRenderer wingR;
   public ModelRenderer head;
   public ModelRenderer head2;
   public ModelRenderer body2;
   public ModelRenderer body3;

   public ModelFlapper() {
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.head = new ModelRenderer(this, 0, 22);
      this.head.func_78793_a(0.0F, 17.0F, -3.5F);
      this.head.func_78790_a(-3.0F, -3.0F, -1.0F, 6, 6, 2, 0.0F);
      this.wingL = new ModelRenderer(this, 0, 13);
      this.wingL.func_78793_a(3.5F, 14.5F, 1.0F);
      this.wingL.func_78790_a(0.0F, 0.0F, -3.5F, 16, 1, 7, 0.0F);
      this.wingR = new ModelRenderer(this, 0, 13);
      this.wingR.field_78809_i = true;
      this.wingR.func_78793_a(-3.3F, 14.5F, 1.0F);
      this.wingR.func_78790_a(-16.0F, 0.0F, -3.5F, 16, 1, 7, 0.0F);
      this.body2 = new ModelRenderer(this, 48, 0);
      this.body2.func_78793_a(0.0F, 11.0F, -1.5F);
      this.body2.func_78790_a(-1.5F, 0.0F, -1.5F, 3, 4, 3, 0.0F);
      this.body = new ModelRenderer(this, 0, 0);
      this.body.func_78793_a(0.0F, 15.0F, -3.0F);
      this.body.func_78790_a(-4.0F, 0.0F, 0.0F, 8, 4, 8, 0.0F);
      this.head2 = new ModelRenderer(this, 18, 22);
      this.head2.func_78793_a(0.0F, 17.0F, -3.5F);
      this.head2.func_78790_a(-3.0F, -3.0F, -4.0F, 6, 6, 3, 0.0F);
      this.body3 = new ModelRenderer(this, 48, 0);
      this.body3.func_78793_a(0.0F, 12.0F, 2.5F);
      this.body3.func_78790_a(-1.5F, 0.0F, -1.5F, 3, 4, 3, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.head.func_78785_a(f5);
      this.wingL.func_78785_a(f5);
      this.wingR.func_78785_a(f5);
      this.body2.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.head2.func_78785_a(f5);
      this.body3.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.wingL.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.3F) * (float)Math.PI * 0.35F;
      this.wingR.field_78808_h = -this.wingL.field_78808_h;
   }
}
