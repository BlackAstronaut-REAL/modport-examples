package xol.lostinfinity.mob.render.misc;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.misc.EntityEidolonMist;

public class RenderEidolonMist extends Render<EntityEidolonMist> {
   public RenderEidolonMist(RenderManager renderManager) {
      super(renderManager);
   }

   protected ResourceLocation getEntityTexture(EntityEidolonMist entity) {
      return null;
   }
}
