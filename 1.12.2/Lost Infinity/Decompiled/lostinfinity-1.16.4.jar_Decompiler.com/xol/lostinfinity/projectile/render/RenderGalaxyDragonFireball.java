package xol.lostinfinity.projectile.render;

import javax.annotation.Nullable;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.projectile.entity.EntityGalaxyDragonFireball;

public class RenderGalaxyDragonFireball extends Render<EntityGalaxyDragonFireball> {
   private static final ResourceLocation FLAME_0 = new ResourceLocation("lostinfinity:textures/projectiles/cosmic_flame_0.png");
   private static final ResourceLocation FLAME_1 = new ResourceLocation("lostinfinity:textures/projectiles/cosmic_flame_1.png");

   public RenderGalaxyDragonFireball(RenderManager renderManager) {
      super(renderManager);
   }

   public void func_76979_b(Entity entityIn, double x, double y, double z, float yaw, float partialTicks) {
      if (this.field_76990_c.field_78733_k != null) {
         this.renderEntityOnFire(entityIn, x, y, z, partialTicks);
      }

   }

   @Nullable
   protected ResourceLocation getEntityTexture(EntityGalaxyDragonFireball entity) {
      return null;
   }

   private void renderEntityOnFire(Entity entity, double x, double y, double z, float partialTicks) {
      GlStateManager.func_179140_f();
      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b((float)x, (float)y, (float)z);
      float flameSize = entity.field_70130_N * 1.4F;
      GlStateManager.func_179152_a(flameSize, flameSize, flameSize);
      Tessellator tessellator = Tessellator.func_178181_a();
      BufferBuilder bufferbuilder = tessellator.func_178180_c();
      float vertexX = 0.5F;
      float flameCount = entity.field_70131_O / flameSize;
      float yOffset = (float)(entity.field_70163_u - entity.func_174813_aQ().field_72338_b);
      GlStateManager.func_179114_b(-this.field_76990_c.field_78735_i, 0.0F, 1.0F, 0.0F);
      GlStateManager.func_179109_b(0.0F, 0.0F, -0.3F + (float)((int)flameCount) * 0.02F);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      float vertexZ = 0.0F;
      int i = 0;
      bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);

      while(flameCount > 0.0F) {
         this.func_110776_a(i % 2 == 0 ? FLAME_0 : FLAME_1);
         float minX = 0.0F;
         float minY = (float)(entity.field_70173_aa % 32) / 32.0F;
         float maxX = 1.0F;
         float maxY = minY + 0.03125F;
         if (i / 2 % 2 == 0) {
            float f10 = maxX;
            maxX = minX;
            minX = f10;
         }

         bufferbuilder.func_181662_b((double)(vertexX - 0.0F), (double)(0.0F - yOffset), (double)vertexZ).func_187315_a((double)maxX, (double)maxY).func_181675_d();
         bufferbuilder.func_181662_b((double)(-vertexX - 0.0F), (double)(0.0F - yOffset), (double)vertexZ).func_187315_a((double)minX, (double)maxY).func_181675_d();
         bufferbuilder.func_181662_b((double)(-vertexX - 0.0F), (double)(1.4F - yOffset), (double)vertexZ).func_187315_a((double)minX, (double)minY).func_181675_d();
         bufferbuilder.func_181662_b((double)(vertexX - 0.0F), (double)(1.4F - yOffset), (double)vertexZ).func_187315_a((double)maxX, (double)minY).func_181675_d();
         flameCount -= 0.45F;
         yOffset -= 0.45F;
         vertexX *= 0.9F;
         vertexZ += 0.03F;
         ++i;
      }

      tessellator.func_78381_a();
      GlStateManager.func_179121_F();
      GlStateManager.func_179145_e();
   }
}
