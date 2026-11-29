package xol.lostinfinity.mob.render.murk;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.murk.EntityWhisper;
import xol.lostinfinity.mob.model.murk.ModelWhisper;

public class RenderWhisper extends RenderLiving<EntityWhisper> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/murk/whisper.png");
   public static final ResourceLocation TEXTURES2 = new ResourceLocation("lostinfinity:textures/entity/murk/whisper_sacrificed.png");

   public RenderWhisper(RenderManager manager) {
      super(manager, new ModelWhisper(), 0.5F);
   }

   protected void preRenderCallback(EntityWhisper entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(3.0F, 3.0F, 3.0F);
   }

   protected ResourceLocation getEntityTexture(EntityWhisper entity) {
      return entity.isSacrificed() ? TEXTURES2 : TEXTURES;
   }

   protected void applyRotations(EntityWhisper entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
