package danger.orespawn;

import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderEasterBunny extends RenderLiving {
   protected ModelEasterBunny model;
   private float scale = 1.0F;
   private static final ResourceLocation texture = new ResourceLocation("orespawn", "EasterBunnytexture.png");

   public RenderEasterBunny(ModelEasterBunny par1ModelBase, float par2, float par3) {
      super(par1ModelBase, par2 * par3);
      this.model = (ModelEasterBunny)this.field_77045_g;
      this.scale = par3;
   }

   public void renderEasterBunny(EasterBunny par1EntityEasterBunny, double par2, double par4, double par6, float par8, float par9) {
      super.func_76986_a(par1EntityEasterBunny, par2, par4, par6, par8, par9);
   }

   public void func_76986_a(EntityLiving par1EntityLiving, double par2, double par4, double par6, float par8, float par9) {
      this.renderEasterBunny((EasterBunny)par1EntityLiving, par2, par4, par6, par8, par9);
   }

   public void func_76986_a(Entity par1Entity, double par2, double par4, double par6, float par8, float par9) {
      this.renderEasterBunny((EasterBunny)par1Entity, par2, par4, par6, par8, par9);
   }

   protected void preRenderScale(EasterBunny par1Entity, float par2) {
      if (par1Entity != null && par1Entity.func_70631_g_()) {
         GL11.glScalef(this.scale / 2.0F, this.scale / 2.0F, this.scale / 2.0F);
      } else {
         GL11.glScalef(this.scale, this.scale, this.scale);
      }
   }

   protected void func_77041_b(EntityLivingBase par1EntityLiving, float par2) {
      this.preRenderScale((EasterBunny)par1EntityLiving, par2);
   }

   protected ResourceLocation func_110775_a(Entity entity) {
      return texture;
   }
}
