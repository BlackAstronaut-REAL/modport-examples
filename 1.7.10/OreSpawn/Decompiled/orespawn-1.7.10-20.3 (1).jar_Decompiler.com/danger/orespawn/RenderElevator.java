package danger.orespawn;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class RenderElevator extends Render {
   protected ModelBase modelElevator;

   public RenderElevator() {
      this.field_76989_e = 0.25F;
      this.modelElevator = new ModelElevator();
   }

   public void renderElevator(Elevator par1EntityElevator, double par2, double par4, double par6, float par8, float par9) {
      GL11.glPushMatrix();
      GL11.glTranslatef((float)par2, (float)par4, (float)par6);
      GL11.glRotatef(180.0F - par8, 0.0F, 1.0F, 0.0F);
      float f2 = (float)par1EntityElevator.getTimeSinceHit() - par9;
      float f3 = par1EntityElevator.getDamageTaken() - par9;
      if (f3 < 0.0F) {
         f3 = 0.0F;
      }

      if (f2 > 0.0F) {
         GL11.glRotatef(MathHelper.func_76126_a(f2) * f2 * f3 / 10.0F * (float)par1EntityElevator.getForwardDirection(), 1.0F, 0.0F, 0.0F);
      }

      float f4 = 0.75F;
      GL11.glScalef(f4, f4, f4);
      GL11.glScalef(1.0F / f4, 1.0F / f4, 1.0F / f4);
      this.func_110776_a(par1EntityElevator.getTexture());
      GL11.glScalef(-1.0F, -1.0F, 1.0F);
      this.modelElevator.func_78088_a(par1EntityElevator, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
      GL11.glPopMatrix();
   }

   public void func_76986_a(Entity par1Entity, double par2, double par4, double par6, float par8, float par9) {
      this.renderElevator((Elevator)par1Entity, par2, par4, par6, par8, par9);
   }

   protected ResourceLocation func_110775_a(Entity entity) {
      Elevator a = (Elevator)entity;
      return a.getTexture();
   }
}
