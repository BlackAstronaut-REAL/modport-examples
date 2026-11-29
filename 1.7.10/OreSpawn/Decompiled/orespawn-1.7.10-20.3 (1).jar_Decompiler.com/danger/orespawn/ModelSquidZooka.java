package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import org.lwjgl.opengl.GL11;

public class ModelSquidZooka extends ModelBase {
   ModelRenderer Barrel;
   ModelRenderer tail1;
   ModelRenderer tail2;
   ModelRenderer tail3;
   ModelRenderer tail4;
   ModelRenderer tail5;
   ModelRenderer tail6;
   ModelRenderer tail7;
   ModelRenderer sight3;
   ModelRenderer sight2;
   ModelRenderer sight1;
   ModelRenderer handle1;

   public ModelSquidZooka() {
      this.field_78090_t = 128;
      this.field_78089_u = 128;
      this.Barrel = new ModelRenderer(this, 29, 19);
      this.Barrel.func_78789_a(-1.0F, -1.0F, -19.0F, 2, 2, 34);
      this.Barrel.func_78793_a(0.0F, 0.0F, 0.0F);
      this.Barrel.func_78787_b(128, 128);
      this.Barrel.field_78809_i = true;
      this.setRotation(this.Barrel, 0.0F, 0.0F, 0.0F);
      this.tail1 = new ModelRenderer(this, 0, 53);
      this.tail1.func_78789_a(-1.5F, -1.5F, 15.0F, 3, 3, 1);
      this.tail1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.tail1.func_78787_b(128, 128);
      this.tail1.field_78809_i = true;
      this.setRotation(this.tail1, 0.0F, 0.0F, 0.0F);
      this.tail2 = new ModelRenderer(this, 0, 58);
      this.tail2.func_78789_a(-2.0F, -2.0F, 16.0F, 4, 4, 1);
      this.tail2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.tail2.func_78787_b(128, 128);
      this.tail2.field_78809_i = true;
      this.setRotation(this.tail2, 0.0F, 0.0F, 0.0F);
      this.tail3 = new ModelRenderer(this, 0, 64);
      this.tail3.func_78789_a(-2.5F, -2.5F, 17.0F, 5, 5, 1);
      this.tail3.func_78793_a(0.0F, 0.0F, 0.0F);
      this.tail3.func_78787_b(128, 128);
      this.tail3.field_78809_i = true;
      this.setRotation(this.tail3, 0.0F, 0.0F, 0.0F);
      this.tail4 = new ModelRenderer(this, 0, 71);
      this.tail4.func_78789_a(-3.0F, -3.0F, 18.0F, 6, 6, 6);
      this.tail4.func_78793_a(0.0F, 0.0F, 0.0F);
      this.tail4.func_78787_b(128, 128);
      this.tail4.field_78809_i = true;
      this.setRotation(this.tail4, 0.0F, 0.0F, 0.0F);
      this.tail5 = new ModelRenderer(this, 0, 84);
      this.tail5.func_78789_a(-2.5F, -2.5F, 24.0F, 5, 5, 1);
      this.tail5.func_78793_a(0.0F, 0.0F, 0.0F);
      this.tail5.func_78787_b(128, 128);
      this.tail5.field_78809_i = true;
      this.setRotation(this.tail5, 0.0F, 0.0F, 0.0F);
      this.tail6 = new ModelRenderer(this, 0, 91);
      this.tail6.func_78789_a(-2.0F, -2.0F, 25.0F, 4, 4, 1);
      this.tail6.func_78793_a(0.0F, 0.0F, 0.0F);
      this.tail6.func_78787_b(128, 128);
      this.tail6.field_78809_i = true;
      this.setRotation(this.tail6, 0.0F, 0.0F, 0.0F);
      this.tail7 = new ModelRenderer(this, 0, 97);
      this.tail7.func_78789_a(-1.5F, -1.5F, 26.0F, 3, 3, 1);
      this.tail7.func_78793_a(0.0F, 0.0F, 0.0F);
      this.tail7.func_78787_b(128, 128);
      this.tail7.field_78809_i = true;
      this.setRotation(this.tail7, 0.0F, 0.0F, 0.0F);
      this.sight3 = new ModelRenderer(this, 25, 0);
      this.sight3.func_78789_a(1.0F, -2.0F, -10.0F, 1, 1, 2);
      this.sight3.func_78793_a(0.0F, 0.0F, 0.0F);
      this.sight3.func_78787_b(128, 128);
      this.sight3.field_78809_i = true;
      this.setRotation(this.sight3, 0.0F, 0.0F, 0.0F);
      this.sight2 = new ModelRenderer(this, 32, 0);
      this.sight2.func_78789_a(0.5F, -4.0F, -12.0F, 2, 2, 6);
      this.sight2.func_78793_a(0.0F, 0.0F, 0.0F);
      this.sight2.func_78787_b(128, 128);
      this.sight2.field_78809_i = true;
      this.setRotation(this.sight2, 0.0F, 0.0F, 0.0F);
      this.sight1 = new ModelRenderer(this, 18, 0);
      this.sight1.func_78789_a(1.0F, -1.0F, -10.0F, 1, 1, 2);
      this.sight1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.sight1.func_78787_b(128, 128);
      this.sight1.field_78809_i = true;
      this.setRotation(this.sight1, 0.0F, 0.0F, 0.0F);
      this.handle1 = new ModelRenderer(this, 0, 0);
      this.handle1.func_78789_a(0.0F, 1.0F, 0.0F, 1, 7, 1);
      this.handle1.func_78793_a(0.0F, 0.0F, 0.0F);
      this.handle1.func_78787_b(128, 128);
      this.handle1.field_78809_i = true;
      this.setRotation(this.handle1, 0.0F, 0.0F, 0.0F);
   }

   public void render() {
      float f5 = 1.0F;
      GL11.glPushMatrix();
      GL11.glRotatef(180.0F, 0.0F, 0.0F, 1.0F);
      this.Barrel.func_78785_a(f5);
      this.tail1.func_78785_a(f5);
      this.tail2.func_78785_a(f5);
      this.tail3.func_78785_a(f5);
      this.tail4.func_78785_a(f5);
      this.tail5.func_78785_a(f5);
      this.tail6.func_78785_a(f5);
      this.tail7.func_78785_a(f5);
      this.sight3.func_78785_a(f5);
      this.sight2.func_78785_a(f5);
      this.sight1.func_78785_a(f5);
      this.handle1.func_78785_a(f5);
      GL11.glPopMatrix();
   }

   private void setRotation(ModelRenderer model, float x, float y, float z) {
      model.field_78795_f = x;
      model.field_78796_g = y;
      model.field_78808_h = z;
   }
}
