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
import xol.lostinfinity.mob.entity.starforge.EntityGiantRockslug;
import xol.lostinfinity.mob.entity.starforge.EntityRockslug;

public class ModelRockslug extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer faceTendril1;
   private final ModelRenderer faceTendril2;
   private final ModelRenderer faceTendril3;
   private final ModelRenderer faceTendril4;
   private final ModelRenderer faceTendril5;
   private final ModelRenderer faceTendril6;
   private final ModelRenderer faceTendril7;
   private final ModelRenderer faceTendril8;
   private final ModelRenderer chargers;
   private final ModelRenderer Crystal;
   private List<ModelRenderer> tendrils = new ArrayList();

   public ModelRockslug() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 7.0F, 0.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 0, -6.0F, 4.0F, 0.0F, 12, 8, 16, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 6, 3.0F, 12.0F, 5.0F, 1, 1, 7, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 6, -4.0F, 12.0F, 5.0F, 1, 1, 7, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 6, -2.0F, 12.0F, 5.0F, 1, 1, 7, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 6, 1.0F, 12.0F, 5.0F, 1, 1, 7, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 42, 26, 0.0F, 4.0F, -5.0F, 6, 8, 5, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 42, 26, -6.0F, 4.0F, -5.0F, 6, 8, 5, 0.0F, true));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 24, -5.0F, -3.0F, 12.0F, 10, 16, 16, 0.0F, false));
      this.faceTendril1 = new ModelRenderer(this);
      this.faceTendril1.func_78793_a(4.5F, 9.5F, 0.0F);
      this.Body.func_78792_a(this.faceTendril1);
      this.faceTendril1.field_78804_l.add(new ModelBox(this.faceTendril1, 42, 4, -0.5F, -0.5F, -9.0F, 1, 1, 10, 0.0F, false));
      this.faceTendril2 = new ModelRenderer(this);
      this.faceTendril2.func_78793_a(2.5F, 9.5F, 0.0F);
      this.Body.func_78792_a(this.faceTendril2);
      this.faceTendril2.field_78804_l.add(new ModelBox(this.faceTendril2, 42, 4, -0.5F, -0.5F, -9.0F, 1, 1, 10, 0.0F, false));
      this.faceTendril3 = new ModelRenderer(this);
      this.faceTendril3.func_78793_a(-4.5F, 9.5F, 0.0F);
      this.Body.func_78792_a(this.faceTendril3);
      this.faceTendril3.field_78804_l.add(new ModelBox(this.faceTendril3, 42, 4, -0.5F, -0.5F, -9.0F, 1, 1, 10, 0.0F, false));
      this.faceTendril4 = new ModelRenderer(this);
      this.faceTendril4.func_78793_a(-2.5F, 9.5F, 0.0F);
      this.Body.func_78792_a(this.faceTendril4);
      this.faceTendril4.field_78804_l.add(new ModelBox(this.faceTendril4, 42, 4, -0.5F, -0.5F, -9.0F, 1, 1, 10, 0.0F, false));
      this.faceTendril5 = new ModelRenderer(this);
      this.faceTendril5.func_78793_a(2.5F, 6.5F, 0.0F);
      this.Body.func_78792_a(this.faceTendril5);
      this.faceTendril5.field_78804_l.add(new ModelBox(this.faceTendril5, 42, 4, -0.5F, -0.5F, -9.0F, 1, 1, 10, 0.0F, false));
      this.faceTendril6 = new ModelRenderer(this);
      this.faceTendril6.func_78793_a(-2.5F, 6.5F, 0.0F);
      this.Body.func_78792_a(this.faceTendril6);
      this.faceTendril6.field_78804_l.add(new ModelBox(this.faceTendril6, 42, 4, -0.5F, -0.5F, -9.0F, 1, 1, 10, 0.0F, false));
      this.faceTendril7 = new ModelRenderer(this);
      this.faceTendril7.func_78793_a(-4.5F, 6.5F, 0.0F);
      this.Body.func_78792_a(this.faceTendril7);
      this.faceTendril7.field_78804_l.add(new ModelBox(this.faceTendril7, 42, 4, -0.5F, -0.5F, -9.0F, 1, 1, 10, 0.0F, false));
      this.faceTendril8 = new ModelRenderer(this);
      this.faceTendril8.func_78793_a(4.5F, 6.5F, 0.0F);
      this.Body.func_78792_a(this.faceTendril8);
      this.faceTendril8.field_78804_l.add(new ModelBox(this.faceTendril8, 42, 4, -0.5F, -0.5F, -9.0F, 1, 1, 10, 0.0F, false));
      this.chargers = new ModelRenderer(this);
      this.chargers.func_78793_a(0.0F, 7.0F, 6.0F);
      this.Body.func_78792_a(this.chargers);
      this.chargers.field_78804_l.add(new ModelBox(this.chargers, 0, 26, 2.0F, -4.0F, -5.0F, 3, 8, 3, 0.0F, false));
      this.chargers.field_78804_l.add(new ModelBox(this.chargers, 0, 26, -5.0F, -4.0F, -5.0F, 3, 8, 3, 0.0F, false));
      this.chargers.field_78804_l.add(new ModelBox(this.chargers, 0, 26, -5.0F, -4.0F, 2.0F, 3, 8, 3, 0.0F, false));
      this.chargers.field_78804_l.add(new ModelBox(this.chargers, 0, 26, 2.0F, -4.0F, 2.0F, 3, 8, 3, 0.0F, false));
      this.Crystal = new ModelRenderer(this);
      this.Crystal.func_78793_a(0.0F, 17.0F, 5.0F);
      this.Crystal.field_78804_l.add(new ModelBox(this.Crystal, 46, 48, 4.5F, -9.0F, 11.0F, 1, 8, 8, 0.0F, false));
      this.Crystal.field_78804_l.add(new ModelBox(this.Crystal, 46, 48, -5.5F, -9.0F, 11.0F, 1, 8, 8, 0.0F, true));
      this.tendrils.add(this.faceTendril1);
      this.tendrils.add(this.faceTendril2);
      this.tendrils.add(this.faceTendril3);
      this.tendrils.add(this.faceTendril4);
      this.tendrils.add(this.faceTendril5);
      this.tendrils.add(this.faceTendril6);
      this.tendrils.add(this.faceTendril7);
      this.tendrils.add(this.faceTendril8);
      Collections.shuffle(this.tendrils);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Body.func_78785_a(f5);
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.35F);
      this.Crystal.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      for(int i = 0; i < this.tendrils.size(); ++i) {
         ModelRenderer tendril = (ModelRenderer)this.tendrils.get(i);
         tendril.field_78795_f = 0.2F * MathHelper.func_76126_a(0.3F * (ageInTicks + (float)(i * 15)));
      }

      float dist = 0.0F;
      if (entityIn instanceof EntityGiantRockslug) {
         EntityGiantRockslug slug = (EntityGiantRockslug)entityIn;
         dist = slug.getChargerOffset();
      } else {
         EntityRockslug slug = (EntityRockslug)entityIn;
         dist = slug.getChargerOffset();
      }

      this.chargers.field_82908_p = -dist;
   }
}
