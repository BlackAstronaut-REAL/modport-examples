package xol.lostinfinity.mob.render.misc;

import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.misc.EntityRhythmGameMerchant;
import xol.lostinfinity.mob.model.ModelDimensionalMerchant;

public class RenderRhythmGameMerchant extends RenderLiving<EntityRhythmGameMerchant> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/dim_merchant/dimensionalmerchant_rhythmgame.png");

   public RenderRhythmGameMerchant(RenderManager manager) {
      super(manager, new ModelDimensionalMerchant(), 0.5F);
   }

   protected ResourceLocation getEntityTexture(EntityRhythmGameMerchant entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityRhythmGameMerchant entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
