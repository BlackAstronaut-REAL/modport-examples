package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDeviantZombie extends ModelBase {
   public ModelRenderer armr;
   public ModelRenderer legr;
   public ModelRenderer head;
   public ModelRenderer body;
   public ModelRenderer arml;
   public ModelRenderer legl;
   public ModelRenderer body2;
   public ModelRenderer body3;
   public ModelRenderer arml2;
   public ModelRenderer armr2;
   public ModelRenderer head2;

   public ModelDeviantZombie() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.arml2 = new ModelRenderer(this, 46, 28);
      this.arml2.field_78809_i = true;
      this.arml2.func_78793_a(5.0F, 2.0F, 0.5F);
      this.arml2.func_78790_a(2.0F, 10.0F, -2.0F, 1, 10, 4, 0.0F);
      this.body3 = new ModelRenderer(this, 36, 47);
      this.body3.func_78793_a(0.0F, 0.0F, 0.0F);
      this.body3.func_78790_a(-4.5F, 0.0F, -2.0F, 9, 12, 5, 0.0F);
      this.setRotateAngle(this.body3, 0.34906584F, 0.0F, 0.0F);
      this.armr2 = new ModelRenderer(this, 46, 28);
      this.armr2.func_78793_a(-5.0F, 2.0F, 0.5F);
      this.armr2.func_78790_a(-3.0F, 10.0F, -2.0F, 1, 10, 4, 0.0F);
      this.head2 = new ModelRenderer(this, 0, 46);
      this.head2.func_78793_a(0.0F, 1.0F, 0.0F);
      this.head2.func_78790_a(-4.5F, -8.5F, -4.5F, 9, 9, 9, 0.0F);
      this.legr = new ModelRenderer(this, 0, 16);
      this.legr.func_78793_a(-1.9F, 10.0F, 4.5F);
      this.legr.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 14, 4, 0.0F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 1.0F, 0.0F);
      this.head.func_78790_a(-4.0F, -8.0F, -4.0F, 8, 8, 8, 0.0F);
      this.legl = new ModelRenderer(this, 0, 16);
      this.legl.field_78809_i = true;
      this.legl.func_78793_a(1.9F, 10.0F, 4.5F);
      this.legl.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 14, 4, 0.0F);
      this.body = new ModelRenderer(this, 16, 16);
      this.body.func_78793_a(0.0F, 0.0F, 0.0F);
      this.body.func_78790_a(-4.0F, 0.0F, -2.0F, 8, 12, 4, 0.0F);
      this.setRotateAngle(this.body, 0.34906584F, 0.0F, 0.0F);
      this.armr = new ModelRenderer(this, 48, 0);
      this.armr.func_78793_a(-5.0F, 2.0F, 0.5F);
      this.armr.func_78790_a(-3.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F);
      this.body2 = new ModelRenderer(this, 27, 33);
      this.body2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.body2.func_78790_a(-2.0F, 0.0F, 2.0F, 4, 12, 2, 0.0F);
      this.setRotateAngle(this.body2, 0.34906584F, 0.0F, 0.0F);
      this.arml = new ModelRenderer(this, 48, 0);
      this.arml.field_78809_i = true;
      this.arml.func_78793_a(5.0F, 2.0F, 0.5F);
      this.arml.func_78790_a(-1.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.arml2.func_78785_a(f5);
      this.body3.func_78785_a(f5);
      this.armr2.func_78785_a(f5);
      this.head2.func_78785_a(f5);
      this.legr.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.legl.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.armr.func_78785_a(f5);
      this.body2.func_78785_a(f5);
      this.arml.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.head2.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head2.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.legr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
      this.legl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
      this.armr.field_78795_f = -((float)((Math.PI / 2D) + (double)(MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.15F)));
      this.armr2.field_78795_f = this.armr.field_78795_f;
      this.arml.field_78795_f = -((float)((Math.PI / 2D) + (double)(MathHelper.func_76134_b((ageInTicks + 100.0F) * 0.1F) * (float)Math.PI * 0.15F)));
      this.arml2.field_78795_f = this.arml.field_78795_f;
   }
}
