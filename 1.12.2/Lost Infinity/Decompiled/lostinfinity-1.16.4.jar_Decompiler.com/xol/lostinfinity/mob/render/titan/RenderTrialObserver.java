package xol.lostinfinity.mob.render.titan;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.deviant.titan.EntityTrialObserver;
import xol.lostinfinity.mob.model.ModelTrialObserver;

public class RenderTrialObserver extends RenderLiving<EntityTrialObserver> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/trialobserver.png");
   private float scale = 6.0F;

   public RenderTrialObserver(RenderManager manager) {
      super(manager, new ModelTrialObserver(), 0.5F);
   }

   protected void preRenderCallback(EntityTrialObserver entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(this.scale, this.scale, this.scale);
   }

   protected ResourceLocation getEntityTexture(EntityTrialObserver entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityTrialObserver entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
