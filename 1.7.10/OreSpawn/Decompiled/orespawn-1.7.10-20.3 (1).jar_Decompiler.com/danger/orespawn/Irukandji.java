package danger.orespawn;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;

public class Irukandji extends EntityMob {
   private GenericTargetSorter TargetSorter = null;
   private EntityLivingBase buddy = null;
   private float moveSpeed = 0.15F;
   private int closest = 99999;
   private int tx = 0;
   private int ty = 0;
   private int tz = 0;

   public Irukandji(World par1World) {
      super(par1World);
      this.func_70105_a(0.25F, 0.25F);
      this.func_70661_as().func_75491_a(false);
      this.field_70728_aV = 50;
      this.field_70174_ab = 1;
      this.field_70178_ae = false;
      this.TargetSorter = new GenericTargetSorter(this);
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(1, new MyEntityAIWander(this, 1.0F));
      this.field_70714_bg.func_75776_a(2, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
      this.field_70714_bg.func_75776_a(3, new EntityAILookIdle(this));
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, false));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)OreSpawnMain.Irukandji_stats.attack);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_75682_a(20, (byte)0);
   }

   protected boolean func_70692_ba() {
      return !this.func_104002_bU();
   }

   public boolean func_70648_aU() {
      return true;
   }

   public void func_70071_h_() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70071_h_();
   }

   public int mygetMaxHealth() {
      return OreSpawnMain.Irukandji_stats.health;
   }

   public int func_70658_aO() {
      return OreSpawnMain.Irukandji_stats.defense;
   }

   protected boolean func_70650_aV() {
      return true;
   }

   public void func_70636_d() {
      super.func_70636_d();
   }

   public int getAttackStrength(Entity par1Entity) {
      int var2 = 2;
      return var2;
   }

   protected String func_70639_aQ() {
      return null;
   }

   protected String func_70621_aR() {
      return "orespawn:little_splt";
   }

   protected String func_70673_aS() {
      return "orespawn:ratdead";
   }

   protected float func_70599_aP() {
      return 0.25F;
   }

   protected float func_70647_i() {
      return 2.0F;
   }

   protected Item func_146068_u() {
      return OreSpawnMain.MyIrukandji;
   }

   public void initCreature() {
   }

   public boolean func_70085_c(EntityPlayer par1EntityPlayer) {
      if (par1EntityPlayer != null && par1EntityPlayer.func_71045_bC() == null) {
         par1EntityPlayer.func_70097_a(DamageSource.func_76358_a(this), 200.0F);
      }

      return false;
   }

   public boolean func_70097_a(DamageSource par1DamageSource, float par2) {
      boolean ret = false;
      if (this.field_70128_L) {
         return false;
      } else {
         Entity e = par1DamageSource.func_76346_g();
         if (e != null && e instanceof EntityPlayer) {
            EntityPlayer p = (EntityPlayer)e;
            if (p.func_71045_bC() == null) {
               p.func_70097_a(DamageSource.func_76358_a(this), 200.0F);
               return false;
            }
         }

         if (e != null && e instanceof EntityLiving) {
            if (e instanceof Irukandji) {
               return false;
            }

            this.func_70624_b((EntityLiving)e);
            this.func_70784_b(e);
            this.func_70661_as().func_75497_a((EntityLiving)e, 1.2);
            ret = true;
         }

         ret = super.func_70097_a(par1DamageSource, par2);
         return ret;
      }
   }

   private boolean scan_it(int x, int y, int z, int dx, int dy, int dz) {
      int found = 0;

      for(int i = -dy; i <= dy; ++i) {
         for(int j = -dz; j <= dz; ++j) {
            Block bid = this.field_70170_p.func_147439_a(x + dx, y + i, z + j);
            if (bid == Blocks.field_150355_j || bid == Blocks.field_150358_i) {
               int d = dx * dx + j * j + i * i;
               if (d < this.closest) {
                  this.closest = d;
                  this.tx = x + dx;
                  this.ty = y + i;
                  this.tz = z + j;
                  ++found;
               }
            }

            bid = this.field_70170_p.func_147439_a(x - dx, y + i, z + j);
            if (bid == Blocks.field_150355_j || bid == Blocks.field_150358_i) {
               int d = dx * dx + j * j + i * i;
               if (d < this.closest) {
                  this.closest = d;
                  this.tx = x - dx;
                  this.ty = y + i;
                  this.tz = z + j;
                  ++found;
               }
            }
         }
      }

      for(int var12 = -dx; var12 <= dx; ++var12) {
         for(int j = -dz; j <= dz; ++j) {
            Block bid = this.field_70170_p.func_147439_a(x + var12, y + dy, z + j);
            if (bid == Blocks.field_150355_j || bid == Blocks.field_150358_i) {
               int d = dy * dy + j * j + var12 * var12;
               if (d < this.closest) {
                  this.closest = d;
                  this.tx = x + var12;
                  this.ty = y + dy;
                  this.tz = z + j;
                  ++found;
               }
            }

            bid = this.field_70170_p.func_147439_a(x + var12, y - dy, z + j);
            if (bid == Blocks.field_150355_j || bid == Blocks.field_150358_i) {
               int d = dy * dy + j * j + var12 * var12;
               if (d < this.closest) {
                  this.closest = d;
                  this.tx = x + var12;
                  this.ty = y - dy;
                  this.tz = z + j;
                  ++found;
               }
            }
         }
      }

      for(int var13 = -dx; var13 <= dx; ++var13) {
         for(int j = -dy; j <= dy; ++j) {
            Block bid = this.field_70170_p.func_147439_a(x + var13, y + j, z + dz);
            if (bid == Blocks.field_150355_j || bid == Blocks.field_150358_i) {
               int d = dz * dz + j * j + var13 * var13;
               if (d < this.closest) {
                  this.closest = d;
                  this.tx = x + var13;
                  this.ty = y + j;
                  this.tz = z + dz;
                  ++found;
               }
            }

            bid = this.field_70170_p.func_147439_a(x + var13, y + j, z - dz);
            if (bid == Blocks.field_150355_j || bid == Blocks.field_150358_i) {
               int d = dz * dz + j * j + var13 * var13;
               if (d < this.closest) {
                  this.closest = d;
                  this.tx = x + var13;
                  this.ty = y + j;
                  this.tz = z - dz;
                  ++found;
               }
            }
         }
      }

      if (found != 0) {
         return true;
      } else {
         return false;
      }
   }

   protected void func_70619_bc() {
      if (!this.field_70128_L) {
         super.func_70619_bc();
         if (!this.func_70090_H() && this.field_70170_p.field_73012_v.nextInt(10) == 0) {
            this.closest = 99999;
            this.tx = this.ty = this.tz = 0;

            for(int i = 1; i < 12; ++i) {
               int j = i;
               if (i > 5) {
                  j = 5;
               }

               if (this.scan_it((int)this.field_70165_t, (int)this.field_70163_u - 1, (int)this.field_70161_v, i, j, i)) {
                  break;
               }

               if (i >= 5) {
                  ++i;
               }
            }

            if (this.closest < 99999) {
               this.func_70661_as().func_75492_a((double)this.tx, (double)(this.ty - 1), (double)this.tz, 1.33);
            } else {
               if (this.field_70170_p.field_73012_v.nextInt(25) == 1) {
                  this.func_70691_i(-1.0F);
               }

               if (this.func_110143_aJ() <= 0.0F) {
                  this.func_70106_y();
                  return;
               }
            }
         }

         if (this.field_70170_p.field_73012_v.nextInt(8) == 1) {
            EntityLivingBase e = this.findSomethingToAttack();
            if (e != null) {
               if (this.func_70068_e(e) < (double)3.0F) {
                  this.setAttacking(1);
                  if (this.field_70170_p.field_73012_v.nextInt(4) == 0 || this.field_70170_p.field_73012_v.nextInt(5) == 1) {
                     this.func_70652_k(e);
                  }
               } else {
                  this.func_70661_as().func_75497_a(e, 1.2);
               }
            } else {
               this.setAttacking(0);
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
      } else if (!this.func_70635_at().func_75522_a(par1EntityLiving)) {
         return false;
      } else if (par1EntityLiving instanceof EntityPlayer) {
         EntityPlayer p = (EntityPlayer)par1EntityLiving;
         return !p.field_71075_bZ.field_75098_d;
      } else {
         return false;
      }
   }

   private EntityLivingBase findSomethingToAttack() {
      if (OreSpawnMain.PlayNicely != 0) {
         return null;
      } else {
         List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)6.0F, (double)4.0F, (double)6.0F));
         Collections.sort(var5, this.TargetSorter);
         Iterator var2 = var5.iterator();
         Entity var3 = null;
         EntityLivingBase var4 = null;
         EntityLivingBase e = this.func_70638_az();
         if (e != null && e.func_70089_S()) {
            return e;
         } else {
            this.func_70624_b((EntityLivingBase)null);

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
   }

   public final int getAttacking() {
      return this.field_70180_af.func_75683_a(20);
   }

   public final void setAttacking(int par1) {
      this.field_70180_af.func_75692_b(20, (byte)par1);
   }

   private int findBuddies() {
      List var5 = this.field_70170_p.func_72872_a(Irukandji.class, this.field_70121_D.func_72314_b((double)16.0F, (double)8.0F, (double)16.0F));
      return var5.size();
   }

   public boolean func_70601_bi() {
      if (this.field_70163_u < (double)50.0F) {
         return false;
      } else if (!this.field_70170_p.func_72935_r()) {
         return false;
      } else if (this.field_70170_p.field_73012_v.nextInt(60) != 1) {
         return false;
      } else {
         return this.findBuddies() <= 2;
      }
   }
}
