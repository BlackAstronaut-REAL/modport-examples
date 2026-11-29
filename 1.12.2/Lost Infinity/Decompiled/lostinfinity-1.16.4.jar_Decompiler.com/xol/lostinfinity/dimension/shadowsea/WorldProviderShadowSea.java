package xol.lostinfinity.dimension.shadowsea;

import javax.annotation.Nullable;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.DimensionType;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.init.DimensionInit;

public class WorldProviderShadowSea extends WorldProvider {
   public void func_76572_b() {
      this.field_76578_c = new BiomeProviderShadowSea();
      this.field_76576_e = false;
      this.field_191067_f = true;
   }

   public float getStarBrightness(float par1) {
      return 0.0F;
   }

   public float getSunBrightness(float par1) {
      return 0.5F;
   }

   public int func_76559_b(long worldTime) {
      super.func_76559_b(worldTime);
      return 4;
   }

   @SideOnly(Side.CLIENT)
   public boolean func_76568_b(int x, int z) {
      return false;
   }

   public IChunkGenerator func_186060_c() {
      return new ChunkGeneratorShadowSea(this.field_76579_a);
   }

   public float func_76563_a(long worldTime, float partialTicks) {
      return 0.6F;
   }

   public boolean func_76567_e() {
      return false;
   }

   public boolean func_76569_d() {
      return true;
   }

   @SideOnly(Side.CLIENT)
   public float func_76571_f() {
      return 8.0F;
   }

   public int func_76557_i() {
      return 70;
   }

   @SideOnly(Side.CLIENT)
   public Vec3d func_76562_b(float f, float f1) {
      return new Vec3d((double)0.15F, (double)0.1F, (double)0.85F);
   }

   public DimensionType func_186058_p() {
      return DimensionInit.shadowSea;
   }

   @Nullable
   public String getSaveFolder() {
      return "ShadowSea";
   }
}
