package xol.lostinfinity.mob.entity.boss;

import java.util.Iterator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.mob.entity.misc.EntityThunderBomb;
import xol.lostinfinity.stone.EntityInfinityStone;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityThundyron extends EntityMultipleLives implements IMaxAttack {
   private int thunderOrb = 0;
   private float thunderAlph = 0.0F;
   private boolean amAttackingNext = false;
   private BlockPos goalPos = null;
   private int graceHit = 0;

   public EntityThundyron(World worldIn) {
      super(worldIn);
      this.func_70105_a(3.5F, 6.0F);
      this.func_189654_d(true);
   }

   protected void func_184651_r() {
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.32);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)5000.0F);
   }

   protected void func_82167_n(Entity entityIn) {
      if (entityIn instanceof EntityPlayer) {
         EntityPlayer play = (EntityPlayer)entityIn;
         if (!play.func_184812_l_() && this.graceHit == 0) {
            IMaxAttack.dealMaxHealth(this, play, 3);
            this.graceHit = 10;
            this.field_70170_p.func_184133_a((EntityPlayer)null, play.func_180425_c(), SoundInit.ELECTRIC_SHOCK, SoundCategory.HOSTILE, 0.75F, 0.75F + 0.5F * this.field_70146_Z.nextFloat());
         }
      }

      entityIn.func_70108_f(this);
   }

   private AxisAlignedBB getArenaAABB() {
      return new AxisAlignedBB(new BlockPos((double)-3.0F, (double)60.0F, (double)-149.0F), new BlockPos((double)52.0F, (double)85.0F, (double)-36.0F));
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      if (!this.field_70170_p.field_72995_K) {
         if (this.graceHit > 0) {
            --this.graceHit;
         }

         if (this.field_70173_aa % 80 == 0) {
            this.findNewMove();
         } else if (this.goalPos != null && this.func_70011_f((double)this.goalPos.func_177958_n(), (double)this.goalPos.func_177956_o(), (double)this.goalPos.func_177952_p()) > (double)1.0F && this.field_70159_w > (double)-0.7F && this.field_70159_w < (double)0.7F && this.field_70179_y > (double)-0.7F && this.field_70179_y < (double)0.7F) {
            this.func_70024_g(((double)this.goalPos.func_177958_n() - this.field_70165_t) * 0.03, ((double)this.goalPos.func_177956_o() - this.field_70163_u) * 0.02, ((double)this.goalPos.func_177952_p() - this.field_70161_v) * 0.03);
            this.field_70133_I = true;
         }

         int bombTimer = this.field_70173_aa % 600;
         boolean lowHealth = this.getLivesCount() > 75;
         if (bombTimer == 160) {
            this.messagePlayers(TextFmt.Aqua + "RAIN... OF... BOMBS...");
         } else if (bombTimer >= 200 && bombTimer < (lowHealth ? 560 : 400) && this.field_70173_aa % (lowHealth ? 2 : 4) == 0) {
            this.dropBomb();
         }
      } else {
         int ticksRemainder = this.field_70173_aa % 15;
         if (ticksRemainder == 0) {
            this.thunderOrb = this.field_70146_Z.nextInt(3);
         }

         if (ticksRemainder < 5) {
            this.thunderAlph += 0.18F;
         } else if (ticksRemainder < 10) {
            this.thunderAlph -= 0.18F;
         }
      }

   }

   private void dropBomb() {
      BlockPos bombPos = this.posInArena();
      if (this.field_70170_p.func_175623_d(bombPos)) {
         EntityThunderBomb bomb = new EntityThunderBomb(this.field_70170_p);
         bomb.func_70107_b((double)bombPos.func_177958_n(), (double)bombPos.func_177956_o(), (double)bombPos.func_177952_p());
         this.field_70170_p.func_72838_d(bomb);
      }

   }

   private BlockPos posInArena() {
      AxisAlignedBB aabb = this.getArenaAABB();
      int length = (int)Math.round(aabb.field_72336_d - aabb.field_72340_a) - 6;
      int width = (int)Math.round(aabb.field_72334_f - aabb.field_72339_c) - 6;
      return new BlockPos(aabb.field_72340_a + (double)3.0F + (double)this.field_70146_Z.nextInt(length), aabb.field_72338_b + (double)this.field_70146_Z.nextInt(20), aabb.field_72339_c + (double)3.0F + (double)this.field_70146_Z.nextInt(width));
   }

   private void findNewMove() {
      if (this.amAttackingNext) {
         Iterator var1 = this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB()).iterator();
         if (var1.hasNext()) {
            EntityPlayer near_pl = (EntityPlayer)var1.next();
            this.goalPos = near_pl.func_180425_c();
         }

         this.amAttackingNext = false;
      } else {
         this.goalPos = this.posInArena();
         this.amAttackingNext = true;
      }

   }

   public float getThunderAlpha() {
      return this.thunderAlph;
   }

   public int getThunderOrb() {
      return this.thunderOrb;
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
      return 150;
   }

   protected void updateLifeAction() {
      int lifePercent = Math.round((float)(100 * (this.numberOfLives() - this.getLivesCount()) / this.numberOfLives()));
      this.messagePlayers(TextFmt.Gold + "Thundyron is at " + lifePercent + "% health.");
   }

   public void trueDeathAction() {
      if (!this.field_70170_p.field_72995_K) {
         EntityInfinityStone stone = new EntityInfinityStone(this.field_70170_p);
         stone.setStoneNum((byte)12);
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
