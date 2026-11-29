package xol.lostinfinity.mob.render.deviant;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantEvoker;
import xol.lostinfinity.mob.model.deviant.ModelDeviantEvoker;

public class RenderDeviantEvoker extends RenderLiving<EntityDeviantEvoker> {
   private float scale = 2.0F;

   public RenderDeviantEvoker(RenderManager manager) {
      super(manager, new ModelDeviantEvoker(), 0.5F);
   }

   protected void preRenderCallback(EntityDeviantEvoker entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(this.scale, this.scale, this.scale);
   }

   protected ResourceLocation getEntityTexture(EntityDeviantEvoker entity) {
      return entity.getCurTexture();
   }

   public void doRender(EntityDeviantEvoker entity, double x, double y, double z, float entityYaw, float partialTicks) {
      this.field_77045_g = entity.getCurModel();
      super.func_76986_a(entity, x, y, z, entityYaw, partialTicks);
   }

   protected void applyRotations(EntityDeviantEvoker entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
