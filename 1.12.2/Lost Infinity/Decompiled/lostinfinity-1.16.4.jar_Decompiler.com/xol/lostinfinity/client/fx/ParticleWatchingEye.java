package xol.lostinfinity.client.fx;

import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.client.particle.Particle;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.init.ParticleInit;

public class ParticleWatchingEye extends LostParticle {
   private static final Random RANDOM = new Random();

   protected ParticleWatchingEye(World worldIn, double xCoordIn, double yCoordIn, double zCoordIn, double xSpeed, double ySpeed, double zSpeed) {
      super(worldIn, xCoordIn, yCoordIn, zCoordIn, (double)0.5F - RANDOM.nextDouble(), ySpeed, (double)0.5F - RANDOM.nextDouble());
      this.field_187130_j *= (double)0.2F;
      if (xSpeed == (double)0.0F && zSpeed == (double)0.0F) {
         this.field_187129_i *= (double)0.1F;
         this.field_187131_k *= (double)0.1F;
      }

      this.rotateSpeed = 0.0F;
      this.scale = RANDOM.nextFloat() * 0.5F;
      this.field_70547_e = (int)((double)5.0F / ((double)this.field_187136_p.nextFloat() * 0.8 + 0.2)) + 30;
      this.growSpeed = 0.1F;
      this.func_187117_a(ParticleInit.WATCHING_EYE_SPRITE);
   }

   public ParticleWatchingEye setParticleGravity(double motionY) {
      this.field_187130_j = motionY;
      return this;
   }

   public boolean func_187111_c() {
      return true;
   }

   public void func_189213_a() {
      super.func_189213_a();
      if (this.scale >= 40.0F) {
         this.field_70546_d = this.field_70547_e;
      }

      if (this.field_70546_d++ >= this.field_70547_e) {
         this.field_82339_as -= 0.05F;
         if (this.field_82339_as <= 0.0F) {
            this.func_187112_i();
         }
      }

      this.field_187130_j = (double)0.0F;
      this.field_187129_i = (double)0.0F;
      this.field_187131_k = (double)0.0F;
   }

   public int func_70537_b() {
      return 1;
   }

   @SideOnly(Side.CLIENT)
   public static class Factory implements IParticleFactory {
      @Nullable
      public Particle func_178902_a(int particleID, World world, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, int... p_178902_15_) {
         return new ParticleWatchingEye(world, x, y, z, xSpeed, ySpeed, zSpeed);
      }
   }
}
