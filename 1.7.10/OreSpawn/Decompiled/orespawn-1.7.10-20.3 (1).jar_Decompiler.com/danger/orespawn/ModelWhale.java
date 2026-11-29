package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelWhale extends ModelBase {
   ModelRenderer belly;
   ModelRenderer body;
   ModelRenderer back;
   ModelRenderer tail1;
   ModelRenderer tail2;
   ModelRenderer tailfin1;
   ModelRenderer tailfin2;
   ModelRenderer backfin;
   ModelRenderer head;
   ModelRenderer jaw;
   ModelRenderer lfin1;
   ModelRenderer lfin2;
   ModelRenderer rfin1;
   ModelRenderer rfin2;

   public ModelWhale() {
      this.field_78090_t = 256;
      this.field_78089_u = 256;
      this.belly = new ModelRenderer(this, 0, 92);
      this.belly.func_78789_a(-6.0F, 0.0F, 0.0F, 12, 2, 32);
      this.belly.func_78793_a(0.0F, 22.0F, 6.0F);
      this.belly.func_78787_b(256, 256);
      this.belly.field_78809_i = true;
      this.setRotation(this.belly, 0.0F, 0.0F, 0.0F);
      this.body = new ModelRenderer(this, 0, 188);
      this.body.func_78789_a(-10.0F, 0.0F, 0.0F, 20, 12, 52);
      this.body.func_78793_a(0.0F, 10.0F, 0.0F);
      this.body.func_78787_b(256, 256);
      this.body.field_78809_i = true;
      this.setRotation(this.body, 0.0F, 0.0F, 0.0F);
      this.back = new ModelRenderer(this, 0, 45);
      this.back.func_78789_a(-4.0F, 0.0F, 0.0F, 8, 2, 40);
      this.back.func_78793_a(0.0F, 8.0F, 3.0F);
      this.back.func_78787_b(256, 256);
      this.back.field_78809_i = true;
      this.setRotation(this.back, 0.0F, 0.0F, 0.0F);
      this.tail1 = new ModelRenderer(this, 186, 0);
      this.tail1.func_78789_a(-6.0F, 0.0F, 0.0F, 12, 7, 14);
      this.tail1.func_78793_a(0.0F, 11.0F, 52.0F);
      this.tail1.func_78787_b(256, 256);
      this.tail1.field_78809_i = true;
      this.setRotation(this.tail1, 0.0F, 0.0F, 0.0F);
      this.tail2 = new ModelRenderer(this, 186, 24);
      this.tail2.func_78789_a(-4.0F, 0.0F, 0.0F, 8, 5, 10);
      this.tail2.func_78793_a(0.0F, 12.0F, 66.0F);
      this.tail2.func_78787_b(256, 256);
      this.tail2.field_78809_i = true;
      this.setRotation(this.tail2, 0.0F, 0.0F, 0.0F);
      this.tailfin1 = new ModelRenderer(this, 186, 43);
      this.tailfin1.func_78789_a(0.0F, 0.0F, 0.0F, 17, 2, 11);
      this.tailfin1.func_78793_a(2.0F, 13.0F, 74.0F);
      this.tailfin1.func_78787_b(256, 256);
      this.tailfin1.field_78809_i = true;
      this.setRotation(this.tailfin1, 0.0872665F, -0.0872665F, 0.0F);
      this.tailfin2 = new ModelRenderer(this, 186, 59);
      this.tailfin2.func_78789_a(-17.0F, 0.0F, 0.0F, 17, 2, 11);
      this.tailfin2.func_78793_a(-2.0F, 13.0F, 74.0F);
      this.tailfin2.func_78787_b(256, 256);
      this.tailfin2.field_78809_i = true;
      this.setRotation(this.tailfin2, 0.0872665F, 0.0872665F, 0.0F);
      this.backfin = new ModelRenderer(this, 0, 15);
      this.backfin.func_78789_a(-0.5F, 0.0F, 0.0F, 1, 4, 8);
      this.backfin.func_78793_a(0.0F, 8.0F, 11.0F);
      this.backfin.func_78787_b(256, 256);
      this.backfin.field_78809_i = true;
      this.setRotation(this.backfin, 0.3665191F, 0.0F, 0.0F);
      this.head = new ModelRenderer(this, 0, 155);
      this.head.func_78789_a(-8.0F, 0.0F, -16.0F, 16, 8, 22);
      this.head.func_78793_a(0.0F, 11.0F, -6.0F);
      this.head.func_78787_b(256, 256);
      this.head.field_78809_i = true;
      this.setRotation(this.head, 0.0F, 0.0F, 0.0F);
      this.jaw = new ModelRenderer(this, 0, 130);
      this.jaw.func_78789_a(-7.0F, -1.0F, -20.0F, 14, 2, 20);
      this.jaw.func_78793_a(0.0F, 20.0F, 0.0F);
      this.jaw.func_78787_b(256, 256);
      this.jaw.field_78809_i = true;
      this.setRotation(this.jaw, 0.0698132F, 0.0F, 0.0F);
      this.lfin1 = new ModelRenderer(this, 96, 0);
      this.lfin1.func_78789_a(0.0F, -1.0F, -3.0F, 4, 3, 6);
      this.lfin1.func_78793_a(10.0F, 18.0F, 8.0F);
      this.lfin1.func_78787_b(256, 256);
      this.lfin1.field_78809_i = true;
      this.setRotation(this.lfin1, 0.0F, -0.0872665F, 0.0F);
      this.lfin2 = new ModelRenderer(this, 120, 0);
      this.lfin2.func_78789_a(2.0F, -0.5F, -3.0F, 22, 2, 8);
      this.lfin2.func_78793_a(10.0F, 18.0F, 8.0F);
      this.lfin2.func_78787_b(256, 256);
      this.lfin2.field_78809_i = true;
      this.setRotation(this.lfin2, 0.0F, -0.0872665F, 0.0F);
      this.rfin1 = new ModelRenderer(this, 96, 12);
      this.rfin1.func_78789_a(-4.0F, -1.0F, -3.0F, 4, 3, 6);
      this.rfin1.func_78793_a(-10.0F, 18.0F, 8.0F);
      this.rfin1.func_78787_b(256, 256);
      this.rfin1.field_78809_i = true;
      this.setRotation(this.rfin1, 0.0F, 0.0872665F, 0.0F);
      this.rfin2 = new ModelRenderer(this, 120, 13);
      this.rfin2.func_78789_a(-24.0F, -0.5F, -3.0F, 22, 2, 8);
      this.rfin2.func_78793_a(-10.0F, 18.0F, 8.0F);
      this.rfin2.func_78787_b(256, 256);
      this.rfin2.field_78809_i = true;
      this.setRotation(this.rfin2, 0.0F, 0.0872665F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      float newangle = MathHelper.func_76134_b(f2 * 0.55F) * (float)Math.PI * 0.15F;
      if ((double)f1 > 0.1) {
         newangle = MathHelper.func_76134_b(f2 * 0.3F) * (float)Math.PI * 0.2F * f1;
      } else {
         newangle = MathHelper.func_76134_b(f2 * 0.08F) * (float)Math.PI * 0.05F;
      }

      this.lfin2.field_78808_h = 0.436F + newangle;
      this.lfin1.field_78808_h = this.lfin2.field_78808_h / 2.0F;
      this.rfin2.field_78808_h = -0.436F - newangle;
      this.rfin1.field_78808_h = this.rfin2.field_78808_h / 2.0F;
      newangle = MathHelper.func_76134_b(f2 * 0.03F) * (float)Math.PI * 0.02F;
      this.jaw.field_78795_f = 0.087F + newangle;
      if ((double)f1 > 0.1) {
         newangle = MathHelper.func_76134_b(f2 * 0.4F) * (float)Math.PI * 0.16F * f1;
      } else {
         newangle = MathHelper.func_76134_b(f2 * 0.05F) * (float)Math.PI * 0.03F;
      }

      this.tail1.field_78795_f = newangle * 0.5F;
      this.tail2.field_78795_f = newangle * 1.25F;
      this.tailfin1.field_78795_f = this.tailfin2.field_78795_f = newangle * 2.25F;
      this.tail2.field_78798_e = this.tail1.field_78798_e + (float)Math.cos((double)this.tail1.field_78795_f) * 14.0F;
      this.tail2.field_78797_d = this.tail1.field_78797_d - (float)Math.sin((double)this.tail1.field_78795_f) * 14.0F;
      this.tailfin1.field_78798_e = this.tailfin2.field_78798_e = this.tail2.field_78798_e + (float)Math.cos((double)this.tail2.field_78795_f) * 8.0F;
      this.tailfin1.field_78797_d = this.tailfin2.field_78797_d = this.tail2.field_78797_d - (float)Math.sin((double)this.tail2.field_78795_f) * 8.0F;
      this.belly.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.back.func_78785_a(f5);
      this.tail1.func_78785_a(f5);
      this.tail2.func_78785_a(f5);
      this.tailfin1.func_78785_a(f5);
      this.tailfin2.func_78785_a(f5);
      this.backfin.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.jaw.func_78785_a(f5);
      this.lfin1.func_78785_a(f5);
      this.lfin2.func_78785_a(f5);
      this.rfin1.func_78785_a(f5);
      this.rfin2.func_78785_a(f5);
   }

   private void setRotation(ModelRenderer model, float x, float y, float z) {
      model.field_78795_f = x;
      model.field_78796_g = y;
      model.field_78808_h = z;
   }

   public void func_78087_a(float par1, float par2, float par3, float par4, float par5, float par6, Entity par7Entity) {
      super.func_78087_a(par1, par2, par3, par4, par5, par6, par7Entity);
   }
}
