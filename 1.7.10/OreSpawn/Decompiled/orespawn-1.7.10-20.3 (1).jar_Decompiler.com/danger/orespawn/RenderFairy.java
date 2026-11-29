package danger.orespawn;

import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderFairy extends RenderLiving {
   protected ModelFairy model;
   private float scale = 1.0F;

   public RenderFairy(ModelFairy par1ModelBase, float par2, float par3) {
      super(par1ModelBase, par2 * par3);
      this.model = (ModelFairy)this.field_77045_g;
      this.scale = par3;
   }

   public void renderFairy(Fairy par1EntityFairy, double par2, double par4, double par6, float par8, float par9) {
      super.func_76986_a(par1EntityFairy, par2, par4, par6, par8, par9);
   }

   public void func_76986_a(EntityLiving par1EntityLiving, double par2, double par4, double par6, float par8, float par9) {
      this.renderFairy((Fairy)par1EntityLiving, par2, par4, par6, par8, par9);
   }

   public void func_76986_a(Entity par1Entity, double par2, double par4, double par6, float par8, float par9) {
      this.renderFairy((Fairy)par1Entity, par2, par4, par6, par8, par9);
   }

   protected void preRenderScale(Fairy par1Entity, float par2) {
      GL11.glScalef(this.scale, this.scale, this.scale);
   }

   protected void func_77041_b(EntityLivingBase par1EntityLiving, float par2) {
      this.preRenderScale((Fairy)par1EntityLiving, par2);
   }

   protected ResourceLocation func_110775_a(Entity entity) {
      Fairy a = (Fairy)entity;
      return a.getTexture(a);
   }
}
