package danger.orespawn;

import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.init.Blocks;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class EntityThrownRock extends EntityThrowable {
   private int rock_type = 0;
   private int myage = 0;
   private float my_rotation = 0.0F;

   public EntityThrownRock(World par1World) {
      super(par1World);
   }

   public EntityThrownRock(World par1World, int par2) {
      super(par1World);
   }

   public EntityThrownRock(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
   }

   public EntityThrownRock(World par1World, EntityLivingBase par2EntityLiving, int par3) {
      super(par1World, par2EntityLiving);
      this.rock_type = par3;
   }

   public EntityThrownRock(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_75682_a(20, 0);
   }

   public int getRockType() {
      return this.field_70180_af.func_75679_c(20);
   }

   public void setRockType(int par1) {
      if (this.field_70170_p != null) {
         if (!this.field_70170_p.field_72995_K) {
            this.rock_type = par1;
            this.field_70180_af.func_75692_b(20, par1);
         }
      }
   }

   protected void func_70184_a(MovingObjectPosition par1MovingObjectPosition) {
      if (!this.field_70128_L) {
         if (!this.field_70170_p.field_72995_K) {
            if (par1MovingObjectPosition.field_72308_g != null && this.func_85052_h() != null) {
               Entity e = par1MovingObjectPosition.field_72308_g;
               if (this.rock_type == 1 && e != this.func_85052_h()) {
                  e.func_70097_a(DamageSource.func_76365_a((EntityPlayer)this.func_85052_h()), 2.0F);
                  double ks = 0.1;
                  double inair = 0.025;
                  float f3 = (float)Math.atan2(e.field_70161_v - this.func_85052_h().field_70161_v, e.field_70165_t - this.func_85052_h().field_70165_t);
                  if (e.field_70128_L) {
                     inair *= (double)2.0F;
                  }

                  e.func_70024_g(Math.cos((double)f3) * ks, inair, Math.sin((double)f3) * ks);
               }

               if (this.rock_type == 2 && e != this.func_85052_h()) {
                  e.func_70097_a(DamageSource.func_76365_a((EntityPlayer)this.func_85052_h()), 5.0F);
                  double ks = 0.2;
                  double inair = 0.025;
                  float f3 = (float)Math.atan2(e.field_70161_v - this.func_85052_h().field_70161_v, e.field_70165_t - this.func_85052_h().field_70165_t);
                  if (e.field_70128_L) {
                     inair *= (double)2.0F;
                  }

                  e.func_70024_g(Math.cos((double)f3) * ks, inair, Math.sin((double)f3) * ks);
               }

               if (this.rock_type == 3 && e != this.func_85052_h()) {
                  e.func_70097_a(DamageSource.func_76365_a((EntityPlayer)this.func_85052_h()), 5.0F);
                  double ks = 0.2;
                  double inair = 0.025;
                  float f3 = (float)Math.atan2(e.field_70161_v - this.func_85052_h().field_70161_v, e.field_70165_t - this.func_85052_h().field_70165_t);
                  if (e.field_70128_L) {
                     inair *= (double)2.0F;
                  }

                  e.func_70024_g(Math.cos((double)f3) * ks, inair, Math.sin((double)f3) * ks);
                  e.func_70015_d(20);
               }

               if (this.rock_type == 4 && e != this.func_85052_h()) {
                  e.func_70097_a(DamageSource.func_76365_a((EntityPlayer)this.func_85052_h()), 5.0F);
                  double ks = 0.2;
                  double inair = 0.025;
                  float f3 = (float)Math.atan2(e.field_70161_v - this.func_85052_h().field_70161_v, e.field_70165_t - this.func_85052_h().field_70165_t);
                  if (e.field_70128_L) {
                     inair *= (double)2.0F;
                  }

                  e.func_70024_g(Math.cos((double)f3) * ks, inair, Math.sin((double)f3) * ks);
                  if (e instanceof EntityLivingBase) {
                     ((EntityLivingBase)e).func_70690_d(new PotionEffect(Potion.field_76436_u.field_76415_H, 100, 0));
                  }
               }

               if (this.rock_type == 5 && e != this.func_85052_h()) {
                  e.func_70097_a(DamageSource.func_76365_a((EntityPlayer)this.func_85052_h()), 10.0F);
                  double ks = 0.1;
                  double inair = 0.025;
                  float f3 = (float)Math.atan2(e.field_70161_v - this.func_85052_h().field_70161_v, e.field_70165_t - this.func_85052_h().field_70165_t);
                  if (e.field_70128_L) {
                     inair *= (double)2.0F;
                  }

                  e.func_70024_g(Math.cos((double)f3) * ks, inair, Math.sin((double)f3) * ks);
                  if (e instanceof EntityLivingBase) {
                     ((EntityLivingBase)e).func_70690_d(new PotionEffect(Potion.field_76421_d.field_76415_H, 100, 0));
                  }
               }

               if (this.rock_type == 6 && e != this.func_85052_h()) {
                  e.func_70097_a(DamageSource.func_76365_a((EntityPlayer)this.func_85052_h()), 20.0F);
                  double ks = 0.2;
                  double inair = 0.025;
                  float f3 = (float)Math.atan2(e.field_70161_v - this.func_85052_h().field_70161_v, e.field_70165_t - this.func_85052_h().field_70165_t);
                  if (e.field_70128_L) {
                     inair *= (double)2.0F;
                  }

                  e.func_70024_g(Math.cos((double)f3) * ks, inair, Math.sin((double)f3) * ks);
                  if (e instanceof EntityLivingBase) {
                     ((EntityLivingBase)e).func_70690_d(new PotionEffect(Potion.field_76437_t.field_76415_H, 100, 0));
                  }
               }

               if (this.rock_type == 7 && e != this.func_85052_h()) {
                  e.func_70097_a(DamageSource.func_76365_a((EntityPlayer)this.func_85052_h()), 40.0F);
                  double ks = 0.2;
                  double inair = 0.025;
                  float f3 = (float)Math.atan2(e.field_70161_v - this.func_85052_h().field_70161_v, e.field_70165_t - this.func_85052_h().field_70165_t);
                  if (e.field_70128_L) {
                     inair *= (double)2.0F;
                  }

                  e.func_70024_g(Math.cos((double)f3) * ks, inair, Math.sin((double)f3) * ks);
               }

               if (this.rock_type == 8 && e != this.func_85052_h()) {
                  e.func_70097_a(DamageSource.func_76365_a((EntityPlayer)this.func_85052_h()), 40.0F);
                  double ks = (double)0.5F;
                  double inair = 0.055;
                  float f3 = (float)Math.atan2(e.field_70161_v - this.func_85052_h().field_70161_v, e.field_70165_t - this.func_85052_h().field_70165_t);
                  if (e.field_70128_L) {
                     inair *= (double)2.0F;
                  }

                  e.func_70024_g(Math.cos((double)f3) * ks, inair, Math.sin((double)f3) * ks);
                  this.field_70170_p.func_72885_a((Entity)null, e.field_70165_t, e.field_70163_u + (double)0.25F, e.field_70161_v, 2.1F, true, this.field_70170_p.func_82736_K().func_82766_b("mobGriefing"));
               }

               if (this.rock_type == 9 && e != this.func_85052_h()) {
                  e.func_70097_a(DamageSource.func_76365_a((EntityPlayer)this.func_85052_h()), 150.0F);
                  double ks = 0.2;
                  double inair = 0.025;
                  float f3 = (float)Math.atan2(e.field_70161_v - this.func_85052_h().field_70161_v, e.field_70165_t - this.func_85052_h().field_70165_t);
                  if (e.field_70128_L) {
                     inair *= (double)2.0F;
                  }

                  e.func_70024_g(Math.cos((double)f3) * ks, inair, Math.sin((double)f3) * ks);
                  e.func_70015_d(50);
                  if (e instanceof EntityLivingBase) {
                     ((EntityLivingBase)e).func_70690_d(new PotionEffect(Potion.field_76437_t.field_76415_H, 100, 0));
                  }
               }

               if (this.rock_type == 10 && e != this.func_85052_h()) {
                  e.func_70097_a(DamageSource.func_76365_a((EntityPlayer)this.func_85052_h()), 150.0F);
                  double ks = 0.2;
                  double inair = 0.025;
                  float f3 = (float)Math.atan2(e.field_70161_v - this.func_85052_h().field_70161_v, e.field_70165_t - this.func_85052_h().field_70165_t);
                  if (e.field_70128_L) {
                     inair *= (double)2.0F;
                  }

                  e.func_70024_g(Math.cos((double)f3) * ks, inair, Math.sin((double)f3) * ks);
                  if (e instanceof EntityLivingBase) {
                     ((EntityLivingBase)e).func_70690_d(new PotionEffect(Potion.field_76436_u.field_76415_H, 200, 0));
                  }

                  if (e instanceof EntityLivingBase) {
                     ((EntityLivingBase)e).func_70690_d(new PotionEffect(Potion.field_76437_t.field_76415_H, 100, 0));
                  }
               }

               if (this.rock_type == 11 && e != this.func_85052_h()) {
                  e.func_70097_a(DamageSource.func_76365_a((EntityPlayer)this.func_85052_h()), 150.0F);
                  double ks = 0.2;
                  double inair = 0.025;
                  float f3 = (float)Math.atan2(e.field_70161_v - this.func_85052_h().field_70161_v, e.field_70165_t - this.func_85052_h().field_70165_t);
                  if (e.field_70128_L) {
                     inair *= (double)2.0F;
                  }

                  e.func_70024_g(Math.cos((double)f3) * ks, inair, Math.sin((double)f3) * ks);
                  if (e instanceof EntityLivingBase) {
                     ((EntityLivingBase)e).func_70690_d(new PotionEffect(Potion.field_76421_d.field_76415_H, 200, 0));
                  }

                  if (e instanceof EntityLivingBase) {
                     ((EntityLivingBase)e).func_70690_d(new PotionEffect(Potion.field_76437_t.field_76415_H, 100, 0));
                  }
               }

               if (this.rock_type == 12 && e != this.func_85052_h()) {
                  e.func_70097_a(DamageSource.func_76365_a((EntityPlayer)this.func_85052_h()), 250.0F);
                  double ks = 0.2;
                  double inair = 0.025;
                  float f3 = (float)Math.atan2(e.field_70161_v - this.func_85052_h().field_70161_v, e.field_70165_t - this.func_85052_h().field_70165_t);
                  if (e.field_70128_L) {
                     inair *= (double)2.0F;
                  }

                  e.func_70024_g(Math.cos((double)f3) * ks, inair, Math.sin((double)f3) * ks);
                  if (e instanceof EntityLivingBase) {
                     ((EntityLivingBase)e).func_70690_d(new PotionEffect(Potion.field_76437_t.field_76415_H, 100, 0));
                  }

                  this.field_70170_p.func_72885_a((Entity)null, e.field_70165_t, e.field_70163_u + (double)0.25F, e.field_70161_v, 5.1F, true, this.field_70170_p.func_82736_K().func_82766_b("mobGriefing"));
               }
            } else if (this.rock_type != 0) {
               int played = 0;
               int x = par1MovingObjectPosition.field_72311_b;
               int y = par1MovingObjectPosition.field_72312_c;
               int z = par1MovingObjectPosition.field_72309_d;

               for(int i = -1; i <= 1; ++i) {
                  for(int j = -1; j <= 1; ++j) {
                     for(int k = -1; k <= 1; ++k) {
                        Block bid = this.field_70170_p.func_147439_a(x + i, y + j, z + k);
                        if (bid == Blocks.field_150359_w || bid == Blocks.field_150410_aZ || bid == Blocks.field_150359_w) {
                           if (!this.field_70170_p.field_72995_K) {
                              this.field_70170_p.func_147449_b(x + i, y + j, z + k, Blocks.field_150350_a);
                           }

                           if (played == 0) {
                              this.field_70170_p.func_72908_a((double)x, (double)y, (double)z, "orespawn:glassdead", 1.0F, 1.0F);
                              ++played;
                           }
                        }
                     }
                  }
               }

               if (!this.field_70170_p.field_72995_K) {
                  if (this.rock_type == 1) {
                     this.func_145779_a(OreSpawnMain.MySmallRock, 1);
                  }

                  if (this.rock_type == 2) {
                     this.func_145779_a(OreSpawnMain.MyRock, 1);
                  }

                  if (this.rock_type == 3) {
                     this.func_145779_a(OreSpawnMain.MyRedRock, 1);
                  }

                  if (this.rock_type == 4) {
                     this.func_145779_a(OreSpawnMain.MyGreenRock, 1);
                  }

                  if (this.rock_type == 5) {
                     this.func_145779_a(OreSpawnMain.MyBlueRock, 1);
                  }

                  if (this.rock_type == 6) {
                     this.func_145779_a(OreSpawnMain.MyPurpleRock, 1);
                  }

                  if (this.rock_type == 7) {
                     this.func_145779_a(OreSpawnMain.MySpikeyRock, 1);
                  }

                  if (this.rock_type == 8) {
                     this.func_145779_a(OreSpawnMain.MyTNTRock, 1);
                  }

                  if (this.rock_type == 9) {
                     this.func_145779_a(OreSpawnMain.MyCrystalRedRock, 1);
                  }

                  if (this.rock_type == 10) {
                     this.func_145779_a(OreSpawnMain.MyCrystalGreenRock, 1);
                  }

                  if (this.rock_type == 11) {
                     this.func_145779_a(OreSpawnMain.MyCrystalBlueRock, 1);
                  }

                  if (this.rock_type == 12) {
                     this.func_145779_a(OreSpawnMain.MyCrystalTNTRock, 1);
                  }
               }
            }

            this.func_70106_y();
         }
      }
   }

   public void func_70071_h_() {
      int x = (int)this.field_70165_t;
      int y = (int)this.field_70163_u;
      int z = (int)this.field_70161_v;
      super.func_70071_h_();
      this.my_rotation += 30.0F;
      this.my_rotation %= 360.0F;
      this.field_70125_A = this.field_70127_C = this.my_rotation;
      ++this.myage;
      if (this.myage > 1000) {
         this.func_70106_y();
      }

      if (this.field_70170_p.field_72995_K) {
         this.rock_type = this.getRockType();
      } else {
         this.setRockType(this.rock_type);
      }

      Block bid = this.field_70170_p.func_147439_a(x, y, z);
      if (bid == Blocks.field_150355_j && this.field_70181_x < (double)-0.15F && this.field_70181_x > (double)-0.55F && (float)(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y) > 0.5F) {
         this.field_70181_x = -(this.field_70181_x * (double)3.0F / (double)4.0F);
         this.field_70159_w = this.field_70159_w * (double)3.0F / (double)4.0F;
         this.field_70179_y = this.field_70179_y * (double)3.0F / (double)4.0F;
      }

   }
}
