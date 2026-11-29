package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelGravhead extends ModelBase {
   public ModelRenderer legr;
   public ModelRenderer head;
   public ModelRenderer body;
   public ModelRenderer legl;
   public ModelRenderer headinside;
   public ModelRenderer ring1;
   public ModelRenderer ring2;
   public ModelRenderer ring3;

   public ModelGravhead() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.headinside = new ModelRenderer(this, 34, 0);
      this.headinside.func_78793_a(0.0F, 18.0F, 0.0F);
      this.headinside.func_78790_a(-3.5F, -25.5F, -3.5F, 7, 7, 7, 0.0F);
      this.ring1 = new ModelRenderer(this, 31, 32);
      this.ring1.func_78793_a(0.0F, 18.0F, 0.0F);
      this.ring1.func_78790_a(-4.0F, -16.0F, -4.0F, 8, 3, 8, 0.0F);
      this.legl = new ModelRenderer(this, 0, 16);
      this.legl.field_78809_i = true;
      this.legl.func_78793_a(1.9F, 18.0F, 0.1F);
      this.legl.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 6, 4, 0.0F);
      this.ring2 = new ModelRenderer(this, 31, 32);
      this.ring2.func_78793_a(0.0F, 18.0F, 0.0F);
      this.ring2.func_78790_a(-4.0F, -10.0F, -4.0F, 8, 3, 8, 0.0F);
      this.body = new ModelRenderer(this, 16, 16);
      this.body.func_78793_a(0.0F, 18.0F, 0.0F);
      this.body.func_78790_a(-2.0F, -18.0F, -2.0F, 4, 18, 4, 0.0F);
      this.legr = new ModelRenderer(this, 0, 16);
      this.legr.func_78793_a(-1.9F, 18.0F, 0.1F);
      this.legr.func_78790_a(-2.0F, 0.0F, -2.0F, 4, 6, 4, 0.0F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 18.0F, 0.0F);
      this.head.func_78790_a(-4.0F, -26.0F, -4.0F, 8, 8, 8, 0.0F);
      this.ring3 = new ModelRenderer(this, 31, 32);
      this.ring3.func_78793_a(0.0F, 18.0F, 0.0F);
      this.ring3.func_78790_a(-4.0F, -4.0F, -4.0F, 8, 3, 8, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.6F);
      this.headinside.func_78785_a(f5);
      GlStateManager.func_179084_k();
      this.ring1.func_78785_a(f5);
      this.legl.func_78785_a(f5);
      this.ring2.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.legr.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.ring3.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      float rotSpeed = 0.1F;
      this.legr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 1.4F * limbSwingAmount * 0.5F;
      this.legl.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount * 0.5F;
      if (ageInTicks % 100.0F < 30.0F) {
         rotSpeed = 1.0F;
         this.body.field_78796_g = ageInTicks;
         this.head.field_78796_g = ageInTicks;
         this.headinside.field_78796_g = ageInTicks;
         this.body.field_78795_f = 0.35F;
         this.head.field_78795_f = 0.35F;
         this.headinside.field_78795_f = 0.35F;
         this.ring1.field_78795_f = 0.35F;
         this.ring2.field_78795_f = 0.35F;
         this.ring3.field_78795_f = 0.35F;
      } else {
         this.body.field_78796_g = 0.0F;
         this.head.field_78796_g = 0.0F;
         this.headinside.field_78796_g = 0.0F;
         this.body.field_78795_f = 0.0F;
         this.head.field_78795_f = 0.0F;
         this.headinside.field_78795_f = 0.0F;
         this.ring1.field_78795_f = 0.0F;
         this.ring2.field_78795_f = 0.0F;
         this.ring3.field_78795_f = 0.0F;
      }

      this.ring1.field_78796_g = ageInTicks * rotSpeed;
      this.ring2.field_78796_g = ageInTicks * rotSpeed;
      this.ring3.field_78796_g = ageInTicks * rotSpeed;
   }
}
