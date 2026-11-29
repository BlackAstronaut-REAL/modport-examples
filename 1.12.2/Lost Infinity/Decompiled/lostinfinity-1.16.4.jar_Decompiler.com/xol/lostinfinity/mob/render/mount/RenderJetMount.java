package xol.lostinfinity.mob.render.mount;

import javax.annotation.Nullable;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.mount.EntityJetMount;
import xol.lostinfinity.mob.model.ModelRocketMount;

public class RenderJetMount extends RenderLiving<EntityJetMount> {
   private static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/rocket_mount.png");

   public RenderJetMount(RenderManager rendermanagerIn) {
      super(rendermanagerIn, new ModelRocketMount(), 1.5F);
   }

   protected void preRenderCallback(EntityJetMount entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(1.5F, 1.5F, 1.5F);
   }

   @Nullable
   protected ResourceLocation getEntityTexture(EntityJetMount entity) {
      return TEXTURES;
   }
}
