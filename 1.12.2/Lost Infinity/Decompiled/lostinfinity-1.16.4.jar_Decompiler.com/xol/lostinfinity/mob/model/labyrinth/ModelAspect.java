package xol.lostinfinity.mob.model.labyrinth;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelAspect extends ModelBase {
   public ModelRenderer head;
   public ModelRenderer headinside;
   public ModelRenderer horn1;
   public ModelRenderer horn2;
   public ModelRenderer horn3;
   public ModelRenderer horn4;
   public ModelRenderer horn5;
   public ModelRenderer horn6;
   public ModelRenderer backfin;

   public ModelAspect() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.horn3 = new ModelRenderer(this, 0, 55);
      this.horn3.func_78793_a(0.0F, 5.0F, 0.0F);
      this.horn3.func_78790_a(-5.0F, -5.5F, -9.5F, 2, 2, 4, 0.0F);
      this.setRotateAngle(this.horn3, (-(float)Math.PI / 6F), 0.0F, 0.0F);
      this.horn5 = new ModelRenderer(this, 15, 55);
      this.horn5.func_78793_a(0.0F, 5.0F, 0.0F);
      this.horn5.func_78790_a(-4.5F, -8.5F, -9.5F, 1, 1, 3, 0.0F);
      this.setRotateAngle(this.horn5, -0.12217305F, 0.0F, 0.0F);
      this.backfin = new ModelRenderer(this, 31, 37);
      this.backfin.func_78793_a(0.0F, 5.0F, 0.0F);
      this.backfin.func_78790_a(-3.5F, -0.5F, 3.0F, 7, 1, 8, 0.0F);
      this.setRotateAngle(this.backfin, (-(float)Math.PI / 6F), 0.0F, 0.0F);
      this.headinside = new ModelRenderer(this, 0, 26);
      this.headinside.func_78793_a(0.0F, 5.0F, 0.0F);
      this.headinside.func_78790_a(-4.0F, -4.0F, -4.0F, 8, 8, 8, 0.0F);
      this.horn1 = new ModelRenderer(this, 0, 43);
      this.horn1.func_78793_a(0.0F, 5.0F, 0.0F);
      this.horn1.func_78790_a(-5.5F, -4.5F, -7.0F, 3, 3, 8, 0.0F);
      this.setRotateAngle(this.horn1, (-(float)Math.PI / 4F), 0.0F, 0.0F);
      this.horn4 = new ModelRenderer(this, 0, 55);
      this.horn4.func_78793_a(0.0F, 5.0F, 0.0F);
      this.horn4.func_78790_a(3.0F, -5.5F, -9.5F, 2, 2, 4, 0.0F);
      this.setRotateAngle(this.horn4, (-(float)Math.PI / 6F), 0.0F, 0.0F);
      this.horn2 = new ModelRenderer(this, 0, 43);
      this.horn2.func_78793_a(0.0F, 5.0F, 0.0F);
      this.horn2.func_78790_a(2.5F, -4.5F, -7.0F, 3, 3, 8, 0.0F);
      this.setRotateAngle(this.horn2, (-(float)Math.PI / 4F), 0.0F, 0.0F);
      this.horn6 = new ModelRenderer(this, 15, 55);
      this.horn6.func_78793_a(0.0F, 5.0F, 0.0F);
      this.horn6.func_78790_a(3.5F, -8.5F, -9.5F, 1, 1, 3, 0.0F);
      this.setRotateAngle(this.horn6, -0.12217305F, 0.0F, 0.0F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, 5.0F, 0.0F);
      this.head.func_78790_a(-6.0F, -6.0F, -6.0F, 12, 12, 12, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.horn3.func_78785_a(f5);
      this.horn5.func_78785_a(f5);
      this.backfin.func_78785_a(f5);
      this.headinside.func_78785_a(f5);
      this.horn1.func_78785_a(f5);
      this.horn4.func_78785_a(f5);
      this.horn2.func_78785_a(f5);
      this.horn6.func_78785_a(f5);
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.3F + 0.5F * MathHelper.func_76126_a(f2 * 0.05F));
      this.head.func_78785_a(f5);
      GlStateManager.func_179084_k();
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.headinside.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.headinside.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.horn1.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.horn1.field_78795_f = headPitch * ((float)Math.PI / 180F) - ((float)Math.PI / 4F);
      this.horn2.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.horn2.field_78795_f = headPitch * ((float)Math.PI / 180F) - ((float)Math.PI / 4F);
      this.horn3.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.horn3.field_78795_f = headPitch * ((float)Math.PI / 180F) - ((float)Math.PI / 6F);
      this.horn4.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.horn4.field_78795_f = headPitch * ((float)Math.PI / 180F) - ((float)Math.PI / 6F);
      this.horn5.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.horn5.field_78795_f = headPitch * ((float)Math.PI / 180F) - 0.12217305F;
      this.horn6.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.horn6.field_78795_f = headPitch * ((float)Math.PI / 180F) - 0.12217305F;
      this.backfin.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.15F - ((float)Math.PI / 6F);
      this.backfin.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
   }
}
