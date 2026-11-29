package xol.lostinfinity.mob.render.misc;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.misc.EntityMarkOfInfiniteDespair;

public class RenderMarkOfInfiniteDespair extends Render<EntityMarkOfInfiniteDespair> {
   public RenderMarkOfInfiniteDespair(RenderManager renderManager) {
      super(renderManager);
   }

   protected ResourceLocation getEntityTexture(EntityMarkOfInfiniteDespair entity) {
      return null;
   }
}
