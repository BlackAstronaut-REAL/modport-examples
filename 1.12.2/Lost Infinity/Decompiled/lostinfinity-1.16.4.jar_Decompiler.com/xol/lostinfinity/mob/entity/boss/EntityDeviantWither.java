package xol.lostinfinity.mob.entity.boss;

import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.projectile.entity.EntityWitherBomb;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityDeviantWither extends EntityMultipleLives implements IMaxAttack {
   private BlockPos move_towards = null;

   public EntityDeviantWither(World worldIn) {
      super(worldIn);
      this.func_70105_a(5.0F, 7.5F);
      this.func_189654_d(true);
   }

   protected void func_184651_r() {
      this.field_70714_bg.func_75776_a(8, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)15000.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)3.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.3);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.field_70143_R = -1.0F;
      if (this.move_towards != null && this.func_70011_f((double)this.move_towards.func_177958_n(), (double)this.move_towards.func_177956_o(), (double)this.move_towards.func_177952_p()) > (double)1.0F && this.field_70159_w > (double)-0.7F && this.field_70159_w < (double)0.7F && this.field_70179_y > (double)-0.7F && this.field_70179_y < (double)0.7F) {
         this.func_70024_g(((double)this.move_towards.func_177958_n() - this.field_70165_t) * 0.03, ((double)this.move_towards.func_177956_o() - this.field_70163_u) * 0.02, ((double)this.move_towards.func_177952_p() - this.field_70161_v) * 0.03);
         this.field_70133_I = true;
      }

      this.field_70177_z += 2.0F;
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70173_aa % 3 == 0) {
            this.scanArenaProjectiles();
         }

         int remainder = this.field_70173_aa % this.getTickOffset();
         if (remainder % 50 == 0) {
            this.findNewMove();
         }

         if (remainder == 30) {
            this.releaseWitherlings();
         }

         if (remainder >= 75 && remainder <= 100) {
            if (remainder % 5 == 0) {
               this.fireAttack(2.0F);
            }
         } else if (remainder == 50) {
            this.func_184185_a(SoundInit.DEVIANT_WITHER_ROAR, 1.0F, 0.7F + 0.6F * this.field_70146_Z.nextFloat());
            this.messagePlayers(TextFmt.getFormatting(TextFmt.Italic, TextFmt.Red) + "ROAAAAAAR", SoundInit.DEVIANT_WITHER_ROAR);
         } else if (remainder % 40 == 0) {
            this.fireAttack(1.0F);
         }
      }

   }

   private void scanArenaProjectiles() {
      for(Entity proj : this.field_70170_p.func_72872_a(Entity.class, this.getArenaAABB())) {
         if ((proj instanceof EntityThrowable || proj instanceof EntityArrow || proj instanceof EntityFireball) && !(proj instanceof EntityWitherBomb)) {
            this.field_70170_p.func_72876_a((Entity)null, proj.field_70165_t, proj.field_70163_u, proj.field_70161_v, 2.0F, false);

            for(EntityPlayer target : this.field_70170_p.func_72872_a(EntityPlayer.class, this.func_174813_aQ().func_72314_b((double)10.0F, (double)10.0F, (double)10.0F))) {
               IMaxAttack.dealMaxHealth(this, target, 4);
            }

            proj.func_70106_y();
            ((WorldServer)this.field_70170_p).func_175739_a(EnumParticleTypes.SWEEP_ATTACK, proj.field_70165_t, proj.field_70163_u, proj.field_70161_v, 2, ((double)-0.5F + this.field_70146_Z.nextDouble()) * (double)3.0F, 0.3, ((double)-0.5F + this.field_70146_Z.nextDouble()) * (double)3.0F, (double)0.15F, new int[0]);
         }
      }

   }

   private void findNewMove() {
      AxisAlignedBB aabb = this.getArenaAABB();
      int length = (int)Math.round(aabb.field_72336_d - aabb.field_72340_a) - 6;
      int width = (int)Math.round(aabb.field_72334_f - aabb.field_72339_c) - 6;
      this.move_towards = new BlockPos(aabb.field_72340_a + (double)3.0F + (double)this.field_70146_Z.nextInt(length), aabb.field_72338_b + (double)this.field_70146_Z.nextInt(getMaxFly()), aabb.field_72339_c + (double)3.0F + (double)this.field_70146_Z.nextInt(width));
   }

   private void releaseWitherlings() {
      int skullnum = 0;

      for(EntityWitherSkullling skulling : this.field_70170_p.func_72872_a(EntityWitherSkullling.class, this.getArenaAABB())) {
         ++skullnum;
      }

      if (skullnum < 8) {
         int count = 1 + this.field_70146_Z.nextInt(2);

         for(int i = 0; i < count; ++i) {
            EntityWitherSkullling skull = new EntityWitherSkullling(this.field_70170_p);
            skull.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            this.field_70170_p.func_72838_d(skull);
         }
      }

   }

   private void fireAttack(float velo) {
      boolean did_shot = false;

      for(EntityPlayer near_pl : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
         if (!near_pl.func_184812_l_() && !this.field_70170_p.field_72995_K) {
            Vec3d vec3d = this.func_70676_i(1.0F);
            double makeX = (this.func_174813_aQ().field_72340_a + this.func_174813_aQ().field_72336_d) / (double)2.0F;
            double makeY = this.field_70163_u + (double)(this.field_70131_O / 2.0F) + (double)0.5F;
            double makeZ = (this.func_174813_aQ().field_72339_c + this.func_174813_aQ().field_72334_f) / (double)2.0F;
            double d2 = near_pl.field_70165_t - makeX;
            double d3 = near_pl.func_174813_aQ().field_72338_b + (double)(near_pl.field_70131_O / 2.0F) - makeY;
            double d4 = near_pl.field_70161_v - makeZ;
            EntityWitherBomb shot = new EntityWitherBomb(this.field_70170_p);
            shot.field_70165_t = makeX;
            shot.field_70163_u = makeY;
            shot.field_70161_v = makeZ;
            shot.func_70186_c(d2, d3, d4, velo, 0.0F);
            shot.setThrower(this);
            this.field_70170_p.func_72838_d(shot);
            did_shot = true;
         }
      }

      if (did_shot) {
         this.func_184185_a(SoundEvents.field_187606_E, 2.0F, 0.5F + this.field_70146_Z.nextFloat());
      }

   }

   private AxisAlignedBB getArenaAABB() {
      return new AxisAlignedBB(new BlockPos((double)958.0F, (double)60.0F, (double)877.0F), new BlockPos((double)1012.0F, (double)82.0F, (double)924.0F));
   }

   protected void updateLifeAction() {
      int lifePercent = Math.round((float)(100 * (this.numberOfLives() - this.getLivesCount()) / this.numberOfLives()));
      this.messagePlayers(TextFmt.Gold + "The Deviant Wither is at " + lifePercent + "% health.", (SoundEvent)null);
   }

   private static int getMaxFly() {
      return 15;
   }

   protected int numberOfLives() {
      return 40;
   }

   private int getTickOffset() {
      if (this.getLivesCount() < 15) {
         return 300;
      } else {
         return this.getLivesCount() < 30 ? 200 : 100;
      }
   }

   protected void messagePlayers(String message, SoundEvent sound) {
      for(EntityPlayer contender : this.field_70170_p.func_72872_a(EntityPlayer.class, this.getArenaAABB())) {
         contender.func_145747_a(new TextComponentString(message));
         if (sound != null) {
            this.field_70170_p.func_184133_a((EntityPlayer)null, contender.func_180425_c(), sound, SoundCategory.MASTER, 1.5F, 1.0F);
         }
      }

   }

   protected SoundEvent func_184615_bR() {
      return SoundEvents.field_187849_gA;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundEvents.field_187851_gB;
   }

   protected SoundEvent func_184639_G() {
      return null;
   }

   protected ResourceLocation func_184647_J() {
      return this.onFinalLife() ? LootTableRegistry.ENTITIES_DEVIANT_WITHER : null;
   }
}
