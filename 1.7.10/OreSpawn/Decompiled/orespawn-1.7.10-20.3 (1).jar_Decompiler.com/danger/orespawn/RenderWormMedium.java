package danger.orespawn;

import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderWormMedium extends RenderLiving {
   protected ModelWormMedium model;
   private float scale = 1.0F;
   private static final ResourceLocation texture = new ResourceLocation("orespawn", "WormMediumtexture.png");

   public RenderWormMedium(ModelWormMedium par1ModelBase, float par2, float par3) {
      super(par1ModelBase, par2 * par3);
      this.model = (ModelWormMedium)this.field_77045_g;
      this.scale = par3;
   }

   public void renderWormMedium(WormMedium par1WormMedium, double par2, double par4, double par6, float par8, float par9) {
      super.func_76986_a(par1WormMedium, par2, par4, par6, par8, par9);
   }

   public void func_76986_a(EntityLiving par1EntityLiving, double par2, double par4, double par6, float par8, float par9) {
      this.renderWormMedium((WormMedium)par1EntityLiving, par2, par4, par6, par8, par9);
   }

   public void func_76986_a(Entity par1Entity, double par2, double par4, double par6, float par8, float par9) {
      this.renderWormMedium((WormMedium)par1Entity, par2, par4, par6, par8, par9);
   }

   protected void preRenderScale(WormMedium par1Entity, float par2) {
      GL11.glScalef(this.scale, this.scale, this.scale);
   }

   protected void func_77041_b(EntityLivingBase par1EntityLiving, float par2) {
      this.preRenderScale((WormMedium)par1EntityLiving, par2);
   }

   protected ResourceLocation func_110775_a(Entity entity) {
      return texture;
   }
}
