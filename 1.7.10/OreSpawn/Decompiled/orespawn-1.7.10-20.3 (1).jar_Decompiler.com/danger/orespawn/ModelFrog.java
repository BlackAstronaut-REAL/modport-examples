package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelFrog extends ModelBase {
   private float wingspeed = 1.0F;
   ModelRenderer body;
   ModelRenderer jaw;
   ModelRenderer lfleg;
   ModelRenderer rfleg;
   ModelRenderer lleg1;
   ModelRenderer rleg1;
   ModelRenderer lleg2;
   ModelRenderer rleg2;
   ModelRenderer leye;
   ModelRenderer reye;

   public ModelFrog(float f1) {
      this.wingspeed = f1;
      this.field_78090_t = 64;
      this.field_78089_u = 64;
      this.body = new ModelRenderer(this, 41, 0);
      this.body.func_78789_a(-4.0F, -10.0F, 0.0F, 8, 11, 2);
      this.body.func_78793_a(0.0F, 24.0F, 2.0F);
      this.body.func_78787_b(64, 64);
      this.body.field_78809_i = true;
      this.setRotation(this.body, 0.7330383F, 0.0F, 0.0F);
      this.jaw = new ModelRenderer(this, 42, 15);
      this.jaw.func_78789_a(-4.0F, -8.0F, 0.0F, 8, 8, 1);
      this.jaw.func_78793_a(0.0F, 24.0F, 2.0F);
      this.jaw.func_78787_b(64, 64);
      this.jaw.field_78809_i = true;
      this.setRotation(this.jaw, 1.22173F, 0.0F, 0.0F);
      this.lfleg = new ModelRenderer(this, 14, 0);
      this.lfleg.func_78789_a(0.0F, 0.0F, 0.0F, 1, 5, 1);
      this.lfleg.func_78793_a(3.0F, 20.0F, 0.0F);
      this.lfleg.func_78787_b(64, 64);
      this.lfleg.field_78809_i = true;
      this.setRotation(this.lfleg, (-(float)Math.PI / 6F), 0.0F, -0.4712389F);
      this.rfleg = new ModelRenderer(this, 20, 0);
      this.rfleg.func_78789_a(-1.0F, 0.0F, 0.0F, 1, 5, 1);
      this.rfleg.func_78793_a(-3.0F, 20.0F, 0.0F);
      this.rfleg.func_78787_b(64, 64);
      this.rfleg.field_78809_i = true;
      this.setRotation(this.rfleg, (-(float)Math.PI / 6F), 0.0F, 0.4712389F);
      this.lleg1 = new ModelRenderer(this, 10, 8);
      this.lleg1.func_78789_a(0.0F, -9.0F, -1.0F, 1, 9, 2);
      this.lleg1.func_78793_a(3.0F, 24.0F, 3.0F);
      this.lleg1.func_78787_b(64, 64);
      this.lleg1.field_78809_i = true;
      this.setRotation(this.lleg1, 0.0F, 0.0F, 0.2268928F);
      this.rleg1 = new ModelRenderer(this, 18, 8);
      this.rleg1.func_78789_a(-1.0F, -9.0F, -1.0F, 1, 9, 2);
      this.rleg1.func_78793_a(-3.0F, 24.0F, 3.0F);
      this.rleg1.func_78787_b(64, 64);
      this.rleg1.field_78809_i = true;
      this.setRotation(this.rleg1, 0.0F, 0.0F, -0.2268928F);
      this.lleg2 = new ModelRenderer(this, 11, 20);
      this.lleg2.func_78789_a(0.0F, 0.0F, 0.0F, 1, 10, 1);
      this.lleg2.func_78793_a(5.0F, 15.0F, 3.0F);
      this.lleg2.func_78787_b(64, 64);
      this.lleg2.field_78809_i = true;
      this.setRotation(this.lleg2, 0.0F, 0.0F, -0.3839724F);
      this.rleg2 = new ModelRenderer(this, 19, 20);
      this.rleg2.func_78789_a(-1.0F, 0.0F, 0.0F, 1, 10, 1);
      this.rleg2.func_78793_a(-5.0F, 15.0F, 3.0F);
      this.rleg2.func_78787_b(64, 64);
      this.rleg2.field_78809_i = true;
      this.setRotation(this.rleg2, 0.0F, 0.0F, 0.3839724F);
      this.leye = new ModelRenderer(this, 0, 8);
      this.leye.func_78789_a(0.0F, 0.0F, 0.0F, 1, 2, 1);
      this.leye.func_78793_a(2.0F, 17.0F, -2.0F);
      this.leye.func_78787_b(64, 64);
      this.leye.field_78809_i = true;
      this.setRotation(this.leye, 0.7330383F, 0.0F, 0.0F);
      this.reye = new ModelRenderer(this, 0, 4);
      this.reye.func_78789_a(0.0F, 0.0F, 0.0F, 1, 2, 1);
      this.reye.func_78793_a(-3.0F, 17.0F, -2.0F);
      this.reye.func_78787_b(64, 64);
      this.reye.field_78809_i = true;
      this.setRotation(this.reye, 0.7330383F, 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      Frog c = (Frog)entity;
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      float newangle = 0.0F;
      if ((double)f1 > 0.1) {
         newangle = MathHelper.func_76134_b(f2 * this.wingspeed * 1.4F) * (float)Math.PI * 0.55F * f1;
      } else {
         newangle = 0.0F;
      }

      this.lfleg.field_78796_g = newangle;
      this.rfleg.field_78796_g = -newangle;
      this.lleg2.field_78796_g = -newangle / 2.0F;
      this.rleg2.field_78796_g = newangle / 2.0F;
      if (c.getSinging() != 0) {
         newangle = MathHelper.func_76134_b(f2 * 0.85F * this.wingspeed) * (float)Math.PI * 0.15F;
      } else {
         newangle = 0.0F;
      }

      this.jaw.field_78795_f = newangle + 1.22F;
      if (!(c.field_70181_x > (double)0.1F) && !(c.field_70181_x < (double)-0.1F)) {
         this.lleg1.field_78808_h = 0.227F;
         this.rleg1.field_78808_h = -0.227F;
      } else {
         this.lleg1.field_78808_h = 2.44F;
         this.rleg1.field_78808_h = -2.44F;
      }

      this.lleg2.field_78797_d = this.lleg1.field_78797_d - (float)Math.cos((double)this.lleg1.field_78808_h) * 9.0F;
      this.lleg2.field_78800_c = this.lleg1.field_78800_c + (float)Math.sin((double)this.lleg1.field_78808_h) * 9.0F;
      this.rleg2.field_78797_d = this.rleg1.field_78797_d - (float)Math.cos((double)this.rleg1.field_78808_h) * 9.0F;
      this.rleg2.field_78800_c = this.rleg1.field_78800_c + (float)Math.sin((double)this.rleg1.field_78808_h) * 9.0F;
      this.body.func_78785_a(f5);
      this.jaw.func_78785_a(f5);
      this.lfleg.func_78785_a(f5);
      this.rfleg.func_78785_a(f5);
      this.lleg1.func_78785_a(f5);
      this.rleg1.func_78785_a(f5);
      this.lleg2.func_78785_a(f5);
      this.rleg2.func_78785_a(f5);
      this.leye.func_78785_a(f5);
      this.reye.func_78785_a(f5);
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
