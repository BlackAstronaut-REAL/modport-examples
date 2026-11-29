package xol.lostinfinity.projectile.entity;

import java.util.ArrayList;
import java.util.Arrays;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.base.EntityMultipleLives;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityMiniChakram extends EntityBaseThrowable {
   private boolean rebound = false;
   private double speed = 0.1;
   private ArrayList<Entity> entitiesHit = null;
   private boolean returned = false;
   private boolean master = false;

   public EntityMiniChakram(World par1World) {
      super(par1World);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntityMiniChakram(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntityMiniChakram(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
      this.func_70105_a(0.75F, 0.75F);
   }

   public void setMaster() {
      this.master = true;
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (this.entitiesHit == null) {
            this.entitiesHit = new ArrayList();
         }

         if (result.field_72308_g != null && this.func_85052_h() != null) {
            EntityLivingBase thrower = this.func_85052_h();
            if (!result.field_72308_g.equals(thrower) && result.field_72308_g instanceof EntityLivingBase && !this.entitiesHit.contains(result.field_72308_g)) {
               if (!IMaxAttack.dealTrueDamage(this, (EntityLivingBase)result.field_72308_g, ((EntityLivingBase)result.field_72308_g).func_110138_aP() * 0.75F, Arrays.asList("Darkborn")).wasTargetKilled() && result.field_72308_g instanceof EntityMultipleLives) {
                  EntityMultipleLives lifer = (EntityMultipleLives)result.field_72308_g;
                  lifer.takeawayNumLives(5);
               }

               this.entitiesHit.add(result.field_72308_g);
               ((WorldServer)this.field_70170_p).func_175739_a(EnumParticleTypes.SWEEP_ATTACK, this.field_70165_t, this.field_70163_u, this.field_70161_v, 5, (double)-0.5F + this.field_70146_Z.nextDouble(), 0.3, (double)-0.5F + this.field_70146_Z.nextDouble(), (double)0.15F, new int[0]);
               this.field_70170_p.func_184133_a((EntityPlayer)null, result.field_72308_g.func_180425_c(), SoundInit.MAGIC_WEAPON_14, SoundCategory.PLAYERS, 1.5F, 0.8F + 0.4F * this.field_70146_Z.nextFloat());
               this.field_70170_p.func_184133_a((EntityPlayer)null, result.field_72308_g.func_180425_c(), SoundInit.GENERIC_SLICE, SoundCategory.PLAYERS, 1.5F, 0.5F + 0.4F * this.field_70146_Z.nextFloat());
            } else if (result.field_72308_g.equals(thrower) && thrower instanceof EntityPlayer && !this.returned) {
               if (this.master) {
                  EntityPlayer player = (EntityPlayer)thrower;
                  boolean found = false;

                  for(int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
                     ItemStack playerStack = player.field_71071_by.func_70301_a(i);
                     if (playerStack.func_77973_b() == ItemInit.ionicChakram) {
                        playerStack.func_77978_p().func_74768_a("empty_data", 0);
                        player.field_71071_by.func_70299_a(i, playerStack);
                        found = true;
                        break;
                     }
                  }

                  if (!found) {
                     player.field_71071_by.func_70441_a(new ItemStack(ItemInit.ionicChakram));
                  }

                  this.returned = true;
               }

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
               Vec3d dir = thrower.func_174791_d().func_178787_e(new Vec3d((double)0.0F, 0.2, (double)0.0F)).func_178788_d(this.func_174791_d());
               if (dir.func_72433_c() < (double)3.5F && thrower instanceof EntityPlayer && !this.field_70128_L && !this.returned) {
                  if (this.master) {
                     EntityPlayer player = (EntityPlayer)thrower;
                     boolean found = false;

                     for(int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
                        ItemStack playerStack = player.field_71071_by.func_70301_a(i);
                        if (playerStack.func_77973_b() == ItemInit.ionicChakram) {
                           playerStack.func_77978_p().func_74768_a("empty_data", 0);
                           player.field_71071_by.func_70299_a(i, playerStack);
                           found = true;
                           break;
                        }
                     }

                     if (!found) {
                        player.field_71071_by.func_70441_a(new ItemStack(ItemInit.ionicChakram));
                     }

                     this.returned = true;
                  }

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
         this.field_70170_p.func_175688_a(ParticleInit.GENERIC_DOT_YELLOW, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.25F * ((double)-0.5F + this.field_70146_Z.nextDouble()), (double)0.0F, (double)0.25F * ((double)-0.5F + this.field_70146_Z.nextDouble()), new int[0]);
      }

   }

   protected float func_70185_h() {
      return 0.0F;
   }
}
