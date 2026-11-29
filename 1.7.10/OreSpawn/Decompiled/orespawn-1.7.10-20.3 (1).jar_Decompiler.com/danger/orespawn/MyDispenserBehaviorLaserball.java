package danger.orespawn;

import net.minecraft.dispenser.BehaviorProjectileDispense;
import net.minecraft.dispenser.IPosition;
import net.minecraft.entity.IProjectile;
import net.minecraft.world.World;

final class MyDispenserBehaviorLaserball extends BehaviorProjectileDispense {
   protected IProjectile func_82499_a(World par1World, IPosition par2IPosition) {
      LaserBall entityarrow = new LaserBall(par1World, par2IPosition.func_82615_a(), par2IPosition.func_82617_b(), par2IPosition.func_82616_c());
      return entityarrow;
   }
}
