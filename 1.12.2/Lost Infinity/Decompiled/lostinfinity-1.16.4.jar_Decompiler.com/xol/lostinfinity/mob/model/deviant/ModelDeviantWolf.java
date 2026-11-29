package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantWolf;

public class ModelDeviantWolf extends ModelBase {
   private final ModelRenderer head;
   private final ModelRenderer head_r1;
   private final ModelRenderer head_r2;
   private final ModelRenderer body;
   private final ModelRenderer WingL;
   private final ModelRenderer WingR;
   private final ModelRenderer upperBody;
   private final ModelRenderer leg0;
   private final ModelRenderer leg1;
   private final ModelRenderer leg2;
   private final ModelRenderer leg3;
   private final ModelRenderer tail;
   private final ModelRenderer tail_r1;

   public ModelDeviantWolf() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.head = new ModelRenderer(this);
      this.head.func_78793_a(-1.0F, 13.5F, -7.0F);
      this.head.field_78804_l.add(new ModelBox(this.head, 0, 0, -3.0F, -3.0F, -2.0F, 6, 6, 4, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 0, 18, -3.0F, -5.0F, 0.0F, 2, 2, 1, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 0, 18, 1.0F, -5.0F, 0.0F, 2, 2, 1, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 0, 10, -1.5F, -0.0156F, -5.0F, 3, 3, 4, 0.0F, false));
      this.head_r1 = new ModelRenderer(this);
      this.head_r1.func_78793_a(2.0F, 7.0F, -1.5F);
      this.head.func_78792_a(this.head_r1);
      this.setRotationAngle(this.head_r1, 0.4363F, 0.0F, 0.0F);
      this.head_r1.field_78804_l.add(new ModelBox(this.head_r1, 44, 0, -0.5F, -2.5F, 0.0F, 1, 4, 1, -0.1F, false));
      this.head_r1.field_78804_l.add(new ModelBox(this.head_r1, 44, 0, -4.5F, -2.5F, 0.0F, 1, 4, 1, -0.1F, false));
      this.head_r2 = new ModelRenderer(this);
      this.head_r2.func_78793_a(2.0F, 2.0F, -2.5F);
      this.head.func_78792_a(this.head_r2);
      this.setRotationAngle(this.head_r2, 0.1745F, 0.0F, 0.0F);
      this.head_r2.field_78804_l.add(new ModelBox(this.head_r2, 21, 0, -0.5F, -1.0F, -0.5F, 1, 4, 1, 0.0F, false));
      this.head_r2.field_78804_l.add(new ModelBox(this.head_r2, 21, 0, -4.5F, -1.0F, -0.5F, 1, 4, 1, 0.0F, false));
      this.body = new ModelRenderer(this);
      this.body.func_78793_a(0.0F, 14.0F, 2.0F);
      this.setRotationAngle(this.body, 1.5708F, 0.0F, 0.0F);
      this.body.field_78804_l.add(new ModelBox(this.body, 18, 17, -4.0F, -2.0F, -3.0F, 6, 9, 6, 0.0F, false));
      this.body.field_78804_l.add(new ModelBox(this.body, 52, 18, -1.0F, -2.0F, 3.0F, 1, 9, 5, 0.0F, false));
      this.WingL = new ModelRenderer(this);
      this.WingL.func_78793_a(2.5F, -1.5F, 0.0F);
      this.body.func_78792_a(this.WingL);
      this.setRotationAngle(this.WingL, 0.0F, 0.0F, -0.3491F);
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 14, 35, -0.5F, 7.5F, -2.0F, 1, 2, 1, -0.2F, false));
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 9, 34, -0.5F, 7.5F, 0.0F, 1, 3, 1, -0.2F, false));
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 0, 33, -0.5F, 7.5F, 2.0F, 1, 4, 1, -0.2F, false));
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 0, 33, -0.5F, -1.5F, -3.0F, 1, 10, 6, -0.1F, false));
      this.WingR = new ModelRenderer(this);
      this.WingR.func_78793_a(-2.5F, -1.5F, 0.0F);
      this.body.func_78792_a(this.WingR);
      this.setRotationAngle(this.WingR, 0.0F, 0.0F, 0.3491F);
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 14, 35, -0.5F, 7.5F, -2.0F, 1, 2, 1, -0.2F, true));
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 9, 34, -0.5F, 7.5F, 0.0F, 1, 3, 1, -0.2F, true));
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 0, 33, -0.5F, 7.5F, 2.0F, 1, 4, 1, -0.2F, true));
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 0, 33, -0.5F, -1.5F, -3.0F, 1, 10, 6, -0.1F, true));
      this.upperBody = new ModelRenderer(this);
      this.upperBody.func_78793_a(-1.0F, 14.0F, 2.0F);
      this.setRotationAngle(this.upperBody, -1.5708F, 0.0F, 0.0F);
      this.upperBody.field_78804_l.add(new ModelBox(this.upperBody, 20, 0, -4.0F, 2.0F, -4.0F, 8, 6, 7, 0.0F, false));
      this.upperBody.field_78804_l.add(new ModelBox(this.upperBody, 45, 11, 0.0F, 2.0F, -9.0F, 1, 6, 5, 0.0F, false));
      this.leg0 = new ModelRenderer(this);
      this.leg0.func_78793_a(-2.5F, 16.0F, 7.0F);
      this.leg0.field_78804_l.add(new ModelBox(this.leg0, 0, 22, -1.0F, 0.0F, -1.0F, 2, 8, 2, 0.0F, false));
      this.leg1 = new ModelRenderer(this);
      this.leg1.func_78793_a(0.5F, 16.0F, 7.0F);
      this.leg1.field_78804_l.add(new ModelBox(this.leg1, 0, 22, -1.0F, 0.0F, -1.0F, 2, 8, 2, 0.0F, false));
      this.leg2 = new ModelRenderer(this);
      this.leg2.func_78793_a(-2.5F, 16.0F, -4.0F);
      this.leg2.field_78804_l.add(new ModelBox(this.leg2, 0, 22, -1.0F, 0.0F, -1.0F, 2, 8, 2, 0.0F, false));
      this.leg3 = new ModelRenderer(this);
      this.leg3.func_78793_a(0.5F, 16.0F, -4.0F);
      this.leg3.field_78804_l.add(new ModelBox(this.leg3, 0, 22, -1.0F, 0.0F, -1.0F, 2, 8, 2, 0.0F, false));
      this.tail = new ModelRenderer(this);
      this.tail.func_78793_a(-1.0F, 12.0F, 8.0F);
      this.setRotationAngle(this.tail, 0.9599F, 0.0F, 0.0F);
      this.tail.field_78804_l.add(new ModelBox(this.tail, 9, 22, -1.0F, 0.0F, -1.0F, 2, 8, 2, 0.0F, false));
      this.tail.field_78804_l.add(new ModelBox(this.tail, 52, 0, 0.0F, 0.0F, 1.0F, 1, 8, 5, 0.0F, false));
      this.tail_r1 = new ModelRenderer(this);
      this.tail_r1.func_78793_a(-1.5F, 10.0F, 0.0F);
      this.tail.func_78792_a(this.tail_r1);
      this.setRotationAngle(this.tail_r1, -0.3491F, 0.0F, 0.0F);
      this.tail_r1.field_78804_l.add(new ModelBox(this.tail_r1, 16, 14, -0.5F, -3.0F, -2.0F, 1, 6, 2, 0.0F, true));
      this.tail_r1.field_78804_l.add(new ModelBox(this.tail_r1, 16, 14, 2.5F, -3.0F, -2.0F, 1, 6, 2, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.head.field_82906_o = 0.0F;
      this.body.field_82906_o = 0.0F;
      this.upperBody.field_82906_o = 0.0F;
      this.leg0.field_82906_o = 0.0F;
      this.leg1.field_82906_o = 0.0F;
      this.leg2.field_82906_o = 0.0F;
      this.leg3.field_82906_o = 0.0F;
      this.tail.field_82906_o = 0.0F;
      this.head.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.upperBody.func_78785_a(f5);
      this.leg0.func_78785_a(f5);
      this.leg1.func_78785_a(f5);
      this.leg2.func_78785_a(f5);
      this.leg3.func_78785_a(f5);
      this.tail.func_78785_a(f5);
      EntityDeviantWolf wolf = (EntityDeviantWolf)entity;
      if (wolf.isShimmering()) {
         GlStateManager.func_179147_l();
         GlStateManager.func_179112_b(770, 771);

         for(int i = -2; i <= 2; ++i) {
            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.6F - 0.2F * (float)Math.abs(i) + 0.1F * MathHelper.func_76126_a(f2));
            if (i != 0) {
               this.head.field_82906_o = (float)i;
               this.body.field_82906_o = (float)i;
               this.upperBody.field_82906_o = (float)i;
               this.leg0.field_82906_o = (float)i;
               this.leg1.field_82906_o = (float)i;
               this.leg2.field_82906_o = (float)i;
               this.leg3.field_82906_o = (float)i;
               this.tail.field_82906_o = (float)i;
               this.head.func_78785_a(f5);
               this.body.func_78785_a(f5);
               this.upperBody.func_78785_a(f5);
               this.leg0.func_78785_a(f5);
               this.leg1.func_78785_a(f5);
               this.leg2.func_78785_a(f5);
               this.leg3.func_78785_a(f5);
               this.tail.func_78785_a(f5);
            }
         }

         GlStateManager.func_179084_k();
      }

   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      float limbRange = 1.4F;
      float limbSpeed = 0.6662F;
      this.leg0.field_78795_f = MathHelper.func_76134_b(limbSwing * limbSpeed) * limbRange * limbSwingAmount;
      this.leg1.field_78795_f = MathHelper.func_76134_b(limbSwing * limbSpeed + (float)Math.PI) * limbRange * limbSwingAmount;
      this.leg2.field_78795_f = MathHelper.func_76134_b(limbSwing * limbSpeed + (float)Math.PI) * limbRange * limbSwingAmount;
      this.leg3.field_78795_f = MathHelper.func_76134_b(limbSwing * limbSpeed) * limbRange * limbSwingAmount;
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
   }
}
