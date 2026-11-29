package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelLurcher extends ModelBase {
   private final ModelRenderer Eye;
   private final ModelRenderer Body;
   private final ModelRenderer Tail1;
   private final ModelRenderer T1P2;
   private final ModelRenderer T1P3;
   private final ModelRenderer Tail2;
   private final ModelRenderer T2P2;
   private final ModelRenderer T2P3;
   private final ModelRenderer Tail3;
   private final ModelRenderer T3P2;
   private final ModelRenderer T3P3;
   private final ModelRenderer Tail4;
   private final ModelRenderer T4P2;
   private final ModelRenderer T4P3;

   public ModelLurcher() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Eye = new ModelRenderer(this);
      this.Eye.func_78793_a(0.0F, 17.5F, -6.0F);
      this.Eye.field_78804_l.add(new ModelBox(this.Eye, 35, 28, -4.0F, -4.0F, -1.0F, 8, 8, 3, 0.0F, false));
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 17.5F, -1.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 0, -6.0F, -6.0F, -5.0F, 12, 12, 10, 0.0F, false));
      this.Tail1 = new ModelRenderer(this);
      this.Tail1.func_78793_a(3.0F, 14.5F, 4.0F);
      this.Tail1.field_78804_l.add(new ModelBox(this.Tail1, 0, 23, -2.0F, -2.0F, -1.0F, 4, 4, 12, 0.0F, false));
      this.T1P2 = new ModelRenderer(this);
      this.T1P2.func_78793_a(0.0F, 0.0F, 11.0F);
      this.Tail1.func_78792_a(this.T1P2);
      this.T1P2.field_78804_l.add(new ModelBox(this.T1P2, 0, 23, -2.0F, -2.0F, -1.0F, 4, 4, 12, -0.2F, false));
      this.T1P3 = new ModelRenderer(this);
      this.T1P3.func_78793_a(0.0F, 0.0F, 11.0F);
      this.T1P2.func_78792_a(this.T1P3);
      this.T1P3.field_78804_l.add(new ModelBox(this.T1P3, 0, 40, -2.0F, -2.0F, -1.0F, 4, 4, 10, -0.4F, false));
      this.Tail2 = new ModelRenderer(this);
      this.Tail2.func_78793_a(-3.0F, 14.5F, 4.0F);
      this.Tail2.field_78804_l.add(new ModelBox(this.Tail2, 0, 23, -2.0F, -2.0F, -1.0F, 4, 4, 12, 0.0F, false));
      this.T2P2 = new ModelRenderer(this);
      this.T2P2.func_78793_a(0.0F, 0.0F, 11.0F);
      this.Tail2.func_78792_a(this.T2P2);
      this.T2P2.field_78804_l.add(new ModelBox(this.T2P2, 0, 23, -2.0F, -2.0F, -1.0F, 4, 4, 12, -0.2F, false));
      this.T2P3 = new ModelRenderer(this);
      this.T2P3.func_78793_a(0.0F, 0.0F, 11.0F);
      this.T2P2.func_78792_a(this.T2P3);
      this.T2P3.field_78804_l.add(new ModelBox(this.T2P3, 0, 40, -2.0F, -2.0F, -1.0F, 4, 4, 10, -0.4F, false));
      this.Tail3 = new ModelRenderer(this);
      this.Tail3.func_78793_a(3.0F, 20.5F, 4.0F);
      this.Tail3.field_78804_l.add(new ModelBox(this.Tail3, 0, 23, -2.0F, -2.0F, -1.0F, 4, 4, 12, 0.0F, false));
      this.T3P2 = new ModelRenderer(this);
      this.T3P2.func_78793_a(0.0F, 0.0F, 11.0F);
      this.Tail3.func_78792_a(this.T3P2);
      this.T3P2.field_78804_l.add(new ModelBox(this.T3P2, 0, 23, -2.0F, -2.0F, -1.0F, 4, 4, 12, -0.2F, false));
      this.T3P3 = new ModelRenderer(this);
      this.T3P3.func_78793_a(0.0F, 0.0F, 11.0F);
      this.T3P2.func_78792_a(this.T3P3);
      this.T3P3.field_78804_l.add(new ModelBox(this.T3P3, 0, 40, -2.0F, -2.0F, -1.0F, 4, 4, 10, -0.4F, false));
      this.Tail4 = new ModelRenderer(this);
      this.Tail4.func_78793_a(-3.0F, 20.5F, 4.0F);
      this.Tail4.field_78804_l.add(new ModelBox(this.Tail4, 0, 23, -2.0F, -2.0F, -1.0F, 4, 4, 12, 0.0F, false));
      this.T4P2 = new ModelRenderer(this);
      this.T4P2.func_78793_a(0.0F, 0.0F, 11.0F);
      this.Tail4.func_78792_a(this.T4P2);
      this.T4P2.field_78804_l.add(new ModelBox(this.T4P2, 0, 23, -2.0F, -2.0F, -1.0F, 4, 4, 12, -0.2F, false));
      this.T4P3 = new ModelRenderer(this);
      this.T4P3.func_78793_a(0.0F, 0.0F, 11.0F);
      this.T4P2.func_78792_a(this.T4P3);
      this.T4P3.field_78804_l.add(new ModelBox(this.T4P3, 0, 40, -2.0F, -2.0F, -1.0F, 4, 4, 10, -0.4F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Eye.func_78785_a(f5);
      this.Body.func_78785_a(f5);
      this.Tail1.func_78785_a(f5);
      this.Tail2.func_78785_a(f5);
      this.Tail3.func_78785_a(f5);
      this.Tail4.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.Tail1.field_78796_g = 0.5F + 0.5F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.T1P2.field_78796_g = 0.5F + 0.4F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.T1P3.field_78796_g = 0.5F + 0.3F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.Tail1.field_78795_f = 0.2F + 0.2F * MathHelper.func_76126_a(ageInTicks * 0.15F);
      this.T1P2.field_78795_f = 0.2F + 0.15F * MathHelper.func_76126_a(ageInTicks * 0.15F);
      this.T1P3.field_78795_f = 0.2F + 0.1F * MathHelper.func_76126_a(ageInTicks * 0.15F);
      this.Tail2.field_78796_g = -this.Tail1.field_78796_g;
      this.T2P2.field_78796_g = -this.T1P2.field_78796_g;
      this.T2P3.field_78796_g = -this.T1P3.field_78796_g;
      this.Tail2.field_78795_f = this.Tail1.field_78795_f;
      this.T2P2.field_78795_f = this.T1P2.field_78795_f;
      this.T2P3.field_78795_f = this.T1P3.field_78795_f;
      this.Tail3.field_78796_g = 0.5F - 0.5F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.T3P2.field_78796_g = 0.5F - 0.4F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.T3P3.field_78796_g = 0.5F - 0.3F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.Tail3.field_78795_f = -0.2F + 0.2F * MathHelper.func_76126_a(ageInTicks * 0.15F);
      this.T3P2.field_78795_f = -0.2F + 0.15F * MathHelper.func_76126_a(ageInTicks * 0.15F);
      this.T3P3.field_78795_f = -0.2F + 0.1F * MathHelper.func_76126_a(ageInTicks * 0.15F);
      this.Tail4.field_78796_g = -this.Tail3.field_78796_g;
      this.T4P2.field_78796_g = -this.T3P2.field_78796_g;
      this.T4P3.field_78796_g = -this.T3P3.field_78796_g;
      this.Tail4.field_78795_f = this.Tail3.field_78795_f;
      this.T4P2.field_78795_f = this.T3P2.field_78795_f;
      this.T4P3.field_78795_f = this.T3P3.field_78795_f;
      this.Eye.field_78796_g = 0.15F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.Eye.field_78795_f = 0.15F * MathHelper.func_76134_b(ageInTicks * 0.075F);
   }
}
