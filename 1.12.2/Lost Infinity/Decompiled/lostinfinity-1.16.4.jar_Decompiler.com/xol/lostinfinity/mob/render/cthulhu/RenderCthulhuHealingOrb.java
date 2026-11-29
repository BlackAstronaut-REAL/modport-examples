package xol.lostinfinity.mob.render.cthulhu;

import javax.annotation.Nullable;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.cthulhu.EntityCthulhuHealingOrb;
import xol.lostinfinity.mob.model.cthulhu.ModelCthulhuHealingOrb;

public class RenderCthulhuHealingOrb extends RenderLiving<EntityCthulhuHealingOrb> {
   public static final ResourceLocation TEXTURE = new ResourceLocation("lostinfinity:textures/entity/cthulhu/healing_orb.png");

   public RenderCthulhuHealingOrb(RenderManager rendermanagerIn) {
      super(rendermanagerIn, new ModelCthulhuHealingOrb(), 0.0F);
   }

   @Nullable
   public ResourceLocation getEntityTexture(EntityCthulhuHealingOrb entity) {
      return TEXTURE;
   }

   protected void preRenderCallback(EntityCthulhuHealingOrb entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179152_a(5.0F, 5.0F, 5.0F);
   }
}
