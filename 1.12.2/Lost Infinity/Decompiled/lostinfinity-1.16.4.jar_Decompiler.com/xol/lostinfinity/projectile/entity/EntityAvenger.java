package xol.lostinfinity.projectile.entity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityImmaterial;
import xol.lostinfinity.util.PotionBasic;
import xol.lostinfinity.util.data.CustomDamageResult;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class EntityAvenger extends EntityBaseThrowable {
   private boolean rebound = false;
   private double speed = 0.1;
   private ArrayList<Entity> entitiesHit = null;
   private boolean returned = false;
   private static final double bounceRadius = (double)8.0F;

   public EntityAvenger(World par1World) {
      super(par1World);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntityAvenger(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntityAvenger(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
      this.func_70105_a(0.75F, 0.75F);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (this.entitiesHit == null) {
            this.entitiesHit = new ArrayList();
         }

         if (result.field_72308_g != null && this.func_85052_h() != null) {
            EntityLivingBase thrower = this.func_85052_h();
            if (!result.field_72308_g.equals(thrower) && result.field_72308_g instanceof EntityLivingBase && !this.entitiesHit.contains(result.field_72308_g)) {
               EntityLivingBase target = (EntityLivingBase)result.field_72308_g;
               float target_pre = target.func_110143_aJ();
               CustomDamageResult dr = IMaxAttack.dealTrueDamage(this, target, target.func_110138_aP() * 0.5F, Arrays.asList("Aquatic"));
               float damageDealt = dr.getDamageDealt();
               if (dr.didSuccessfulHit()) {
                  this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.SWING_HIT, SoundCategory.PLAYERS, 1.5F, 0.6F + this.field_70146_Z.nextFloat() * 0.4F);
                  boolean bounced = false;

                  for(EntityLivingBase entity : this.field_70170_p.func_72872_a(EntityLivingBase.class, (new AxisAlignedBB(this.func_180425_c())).func_186662_g((double)8.0F))) {
                     if (!entity.func_110124_au().equals(thrower.func_110124_au()) && !entity.func_110124_au().equals(target.func_110124_au()) && !(entity instanceof EntityImmaterial)) {
                        EntityAvengerLightning lightning = new EntityAvengerLightning(this.field_70170_p);
                        lightning.func_70107_b(thrower.field_70165_t, target.field_70163_u, target.field_70161_v);
                        lightning.setOrigin(target);
                        lightning.setTarget(entity);
                        this.field_70170_p.func_72838_d(lightning);
                        bounced = true;
                     }
                  }

                  if (bounced) {
                     this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.ELECTRIC_SHOCK, SoundCategory.PLAYERS, 1.5F, 0.6F + this.field_70146_Z.nextFloat() * 0.4F);
                  }
               }

               if (dr.wasTargetKilled()) {
                  this.killReward(this.func_85052_h());
               } else if (dr.didSuccessfulHit()) {
                  this.func_85052_h().func_70691_i(damageDealt);
               }

               this.entitiesHit.add(target);
               IParticleSpawner.spawnParticle((World)this.field_70170_p, 28, 0, target.field_70165_t, target.field_70163_u + (double)(target.field_70131_O / 2.0F), target.field_70161_v);
               ((WorldServer)this.field_70170_p).func_175739_a(EnumParticleTypes.SWEEP_ATTACK, this.field_70165_t, this.field_70163_u, this.field_70161_v, 5, (double)-0.5F + this.field_70146_Z.nextDouble(), 0.3, (double)-0.5F + this.field_70146_Z.nextDouble(), (double)0.15F, new int[0]);
            } else if (result.field_72308_g.equals(thrower) && thrower instanceof EntityPlayer && !this.returned) {
               EntityPlayer player = (EntityPlayer)thrower;
               boolean found = false;

               for(int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
                  ItemStack playerStack = player.field_71071_by.func_70301_a(i);
                  if (playerStack.func_77973_b() == ItemInit.avenger) {
                     playerStack.func_77978_p().func_74768_a("empty_data", 0);
                     player.field_71071_by.func_70299_a(i, playerStack);
                     found = true;
                     break;
                  }
               }

               if (!found) {
                  player.field_71071_by.func_70441_a(new ItemStack(ItemInit.avenger));
               }

               this.returned = true;
               this.func_70106_y();
            }
         }

         if (this.field_70192_c == null) {
            this.func_70106_y();
         }

         if (result.field_72308_g != null || this.field_70170_p.func_180495_p(result.func_178782_a()).func_185904_a().func_76230_c()) {
            this.rebound = true;
         }
      }

   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (!this.field_70170_p.field_72995_K) {
         if (this.rebound) {
            EntityLivingBase thrower = this.func_85052_h();
            if (thrower != null) {
               Vec3d dir = thrower.func_174791_d().func_178787_e(new Vec3d((double)0.0F, (double)thrower.field_70131_O / (double)1.5F, (double)0.0F)).func_178788_d(this.func_174791_d());
               if (dir.func_72433_c() < (double)3.5F && thrower instanceof EntityPlayer && !this.field_70128_L && !this.returned) {
                  boolean found = false;
                  EntityPlayer player = (EntityPlayer)thrower;

                  for(int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
                     ItemStack playerStack = player.field_71071_by.func_70301_a(i);
                     if (playerStack.func_77973_b() == ItemInit.avenger) {
                        playerStack.func_77978_p().func_74768_a("empty_data", 0);
                        player.field_71071_by.func_70299_a(i, playerStack);
                        found = true;
                        break;
                     }
                  }

                  if (!found) {
                     player.field_71071_by.func_70441_a(new ItemStack(ItemInit.avenger));
                  }

                  this.returned = true;
                  this.func_70106_y();
               }

               dir = dir.func_72432_b();
               this.field_70159_w = dir.field_72450_a * this.speed;
               this.field_70181_x = dir.field_72448_b * this.speed;
               this.field_70179_y = dir.field_72449_c * this.speed;
               if (this.speed < (double)1.5F) {
                  this.speed += 0.1;
               }

               this.field_70133_I = true;
            }
         } else {
            this.field_70159_w *= 0.96;
            this.field_70181_x *= 0.96;
            this.field_70179_y *= 0.96;
            this.field_70133_I = true;
            if (this.field_70173_aa > 40) {
               this.rebound = true;
            }
         }
      } else {
         this.field_70170_p.func_175688_a(ParticleInit.SPECTRAL, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.25F * ((double)-0.5F + this.field_70146_Z.nextDouble()), (double)0.0F, (double)0.25F * ((double)-0.5F + this.field_70146_Z.nextDouble()), new int[0]);
      }

   }

   protected float func_70185_h() {
      return 0.0F;
   }

   private void killReward(EntityLivingBase player) {
      List<PotionEffect> potionsToAdd = new ArrayList();

      for(Potion potion : (List)player.func_70651_bq().stream().map(PotionEffect::func_188419_a).collect(Collectors.toList())) {
         if (potion instanceof PotionBasic) {
            PotionBasic lost_potion = (PotionBasic)potion;
            PotionEffect scaledEffect = this.scalePotionEffect(player.func_70660_b(potion), lost_potion.negativeLostEffect());
            if (scaledEffect != null) {
               potionsToAdd.add(scaledEffect);
            }
         } else {
            PotionEffect scaledEffect = this.scalePotionEffect(player.func_70660_b(potion), potion.func_76398_f());
            if (scaledEffect != null) {
               potionsToAdd.add(scaledEffect);
            }
         }
      }

      player.func_70674_bp();

      for(PotionEffect pe : potionsToAdd) {
         player.func_70690_d(pe);
      }

      player.func_70691_i(player.func_110138_aP());
   }

   private PotionEffect scalePotionEffect(PotionEffect effect, boolean bad) {
      if (!bad) {
         return effect;
      } else {
         int level = effect.func_76458_c() - 1;
         int duration = effect.func_76459_b();
         return level >= 0 ? new PotionEffect(effect.func_188419_a(), duration, level) : null;
      }
   }
}
