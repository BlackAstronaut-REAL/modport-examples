package xol.lostinfinity.mob.render.murk;

import javax.annotation.Nullable;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.murk.EntityScreamer;
import xol.lostinfinity.mob.model.murk.ModelScreamer;

public class RenderScreamer extends RenderLiving<EntityScreamer> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/murk/screamer.png");
   public static final ResourceLocation TEXTURES2 = new ResourceLocation("lostinfinity:textures/entity/murk/screamer_flash.png");

   public RenderScreamer(RenderManager rendermanagerIn) {
      super(rendermanagerIn, new ModelScreamer(), 0.5F);
   }

   protected void preRenderCallback(EntityScreamer entity, float partialTickTime) {
      int ticks = entity.field_70173_aa;
      if (entity.field_70173_aa < 60) {
         GlStateManager.func_179152_a((float)ticks * 0.05F, (float)ticks * 0.05F, (float)ticks * 0.05F);
      } else {
         GlStateManager.func_179152_a(3.0F, 3.0F, 3.0F);
      }

   }

   @Nullable
   protected ResourceLocation getEntityTexture(EntityScreamer entity) {
      if (entity.field_70173_aa < 40) {
         return entity.field_70173_aa % 4 < 2 ? TEXTURES2 : TEXTURES;
      } else {
         return entity.field_70173_aa % 40 < 5 ? TEXTURES2 : TEXTURES;
      }
   }
}
