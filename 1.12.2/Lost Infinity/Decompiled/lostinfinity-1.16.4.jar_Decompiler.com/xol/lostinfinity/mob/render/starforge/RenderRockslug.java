package xol.lostinfinity.mob.render.starforge;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.starforge.EntityRockslug;
import xol.lostinfinity.mob.model.starforge.ModelRockslug;

public class RenderRockslug extends RenderLiving<EntityRockslug> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/starforge/rockslug.png");

   public RenderRockslug(RenderManager manager) {
      super(manager, new ModelRockslug(), 0.5F);
   }

   protected void preRenderCallback(EntityRockslug entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(2.0F, 2.0F, 2.0F);
   }

   protected ResourceLocation getEntityTexture(EntityRockslug entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityRockslug entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
