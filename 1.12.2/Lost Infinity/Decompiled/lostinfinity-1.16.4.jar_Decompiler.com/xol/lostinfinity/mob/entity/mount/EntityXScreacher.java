package xol.lostinfinity.mob.entity.mount;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLivesMount;
import xol.lostinfinity.mob.entity.base.IConditionalDamage;
import xol.lostinfinity.projectile.entity.EntityXSonicAttack;

public class EntityXScreacher extends EntityMultipleLivesMount implements IConditionalDamage {
   private static final Vec3d GROUND_OFFSET = new Vec3d((double)0.0F, 1.3, (double)1.0F);
   private static final Vec3d AIR_OFFSET = new Vec3d((double)0.0F, 0.765, (double)1.0F);
   private long nextFireAttack;

   public EntityXScreacher(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.0F, 1.53F);
   }

   protected void func_184651_r() {
   }

   protected int numberOfLives() {
      return 25;
   }

   public float func_70047_e() {
      return this.field_70131_O;
   }

   public void func_184232_k(Entity passenger) {
      if (this.func_184196_w(passenger)) {
         Vec3d forward = (new Vec3d((double)0.0F, (double)0.0F, (double)1.0F)).func_178785_b(-this.field_70177_z * ((float)Math.PI / 180F));
         passenger.func_70107_b(this.field_70165_t - 1.3 * forward.field_72450_a, this.field_70163_u + this.func_70042_X() + passenger.func_70033_W(), this.field_70161_v - 1.3 * forward.field_72449_c);
      }

   }

   public double func_70042_X() {
      return super.func_70042_X() + (double)1.5F;
   }

   public Vec3d getHeadOffset() {
      return this.func_174791_d().func_178787_e((this.isActuallyOnGround ? GROUND_OFFSET : AIR_OFFSET).func_178785_b(-this.field_70177_z * ((float)Math.PI / 180F)));
   }

   public void fireAttack(EntityPlayer driver) {
      if (System.currentTimeMillis() >= this.nextFireAttack) {
         Vec3d driverVec = driver.func_70040_Z();
         Vec3d location = this.getHeadOffset();
         EntityXSonicAttack shot = new EntityXSonicAttack(this.field_70170_p, location.field_72450_a, location.field_72448_b, location.field_72449_c);
         shot.setThrower(this);
         shot.setSecondaryThrower(driver);
         driverVec = driverVec.func_186678_a((double)3.0F);
         shot.func_70024_g(driverVec.field_72450_a, driverVec.field_72448_b, driverVec.field_72449_c);
         this.field_70170_p.func_72838_d(shot);
         this.func_184185_a(SoundInit.STARFORGE_SCREACHER_ATTACK, 2.0F, 0.5F + this.field_70146_Z.nextFloat());
         this.nextFireAttack = System.currentTimeMillis() + 500L;
      }
   }

   public boolean canBeDamaged(Entity attacker) {
      return attacker != this.owner;
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         Entity rider = this.func_184179_bs();
         if (rider != null && rider instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer)rider;
            player.func_70691_i(player.func_110138_aP() / 20.0F);
            this.func_70691_i(this.func_110138_aP() / 10.0F);
         }
      }

   }
}
