package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelScorpion extends ModelBase {
   private float wingspeed = 1.0F;
   ModelRenderer body;
   ModelRenderer tail1;
   ModelRenderer tail2;
   ModelRenderer tail3;
   ModelRenderer tail4;
   ModelRenderer tail5;
   ModelRenderer tail6;
   ModelRenderer lleg1;
   ModelRenderer rleg1;
   ModelRenderer rleg2;
   ModelRenderer lleg3;
   ModelRenderer rleg4;
   ModelRenderer rleg3;
   ModelRenderer lleg4;
   ModelRenderer lleg2;
   ModelRenderer head;
   ModelRenderer larm2;
   ModelRenderer rarm2;
   ModelRenderer larm1;
   ModelRenderer rarm1;
   ModelRenderer lclaw;
   ModelRenderer rclaw;

   public ModelScorpion(float f1) {
      this.wingspeed = f1;
      this.field_78090_t = 88;
      this.field_78089_u = 24;
      this.body = new ModelRenderer(this, 0, 0);
      this.body.func_78789_a(0.0F, 0.0F, 0.0F, 6, 4, 8);
      this.body.func_78793_a(-3.0F, 17.0F, -4.0F);
      this.body.func_78787_b(88, 24);
      this.body.field_78809_i = true;
      this.setRotation(this.body, 0.0F, 0.0F, 0.0F);
      this.tail1 = new ModelRenderer(this, 28, 0);
      this.tail1.func_78789_a(0.0F, 0.0F, 0.0F, 4, 4, 5);
      this.tail1.func_78793_a(-2.0F, 17.0F, 3.0F);
      this.tail1.func_78787_b(88, 24);
      this.tail1.field_78809_i = true;
      this.setRotation(this.tail1, 0.2617994F, 0.0F, 0.0F);
      this.tail2 = new ModelRenderer(this, 46, 0);
      this.tail2.func_78789_a(0.0F, 0.0F, 0.0F, 3, 3, 5);
      this.tail2.func_78793_a(-1.5F, 16.8F, 6.0F);
      this.tail2.func_78787_b(88, 24);
      this.tail2.field_78809_i = true;
      this.setRotation(this.tail2, 1.029744F, 0.0F, 0.0F);
      this.tail3 = new ModelRenderer(this, 62, 0);
      this.tail3.func_78789_a(0.0F, 0.0F, 0.0F, 3, 3, 4);
      this.tail3.func_78793_a(-1.5F, 14.5F, 8.0F);
      this.tail3.func_78787_b(88, 24);
      this.tail3.field_78809_i = true;
      this.setRotation(this.tail3, 1.727876F, 0.0F, 0.0F);
      this.tail4 = new ModelRenderer(this, 0, 17);
      this.tail4.func_78789_a(0.0F, 0.0F, 0.0F, 2, 2, 5);
      this.tail4.func_78793_a(-1.0F, 12.0F, 9.0F);
      this.tail4.func_78787_b(88, 24);
      this.tail4.field_78809_i = true;
      this.setRotation(this.tail4, 2.513274F, 0.0F, 0.0F);
      this.tail5 = new ModelRenderer(this, 70, 7);
      this.tail5.func_78789_a(0.0F, 0.0F, 0.0F, 2, 2, 4);
      this.tail5.func_78793_a(-1.0F, 9.0F, 6.0F);
      this.tail5.func_78787_b(88, 24);
      this.tail5.field_78809_i = true;
      this.setRotation(this.tail5, 3.141593F, 0.0F, 0.0F);
      this.tail6 = new ModelRenderer(this, 62, 7);
      this.tail6.func_78789_a(0.0F, 0.0F, 0.0F, 1, 1, 3);
      this.tail6.func_78793_a(-0.5F, 8.0F, 2.0F);
      this.tail6.func_78787_b(88, 24);
      this.tail6.field_78809_i = true;
      this.setRotation(this.tail6, 3.141593F, 0.0F, 0.0F);
      this.lleg1 = new ModelRenderer(this, 0, 12);
      this.lleg1.func_78789_a(0.0F, 0.0F, 0.0F, 11, 2, 2);
      this.lleg1.func_78793_a(2.0F, 18.0F, -3.0F);
      this.lleg1.func_78787_b(88, 24);
      this.lleg1.field_78809_i = true;
      this.setRotation(this.lleg1, 0.0F, 0.4886922F, 0.3665191F);
      this.rleg1 = new ModelRenderer(this, 0, 12);
      this.rleg1.func_78789_a(0.0F, 0.0F, 0.0F, 11, 2, 2);
      this.rleg1.func_78793_a(-2.0F, 18.0F, -1.0F);
      this.rleg1.func_78787_b(88, 24);
      this.rleg1.field_78809_i = true;
      this.setRotation(this.rleg1, 0.0F, 2.6529F, -0.3665191F);
      this.rleg2 = new ModelRenderer(this, 0, 12);
      this.rleg2.func_78789_a(0.0F, 0.0F, 0.0F, 11, 2, 2);
      this.rleg2.func_78793_a(-2.0F, 18.0F, 1.0F);
      this.rleg2.func_78787_b(88, 24);
      this.rleg2.field_78809_i = true;
      this.setRotation(this.rleg2, 0.0F, 2.897247F, -0.3665191F);
      this.lleg3 = new ModelRenderer(this, 0, 12);
      this.lleg3.func_78789_a(0.0F, 0.0F, 0.0F, 11, 2, 2);
      this.lleg3.func_78793_a(2.0F, 18.0F, 1.0F);
      this.lleg3.func_78787_b(88, 24);
      this.lleg3.field_78809_i = true;
      this.setRotation(this.lleg3, 0.0F, -0.2443461F, 0.3665191F);
      this.rleg4 = new ModelRenderer(this, 0, 12);
      this.rleg4.func_78789_a(0.0F, 0.0F, 0.0F, 11, 2, 2);
      this.rleg4.func_78793_a(-2.0F, 18.0F, 5.0F);
      this.rleg4.func_78787_b(88, 24);
      this.rleg4.field_78809_i = true;
      this.setRotation(this.rleg4, 0.0F, -2.6529F, -0.3665191F);
      this.rleg3 = new ModelRenderer(this, 0, 12);
      this.rleg3.func_78789_a(0.0F, 0.0F, 0.0F, 11, 2, 2);
      this.rleg3.func_78793_a(-2.0F, 18.0F, 3.0F);
      this.rleg3.func_78787_b(88, 24);
      this.rleg3.field_78809_i = true;
      this.setRotation(this.rleg3, 0.0F, -2.897247F, -0.3665191F);
      this.lleg4 = new ModelRenderer(this, 0, 12);
      this.lleg4.func_78789_a(0.0F, 0.0F, 0.0F, 11, 2, 2);
      this.lleg4.func_78793_a(2.0F, 18.0F, 3.0F);
      this.lleg4.func_78787_b(88, 24);
      this.lleg4.field_78809_i = true;
      this.setRotation(this.lleg4, 0.0F, -0.4886922F, 0.3665191F);
      this.lleg2 = new ModelRenderer(this, 0, 12);
      this.lleg2.func_78789_a(0.0F, 0.0F, 0.0F, 11, 2, 2);
      this.lleg2.func_78793_a(2.0F, 18.0F, -1.0F);
      this.lleg2.func_78787_b(88, 24);
      this.lleg2.field_78809_i = true;
      this.setRotation(this.lleg2, 0.0F, 0.2443461F, 0.3665191F);
      this.head = new ModelRenderer(this, 28, 9);
      this.head.func_78789_a(0.0F, 0.0F, 0.0F, 5, 3, 4);
      this.head.func_78793_a(-2.5F, 17.5F, -8.0F);
      this.head.func_78787_b(88, 24);
      this.head.field_78809_i = true;
      this.setRotation(this.head, 0.0F, 0.0F, 0.0F);
      this.larm2 = new ModelRenderer(this, 46, 8);
      this.larm2.func_78789_a(0.0F, 0.0F, 0.0F, 6, 2, 2);
      this.larm2.func_78793_a(1.0F, 18.0F, -6.0F);
      this.larm2.func_78787_b(88, 24);
      this.larm2.field_78809_i = true;
      this.setRotation(this.larm2, 0.0F, ((float)Math.PI / 6F), 0.1745329F);
      this.rarm2 = new ModelRenderer(this, 46, 8);
      this.rarm2.func_78789_a(0.0F, 0.0F, -2.0F, 6, 2, 2);
      this.rarm2.func_78793_a(-1.0F, 18.0F, -6.0F);
      this.rarm2.func_78787_b(88, 24);
      this.rarm2.field_78809_i = true;
      this.setRotation(this.rarm2, 0.0F, 2.617994F, -0.1745329F);
      this.larm1 = new ModelRenderer(this, 70, 13);
      this.larm1.func_78789_a(-2.0F, 0.0F, -3.0F, 2, 2, 3);
      this.larm1.func_78793_a(7.0F, 19.0F, -7.2F);
      this.larm1.func_78787_b(88, 24);
      this.larm1.field_78809_i = true;
      this.setRotation(this.larm1, 0.1745329F, 0.1745329F, 0.0F);
      this.rarm1 = new ModelRenderer(this, 70, 13);
      this.rarm1.func_78789_a(0.0F, 0.0F, -3.0F, 2, 2, 3);
      this.rarm1.func_78793_a(-7.0F, 19.0F, -7.2F);
      this.rarm1.func_78787_b(88, 24);
      this.rarm1.field_78809_i = true;
      this.setRotation(this.rarm1, 0.1745329F, -0.1745329F, 0.0F);
      this.lclaw = new ModelRenderer(this, 46, 12);
      this.lclaw.func_78789_a(-3.0F, 0.0F, -4.0F, 3, 2, 4);
      this.lclaw.func_78793_a(7.0F, 19.0F, -10.0F);
      this.lclaw.func_78787_b(88, 24);
      this.lclaw.field_78809_i = true;
      this.setRotation(this.lclaw, 0.0174533F, 0.3839724F, 0.1396263F);
      this.rclaw = new ModelRenderer(this, 46, 12);
      this.rclaw.func_78789_a(0.0F, 0.0F, -4.0F, 3, 2, 4);
      this.rclaw.func_78793_a(-7.0F, 19.0F, -10.0F);
      this.rclaw.func_78787_b(88, 24);
      this.rclaw.field_78809_i = true;
      this.setRotation(this.rclaw, 0.0174533F, -0.3839724F, 0.1396263F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      Scorpion e = (Scorpion)entity;
      RenderInfo r = null;
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      float newangle = 0.0F;
      float upangle = 0.0F;
      float nextangle = 0.0F;
      float pi4 = 1.570795F;
      newangle = MathHelper.func_76134_b(f2 * 2.0F * this.wingspeed) * (float)Math.PI * 0.12F * f1;
      this.lleg1.field_78796_g = newangle + 0.49F;
      this.rleg1.field_78796_g = -newangle + 2.65F;
      newangle = MathHelper.func_76134_b(f2 * 2.0F * this.wingspeed - 1.0F * pi4) * (float)Math.PI * 0.12F * f1;
      this.lleg2.field_78796_g = newangle + 0.24F;
      this.rleg2.field_78796_g = -newangle + 2.9F;
      newangle = MathHelper.func_76134_b(f2 * 2.0F * this.wingspeed - 2.0F * pi4) * (float)Math.PI * 0.12F * f1;
      this.lleg3.field_78796_g = newangle - 0.24F;
      this.rleg3.field_78796_g = -newangle - 2.9F;
      newangle = MathHelper.func_76134_b(f2 * 2.0F * this.wingspeed - 3.0F * pi4) * (float)Math.PI * 0.12F * f1;
      this.lleg4.field_78796_g = newangle - 0.49F;
      this.rleg4.field_78796_g = -newangle - 2.65F;
      r = e.getRenderInfo();
      newangle = MathHelper.func_76134_b(f2 * 3.0F * this.wingspeed) * (float)Math.PI * 0.15F;
      nextangle = MathHelper.func_76134_b((f2 + 0.1F) * 3.0F * this.wingspeed) * (float)Math.PI * 0.15F;
      if (nextangle > 0.0F && newangle < 0.0F) {
         r.ri1 = 0;
         if (e.getAttacking() == 0) {
            r.ri1 = e.field_70170_p.field_73012_v.nextInt(20);
            r.ri2 = e.field_70170_p.field_73012_v.nextInt(25);
         } else {
            r.ri1 = e.field_70170_p.field_73012_v.nextInt(4);
            r.ri2 = e.field_70170_p.field_73012_v.nextInt(3);
         }
      }

      if (r.ri1 != 1 && r.ri1 != 3) {
         this.doLeftClaw(0.0F);
      } else {
         this.doLeftClaw(newangle);
      }

      if (r.ri1 != 2 && r.ri1 != 3) {
         this.doRightClaw(0.0F);
      } else {
         this.doRightClaw(newangle);
      }

      if (r.ri2 == 1) {
         this.doTail(newangle);
      } else {
         this.doTail(0.0F);
      }

      e.setRenderInfo(r);
      this.body.func_78785_a(f5);
      this.tail1.func_78785_a(f5);
      this.tail2.func_78785_a(f5);
      this.tail3.func_78785_a(f5);
      this.tail4.func_78785_a(f5);
      this.tail5.func_78785_a(f5);
      this.tail6.func_78785_a(f5);
      this.lleg1.func_78785_a(f5);
      this.rleg1.func_78785_a(f5);
      this.rleg2.func_78785_a(f5);
      this.lleg3.func_78785_a(f5);
      this.rleg4.func_78785_a(f5);
      this.rleg3.func_78785_a(f5);
      this.lleg4.func_78785_a(f5);
      this.lleg2.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.larm2.func_78785_a(f5);
      this.rarm2.func_78785_a(f5);
      this.larm1.func_78785_a(f5);
      this.rarm1.func_78785_a(f5);
      this.lclaw.func_78785_a(f5);
      this.rclaw.func_78785_a(f5);
   }

   private void setRotation(ModelRenderer model, float x, float y, float z) {
      model.field_78795_f = x;
      model.field_78796_g = y;
      model.field_78808_h = z;
   }

   public void func_78087_a(float par1, float par2, float par3, float par4, float par5, float par6, Entity par7Entity) {
      super.func_78087_a(par1, par2, par3, par4, par5, par6, par7Entity);
   }

   private void doLeftClaw(float angle) {
      this.larm2.field_78796_g = 0.52F + angle;
      this.larm1.field_78798_e = (float)((double)this.larm2.field_78798_e - Math.sin((double)this.larm2.field_78796_g) * (double)4.5F);
      this.lclaw.field_78798_e = this.larm1.field_78798_e - 3.0F;
      this.lclaw.field_78796_g = 0.381F - angle;
   }

   private void doRightClaw(float angle) {
      this.rarm2.field_78796_g = 2.61F - angle;
      this.rarm1.field_78798_e = (float)((double)this.rarm2.field_78798_e - Math.sin((double)this.rarm2.field_78796_g) * (double)4.5F);
      this.rclaw.field_78798_e = this.rarm1.field_78798_e - 3.0F;
      this.rclaw.field_78796_g = -0.381F + angle;
   }

   private void doTail(float angle) {
      this.tail1.field_78795_f = 0.26F + angle;
      this.tail2.field_78795_f = this.tail1.field_78795_f + 0.76900005F + angle;
      this.tail2.field_78797_d = (float)((double)this.tail1.field_78797_d - Math.sin((double)this.tail1.field_78795_f) * (double)4.0F);
      this.tail2.field_78798_e = (float)((double)this.tail1.field_78798_e + Math.cos((double)this.tail1.field_78795_f) * (double)4.0F);
      this.tail3.field_78795_f = this.tail2.field_78795_f + 0.701F + angle;
      this.tail3.field_78797_d = (float)((double)this.tail2.field_78797_d - Math.sin((double)this.tail2.field_78795_f) * (double)4.0F);
      this.tail3.field_78798_e = (float)((double)this.tail2.field_78798_e + Math.cos((double)this.tail2.field_78795_f) * (double)4.0F);
      this.tail4.field_78795_f = this.tail3.field_78795_f + -5.501F - angle * 3.0F / 2.0F - 0.4F;
      this.tail4.field_78797_d = (float)((double)this.tail3.field_78797_d - Math.sin((double)this.tail3.field_78795_f) * (double)3.0F);
      this.tail4.field_78798_e = (float)((double)this.tail3.field_78798_e + Math.cos((double)this.tail3.field_78795_f) * (double)3.0F);
      this.tail5.field_78797_d = (float)((double)this.tail4.field_78797_d - Math.sin((double)this.tail4.field_78795_f) * (double)4.0F);
      this.tail5.field_78798_e = (float)((double)this.tail4.field_78798_e + Math.cos((double)this.tail4.field_78795_f) * (double)4.0F);
      this.tail6.field_78797_d = (float)((double)this.tail5.field_78797_d - Math.sin((double)this.tail5.field_78795_f) * (double)4.0F);
      this.tail6.field_78798_e = (float)((double)this.tail5.field_78798_e + Math.cos((double)this.tail5.field_78795_f) * (double)4.0F);
   }
}
