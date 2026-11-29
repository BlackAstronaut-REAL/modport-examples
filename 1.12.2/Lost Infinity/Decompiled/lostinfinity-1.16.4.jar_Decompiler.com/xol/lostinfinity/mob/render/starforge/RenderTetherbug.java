package xol.lostinfinity.mob.render.starforge;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.starforge.EntityTetherbug;
import xol.lostinfinity.mob.model.starforge.ModelTetherbug;

public class RenderTetherbug extends RenderLiving<EntityTetherbug> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/starforge/tetherbug.png");

   public RenderTetherbug(RenderManager manager) {
      super(manager, new ModelTetherbug(), 0.5F);
   }

   protected void preRenderCallback(EntityTetherbug entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(1.5F, 1.5F, 1.5F);
   }

   protected ResourceLocation getEntityTexture(EntityTetherbug entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityTetherbug entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
