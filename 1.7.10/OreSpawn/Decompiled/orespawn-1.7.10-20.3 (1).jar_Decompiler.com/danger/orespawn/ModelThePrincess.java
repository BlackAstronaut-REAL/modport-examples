package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

public class ModelThePrincess extends ModelBase {
   private float wingspeed = 1.0F;
   ModelRenderer body;
   ModelRenderer neck1;
   ModelRenderer neck;
   ModelRenderer neckbase;
   ModelRenderer head;
   ModelRenderer Rleg1;
   ModelRenderer Lleg1;
   ModelRenderer snout;
   ModelRenderer tail2;
   ModelRenderer tail3;
   ModelRenderer tail4;
   ModelRenderer Lwing;
   ModelRenderer Rwing;
   ModelRenderer Tail5;
   ModelRenderer Tail6;
   ModelRenderer Lneck1;
   ModelRenderer Lneck;
   ModelRenderer Lhead;
   ModelRenderer Lsnout;
   ModelRenderer Rneck1;
   ModelRenderer Rneck;
   ModelRenderer Rhead;
   ModelRenderer Rsnout;
   ModelRenderer headfin;
   ModelRenderer Lheadfin;
   ModelRenderer Rheadfin;
   ModelRenderer Backfin;
   ModelRenderer Rwing2;
   ModelRenderer Rwing3;
   ModelRenderer Lwing2;
   ModelRenderer Lwing3;
   ModelRenderer Ljaw;
   ModelRenderer jaw;
   ModelRenderer Rjaw;
   ModelRenderer Lpower;
   ModelRenderer Cpower;
   ModelRenderer Rpower;

