package xol.lostinfinity.mob.render.contest;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.contest.EntityContestHologram;
import xol.lostinfinity.mob.model.contest.ModelGrandmaster;

public class RenderContestHologram extends RenderLiving<EntityContestHologram> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/grandmaster.png");

   public RenderContestHologram(RenderManager manager) {
      super(manager, new ModelGrandmaster(), 1.0F);
   }

   protected void preRenderCallback(EntityContestHologram entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(3.0F, 3.0F, 3.0F);
   }

   protected void applyRotations(EntityContestHologram entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }

   protected ResourceLocation getEntityTexture(EntityContestHologram entity) {
      return TEXTURES;
   }
}
