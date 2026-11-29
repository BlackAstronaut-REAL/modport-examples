package xol.lostinfinity.mob.model.galaxy;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelGalaxyGladiator extends ModelBase {
   public ModelRenderer head;
   public ModelRenderer body2;
   public ModelRenderer arml;
   public ModelRenderer head2;
   public ModelRenderer head3;
   public ModelRenderer head4;
   public ModelRenderer head5;
   public ModelRenderer body;
   public ModelRenderer body3;
   public ModelRenderer armr;
   public ModelRenderer tentacle1;
   public ModelRenderer tentacle2;
   public ModelRenderer tentacle3;
   public ModelRenderer tentacle4;
   public ModelRenderer tentacle5;
   public ModelRenderer bodyinside;
   public ModelRenderer weapon;
   public ModelRenderer shield;

   public ModelGalaxyGladiator() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.body2 = new ModelRenderer(this, 18, 48);
      this.body2.field_78809_i = true;
      this.body2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.body2.func_78790_a(2.0F, 0.0F, 2.0F, 1, 12, 4, 0.0F);
      this.body3 = new ModelRenderer(this, 18, 48);
      this.body3.func_78793_a(0.0F, 0.0F, 0.0F);
      this.body3.func_78790_a(-3.0F, 0.0F, 2.0F, 1, 12, 4, 0.0F);
      this.head3 = new ModelRenderer(this, 32, 0);
      this.head3.func_78793_a(0.0F, -0.5F, 0.0F);
      this.head3.func_78790_a(-4.0F, -8.0F, -4.0F, 1, 3, 8, 0.0F);
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78793_a(0.0F, -0.5F, 0.0F);
      this.head.func_78790_a(-3.0F, -8.5F, -4.5F, 6, 9, 9, 0.0F);
      this.tentacle4 = new ModelRenderer(this, 0, 24);
      this.tentacle4.func_78793_a(2.5F, 12.0F, 1.0F);
      this.tentacle4.func_78790_a(-0.5F, 0.0F, -0.5F, 1, 8, 1, 0.0F);
      this.body = new ModelRenderer(this, 6, 20);
      this.body.func_78793_a(0.0F, 0.0F, 0.0F);
      this.body.func_78790_a(-4.0F, 0.0F, -2.0F, 8, 12, 4, 0.0F);
      this.tentacle1 = new ModelRenderer(this, 0, 24);
      this.tentacle1.func_78793_a(0.0F, 12.0F, -1.0F);
      this.tentacle1.func_78790_a(1.25F, 0.0F, -0.5F, 1, 8, 1, 0.0F);
      this.bodyinside = new ModelRenderer(this, 0, 36);
      this.bodyinside.func_78793_a(0.0F, 0.0F, 0.0F);
      this.bodyinside.func_78790_a(-3.5F, 0.5F, -1.5F, 7, 11, 3, 0.0F);
      this.head2 = new ModelRenderer(this, 32, 0);
      this.head2.func_78793_a(0.0F, -0.5F, 0.0F);
      this.head2.func_78790_a(3.0F, -8.0F, -4.0F, 1, 3, 8, 0.0F);
      this.head4 = new ModelRenderer(this, 53, 0);
      this.head4.func_78793_a(0.0F, -0.5F, 0.0F);
      this.head4.func_78790_a(3.0F, -5.0F, -4.0F, 1, 5, 2, 0.0F);
      this.tentacle5 = new ModelRenderer(this, 0, 24);
      this.tentacle5.func_78793_a(0.0F, 12.0F, -1.0F);
      this.tentacle5.func_78790_a(-1.25F, 0.0F, -0.5F, 1, 8, 1, 0.0F);
      this.head5 = new ModelRenderer(this, 53, 0);
      this.head5.func_78793_a(0.0F, -0.5F, 0.0F);
      this.head5.func_78790_a(-4.0F, -5.0F, -4.0F, 1, 5, 2, 0.0F);
      this.arml = new ModelRenderer(this, 40, 16);
      this.arml.field_78809_i = true;
      this.arml.func_78793_a(5.0F, 2.0F, 0.0F);
      this.arml.func_78790_a(-1.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F);
      this.tentacle2 = new ModelRenderer(this, 0, 24);
      this.tentacle2.func_78793_a(-2.5F, 12.0F, 1.0F);
      this.tentacle2.func_78790_a(-0.5F, 0.0F, -0.5F, 1, 8, 1, 0.0F);
      this.weapon = new ModelRenderer(this, 40, 47);
      this.weapon.func_78793_a(-5.0F, 2.0F, 0.0F);
      this.weapon.func_78790_a(-2.0F, 3.0F, -12.0F, 1, 6, 10, 0.0F);
      this.setRotateAngle(this.weapon, 0.0F, 0.0F, 0.34906584F);
      this.armr = new ModelRenderer(this, 40, 16);
      this.armr.func_78793_a(-5.0F, 2.0F, 0.0F);
      this.armr.func_78790_a(-3.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F);
      this.setRotateAngle(this.armr, 0.0F, 0.0F, 0.34906584F);
      this.tentacle3 = new ModelRenderer(this, 0, 24);
      this.tentacle3.func_78793_a(0.0F, 12.0F, 1.0F);
      this.tentacle3.func_78790_a(-0.5F, 0.0F, -0.5F, 1, 8, 1, 0.0F);
      this.shield = new ModelRenderer(this, 25, 33);
      this.shield.func_78793_a(5.0F, 2.0F, 0.0F);
      this.shield.func_78790_a(2.5F, 0.0F, -4.0F, 1, 8, 8, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.6F + 0.2F * MathHelper.func_76126_a(f2 * 0.1F));
      this.tentacle4.func_78785_a(f5);
      this.tentacle5.func_78785_a(f5);
      this.tentacle2.func_78785_a(f5);
      this.bodyinside.func_78785_a(f5);
      this.weapon.func_78785_a(f5);
      this.tentacle1.func_78785_a(f5);
      this.tentacle3.func_78785_a(f5);
      GlStateManager.func_179084_k();
      this.body2.func_78785_a(f5);
      this.body3.func_78785_a(f5);
      this.head3.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.head2.func_78785_a(f5);
      this.head4.func_78785_a(f5);
      this.head5.func_78785_a(f5);
      this.arml.func_78785_a(f5);
      this.armr.func_78785_a(f5);
      this.shield.func_78785_a(f5);
   }

   public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.tentacle1.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.05F + 0.55F;
      this.tentacle2.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.05F + 0.55F;
      this.tentacle3.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.05F + 0.55F;
      this.tentacle4.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.05F + 0.55F;
      this.tentacle5.field_78795_f = MathHelper.func_76134_b(ageInTicks * 0.1F) * (float)Math.PI * 0.05F + 0.55F;
      this.head.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.head2.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head2.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.head3.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head3.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.head4.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head4.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.head5.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head5.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.armr.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 2.0F * limbSwingAmount * 0.5F;
      this.weapon.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F + (float)Math.PI) * 2.0F * limbSwingAmount * 0.5F;
      this.arml.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 2.0F * limbSwingAmount * 0.5F;
      this.shield.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662F) * 2.0F * limbSwingAmount * 0.5F;
   }
}
