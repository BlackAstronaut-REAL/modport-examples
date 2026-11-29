package xol.lostinfinity.client.fx;

import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.client.particle.Particle;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.init.ParticleInit;

public class ParticleFlameMedium extends LostParticle {
   private static final Random RANDOM = new Random();

   protected ParticleFlameMedium(World worldIn, double xCoordIn, double yCoordIn, double zCoordIn, double xSpeedIn, double ySpeed, double zSpeedIn) {
      super(worldIn, xCoordIn, yCoordIn, zCoordIn, (double)0.5F - RANDOM.nextDouble(), ySpeed, (double)0.5F - RANDOM.nextDouble());
      this.field_187130_j = -0.15 + this.field_187136_p.nextDouble() * 0.3;
      this.field_187129_i = -0.15 + this.field_187136_p.nextDouble() * 0.3;
      this.field_187131_k = -0.15 + this.field_187136_p.nextDouble() * 0.3;
      if (xSpeedIn == (double)0.0F && zSpeedIn == (double)0.0F) {
         this.field_187129_i *= (double)0.1F;
         this.field_187131_k *= (double)0.1F;
      }

      this.rotateSpeed = this.field_187136_p.nextFloat();
      this.scale = RANDOM.nextFloat() * 0.5F;
      this.field_70547_e = (int)((double)5.0F / ((double)this.field_187136_p.nextFloat() * 0.8 + 0.2)) + 2;
      this.growSpeed = 0.25F;
      this.func_187117_a(ParticleInit.FLAME_MEDIUM_SPRITE);
   }

   public ParticleFlameMedium setParticleGravity(double motionY) {
      this.field_187130_j = motionY;
      return this;
   }

   public boolean func_187111_c() {
      return true;
   }

   public void func_189213_a() {
      this.updatePos();
      this.updateAngle();
      if (this.scale < 17.0F) {
         this.prevScale = this.scale;
         this.scale += this.growSpeed / 4.0F;
      } else {
         this.prevScale = this.scale;
      }

      if (this.field_70546_d++ >= this.field_70547_e) {
         this.field_82339_as -= 0.05F;
         if (this.field_82339_as <= 0.0F) {
            this.func_187112_i();
         }
      }

      this.field_187130_j += 0.002;
      this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
      if (this.field_187127_g == this.field_187124_d) {
         this.field_187129_i *= 1.1;
         this.field_187131_k *= 1.1;
      }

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
         return new ParticleFlameMedium(world, x, y, z, xSpeed, ySpeed, zSpeed);
      }
   }
}
