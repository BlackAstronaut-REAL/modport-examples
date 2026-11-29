package xol.lostinfinity.mob.render.cthulhu;

import javax.annotation.Nullable;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.cthulhu.EntityCthulhuTentacle;
import xol.lostinfinity.mob.model.cthulhu.ModelCthulhuTentacle;

public class RenderCthulhuTentacle extends RenderLiving<EntityCthulhuTentacle> {
   private static final ResourceLocation TEXTURE = new ResourceLocation("lostinfinity", "textures/entity/cthulhu/tentacle.png");

   public RenderCthulhuTentacle(RenderManager rendermanagerIn) {
      super(rendermanagerIn, new ModelCthulhuTentacle(), 0.0F);
   }

   protected void preRenderCallback(EntityCthulhuTentacle entitylivingbaseIn, float partialTickTime) {
      float size = entitylivingbaseIn.getSize();
      if (entitylivingbaseIn.isInverted()) {
         GlStateManager.func_179109_b(0.0F, -entitylivingbaseIn.field_70131_O, 0.0F);
         GlStateManager.func_179152_a(size, -size, size);
      } else {
         GlStateManager.func_179152_a(size, size, size);
      }

   }

   @Nullable
   protected ResourceLocation getEntityTexture(EntityCthulhuTentacle entity) {
      return TEXTURE;
   }
}
