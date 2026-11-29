package xol.lostinfinity.mob.render.starforge;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.starforge.EntityRibrex;
import xol.lostinfinity.mob.model.starforge.ModelRibrex;

public class RenderRibrex extends RenderLiving<EntityRibrex> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/starforge/ribrex.png");

   public RenderRibrex(RenderManager manager) {
      super(manager, new ModelRibrex(), 0.5F);
   }

   protected void preRenderCallback(EntityRibrex entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(2.0F, 2.0F, 2.0F);
   }

   protected ResourceLocation getEntityTexture(EntityRibrex entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityRibrex entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
