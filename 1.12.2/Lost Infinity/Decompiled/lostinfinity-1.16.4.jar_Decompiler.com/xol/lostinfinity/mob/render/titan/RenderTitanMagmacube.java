package xol.lostinfinity.mob.render.titan;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import xol.lostinfinity.mob.entity.deviant.titan.EntityTitanMagmacube;
import xol.lostinfinity.mob.model.deviant.ModelDeviantMagmacube;

public class RenderTitanMagmacube extends RenderLiving<EntityTitanMagmacube> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/titan/deviantmagmacube_titan.png");

   public RenderTitanMagmacube(RenderManager manager) {
      super(manager, new ModelDeviantMagmacube(), 0.5F);
   }

   protected void preRenderCallback(EntityTitanMagmacube entitylivingbaseIn, float partialTickTime) {
      float scl = 5.5F + MathHelper.func_76126_a((float)entitylivingbaseIn.field_70173_aa * 0.1F);
      GlStateManager.func_179152_a(scl, scl, scl);
   }

   protected ResourceLocation getEntityTexture(EntityTitanMagmacube entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityTitanMagmacube entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
