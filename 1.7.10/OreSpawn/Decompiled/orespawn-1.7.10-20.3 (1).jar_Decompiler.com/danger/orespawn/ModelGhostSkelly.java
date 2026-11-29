package danger.orespawn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

public class ModelGhostSkelly extends ModelBase {
   ModelRenderer body;
   ModelRenderer shirt;
   ModelRenderer head;
   ModelRenderer stem;
   ModelRenderer rarm;
   ModelRenderer larm;
   ModelRenderer rsleeve;
   ModelRenderer lsleeve;
   ModelRenderer lchains;
   ModelRenderer rchains;

   public ModelGhostSkelly() {
      this.field_78090_t = 128;
      this.field_78089_u = 64;
      this.body = new ModelRenderer(this, 0, 0);
      this.body.func_78789_a(0.0F, 0.0F, 0.0F, 1, 21, 1);
      this.body.func_78793_a(0.0F, -1.0F, 0.0F);
      this.body.func_78787_b(128, 64);
      this.body.field_78809_i = true;
      this.setRotation(this.body, 0.0F, 0.0F, 0.0F);
      this.shirt = new ModelRenderer(this, 42, 43);
      this.shirt.func_78789_a(-2.0F, 0.0F, -2.0F, 5, 12, 5);
      this.shirt.func_78793_a(0.0F, 0.0F, 0.0F);
      this.shirt.func_78787_b(128, 64);
      this.shirt.field_78809_i = true;
      this.setRotation(this.shirt, 0.0F, 0.0F, 0.0F);
      this.head = new ModelRenderer(this, 40, 29);
      this.head.func_78789_a(-3.0F, 0.0F, -3.0F, 7, 5, 7);
      this.head.func_78793_a(0.0F, -6.0F, 0.0F);
      this.head.func_78787_b(128, 64);
      this.head.field_78809_i = true;
      this.setRotation(this.head, 0.0F, 0.0F, 0.0F);
      this.stem = new ModelRenderer(this, 49, 23);
      this.stem.func_78789_a(0.0F, 0.0F, 0.0F, 1, 2, 1);
      this.stem.func_78793_a(0.0F, -8.0F, 0.0F);
      this.stem.func_78787_b(128, 64);
      this.stem.field_78809_i = true;
      this.setRotation(this.stem, 0.1745329F, 0.0F, 0.1745329F);
      this.rarm = new ModelRenderer(this, 26, 0);
      this.rarm.func_78789_a(-14.0F, 0.0F, 0.0F, 15, 1, 1);
      this.rarm.func_78793_a(0.0F, 0.0F, 0.0F);
      this.rarm.func_78787_b(128, 64);
      this.rarm.field_78809_i = true;
      this.setRotation(this.rarm, 0.0F, 0.0F, 0.0F);
      this.larm = new ModelRenderer(this, 63, 0);
      this.larm.func_78789_a(0.0F, 0.0F, 0.0F, 15, 1, 1);
      this.larm.func_78793_a(0.0F, 0.0F, 0.0F);
      this.larm.func_78787_b(128, 64);
      this.larm.field_78809_i = true;
      this.setRotation(this.larm, 0.0F, 0.0F, 0.0F);
      this.rsleeve = new ModelRenderer(this, 31, 7);
      this.rsleeve.func_78789_a(-11.0F, 0.0F, -1.0F, 9, 8, 3);
      this.rsleeve.func_78793_a(0.0F, 0.0F, 0.0F);
      this.rsleeve.func_78787_b(128, 64);
      this.rsleeve.field_78809_i = true;
      this.setRotation(this.rsleeve, 0.0F, 0.0F, 0.0F);
      this.lsleeve = new ModelRenderer(this, 71, 7);
      this.lsleeve.func_78789_a(3.0F, 0.0F, -1.0F, 9, 8, 3);
      this.lsleeve.func_78793_a(0.0F, 0.0F, 0.0F);
      this.lsleeve.func_78787_b(128, 64);
      this.lsleeve.field_78809_i = true;
      this.setRotation(this.lsleeve, 0.0F, 0.0F, 0.0F);
      this.lchains = new ModelRenderer(this, 98, 0);
      this.lchains.func_78789_a(11.0F, -1.0F, 0.0F, 3, 16, 1);
      this.lchains.func_78793_a(0.0F, 0.0F, 0.0F);
      this.lchains.func_78787_b(128, 64);
      this.lchains.field_78809_i = true;
      this.setRotation(this.lchains, 0.0F, 0.0F, 0.0F);
      this.rchains = new ModelRenderer(this, 12, 0);
      this.rchains.func_78789_a(-13.0F, -1.0F, 0.0F, 3, 10, 1);
      this.rchains.func_78793_a(0.0F, 0.0F, 0.0F);
      this.rchains.func_78787_b(128, 64);
      this.rchains.field_78809_i = true;
      this.setRotation(this.rchains, 0.0F, 0.0F, 0.0F);
   }

   public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
      GhostSkelly e = (GhostSkelly)entity;
      RenderInfo r = null;
      float newangle = 0.0F;
      float newrf1 = 0.0F;
      super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
      this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
      r = e.getRenderInfo();
      this.larm.field_78808_h = this.lsleeve.field_78808_h = this.lchains.field_78808_h = MathHelper.func_76134_b(f2 * 0.2F) * (float)Math.PI * 0.05F;
      this.rarm.field_78808_h = this.rsleeve.field_78808_h = this.rchains.field_78808_h = MathHelper.func_76134_b(f2 * 0.22F) * (float)Math.PI * 0.05F;
      this.larm.field_78796_g = this.lsleeve.field_78796_g = this.lchains.field_78796_g = MathHelper.func_76134_b(f2 * 0.24F) * (float)Math.PI * 0.05F;
      this.rarm.field_78796_g = this.rsleeve.field_78796_g = this.rchains.field_78796_g = MathHelper.func_76134_b(f2 * 0.26F) * (float)Math.PI * 0.05F;
      newangle = MathHelper.func_76134_b(f2 * 0.05F) * (float)Math.PI * 2.0F;
      newrf1 = f2 * 0.05F % ((float)Math.PI * 2F);
      newrf1 = Math.abs(newrf1);
      if (newrf1 < r.rf2) {
         r.ri2 = 0;
         if (e.field_70170_p.field_73012_v.nextInt(3) == 1) {
            r.ri2 |= 1;
         }
      }

      r.rf2 = newrf1;
      if ((r.ri2 & 1) == 0) {
         newangle = 0.0F;
      }

      this.head.field_78796_g = newangle;
      e.setRenderInfo(r);
      GL11.glPushMatrix();
      GL11.glEnable(2977);
      GL11.glEnable(3042);
      GL11.glBlendFunc(770, 771);
      GL11.glColor4f(0.75F, 0.75F, 0.75F, 0.25F);
      this.body.func_78785_a(f5);
      this.shirt.func_78785_a(f5);
      this.head.func_78785_a(f5);
      this.stem.func_78785_a(f5);
      this.rarm.func_78785_a(f5);
      this.larm.func_78785_a(f5);
      this.rsleeve.func_78785_a(f5);
      this.lsleeve.func_78785_a(f5);
      this.lchains.func_78785_a(f5);
      this.rchains.func_78785_a(f5);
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
