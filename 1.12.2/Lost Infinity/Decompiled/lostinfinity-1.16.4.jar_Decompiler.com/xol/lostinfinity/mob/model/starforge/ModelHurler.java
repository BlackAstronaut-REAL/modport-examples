package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelHurler extends ModelBase {
   public ModelRenderer legr;
   public ModelRenderer head;
   public ModelRenderer legl;
   public ModelRenderer head2;
   public ModelRenderer head3;
   public ModelRenderer head4;
   public ModelRenderer legr2;
   public ModelRenderer legl2;
   public ModelRenderer headfin1;
   public ModelRenderer headfin2;
   public ModelRenderer headfin3;
   public ModelRenderer headfin4;

   public ModelHurler() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.head2 = new ModelRenderer(this, 0, 21);
      this.head2.func_78793_a(0.0F, 13.5F, 4.5F);
      this.head2.func_78790_a(-5.0F, -16.0F, 1.5F, 10, 7, 6, 0.0F);
      this.setRotateAngle(this.head2, ((float)Math.PI / 4F), 0.0F, 0.0F);
      this.legr2 = new ModelRenderer(this, 25, 46);
      this.legr2.func_78793_a(-6.5F, 12.0F, 5.0F);
      this.legr2.func_78790_a(-1.5F, 7.0F, -5.0F, 3, 5, 2, 0.0F);
      this.head4 = new ModelRenderer(this, 22, 35);
      this.head4.func_78793_a(0.0F, 13.5F, 4.5F);
      this.head4.func_78790_a(-2.5F, -21.5F, 5.5F, 5, 3, 5, 0.0F);
      this.setRotateAngle(this.head4, ((float)Math.PI / 3F), 0.0F, 0.0F);
      this.legr = new ModelRenderer(this, 0, 46);
      this.legr.func_78793_a(-6.5F, 12.0F, 5.0F);
      this.legr.func_78790_a(-3.0F, 0.0F, -3.0F, 6, 12, 6, 0.0F);
      this.headfin3 = new ModelRenderer(this, 44, 21);
      this.headfin3.func_78793_a(0.0F, 13.5F, 4.5F);
      this.headfin3.func_78790_a(-5.0F, -16.0F, 7.5F, 1, 7, 4, 0.0F);
      this.setRotateAngle(this.headfin3, ((float)Math.PI / 4F), 0.0F, 0.0F);
      this.head3 = new ModelRenderer(this, 0, 35);
      this.head3.func_78793_a(0.0F, 13.5F, 4.5F);
      this.head3.func_78790_a(-2.5F, -18.5F, 5.5F, 5, 5, 5, 0.0F);
      this.setRotateAngle(this.head3, ((float)Math.PI / 3F), 0.0F, 0.0F);
      this.legl2 = new ModelRenderer(this, 25, 46);
      this.legl2.field_78809_i = true;
      this.legl2.func_78793_a(6.5F, 12.0F, 5.0F);
      this.legl2.func_78790_a(-1.5F, 7.0F, -5.0F, 3, 5, 2, 0.0F);
      this.legl = new ModelRenderer(this, 0, 46);
      this.legl.field_78809_i = true;
      this.legl.func_78793_a(6.5F, 12.0F, 5.0F);
      this.legl.func_78790_a(-3.0F, 0.0F, -3.0F, 6, 12, 6, 0.0F);
      this.headfin4 = new ModelRenderer(this, 44, 21);
      this.headfin4.field_78809_i = true;
      this.headfin4.func_78793_a(0.0F, 13.5F, 4.5F);
      this.headfin4.func_78790_a(4.0F, -16.0F, 7.5F, 1, 7, 4, 0.0F);
      this.setRotateAngle(this.headfin4, ((float)Math.PI / 4F), 0.0F, 0.0F);
      this.headfin2 = new ModelRenderer(this, 47, 0);
      this.headfin2.field_78809_i = true;
      this.headfin2.func_78793_a(0.0F, 13.5F, 4.5F);
      this.headfin2.func_78790_a(6.0F, -12.0F, 4.0F, 1, 12, 5, 0.0F);
      this.setRotateAngle(this.headfin2, 0.34906584F, 0.0F, 0.0F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 13.5F, 4.5F);
      this.head.func_78790_a(-7.0F, -12.0F, -4.0F, 14, 12, 8, 0.0F);
      this.setRotateAngle(this.head, 0.34906584F, 0.0F, 0.0F);
      this.headfin1 = new ModelRenderer(this, 47, 0);
      this.headfin1.func_78793_a(0.0F, 13.5F, 4.5F);
      this.headfin1.func_78790_a(-7.0F, -12.0F, 4.0F, 1, 12, 5, 0.0F);
      this.setRotateAngle(this.headfin1, 0.34906584F, 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.head2.func_78785_a(f5);
      this.legr2.func_78785_a(f5);
      this.head4.func_78785_a(f5);
      this.legr.func_78785_a(f5);
      this.headfin3.func_78785_a(f5);
      this.head3.func_78785_a(f5);
      this.legl2.func_78785_a(f5);
      this.legl.func_78785_a(f5);
      this.headfin4.func_78785_a(f5);
      this.headfin2.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.headfin1.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.legr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
      this.legl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
      this.legr2.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
      this.legl2.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
      this.head.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.15F) * 0.2F + 0.34906584F;
      this.headfin1.field_78795_f = this.head.field_78795_f;
      this.headfin2.field_78795_f = this.head.field_78795_f;
      this.head2.field_78795_f = this.head.field_78795_f + 0.43633F;
      this.headfin3.field_78795_f = this.head2.field_78795_f;
      this.headfin4.field_78795_f = this.head2.field_78795_f;
      this.head3.field_78795_f = this.head2.field_78795_f + 0.2618F;
      this.head4.field_78795_f = this.head3.field_78795_f;
   }
}
