package xol.lostinfinity.mob.model.starforge;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelFlutterbee extends ModelBase {
   private final ModelRenderer WingR;
   private final ModelRenderer WingL;
   private final ModelRenderer Body;
   private final ModelRenderer Head;
   private final ModelRenderer cube_r1;
   private final ModelRenderer WingL2;
   private final ModelRenderer WingR2;
   private final ModelRenderer Leg1;
   private final ModelRenderer Leg2;
   private final ModelRenderer Leg3;
   private final ModelRenderer Leg4;
   private final ModelRenderer Leg5;
   private final ModelRenderer Leg6;
   private List<ModelRenderer> legs = new ArrayList();

   public ModelFlutterbee() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.WingR = new ModelRenderer(this);
      this.WingR.func_78793_a(-8.0F, 13.5F, 13.0F);
      this.WingR.field_78804_l.add(new ModelBox(this.WingR, 56, 27, -20.0F, -0.5F, -8.0F, 20, 1, 16, 0.0F, true));
      this.WingL = new ModelRenderer(this);
      this.WingL.func_78793_a(8.0F, 13.5F, 13.0F);
      this.WingL.field_78804_l.add(new ModelBox(this.WingL, 56, 27, 0.0F, -0.5F, -8.0F, 20, 1, 16, 0.0F, false));
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 7.0F, 0.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 11, -6.0F, 7.0F, -3.0F, 12, 10, 8, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 42, 11, -7.0F, 4.0F, 21.0F, 14, 12, 2, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 30, -8.0F, 3.0F, 5.0F, 16, 14, 16, 0.0F, false));
      this.Head = new ModelRenderer(this);
      this.Head.func_78793_a(0.0F, 15.0F, -3.0F);
      this.Head.field_78804_l.add(new ModelBox(this.Head, 0, 0, -7.0F, -9.0F, -5.0F, 6, 6, 4, 0.0F, false));
      this.Head.field_78804_l.add(new ModelBox(this.Head, 0, 0, 1.0F, -9.0F, -5.0F, 6, 6, 4, 0.0F, false));
      this.cube_r1 = new ModelRenderer(this);
      this.cube_r1.func_78793_a(-4.0F, -6.0F, 1.0F);
      this.Head.func_78792_a(this.cube_r1);
      this.setRotationAngle(this.cube_r1, -0.3491F, 0.0F, 0.0F);
      this.cube_r1.field_78804_l.add(new ModelBox(this.cube_r1, 38, 5, 1.0F, 2.0F, 3.0F, 2, 3, 2, 0.0F, false));
      this.cube_r1.field_78804_l.add(new ModelBox(this.cube_r1, 38, 5, 5.0F, 2.0F, 3.0F, 2, 3, 2, 0.0F, false));
      this.cube_r1.field_78804_l.add(new ModelBox(this.cube_r1, 32, 0, -1.0F, 0.0F, 3.0F, 10, 2, 2, 0.0F, false));
      this.cube_r1.field_78804_l.add(new ModelBox(this.cube_r1, 21, 0, 7.0F, 0.0F, -3.0F, 2, 2, 6, 0.0F, false));
      this.cube_r1.field_78804_l.add(new ModelBox(this.cube_r1, 21, 0, -1.0F, 0.0F, -3.0F, 2, 2, 6, 0.0F, false));
      this.WingL2 = new ModelRenderer(this);
      this.WingL2.func_78793_a(8.0F, 19.5F, 13.0F);
      this.WingL2.field_78804_l.add(new ModelBox(this.WingL2, 56, 27, 0.0F, -0.5F, -8.0F, 20, 1, 16, 0.0F, false));
      this.WingR2 = new ModelRenderer(this);
      this.WingR2.func_78793_a(-8.0F, 19.5F, 13.0F);
      this.WingR2.field_78804_l.add(new ModelBox(this.WingR2, 56, 27, -20.0F, -0.5F, -8.0F, 20, 1, 16, 0.0F, true));
      this.Leg1 = new ModelRenderer(this);
      this.Leg1.func_78793_a(5.0F, 24.0F, 10.0F);
      this.setRotationAngle(this.Leg1, 0.3491F, 0.0F, 0.0F);
      this.Leg1.field_78804_l.add(new ModelBox(this.Leg1, 63, 0, -1.0F, -1.0F, -1.0F, 2, 6, 2, 0.0F, false));
      this.Leg2 = new ModelRenderer(this);
      this.Leg2.func_78793_a(-5.0F, 24.0F, 10.0F);
      this.setRotationAngle(this.Leg2, 0.3491F, 0.0F, 0.0F);
      this.Leg2.field_78804_l.add(new ModelBox(this.Leg2, 63, 0, -1.0F, -1.0F, -1.0F, 2, 6, 2, 0.0F, false));
      this.Leg3 = new ModelRenderer(this);
      this.Leg3.func_78793_a(-5.0F, 24.0F, 15.0F);
      this.setRotationAngle(this.Leg3, 0.3491F, 0.0F, 0.0F);
      this.Leg3.field_78804_l.add(new ModelBox(this.Leg3, 63, 0, -1.0F, -1.0F, -1.0F, 2, 6, 2, 0.0F, false));
      this.Leg4 = new ModelRenderer(this);
      this.Leg4.func_78793_a(5.0F, 24.0F, 15.0F);
      this.setRotationAngle(this.Leg4, 0.3491F, 0.0F, 0.0F);
      this.Leg4.field_78804_l.add(new ModelBox(this.Leg4, 63, 0, -1.0F, -1.0F, -1.0F, 2, 6, 2, 0.0F, false));
      this.Leg5 = new ModelRenderer(this);
      this.Leg5.func_78793_a(5.0F, 24.0F, 20.0F);
      this.setRotationAngle(this.Leg5, 0.3491F, 0.0F, 0.0F);
      this.Leg5.field_78804_l.add(new ModelBox(this.Leg5, 63, 0, -1.0F, -1.0F, -1.0F, 2, 6, 2, 0.0F, false));
      this.Leg6 = new ModelRenderer(this);
      this.Leg6.func_78793_a(-5.0F, 24.0F, 20.0F);
      this.setRotationAngle(this.Leg6, 0.3491F, 0.0F, 0.0F);
      this.Leg6.field_78804_l.add(new ModelBox(this.Leg6, 63, 0, -1.0F, -1.0F, -1.0F, 2, 6, 2, 0.0F, false));
      this.legs.add(this.Leg1);
      this.legs.add(this.Leg2);
      this.legs.add(this.Leg3);
      this.legs.add(this.Leg4);
      this.legs.add(this.Leg5);
      this.legs.add(this.Leg6);
      Collections.shuffle(this.legs);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.85F);
      this.WingR.func_78785_a(f5);
      this.WingL.func_78785_a(f5);
      this.WingL2.func_78785_a(f5);
      this.WingR2.func_78785_a(f5);
      GlStateManager.func_179084_k();
      this.Body.func_78785_a(f5);
      this.Head.func_78785_a(f5);
      this.Leg1.func_78785_a(f5);
      this.Leg2.func_78785_a(f5);
      this.Leg3.func_78785_a(f5);
      this.Leg4.func_78785_a(f5);
      this.Leg5.func_78785_a(f5);
      this.Leg6.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.WingL.field_78808_h = MathHelper.func_76134_b(ageInTicks * 1.5F) * (float)Math.PI * 0.15F;
      this.WingL2.field_78808_h = this.WingL.field_78808_h;
      this.WingR.field_78808_h = -this.WingL.field_78808_h;
      this.WingR2.field_78808_h = -this.WingL.field_78808_h;

      for(int i = 0; i < this.legs.size(); ++i) {
         ModelRenderer indiv_leg = (ModelRenderer)this.legs.get(i);
         indiv_leg.field_78795_f = 0.3491F + 0.2F * MathHelper.func_76126_a(0.3F * (ageInTicks + (float)(i * 15)));
      }

   }
}
