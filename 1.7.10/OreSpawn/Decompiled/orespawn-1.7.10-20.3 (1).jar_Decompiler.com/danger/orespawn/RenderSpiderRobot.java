package danger.orespawn;

import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderSpiderRobot extends RenderLiving {
   protected ModelSpiderRobot model;
   private float scale = 1.0F;
   private static final ResourceLocation texture = new ResourceLocation("orespawn", "SpiderRobottexture.png");

   public RenderSpiderRobot(ModelSpiderRobot par1ModelBase, float par2, float par3) {
      super(par1ModelBase, par2 * par3);
      this.model = (ModelSpiderRobot)this.field_77045_g;
      this.scale = par3;
   }

   public void renderSpiderRobot(SpiderRobot par1EntitySpiderRobot, double par2, double par4, double par6, float par8, float par9) {
      GL11.glPushMatrix();
      GL11.glTranslatef((float)par2, (float)par4, (float)par6);
      GL11.glRotatef(180.0F - par8, 0.0F, 1.0F, 0.0F);
      this.func_110776_a(texture);
      GL11.glScalef(-1.0F, -1.0F, 1.0F);
      this.model.func_78088_a(par1EntitySpiderRobot, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
      GL11.glPopMatrix();
   }

   public void func_76986_a(EntityLiving par1EntityLiving, double par2, double par4, double par6, float par8, float par9) {
      this.renderSpiderRobot((SpiderRobot)par1EntityLiving, par2, par4, par6, par8, par9);
   }

   public void func_76986_a(Entity par1Entity, double par2, double par4, double par6, float par8, float par9) {
      this.renderSpiderRobot((SpiderRobot)par1Entity, par2, par4, par6, par8, par9);
   }

   protected void preRenderScale(SpiderRobot par1Entity, float par2) {
      GL11.glScalef(this.scale, this.scale, this.scale);
   }

   protected void func_77041_b(EntityLivingBase par1EntityLiving, float par2) {
      this.preRenderScale((SpiderRobot)par1EntityLiving, par2);
   }

   protected ResourceLocation func_110775_a(Entity entity) {
      return texture;
   }
}
