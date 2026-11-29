package xol.lostinfinity.mob.render.titan;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.deviant.titan.EntityTitanEnderman;
import xol.lostinfinity.mob.model.deviant.ModelDeviantEnderman;

public class RenderTitanEnderman extends RenderLiving<EntityTitanEnderman> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/titan/deviantenderman_titan.png");
   private float scale = 4.0F;

   public RenderTitanEnderman(RenderManager manager) {
      super(manager, new ModelDeviantEnderman(), 0.5F);
   }

   protected void preRenderCallback(EntityTitanEnderman entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(this.scale, this.scale, this.scale);
   }

   protected ResourceLocation getEntityTexture(EntityTitanEnderman entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityTitanEnderman entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
