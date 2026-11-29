package xol.lostinfinity.mob.render.titan;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.deviant.titan.EntityTitanCreeper;
import xol.lostinfinity.mob.model.deviant.ModelDeviantCreeper;

public class RenderTitanCreeper extends RenderLiving<EntityTitanCreeper> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/titan/deviantcreeper_titan.png");
   private float scale = 4.0F;

   public RenderTitanCreeper(RenderManager manager) {
      super(manager, new ModelDeviantCreeper(), 0.5F);
   }

   protected void preRenderCallback(EntityTitanCreeper entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(this.scale, this.scale, this.scale);
   }

   protected ResourceLocation getEntityTexture(EntityTitanCreeper entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityTitanCreeper entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
