package xol.lostinfinity.mob.model.labyrinth;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.labyrinth.EntityClinger;

public class ModelClinger extends ModelBase {
   public ModelRenderer head;
   public ModelRenderer arm_t1;
   public ModelRenderer arm_r1;
   public ModelRenderer arm_r3;
   public ModelRenderer arm_l1;
   public ModelRenderer arm_l3;
   public ModelRenderer eye1;
   public ModelRenderer eye2;
   public ModelRenderer eye3;
   public ModelRenderer eye4;
   public ModelRenderer arm_t2;
   public ModelRenderer arm_r2;
   public ModelRenderer arm_r4;
   public ModelRenderer arm_l2;
   public ModelRenderer arm_l4;

   public ModelClinger() {
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.arm_r4 = new ModelRenderer(this, 15, 17);
      this.arm_r4.func_78793_a(0.0F, 0.0F, 0.0F);
      this.arm_r4.func_78790_a(-1.0F, -8.5F, 2.0F, 2, 4, 2, 0.0F);
      this.setRotateAngle(this.arm_r4, ((float)Math.PI / 6F), 0.0F, 0.0F);
      this.eye4 = new ModelRenderer(this, 32, 0);
      this.eye4.func_78793_a(0.0F, 14.0F, 0.0F);
      this.eye4.func_78790_a(1.0F, -1.5F, -4.5F, 3, 3, 1, -0.4F);
      this.arm_r1 = new ModelRenderer(this, 0, 17);
      this.arm_r1.func_78793_a(4.0F, 11.0F, -1.0F);
      this.arm_r1.func_78790_a(-1.5F, -6.0F, -1.5F, 3, 8, 3, 0.0F);
      this.setRotateAngle(this.arm_r1, ((float)Math.PI / 6F), 0.0F, ((float)Math.PI / 3F));
      this.arm_l2 = new ModelRenderer(this, 15, 17);
      this.arm_l2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.arm_l2.func_78790_a(-1.0F, -8.5F, 2.0F, 2, 4, 2, 0.0F);
      this.setRotateAngle(this.arm_l2, ((float)Math.PI / 6F), 0.0F, 0.0F);
      this.arm_l1 = new ModelRenderer(this, 0, 17);
      this.arm_l1.func_78793_a(-4.0F, 11.0F, -1.0F);
      this.arm_l1.func_78790_a(-1.5F, -6.0F, -1.5F, 3, 8, 3, 0.0F);
      this.setRotateAngle(this.arm_l1, ((float)Math.PI / 6F), 0.0F, (-(float)Math.PI / 3F));
      this.arm_l3 = new ModelRenderer(this, 0, 17);
      this.arm_l3.func_78793_a(-4.0F, 15.5F, -1.0F);
      this.arm_l3.func_78790_a(-1.5F, -6.0F, -1.5F, 3, 8, 3, 0.0F);
      this.setRotateAngle(this.arm_l3, ((float)Math.PI / 6F), 0.0F, -2.0943952F);
      this.eye3 = new ModelRenderer(this, 32, 0);
      this.eye3.func_78793_a(0.0F, 14.0F, 0.0F);
      this.eye3.func_78790_a(-4.0F, -1.5F, -4.5F, 3, 3, 1, -0.4F);
      this.arm_r2 = new ModelRenderer(this, 15, 17);
      this.arm_r2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.arm_r2.func_78790_a(-1.0F, -8.5F, 2.0F, 2, 4, 2, 0.0F);
      this.setRotateAngle(this.arm_r2, ((float)Math.PI / 6F), 0.0F, 0.0F);
      this.arm_t1 = new ModelRenderer(this, 0, 17);
      this.arm_t1.func_78793_a(0.0F, 9.5F, -1.0F);
      this.arm_t1.func_78790_a(-1.5F, -6.0F, -1.5F, 3, 8, 3, 0.0F);
      this.setRotateAngle(this.arm_t1, ((float)Math.PI / 6F), 0.0F, 0.0F);
      this.arm_l4 = new ModelRenderer(this, 15, 17);
      this.arm_l4.func_78793_a(0.0F, 0.0F, 0.0F);
      this.arm_l4.func_78790_a(-1.0F, -8.5F, 2.0F, 2, 4, 2, 0.0F);
      this.setRotateAngle(this.arm_l4, ((float)Math.PI / 6F), 0.0F, 0.0F);
      this.eye1 = new ModelRenderer(this, 32, 0);
      this.eye1.func_78793_a(0.0F, 14.0F, 0.0F);
      this.eye1.func_78790_a(-1.5F, -4.0F, -4.5F, 3, 3, 1, -0.4F);
      this.arm_r3 = new ModelRenderer(this, 0, 17);
      this.arm_r3.func_78793_a(4.0F, 15.5F, -1.0F);
      this.arm_r3.func_78790_a(-1.5F, -6.0F, -1.5F, 3, 8, 3, 0.0F);
      this.setRotateAngle(this.arm_r3, ((float)Math.PI / 6F), 0.0F, 2.0943952F);
      this.arm_t2 = new ModelRenderer(this, 15, 17);
      this.arm_t2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.arm_t2.func_78790_a(-1.0F, -8.5F, 2.0F, 2, 4, 2, 0.0F);
      this.setRotateAngle(this.arm_t2, ((float)Math.PI / 6F), 0.0F, 0.0F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 14.0F, 0.0F);
      this.head.func_78790_a(-4.0F, -4.0F, -4.0F, 8, 8, 8, 0.0F);
      this.eye2 = new ModelRenderer(this, 32, 0);
      this.eye2.func_78793_a(0.0F, 14.0F, 0.0F);
      this.eye2.func_78790_a(-1.5F, 1.0F, -4.5F, 3, 3, 1, -0.4F);
      this.arm_r3.func_78792_a(this.arm_r4);
      this.arm_l1.func_78792_a(this.arm_l2);
      this.arm_r1.func_78792_a(this.arm_r2);
      this.arm_l3.func_78792_a(this.arm_l4);
      this.arm_t1.func_78792_a(this.arm_t2);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.eye4.func_78785_a(f5);
      this.arm_r1.func_78785_a(f5);
      this.arm_l1.func_78785_a(f5);
      this.arm_l3.func_78785_a(f5);
      this.eye3.func_78785_a(f5);
      this.arm_t1.func_78785_a(f5);
      this.eye1.func_78785_a(f5);
      this.arm_r3.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.eye2.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.eye1.field_78808_h = ageInTicks * 0.2F;
      this.eye2.field_78808_h = ageInTicks * 0.2F;
      this.eye3.field_78808_h = ageInTicks * 0.2F;
      this.eye4.field_78808_h = ageInTicks * 0.2F;
      EntityClinger clinger = (EntityClinger)entityIn;
      if (clinger.getAngry()) {
         this.arm_t1.field_78795_f = ((float)Math.PI / 6F) + MathHelper.func_76134_b(ageInTicks * 0.35F) * 0.5F;
      } else {
         this.arm_t1.field_78795_f = 1.62F;
      }

      this.arm_r1.field_78795_f = this.arm_t1.field_78795_f;
      this.arm_r3.field_78795_f = this.arm_t1.field_78795_f;
      this.arm_l1.field_78795_f = this.arm_t1.field_78795_f;
      this.arm_l3.field_78795_f = this.arm_t1.field_78795_f;
   }
}
