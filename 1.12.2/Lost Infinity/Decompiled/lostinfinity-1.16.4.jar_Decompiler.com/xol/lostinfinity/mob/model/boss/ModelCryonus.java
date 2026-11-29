package xol.lostinfinity.mob.model.boss;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelCryonus extends ModelBase {
   private final ModelRenderer Head;
   private final ModelRenderer Body;
   private final ModelRenderer RightLeg;
   private final ModelRenderer LeftLeg;
   private final ModelRenderer RightArm;
   private final ModelRenderer Wand2;
   private final ModelRenderer LeftArm;

   public ModelCryonus() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Head = new ModelRenderer(this);
      this.Head.func_78793_a(0.0F, 0.0F, 0.0F);
      this.Head.field_78804_l.add(new ModelBox(this.Head, 0, 0, -4.0F, -12.0F, -4.0F, 8, 8, 8, 0.0F, false));
      this.Head.field_78804_l.add(new ModelBox(this.Head, 32, 0, -4.0F, -12.0F, -4.0F, 8, 8, 8, 0.2F, false));
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 2.5F, 0.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 16, -4.0F, -6.5F, -2.0F, 8, 14, 4, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 35, -4.0F, -5.5F, -2.0F, 8, 22, 4, 0.2F, false));
      this.RightLeg = new ModelRenderer(this);
      this.RightLeg.func_78793_a(-1.9F, 9.5F, 0.0F);
      this.Body.func_78792_a(this.RightLeg);
      this.RightLeg.field_78804_l.add(new ModelBox(this.RightLeg, 25, 17, -2.0F, -2.0F, -1.5F, 3, 14, 3, 0.0F, false));
      this.RightLeg.field_78804_l.add(new ModelBox(this.RightLeg, 38, 18, -1.6F, -5.0F, -2.5F, 2, 8, 1, 0.0F, false));
      this.LeftLeg = new ModelRenderer(this);
      this.LeftLeg.func_78793_a(1.9F, 9.5F, 0.0F);
      this.Body.func_78792_a(this.LeftLeg);
      this.LeftLeg.field_78804_l.add(new ModelBox(this.LeftLeg, 25, 17, -1.0F, -2.0F, -1.5F, 3, 14, 3, 0.0F, true));
      this.LeftLeg.field_78804_l.add(new ModelBox(this.LeftLeg, 38, 18, -0.4F, -5.0F, -2.5F, 2, 8, 1, 0.0F, true));
      this.RightArm = new ModelRenderer(this);
      this.RightArm.func_78793_a(-5.0F, -2.0F, 0.0F);
      this.setRotationAngle(this.RightArm, 0.0F, 0.0F, 0.1745F);
      this.RightArm.field_78804_l.add(new ModelBox(this.RightArm, 52, 17, -2.0F, -2.0F, -1.5F, 3, 14, 3, 0.0F, false));
      this.Wand2 = new ModelRenderer(this);
      this.Wand2.func_78793_a(-0.5F, 16.0F, 0.0F);
      this.RightArm.func_78792_a(this.Wand2);
      this.Wand2.field_78804_l.add(new ModelBox(this.Wand2, 60, 35, -0.5F, -3.0F, -0.5F, 1, 1, 1, 0.0F, false));
      this.Wand2.field_78804_l.add(new ModelBox(this.Wand2, 60, 35, -0.5F, 2.0F, -0.5F, 1, 1, 1, 0.0F, false));
      this.Wand2.field_78804_l.add(new ModelBox(this.Wand2, 60, 35, -3.0F, -0.5F, -0.5F, 1, 1, 1, 0.0F, false));
      this.Wand2.field_78804_l.add(new ModelBox(this.Wand2, 60, 35, 2.0F, -0.5F, -0.5F, 1, 1, 1, 0.0F, false));
      this.Wand2.field_78804_l.add(new ModelBox(this.Wand2, 20, 42, -1.0F, -1.0F, -16.5F, 2, 2, 20, 0.0F, false));
      this.Wand2.field_78804_l.add(new ModelBox(this.Wand2, 45, 54, -2.0F, -2.0F, -20.5F, 4, 4, 4, 0.0F, false));
      this.Wand2.field_78804_l.add(new ModelBox(this.Wand2, 56, 41, -1.0F, -5.0F, -19.5F, 2, 10, 2, 0.0F, false));
      this.LeftArm = new ModelRenderer(this);
      this.LeftArm.func_78793_a(5.0F, -2.0F, 0.0F);
      this.setRotationAngle(this.LeftArm, 0.0F, 0.0F, -0.1745F);
      this.LeftArm.field_78804_l.add(new ModelBox(this.LeftArm, 52, 17, -1.0F, -2.0F, -1.5F, 3, 14, 3, 0.0F, true));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Head.func_78785_a(f5);
      this.Body.func_78785_a(f5);
      this.RightArm.func_78785_a(f5);
      this.LeftArm.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.Head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.Head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.Body.field_78795_f = 0.35F + 0.1F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.LeftLeg.field_78795_f = 0.35F + 0.2F * MathHelper.func_76126_a(ageInTicks * 0.3F);
      this.RightLeg.field_78795_f = 0.35F + 0.2F * MathHelper.func_76134_b(ageInTicks * 0.3F);
      this.RightArm.field_78795_f = 0.3F * MathHelper.func_76126_a(ageInTicks * 0.05F);
      this.LeftArm.field_78795_f = -0.3F * MathHelper.func_76126_a(ageInTicks * 0.05F);
      this.Wand2.field_78808_h = ageInTicks * 0.1F;
   }
}
