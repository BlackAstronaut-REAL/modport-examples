package xol.lostinfinity.mob.render.misc;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.misc.EntityCourseRing;

public class RenderCourseRing extends Render<EntityCourseRing> {
   public RenderCourseRing(RenderManager renderManager) {
      super(renderManager);
   }

   protected ResourceLocation getEntityTexture(EntityCourseRing entity) {
      return null;
   }
}
