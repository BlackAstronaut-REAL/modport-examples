package xol.lostinfinity.mob.model.starforge;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelBlisterweed extends ModelBase {
   private final ModelRenderer Plant;
   private final ModelRenderer Bulb4;
   private final ModelRenderer bone_r1;
   private final ModelRenderer Bulb3;
   private final ModelRenderer bone_r2;
   private final ModelRenderer Bulb2;
   private final ModelRenderer bone_r3;
   private final ModelRenderer Bulb1;
   private final ModelRenderer bone_r4;
   private final ModelRenderer Orb;
   private final ModelRenderer OrbInner;
   private final ModelRenderer OrbInner2;
   private final ModelRenderer Body;

   public ModelBlisterweed() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Plant = new ModelRenderer(this);
      this.Plant.func_78793_a(0.0F, -12.0F, 0.0F);
      this.Bulb4 = new ModelRenderer(this);
      this.Bulb4.func_78793_a(0.0F, 26.0F, -6.0F);
      this.Plant.func_78792_a(this.Bulb4);
      this.setRotationAngle(this.Bulb4, 0.0F, 1.5708F, 0.0F);
      this.Bulb4.field_78804_l.add(new ModelBox(this.Bulb4, 34, 53, 2.0F, 4.0F, -2.0F, 4, 4, 4, 0.0F, false));
      this.bone_r1 = new ModelRenderer(this);
      this.bone_r1.func_78793_a(5.0F, 1.0F, 0.0F);
      this.Bulb4.func_78792_a(this.bone_r1);
      this.setRotationAngle(this.bone_r1, 0.0F, 0.0F, -0.7854F);
      this.bone_r1.field_78804_l.add(new ModelBox(this.bone_r1, 51, 52, -2.0F, -5.0F, -1.0F, 4, 8, 1, 0.0F, false));
      this.bone_r1.field_78804_l.add(new ModelBox(this.bone_r1, 25, 51, -4.0F, -5.0F, -1.0F, 2, 8, 2, 0.0F, false));
      this.Bulb3 = new ModelRenderer(this);
      this.Bulb3.func_78793_a(-6.0F, 26.0F, 0.0F);
      this.Plant.func_78792_a(this.Bulb3);
      this.setRotationAngle(this.Bulb3, 0.0F, 3.1416F, 0.0F);
      this.Bulb3.field_78804_l.add(new ModelBox(this.Bulb3, 34, 53, 2.0F, 4.0F, -2.0F, 4, 4, 4, 0.0F, false));
      this.bone_r2 = new ModelRenderer(this);
      this.bone_r2.func_78793_a(5.0F, 1.0F, 0.0F);
      this.Bulb3.func_78792_a(this.bone_r2);
      this.setRotationAngle(this.bone_r2, 0.0F, 0.0F, -0.7854F);
      this.bone_r2.field_78804_l.add(new ModelBox(this.bone_r2, 51, 52, -2.0F, -5.0F, -1.0F, 4, 8, 1, 0.0F, false));
      this.bone_r2.field_78804_l.add(new ModelBox(this.bone_r2, 25, 51, -4.0F, -5.0F, -1.0F, 2, 8, 2, 0.0F, false));
      this.Bulb2 = new ModelRenderer(this);
      this.Bulb2.func_78793_a(0.0F, 26.0F, 6.0F);
      this.Plant.func_78792_a(this.Bulb2);
      this.setRotationAngle(this.Bulb2, 0.0F, -1.5708F, 0.0F);
      this.Bulb2.field_78804_l.add(new ModelBox(this.Bulb2, 34, 53, 2.0F, 4.0F, -2.0F, 4, 4, 4, 0.0F, false));
      this.bone_r3 = new ModelRenderer(this);
      this.bone_r3.func_78793_a(5.0F, 1.0F, 0.0F);
      this.Bulb2.func_78792_a(this.bone_r3);
      this.setRotationAngle(this.bone_r3, 0.0F, 0.0F, -0.7854F);
      this.bone_r3.field_78804_l.add(new ModelBox(this.bone_r3, 51, 52, -2.0F, -5.0F, -1.0F, 4, 8, 1, 0.0F, false));
      this.bone_r3.field_78804_l.add(new ModelBox(this.bone_r3, 25, 51, -4.0F, -5.0F, -1.0F, 2, 8, 2, 0.0F, false));
      this.Bulb1 = new ModelRenderer(this);
      this.Bulb1.func_78793_a(6.0F, 26.0F, 0.0F);
      this.Plant.func_78792_a(this.Bulb1);
      this.Bulb1.field_78804_l.add(new ModelBox(this.Bulb1, 34, 53, 2.0F, 4.0F, -2.0F, 4, 4, 4, 0.0F, false));
      this.bone_r4 = new ModelRenderer(this);
      this.bone_r4.func_78793_a(5.0F, 1.0F, 0.0F);
      this.Bulb1.func_78792_a(this.bone_r4);
      this.setRotationAngle(this.bone_r4, 0.0F, 0.0F, -0.7854F);
      this.bone_r4.field_78804_l.add(new ModelBox(this.bone_r4, 51, 52, -2.0F, -5.0F, -1.0F, 4, 8, 1, 0.0F, false));
      this.bone_r4.field_78804_l.add(new ModelBox(this.bone_r4, 25, 51, -4.0F, -5.0F, -1.0F, 2, 8, 2, 0.0F, false));
      this.Orb = new ModelRenderer(this);
      this.Orb.func_78793_a(0.0F, 30.0F, 0.0F);
      this.Plant.func_78792_a(this.Orb);
      this.Orb.field_78804_l.add(new ModelBox(this.Orb, 16, 26, -6.0F, -6.0F, -6.0F, 12, 12, 12, 0.0F, false));
      this.OrbInner = new ModelRenderer(this);
      this.OrbInner.func_78793_a(0.0F, 30.0F, 0.0F);
      this.Plant.func_78792_a(this.OrbInner);
      this.OrbInner.field_78804_l.add(new ModelBox(this.OrbInner, 16, 26, -6.0F, -6.0F, -6.0F, 12, 12, 12, -2.0F, false));
      this.OrbInner2 = new ModelRenderer(this);
      this.OrbInner2.func_78793_a(-3.0F, 27.0F, 3.0F);
      this.Plant.func_78792_a(this.OrbInner2);
      this.OrbInner2.field_78804_l.add(new ModelBox(this.OrbInner2, 0, 51, 0.0F, 0.0F, -6.0F, 6, 6, 6, -1.0F, false));
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.25F, 12.0F, 0.25F);
      this.Plant.func_78792_a(this.Body);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 0, -0.25F, -12.0F, -6.25F, 1, 24, 12, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 28, 0, -6.25F, -12.0F, -0.25F, 12, 24, 1, 0.0F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Plant.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.Plant.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.05F) * (float)Math.PI * 0.1F;
      this.Plant.field_78808_h = MathHelper.func_76134_b(ageInTicks * 0.03F) * (float)Math.PI * 0.1F;
   }
}
