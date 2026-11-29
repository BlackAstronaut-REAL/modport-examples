package xol.lostinfinity.mob.render.misc;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.misc.EntityGhostCopy;
import xol.lostinfinity.mob.model.ModelGhostCopy;

public class RenderGhostCopy extends RenderLiving<EntityGhostCopy> {
   public RenderGhostCopy(RenderManager manager) {
      super(manager, new ModelGhostCopy(), 0.5F);
   }

   protected void preRenderCallback(EntityGhostCopy ghost, float partialTickTime) {
      float scale = ghost.getGhostScale();
      GlStateManager.func_179152_a(scale, scale, scale);
   }

   protected ResourceLocation getEntityTexture(EntityGhostCopy entity) {
      return entity.getSkinForMyCopy();
   }
}
