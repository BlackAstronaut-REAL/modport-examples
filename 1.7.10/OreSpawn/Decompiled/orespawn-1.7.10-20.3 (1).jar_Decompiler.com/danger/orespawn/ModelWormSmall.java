package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelWormSmall extends ModelBase {
   ModelRenderer head;
   ModelRenderer body;
   ModelRenderer tail;

   public ModelWormSmall() {
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.head = new ModelRenderer(this, 0, 0);
      this.head.func_78789_a(-0.5F, -5.0F, -0.5F, 1, 5, 1);
      this.head.func_78793_a(0.0F, 14.0F, 0.0F);
      this.head.func_78787_b(64, 32);
      this.head.field_78809_i = true;
      this.setRotation(this.head, 0.0F, 0.0F, 0.0F);
      this.body = new ModelRenderer(this, 6, 0);
      this.body.func_78789_a(-0.5F, -5.0F, -0.5F, 1, 5, 1);
      this.body.func_78793_a(0.0F, 19.0F, 0.0F);
      this.body.func_78787_b(64, 32);
      this.body.field_78809_i = true;
      this.setRotation(this.body, 0.0F, 0.0F, 0.0F);
      this.tail = new ModelRenderer(this, 12, 0);
      this.tail.func_78789_a(-0.5F, -5.0F, -0.5F, 1, 5, 1);
      this.tail.func_78793_a(0.0F, 24.0F, 0.0F);
      this.tail.func_78787_b(64, 32);
      this.tail.field_78809_i = true;
      this.setRotation(this.tail, 0.0F, 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      float newangle = MathHelper.func_76134_b(f2 * 0.55F) * (float)Math.PI * 0.15F;
      this.tail.field_78795_f = newangle;
      float d1 = (float)(Math.sin((double)newangle) * (double)5.0F);
      float d2 = (float)(Math.cos((double)newangle) * (double)5.0F);
      this.body.field_78798_e = this.tail.field_78798_e - d1;
      newangle = MathHelper.func_76134_b(f2 * 0.35F) * (float)Math.PI * 0.1F;
      this.tail.field_78808_h = newangle;
      float d3 = (float)(Math.cos((double)newangle) * (double)d2);
      float d4 = (float)(Math.sin((double)newangle) * (double)d2);
      this.body.field_78800_c = this.tail.field_78800_c + d4;
      this.body.field_78797_d = (float)((double)this.tail.field_78797_d - (double)5.0F + ((double)5.0F - (double)d3));
      newangle = MathHelper.func_76134_b(f2 * 0.45F) * (float)Math.PI * 0.15F;
      this.body.field_78795_f = newangle;
      d1 = (float)(Math.sin((double)newangle) * (double)5.0F);
      d2 = (float)(Math.cos((double)newangle) * (double)5.0F);
      this.head.field_78798_e = this.body.field_78798_e - d1;
      newangle = MathHelper.func_76134_b(f2 * 0.25F) * (float)Math.PI * 0.1F;
      this.body.field_78808_h = newangle;
      d3 = (float)(Math.cos((double)newangle) * (double)d2);
      d4 = (float)(Math.sin((double)newangle) * (double)d2);
      this.head.field_78800_c = this.body.field_78800_c + d4;
      this.head.field_78797_d = (float)((double)this.body.field_78797_d - (double)5.0F + ((double)5.0F - (double)d3));
      this.head.field_78795_f = 0.62F + MathHelper.func_76134_b(f2 * 0.65F) * (float)Math.PI * 0.15F;
      this.head.field_78808_h = MathHelper.func_76134_b(f2 * 0.3F) * (float)Math.PI * 0.05F;
      this.head.func_78785_a(f5);
      this.body.func_78785_a(f5);
      this.tail.func_78785_a(f5);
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
