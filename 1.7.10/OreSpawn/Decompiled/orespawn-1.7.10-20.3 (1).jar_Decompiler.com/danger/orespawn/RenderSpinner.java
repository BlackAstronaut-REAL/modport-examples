package danger.orespawn;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class RenderSpinner extends Render {
   public int spinItemIconIndex = 160;
   private static final ResourceLocation texture = new ResourceLocation("orespawn", "spinners.png");

   public void func_76986_a(Entity par1Entity, double par2, double par4, double par6, float par8, float par9) {
      this.func_110776_a(texture);
      GL11.glPushMatrix();
      GL11.glTranslatef((float)par2, (float)par4, (float)par6);
      GL11.glEnable(32826);
      GL11.glScalef(0.5F, 0.5F, 0.5F);
      Tessellator var10 = Tessellator.field_78398_a;
      this.func_77026_a(var10, this.spinItemIconIndex, par1Entity.field_70125_A);
      GL11.glDisable(32826);
      GL11.glPopMatrix();
   }

   private void func_77026_a(Tessellator par1Tessellator, int par2, float par3) {
      float var3 = (float)(par2 % 16 * 16 + 0) / 256.0F;
      float var4 = (float)(par2 % 16 * 16 + 16) / 256.0F;
      float var5 = (float)(par2 / 16 * 16 + 0) / 256.0F;
      float var6 = (float)(par2 / 16 * 16 + 16) / 256.0F;
      float var7 = 1.0F;
      float var8 = 0.5F;
      float var9 = 0.25F;
      GL11.glRotatef(180.0F - this.field_76990_c.field_78735_i, 0.0F, 1.0F, 0.0F);
      GL11.glRotatef(-this.field_76990_c.field_78732_j, 1.0F, 0.0F, 0.0F);
      GL11.glRotatef(par3, 0.0F, 0.0F, 1.0F);
      par1Tessellator.func_78382_b();
      par1Tessellator.func_78375_b(0.0F, 1.0F, 0.0F);
      par1Tessellator.func_78374_a((double)(0.0F - var8), (double)(0.0F - var9), (double)0.0F, (double)var3, (double)var6);
      par1Tessellator.func_78374_a((double)(var7 - var8), (double)(0.0F - var9), (double)0.0F, (double)var4, (double)var6);
      par1Tessellator.func_78374_a((double)(var7 - var8), (double)(var7 - var9), (double)0.0F, (double)var4, (double)var5);
      par1Tessellator.func_78374_a((double)(0.0F - var8), (double)(var7 - var9), (double)0.0F, (double)var3, (double)var5);
      par1Tessellator.func_78381_a();
   }

   protected ResourceLocation func_110775_a(Entity entity) {
      return texture;
   }
}
