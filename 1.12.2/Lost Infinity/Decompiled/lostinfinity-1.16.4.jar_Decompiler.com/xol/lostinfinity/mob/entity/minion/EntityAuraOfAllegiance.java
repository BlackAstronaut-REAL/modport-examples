package xol.lostinfinity.mob.entity.minion;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import xol.lostinfinity.mob.entity.classify.IOwnerReactive;
import xol.lostinfinity.util.data.CustomDamageResult;

public class EntityAuraOfAllegiance extends EntityMinion implements IOwnerReactive {
   private static final DataParameter<Integer> LIVES;
   private static final int MAX_LIVES = 6;

   public EntityAuraOfAllegiance(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.25F, 0.25F);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(LIVES, 1);
   }

   protected void livingUpdate() {
      EntityPlayer owner = this.getOwner();
      if (owner != null) {
         this.updatePosition();
      }
   }

   public void setLives(int lives) {
      this.field_70180_af.func_187227_b(LIVES, MathHelper.func_76125_a(lives, 0, 6));
   }

   public int getLives() {
      return (Integer)this.field_70180_af.func_187225_a(LIVES);
   }

   public void addLives(int lives) {
      this.setLives(this.getLives() + lives);
   }

   public void removeLives(int lives) {
      this.addLives(-lives);
   }

   private void updatePosition() {
      this.func_70080_a(this.owner.field_70165_t, this.owner.field_70163_u + (double)1.0F, this.owner.field_70161_v, 0.0F, 0.0F);
      this.field_70759_as = 0.0F;
      this.field_70761_aq = 0.0F;
   }

   public void trueDamageEffect(Entity attacker, CustomDamageResult result) {
      result.setHitMissed();
      this.removeLives(1);
      if (this.getLives() <= 0) {
         this.func_70106_y();
      }

   }

   static {
      LIVES = EntityDataManager.func_187226_a(EntityAuraOfAllegiance.class, DataSerializers.field_187192_b);
   }
}
