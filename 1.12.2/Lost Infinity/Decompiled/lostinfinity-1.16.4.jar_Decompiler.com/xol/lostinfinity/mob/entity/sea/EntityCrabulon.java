package xol.lostinfinity.mob.entity.sea;

import java.util.Arrays;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.ai.EntityAIAttackRanged;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.ai.EntityAILookAround;
import xol.lostinfinity.mob.ai.EntityAIRandomFly;
import xol.lostinfinity.projectile.entity.EntityCrabulonProjectile;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityCrabulon extends EntitySeaCreature implements IRangedAttackMob {
   public EntityCrabulon(World worldIn) {
      super(worldIn);
      this.func_70105_a(7.0F, 7.0F);
   }

   protected void func_184651_r() {
      this.field_70714_bg.func_75776_a(5, new EntityAIRandomFly(this));
      this.field_70714_bg.func_75776_a(7, new EntityAILookAround(this));
      this.field_70714_bg.func_75776_a(9, new EntityAIWatchClosest(this, EntityPlayer.class, 3.0F, 1.0F));
      this.field_70714_bg.func_75776_a(10, new EntityAIAttackMelee(this, (double)1.0F, true));
      this.field_70714_bg.func_75776_a(11, new EntityAIAttackRanged(this, (double)1.0F, 20, 60, 15.0F));
      this.field_70715_bh.func_75776_a(3, new EntityAINearestAttackableTarget(this, EntityPlayer.class, false));
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealTrueDamage(this, this.func_70638_az(), this.func_70638_az().func_110138_aP() * 0.75F, Arrays.asList("Aquatic"));
         return true;
      } else {
         return false;
      }
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         if (this.func_70638_az() != null) {
            EntityLivingBase target = this.func_70638_az();
            this.func_70605_aq().func_75642_a(target.field_70165_t, target.field_70163_u, target.field_70161_v, (double)1.0F);
            if (this.field_70173_aa % 60 == 0 && this.func_70032_d(target) > 4.0F) {
               this.func_82196_d(target, 1.0F);
            }
         }

      }
   }

   public void func_82196_d(EntityLivingBase target, float distanceFactor) {
      EntityCrabulonProjectile projectile = new EntityCrabulonProjectile(this.field_70170_p, (double)this.func_180425_c().func_177958_n(), (double)this.func_180425_c().func_177956_o() + (double)1.5F, (double)this.func_180425_c().func_177952_p());
      projectile.setThrower(this);
      projectile.func_70186_c(this.func_70040_Z().field_72450_a, this.func_70040_Z().field_72448_b, this.func_70040_Z().field_72449_c, 1.5F, 0.0F);
      this.field_70170_p.func_72838_d(projectile);
   }

   protected ResourceLocation func_184647_J() {
      return LootTableRegistry.ENTITIES_CRABULON;
   }

   protected int numberOfLives() {
      return 25;
   }

   public void func_184724_a(boolean swingingArms) {
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.CRABULON_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.CRABULON_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.CRABULON_AMBIENT;
   }
}
