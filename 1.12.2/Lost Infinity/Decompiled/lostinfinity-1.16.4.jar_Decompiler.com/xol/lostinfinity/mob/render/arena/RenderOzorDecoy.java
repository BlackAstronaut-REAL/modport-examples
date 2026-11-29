package xol.lostinfinity.mob.render.arena;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.boss.EntityOzorDecoy;
import xol.lostinfinity.mob.model.boss.ModelOzor;

public class RenderOzorDecoy extends RenderLiving<EntityOzorDecoy> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/ozor.png");

   public RenderOzorDecoy(RenderManager manager) {
      super(manager, new ModelOzor(), 0.5F);
   }

   protected void preRenderCallback(EntityOzorDecoy entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(5.0F, 5.0F, 5.0F);
   }

   protected ResourceLocation getEntityTexture(EntityOzorDecoy entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityOzorDecoy entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
