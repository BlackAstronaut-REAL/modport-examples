package xol.lostinfinity.mob.render.misc;

import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xol.lostinfinity.mob.entity.misc.EntityWhackGameMerchant;
import xol.lostinfinity.mob.model.ModelDimensionalMerchant;

public class RenderWhackGameMerchant extends RenderLiving<EntityWhackGameMerchant> {
   public static final ResourceLocation TEXTURES = new ResourceLocation("lostinfinity:textures/entity/dim_merchant/dimensionalmerchant_whackgame.png");

   public RenderWhackGameMerchant(RenderManager manager) {
      super(manager, new ModelDimensionalMerchant(), 0.5F);
   }

   protected ResourceLocation getEntityTexture(EntityWhackGameMerchant entity) {
      return TEXTURES;
   }

   protected void applyRotations(EntityWhackGameMerchant entityLiving, float p1, float rotationYaw, float partialTicks) {
      super.func_77043_a(entityLiving, p1, rotationYaw, partialTicks);
   }
}
