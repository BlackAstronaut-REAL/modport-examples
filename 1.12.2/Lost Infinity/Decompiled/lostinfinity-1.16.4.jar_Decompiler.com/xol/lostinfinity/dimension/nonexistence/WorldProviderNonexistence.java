package xol.lostinfinity.dimension.nonexistence;

import javax.annotation.Nullable;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.DimensionType;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.init.DimensionInit;

public class WorldProviderNonexistence extends WorldProvider {
   public void func_76572_b() {
      this.field_76578_c = new BiomeProviderNonexistence();
      this.field_76576_e = false;
      this.field_191067_f = false;
   }

   public IChunkGenerator func_186060_c() {
      return new ChunkGeneratorNonexistence(this.field_76579_a, this.field_76579_a.func_72905_C() + (long)this.getDimension());
   }

   public float func_76563_a(long worldTime, float partialTicks) {
      return 0.1F;
   }

   public boolean func_76567_e() {
      return false;
   }

   public boolean func_76569_d() {
      return false;
   }

   @SideOnly(Side.CLIENT)
   public float func_76571_f() {
      return 100.0F;
   }

   public int func_76557_i() {
      return 100;
   }

   public boolean func_76568_b(int par1, int par2) {
      return true;
   }

   @SideOnly(Side.CLIENT)
   public Vec3d func_76562_b(float f, float f1) {
      return new Vec3d((double)0.2F, (double)0.05F, (double)0.0F);
   }

   public DimensionType func_186058_p() {
      return DimensionInit.nonexistence;
   }

   @Nullable
   public String getSaveFolder() {
      return "Nonexistence";
   }
}
