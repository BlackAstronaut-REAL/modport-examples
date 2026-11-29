package xol.lostinfinity.mob.render.cthulhu;

import javax.annotation.Nullable;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Rotations;
import net.minecraft.util.math.Vec3d;
import xol.lostinfinity.mob.entity.cthulhu.EntityCelestialStatue;
import xol.lostinfinity.mob.model.cthulhu.ModelCelestialStatue;
import xol.lostinfinity.util.math.LMath;

public class RenderCelestialStatue extends RenderLiving<EntityCelestialStatue> {
   private static final ResourceLocation TEXTURE_BEAM = new ResourceLocation("lostinfinity", "textures/projectiles/cthulhu/celestial_beam.png");
   private static final ResourceLocation TEXTURE_PORTAL = new ResourceLocation("lostinfinity", "textures/projectiles/cthulhu/celestial_beam_portal.png");
   private static final ResourceLocation CEL_BLUE = new ResourceLocation("lostinfinity", "textures/entity/cthulhu/celestial_blue.png");
   private static final ResourceLocation CEL_PINK = new ResourceLocation("lostinfinity", "textures/entity/cthulhu/celestial_pink.png");
   private static final ResourceLocation CEL_PURPLE = new ResourceLocation("lostinfinity", "textures/entity/cthulhu/celestial_purple.png");
   private static final ResourceLocation CEL_RED = new ResourceLocation("lostinfinity", "textures/entity/cthulhu/celestial_red.png");

   public RenderCelestialStatue(RenderManager rendermanagerIn) {
      super(rendermanagerIn, new ModelCelestialStatue(), 0.0F);
   }

   @Nullable
   protected ResourceLocation getEntityTexture(EntityCelestialStatue entity) {
      switch (entity.getType()) {
         case 0:
            return CEL_RED;
         case 1:
            return CEL_PURPLE;
         case 2:
            return CEL_BLUE;
         case 3:
            return CEL_PINK;
         default:
            return CEL_RED;
      }
   }

   public void doRender(EntityCelestialStatue entity, double x, double y, double z, float entityYaw, float partialTicks) {
      super.func_76986_a(entity, x, y, z, entityYaw, partialTicks);
      if (entity.getOwner() != null) {
         GlStateManager.func_179129_p();
         GlStateManager.func_179094_E();
         GlStateManager.func_179137_b(x, y, z);
         Vec3d offset = entity.getBeamOriginOffset();
         GlStateManager.func_179137_b(offset.field_72450_a, offset.field_72448_b, offset.field_72449_c);
         offset = entity.func_174791_d().func_178787_e(offset).func_178788_d(entity.getOwner().func_174824_e(1.0F));
         Rotations rotations = LMath.toPitchYaw(offset);
         GlStateManager.func_179114_b(rotations.func_179416_c() + 180.0F, 0.0F, -1.0F, 0.0F);
         GlStateManager.func_179114_b(-rotations.func_179415_b(), 1.0F, 0.0F, 0.0F);
         Tessellator tessellator = Tessellator.func_178181_a();
         BufferBuilder bufferbuilder = tessellator.func_178180_c();
         float size = 5.0F;
         double distance = LMath.fastLength(offset);
         this.func_110776_a(TEXTURE_BEAM);
         bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
         bufferbuilder.func_181662_b((double)0.0F, (double)-0.5F * (double)size, (double)0.0F).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)0.0F, (double)-0.5F * (double)size, distance).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)0.0F, (double)0.5F * (double)size, distance).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)0.0F, (double)0.5F * (double)size, (double)0.0F).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)-0.5F * (double)size, (double)0.0F, (double)0.0F).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)-0.5F * (double)size, (double)0.0F, distance).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)0.5F * (double)size, (double)0.0F, distance).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)0.5F * (double)size, (double)0.0F, (double)0.0F).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
         tessellator.func_78381_a();
         this.func_110776_a(TEXTURE_PORTAL);
         bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
         bufferbuilder.func_181662_b((double)1.5F * (double)size, (double)-1.5F * (double)size, (double)0.0F).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)-1.5F * (double)size, (double)-1.5F * (double)size, (double)0.0F).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)-1.5F * (double)size, (double)1.5F * (double)size, (double)0.0F).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
         bufferbuilder.func_181662_b((double)1.5F * (double)size, (double)1.5F * (double)size, (double)0.0F).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
         tessellator.func_78381_a();
         GlStateManager.func_179121_F();
         GlStateManager.func_179089_o();
      }
   }

   protected void preRenderCallback(EntityCelestialStatue entitylivingbaseIn, float partialTickTime) {
      GlStateManager.func_179139_a((double)2.75F, (double)2.75F, (double)2.75F);
   }
}
