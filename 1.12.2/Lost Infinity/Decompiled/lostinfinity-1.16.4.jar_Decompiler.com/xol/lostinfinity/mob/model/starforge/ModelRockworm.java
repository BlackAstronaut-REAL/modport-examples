package xol.lostinfinity.mob.model.starforge;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.starforge.EntityRockworm;

public class ModelRockworm extends ModelBase {
   private final ModelRenderer Body;
   private final ModelRenderer Body2;
   private final ModelRenderer Body3;
   private final ModelRenderer Body4;
   private final ModelRenderer Body5;
   private final ModelRenderer Body6;
   private List<ModelRenderer> Segments = new ArrayList();

   public ModelRockworm() {
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.Body = new ModelRenderer(this);
      this.Body.func_78793_a(0.0F, 17.5F, -3.0F);
      this.Body.field_78804_l.add(new ModelBox(this.Body, 0, 0, -6.0F, -6.0F, -5.0F, 12, 12, 10, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 3, 4, 2.0F, -5.0F, -6.0F, 1, 1, 1, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 3, 4, -3.0F, -5.0F, -6.0F, 1, 1, 1, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 3, 4, -5.0F, -3.0F, -6.0F, 1, 1, 1, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 3, 4, -5.0F, 2.0F, -6.0F, 1, 1, 1, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 3, 4, -3.0F, 4.0F, -6.0F, 1, 1, 1, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 3, 4, 4.0F, -3.0F, -6.0F, 1, 1, 1, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 3, 4, 4.0F, 2.0F, -6.0F, 1, 1, 1, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 3, 4, 4.0F, -0.5F, -6.0F, 1, 1, 1, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 3, 4, -5.0F, -0.5F, -6.0F, 1, 1, 1, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 3, 4, 2.0F, 4.0F, -6.0F, 1, 1, 1, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 3, 4, -0.5F, 4.0F, -6.0F, 1, 1, 1, 0.0F, false));
      this.Body.field_78804_l.add(new ModelBox(this.Body, 3, 4, -0.5F, -5.0F, -6.0F, 1, 1, 1, 0.0F, false));
      this.Body2 = new ModelRenderer(this);
      this.Body2.func_78793_a(0.0F, 0.0F, 4.0F);
      this.Body.func_78792_a(this.Body2);
      this.Body2.field_78804_l.add(new ModelBox(this.Body2, 20, 22, -6.0F, -6.0F, 0.0F, 12, 12, 10, -0.2F, false));
      this.Body2.field_78804_l.add(new ModelBox(this.Body2, 0, 23, -3.0F, -6.0F, 2.0F, 6, 1, 6, 0.0F, false));
      this.Body3 = new ModelRenderer(this);
      this.Body3.func_78793_a(0.0F, 0.0F, 9.0F);
      this.Body2.func_78792_a(this.Body3);
      this.Body3.field_78804_l.add(new ModelBox(this.Body3, 20, 22, -6.0F, -6.0F, 0.0F, 12, 12, 10, -0.4F, true));
      this.Body3.field_78804_l.add(new ModelBox(this.Body3, 0, 23, -3.0F, -6.0F, 2.0F, 6, 1, 6, 0.0F, false));
      this.Body4 = new ModelRenderer(this);
      this.Body4.func_78793_a(0.0F, 0.0F, 9.0F);
      this.Body3.func_78792_a(this.Body4);
      this.Body4.field_78804_l.add(new ModelBox(this.Body4, 20, 22, -6.0F, -6.0F, 0.0F, 12, 12, 10, -0.6F, false));
      this.Body4.field_78804_l.add(new ModelBox(this.Body4, 0, 23, -3.0F, -6.0F, 2.0F, 6, 1, 6, 0.0F, false));
      this.Body5 = new ModelRenderer(this);
      this.Body5.func_78793_a(0.0F, 0.0F, 8.0F);
      this.Body4.func_78792_a(this.Body5);
      this.Body5.field_78804_l.add(new ModelBox(this.Body5, 20, 22, -6.0F, -6.0F, 0.0F, 12, 12, 10, -0.8F, true));
      this.Body5.field_78804_l.add(new ModelBox(this.Body5, 0, 23, -3.0F, -5.5F, 2.0F, 6, 1, 6, 0.0F, false));
      this.Body6 = new ModelRenderer(this);
      this.Body6.func_78793_a(0.0F, 0.0F, 8.0F);
      this.Body5.func_78792_a(this.Body6);
      this.Body6.field_78804_l.add(new ModelBox(this.Body6, 0, 44, -6.0F, -6.0F, 0.0F, 12, 12, 8, -1.0F, false));
      this.Segments.add(this.Body);
      this.Segments.add(this.Body2);
      this.Segments.add(this.Body3);
      this.Segments.add(this.Body4);
      this.Segments.add(this.Body5);
      this.Segments.add(this.Body6);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      this.Body.func_78785_a(f5);
   }

   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
      modelRenderer.field_78795_f = x;
      modelRenderer.field_78796_g = y;
      modelRenderer.field_78808_h = z;
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
      EntityRockworm worm = (EntityRockworm)entityIn;
      if (worm.isAwake()) {
         float goalAngle = 0.0F;

         for(int i = 0; i < this.Segments.size(); ++i) {
            ModelRenderer piece = (ModelRenderer)this.Segments.get(i);
            switch (i) {
               case 0:
                  goalAngle = 0.1F * MathHelper.func_76126_a(ageInTicks * 0.1F);
                  break;
               case 1:
                  goalAngle = 0.2F * MathHelper.func_76126_a(ageInTicks * 0.1F);
                  break;
               case 2:
                  goalAngle = 0.2F * MathHelper.func_76126_a(ageInTicks * 0.1F);
                  break;
               case 3:
                  goalAngle = -0.4F * MathHelper.func_76126_a(ageInTicks * 0.1F);
                  break;
               case 4:
                  goalAngle = -0.4F * MathHelper.func_76126_a(ageInTicks * 0.1F);
                  break;
               case 5:
                  goalAngle = -0.4F * MathHelper.func_76126_a(ageInTicks * 0.1F);
            }

            if (Math.abs(piece.field_78796_g - goalAngle) > 0.01F) {
               if (piece.field_78796_g < goalAngle) {
                  piece.field_78796_g += 0.005F;
               } else {
                  piece.field_78796_g -= 0.005F;
               }
            } else {
               piece.field_78796_g = goalAngle;
            }
         }
      } else {
         for(int i = 0; i < this.Segments.size(); ++i) {
            float goalAngle = i == 0 ? 0.0F : 0.6F;
            ModelRenderer piece = (ModelRenderer)this.Segments.get(i);
            if (Math.abs(piece.field_78796_g - goalAngle) > 0.01F) {
               if (piece.field_78796_g < goalAngle) {
                  piece.field_78796_g += 0.005F;
               } else {
                  piece.field_78796_g -= 0.005F;
               }
            }
         }
      }

   }
}
