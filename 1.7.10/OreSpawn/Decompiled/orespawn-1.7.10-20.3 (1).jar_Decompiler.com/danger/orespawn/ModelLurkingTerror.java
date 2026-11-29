package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelLurkingTerror extends ModelBase {
   private float wingspeed = 1.0F;
   ModelRenderer body;
   ModelRenderer leg1;
   ModelRenderer leg1part2;
   ModelRenderer leg1part3;
   ModelRenderer leg2;
   ModelRenderer leg2part2;
   ModelRenderer leg2part3;
   ModelRenderer leg3;
   ModelRenderer leg3part2;
   ModelRenderer leg3part3;
   ModelRenderer leg4;
   ModelRenderer leg4part2;
   ModelRenderer leg4part3;
   ModelRenderer leg5;
   ModelRenderer leg5part2;
   ModelRenderer leg6;
   ModelRenderer leg6part2;
   ModelRenderer thorax;
   ModelRenderer abdomen;
   ModelRenderer head;
   ModelRenderer jaw1;
   ModelRenderer jaw1part2;
   ModelRenderer jaw1tooth1;
   ModelRenderer jaw1tooth2;
   ModelRenderer jaw1tooth3;
   ModelRenderer jaw1tooth4;
   ModelRenderer jaw1tooth5;
   ModelRenderer jaw1tooth6;
   ModelRenderer jaw2;
   ModelRenderer jaw2part2;
   ModelRenderer jaw2tooth1;
   ModelRenderer jaw2tooth2;
   ModelRenderer jaw2tooth3;
   ModelRenderer jaw2tooth4;
   ModelRenderer jaw2tooth5;
   ModelRenderer jaw2tooth6;
   ModelRenderer jaw3;
   ModelRenderer jaw3part2;
   ModelRenderer jaw3tooth1;
   ModelRenderer jaw3tooth2;
   ModelRenderer jaw3tooth3;
   ModelRenderer jaw3tooth4;
   ModelRenderer jaw3tooth5;
   ModelRenderer jaw3tooth6;
   ModelRenderer jaw4;
   ModelRenderer jaw4part2;
   ModelRenderer jaw4tooth1;
   ModelRenderer jaw4tooth2;
   ModelRenderer jaw4tooth3;
   ModelRenderer jaw4tooth4;
   ModelRenderer jaw4tooth5;
   ModelRenderer jaw4tooth6;
   ModelRenderer tonguepart1;
   ModelRenderer tonguepart2;
   ModelRenderer tonguepart3;
   ModelRenderer wing_1;
   ModelRenderer wing_2;
   ModelRenderer wing_3;
   ModelRenderer wing_4;

   public ModelLurkingTerror() {
      this.wingspeed = 1.0F;
      this.field_78090_t = 256;
      this.field_78089_u = 64;
      this.body = new ModelRenderer(this, 39, 27);
      this.body.func_78789_a(-4.0F, -4.0F, -8.0F, 8, 8, 12);
      this.body.func_78793_a(0.0F, 10.0F, 0.0F);
      this.body.func_78787_b(256, 64);
      this.body.field_78809_i = true;
      this.setRotation(this.body, 0.0F, 0.0F, 0.0F);
      this.leg1 = new ModelRenderer(this, 18, 0);
      this.leg1.func_78789_a(-15.0F, -1.5F, -1.5F, 16, 3, 3);
      this.leg1.func_78793_a(-4.0F, 10.0F, -1.0F);
      this.leg1.func_78787_b(256, 64);
      this.leg1.field_78809_i = true;
      this.setRotation(this.leg1, 0.0F, -0.5759587F, -0.1919862F);
      this.leg1part2 = new ModelRenderer(this, 58, 0);
      this.leg1part2.func_78789_a(-15.0F, -1.5F, -1.5F, 3, 8, 3);
      this.leg1part2.func_78793_a(-4.0F, 10.0F, -1.0F);
      this.leg1part2.func_78787_b(256, 64);
      this.leg1part2.field_78809_i = true;
      this.setRotation(this.leg1part2, 0.0F, -0.5759587F, -0.1919862F);
      this.leg1part3 = new ModelRenderer(this, 0, 0);
      this.leg1part3.func_78789_a(-15.0F, -1.0F, -1.0F, 2, 8, 2);
      this.leg1part3.func_78793_a(-4.0F, 10.0F, -1.0F);
      this.leg1part3.func_78787_b(256, 64);
      this.leg1part3.field_78809_i = true;
      this.setRotation(this.leg1part3, 0.0F, -0.5759587F, -0.6753082F);
      this.leg2 = new ModelRenderer(this, 18, 0);
      this.leg2.func_78789_a(-1.0F, -1.5F, -1.5F, 16, 3, 3);
      this.leg2.func_78793_a(4.0F, 10.0F, -1.0F);
      this.leg2.func_78787_b(256, 64);
      this.leg2.field_78809_i = true;
      this.setRotation(this.leg2, 0.0F, 0.5759587F, 0.1919862F);
      this.leg2part2 = new ModelRenderer(this, 58, 0);
      this.leg2part2.func_78789_a(12.0F, -1.5F, -1.5F, 3, 8, 3);
      this.leg2part2.func_78793_a(4.0F, 10.0F, -1.0F);
      this.leg2part2.func_78787_b(256, 64);
      this.leg2part2.field_78809_i = true;
      this.setRotation(this.leg2part2, 0.0F, 0.5759587F, 0.1919862F);
      this.leg2part3 = new ModelRenderer(this, 0, 0);
      this.leg2part3.func_78789_a(13.0F, -1.0F, -1.0F, 2, 8, 2);
      this.leg2part3.func_78793_a(4.0F, 10.0F, -1.0F);
      this.leg2part3.func_78787_b(256, 64);
      this.leg2part3.field_78809_i = true;
      this.setRotation(this.leg2part3, 0.0F, 0.5759587F, 0.6753028F);
      this.leg3 = new ModelRenderer(this, 18, 0);
      this.leg3.func_78789_a(-15.0F, -1.5F, -1.5F, 16, 3, 3);
      this.leg3.func_78793_a(-4.0F, 10.0F, 1.0F);
      this.leg3.func_78787_b(256, 64);
      this.leg3.field_78809_i = true;
      this.setRotation(this.leg3, 0.0F, 0.2792527F, -0.1919862F);
      this.leg3part2 = new ModelRenderer(this, 58, 0);
      this.leg3part2.func_78789_a(-15.0F, -1.5F, -1.5F, 3, 8, 3);
      this.leg3part2.func_78793_a(-4.0F, 10.0F, 1.0F);
      this.leg3part2.func_78787_b(256, 64);
      this.leg3part2.field_78809_i = true;
      this.setRotation(this.leg3part2, 0.0F, 0.2792527F, -0.1919862F);
      this.leg3part3 = new ModelRenderer(this, 0, 0);
      this.leg3part3.func_78789_a(-15.0F, -1.0F, -1.0F, 2, 8, 2);
      this.leg3part3.func_78793_a(-4.0F, 10.0F, 1.0F);
      this.leg3part3.func_78787_b(256, 64);
      this.leg3part3.field_78809_i = true;
      this.setRotation(this.leg3part3, 0.0F, 0.2792527F, -0.6753028F);
      this.leg4 = new ModelRenderer(this, 18, 0);
      this.leg4.func_78789_a(-1.0F, -1.5F, -1.5F, 16, 3, 3);
      this.leg4.func_78793_a(4.0F, 10.0F, 1.0F);
      this.leg4.func_78787_b(256, 64);
      this.leg4.field_78809_i = true;
      this.setRotation(this.leg4, 0.0F, -0.2792527F, 0.1919862F);
      this.leg4part2 = new ModelRenderer(this, 58, 0);
      this.leg4part2.func_78789_a(12.0F, -1.5F, -1.5F, 3, 8, 3);
      this.leg4part2.func_78793_a(4.0F, 10.0F, 1.0F);
      this.leg4part2.func_78787_b(256, 64);
      this.leg4part2.field_78809_i = true;
      this.setRotation(this.leg4part2, 0.0F, -0.2792527F, 0.1919862F);
      this.leg4part3 = new ModelRenderer(this, 0, 0);
      this.leg4part3.func_78789_a(13.0F, -1.0F, -1.0F, 2, 8, 2);
      this.leg4part3.func_78793_a(4.0F, 10.0F, 1.0F);
      this.leg4part3.func_78787_b(256, 64);
      this.leg4part3.field_78809_i = true;
      this.setRotation(this.leg4part3, 0.0F, -0.2792527F, 0.6753028F);
      this.leg5 = new ModelRenderer(this, 119, 0);
      this.leg5.func_78789_a(-4.0F, -1.5F, -1.5F, 25, 3, 3);
      this.leg5.func_78793_a(4.0F, 10.0F, 4.0F);
      this.leg5.func_78787_b(256, 64);
      this.leg5.field_78809_i = true;
      this.setRotation(this.leg5, 0.0F, -1.134359F, 0.3407057F);
      this.leg5part2 = new ModelRenderer(this, 18, 9);
      this.leg5part2.func_78789_a(18.0F, -1.5F, -1.5F, 3, 10, 3);
      this.leg5part2.func_78793_a(4.0F, 10.0F, 4.0F);
      this.leg5part2.func_78787_b(256, 64);
      this.leg5part2.field_78809_i = true;
      this.setRotation(this.leg5part2, 0.0F, -1.134359F, 0.3407057F);
      this.leg6 = new ModelRenderer(this, 119, 0);
      this.leg6.func_78789_a(-21.0F, -1.5F, -1.5F, 25, 3, 3);
      this.leg6.func_78793_a(-4.0F, 10.0F, 4.0F);
      this.leg6.func_78787_b(256, 64);
      this.leg6.field_78809_i = true;
      this.setRotation(this.leg6, 0.0F, 1.134359F, -0.3407057F);
      this.leg6part2 = new ModelRenderer(this, 18, 9);
      this.leg6part2.func_78789_a(-21.0F, -1.5F, -1.5F, 3, 10, 3);
      this.leg6part2.func_78793_a(-4.0F, 10.0F, 4.0F);
      this.leg6part2.func_78787_b(256, 64);
      this.leg6part2.field_78809_i = true;
      this.setRotation(this.leg6part2, 0.0F, 1.134359F, -0.3407057F);
      this.thorax = new ModelRenderer(this, 0, 42);
      this.thorax.func_78789_a(-2.0F, -2.0F, -6.0F, 4, 4, 18);
      this.thorax.func_78793_a(0.0F, 10.0F, 9.0F);
      this.thorax.func_78787_b(256, 64);
      this.thorax.field_78809_i = true;
      this.setRotation(this.thorax, -0.2602503F, 0.0F, 0.0F);
      this.abdomen = new ModelRenderer(this, 118, 18);
      this.abdomen.func_78789_a(-3.0F, -3.0F, 0.0F, 6, 6, 16);
      this.abdomen.func_78793_a(0.0F, 13.0F, 20.0F);
      this.abdomen.func_78787_b(256, 64);
      this.abdomen.field_78809_i = true;
      this.setRotation(this.abdomen, 0.0F, 0.0F, 0.0F);
      this.head = new ModelRenderer(this, 27, 48);
      this.head.func_78789_a(-3.0F, -3.0F, -3.0F, 6, 6, 5);
      this.head.func_78793_a(0.0F, 10.0F, -8.0F);
      this.head.func_78787_b(256, 64);
      this.head.field_78809_i = true;
      this.setRotation(this.head, 0.0F, 0.0F, 0.0F);
      this.jaw1 = new ModelRenderer(this, 96, 31);
      this.jaw1.func_78789_a(-1.0F, -1.0F, -13.0F, 1, 2, 14);
      this.jaw1.func_78793_a(-2.0F, 10.0F, -8.0F);
      this.jaw1.func_78787_b(256, 64);
      this.jaw1.field_78809_i = true;
      this.setRotation(this.jaw1, 0.0F, 0.4089647F, 0.0F);
      this.jaw1part2 = new ModelRenderer(this, 39, 17);
      this.jaw1part2.func_78789_a(-1.1F, -2.0F, -5.0F, 1, 4, 5);
      this.jaw1part2.func_78793_a(-2.0F, 10.0F, -8.0F);
      this.jaw1part2.func_78787_b(256, 64);
      this.jaw1part2.field_78809_i = true;
      this.setRotation(this.jaw1part2, 0.0F, 0.4089647F, 0.0F);
      this.jaw1tooth1 = new ModelRenderer(this, 39, 27);
      this.jaw1tooth1.func_78789_a(0.0F, -0.5F, -13.0F, 1, 1, 1);
      this.jaw1tooth1.func_78793_a(-2.0F, 10.0F, -8.0F);
      this.jaw1tooth1.func_78787_b(256, 64);
      this.jaw1tooth1.field_78809_i = true;
      this.setRotation(this.jaw1tooth1, 0.0F, 0.4089647F, 0.0F);
      this.jaw1tooth2 = new ModelRenderer(this, 39, 27);
      this.jaw1tooth2.func_78789_a(0.0F, -0.5F, -11.0F, 1, 1, 1);
      this.jaw1tooth2.func_78793_a(-2.0F, 10.0F, -8.0F);
      this.jaw1tooth2.func_78787_b(256, 64);
      this.jaw1tooth2.field_78809_i = true;
      this.setRotation(this.jaw1tooth2, 0.0F, 0.4089647F, 0.0F);
      this.jaw1tooth3 = new ModelRenderer(this, 39, 27);
      this.jaw1tooth3.func_78789_a(0.0F, -0.5F, -9.0F, 1, 1, 1);
      this.jaw1tooth3.func_78793_a(-2.0F, 10.0F, -8.0F);
      this.jaw1tooth3.func_78787_b(256, 64);
      this.jaw1tooth3.field_78809_i = true;
      this.setRotation(this.jaw1tooth3, 0.0F, 0.4089647F, 0.0F);
      this.jaw1tooth4 = new ModelRenderer(this, 39, 27);
      this.jaw1tooth4.func_78789_a(0.0F, -0.5F, -7.0F, 1, 1, 1);
      this.jaw1tooth4.func_78793_a(-2.0F, 10.0F, -8.0F);
      this.jaw1tooth4.func_78787_b(256, 64);
      this.jaw1tooth4.field_78809_i = true;
      this.setRotation(this.jaw1tooth4, 0.0F, 0.4089647F, 0.0F);
      this.jaw1tooth5 = new ModelRenderer(this, 39, 27);
      this.jaw1tooth5.func_78789_a(0.0F, -1.5F, -4.5F, 1, 1, 1);
      this.jaw1tooth5.func_78793_a(-2.0F, 10.0F, -8.0F);
      this.jaw1tooth5.func_78787_b(256, 64);
      this.jaw1tooth5.field_78809_i = true;
      this.setRotation(this.jaw1tooth5, 0.0F, 0.4089647F, 0.0F);
      this.jaw1tooth6 = new ModelRenderer(this, 39, 27);
      this.jaw1tooth6.func_78789_a(0.0F, 0.5F, -4.5F, 1, 1, 1);
      this.jaw1tooth6.func_78793_a(-2.0F, 10.0F, -8.0F);
      this.jaw1tooth6.func_78787_b(256, 64);
      this.jaw1tooth6.field_78809_i = true;
      this.setRotation(this.jaw1tooth6, 0.0F, 0.4089647F, 0.0F);
      this.jaw2 = new ModelRenderer(this, 96, 48);
      this.jaw2.func_78789_a(0.0F, -1.0F, -13.0F, 1, 2, 14);
      this.jaw2.func_78793_a(2.0F, 10.0F, -8.0F);
      this.jaw2.func_78787_b(256, 64);
      this.jaw2.field_78809_i = true;
      this.setRotation(this.jaw2, 0.0F, -0.4089656F, 0.0F);
      this.jaw2part2 = new ModelRenderer(this, 39, 7);
      this.jaw2part2.func_78789_a(0.1F, -2.0F, -5.0F, 1, 4, 5);
      this.jaw2part2.func_78793_a(2.0F, 10.0F, -8.0F);
      this.jaw2part2.func_78787_b(256, 64);
      this.jaw2part2.field_78809_i = true;
      this.setRotation(this.jaw2part2, 0.0F, -0.4089656F, 0.0F);
      this.jaw2tooth1 = new ModelRenderer(this, 96, 48);
      this.jaw2tooth1.func_78789_a(-1.0F, -0.5F, -13.0F, 1, 1, 1);
      this.jaw2tooth1.func_78793_a(2.0F, 10.0F, -8.0F);
      this.jaw2tooth1.func_78787_b(256, 64);
      this.jaw2tooth1.field_78809_i = true;
      this.setRotation(this.jaw2tooth1, 0.0F, -0.4089656F, 0.0F);
      this.jaw2tooth2 = new ModelRenderer(this, 96, 48);
      this.jaw2tooth2.func_78789_a(-1.0F, -0.5F, -11.0F, 1, 1, 1);
      this.jaw2tooth2.func_78793_a(2.0F, 10.0F, -8.0F);
      this.jaw2tooth2.func_78787_b(256, 64);
      this.jaw2tooth2.field_78809_i = true;
      this.setRotation(this.jaw2tooth2, 0.0F, -0.4089656F, 0.0F);
      this.jaw2tooth3 = new ModelRenderer(this, 96, 48);
      this.jaw2tooth3.func_78789_a(-1.0F, -0.5F, -9.0F, 1, 1, 1);
      this.jaw2tooth3.func_78793_a(2.0F, 10.0F, -8.0F);
      this.jaw2tooth3.func_78787_b(256, 64);
      this.jaw2tooth3.field_78809_i = true;
      this.setRotation(this.jaw2tooth3, 0.0F, -0.4089656F, 0.0F);
      this.jaw2tooth4 = new ModelRenderer(this, 96, 48);
      this.jaw2tooth4.func_78789_a(-1.0F, -0.5F, -7.0F, 1, 1, 1);
      this.jaw2tooth4.func_78793_a(2.0F, 10.0F, -8.0F);
      this.jaw2tooth4.func_78787_b(256, 64);
      this.jaw2tooth4.field_78809_i = true;
      this.setRotation(this.jaw2tooth4, 0.0F, -0.4089656F, 0.0F);
      this.jaw2tooth5 = new ModelRenderer(this, 96, 48);
      this.jaw2tooth5.func_78789_a(-1.0F, -1.5F, -4.5F, 1, 1, 1);
      this.jaw2tooth5.func_78793_a(2.0F, 10.0F, -8.0F);
      this.jaw2tooth5.func_78787_b(256, 64);
      this.jaw2tooth5.field_78809_i = true;
      this.setRotation(this.jaw2tooth5, 0.0F, -0.4089656F, 0.0F);
      this.jaw2tooth6 = new ModelRenderer(this, 96, 48);
      this.jaw2tooth6.func_78789_a(-1.0F, 0.5F, -4.5F, 1, 1, 1);
      this.jaw2tooth6.func_78793_a(2.0F, 10.0F, -8.0F);
      this.jaw2tooth6.func_78787_b(256, 64);
      this.jaw2tooth6.field_78809_i = true;
      this.setRotation(this.jaw2tooth6, 0.0F, -0.4089656F, 0.0F);
      this.jaw3 = new ModelRenderer(this, 95, 16);
      this.jaw3.func_78789_a(-1.0F, -1.0F, -13.0F, 2, 1, 14);
      this.jaw3.func_78793_a(0.0F, 8.0F, -8.0F);
      this.jaw3.func_78787_b(256, 64);
      this.jaw3.field_78809_i = true;
      this.setRotation(this.jaw3, -0.4089647F, 0.0F, 0.0F);
      this.jaw3part2 = new ModelRenderer(this, 0, 27);
      this.jaw3part2.func_78789_a(-2.0F, -1.0F, -5.0F, 4, 1, 5);
      this.jaw3part2.func_78793_a(0.0F, 7.9F, -8.0F);
      this.jaw3part2.func_78787_b(256, 64);
      this.jaw3part2.field_78809_i = true;
      this.setRotation(this.jaw3part2, -0.4089647F, 0.0F, 0.0F);
      this.jaw3tooth1 = new ModelRenderer(this, 95, 16);
      this.jaw3tooth1.func_78789_a(-0.5F, 0.0F, -13.0F, 1, 1, 1);
      this.jaw3tooth1.func_78793_a(0.0F, 8.0F, -8.0F);
      this.jaw3tooth1.func_78787_b(256, 64);
      this.jaw3tooth1.field_78809_i = true;
      this.setRotation(this.jaw3tooth1, -0.4089647F, 0.0F, 0.0F);
      this.jaw3tooth2 = new ModelRenderer(this, 95, 16);
      this.jaw3tooth2.func_78789_a(-0.5F, 0.0F, -11.0F, 1, 1, 1);
      this.jaw3tooth2.func_78793_a(0.0F, 8.0F, -8.0F);
      this.jaw3tooth2.func_78787_b(256, 64);
      this.jaw3tooth2.field_78809_i = true;
      this.setRotation(this.jaw3tooth2, -0.4089647F, 0.0F, 0.0F);
      this.jaw3tooth3 = new ModelRenderer(this, 95, 16);
      this.jaw3tooth3.func_78789_a(-0.5F, 0.0F, -9.0F, 1, 1, 1);
      this.jaw3tooth3.func_78793_a(0.0F, 8.0F, -8.0F);
      this.jaw3tooth3.func_78787_b(256, 64);
      this.jaw3tooth3.field_78809_i = true;
      this.setRotation(this.jaw3tooth3, -0.4089647F, 0.0F, 0.0F);
      this.jaw3tooth4 = new ModelRenderer(this, 95, 16);
      this.jaw3tooth4.func_78789_a(-0.5F, 0.0F, -7.0F, 1, 1, 1);
      this.jaw3tooth4.func_78793_a(0.0F, 8.0F, -8.0F);
      this.jaw3tooth4.func_78787_b(256, 64);
      this.jaw3tooth4.field_78809_i = true;
      this.setRotation(this.jaw3tooth4, -0.4089647F, 0.0F, 0.0F);
      this.jaw3tooth5 = new ModelRenderer(this, 95, 16);
      this.jaw3tooth5.func_78789_a(-1.5F, 0.0F, -4.5F, 1, 1, 1);
      this.jaw3tooth5.func_78793_a(0.0F, 8.0F, -8.0F);
      this.jaw3tooth5.func_78787_b(256, 64);
      this.jaw3tooth5.field_78809_i = true;
      this.setRotation(this.jaw3tooth5, -0.4089647F, 0.0F, 0.0F);
      this.jaw3tooth6 = new ModelRenderer(this, 95, 16);
      this.jaw3tooth6.func_78789_a(0.5F, 0.0F, -4.5F, 1, 1, 1);
      this.jaw3tooth6.func_78793_a(0.0F, 8.0F, -8.0F);
      this.jaw3tooth6.func_78787_b(256, 64);
      this.jaw3tooth6.field_78809_i = true;
      this.setRotation(this.jaw3tooth6, -0.4089647F, 0.0F, 0.0F);
      this.jaw4 = new ModelRenderer(this, 95, 0);
      this.jaw4.func_78789_a(-1.0F, 0.0F, -13.0F, 2, 1, 14);
      this.jaw4.func_78793_a(0.0F, 12.0F, -8.0F);
      this.jaw4.func_78787_b(256, 64);
      this.jaw4.field_78809_i = true;
      this.setRotation(this.jaw4, 0.4089656F, 0.0F, 0.0F);
      this.jaw4part2 = new ModelRenderer(this, 0, 20);
      this.jaw4part2.func_78789_a(-2.0F, 0.0F, -5.0F, 4, 1, 5);
      this.jaw4part2.func_78793_a(0.0F, 12.1F, -8.0F);
      this.jaw4part2.func_78787_b(256, 64);
      this.jaw4part2.field_78809_i = true;
      this.setRotation(this.jaw4part2, 0.4089656F, 0.0F, 0.0F);
      this.jaw4tooth1 = new ModelRenderer(this, 95, 0);
      this.jaw4tooth1.func_78789_a(-0.5F, -1.0F, -13.0F, 1, 1, 1);
      this.jaw4tooth1.func_78793_a(0.0F, 12.0F, -8.0F);
      this.jaw4tooth1.func_78787_b(256, 64);
      this.jaw4tooth1.field_78809_i = true;
      this.setRotation(this.jaw4tooth1, 0.4089656F, 0.0F, 0.0F);
      this.jaw4tooth2 = new ModelRenderer(this, 95, 0);
      this.jaw4tooth2.func_78789_a(-0.5F, -1.0F, -11.0F, 1, 1, 1);
      this.jaw4tooth2.func_78793_a(0.0F, 12.0F, -8.0F);
      this.jaw4tooth2.func_78787_b(256, 64);
      this.jaw4tooth2.field_78809_i = true;
      this.setRotation(this.jaw4tooth2, 0.4089656F, 0.0F, 0.0F);
      this.jaw4tooth3 = new ModelRenderer(this, 95, 0);
      this.jaw4tooth3.func_78789_a(-0.5F, -1.0F, -9.0F, 1, 1, 1);
      this.jaw4tooth3.func_78793_a(0.0F, 12.0F, -8.0F);
      this.jaw4tooth3.func_78787_b(256, 64);
      this.jaw4tooth3.field_78809_i = true;
      this.setRotation(this.jaw4tooth3, 0.4089656F, 0.0F, 0.0F);
      this.jaw4tooth4 = new ModelRenderer(this, 95, 0);
      this.jaw4tooth4.func_78789_a(-0.5F, -1.0F, -7.0F, 1, 1, 1);
      this.jaw4tooth4.func_78793_a(0.0F, 12.0F, -8.0F);
      this.jaw4tooth4.func_78787_b(256, 64);
      this.jaw4tooth4.field_78809_i = true;
      this.setRotation(this.jaw4tooth4, 0.4089656F, 0.0F, 0.0F);
      this.jaw4tooth5 = new ModelRenderer(this, 95, 0);
      this.jaw4tooth5.func_78789_a(-1.5F, -1.0F, -4.5F, 1, 1, 1);
      this.jaw4tooth5.func_78793_a(0.0F, 12.0F, -8.0F);
      this.jaw4tooth5.func_78787_b(256, 64);
      this.jaw4tooth5.field_78809_i = true;
      this.setRotation(this.jaw4tooth5, 0.4089656F, 0.0F, 0.0F);
      this.jaw4tooth6 = new ModelRenderer(this, 95, 0);
      this.jaw4tooth6.func_78789_a(0.5F, -1.0F, -4.5F, 1, 1, 1);
      this.jaw4tooth6.func_78793_a(0.0F, 12.0F, -8.0F);
      this.jaw4tooth6.func_78787_b(256, 64);
      this.jaw4tooth6.field_78809_i = true;
      this.setRotation(this.jaw4tooth6, 0.4089656F, 0.0F, 0.0F);
      this.tonguepart1 = new ModelRenderer(this, 24, 34);
      this.tonguepart1.func_78789_a(-0.5F, -0.5F, -5.0F, 1, 1, 5);
      this.tonguepart1.func_78793_a(1.6F, 9.3F, -15.0F);
      this.tonguepart1.func_78787_b(256, 64);
      this.tonguepart1.field_78809_i = true;
      this.setRotation(this.tonguepart1, 1.041001F, 1.264073F, -1.07818F);
      this.tonguepart2 = new ModelRenderer(this, 0, 46);
      this.tonguepart2.func_78789_a(-0.5F, -0.5F, -5.0F, 1, 1, 5);
      this.tonguepart2.func_78793_a(0.0F, 10.0F, -11.0F);
      this.tonguepart2.func_78787_b(256, 64);
      this.tonguepart2.field_78809_i = true;
      this.setRotation(this.tonguepart2, -0.1858931F, -0.2230717F, 0.669215F);
      this.tonguepart3 = new ModelRenderer(this, 24, 27);
      this.tonguepart3.func_78789_a(-0.5F, -0.5F, -5.0F, 1, 1, 5);
      this.tonguepart3.func_78793_a(0.2F, 11.3F, -19.0F);
      this.tonguepart3.func_78787_b(256, 64);
      this.tonguepart3.field_78809_i = true;
      this.setRotation(this.tonguepart3, -0.2602503F, 0.3717861F, -1.07818F);
      this.wing_1 = new ModelRenderer(this, 108, 42);
      this.wing_1.func_78789_a(-4.0F, 0.0F, 0.0F, 8, 0, 22);
      this.wing_1.func_78793_a(-2.0F, 6.0F, -5.0F);
      this.wing_1.func_78787_b(256, 64);
      this.wing_1.field_78809_i = true;
      this.setRotation(this.wing_1, 0.5948578F, -0.9294653F, 0.0F);
      this.wing_2 = new ModelRenderer(this, 141, 42);
      this.wing_2.func_78789_a(-4.0F, 0.0F, 0.0F, 8, 0, 22);
      this.wing_2.func_78793_a(2.0F, 6.0F, -5.0F);
      this.wing_2.func_78787_b(256, 64);
      this.wing_2.field_78809_i = true;
      this.setRotation(this.wing_2, 0.5948606F, 0.9294576F, 0.0F);
      this.wing_3 = new ModelRenderer(this, 64, 27);
      this.wing_3.func_78789_a(-2.0F, 0.0F, 0.0F, 4, 0, 18);
      this.wing_3.func_78793_a(-2.0F, 6.0F, -1.0F);
      this.wing_3.func_78787_b(256, 64);
      this.wing_3.field_78809_i = true;
      this.setRotation(this.wing_3, 0.3346075F, -0.4089647F, 0.0F);
      this.wing_4 = new ModelRenderer(this, 153, 17);
      this.wing_4.func_78789_a(-2.0F, 0.0F, 0.0F, 4, 0, 18);
      this.wing_4.func_78793_a(2.0F, 6.0F, -1.0F);
      this.wing_4.func_78787_b(256, 64);
      this.wing_4.field_78809_i = true;
      this.setRotation(this.wing_4, 0.3346075F, 0.4089656F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      LurkingTerror e = (LurkingTerror)entity;
      float newangle = 0.0F;
      float legspeed = 0.7F;
      float mouthspeed = 0.9F;
      RenderInfo r = null;
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      r = e.getRenderInfo();
      newangle = f2 * legspeed * this.wingspeed % ((float)Math.PI * 2F);
      newangle = Math.abs(newangle);
      if (newangle < r.rf1) {
         r.ri1 = 0;
         if (e.field_70170_p.field_73012_v.nextInt(3) == 1) {
            r.ri1 |= 1;
         }

         if (e.field_70170_p.field_73012_v.nextInt(3) == 1) {
            r.ri1 |= 2;
         }

         if (e.field_70170_p.field_73012_v.nextInt(4) == 1) {
            r.ri1 |= 4;
         }

         if (e.field_70170_p.field_73012_v.nextInt(4) == 1) {
            r.ri1 |= 8;
         }

         if (e.field_70170_p.field_73012_v.nextInt(6) == 1) {
            r.ri1 |= 16;
         }

         if (e.field_70170_p.field_73012_v.nextInt(6) == 1) {
            r.ri1 |= 32;
         }
      }

      r.rf1 = newangle;
      newangle = f2 * mouthspeed * this.wingspeed % ((float)Math.PI * 2F);
      newangle = Math.abs(newangle);
      if (newangle < r.rf2) {
         r.ri2 = 0;
         if (e.field_70170_p.field_73012_v.nextInt(20) == 1) {
            r.ri2 |= 1;
         }

         if (e.getAttacking() != 0) {
            r.ri2 = 1;
         }
      }

      r.rf2 = newangle;
      newangle = 0.0F;
      if ((r.ri1 & 1) != 0) {
         newangle = MathHelper.func_76126_a(f2 * legspeed * this.wingspeed) * (float)Math.PI * 0.25F;
      }

      this.leg2.field_78808_h = this.leg2part2.field_78808_h = 0.191F + newangle;
      this.leg2part3.field_78808_h = 0.675F + newangle;
      newangle = 0.0F;
      if ((r.ri1 & 2) != 0) {
         newangle = MathHelper.func_76126_a(f2 * legspeed * this.wingspeed) * (float)Math.PI * 0.25F;
      }

      this.leg1.field_78808_h = this.leg1part2.field_78808_h = -0.191F + newangle;
      this.leg1part3.field_78808_h = -0.675F + newangle;
      newangle = 0.0F;
      if ((r.ri1 & 4) != 0) {
         newangle = MathHelper.func_76126_a(f2 * legspeed * this.wingspeed) * (float)Math.PI * 0.15F;
      }

      this.leg4.field_78808_h = this.leg4part2.field_78808_h = 0.191F + newangle;
      this.leg4part3.field_78808_h = 0.675F + newangle;
      newangle = 0.0F;
      if ((r.ri1 & 8) != 0) {
         newangle = MathHelper.func_76126_a(f2 * legspeed * this.wingspeed) * (float)Math.PI * 0.15F;
      }

      this.leg3.field_78808_h = this.leg3part2.field_78808_h = -0.191F + newangle;
      this.leg3part3.field_78808_h = -0.675F + newangle;
      newangle = 0.0F;
      if ((r.ri1 & 16) != 0) {
         newangle = MathHelper.func_76126_a(f2 * legspeed * this.wingspeed) * (float)Math.PI * 0.1F;
      }

      this.leg6.field_78808_h = this.leg6part2.field_78808_h = -0.34F + newangle;
      newangle = 0.0F;
      if ((r.ri1 & 32) != 0) {
         newangle = MathHelper.func_76126_a(f2 * legspeed * this.wingspeed) * (float)Math.PI * 0.1F;
      }

      this.leg5.field_78808_h = this.leg5part2.field_78808_h = 0.34F + newangle;
      newangle = 0.0F;
      if ((r.ri2 & 1) != 0) {
         newangle = MathHelper.func_76126_a(f2 * mouthspeed * this.wingspeed) * (float)Math.PI * 0.35F;
         newangle = Math.abs(newangle);
      }

      this.jaw1.field_78796_g = newangle;
      this.jaw1part2.field_78796_g = newangle;
      this.jaw1tooth1.field_78796_g = this.jaw1tooth3.field_78796_g = this.jaw1tooth5.field_78796_g = newangle;
      this.jaw1tooth2.field_78796_g = this.jaw1tooth4.field_78796_g = this.jaw1tooth6.field_78796_g = newangle;
      this.jaw2.field_78796_g = -newangle;
      this.jaw2part2.field_78796_g = -newangle;
      this.jaw2tooth1.field_78796_g = this.jaw2tooth3.field_78796_g = this.jaw2tooth5.field_78796_g = -newangle;
      this.jaw2tooth2.field_78796_g = this.jaw2tooth4.field_78796_g = this.jaw2tooth6.field_78796_g = -newangle;
      this.jaw3.field_78795_f = -newangle;
      this.jaw3part2.field_78795_f = -newangle;
      this.jaw3tooth1.field_78795_f = this.jaw3tooth3.field_78795_f = this.jaw3tooth5.field_78795_f = -newangle;
      this.jaw3tooth2.field_78795_f = this.jaw3tooth4.field_78795_f = this.jaw3tooth6.field_78795_f = -newangle;
      this.jaw4.field_78795_f = newangle;
      this.jaw4part2.field_78795_f = newangle;
      this.jaw4tooth1.field_78795_f = this.jaw4tooth3.field_78795_f = this.jaw4tooth5.field_78795_f = newangle;
      this.jaw4tooth2.field_78795_f = this.jaw4tooth4.field_78795_f = this.jaw4tooth6.field_78795_f = newangle;
      this.tonguepart1.field_78795_f = this.tonguepart2.field_78795_f = this.tonguepart3.field_78795_f = 0.0F;
      this.tonguepart1.field_78796_g = this.tonguepart2.field_78796_g = this.tonguepart3.field_78796_g = 0.0F;
      this.tonguepart1.field_78808_h = this.tonguepart2.field_78808_h = this.tonguepart3.field_78808_h = 0.0F;
      this.tonguepart1.field_78800_c = this.tonguepart3.field_78800_c = this.tonguepart2.field_78800_c;
      this.tonguepart1.field_78797_d = this.tonguepart3.field_78797_d = this.tonguepart2.field_78797_d;
      this.tonguepart1.field_78798_e = this.tonguepart2.field_78798_e - newangle * 5.0F;
      this.tonguepart3.field_78798_e = this.tonguepart2.field_78798_e - newangle * 10.0F;
      newangle = MathHelper.func_76126_a(f2 * 0.1F * this.wingspeed) * (float)Math.PI * 0.06F;
      this.thorax.field_78795_f = newangle;
      this.abdomen.field_78797_d = (float)((double)this.thorax.field_78797_d - Math.sin((double)newangle) * (double)14.0F);
      newangle = MathHelper.func_76134_b(f2 * 1.4F * this.wingspeed) * (float)Math.PI * 0.2F;
      this.wing_1.field_78795_f = 0.455F + newangle;
      this.wing_2.field_78795_f = 0.455F + newangle;
      this.wing_3.field_78795_f = 0.455F - newangle;
      this.wing_4.field_78795_f = 0.455F - newangle;
      e.setRenderInfo(r);
      this.body.func_78785_a(f5);
      this.leg1.func_78785_a(f5);
      this.leg1part2.func_78785_a(f5);
      this.leg1part3.func_78785_a(f5);
      this.leg2.func_78785_a(f5);
      this.leg2part2.func_78785_a(f5);
      this.leg2part3.func_78785_a(f5);
      this.leg3.func_78785_a(f5);
      this.leg3part2.func_78785_a(f5);
      this.leg3part3.func_78785_a(f5);
      this.leg4.func_78785_a(f5);
      this.leg4part2.func_78785_a(f5);
      this.leg4part3.func_78785_a(f5);
      this.leg5.func_78785_a(f5);
      this.leg5part2.func_78785_a(f5);
      this.leg6.func_78785_a(f5);
      this.leg6part2.func_78785_a(f5);
      this.thorax.func_78785_a(f5);
      this.abdomen.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.jaw1.func_78785_a(f5);
      this.jaw1part2.func_78785_a(f5);
      this.jaw1tooth1.func_78785_a(f5);
      this.jaw1tooth2.func_78785_a(f5);
      this.jaw1tooth3.func_78785_a(f5);
      this.jaw1tooth4.func_78785_a(f5);
      this.jaw1tooth5.func_78785_a(f5);
      this.jaw1tooth6.func_78785_a(f5);
      this.jaw2.func_78785_a(f5);
      this.jaw2part2.func_78785_a(f5);
      this.jaw2tooth1.func_78785_a(f5);
      this.jaw2tooth2.func_78785_a(f5);
      this.jaw2tooth3.func_78785_a(f5);
      this.jaw2tooth4.func_78785_a(f5);
      this.jaw2tooth5.func_78785_a(f5);
      this.jaw2tooth6.func_78785_a(f5);
      this.jaw3.func_78785_a(f5);
      this.jaw3part2.func_78785_a(f5);
      this.jaw3tooth1.func_78785_a(f5);
      this.jaw3tooth2.func_78785_a(f5);
      this.jaw3tooth3.func_78785_a(f5);
      this.jaw3tooth4.func_78785_a(f5);
      this.jaw3tooth5.func_78785_a(f5);
      this.jaw3tooth6.func_78785_a(f5);
      this.jaw4.func_78785_a(f5);
      this.jaw4part2.func_78785_a(f5);
      this.jaw4tooth1.func_78785_a(f5);
      this.jaw4tooth2.func_78785_a(f5);
      this.jaw4tooth3.func_78785_a(f5);
      this.jaw4tooth4.func_78785_a(f5);
      this.jaw4tooth5.func_78785_a(f5);
      this.jaw4tooth6.func_78785_a(f5);
      this.tonguepart1.func_78785_a(f5);
      this.tonguepart2.func_78785_a(f5);
      this.tonguepart3.func_78785_a(f5);
      this.wing_1.func_78785_a(f5);
      this.wing_2.func_78785_a(f5);
      this.wing_3.func_78785_a(f5);
      this.wing_4.func_78785_a(f5);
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