   public ModelThePrincess(float f1) {
      this.wingspeed = f1;
      this.field_78090_t = 128;
      this.field_78089_u = 128;
      this.body = new ModelRenderer(this, 59, 34);
      this.body.func_78789_a(-7.0F, -3.0F, -3.0F, 13, 8, 8);
      this.body.func_78793_a(0.5F, 15.0F, 1.0F);
      this.body.func_78787_b(64, 32);
      this.body.field_78809_i = true;
      this.setRotation(this.body, 0.0F, 0.0F, 0.0F);
      this.neck1 = new ModelRenderer(this, 20, 45);
      this.neck1.func_78789_a(-1.5F, -2.0F, -1.0F, 3, 1, 4);
      this.neck1.func_78793_a(0.0F, 15.0F, -5.0F);
      this.neck1.func_78787_b(64, 32);
      this.neck1.field_78809_i = true;
      this.setRotation(this.neck1, 0.0F, 0.0F, 0.0F);
      this.neck = new ModelRenderer(this, 20, 31);
      this.neck.func_78789_a(-1.5F, -8.0F, -1.0F, 3, 8, 3);
      this.neck.func_78793_a(0.0F, 14.0F, -6.0F);
      this.neck.func_78787_b(64, 32);
      this.neck.field_78809_i = true;
      this.setRotation(this.neck, 0.0F, 0.0F, 0.0F);
      this.neckbase = new ModelRenderer(this, 0, 76);
      this.neckbase.func_78789_a(-4.5F, -4.0F, 0.0F, 9, 6, 3);
      this.neckbase.func_78793_a(0.0F, 17.0F, 5.0F);
      this.neckbase.func_78787_b(64, 32);
      this.neckbase.field_78809_i = true;
      this.setRotation(this.neckbase, 0.0F, 0.0F, 0.0F);
      this.head = new ModelRenderer(this, 20, 20);
      this.head.func_78789_a(-2.0F, -3.0F, -3.5F, 4, 4, 5);
      this.head.func_78793_a(0.0F, 7.0F, -6.0F);
      this.head.func_78787_b(64, 32);
      this.head.field_78809_i = true;
      this.setRotation(this.head, 0.0F, 0.0F, 0.0F);
      this.Rleg1 = new ModelRenderer(this, 0, 58);
      this.Rleg1.func_78789_a(-1.5F, 0.0F, -2.0F, 3, 8, 4);
      this.Rleg1.func_78793_a(6.0F, 16.0F, 1.0F);
      this.Rleg1.func_78787_b(64, 32);
      this.Rleg1.field_78809_i = true;
      this.setRotation(this.Rleg1, 0.0F, 0.0F, 0.0F);
      this.Lleg1 = new ModelRenderer(this, 15, 58);
      this.Lleg1.func_78789_a(-1.5F, 0.0F, -2.0F, 3, 8, 4);
      this.Lleg1.func_78793_a(-6.0F, 16.0F, 1.0F);
      this.Lleg1.func_78787_b(64, 32);
      this.Lleg1.field_78809_i = true;
      this.setRotation(this.Lleg1, 0.0F, 0.0F, 0.0F);
      this.snout = new ModelRenderer(this, 20, 11);
      this.snout.func_78789_a(-1.5F, -2.0F, -8.5F, 3, 3, 5);
      this.snout.func_78793_a(0.0F, 7.0F, -6.0F);
      this.snout.func_78787_b(64, 32);
      this.snout.field_78809_i = true;
      this.setRotation(this.snout, 0.0F, 0.0F, 0.0F);
      this.tail2 = new ModelRenderer(this, 0, 86);
      this.tail2.func_78789_a(-3.0F, -2.5F, 0.0F, 6, 4, 7);
      this.tail2.func_78793_a(0.0F, 16.0F, 7.0F);
      this.tail2.func_78787_b(64, 32);
      this.tail2.field_78809_i = true;
      this.setRotation(this.tail2, -0.3839724F, 0.0F, 0.0F);
      this.tail3 = new ModelRenderer(this, 0, 98);
      this.tail3.func_78789_a(-2.0F, -2.0F, 0.0F, 4, 3, 6);
      this.tail3.func_78793_a(0.0F, 18.2F, 13.0F);
      this.tail3.func_78787_b(64, 32);
      this.tail3.field_78809_i = true;
      this.setRotation(this.tail3, -0.2094395F, 0.0F, 0.0F);
      this.tail4 = new ModelRenderer(this, 0, 108);
      this.tail4.func_78789_a(-1.5F, -1.5F, 0.0F, 3, 2, 5);
      this.tail4.func_78793_a(0.0F, 19.5F, 18.0F);
      this.tail4.func_78787_b(64, 32);
      this.tail4.field_78809_i = true;
      this.setRotation(this.tail4, -0.0698132F, 0.0F, 0.0F);
      this.Lwing = new ModelRenderer(this, 59, 0);
      this.Lwing.func_78789_a(-22.0F, 0.0F, -3.0F, 22, 0, 10);
      this.Lwing.func_78793_a(-6.0F, 12.6F, 0.0F);
      this.Lwing.func_78787_b(64, 32);
      this.Lwing.field_78809_i = true;
      this.setRotation(this.Lwing, 0.0F, 0.0F, 0.4014257F);
      this.Rwing = new ModelRenderer(this, 59, 66);
      this.Rwing.func_78789_a(0.0F, 0.0F, -3.0F, 22, 0, 10);
      this.Rwing.func_78793_a(6.0F, 12.6F, 0.0F);
      this.Rwing.func_78787_b(64, 32);
      this.Rwing.field_78809_i = true;
      this.setRotation(this.Rwing, 0.0F, 0.0F, -0.4014257F);
      this.Tail5 = new ModelRenderer(this, 0, 116);
      this.Tail5.func_78789_a(-3.0F, 0.0F, 0.0F, 6, 2, 4);
      this.Tail5.func_78793_a(0.0F, 18.0F, 22.0F);
      this.Tail5.func_78787_b(64, 32);
      this.Tail5.field_78809_i = true;
      this.setRotation(this.Tail5, 0.0F, 0.0F, 0.0F);
      this.Tail6 = new ModelRenderer(this, 0, 123);
      this.Tail6.func_78789_a(-1.0F, 0.0F, 0.0F, 2, 2, 2);
      this.Tail6.func_78793_a(0.0F, 18.0F, 26.0F);
      this.Tail6.func_78787_b(64, 32);
      this.Tail6.field_78809_i = true;
      this.setRotation(this.Tail6, 0.0F, 0.0F, 0.0F);
      this.Lneck1 = new ModelRenderer(this, 0, 45);
      this.Lneck1.func_78789_a(-1.5F, -2.0F, -1.0F, 3, 1, 4);
      this.Lneck1.func_78793_a(4.5F, 15.0F, -5.0F);
      this.Lneck1.func_78787_b(64, 32);
      this.Lneck1.field_78809_i = true;
      this.setRotation(this.Lneck1, 0.0F, 0.0F, 0.0F);
      this.Lneck = new ModelRenderer(this, 0, 30);
      this.Lneck.func_78789_a(-1.5F, -8.0F, -1.0F, 3, 8, 3);
      this.Lneck.func_78793_a(4.5F, 14.0F, -6.0F);
      this.Lneck.func_78787_b(64, 32);
      this.Lneck.field_78809_i = true;
      this.setRotation(this.Lneck, 0.0F, 0.0F, 0.0F);
      this.Lhead = new ModelRenderer(this, 0, 20);
      this.Lhead.func_78789_a(-2.0F, -3.0F, -3.5F, 4, 4, 5);
      this.Lhead.func_78793_a(4.5F, 7.0F, -6.0F);
      this.Lhead.func_78787_b(64, 32);
      this.Lhead.field_78809_i = true;
      this.setRotation(this.Lhead, -0.0174533F, 0.0F, 0.0F);
      this.Lsnout = new ModelRenderer(this, 0, 11);
      this.Lsnout.func_78789_a(-1.5F, -2.0F, -8.5F, 3, 3, 5);
      this.Lsnout.func_78793_a(4.5F, 7.0F, -6.0F);
      this.Lsnout.func_78787_b(64, 32);
      this.Lsnout.field_78809_i = true;
      this.setRotation(this.Lsnout, 0.0F, 0.0F, 0.0F);
      this.Rneck1 = new ModelRenderer(this, 40, 45);
      this.Rneck1.func_78789_a(-1.5F, -2.0F, -1.0F, 3, 1, 4);
      this.Rneck1.func_78793_a(-4.5F, 15.0F, -5.0F);
      this.Rneck1.func_78787_b(64, 32);
      this.Rneck1.field_78809_i = true;
      this.setRotation(this.Rneck1, 0.0F, 0.0F, 0.0F);
      this.Rneck = new ModelRenderer(this, 40, 31);
      this.Rneck.func_78789_a(-1.5F, -8.0F, -1.0F, 3, 8, 3);
      this.Rneck.func_78793_a(-4.5F, 14.0F, -6.0F);
      this.Rneck.func_78787_b(64, 32);
      this.Rneck.field_78809_i = true;
      this.setRotation(this.Rneck, 0.0F, 0.0F, 0.0F);
      this.Rhead = new ModelRenderer(this, 40, 20);
      this.Rhead.func_78789_a(-2.0F, -3.0F, -3.5F, 4, 4, 5);
      this.Rhead.func_78793_a(-4.5F, 7.0F, -6.0F);
      this.Rhead.func_78787_b(64, 32);
      this.Rhead.field_78809_i = true;
      this.setRotation(this.Rhead, 0.0F, 0.0F, 0.0F);
      this.Rsnout = new ModelRenderer(this, 40, 11);
      this.Rsnout.func_78789_a(-1.5F, -2.0F, -8.5F, 3, 3, 5);
      this.Rsnout.func_78793_a(-4.5F, 7.0F, -6.0F);
      this.Rsnout.func_78787_b(64, 32);
      this.Rsnout.field_78809_i = true;
      this.setRotation(this.Rsnout, 0.0F, 0.0F, 0.0F);
      this.headfin = new ModelRenderer(this, 20, 0);
      this.headfin.func_78789_a(-0.5F, -3.0F, 1.0F, 1, 4, 3);
      this.headfin.func_78793_a(0.0F, 7.0F, -6.0F);
      this.headfin.func_78787_b(64, 32);
      this.headfin.field_78809_i = true;
      this.setRotation(this.headfin, -0.122173F, 0.0F, 0.0F);
      this.Lheadfin = new ModelRenderer(this, 0, 0);
      this.Lheadfin.func_78789_a(-0.5F, -3.0F, 1.0F, 1, 4, 3);
      this.Lheadfin.func_78793_a(4.5F, 7.0F, -6.0F);
      this.Lheadfin.func_78787_b(64, 32);
      this.Lheadfin.field_78809_i = true;
      this.setRotation(this.Lheadfin, -0.122173F, 0.0F, 0.0F);
      this.Rheadfin = new ModelRenderer(this, 40, 0);
      this.Rheadfin.func_78789_a(-0.5F, -3.0F, 1.0F, 1, 4, 3);
      this.Rheadfin.func_78793_a(-4.5F, 7.0F, -6.0F);
      this.Rheadfin.func_78787_b(64, 32);
      this.Rheadfin.field_78809_i = true;
      this.setRotation(this.Rheadfin, -0.122173F, 0.0F, 0.0F);
      this.Backfin = new ModelRenderer(this, 35, 57);
      this.Backfin.func_78789_a(-0.5F, 0.0F, 0.0F, 1, 3, 5);
      this.Backfin.func_78793_a(0.0F, 12.0F, -1.0F);
      this.Backfin.func_78787_b(64, 32);
      this.Backfin.field_78809_i = true;
      this.setRotation(this.Backfin, 0.5061455F, 0.0F, 0.0F);
      this.Rwing2 = new ModelRenderer(this, 59, 77);
      this.Rwing2.func_78789_a(0.0F, 0.0F, -3.0F, 12, 0, 10);
      this.Rwing2.func_78793_a(6.0F, 12.6F, 0.0F);
      this.Rwing2.func_78787_b(64, 32);
      this.Rwing2.field_78809_i = true;
      this.setRotation(this.Rwing2, 0.0F, 0.0F, -0.6981317F);
      this.Rwing3 = new ModelRenderer(this, 59, 88);
      this.Rwing3.func_78789_a(0.0F, 0.0F, -3.0F, 10, 0, 10);
      this.Rwing3.func_78793_a(6.0F, 12.6F, 0.0F);
      this.Rwing3.func_78787_b(64, 32);
      this.Rwing3.field_78809_i = true;
      this.setRotation(this.Rwing3, 0.0F, 0.0F, -0.0698132F);
      this.Lwing2 = new ModelRenderer(this, 59, 11);
      this.Lwing2.func_78789_a(-12.0F, 0.0F, -3.0F, 12, 0, 10);
      this.Lwing2.func_78793_a(-6.0F, 12.6F, 0.0F);
      this.Lwing2.func_78787_b(64, 32);
      this.Lwing2.field_78809_i = true;
      this.setRotation(this.Lwing2, 0.0F, 0.0F, 0.6981317F);
      this.Lwing3 = new ModelRenderer(this, 59, 22);
      this.Lwing3.func_78789_a(-10.0F, 0.0F, -3.0F, 10, 0, 10);
      this.Lwing3.func_78793_a(-6.0F, 12.6F, 0.0F);
      this.Lwing3.func_78787_b(64, 32);
      this.Lwing3.field_78809_i = true;
      this.setRotation(this.Lwing3, 0.0F, 0.0F, 0.0698132F);
      this.Ljaw = new ModelRenderer(this, 30, 70);
      this.Ljaw.func_78789_a(-1.5F, 1.0F, -5.0F, 3, 1, 5);
      this.Ljaw.func_78793_a(4.5F, 7.0F, -7.0F);
      this.Ljaw.func_78787_b(64, 32);
      this.Ljaw.field_78809_i = true;
      this.setRotation(this.Ljaw, 0.2443461F, 0.0F, 0.0F);
      this.jaw = new ModelRenderer(this, 30, 80);
      this.jaw.func_78789_a(-1.5F, 1.0F, -5.0F, 3, 1, 5);
      this.jaw.func_78793_a(0.0F, 7.0F, -7.0F);
      this.jaw.func_78787_b(64, 32);
      this.jaw.field_78809_i = true;
      this.setRotation(this.jaw, 0.2443461F, 0.0F, 0.0F);
      this.Rjaw = new ModelRenderer(this, 30, 90);
      this.Rjaw.func_78789_a(-1.5F, 1.0F, -5.0F, 3, 1, 5);
      this.Rjaw.func_78793_a(-4.5F, 7.0F, -7.0F);
      this.Rjaw.func_78787_b(64, 32);
      this.Rjaw.field_78809_i = true;
      this.setRotation(this.Rjaw, 0.2443461F, 0.0F, 0.0F);
      this.Lpower = new ModelRenderer(this, 30, 100);
      this.Lpower.func_78789_a(-2.0F, -2.0F, -2.0F, 4, 4, 4);
      this.Lpower.func_78793_a(4.5F, 17.0F, -5.0F);
      this.Lpower.func_78787_b(128, 128);
      this.Lpower.field_78809_i = true;
      this.setRotation(this.Lpower, 0.0F, 0.0F, 0.0F);
      this.Cpower = new ModelRenderer(this, 50, 100);
      this.Cpower.func_78789_a(-2.0F, -2.0F, -2.0F, 4, 4, 4);
      this.Cpower.func_78793_a(0.0F, 17.0F, -5.0F);
      this.Cpower.func_78787_b(128, 128);
      this.Cpower.field_78809_i = true;
      this.setRotation(this.Cpower, 0.0F, 0.0F, 0.0F);
      this.Rpower = new ModelRenderer(this, 70, 100);
      this.Rpower.func_78789_a(-2.0F, -2.0F, -2.0F, 4, 4, 4);
      this.Rpower.func_78793_a(-4.5F, 17.0F, -5.0F);
      this.Rpower.func_78787_b(128, 128);
      this.Rpower.field_78809_i = true;
      this.setRotation(this.Rpower, 0.0F, 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      ThePrincess c = (ThePrincess)entity;
      float hf = 0.0F;
      float newangle = 0.0F;
      int current_activity = c.getActivity();
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      if (!((double)f1 > 0.1) && c.getAttacking() == 0) {
         newangle = MathHelper.func_76134_b(f2 * 0.3F * this.wingspeed) * (float)Math.PI * 0.04F;
      } else {
         newangle = MathHelper.func_76134_b(f2 * 2.3F * this.wingspeed) * (float)Math.PI * 0.4F * f1;
      }

      this.Rwing.field_78808_h = newangle - 0.4F;
      this.Rwing2.field_78808_h = newangle - 0.6F;
      this.Rwing3.field_78808_h = newangle - 0.2F;
      this.Lwing.field_78808_h = -newangle + 0.4F;
      this.Lwing2.field_78808_h = -newangle + 0.6F;
      this.Lwing3.field_78808_h = -newangle + 0.2F;
      if ((double)f1 > 0.1) {
         newangle = MathHelper.func_76134_b(f2 * 2.0F * this.wingspeed) * (float)Math.PI * 0.25F * f1;
      } else {
         newangle = 0.0F;
      }

      if (current_activity == 2 && c.getAttacking() == 0) {
         newangle = -1.0F;
         this.Rleg1.field_78795_f = newangle;
         this.Lleg1.field_78795_f = newangle;
      } else {
         this.Rleg1.field_78795_f = newangle;
         this.Lleg1.field_78795_f = -newangle;
      }

      newangle = MathHelper.func_76134_b(f2 * 0.9F * this.wingspeed) * (float)Math.PI * 0.06F;
      if (c.func_70906_o()) {
         newangle = 0.0F;
      }

      if (c.getAttacking() != 0) {
         newangle = MathHelper.func_76134_b(f2 * 1.3F * this.wingspeed) * (float)Math.PI * 0.12F;
      }

      this.tail2.field_78796_g = newangle;
      this.tail3.field_78798_e = this.tail2.field_78798_e + (float)Math.cos((double)this.tail2.field_78796_g) * 6.0F;
      this.tail3.field_78800_c = this.tail2.field_78800_c + (float)Math.sin((double)this.tail2.field_78796_g) * 6.0F;
      this.tail3.field_78796_g = newangle * 1.6F;
      this.tail4.field_78798_e = this.tail3.field_78798_e + (float)Math.cos((double)this.tail3.field_78796_g) * 5.0F;
      this.tail4.field_78800_c = this.tail3.field_78800_c + (float)Math.sin((double)this.tail3.field_78796_g) * 5.0F;
      this.tail4.field_78796_g = newangle * 2.6F;
      this.Tail5.field_78798_e = this.tail4.field_78798_e + (float)Math.cos((double)this.tail4.field_78796_g) * 4.0F;
      this.Tail5.field_78800_c = this.tail4.field_78800_c + (float)Math.sin((double)this.tail4.field_78796_g) * 4.0F;
      this.Tail5.field_78796_g = newangle * 3.6F;
      this.Tail6.field_78798_e = this.Tail5.field_78798_e + (float)Math.cos((double)this.Tail5.field_78796_g) * 4.0F;
      this.Tail6.field_78800_c = this.Tail5.field_78800_c + (float)Math.sin((double)this.Tail5.field_78796_g) * 4.0F;
      this.Tail6.field_78796_g = newangle * 4.6F;
      float h3;
      float h1 = h3 = f3 * 2.0F / 3.0F;
      float d3;
      float d1 = d3 = f4 * 2.0F / 3.0F;
      float h2;
      float d2;
      if (h1 < 0.0F) {
         h2 = h3 = h1 / 2.0F;
         d2 = d3 = d1 / 2.0F;
      } else {
         h2 = h1 = h3 / 2.0F;
         d2 = d1 = d3 / 2.0F;
      }

      this.head.field_78796_g = (float)Math.toRadians((double)h2);
      this.snout.field_78796_g = (float)Math.toRadians((double)h2);
      this.headfin.field_78796_g = (float)Math.toRadians((double)h2);
      this.jaw.field_78796_g = (float)Math.toRadians((double)h2);
      this.jaw.field_78798_e = this.snout.field_78798_e - (float)Math.cos((double)this.snout.field_78796_g);
      this.jaw.field_78800_c = this.snout.field_78800_c - (float)Math.sin((double)this.snout.field_78796_g);
      this.neck.field_78796_g = (float)Math.toRadians((double)h2) / 2.0F;
      this.Lhead.field_78796_g = (float)Math.toRadians((double)h1);
      this.Lsnout.field_78796_g = (float)Math.toRadians((double)h1);
      this.Lheadfin.field_78796_g = (float)Math.toRadians((double)h1);
      this.Ljaw.field_78796_g = (float)Math.toRadians((double)h1);
      this.Ljaw.field_78798_e = this.Lsnout.field_78798_e - (float)Math.cos((double)this.Lsnout.field_78796_g);
      this.Ljaw.field_78800_c = this.Lsnout.field_78800_c - (float)Math.sin((double)this.Lsnout.field_78796_g);
      this.Lneck.field_78796_g = (float)Math.toRadians((double)h1) / 2.0F;
      this.Rhead.field_78796_g = (float)Math.toRadians((double)h3);
      this.Rsnout.field_78796_g = (float)Math.toRadians((double)h3);
      this.Rheadfin.field_78796_g = (float)Math.toRadians((double)h3);
      this.Rjaw.field_78796_g = (float)Math.toRadians((double)h3);
      this.Rjaw.field_78798_e = this.Rsnout.field_78798_e - (float)Math.cos((double)this.Rsnout.field_78796_g);
      this.Rjaw.field_78800_c = this.Rsnout.field_78800_c - (float)Math.sin((double)this.Rsnout.field_78796_g);
      this.Rneck.field_78796_g = (float)Math.toRadians((double)h3) / 2.0F;
      float Rjx = 0.0F;
      float jx = 0.0F;
      float Ljx = 0.0F;
      if (c.getAttacking() != 0) {
         newangle = MathHelper.func_76134_b(f2 * 1.9F * this.wingspeed) * (float)Math.PI * 0.2F;
         Ljx = 0.2F + newangle;
         newangle = MathHelper.func_76134_b(f2 * 2.1F * this.wingspeed) * (float)Math.PI * 0.2F;
         Rjx = 0.2F + newangle;
         newangle = MathHelper.func_76134_b(f2 * 2.3F * this.wingspeed) * (float)Math.PI * 0.2F;
         jx = 0.2F + newangle;
      }

      this.head.field_78795_f = (float)Math.toRadians((double)d2);
      this.snout.field_78795_f = (float)Math.toRadians((double)d2);
      this.headfin.field_78795_f = (float)Math.toRadians((double)d2);
      this.jaw.field_78795_f = (float)Math.toRadians((double)d2) + jx;
      this.Lhead.field_78795_f = (float)Math.toRadians((double)d1);
      this.Lsnout.field_78795_f = (float)Math.toRadians((double)d1);
      this.Lheadfin.field_78795_f = (float)Math.toRadians((double)d1);
      this.Ljaw.field_78795_f = (float)Math.toRadians((double)d1) + Ljx;
      this.Rhead.field_78795_f = (float)Math.toRadians((double)d3);
      this.Rsnout.field_78795_f = (float)Math.toRadians((double)d3);
      this.Rheadfin.field_78795_f = (float)Math.toRadians((double)d3);
      this.Rjaw.field_78795_f = (float)Math.toRadians((double)d3) + Rjx;
      d1 = (float)c.getHead1Ext();
      d2 = (float)c.getHead2Ext();
      d3 = (float)c.getHead3Ext();
      this.Lneck.field_78795_f = (float)Math.toRadians((double)d1);
      this.neck.field_78795_f = (float)Math.toRadians((double)d2);
      this.Rneck.field_78795_f = (float)Math.toRadians((double)d3);
      this.Lhead.field_78797_d = this.Lneck.field_78797_d - (float)Math.cos((double)this.Lneck.field_78795_f) * 7.0F;
      this.Lheadfin.field_78797_d = this.Lsnout.field_78797_d = this.Ljaw.field_78797_d = this.Lhead.field_78797_d;
      this.Lhead.field_78798_e = this.Lneck.field_78798_e - (float)Math.sin((double)this.Lneck.field_78795_f) * 7.0F;
      this.Lheadfin.field_78798_e = this.Lsnout.field_78798_e = this.Ljaw.field_78798_e = this.Lhead.field_78798_e;
      this.Lhead.field_78800_c = this.Lneck.field_78800_c - (float)Math.sin((double)this.Lneck.field_78796_g) * 7.0F * (float)Math.sin((double)this.Lneck.field_78795_f);
      this.Lheadfin.field_78800_c = this.Lsnout.field_78800_c = this.Ljaw.field_78800_c = this.Lhead.field_78800_c;
      this.Rhead.field_78797_d = this.Rneck.field_78797_d - (float)Math.cos((double)this.Rneck.field_78795_f) * 7.0F;
      this.Rheadfin.field_78797_d = this.Rsnout.field_78797_d = this.Rjaw.field_78797_d = this.Rhead.field_78797_d;
      this.Rhead.field_78798_e = this.Rneck.field_78798_e - (float)Math.sin((double)this.Rneck.field_78795_f) * 7.0F;
      this.Rheadfin.field_78798_e = this.Rsnout.field_78798_e = this.Rjaw.field_78798_e = this.Rhead.field_78798_e;
      this.Rhead.field_78800_c = this.Rneck.field_78800_c - (float)Math.sin((double)this.Rneck.field_78796_g) * 7.0F * (float)Math.sin((double)this.Rneck.field_78795_f);
      this.Rheadfin.field_78800_c = this.Rsnout.field_78800_c = this.Rjaw.field_78800_c = this.Rhead.field_78800_c;
      this.head.field_78797_d = this.neck.field_78797_d - (float)Math.cos((double)this.neck.field_78795_f) * 7.0F;
      this.headfin.field_78797_d = this.snout.field_78797_d = this.jaw.field_78797_d = this.head.field_78797_d;
      this.head.field_78798_e = this.neck.field_78798_e - (float)Math.sin((double)this.neck.field_78795_f) * 7.0F;
      this.headfin.field_78798_e = this.snout.field_78798_e = this.jaw.field_78798_e = this.head.field_78798_e;
      this.head.field_78800_c = this.neck.field_78800_c - (float)Math.sin((double)this.neck.field_78796_g) * 7.0F * (float)Math.sin((double)this.neck.field_78795_f);
      this.headfin.field_78800_c = this.snout.field_78800_c = this.jaw.field_78800_c = this.head.field_78800_c;
      ModelRenderer var10000 = this.Lpower;
      var10000.field_78795_f += 0.03F;
      if ((double)this.Lpower.field_78795_f > Math.PI) {
         var10000 = this.Lpower;
         var10000.field_78795_f = (float)((double)var10000.field_78795_f - (Math.PI * 2D));
      }

      var10000 = this.Cpower;
      var10000.field_78795_f += 0.04F;
      if ((double)this.Cpower.field_78795_f > Math.PI) {
         var10000 = this.Cpower;
         var10000.field_78795_f = (float)((double)var10000.field_78795_f - (Math.PI * 2D));
      }

      var10000 = this.Rpower;
      var10000.field_78795_f += 0.05F;
      if ((double)this.Rpower.field_78795_f > Math.PI) {
         var10000 = this.Rpower;
         var10000.field_78795_f = (float)((double)var10000.field_78795_f - (Math.PI * 2D));
      }

      var10000 = this.Lpower;
      var10000.field_78796_g += 0.035F;
      if ((double)this.Lpower.field_78796_g > Math.PI) {
         var10000 = this.Lpower;
         var10000.field_78796_g = (float)((double)var10000.field_78796_g - (Math.PI * 2D));
      }

      var10000 = this.Cpower;
      var10000.field_78796_g += 0.046F;
      if ((double)this.Cpower.field_78796_g > Math.PI) {
         var10000 = this.Cpower;
         var10000.field_78796_g = (float)((double)var10000.field_78796_g - (Math.PI * 2D));
      }

      var10000 = this.Rpower;
      var10000.field_78796_g += 0.065F;
      if ((double)this.Rpower.field_78796_g > Math.PI) {
         var10000 = this.Rpower;
         var10000.field_78796_g = (float)((double)var10000.field_78796_g - (Math.PI * 2D));
      }

      var10000 = this.Lpower;
      var10000.field_78808_h += 0.05F;
      if ((double)this.Lpower.field_78808_h > Math.PI) {
         var10000 = this.Lpower;
         var10000.field_78808_h = (float)((double)var10000.field_78808_h - (Math.PI * 2D));
      }

      var10000 = this.Cpower;
      var10000.field_78808_h += 0.13F;
      if ((double)this.Cpower.field_78808_h > Math.PI) {
         var10000 = this.Cpower;
         var10000.field_78808_h = (float)((double)var10000.field_78808_h - (Math.PI * 2D));
      }

      var10000 = this.Rpower;
      var10000.field_78808_h += 0.03F;
      if ((double)this.Rpower.field_78808_h > Math.PI) {
         var10000 = this.Rpower;
         var10000.field_78808_h = (float)((double)var10000.field_78808_h - (Math.PI * 2D));
      }

      this.body.func_78785_a(f5);
      this.neck1.func_78785_a(f5);
      this.neck.func_78785_a(f5);
      this.neckbase.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.Rleg1.func_78785_a(f5);
      this.Lleg1.func_78785_a(f5);
      this.snout.func_78785_a(f5);
      this.tail2.func_78785_a(f5);
      this.tail3.func_78785_a(f5);
      this.tail4.func_78785_a(f5);
      this.Tail5.func_78785_a(f5);
      this.Tail6.func_78785_a(f5);
      this.Lneck1.func_78785_a(f5);
      this.Lneck.func_78785_a(f5);
      this.Lhead.func_78785_a(f5);
      this.Lsnout.func_78785_a(f5);
      this.Rneck1.func_78785_a(f5);
      this.Rneck.func_78785_a(f5);
      this.Rhead.func_78785_a(f5);
      this.Rsnout.func_78785_a(f5);
      this.headfin.func_78785_a(f5);
      this.Lheadfin.func_78785_a(f5);
      this.Rheadfin.func_78785_a(f5);
      this.Backfin.func_78785_a(f5);
      this.Ljaw.func_78785_a(f5);
      this.jaw.func_78785_a(f5);
      this.Rjaw.func_78785_a(f5);
      GL11.glPushMatrix();
      GL11.glEnable(2977);
      GL11.glEnable(3042);
      GL11.glBlendFunc(770, 771);
      GL11.glColor4f(0.75F, 0.75F, 0.75F, 0.55F);
      this.Rwing2.func_78785_a(f5);
      this.Rwing3.func_78785_a(f5);
      this.Lwing2.func_78785_a(f5);
      this.Lwing3.func_78785_a(f5);
      this.Lwing.func_78785_a(f5);
      this.Rwing.func_78785_a(f5);
      OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0F, 240.0F);
      this.Lpower.func_78785_a(f5);
      this.Cpower.func_78785_a(f5);
      this.Rpower.func_78785_a(f5);
      GL11.glDisable(3042);
      GL11.glPopMatrix();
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
