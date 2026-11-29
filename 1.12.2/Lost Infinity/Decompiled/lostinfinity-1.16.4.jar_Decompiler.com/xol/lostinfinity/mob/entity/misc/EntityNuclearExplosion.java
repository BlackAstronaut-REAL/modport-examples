package xol.lostinfinity.mob.entity.misc;

import java.util.Random;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.util.vector.Quaternion;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityImmaterial;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.math.LMath;

public class EntityNuclearExplosion extends EntityImmaterial implements IMaxAttack {
   private static final DataParameter<Integer> ANIMATION_TICK;
   private static final float PULL_STRENGTH = 0.2F;
   private UUID ownerUUID;
   private boolean hasExploded;
   @SideOnly(Side.CLIENT)
   private Quaternion[] rotations;

   public EntityNuclearExplosion(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.001F, 0.001F);
      this.func_82142_c(true);
      this.field_70145_X = true;
      if (worldIn.field_72995_K) {
         this.rotations = new Quaternion[6];
         Random random = worldIn.field_73012_v;

         for(int i = 0; i < this.rotations.length; ++i) {
            this.rotations[i] = LMath.fromEulerDegree(random.nextFloat() * 360.0F, random.nextFloat() * 360.0F, random.nextFloat() * 360.0F);
         }
      }

   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(ANIMATION_TICK, 0);
   }

   public void addAnimationTick() {
      this.field_70180_af.func_187227_b(ANIMATION_TICK, this.getAnimationTick() + 1);
      ((EntityDataManager.DataEntry)this.field_70180_af.func_187231_c().get(ANIMATION_TICK.func_187155_a())).func_187208_a(false);
   }

   public int getAnimationTick() {
      return (Integer)this.field_70180_af.func_187225_a(ANIMATION_TICK);
   }

   public void func_70014_b(NBTTagCompound tag) {
      super.func_70014_b(tag);
      tag.func_186854_a("OwnerUUID", this.ownerUUID);
   }

   public void func_70037_a(NBTTagCompound tag) {
      super.func_70037_a(tag);
      this.ownerUUID = tag.func_186857_a("OwnerUUID");
   }

   public void setOwner(UUID uuid) {
      this.ownerUUID = uuid;
   }

   @SideOnly(Side.CLIENT)
   public Quaternion getRotation(int i) {
      return this.rotations[i];
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.addAnimationTick();
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa > 200) {
            this.func_70106_y();
            return;
         }

         if (!this.hasExploded) {
            if (this.field_70173_aa > 160) {
               this.explosion();
            } else {
               this.pullNearby();
            }
         }
      } else if (this.getAnimationTick() % 5 == 0) {
         if (this.rotations.length - 1 >= 0) {
            System.arraycopy(this.rotations, 1, this.rotations, 0, this.rotations.length - 1);
         }

         this.rotations[this.rotations.length - 1] = LMath.fromEulerDegree(this.field_70170_p.field_73012_v.nextFloat() * 360.0F, this.field_70170_p.field_73012_v.nextFloat() * 360.0F, this.field_70170_p.field_73012_v.nextFloat() * 360.0F);
      }

   }

   protected void func_82167_n(Entity entityIn) {
   }

   private void pullNearby() {
      Entity attacker = this;
      EntityPlayer ownerPlayer = this.field_70170_p.func_152378_a(this.ownerUUID);
      if (ownerPlayer != null) {
         attacker = ownerPlayer;
      }

      Vec3d origin = this.func_174791_d();

      for(EntityLivingBase target : this.field_70170_p.func_175647_a(EntityLivingBase.class, this.func_174813_aQ().func_72314_b((double)32.0F, (double)32.0F, (double)32.0F), (input) -> !(input instanceof EntityImmaterial))) {
         if (target != attacker && target != this) {
            Vec3d dir = LMath.fastNormalize(origin.func_178788_d(target.func_174791_d())).func_186678_a((double)0.2F);
            target.func_70024_g(dir.field_72450_a, dir.field_72448_b, dir.field_72449_c);
            target.field_70133_I = true;
         }
      }

      if (this.field_70173_aa % 20 == 0 && this.field_70173_aa < 140) {
         this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.GENERIC_WEAPON_12, SoundCategory.MASTER, 5.0F, 0.5F);
      }

   }

   private void explosion() {
      this.hasExploded = true;
      Entity attacker = this;
      EntityPlayer ownerPlayer = this.field_70170_p.func_152378_a(this.ownerUUID);
      if (ownerPlayer != null) {
         attacker = ownerPlayer;
      }

      for(EntityLivingBase target : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_72314_b((double)60.0F, (double)60.0F, (double)60.0F))) {
         if (target != attacker && target != this) {
            if (target.func_70032_d(this) < 15.0F) {
               if (!IMaxAttack.dealTrueDamage(attacker, target, target.func_110138_aP() * 2.0F).wasTargetKilled() && target instanceof EntityMultipleLives) {
                  EntityMultipleLives multicreature = (EntityMultipleLives)target;
                  multicreature.takeawayNumLives(8);
               }
            } else {
               IMaxAttack.dealMaxHealth(attacker, target, 1, 4.0F);
            }
         }
      }

      for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_72314_b((double)70.0F, (double)70.0F, (double)70.0F))) {
         this.field_70170_p.func_184133_a((EntityPlayer)null, near_pl.func_180425_c(), SoundInit.DEEP_EXPLOSION, SoundCategory.MASTER, 1.5F, 0.75F + this.field_70146_Z.nextFloat() * 0.5F);
      }

   }

   static {
      ANIMATION_TICK = EntityDataManager.func_187226_a(EntityNuclearExplosion.class, DataSerializers.field_187192_b);
   }
}
