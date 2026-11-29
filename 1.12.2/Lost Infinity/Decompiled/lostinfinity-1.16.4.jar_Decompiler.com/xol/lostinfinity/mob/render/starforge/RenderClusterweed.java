package xol.lostinfinity.mob.render.starforge;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.starforge.EntityClusterweed;
import xol.lostinfinity.mob.model.starforge.ModelClusterweed;

public class RenderClusterweed extends RenderLiving<EntityClusterweed> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/starforge/clusterweed.png");

   public RenderClusterweed(RenderManager manager) {
      super(manager, new ModelClusterweed(), 0.5F);
   }

   protected void preRenderCallback(EntityClusterweed entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(1.75F, 1.75F, 1.75F);
   }

   protected ResourceLocation getEntityTexture(EntityClusterweed entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityClusterweed entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
