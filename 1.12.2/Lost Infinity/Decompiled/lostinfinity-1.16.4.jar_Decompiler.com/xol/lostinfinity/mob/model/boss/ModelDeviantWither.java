package xol.lostinfinity.mob.model.boss;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelDeviantWither extends ModelBase {
   private final ModelRenderer BackFinsL;
   private final ModelRenderer BackFinL4_r1;
   private final ModelRenderer BackFinL3_r1;
   private final ModelRenderer BackFinL2_r1;
   private final ModelRenderer BackFinL1_r1;
   private final ModelRenderer BackFinsR;
   private final ModelRenderer BackFinR4_r1;
   private final ModelRenderer BackFinR3_r1;
   private final ModelRenderer BackFinR2_r1;
   private final ModelRenderer BackFinR1_r1;
   private final ModelRenderer head1;
   private final ModelRenderer head2;
   private final ModelRenderer head3;
   private final ModelRenderer bb_main;
   private final ModelRenderer BackConnector_r1;
   private final ModelRenderer ConnectorFin2_r1;
   private final ModelRenderer ConnectorFin1_r1;
   private final ModelRenderer LowerBody_r1;

   public ModelDeviantWither() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.BackFinsL = new ModelRenderer(this);
      this.BackFinsL.func_78793_a(0.0F, 2.0F, 6.0F);
      this.BackFinL4_r1 = new ModelRenderer(this);
      this.BackFinL4_r1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.BackFinsL.func_78792_a(this.BackFinL4_r1);
      this.setRotationAngle(this.BackFinL4_r1, 0.0F, 0.0F, 2.618F);
      this.BackFinL4_r1.field_78804_l.add(new ModelBox(this.BackFinL4_r1, 55, 35, -0.5F, -19.0F, 1.5F, 3, 18, 1, 0.0F, false));
      this.BackFinL3_r1 = new ModelRenderer(this);
      this.BackFinL3_r1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.BackFinsL.func_78792_a(this.BackFinL3_r1);
      this.setRotationAngle(this.BackFinL3_r1, 0.0F, 0.0F, 2.0944F);
      this.BackFinL3_r1.field_78804_l.add(new ModelBox(this.BackFinL3_r1, 55, 35, 1.5F, -19.0F, -0.5F, 3, 18, 1, 0.0F, false));
      this.BackFinL2_r1 = new ModelRenderer(this);
      this.BackFinL2_r1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.BackFinsL.func_78792_a(this.BackFinL2_r1);
      this.setRotationAngle(this.BackFinL2_r1, 0.0F, 0.0F, 1.2217F);
      this.BackFinL2_r1.field_78804_l.add(new ModelBox(this.BackFinL2_r1, 55, 35, 1.5F, -17.0F, 0.5F, 3, 18, 1, 0.0F, false));
      this.BackFinL1_r1 = new ModelRenderer(this);
      this.BackFinL1_r1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.BackFinsL.func_78792_a(this.BackFinL1_r1);
      this.setRotationAngle(this.BackFinL1_r1, 0.0F, 0.0F, 0.5236F);
      this.BackFinL1_r1.field_78804_l.add(new ModelBox(this.BackFinL1_r1, 55, 35, 0.5F, -15.0F, -0.5F, 3, 18, 1, 0.0F, false));
      this.BackFinsR = new ModelRenderer(this);
      this.BackFinsR.func_78793_a(0.0F, 2.0F, 6.0F);
      this.BackFinR4_r1 = new ModelRenderer(this);
      this.BackFinR4_r1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.BackFinsR.func_78792_a(this.BackFinR4_r1);
      this.setRotationAngle(this.BackFinR4_r1, 0.0F, 0.0F, -2.618F);
      this.BackFinR4_r1.field_78804_l.add(new ModelBox(this.BackFinR4_r1, 55, 35, -2.5F, -19.0F, 1.4F, 3, 18, 1, 0.0F, true));
      this.BackFinR3_r1 = new ModelRenderer(this);
      this.BackFinR3_r1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.BackFinsR.func_78792_a(this.BackFinR3_r1);
      this.setRotationAngle(this.BackFinR3_r1, 0.0F, 0.0F, -2.0944F);
      this.BackFinR3_r1.field_78804_l.add(new ModelBox(this.BackFinR3_r1, 55, 35, -4.5F, -19.0F, -0.5F, 3, 18, 1, 0.0F, true));
      this.BackFinR2_r1 = new ModelRenderer(this);
      this.BackFinR2_r1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.BackFinsR.func_78792_a(this.BackFinR2_r1);
      this.setRotationAngle(this.BackFinR2_r1, 0.0F, 0.0F, -1.2217F);
      this.BackFinR2_r1.field_78804_l.add(new ModelBox(this.BackFinR2_r1, 55, 35, -4.5F, -17.0F, 0.5F, 3, 18, 1, 0.0F, true));
      this.BackFinR1_r1 = new ModelRenderer(this);
      this.BackFinR1_r1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.BackFinsR.func_78792_a(this.BackFinR1_r1);
      this.setRotationAngle(this.BackFinR1_r1, 0.0F, 0.0F, -0.5236F);
      this.BackFinR1_r1.field_78804_l.add(new ModelBox(this.BackFinR1_r1, 55, 35, -3.5F, -15.0F, -0.5F, 3, 18, 1, 0.0F, true));
      this.head1 = new ModelRenderer(this);
      this.head1.func_78793_a(0.0F, 1.0F, 0.0F);
      this.head1.field_78804_l.add(new ModelBox(this.head1, 0, 0, -4.0F, -4.0F, -4.0F, 8, 8, 8, 0.0F, false));
      this.head2 = new ModelRenderer(this);
      this.head2.func_78793_a(-10.0F, 2.0F, 1.0F);
      this.head2.field_78804_l.add(new ModelBox(this.head2, 0, 16, -4.0F, -4.0F, -4.0F, 8, 8, 8, 0.0F, false));
      this.head3 = new ModelRenderer(this);
      this.head3.func_78793_a(10.0F, 2.0F, 1.0F);
      this.head3.field_78804_l.add(new ModelBox(this.head3, 32, 0, -4.0F, -4.0F, -4.0F, 8, 8, 8, 0.0F, false));
      this.bb_main = new ModelRenderer(this);
      this.bb_main.func_78793_a(0.0F, 24.0F, 0.0F);
      this.bb_main.field_78804_l.add(new ModelBox(this.bb_main, 0, 34, -1.5F, -19.0F, -1.5F, 3, 14, 3, 0.0F, false));
      this.BackConnector_r1 = new ModelRenderer(this);
      this.BackConnector_r1.func_78793_a(0.0F, -10.0F, 0.0F);
      this.bb_main.func_78792_a(this.BackConnector_r1);
      this.setRotationAngle(this.BackConnector_r1, -0.7854F, 0.0F, 0.0F);
      this.BackConnector_r1.field_78804_l.add(new ModelBox(this.BackConnector_r1, 40, 35, -1.5F, -14.0F, -3.5F, 3, 12, 3, 0.25F, false));
      this.ConnectorFin2_r1 = new ModelRenderer(this);
      this.ConnectorFin2_r1.func_78793_a(0.0F, -14.0F, 0.0F);
      this.bb_main.func_78792_a(this.ConnectorFin2_r1);
      this.setRotationAngle(this.ConnectorFin2_r1, 0.0F, 0.0F, -0.6981F);
      this.ConnectorFin2_r1.field_78804_l.add(new ModelBox(this.ConnectorFin2_r1, 23, 33, -11.0F, -10.0F, 0.5F, 6, 14, 1, 0.0F, false));
      this.ConnectorFin2_r1.field_78804_l.add(new ModelBox(this.ConnectorFin2_r1, 13, 33, -5.0F, -10.0F, -1.0F, 2, 14, 2, 0.0F, false));
      this.ConnectorFin1_r1 = new ModelRenderer(this);
      this.ConnectorFin1_r1.func_78793_a(0.0F, -14.0F, 0.0F);
      this.bb_main.func_78792_a(this.ConnectorFin1_r1);
      this.setRotationAngle(this.ConnectorFin1_r1, 0.0F, 0.0F, 0.6981F);
      this.ConnectorFin1_r1.field_78804_l.add(new ModelBox(this.ConnectorFin1_r1, 23, 33, 5.0F, -10.0F, 0.5F, 6, 14, 1, 0.0F, true));
      this.ConnectorFin1_r1.field_78804_l.add(new ModelBox(this.ConnectorFin1_r1, 13, 33, 3.0F, -10.0F, -1.0F, 2, 14, 2, 0.0F, true));
      this.LowerBody_r1 = new ModelRenderer(this);
      this.LowerBody_r1.func_78793_a(0.0F, -5.0F, 0.0F);
      this.bb_main.func_78792_a(this.LowerBody_r1);
      this.setRotationAngle(this.LowerBody_r1, 0.4363F, 0.0F, 0.0F);
      this.LowerBody_r1.field_78804_l.add(new ModelBox(this.LowerBody_r1, 0, 53, -1.5F, -1.0F, -1.5F, 3, 6, 3, -0.25F, false));
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.BackFinsL.func_78785_a(f5);
      this.BackFinsR.func_78785_a(f5);
      this.head1.func_78785_a(f5);
      this.head2.func_78785_a(f5);
      this.head3.func_78785_a(f5);
      this.bb_main.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      this.head1.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head1.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.head2.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head2.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.head3.field_78796_g = netHeadYaw * ((float)Math.PI / 180F);
      this.head3.field_78795_f = headPitch * ((float)Math.PI / 180F);
      this.LowerBody_r1.field_78795_f = (float)((double)0.3F + (double)0.3F * Math.sin((double)(ageInTicks * 0.1F)));
      this.BackFinR4_r1.field_78795_f = (float)((double)-0.3F + (double)0.5F * Math.sin((double)(ageInTicks * 0.1F)));
      this.BackFinR3_r1.field_78795_f = (float)((double)-0.3F + (double)0.5F * Math.sin((double)((ageInTicks + 20.0F) * 0.1F)));
      this.BackFinR2_r1.field_78795_f = (float)((double)-0.3F + (double)0.5F * Math.sin((double)((ageInTicks + 40.0F) * 0.1F)));
      this.BackFinR1_r1.field_78795_f = (float)((double)-0.3F + (double)0.5F * Math.sin((double)((ageInTicks + 60.0F) * 0.1F)));
      this.BackFinL1_r1.field_78795_f = (float)((double)-0.3F + (double)0.5F * Math.sin((double)(ageInTicks * 0.1F)));
      this.BackFinL2_r1.field_78795_f = (float)((double)-0.3F + (double)0.5F * Math.sin((double)((ageInTicks + 20.0F) * 0.1F)));
      this.BackFinL3_r1.field_78795_f = (float)((double)-0.3F + (double)0.5F * Math.sin((double)((ageInTicks + 40.0F) * 0.1F)));
      this.BackFinL4_r1.field_78795_f = (float)((double)-0.3F + (double)0.5F * Math.sin((double)((ageInTicks + 60.0F) * 0.1F)));
   }
}
