package xol.lostinfinity.mob.render.misc;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.misc.EntityTentacleTrap;
import xol.lostinfinity.mob.model.ModelTentacleTrap;

public class RenderTentacleTrap extends RenderLiving<EntityTentacleTrap> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/tentacle_trap.png");

   public RenderTentacleTrap(RenderManager manager) {
      super(manager, new ModelTentacleTrap(), 0.5F);
   }

   protected void preRenderCallback(EntityTentacleTrap entity, float partialTickTime) {
      float height = 0.5F + entity.getTargetHeight() / 3.0F;
      float scale = height;
      if (entity.field_70173_aa < 20) {
         scale = (float)entity.field_70173_aa * (height / 20.0F);
      }

      GlStateManager.func_179152_a(scale, scale, scale);
   }

   protected ResourceLocation getEntityTexture(EntityTentacleTrap entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityTentacleTrap entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
