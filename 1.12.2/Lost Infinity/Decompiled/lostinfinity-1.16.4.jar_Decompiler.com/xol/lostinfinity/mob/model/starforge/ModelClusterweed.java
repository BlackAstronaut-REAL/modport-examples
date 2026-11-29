package xol.lostinfinity.mob.model.starforge;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelClusterweed extends ModelBase {
   private final ModelRenderer Orb;
   private final ModelRenderer OrbInner;
   private final ModelRenderer OrbInner2;
   private final ModelRenderer Body;
   private final ModelRenderer Needle1;
   private final ModelRenderer Needle2;
   private final ModelRenderer Needle3;
   private final ModelRenderer Needle4;
   private final ModelRenderer Needle5;
   private final ModelRenderer Needle6;
   private final ModelRenderer Needle7;
   private final ModelRenderer Needle8;
   private final ModelRenderer Needle9;
   private final ModelRenderer Needle10;
   private final ModelRenderer Needle11;
   private final ModelRenderer Needle12;
   private final ModelRenderer Needle13;
   private final ModelRenderer Needle14;
   private final ModelRenderer Needle15;
   private final ModelRenderer Needle16;
   private List<ModelRenderer> needles = new ArrayList();

   public ModelClusterweed() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Orb = new ModelRenderer(this);
      this.Orb.func_78793_a(0.0F, -6.0F, 0.0F);
      this.Orb.field_78804_l.add(new ModelBox(this.Orb, 16, 26, -6.0F, -6.0F, -6.0F, 12, 12, 12, 0.0F, false));
      this.OrbInner = new ModelRenderer(this);
      this.OrbInner.func_78793_a(0.0F, -6.0F, 0.0F);
      this.OrbInner.field_78804_l.add(new ModelBox(this.OrbInner, 16, 26, -6.0F, -6.0F, -6.0F, 12, 12, 12, -2.0F, false));
      this.OrbInner2 = new ModelRenderer(this);
      this.OrbInner2.func_78793_a(-3.0F, -9.0F, 3.0F);
      this.OrbInner2.field_78804_l.add(new ModelBox(this.OrbInner2, 0, 51, 0.0F, 0.0F, -6.0F, 6, 6, 6, -1.0F, false));
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 22.0F, 0.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 0, 0.0F, -22.0F, -6.0F, 1, 24, 12, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 28, 0, -6.0F, -22.0F, 0.0F, 12, 24, 1, 0.0F, false));
      this.Needle1 = new ModelRenderer(this);
      this.Needle1.func_78793_a(0.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.Needle1, -1.309F, 0.0F, 0.0F);
      this.Needle1.field_78804_l.add(new ModelBox(this.Needle1, 58, 0, -0.5F, -16.0F, -0.5F, 1, 12, 1, 0.0F, false));
      this.Needle2 = new ModelRenderer(this);
      this.Needle2.func_78793_a(0.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.Needle2, -1.309F, -0.3927F, 0.0F);
      this.Needle2.field_78804_l.add(new ModelBox(this.Needle2, 58, 0, -0.5F, -16.0F, -0.5F, 1, 12, 1, 0.0F, false));
      this.Needle3 = new ModelRenderer(this);
      this.Needle3.func_78793_a(0.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.Needle3, -1.309F, -0.7854F, 0.0F);
      this.Needle3.field_78804_l.add(new ModelBox(this.Needle3, 58, 0, -0.5F, -16.0F, -0.5F, 1, 12, 1, 0.0F, false));
      this.Needle4 = new ModelRenderer(this);
      this.Needle4.func_78793_a(0.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.Needle4, -1.309F, -1.1781F, 0.0F);
      this.Needle4.field_78804_l.add(new ModelBox(this.Needle4, 58, 0, -0.5F, -16.0F, -0.5F, 1, 12, 1, 0.0F, false));
      this.Needle5 = new ModelRenderer(this);
      this.Needle5.func_78793_a(0.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.Needle5, -1.309F, -1.5708F, 0.0F);
      this.Needle5.field_78804_l.add(new ModelBox(this.Needle5, 58, 0, -0.5F, -16.0F, -0.5F, 1, 12, 1, 0.0F, false));
      this.Needle6 = new ModelRenderer(this);
      this.Needle6.func_78793_a(0.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.Needle6, -1.309F, -1.9635F, 0.0F);
      this.Needle6.field_78804_l.add(new ModelBox(this.Needle6, 58, 0, -0.5F, -16.0F, -0.5F, 1, 12, 1, 0.0F, false));
      this.Needle7 = new ModelRenderer(this);
      this.Needle7.func_78793_a(0.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.Needle7, -1.309F, -2.3562F, 0.0F);
      this.Needle7.field_78804_l.add(new ModelBox(this.Needle7, 58, 0, -0.5F, -16.0F, -0.5F, 1, 12, 1, 0.0F, false));
      this.Needle8 = new ModelRenderer(this);
      this.Needle8.func_78793_a(0.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.Needle8, -1.309F, -2.7489F, 0.0F);
      this.Needle8.field_78804_l.add(new ModelBox(this.Needle8, 58, 0, -0.5F, -16.0F, -0.5F, 1, 12, 1, 0.0F, false));
      this.Needle9 = new ModelRenderer(this);
      this.Needle9.func_78793_a(0.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.Needle9, -1.309F, 3.1416F, 0.0F);
      this.Needle9.field_78804_l.add(new ModelBox(this.Needle9, 58, 0, -0.5F, -16.0F, -0.5F, 1, 12, 1, 0.0F, false));
      this.Needle10 = new ModelRenderer(this);
      this.Needle10.func_78793_a(0.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.Needle10, -1.309F, 2.7489F, 0.0F);
      this.Needle10.field_78804_l.add(new ModelBox(this.Needle10, 58, 0, -0.5F, -16.0F, -0.5F, 1, 12, 1, 0.0F, false));
      this.Needle11 = new ModelRenderer(this);
      this.Needle11.func_78793_a(0.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.Needle11, -1.309F, 2.3562F, 0.0F);
      this.Needle11.field_78804_l.add(new ModelBox(this.Needle11, 58, 0, -0.5F, -16.0F, -0.5F, 1, 12, 1, 0.0F, false));
      this.Needle12 = new ModelRenderer(this);
      this.Needle12.func_78793_a(0.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.Needle12, -1.309F, 1.9635F, 0.0F);
      this.Needle12.field_78804_l.add(new ModelBox(this.Needle12, 58, 0, -0.5F, -16.0F, -0.5F, 1, 12, 1, 0.0F, false));
      this.Needle13 = new ModelRenderer(this);
      this.Needle13.func_78793_a(0.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.Needle13, -1.309F, 1.5708F, 0.0F);
      this.Needle13.field_78804_l.add(new ModelBox(this.Needle13, 58, 0, -0.5F, -16.0F, -0.5F, 1, 12, 1, 0.0F, false));
      this.Needle14 = new ModelRenderer(this);
      this.Needle14.func_78793_a(0.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.Needle14, -1.309F, 1.1781F, 0.0F);
      this.Needle14.field_78804_l.add(new ModelBox(this.Needle14, 58, 0, -0.5F, -16.0F, -0.5F, 1, 12, 1, 0.0F, false));
      this.Needle15 = new ModelRenderer(this);
      this.Needle15.func_78793_a(0.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.Needle15, -1.309F, 0.7854F, 0.0F);
      this.Needle15.field_78804_l.add(new ModelBox(this.Needle15, 58, 0, -0.5F, -16.0F, -0.5F, 1, 12, 1, 0.0F, false));
      this.Needle16 = new ModelRenderer(this);
      this.Needle16.func_78793_a(0.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.Needle16, -1.309F, 0.3927F, 0.0F);
      this.Needle16.field_78804_l.add(new ModelBox(this.Needle16, 58, 0, -0.5F, -16.0F, -0.5F, 1, 12, 1, 0.0F, false));
      this.needles.add(this.Needle1);
      this.needles.add(this.Needle2);
      this.needles.add(this.Needle3);
      this.needles.add(this.Needle4);
      this.needles.add(this.Needle5);
      this.needles.add(this.Needle6);
      this.needles.add(this.Needle7);
      this.needles.add(this.Needle8);
      this.needles.add(this.Needle9);
      this.needles.add(this.Needle10);
      this.needles.add(this.Needle11);
      this.needles.add(this.Needle12);
      this.needles.add(this.Needle13);
      this.needles.add(this.Needle14);
      this.needles.add(this.Needle15);
      this.needles.add(this.Needle16);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.OrbInner2.func_78785_a(f5);
      this.Body.func_78785_a(f5);
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.6F);
      this.Needle1.func_78785_a(f5);
      this.Needle2.func_78785_a(f5);
      this.Needle3.func_78785_a(f5);
      this.Needle4.func_78785_a(f5);
      this.Needle5.func_78785_a(f5);
      this.Needle6.func_78785_a(f5);
      this.Needle7.func_78785_a(f5);
      this.Needle8.func_78785_a(f5);
      this.Needle9.func_78785_a(f5);
      this.Needle10.func_78785_a(f5);
      this.Needle11.func_78785_a(f5);
      this.Needle12.func_78785_a(f5);
      this.Needle13.func_78785_a(f5);
      this.Needle14.func_78785_a(f5);
      this.Needle15.func_78785_a(f5);
      this.Needle16.func_78785_a(f5);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.6F);
      this.OrbInner.func_78785_a(f5);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.5F);
      this.Orb.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      for(int i = 0; i < this.needles.size(); ++i) {
         ModelRenderer need = (ModelRenderer)this.needles.get(i);
         need.field_78795_f = -1.309F + 0.1F * MathHelper.func_76126_a((ageInTicks + (float)(i * 5)) * 0.1F);
      }

   }
}
