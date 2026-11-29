package xol.lostinfinity.mob.entity.murk;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.PotionInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.ai.EntityAIFloatAttack;
import xol.lostinfinity.mob.entity.base.EntityFloatingBase;
import xol.lostinfinity.projectile.entity.EntityDoomBlast;
import xol.lostinfinity.projectile.entity.EntityDoomShot;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.load.LootTableRegistry;

public class EntityDoomsday extends EntityFloatingBase implements IMaxAttack {
   private ArrayList<EntityPlayer> targetList = new ArrayList();
   private Map<EntityPlayer, Vec3d> rootPositions = new HashMap();

   public EntityDoomsday(World worldIn) {
      super(worldIn);
      this.func_70105_a(3.0F, 7.0F);
      this.rawFlySpeed = 0.95F;
   }

   public boolean func_70652_k(Entity entity) {
      super.func_70652_k(entity);
      if (this.func_70638_az() != null) {
         IMaxAttack.dealMaxHealth(this, this.func_70638_az(), 2, Arrays.asList("Darkborn"));
         return true;
      } else {
         return false;
      }
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         if (this.field_70163_u > (double)110.0F) {
            this.field_70181_x = (double)-2.0F;
            this.field_70133_I = true;
         }

         int meteorRemain = this.field_70173_aa % 800;
         if (this.field_70173_aa % 5 == 0) {
            this.targetList.clear();
            int radius = 55;
            boolean fired = false;
            AxisAlignedBB pullBox = (new AxisAlignedBB(this.func_180425_c())).func_186662_g((double)radius);

            for(EntityPlayer entity : this.field_70170_p.func_72872_a(EntityPlayer.class, pullBox)) {
               if (!entity.func_184812_l_()) {
                  this.targetList.add(entity);
                  if (entity.func_70032_d(this) > (float)(radius - 5)) {
                     Vec3d dir = this.func_174791_d().func_178788_d(entity.func_174791_d());
                     dir = dir.func_72432_b();
                     entity.func_70024_g(dir.field_72450_a / (double)3.0F, dir.field_72448_b / (double)3.0F + (double)0.1F, dir.field_72449_c / (double)3.0F);
                     entity.field_70133_I = true;
                  } else {
                     if (this.field_70173_aa % 400 == 200) {
                        entity.func_70690_d(new PotionEffect(PotionInit.ULTRAHEAVY, 100, 2));
                     }

                     if (this.field_70173_aa % 20 == 0 || meteorRemain > 700 && this.field_70173_aa % 5 == 0) {
                        fired = true;
                        double makeX = (this.func_174813_aQ().field_72340_a + this.func_174813_aQ().field_72336_d) / (double)2.0F;
                        double makeY = this.field_70163_u + (double)(this.field_70131_O / 2.0F) + (double)0.5F;
                        double makeZ = (this.func_174813_aQ().field_72339_c + this.func_174813_aQ().field_72334_f) / (double)2.0F;
                        double d2 = entity.field_70165_t - makeX;
                        double d3 = entity.field_70163_u - makeY;
                        double d4 = entity.field_70161_v - makeZ;
                        EntityDoomBlast shot = new EntityDoomBlast(this.field_70170_p, this);
                        float speed = 1.5F;
                        shot.func_70186_c(d2, d3, d4, speed, 1.0F);
                        shot.setThrower(this);
                        this.field_70170_p.func_72838_d(shot);
                     }
                  }
               }
            }

            if (fired) {
               this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.DOOMSDAY_SPELL_2, SoundCategory.HOSTILE, 1.5F, 0.8F + this.field_70146_Z.nextFloat() * 0.4F);
            }
         }

