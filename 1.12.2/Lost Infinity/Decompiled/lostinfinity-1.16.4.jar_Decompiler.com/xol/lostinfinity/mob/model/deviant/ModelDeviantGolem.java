package xol.lostinfinity.mob.model.deviant;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelDeviantGolem extends ModelBase {
   private final ModelRenderer body2;
   private final ModelRenderer legl;
   private final ModelRenderer legr;
   private final ModelRenderer arml;
   private final ModelRenderer armr;
   private final ModelRenderer head;
   private final ModelRenderer heart;
   private final ModelRenderer wingr;
   private final ModelRenderer wingl;

   public ModelDeviantGolem() {
      this.field_78090_t = 128;
      this.field_78089_u = 128;
      this.body2 = new ModelRenderer(this);
      this.body2.func_78793_a(0.0F, 24.0F, 0.0F);
      this.body2.field_78804_l.add(new ModelBox(this.body2, 0, 22, -9.0F, -33.0F, -6.0F, 18, 12, 11, 0.0F, false));
      this.body2.field_78804_l.add(new ModelBox(this.body2, 0, 47, -4.5F, -21.0F, -3.0F, 9, 5, 6, 0.5F, false));
      this.legl = new ModelRenderer(this);
      this.legl.func_78793_a(5.0F, 11.0F, 0.0F);
      this.legl.field_78804_l.add(new ModelBox(this.legl, 60, 0, -3.5F, -3.0F, -3.0F, 6, 16, 5, 0.0F, true));
      this.legl.field_78804_l.add(new ModelBox(this.legl, 91, 16, -3.5F, 11.0F, -9.0F, 2, 2, 6, 0.0F, true));
      this.legl.field_78804_l.add(new ModelBox(this.legl, 91, 16, 0.5F, 11.0F, -9.0F, 2, 2, 6, 0.0F, true));
      this.legr = new ModelRenderer(this);
      this.legr.func_78793_a(-4.0F, 11.0F, 0.0F);
      this.legr.field_78804_l.add(new ModelBox(this.legr, 37, 0, -3.5F, -3.0F, -3.0F, 6, 16, 5, 0.0F, false));
      this.legr.field_78804_l.add(new ModelBox(this.legr, 91, 16, 0.5F, 11.0F, -9.0F, 2, 2, 6, 0.0F, false));
      this.legr.field_78804_l.add(new ModelBox(this.legr, 91, 16, -3.5F, 11.0F, -9.0F, 2, 2, 6, 0.0F, false));
      this.arml = new ModelRenderer(this);
      this.arml.func_78793_a(0.0F, -7.0F, 0.0F);
      this.arml.field_78804_l.add(new ModelBox(this.arml, 60, 58, 9.0F, -2.5F, -3.0F, 4, 30, 6, 0.0F, false));
      this.arml.field_78804_l.add(new ModelBox(this.arml, 81, 58, 10.0F, -2.5F, 3.0F, 1, 30, 6, 0.0F, true));
      this.armr = new ModelRenderer(this);
      this.armr.func_78793_a(0.0F, -7.0F, 0.0F);
      this.armr.field_78804_l.add(new ModelBox(this.armr, 60, 21, -13.0F, -2.5F, -3.0F, 4, 30, 6, 0.0F, false));
      this.armr.field_78804_l.add(new ModelBox(this.armr, 81, 21, -11.0F, -2.5F, 3.0F, 1, 30, 6, 0.0F, false));
      this.head = new ModelRenderer(this);
      this.head.func_78793_a(0.0F, -7.0F, -2.0F);
      this.head.field_78804_l.add(new ModelBox(this.head, 0, 0, -4.0F, -12.0F, -5.5F, 8, 10, 8, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 83, 1, -4.0F, -12.0F, 2.5F, 8, 6, 8, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 24, 0, -1.0F, -5.0F, -7.5F, 2, 4, 2, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 1, 0, 2.0F, -3.0F, -6.0F, 1, 4, 1, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 1, 0, -4.5F, -3.0F, -5.0F, 1, 4, 1, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 1, 0, 3.5F, -3.0F, -5.0F, 1, 4, 1, 0.0F, false));
      this.head.field_78804_l.add(new ModelBox(this.head, 1, 0, -3.0F, -3.0F, -6.0F, 1, 4, 1, 0.0F, false));
      this.heart = new ModelRenderer(this);
      this.heart.func_78793_a(0.0F, -3.0F, 0.0F);
      this.heart.field_78804_l.add(new ModelBox(this.heart, 32, 46, -3.0F, -3.0F, -3.0F, 6, 6, 6, 0.0F, false));
      this.wingr = new ModelRenderer(this);
      this.wingr.func_78793_a(0.0F, 24.0F, 0.0F);
      this.wingr.field_78804_l.add(new ModelBox(this.wingr, 0, 59, -6.0F, -35.0F, 4.0F, 1, 30, 13, 0.0F, true));
      this.wingl = new ModelRenderer(this);
      this.wingl.func_78793_a(0.0F, 24.0F, 0.0F);
      this.wingl.field_78804_l.add(new ModelBox(this.wingl, 0, 59, 5.0F, -35.0F, 4.0F, 1, 30, 13, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.body2.func_78785_a(f5);
      this.legl.func_78785_a(f5);
      this.legr.func_78785_a(f5);
      this.arml.func_78785_a(f5);
      this.armr.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.heart.func_78785_a(f5);
      this.wingr.func_78785_a(f5);
      this.wingl.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.legl.field_78795_f = -1.5F * this.triangleWave(limbSwing, 13.0F) * limbSwingAmount;
      this.legr.field_78795_f = 1.5F * this.triangleWave(limbSwing, 13.0F) * limbSwingAmount;
      this.heart.field_78808_h = ageInTicks * 0.1F;
      this.heart.field_78796_g = MathHelper.func_76126_a(ageInTicks * 0.05F);
      this.wingl.field_78796_g = MathHelper.func_76134_b(ageInTicks * 0.1F) * 0.1F;
      this.wingr.field_78796_g = -this.wingl.field_78796_g;
   }

   private float triangleWave(float p_78172_1_, float p_78172_2_) {
      return (Math.abs(p_78172_1_ % p_78172_2_ - p_78172_2_ * 0.5F) - p_78172_2_ * 0.25F) / (p_78172_2_ * 0.25F);
   }
}
