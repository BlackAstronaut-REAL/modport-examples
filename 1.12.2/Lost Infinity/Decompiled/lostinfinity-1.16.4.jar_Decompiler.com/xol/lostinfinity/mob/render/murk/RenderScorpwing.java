package xol.lostinfinity.mob.render.murk;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.murk.EntityScorpwing;
import xol.lostinfinity.mob.model.murk.ModelScorpwing;

public class RenderScorpwing extends RenderLiving<EntityScorpwing> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/murk/scorpwing.png");

   public RenderScorpwing(RenderManager manager) {
      super(manager, new ModelScorpwing(), 0.5F);
   }

   protected void preRenderCallback(EntityScorpwing entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(3.0F, 3.0F, 3.0F);
   }

   protected ResourceLocation getEntityTexture(EntityScorpwing entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityScorpwing entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
