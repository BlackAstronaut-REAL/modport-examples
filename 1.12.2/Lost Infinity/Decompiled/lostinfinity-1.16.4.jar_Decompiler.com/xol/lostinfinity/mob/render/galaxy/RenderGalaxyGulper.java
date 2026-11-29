package xol.lostinfinity.mob.render.galaxy;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.galaxy.EntityGalaxyGulper;
import xol.lostinfinity.mob.model.galaxy.ModelGalaxyGulper;

public class RenderGalaxyGulper extends RenderLiving<EntityGalaxyGulper> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/starforge/galaxygulper.png");

   public RenderGalaxyGulper(RenderManager manager) {
      super(manager, new ModelGalaxyGulper(), 0.5F);
   }

   protected void preRenderCallback(EntityGalaxyGulper entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(2.0F, 2.0F, 2.0F);
   }

   protected ResourceLocation getEntityTexture(EntityGalaxyGulper entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityGalaxyGulper entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
