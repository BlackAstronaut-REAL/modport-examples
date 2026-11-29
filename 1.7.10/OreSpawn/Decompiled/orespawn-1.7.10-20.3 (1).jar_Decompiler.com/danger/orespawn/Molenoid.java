package danger.orespawn;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMoveThroughVillage;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;

public class Molenoid extends EntityMob {
   private GenericTargetSorter TargetSorter = null;
   private float moveSpeed = 0.35F;

   public Molenoid(World par1World) {
      super(par1World);
      this.func_70105_a(3.9F, 2.6F);
      this.func_70661_as().func_75491_a(true);
      this.field_70728_aV = 40;
      this.field_70174_ab = 100;
      this.TargetSorter = new GenericTargetSorter(this);
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(1, new EntityAIMoveThroughVillage(this, (double)1.0F, false));
      this.field_70714_bg.func_75776_a(2, new MyEntityAIWanderALot(this, 16, (double)1.0F));
      this.field_70714_bg.func_75776_a(3, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
      this.field_70714_bg.func_75776_a(4, new EntityAILookIdle(this));
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, false));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)OreSpawnMain.Molenoid_stats.attack);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_75682_a(20, (byte)0);
   }

   protected boolean func_70692_ba() {
      return !this.func_104002_bU();
   }

   public void func_70071_h_() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70071_h_();
   }

   public int mygetMaxHealth() {
      return OreSpawnMain.Molenoid_stats.health;
   }

   public int func_70658_aO() {
      return OreSpawnMain.Molenoid_stats.defense;
   }

   protected boolean func_70650_aV() {
      return true;
   }

   public void func_70636_d() {
      super.func_70636_d();
   }

   protected String func_70639_aQ() {
      return this.field_70146_Z.nextInt(3) == 0 ? "orespawn:molenoid_living" : null;
   }

   protected String func_70621_aR() {
      return "orespawn:molenoid_hit";
   }

   protected String func_70673_aS() {
      return "orespawn:molenoid_death";
   }

   protected float func_70599_aP() {
      return 1.1F;
   }

   protected float func_70647_i() {
      return 1.0F;
   }

   protected Item func_146068_u() {
      return Items.field_151082_bd;
   }

   private void dropItemRand(Item index, int par1) {
      EntityItem var3 = new EntityItem(this.field_70170_p, this.field_70165_t + (double)OreSpawnMain.OreSpawnRand.nextInt(4) - (double)OreSpawnMain.OreSpawnRand.nextInt(4), this.field_70163_u + (double)1.0F, this.field_70161_v + (double)OreSpawnMain.OreSpawnRand.nextInt(4) - (double)OreSpawnMain.OreSpawnRand.nextInt(4), new ItemStack(index, par1, 0));
      this.field_70170_p.func_72838_d(var3);
   }

   protected void func_70628_a(boolean par1, int par2) {
      this.dropItemRand(OreSpawnMain.MolenoidNose, 1);
      this.dropItemRand(Items.field_151160_bD, 1);

      for(int var4 = 0; var4 < 10; ++var4) {
         this.dropItemRand(Items.field_151074_bl, 1);
      }

      for(int var41 = 0; var41 < 6; ++var41) {
         this.dropItemRand(Items.field_151082_bd, 1);
      }

   }

   public void initCreature() {
   }

   public boolean func_70085_c(EntityPlayer par1EntityPlayer) {
      return false;
   }

   public boolean func_70097_a(DamageSource par1DamageSource, float par2) {
      return par1DamageSource.func_76355_l().equals("inWall") ? false : super.func_70097_a(par1DamageSource, par2);
   }

   public boolean func_70652_k(Entity par1Entity) {
      if (!super.func_70652_k(par1Entity)) {
         return false;
      } else {
         if (par1Entity != null && par1Entity instanceof EntityLivingBase) {
            double ks = 0.8;
            double inair = 0.1;
            float f3 = (float)Math.atan2(par1Entity.field_70161_v - this.field_70161_v, par1Entity.field_70165_t - this.field_70165_t);
            if (par1Entity.field_70128_L || par1Entity instanceof EntityPlayer) {
               inair *= (double)2.0F;
            }

            par1Entity.func_70024_g(Math.cos((double)f3) * ks, inair, Math.sin((double)f3) * ks);
         }

         return true;
      }
   }

   protected void func_70619_bc() {
      EntityLivingBase e = null;
      if (!this.field_70128_L) {
         super.func_70619_bc();
         if (this.field_70170_p.field_73012_v.nextInt(4) == 0) {
            e = this.findSomethingToAttack();
            if (e != null) {
               this.func_70625_a(e, 10.0F, 10.0F);
               if (this.func_70068_e(e) < (double)((6.0F + e.field_70130_N / 2.0F) * (6.0F + e.field_70130_N / 2.0F))) {
                  this.setAttacking(1);
                  if (!(this.func_70068_e(e) < (double)16.0F) || this.field_70170_p.field_73012_v.nextInt(4) != 0 && this.field_70170_p.field_73012_v.nextInt(5) != 1) {
                     if (OreSpawnMain.PlayNicely == 0) {
                        int j = 1 + this.field_70170_p.field_73012_v.nextInt(4);

                        for(int k = 0; k < j; ++k) {
                           double dx = e.field_70165_t;
                           double dz = e.field_70161_v;
                           dx += (double)(this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) * (double)2.0F;
                           dz += (double)(this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) * (double)2.0F;

                           for(int i = 4; i > -3; --i) {
                              if (this.field_70170_p.func_147439_a((int)dx, (int)e.field_70163_u + i + 1, (int)dz) == Blocks.field_150350_a && this.field_70170_p.func_147439_a((int)dx, (int)e.field_70163_u + i, (int)dz) != Blocks.field_150350_a) {
                                 this.field_70170_p.func_147449_b((int)dx, (int)e.field_70163_u + i + 1, (int)dz, OreSpawnMain.MyMoleDirtBlock);
                                 break;
                              }
                           }
                        }
                     }
                  } else {
                     this.func_70652_k(e);
                  }
               } else {
                  this.func_70661_as().func_75497_a(e, (double)1.25F);
               }
            } else {
               this.setAttacking(0);
            }
         }

         if (!this.field_70170_p.field_72995_K) {
            if (this.field_70170_p.field_73012_v.nextInt(2) == 0) {
               double spd = (double)0.0F;
               spd = this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y;
               spd = Math.sqrt(spd);
               if (spd > (double)this.moveSpeed) {
                  spd = (double)this.moveSpeed;
               }

               int odds = (int)((double)100.0F * spd / (double)this.moveSpeed);
               if (odds > 0 && this.field_70170_p.field_73012_v.nextInt(100) < odds && OreSpawnMain.PlayNicely == 0) {
                  double dx = this.field_70165_t + (double)6.0F * Math.sin(Math.toRadians((double)this.field_70759_as));
                  double dz = this.field_70161_v - (double)6.0F * Math.cos(Math.toRadians((double)this.field_70759_as));
                  dx += (double)(this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) * (double)3.0F;
                  dz += (double)(this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) * (double)3.0F;

                  for(int i = 4; i > -4; --i) {
                     if (this.field_70170_p.func_147439_a((int)dx, (int)this.field_70163_u + i + 1, (int)dz) == Blocks.field_150350_a && this.field_70170_p.func_147439_a((int)dx, (int)this.field_70163_u + i, (int)dz) != Blocks.field_150350_a) {
                        this.field_70170_p.func_147449_b((int)dx, (int)this.field_70163_u + i + 1, (int)dz, OreSpawnMain.MyMoleDirtBlock);
                        break;
                     }
                  }
               }
            }

            double dx = this.field_70165_t - (double)3.0F * Math.sin(Math.toRadians((double)this.field_70759_as));
            double dz = this.field_70161_v + (double)3.0F * Math.cos(Math.toRadians((double)this.field_70759_as));
            dx += (double)(this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) * (double)3.0F;
            dz += (double)(this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) * (double)3.0F;
            int dir = 1;
            if (e != null) {
               if ((int)e.field_70163_u > (int)this.field_70163_u) {
                  dir = 2;
               }

               if ((int)e.field_70163_u < (int)this.field_70163_u) {
                  dir = 0;
               }
            }

            if (OreSpawnMain.PlayNicely == 0) {
               for(int i = dir; i < dir + 3; ++i) {
                  Block bid = this.field_70170_p.func_147439_a((int)dx, (int)this.field_70163_u + i, (int)dz);
                  if ((bid == Blocks.field_150346_d || bid == Blocks.field_150349_c || bid == Blocks.field_150351_n || bid == Blocks.field_150354_m || bid == Blocks.field_150362_t) && this.field_70170_p.func_82736_K().func_82766_b("mobGriefing")) {
                     this.field_70170_p.func_147449_b((int)dx, (int)this.field_70163_u + i, (int)dz, Blocks.field_150350_a);
                  }

                  if (bid == OreSpawnMain.MyMoleDirtBlock) {
                     this.field_70170_p.func_147449_b((int)dx, (int)this.field_70163_u + i, (int)dz, Blocks.field_150350_a);
                  }
               }
            }

         }
      }
   }

   private boolean isSuitableTarget(EntityLivingBase par1EntityLiving, boolean par2) {
      if (par1EntityLiving == null) {
         return false;
      } else if (par1EntityLiving == this) {
         return false;
      } else if (!par1EntityLiving.func_70089_S()) {
         return false;
      } else if (!this.MyCanSee(par1EntityLiving)) {
         return false;
      } else if (par1EntityLiving instanceof EntityPlayer) {
         EntityPlayer p = (EntityPlayer)par1EntityLiving;
         return !p.field_71075_bZ.field_75098_d;
      } else if (par1EntityLiving instanceof Molenoid) {
         return false;
      } else if (par1EntityLiving instanceof EntityMob) {
         return true;
      } else {
         MyUtils var10000 = OreSpawnMain.OreSpawnUtils;
         return MyUtils.isAttackableNonMob(par1EntityLiving);
      }
   }

   private EntityLivingBase findSomethingToAttack() {
      if (OreSpawnMain.PlayNicely != 0) {
         return null;
      } else {
         List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)12.0F, (double)6.0F, (double)12.0F));
         Collections.sort(var5, this.TargetSorter);
         Iterator var2 = var5.iterator();
         Entity var3 = null;
         EntityLivingBase var4 = null;

         while(var2.hasNext()) {
            var3 = (Entity)var2.next();
            var4 = (EntityLivingBase)var3;
            if (this.isSuitableTarget(var4, false)) {
               return var4;
            }
         }

         return null;
      }
   }

   public final int getAttacking() {
      return this.field_70180_af.func_75683_a(20);
   }

   public final void setAttacking(int par1) {
      this.field_70180_af.func_75692_b(20, (byte)par1);
   }

   public boolean func_70601_bi() {
      for(int k = -3; k < 3; ++k) {
         for(int j = -3; j < 3; ++j) {
            for(int i = 0; i < 5; ++i) {
               Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t + j, (int)this.field_70163_u + i, (int)this.field_70161_v + k);
               if (bid == Blocks.field_150474_ac) {
                  TileEntityMobSpawner tileentitymobspawner = null;
                  tileentitymobspawner = (TileEntityMobSpawner)this.field_70170_p.func_147438_o((int)this.field_70165_t + j, (int)this.field_70163_u + i, (int)this.field_70161_v + k);
                  String s = tileentitymobspawner.func_145881_a().func_98276_e();
                  if (s != null && s.equals("Molenoid")) {
                     return true;
                  }
               }
            }
         }
      }

      if (!this.func_70814_o()) {
         return false;
      } else if (this.field_70163_u < (double)50.0F) {
         return false;
      } else if (this.field_70170_p.func_72935_r()) {
         return false;
      } else {
         for(int var10 = -1; var10 < 1; ++var10) {
            for(int j = -1; j < 1; ++j) {
               for(int i = 1; i < 4; ++i) {
                  Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t + j, (int)this.field_70163_u + i, (int)this.field_70161_v + var10);
                  if (bid != Blocks.field_150350_a) {
                     return false;
                  }
               }
            }
         }

         Molenoid target = null;
         target = (Molenoid)this.field_70170_p.func_72857_a(Molenoid.class, this.field_70121_D.func_72314_b((double)16.0F, (double)8.0F, (double)16.0F), this);
         if (target != null) {
            return false;
         } else {
            return true;
         }
      }
   }

   public boolean MyCanSee(EntityLivingBase e) {
      double xzoff = (double)2.0F;
      int nblks = 10;
      double cx = this.field_70165_t - xzoff * Math.sin(Math.toRadians((double)this.field_70177_z));
      double cz = this.field_70161_v + xzoff * Math.cos(Math.toRadians((double)this.field_70177_z));
      float startx = (float)cx;
      float starty = (float)(this.field_70163_u + (double)1.0F);
      float startz = (float)cz;
      float dx = (float)((e.field_70165_t - (double)startx) / (double)10.0F);
      float dy = (float)((e.field_70163_u + (double)(e.field_70131_O / 2.0F) - (double)starty) / (double)10.0F);
      float dz = (float)((e.field_70161_v - (double)startz) / (double)10.0F);
      if ((double)Math.abs(dx) > (double)1.0F) {
         dy /= Math.abs(dx);
         dz /= Math.abs(dx);
         nblks = (int)((float)nblks * Math.abs(dx));
         if (dx > 1.0F) {
            dx = 1.0F;
         }

         if (dx < -1.0F) {
            dx = -1.0F;
         }
      }

      if ((double)Math.abs(dy) > (double)1.0F) {
         dx /= Math.abs(dy);
         dz /= Math.abs(dy);
         nblks = (int)((float)nblks * Math.abs(dy));
         if (dy > 1.0F) {
            dy = 1.0F;
         }

         if (dy < -1.0F) {
            dy = -1.0F;
         }
      }

      if ((double)Math.abs(dz) > (double)1.0F) {
         dy /= Math.abs(dz);
         dx /= Math.abs(dz);
         nblks = (int)((float)nblks * Math.abs(dz));
         if (dz > 1.0F) {
            dz = 1.0F;
         }

         if (dz < -1.0F) {
            dz = -1.0F;
         }
      }

      for(int i = 0; i < nblks; ++i) {
         startx += dx;
         starty += dy;
         startz += dz;
         Block bid = this.field_70170_p.func_147439_a((int)startx, (int)starty, (int)startz);
         if (bid != Blocks.field_150350_a && bid != OreSpawnMain.MyMoleDirtBlock && bid != Blocks.field_150346_d && bid != Blocks.field_150349_c && bid != Blocks.field_150329_H && bid != Blocks.field_150354_m && bid != Blocks.field_150351_n) {
            return false;
         }
      }

      return true;
   }
}
