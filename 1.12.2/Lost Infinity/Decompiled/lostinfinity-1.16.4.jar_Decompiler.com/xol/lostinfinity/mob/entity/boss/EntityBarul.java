package xol.lostinfinity.mob.entity.boss;

import java.util.Iterator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.network.play.server.SPacketEntityVelocity;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.projectile.entity.EntityBarulChain;
import xol.lostinfinity.stone.EntityInfinityStone;
import xol.lostinfinity.util.data.CustomDamageResult;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityBarul extends EntityMultipleLives implements IMaxAttack {
   private boolean amAttackingNext = false;
   private BlockPos goalPos = null;
   private EntityBarulChain chain = null;
   private boolean hasPulled = false;
   private boolean hasMessaged = false;

   public EntityBarul(World worldIn) {
      super(worldIn);
      this.func_70105_a(3.5F, 8.0F);
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)5.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.5F);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)5000.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a((double)30.0F);
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         if (this.field_70170_p.field_73012_v.nextInt(5) != 0 || this.field_70170_p.field_72995_K) {
            CustomDamageResult result = IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 3);
            boolean stillAlive = !result.wasTargetKilled();
            if (stillAlive && result.didSuccessfulHit()) {
               int debuff = this.field_70146_Z.nextInt(5);
               switch (debuff) {
                  case 0:
                     this.func_70638_az().func_70690_d(new PotionEffect(PotionInit.VULNERABILITY, 100));
                     break;
                  case 1:
                     this.func_70638_az().func_70690_d(new PotionEffect(PotionInit.BLIGHTED, 100));
                     break;
                  case 2:
                     this.func_70638_az().func_70690_d(new PotionEffect(PotionInit.INTANGIBLE, 100));
                     break;
                  case 3:
                     this.func_70638_az().func_70690_d(new PotionEffect(PotionInit.NULLIFIED, 100));
                     break;
                  case 4:
                     this.func_70638_az().func_70690_d(new PotionEffect(PotionInit.ULTRAHEAVY, 100));
               }
            }

            return true;
         }

         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 3);
         entity.func_70024_g((double)0.0F, (double)2.0F, (double)0.0F);
         entity.field_70133_I = true;
         this.messagePlayers("Barul: UPPERCUT!");
      }

      return false;
   }

   private AxisAlignedBB getArenaAABB() {
      return new AxisAlignedBB(new BlockPos((double)-3.0F, (double)60.0F, (double)-149.0F), new BlockPos((double)52.0F, (double)85.0F, (double)-36.0F));
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      if (!this.field_70170_p.field_72995_K) {
         for(Entity proj : this.field_70170_p.func_72872_a(Entity.class, this.func_174813_aQ().func_72314_b((double)10.0F, (double)10.0F, (double)10.0F))) {
            if (proj instanceof EntityThrowable || proj instanceof EntityArrow || proj instanceof EntityFireball) {
               proj.func_70106_y();
               proj.func_184185_a(SoundInit.ITEM_AXIOMAVORUM, 1.0F, 0.5F + this.field_70146_Z.nextFloat());
               ((WorldServer)this.field_70170_p).func_175739_a(EnumParticleTypes.SWEEP_ATTACK, proj.field_70165_t, proj.field_70163_u, proj.field_70161_v, 2, ((double)-0.5F + this.field_70146_Z.nextDouble()) * (double)3.0F, 0.3, ((double)-0.5F + this.field_70146_Z.nextDouble()) * (double)3.0F, (double)0.15F, new int[0]);
            }
         }

         if (this.chain != null && !this.hasPulled && this.chain.getGrowth() >= 1.0F) {
            if (!this.hasMessaged) {
               this.messagePlayers("Barul: GET OVER HERE!");
               this.hasMessaged = true;
            }

            EntityPlayer target = this.chain.getTarget();
            if (target != null && this.chain.getStopPos() == null) {
               double dist = target.func_174791_d().func_72438_d(this.chain.func_174791_d());
               if (dist < (double)4.0F) {
                  this.hasPulled = true;
                  this.hasMessaged = false;
                  this.chain.func_70106_y();
                  this.chain = null;
                  IMaxAttack.dealMaxHealth(this, target, 3);
                  return;
               }

               Vec3d pullDir = this.chain.func_174791_d().func_178788_d(target.func_174791_d());
               pullDir = pullDir.func_72432_b();
               if (dist < (double)10.0F) {
                  target.func_70024_g(pullDir.field_72450_a / (double)10.0F, pullDir.field_72448_b / (double)10.0F + (double)0.01F, pullDir.field_72449_c / (double)10.0F);
               } else {
                  target.func_70024_g(pullDir.field_72450_a / (double)3.0F, pullDir.field_72448_b / (double)3.0F + (double)0.1F, pullDir.field_72449_c / (double)3.0F);
               }

               ((EntityPlayerMP)target).field_71135_a.func_147359_a(new SPacketEntityVelocity(target));
            }
         }

         if (this.field_70173_aa % 150 == 70) {
            this.hasPulled = false;
            if (this.chain != null) {
               this.chain.func_70106_y();
               this.chain = null;
            }

            EntityPlayer target = null;
            Iterator var8 = this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB()).iterator();
            if (var8.hasNext()) {
               EntityPlayer near_pl = (EntityPlayer)var8.next();
               target = near_pl;
            }

            if (target != null) {
               this.chain = new EntityBarulChain(this.field_70170_p);
               this.chain.setTarget(target);
               this.chain.setOwner(this);
               this.chain.func_70107_b(this.field_70165_t, this.field_70163_u + (double)(this.field_70131_O / 2.0F), this.field_70161_v);
               this.field_70170_p.func_72838_d(this.chain);
            }
         }
      }

   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.GENERIC_STYLE3_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.GENERIC_STYLE3_HURT;
   }

   protected SoundEvent func_184639_G() {
      return null;
   }

   protected int numberOfLives() {
      return 200;
   }

   protected void updateLifeAction() {
      int lifePercent = Math.round((float)(100 * (this.numberOfLives() - this.getLivesCount()) / this.numberOfLives()));
      this.messagePlayers(TextFmt.Gold + "Barul is at " + lifePercent + "% health.");
   }

   public void trueDeathAction() {
      if (!this.field_70170_p.field_72995_K) {
         if (this.chain != null) {
            this.chain.func_70106_y();
            this.chain = null;
         }

         EntityInfinityStone stone = new EntityInfinityStone(this.field_70170_p);
         stone.setStoneNum((byte)14);
         stone.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
         this.field_70170_p.func_72838_d(stone);
         this.func_145779_a(ItemInit.arenaCard, 1);
      }

   }

   protected void messagePlayers(String message) {
      for(EntityPlayer contender : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
         contender.func_145747_a(new TextComponentString(message));
      }

   }

   protected void soundPlayers(SoundEvent sound, float vol) {
      for(EntityPlayer contender : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
         this.field_70170_p.func_184133_a((EntityPlayer)null, contender.func_180425_c(), sound, SoundCategory.MASTER, vol, 0.9F + this.field_70146_Z.nextFloat() * 0.2F);
      }

   }

   protected boolean func_70692_ba() {
      return false;
   }
}
