package xol.lostinfinity.projectile.render;

import javax.annotation.Nullable;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3d;
import xol.lostinfinity.mob.entity.sea.leviathan.EntityLeviathanSegment;
import xol.lostinfinity.projectile.entity.EntityLeviathanBreath;
import xol.lostinfinity.util.math.LMath;

public class RenderLeviathanBreath extends Render<EntityLeviathanBreath> {
   public static final ResourceLocation TEXTURE_LASER_BEAM = new ResourceLocation("lostinfinity:textures/particles/laser_beam_bright.png");

   public RenderLeviathanBreath(RenderManager renderManager) {
      super(renderManager);
   }

   public void doRender(EntityLeviathanBreath entity, double x, double y, double z, float entityYaw, float partialTicks) {
      Vec3d dir = entity.getDirection(partialTicks);
      if (dir != null) {
         this.func_110776_a(TEXTURE_LASER_BEAM);
         Tessellator tessellator = Tessellator.func_178181_a();
         BufferBuilder bufferbuilder = tessellator.func_178180_c();
         GlStateManager.func_179129_p();
         GlStateManager.func_179141_d();
         GlStateManager.func_179140_f();
         GlStateManager.func_179147_l();
         GlStateManager.func_179092_a(516, 0.15F);
         GlStateManager.func_179112_b(1, 1);
         GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
         bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
         float segment = entity.getOwnerSize() * 0.75F * 0.5F;
         EntityLeviathanSegment head = entity.getOwner().segments[0];
         float pitch = head.field_70125_A;
         float yaw = head.field_70177_z;
         Vec3d normDir = LMath.fastNormalize(dir);
         Vec3d rotate = (new Vec3d((double)0.0F, (double)segment, (double)0.0F)).func_178789_a(pitch * ((float)Math.PI / 180F)).func_178785_b(yaw * ((float)Math.PI / 180F));
         bufferbuilder.func_181662_b(x - normDir.field_72450_a + rotate.field_72450_a, y - normDir.field_72448_b + rotate.field_72448_b, z - normDir.field_72449_c + rotate.field_72449_c).func_187315_a((double)0.0F, (double)1.0F).func_181675_d();
         bufferbuilder.func_181662_b(x - normDir.field_72450_a - rotate.field_72450_a, y - normDir.field_72448_b - rotate.field_72448_b, z - normDir.field_72449_c - rotate.field_72449_c).func_187315_a((double)0.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b(x + dir.field_72450_a - rotate.field_72450_a, y + dir.field_72448_b - rotate.field_72448_b, z + dir.field_72449_c - rotate.field_72449_c).func_187315_a((double)1.0F, (double)0.0F).func_181675_d();
         bufferbuilder.func_181662_b(x + dir.field_72450_a + rotate.field_72450_a, y + dir.field_72448_b + rotate.field_72448_b, z + dir.field_72449_c + rotate.field_72449_c).func_187315_a((double)1.0F, (double)1.0F).func_181675_d();
         tessellator.func_78381_a();
         GlStateManager.func_179118_c();
         GlStateManager.func_179145_e();
         GlStateManager.func_179089_o();
         GlStateManager.func_179084_k();
      }
   }

   public boolean shouldRender(EntityLeviathanBreath livingEntity, ICamera camera, double camX, double camY, double camZ) {
      return true;
   }

   @Nullable
   protected ResourceLocation getEntityTexture(EntityLeviathanBreath entity) {
      return TEXTURE_LASER_BEAM;
   }
}
