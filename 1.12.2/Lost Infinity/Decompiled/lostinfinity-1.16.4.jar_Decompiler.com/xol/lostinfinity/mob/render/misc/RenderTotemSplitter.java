package xol.lostinfinity.mob.render.misc;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.misc.EntityTotemSplitter;
import xol.lostinfinity.mob.model.ModelTotem;

public class RenderTotemSplitter extends RenderLiving<EntityTotemSplitter> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/totem/totem_splitter.png");
   public static final ResourceLocation TEXTURE_NICRONIUM_RING = new ResourceLocation("lostinfinity:textures/particles/nicronium_ring.png");

   public RenderTotemSplitter(RenderManager manager) {
      super(manager, new ModelTotem(), 0.5F);
   }

   public void doRender(EntityTotemSplitter entity, double x, double y, double z, float entityYaw, float partialTicks) {
      super.func_76986_a(entity, x, y, z, entityYaw, partialTicks);
      double targetHeight = (double)1.0F;
      this.func_110776_a(TEXTURE_NICRONIUM_RING);
      Tessellator tessellator = Tessellator.func_178181_a();
      BufferBuilder bufferbuilder = tessellator.func_178180_c();
      GlStateManager.func_179129_p();
      GlStateManager.func_179141_d();
      float growth = 0.5F;
      GlStateManager.func_179147_l();
      GlStateManager.func_179092_a(516, 0.2F);
      float a = 1.0F;
      growth = 0.1F + (float)(entity.field_70173_aa % 40) * 0.3F;
      a = 1.0F - (float)(entity.field_70173_aa % 40) * 0.022224F;
      if (a <= 0.0F) {
         a = 0.0F;
      }

      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, a);
      bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
      double xPos = x + (double)0.0F;
      double yPos = y + (double)0.5F;
      double zPos = z + (double)0.0F;
      bufferbuilder.func_181662_b((double)(-0.5F * growth) + xPos, targetHeight + yPos, (double)(0.5F * growth) + zPos).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
      bufferbuilder.func_181662_b((double)(-0.5F * growth) + xPos, targetHeight + yPos, (double)(-0.5F * growth) + zPos).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
      bufferbuilder.func_181662_b((double)(0.5F * growth) + xPos, targetHeight + yPos, (double)(-0.5F * growth) + zPos).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
      bufferbuilder.func_181662_b((double)(0.5F * growth) + xPos, targetHeight + yPos, (double)(0.5F * growth) + zPos).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
      tessellator.func_78381_a();
      GlStateManager.func_179089_o();
      GlStateManager.func_179084_k();
   }

   protected ResourceLocation getEntityTexture(EntityTotemSplitter entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityTotemSplitter entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
