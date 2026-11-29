package xol.lostinfinity.mob.entity.cthulhu;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.mob.entity.misc.EntityBaseRift;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityCthulhuRift extends EntityBaseRift implements IMaxAttack, ICthulhuMinion {
   protected EntityCthulhu owner;

   public EntityCthulhuRift(World worldIn) {
      super(worldIn);
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70159_w = (double)0.0F;
      this.field_70181_x = (double)0.0F;
      this.field_70179_y = (double)0.0F;
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa % 10 == 0) {
            for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_186662_g((double)20.0F))) {
               if (!near_pl.func_184812_l_()) {
                  near_pl.func_70690_d(new PotionEffect(PotionInit.DIMENSIONAL_TEAR, 40, 2));
               }
            }
         }
      } else if (this.field_70146_Z.nextInt(2) == 0) {
         this.field_70170_p.func_175682_a(this.field_70146_Z.nextBoolean() ? ParticleInit.PLASMA : ParticleInit.GLOOM_SPELL, true, this.field_70165_t + this.getROD(8), this.field_70163_u + (double)2.0F, this.field_70161_v + this.getROD(8), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
      }

   }

   public void func_70014_b(NBTTagCompound tag) {
      super.func_70014_b(tag);
      this.write(tag);
   }

   public void func_70037_a(NBTTagCompound tag) {
      super.func_70037_a(tag);
      this.read(tag, this);
   }

   public void setOwner(EntityCthulhu owner) {
      this.owner = owner;
   }

   public EntityCthulhu getOwner() {
      return this.owner;
   }
}
