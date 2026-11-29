package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDeviantSkyworm extends ModelBase {
   public ModelRenderer s1;
   public ModelRenderer b1;
   public ModelRenderer b2;
   public ModelRenderer b3;
   public ModelRenderer s2;
   public ModelRenderer tailfin1;
   public ModelRenderer tailfin2;
   public ModelRenderer b1finl;
   public ModelRenderer b1finr;
   public ModelRenderer b2finl;
   public ModelRenderer b2finr;
   public ModelRenderer head;
   public ModelRenderer head2;
   public ModelRenderer head3;

   public ModelDeviantSkyworm() {
      this.field_78090_t = 128;
      this.field_78089_u = 32;
      this.b3 = new ModelRenderer(this, 69, 0);
      this.b3.func_78793_a(0.0F, 15.0F, 0.0F);
      this.b3.func_78790_a(-5.0F, -5.0F, 36.0F, 10, 10, 10, 0.0F);
      this.b1finl = new ModelRenderer(this, 40, 21);
      this.b1finl.func_78793_a(0.0F, 15.0F, 0.0F);
      this.b1finl.func_78790_a(5.0F, 0.0F, 0.0F, 10, 1, 10, 0.0F);
      this.head = new ModelRenderer(this, 85, 20);
      this.head.func_78793_a(0.0F, 15.0F, 0.0F);
      this.head.func_78790_a(-3.0F, -3.0F, -6.0F, 6, 6, 6, 0.0F);
      this.b1finr = new ModelRenderer(this, 40, 21);
      this.b1finr.field_78809_i = true;
      this.b1finr.func_78793_a(0.0F, 15.0F, 0.0F);
      this.b1finr.func_78790_a(-15.0F, 0.0F, 0.0F, 10, 1, 10, 0.0F);
      this.tailfin1 = new ModelRenderer(this, 0, 21);
      this.tailfin1.func_78793_a(0.0F, 13.0F, 46.0F);
      this.tailfin1.func_78790_a(-5.0F, 0.0F, 0.0F, 10, 1, 10, 0.0F);
      this.head2 = new ModelRenderer(this, 85, 21);
      this.head2.func_78793_a(0.0F, 15.0F, 0.0F);
      this.head2.func_78790_a(-2.0F, 3.0F, -6.0F, 1, 3, 1, 0.0F);
      this.b1 = new ModelRenderer(this, 0, 0);
      this.b1.func_78793_a(0.0F, 15.0F, 0.0F);
      this.b1.func_78790_a(-5.0F, -5.0F, 0.0F, 10, 10, 10, 0.0F);
      this.b2finl = new ModelRenderer(this, 40, 21);
      this.b2finl.func_78793_a(0.0F, 15.0F, 0.0F);
      this.b2finl.func_78790_a(5.0F, 0.0F, 18.0F, 10, 1, 10, 0.0F);
      this.tailfin2 = new ModelRenderer(this, 0, 21);
      this.tailfin2.func_78793_a(0.0F, 16.0F, 46.0F);
      this.tailfin2.func_78790_a(-5.0F, 0.0F, 0.0F, 10, 1, 10, 0.0F);
      this.head3 = new ModelRenderer(this, 85, 21);
      this.head3.func_78793_a(0.0F, 15.0F, 0.0F);
      this.head3.func_78790_a(1.0F, 3.0F, -6.0F, 1, 3, 1, 0.0F);
      this.b2 = new ModelRenderer(this, 0, 0);
      this.b2.func_78793_a(0.0F, 15.0F, 0.0F);
      this.b2.func_78790_a(-5.0F, -5.0F, 18.0F, 10, 10, 10, 0.0F);
      this.s1 = new ModelRenderer(this, 40, 0);
      this.s1.func_78793_a(0.0F, 15.0F, 0.0F);
      this.s1.func_78790_a(-3.0F, -3.0F, 10.0F, 6, 6, 8, 0.0F);
      this.s2 = new ModelRenderer(this, 40, 0);
      this.s2.func_78793_a(0.0F, 15.0F, 0.0F);
      this.s2.func_78790_a(-3.0F, -3.0F, 28.0F, 6, 6, 8, 0.0F);
      this.b2finr = new ModelRenderer(this, 40, 21);
      this.b2finr.field_78809_i = true;
      this.b2finr.func_78793_a(0.0F, 15.0F, 0.0F);
      this.b2finr.func_78790_a(-15.0F, 0.0F, 18.0F, 10, 1, 10, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.head2.func_78785_a(f5);
      this.b2finr.func_78785_a(f5);
      this.head3.func_78785_a(f5);
      this.tailfin1.func_78785_a(f5);
      this.b2.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.s2.func_78785_a(f5);
      this.b3.func_78785_a(f5);
      this.b1.func_78785_a(f5);
      this.tailfin2.func_78785_a(f5);
      this.b1finr.func_78785_a(f5);
      this.b1finl.func_78785_a(f5);
      this.s1.func_78785_a(f5);
      this.b2finl.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.b1.field_78808_h = ageInTicks * -0.05F;
      this.s1.field_78808_h = ageInTicks * -0.05F;
      this.b1finr.field_78808_h = ageInTicks * -0.05F;
      this.b1finl.field_78808_h = ageInTicks * -0.05F;
      this.b2.field_78808_h = ageInTicks * 0.05F;
      this.s2.field_78808_h = ageInTicks * 0.05F;
      this.b2finr.field_78808_h = ageInTicks * 0.05F;
      this.b2finl.field_78808_h = ageInTicks * 0.05F;
      this.tailfin1.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.15F;
      this.tailfin2.field_78795_f = this.tailfin1.field_78795_f;
   }
}
