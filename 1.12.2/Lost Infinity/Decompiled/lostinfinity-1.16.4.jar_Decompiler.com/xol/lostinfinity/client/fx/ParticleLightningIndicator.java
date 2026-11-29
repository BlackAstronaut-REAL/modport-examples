package xol.lostinfinity.client.fx;

import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.client.particle.Particle;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.init.ParticleInit;

public class ParticleLightningIndicator extends LostParticle {
   private static final Random RANDOM = new Random();

   protected ParticleLightningIndicator(World worldIn, double xCoordIn, double yCoordIn, double zCoordIn, double xSpeedIn, double ySpeed, double zSpeedIn) {
      super(worldIn, xCoordIn, yCoordIn, zCoordIn, (double)0.5F - RANDOM.nextDouble(), ySpeed, (double)0.5F - RANDOM.nextDouble());
      this.field_187130_j *= (double)0.0F;
      this.field_187129_i *= (double)0.1F;
      this.field_187131_k *= (double)0.1F;
      this.scale = 4.5F + 2.0F * this.field_187136_p.nextFloat();
      this.field_82339_as = 0.0F;
      this.field_70547_e = (int)((double)14.0F / (Math.random() * 0.8 + 0.2));
      this.func_187117_a(ParticleInit.LIGHTNING_INDICATOR_SPRITE);
   }

   public ParticleLightningIndicator setParticleGravity(double motionY) {
      this.field_187130_j = motionY;
      return this;
   }

   public boolean func_187111_c() {
      return true;
   }

   public void func_189213_a() {
      super.func_189213_a();
      if (this.field_70546_d < 20) {
         if (this.field_82339_as < 1.0F) {
            this.field_82339_as += 0.2F;
         }
      } else if (this.field_82339_as > 0.0F) {
         this.field_82339_as -= 0.1F;
      } else {
         this.func_187112_i();
      }

      ++this.field_70546_d;
      this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
      this.field_187129_i *= (double)0.96F;
      this.field_187130_j *= (double)0.96F;
      this.field_187131_k *= (double)0.96F;
      if (this.field_187132_l) {
         this.field_187129_i *= (double)0.7F;
         this.field_187131_k *= (double)0.7F;
      }

   }

   public int func_70537_b() {
      return 1;
   }

   @SideOnly(Side.CLIENT)
   public static class Factory implements IParticleFactory {
      @Nullable
      public Particle func_178902_a(int particleID, World world, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, int... p_178902_15_) {
         return new ParticleLightningIndicator(world, x, y, z, xSpeed, ySpeed, zSpeed);
      }
   }
}
