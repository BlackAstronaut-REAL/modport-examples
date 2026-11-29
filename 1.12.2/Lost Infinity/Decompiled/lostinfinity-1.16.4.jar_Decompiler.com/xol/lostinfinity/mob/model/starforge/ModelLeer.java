package xol.lostinfinity.mob.model.starforge;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.starforge.EntityLeer;

public class ModelLeer extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer cube_r1;
   private final ModelRenderer ArmLeft1;
   private final ModelRenderer cube_r2;
   private final ModelRenderer ArmLeft2;
   private final ModelRenderer cube_r3;
   private final ModelRenderer ArmRight1;
   private final ModelRenderer cube_r4;
   private final ModelRenderer ArmRight2;
   private final ModelRenderer cube_r5;
   private final ModelRenderer Tendril1;
   private final ModelRenderer Tendril2;
   private final ModelRenderer Tendril3;
   private final ModelRenderer Tendril4;
   private List<ModelRenderer> tendrils = new ArrayList();

   public ModelLeer() {
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 7.0F, 0.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 0, -5.0F, -8.0F, 0.0F, 10, 14, 4, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 28, 17, -3.0F, -8.0F, 4.0F, 6, 14, 1, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 44, 12, 3.0F, 4.0F, 2.0F, 3, 1, 3, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 44, 12, 3.0F, 0.0F, 2.0F, 3, 1, 3, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 44, 12, 3.0F, -4.0F, 2.0F, 3, 1, 3, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 44, 12, -6.0F, -4.0F, 2.0F, 3, 1, 3, 0.0F, true));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 44, 12, -6.0F, 0.0F, 2.0F, 3, 1, 3, 0.0F, true));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 44, 12, -6.0F, 4.0F, 2.0F, 3, 1, 3, 0.0F, true));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 38, 0, -4.0F, -9.0F, -4.0F, 2, 2, 8, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 38, 0, 2.0F, -9.0F, -4.0F, 2, 2, 8, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 29, 0, 1.0F, -10.0F, -6.0F, 4, 4, 2, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 29, 0, -5.0F, -10.0F, -6.0F, 4, 4, 2, 0.0F, true));
      this.cube_r1 = new ModelRenderer(this);
      this.cube_r1.func_78793_a(0.0F, 11.0F, 0.5F);
      this.Body.func_78792_a(this.cube_r1);
      this.setRotationAngle(this.cube_r1, -0.3491F, 0.0F, 0.0F);
      this.cube_r1.field_78804_l.add(new ModelBox(this.cube_r1, 42, 17, -5.0F, -7.0F, -0.5F, 10, 14, 1, -0.1F, false));
      this.ArmLeft1 = new ModelRenderer(this);
      this.ArmLeft1.func_78793_a(5.0F, 9.5F, 2.0F);
      this.setRotationAngle(this.ArmLeft1, 0.0F, 0.6109F, 0.0F);
      this.ArmLeft1.field_78804_l.add(new ModelBox(this.ArmLeft1, 0, 19, -1.0F, -1.5F, -1.5F, 8, 3, 3, 0.0F, false));
      this.cube_r2 = new ModelRenderer(this);
      this.cube_r2.func_78793_a(8.5F, 0.5F, -0.5F);
      this.ArmLeft1.func_78792_a(this.cube_r2);
      this.setRotationAngle(this.cube_r2, 0.0F, 0.3491F, 0.0F);
      this.cube_r2.field_78804_l.add(new ModelBox(this.cube_r2, 30, 12, 0.5F, -2.5F, 0.0F, 5, 1, 1, 0.0F, false));
      this.cube_r2.field_78804_l.add(new ModelBox(this.cube_r2, 30, 12, 0.5F, 0.5F, 0.0F, 5, 1, 1, 0.0F, false));
      this.cube_r2.field_78804_l.add(new ModelBox(this.cube_r2, 0, 28, -2.5F, -1.5F, -1.0F, 5, 2, 2, 0.0F, false));
      this.ArmLeft2 = new ModelRenderer(this);
      this.ArmLeft2.func_78793_a(5.0F, 5.5F, 2.0F);
      this.ArmLeft2.field_78804_l.add(new ModelBox(this.ArmLeft2, 0, 19, -1.0F, -1.5F, -1.5F, 8, 3, 3, 0.0F, false));
      this.cube_r3 = new ModelRenderer(this);
      this.cube_r3.func_78793_a(8.5F, 0.5F, -0.5F);
      this.ArmLeft2.func_78792_a(this.cube_r3);
      this.setRotationAngle(this.cube_r3, 0.0F, 0.3491F, 0.0F);
      this.cube_r3.field_78804_l.add(new ModelBox(this.cube_r3, 30, 12, 0.5F, -2.5F, 0.0F, 5, 1, 1, 0.0F, false));
      this.cube_r3.field_78804_l.add(new ModelBox(this.cube_r3, 30, 12, 0.5F, 0.5F, 0.0F, 5, 1, 1, 0.0F, false));
      this.cube_r3.field_78804_l.add(new ModelBox(this.cube_r3, 0, 28, -2.5F, -1.5F, -1.0F, 5, 2, 2, 0.0F, false));
      this.ArmRight1 = new ModelRenderer(this);
      this.ArmRight1.func_78793_a(-5.0F, 9.5F, 2.0F);
      this.setRotationAngle(this.ArmRight1, 0.0F, -0.6109F, 0.0F);
      this.ArmRight1.field_78804_l.add(new ModelBox(this.ArmRight1, 0, 19, -7.0F, -1.5F, -1.5F, 8, 3, 3, 0.0F, true));
      this.cube_r4 = new ModelRenderer(this);
      this.cube_r4.func_78793_a(-8.5F, 0.5F, -0.5F);
      this.ArmRight1.func_78792_a(this.cube_r4);
      this.setRotationAngle(this.cube_r4, 0.0F, -0.3491F, 0.0F);
      this.cube_r4.field_78804_l.add(new ModelBox(this.cube_r4, 30, 12, -5.5F, -2.5F, 0.0F, 5, 1, 1, 0.0F, true));
      this.cube_r4.field_78804_l.add(new ModelBox(this.cube_r4, 30, 12, -5.5F, 0.5F, 0.0F, 5, 1, 1, 0.0F, true));
      this.cube_r4.field_78804_l.add(new ModelBox(this.cube_r4, 0, 28, -2.5F, -1.5F, -1.0F, 5, 2, 2, 0.0F, true));
      this.ArmRight2 = new ModelRenderer(this);
      this.ArmRight2.func_78793_a(-5.0F, 5.5F, 2.0F);
      this.ArmRight2.field_78804_l.add(new ModelBox(this.ArmRight2, 0, 19, -7.0F, -1.5F, -1.5F, 8, 3, 3, 0.0F, true));
      this.cube_r5 = new ModelRenderer(this);
      this.cube_r5.func_78793_a(-8.5F, 0.5F, -0.5F);
      this.ArmRight2.func_78792_a(this.cube_r5);
      this.setRotationAngle(this.cube_r5, 0.0F, -0.3491F, 0.0F);
      this.cube_r5.field_78804_l.add(new ModelBox(this.cube_r5, 30, 12, -5.5F, -2.5F, 0.0F, 5, 1, 1, 0.0F, true));
      this.cube_r5.field_78804_l.add(new ModelBox(this.cube_r5, 30, 12, -5.5F, 0.5F, 0.0F, 5, 1, 1, 0.0F, true));
      this.cube_r5.field_78804_l.add(new ModelBox(this.cube_r5, 0, 28, -2.5F, -1.5F, -1.0F, 5, 2, 2, 0.0F, true));
      this.Tendril1 = new ModelRenderer(this);
      this.Tendril1.func_78793_a(-4.5F, 1.0F, -4.5F);
      this.Tendril1.field_78804_l.add(new ModelBox(this.Tendril1, 59, 2, -0.5F, 0.0F, -0.5F, 1, 6, 1, 0.0F, true));
      this.Tendril2 = new ModelRenderer(this);
      this.Tendril2.func_78793_a(-1.5F, 1.0F, -4.5F);
      this.Tendril2.field_78804_l.add(new ModelBox(this.Tendril2, 59, 2, -0.5F, 0.0F, -0.5F, 1, 6, 1, 0.0F, true));
      this.Tendril3 = new ModelRenderer(this);
      this.Tendril3.func_78793_a(1.5F, 1.0F, -4.5F);
      this.Tendril3.field_78804_l.add(new ModelBox(this.Tendril3, 59, 2, -0.5F, 0.0F, -0.5F, 1, 6, 1, 0.0F, true));
      this.Tendril4 = new ModelRenderer(this);
      this.Tendril4.func_78793_a(4.5F, 1.0F, -4.5F);
      this.Tendril4.field_78804_l.add(new ModelBox(this.Tendril4, 59, 2, -0.5F, 0.0F, -0.5F, 1, 6, 1, 0.0F, true));
      this.tendrils.add(this.Tendril1);
      this.tendrils.add(this.Tendril2);
      this.tendrils.add(this.Tendril3);
      this.tendrils.add(this.Tendril4);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      EntityLeer leer = (EntityLeer)entity;
      float renderAlph = leer.getAlpha();
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, renderAlph);
      this.Body.func_78785_a(f5);
      this.ArmLeft1.func_78785_a(f5);
      this.ArmLeft2.func_78785_a(f5);
      this.ArmRight1.func_78785_a(f5);
      this.ArmRight2.func_78785_a(f5);
      this.Tendril1.func_78785_a(f5);
      this.Tendril2.func_78785_a(f5);
      this.Tendril3.func_78785_a(f5);
      this.Tendril4.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      for(ModelRenderer tend : this.tendrils) {
         tend.field_78795_f = 0.3F * MathHelper.func_76126_a((ageInTicks + (float)(this.tendrils.indexOf(tend) * 10)) * 0.1F);
      }

      this.ArmLeft1.field_78796_g = 1.2F + 0.5F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.ArmLeft2.field_78796_g = 1.2F - 0.5F * MathHelper.func_76126_a(ageInTicks * 0.1F);
      this.ArmRight1.field_78796_g = -this.ArmLeft1.field_78796_g;
      this.ArmRight2.field_78796_g = -this.ArmLeft2.field_78796_g;
   }
}
