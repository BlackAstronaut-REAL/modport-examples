package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelGiantFyreweed extends ModelBase {
   private final ModelRenderer root;
   private final ModelRenderer vine1;
   private final ModelRenderer bulb;
   private final ModelRenderer vine2;
   private final ModelRenderer bulb2;
   private final ModelRenderer bulb3;
   private final ModelRenderer bulb4;
   private final ModelRenderer bulb5;
   private final ModelRenderer bulb6;
   private final ModelRenderer sidebulb1;
   private final ModelRenderer sidebulb2;
   private final ModelRenderer sidebulb3;
   private final ModelRenderer sidebulb4;

   public ModelGiantFyreweed() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.root = new ModelRenderer(this);
      this.root.func_78793_a(0.0F, -2.0F, 0.0F);
      this.vine1 = new ModelRenderer(this);
      this.vine1.func_78793_a(0.0F, -3.0F, 0.0F);
      this.root.func_78792_a(this.vine1);
      this.vine1.field_78804_l.add(new ModelBox(this.vine1, 0, 0, -4.0F, 0.0F, 0.0F, 8, 16, 1, 0.0F, false));
      this.bulb = new ModelRenderer(this);
      this.bulb.func_78793_a(0.0F, -3.0F, 0.0F);
      this.root.func_78792_a(this.bulb);
      this.bulb.field_78804_l.add(new ModelBox(this.bulb, 0, 39, -6.0F, 16.0F, -6.0F, 12, 12, 12, 0.0F, false));
      this.vine2 = new ModelRenderer(this);
      this.vine2.func_78793_a(0.0F, -3.0F, 0.0F);
      this.root.func_78792_a(this.vine2);
      this.vine2.field_78804_l.add(new ModelBox(this.vine2, 43, 0, 0.0F, 0.0F, -4.0F, 1, 16, 8, 0.0F, false));
      this.bulb2 = new ModelRenderer(this);
      this.bulb2.func_78793_a(0.0F, -3.0F, 0.0F);
      this.root.func_78792_a(this.bulb2);
      this.bulb2.field_78804_l.add(new ModelBox(this.bulb2, 10, 17, -5.0F, 17.0F, -5.0F, 10, 10, 10, 0.0F, false));
      this.bulb3 = new ModelRenderer(this);
      this.bulb3.func_78793_a(0.0F, -3.0F, 0.0F);
      this.root.func_78792_a(this.bulb3);
      this.bulb3.field_78804_l.add(new ModelBox(this.bulb3, 0, 39, 3.0F, 14.0F, -6.0F, 3, 2, 3, 0.0F, false));
      this.bulb4 = new ModelRenderer(this);
      this.bulb4.func_78793_a(0.0F, -3.0F, 0.0F);
      this.root.func_78792_a(this.bulb4);
      this.bulb4.field_78804_l.add(new ModelBox(this.bulb4, 0, 39, -6.0F, 14.0F, -6.0F, 3, 2, 3, 0.0F, false));
      this.bulb5 = new ModelRenderer(this);
      this.bulb5.func_78793_a(0.0F, -3.0F, 0.0F);
      this.root.func_78792_a(this.bulb5);
      this.bulb5.field_78804_l.add(new ModelBox(this.bulb5, 0, 39, -6.0F, 14.0F, 3.0F, 3, 2, 3, 0.0F, false));
      this.bulb6 = new ModelRenderer(this);
      this.bulb6.func_78793_a(0.0F, -3.0F, 0.0F);
      this.root.func_78792_a(this.bulb6);
      this.bulb6.field_78804_l.add(new ModelBox(this.bulb6, 0, 39, 3.0F, 14.0F, 3.0F, 3, 2, 3, 0.0F, false));
      this.sidebulb1 = new ModelRenderer(this);
      this.sidebulb1.func_78793_a(3.0F, 0.0F, 0.0F);
      this.root.func_78792_a(this.sidebulb1);
      this.setRotationAngle(this.sidebulb1, 0.0F, 0.0F, -0.6109F);
      this.sidebulb1.field_78804_l.add(new ModelBox(this.sidebulb1, 40, 37, -3.0F, 7.0F, -3.1F, 6, 8, 6, 0.0F, false));
      this.sidebulb1.field_78804_l.add(new ModelBox(this.sidebulb1, 22, 9, -2.0F, 10.0F, -2.1F, 4, 4, 4, 0.0F, false));
      this.sidebulb1.field_78804_l.add(new ModelBox(this.sidebulb1, 43, 0, -1.0F, -3.0F, -4.1F, 1, 10, 8, 0.0F, false));
      this.sidebulb1.field_78804_l.add(new ModelBox(this.sidebulb1, 0, 0, -4.0F, -3.0F, -0.1F, 8, 10, 1, 0.0F, false));
      this.sidebulb2 = new ModelRenderer(this);
      this.sidebulb2.func_78793_a(-3.0F, 0.0F, 0.0F);
      this.root.func_78792_a(this.sidebulb2);
      this.setRotationAngle(this.sidebulb2, 0.0F, 0.0F, 0.6109F);
      this.sidebulb2.field_78804_l.add(new ModelBox(this.sidebulb2, 40, 37, -3.0F, 7.0F, -2.9F, 6, 8, 6, 0.0F, true));
      this.sidebulb2.field_78804_l.add(new ModelBox(this.sidebulb2, 22, 9, -2.0F, 10.0F, -1.9F, 4, 4, 4, 0.0F, true));
      this.sidebulb2.field_78804_l.add(new ModelBox(this.sidebulb2, 43, 0, 0.0F, -3.0F, -3.9F, 1, 10, 8, 0.0F, true));
      this.sidebulb2.field_78804_l.add(new ModelBox(this.sidebulb2, 0, 0, -4.0F, -3.0F, 0.1F, 8, 10, 1, 0.0F, true));
      this.sidebulb3 = new ModelRenderer(this);
      this.sidebulb3.func_78793_a(0.0F, 0.0F, 1.0F);
      this.root.func_78792_a(this.sidebulb3);
      this.setRotationAngle(this.sidebulb3, 0.6109F, 0.0F, 0.0F);
      this.sidebulb3.field_78804_l.add(new ModelBox(this.sidebulb3, 40, 37, -2.9F, 7.0F, -3.0F, 6, 8, 6, 0.0F, true));
      this.sidebulb3.field_78804_l.add(new ModelBox(this.sidebulb3, 22, 1, -1.9F, 10.0F, -2.0F, 4, 4, 4, 0.0F, true));
      this.sidebulb3.field_78804_l.add(new ModelBox(this.sidebulb3, 43, 0, 0.1F, -3.0F, -4.0F, 1, 10, 8, 0.0F, true));
      this.sidebulb3.field_78804_l.add(new ModelBox(this.sidebulb3, 0, 0, -3.9F, -3.0F, 0.0F, 8, 10, 1, 0.0F, true));
      this.sidebulb4 = new ModelRenderer(this);
      this.sidebulb4.func_78793_a(1.0F, 0.0F, -2.0F);
      this.root.func_78792_a(this.sidebulb4);
      this.setRotationAngle(this.sidebulb4, -0.6109F, 0.0F, 0.0F);
      this.sidebulb4.field_78804_l.add(new ModelBox(this.sidebulb4, 40, 37, -3.1F, 7.0F, -3.0F, 6, 8, 6, 0.0F, true));
      this.sidebulb4.field_78804_l.add(new ModelBox(this.sidebulb4, 22, 1, -2.1F, 10.0F, -2.0F, 4, 4, 4, 0.0F, true));
      this.sidebulb4.field_78804_l.add(new ModelBox(this.sidebulb4, 43, 0, -0.1F, -3.0F, -4.0F, 1, 10, 8, 0.0F, true));
      this.sidebulb4.field_78804_l.add(new ModelBox(this.sidebulb4, 0, 0, -4.1F, -3.0F, 0.0F, 8, 10, 1, 0.0F, true));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.root.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.root.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.05F) * (float)Math.PI * 0.1F;
      this.root.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.03F) * (float)Math.PI * 0.1F;
      this.sidebulb1.field_78808_h = -0.8109F + 0.2F * MathHelper.func_76134_b(ageInTicks * 0.1F);
      this.sidebulb2.field_78808_h = 0.8109F + 0.2F * MathHelper.func_76134_b((ageInTicks + 50.0F) * 0.1F);
      this.sidebulb3.field_78795_f = -0.8109F + 0.2F * MathHelper.func_76134_b((ageInTicks + 100.0F) * 0.1F);
      this.sidebulb4.field_78795_f = 0.8109F + 0.2F * MathHelper.func_76134_b((ageInTicks + 150.0F) * 0.1F);
   }
}
