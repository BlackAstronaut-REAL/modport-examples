package xol.lostinfinity.client.fx;

import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.client.particle.Particle;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.init.ParticleInit;

public class ParticleMurk extends LostParticle {
   private static final Random RANDOM = new Random();

   protected ParticleMurk(World worldIn, double xCoordIn, double yCoordIn, double zCoordIn, double xSpeedIn, double ySpeed, double zSpeedIn) {
      super(worldIn, xCoordIn, yCoordIn, zCoordIn, (double)0.5F - RANDOM.nextDouble(), ySpeed, (double)0.5F - RANDOM.nextDouble());
      this.field_187130_j *= (double)0.2F;
      if (xSpeedIn == (double)0.0F && zSpeedIn == (double)0.0F) {
         this.field_187129_i *= (double)0.1F;
         this.field_187131_k *= (double)0.1F;
      }

      this.scale = RANDOM.nextFloat();
      this.field_70547_e = 20 + this.field_187136_p.nextInt(20);
      this.func_187117_a(ParticleInit.MURK_SPRITE);
   }

   public ParticleMurk setParticleGravity(double motionY) {
      this.field_187130_j = motionY;
      return this;
   }

   public boolean func_187111_c() {
      return true;
   }

   public void func_189213_a() {
      this.updatePos();
      this.updateAngle();
      if (this.field_70546_d++ >= this.field_70547_e) {
         if ((double)this.scale > (double)0.0F) {
            this.prevScale = this.scale;
            this.scale = (float)((double)this.scale - 0.2);
            this.field_82339_as = (float)((double)this.field_82339_as - 0.1);
            if (this.field_82339_as <= 0.0F) {
               this.func_187112_i();
            }
         }
      } else if (this.scale < 3.0F) {
         this.prevScale = this.scale;
         this.scale = (float)((double)this.scale + 0.2);
      } else {
         this.prevScale = this.scale;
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
         return new ParticleMurk(world, x, y, z, xSpeed, ySpeed, zSpeed);
      }
   }
}
