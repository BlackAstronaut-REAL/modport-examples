package xol.lostinfinity.mob.render.titan;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.deviant.titan.EntityTitanSkeleton;
import xol.lostinfinity.mob.model.deviant.ModelDeviantSkeleton;

public class RenderTitanSkeleton extends RenderLiving<EntityTitanSkeleton> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/titan/deviantskeleton_titan.png");
   private float scale = 4.0F;

   public RenderTitanSkeleton(RenderManager manager) {
      super(manager, new ModelDeviantSkeleton(), 0.5F);
   }

   protected void preRenderCallback(EntityTitanSkeleton entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(this.scale, this.scale, this.scale);
   }

   protected ResourceLocation getEntityTexture(EntityTitanSkeleton entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityTitanSkeleton entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
