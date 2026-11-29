package xol.lostinfinity.projectile.render;

import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.ResourceLocation;

public class RenderAlternatingThrowable extends RenderProjectileBase<EntityThrowable> {
   private ResourceLocation texture;
   private ResourceLocation texture2;
   private int switch_timer = 5;

   public RenderAlternatingThrowable(RenderManager renderManager, ResourceLocation texture, ResourceLocation texture2) {
      super(renderManager, 1.0F);
      this.texture = texture;
      this.texture2 = texture2;
   }

   public RenderAlternatingThrowable(RenderManager renderManager, float scaleFactor, ResourceLocation texture, ResourceLocation texture2) {
      super(renderManager, scaleFactor);
      this.texture = texture;
      this.texture2 = texture2;
   }

   public RenderAlternatingThrowable(RenderManager renderManager, float scaleFactor, ResourceLocation texture, ResourceLocation texture2, int timer) {
      super(renderManager, scaleFactor);
      this.texture = texture;
      this.texture2 = texture2;
      this.switch_timer = timer;
   }

   protected ResourceLocation getEntityTexture(EntityThrowable entity) {
      return entity.field_70173_aa % this.switch_timer * 2 < this.switch_timer ? this.texture : this.texture2;
   }
}
