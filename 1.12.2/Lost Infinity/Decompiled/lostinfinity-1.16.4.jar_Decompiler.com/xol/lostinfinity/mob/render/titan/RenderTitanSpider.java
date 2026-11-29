package xol.lostinfinity.mob.render.titan;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.deviant.titan.EntityTitanSpider;
import xol.lostinfinity.mob.model.deviant.ModelDeviantSpider;

public class RenderTitanSpider extends RenderLiving<EntityTitanSpider> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/titan/deviantspider_titan.png");
   private float scale = 4.0F;

   public RenderTitanSpider(RenderManager manager) {
      super(manager, new ModelDeviantSpider(), 0.5F);
   }

   protected void preRenderCallback(EntityTitanSpider entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(this.scale, this.scale, this.scale);
   }

   protected ResourceLocation getEntityTexture(EntityTitanSpider entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityTitanSpider entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
