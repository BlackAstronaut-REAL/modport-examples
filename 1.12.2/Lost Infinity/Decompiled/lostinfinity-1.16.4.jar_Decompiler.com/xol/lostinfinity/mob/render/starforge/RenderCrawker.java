package xol.lostinfinity.mob.render.starforge;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.starforge.EntityCrawker;
import xol.lostinfinity.mob.model.starforge.ModelCrawker;

public class RenderCrawker extends RenderLiving<EntityCrawker> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/starforge/crawker.png");

   public RenderCrawker(RenderManager manager) {
      super(manager, new ModelCrawker(), 0.5F);
   }

   protected void preRenderCallback(EntityCrawker entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(2.5F, 2.5F, 2.5F);
   }

   protected ResourceLocation getEntityTexture(EntityCrawker entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityCrawker entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
