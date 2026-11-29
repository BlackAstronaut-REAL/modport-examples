package xol.lostinfinity.mob.entity.cthulhu;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class EntityCthulhuHealingOrb extends AbstractCthulhuMinion {
   private final int healDelayOffset;
   private int orbitAngle;

   public EntityCthulhuHealingOrb(World worldIn) {
      this(worldIn, (EntityCthulhu)null);
   }

   public EntityCthulhuHealingOrb(World worldIn, EntityCthulhu owner) {
      super(worldIn);
      this.owner = owner;
      this.healDelayOffset = this.field_70146_Z.nextInt(100) + 1;
      this.func_189654_d(true);
      this.func_94061_f(true);
      this.orbitAngle = this.field_70146_Z.nextInt(360) + 1;
      this.func_70105_a(3.0F, 3.0F);
   }

   protected void func_184651_r() {
   }

   protected int numberOfLives() {
      return 3;
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.owner != null) {
         this.updatePos();
         if (this.field_70173_aa >= 400 + this.healDelayOffset) {
            if (this.healOwner()) {
               this.func_70106_y();
            } else {
               this.field_70173_aa = 0;
            }
         }

      }
   }

   private boolean healOwner() {
      int phase = this.owner.getPhase();
      float maxHealth = this.owner.func_110138_aP();
      float currentHealth = this.owner.func_110143_aJ();
      this.owner.func_70691_i(maxHealth - currentHealth);
      int healRange = this.owner.numberOfLives() / 50;
      switch (phase) {
         case 1:
            if (this.owner.remainingLives() >= this.owner.numberOfLives()) {
               return false;
            }

            int livesToHeal = Math.min(healRange, this.owner.numberOfLives() - this.owner.remainingLives());
            this.owner.setLivesCount(this.owner.getLivesCount() - livesToHeal);
            break;
         case 2:
            if (!((double)((float)this.owner.remainingLives() / (float)this.owner.numberOfLives()) < 0.6666)) {
               return false;
            }

            int livesToHeal = (int)Math.min((double)healRange, (double)this.owner.numberOfLives() * 0.6666 - (double)this.owner.remainingLives());
            this.owner.setLivesCount(this.owner.getLivesCount() - livesToHeal);
            break;
         case 3:
            if (!((double)((float)this.owner.remainingLives() / (float)this.owner.numberOfLives()) < 0.3333)) {
               return false;
            }

            int livesToHeal = (int)Math.min((double)healRange, (double)this.owner.numberOfLives() * 0.3333 - (double)this.owner.remainingLives());
            this.owner.setLivesCount(this.owner.getLivesCount() - livesToHeal);
      }

      CustomParticleConfig config = new CustomParticleConfig();
      config.createInstance().setParticle(EnumParticleTypes.HEART).setCount(5).setSpread((double)0.5F, (double)0.5F, (double)0.5F).setIgnoreRange(true);

      for(int i = 0; i < 20; ++i) {
         double x = this.field_70165_t + (this.owner.field_70165_t - this.field_70165_t) * ((double)i / (double)20.0F);
         double y = this.field_70163_u + (this.owner.field_70163_u + (double)(this.owner.func_70047_e() / 2.0F) - this.field_70163_u) * ((double)i / (double)20.0F);
         double z = this.field_70161_v + (this.owner.field_70161_v - this.field_70161_v) * ((double)i / (double)20.0F);
         IParticleSpawner.spawnParticle(this.field_70170_p, config, x, y, z);
      }

      this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.LIFEVESSEL_HEAL, SoundCategory.PLAYERS, 1.0F, 1.0F);
      return true;
   }

   public void updatePos() {
      double x = this.owner.field_70165_t + (double)(MathHelper.func_76134_b((float)this.orbitAngle * ((float)Math.PI / 180F)) * 36.0F);
      double y = this.owner.field_70163_u + (double)this.owner.func_70047_e();
      double z = this.owner.field_70161_v + (double)(MathHelper.func_76126_a((float)this.orbitAngle * ((float)Math.PI / 180F)) * 36.0F);
      this.func_70634_a(x, y, z);
      this.field_70759_as = 0.0F;
      this.field_70761_aq = 0.0F;
      this.orbitAngle = (this.orbitAngle + 1) % 360;
   }

   public int getOrbitAngle() {
      return this.orbitAngle;
   }

   public void func_70014_b(NBTTagCompound tag) {
      super.func_70014_b(tag);
      tag.func_74768_a("orbitAngle", this.orbitAngle);
      this.write(tag);
   }

   public void func_70037_a(NBTTagCompound tag) {
      super.func_70037_a(tag);
      this.orbitAngle = tag.func_74762_e("orbitAngle");
      this.read(tag, this);
   }
}