         if (meteorRemain > 100 && meteorRemain < 500 && this.field_70173_aa % 2 == 0) {
            EntityDoomShot shot = new EntityDoomShot(this.field_70170_p, this.field_70165_t + this.getROD(60), this.field_70163_u + (double)50.0F, this.field_70161_v + this.getROD(60));
            shot.setThrower(this);
            shot.func_70186_c((double)0.0F, -0.15, (double)0.0F, 0.7F, 0.0F);
            this.field_70170_p.func_72838_d(shot);
            if (this.field_70146_Z.nextInt(10) == 0) {
               this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.DOOMSDAY_SPELL_1, SoundCategory.HOSTILE, 1.5F, 0.8F + this.field_70146_Z.nextFloat() * 0.4F);
            }
         }

         if (this.targetList.size() > 0) {
            int rootRemain = this.field_70173_aa % 600;
            if (rootRemain == 80) {
               this.rootPositions.clear();

               for(EntityPlayer targetPlayer : this.targetList) {
                  this.rootPositions.put(targetPlayer, targetPlayer.func_174791_d());
                  targetPlayer.func_145747_a(new TextComponentString(TextFmt.Light_Purple + "Stay put. Your efforts are futile!"));
               }
            }

            if (rootRemain > 80 && rootRemain < 200) {
               double pullSpeed = 0.4;
               if (this.rootPositions.size() > 0) {
                  for(Map.Entry<EntityPlayer, Vec3d> entry : this.rootPositions.entrySet()) {
                     EntityPlayer targetPlayer = (EntityPlayer)entry.getKey();
                     Vec3d rootPos = (Vec3d)entry.getValue();
                     double x = targetPlayer.field_70165_t;
                     double y = targetPlayer.field_70163_u;
                     double z = targetPlayer.field_70161_v;
                     double dist = rootPos.func_72438_d(targetPlayer.func_174791_d());
                     if (dist > (double)0.0F) {
                        double diffX = rootPos.field_72450_a - x;
                        double diffY = rootPos.field_72448_b - y;
                        double diffZ = rootPos.field_72449_c - z;
                        Vec3d dir = new Vec3d(diffX, diffY, diffZ);
                        dir.func_72432_b();
                        targetPlayer.field_70159_w = dir.field_72450_a * pullSpeed;
                        targetPlayer.field_70181_x = dir.field_72448_b * pullSpeed;
                        targetPlayer.field_70179_y = dir.field_72449_c * pullSpeed;
                        targetPlayer.field_70133_I = true;
                     }
                  }
               }
            }
         }

         if (this.func_70638_az() != null) {
            EntityLivingBase target = this.func_70638_az();
            this.func_70605_aq().func_75642_a(target.field_70165_t, target.field_70163_u, target.field_70161_v, (double)1.0F);
            if (target instanceof EntityPlayer && this.field_70173_aa % 200 == 130) {
               this.func_70634_a(target.field_70165_t, target.field_70163_u + (double)1.0F, target.field_70161_v);
               this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.DOOMSDAY_TELEPORT, SoundCategory.HOSTILE, 1.5F, 1.0F);
               target.func_145747_a(new TextComponentString(TextFmt.Dark_Blue + "You cannot escape the darkness."));
            }
         }
      }

   }

   public void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)5000.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.25F);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
   }

   protected SoundEvent func_184615_bR() {
      return SoundInit.DOOMSDAY_DEATH;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SoundInit.DOOMSDAY_HURT;
   }

   protected SoundEvent func_184639_G() {
      return SoundInit.DOOMSDAY_AMBIENT;
   }

   protected int numberOfLives() {
      return 100;
   }

   protected void updateLifeAction() {
      int lifePercent = Math.round((float)(100 * (this.numberOfLives() - this.getLivesCount()) / this.numberOfLives()));
      AxisAlignedBB pullBox = (new AxisAlignedBB(this.func_180425_c())).func_186662_g((double)45.0F);

      for(EntityPlayer entity : this.field_70170_p.func_72872_a(EntityPlayer.class, pullBox)) {
         entity.func_145747_a(new TextComponentString(TextFmt.Gold + "Doomsday is at " + lifePercent + "% health."));
      }

   }

   protected boolean func_70692_ba() {
      return false;
   }

   protected ResourceLocation func_184647_J() {
      return LootTableRegistry.ENTITIES_DOOMSDAY;
   }

   protected EntityAIFloatAttack createShootAI() {
      return null;
   }

   private double getROD(int multi) {
      return ((double)-0.5F + this.field_70146_Z.nextDouble()) * (double)multi;
   }
}
