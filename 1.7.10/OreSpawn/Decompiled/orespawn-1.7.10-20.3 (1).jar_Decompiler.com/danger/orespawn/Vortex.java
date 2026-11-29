package danger.orespawn;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.ChunkCoordinates;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class Vortex extends EntityMob {
   private ChunkCoordinates currentFlightTarget = null;
   private GenericTargetSorter TargetSorter = null;
   private int winded = 0;
   private int busy_fighting = 0;
   private int was_spawnered = 0;

   public Vortex(World par1World) {
      super(par1World);
      this.func_70105_a(2.0F, 4.0F);
      this.field_70728_aV = 200;
      this.field_70178_ae = true;
      this.field_70174_ab = 250;
      this.TargetSorter = new GenericTargetSorter(this);
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.35F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)OreSpawnMain.Vortex_stats.attack);
   }

   protected boolean func_70692_ba() {
      if (this.func_104002_bU()) {
         return false;
      } else if (this.busy_fighting != 0) {
         return false;
      } else {
         return this.was_spawnered == 0;
      }
   }

   protected float func_70599_aP() {
      return 0.75F;
   }

   protected float func_70647_i() {
      return 1.0F;
   }

   protected String func_70639_aQ() {
      return "orespawn:vortexlive";
   }

   protected String func_70621_aR() {
      return null;
   }

   protected String func_70673_aS() {
      return "orespawn:vortexlive";
   }

   public boolean func_70104_M() {
      return true;
   }

   protected void func_82167_n(Entity par1Entity) {
   }

   public int mygetMaxHealth() {
      return OreSpawnMain.Vortex_stats.health;
   }

   protected boolean func_70650_aV() {
      return true;
   }

   public void func_70071_h_() {
      EntityLivingBase e = null;
      super.func_70071_h_();
      this.field_70181_x *= 0.6;
      this.busy_fighting = 0;
      e = this.findSomethingToAttack();
      if (e != null) {
         this.busy_fighting = 1;
         if (this.field_70170_p.field_72995_K) {
            for(int i = 0; i < 20; ++i) {
               double d = this.field_70170_p.field_73012_v.nextDouble() * (double)3.5F;
               d *= d;
               double dir = this.field_70170_p.field_73012_v.nextDouble() * (double)2.0F * Math.PI;
               dir -= Math.PI;
               double dx = Math.cos(dir) * d / (double)2.0F;
               double dz = Math.sin(dir) * d / (double)2.0F;
               ++dir;
               this.field_70170_p.func_72869_a("smoke", this.field_70165_t + dx, this.field_70163_u + (double)0.75F + d, this.field_70161_v + dz, Math.cos(dir) * (double)this.field_70170_p.field_73012_v.nextFloat() / (double)4.0F, (double)(this.field_70170_p.field_73012_v.nextFloat() / 2.0F), Math.sin(dir) * (double)this.field_70170_p.field_73012_v.nextFloat() / (double)4.0F);
            }
         }
      }

      if (this.field_70170_p.field_73012_v.nextInt(200) == 1) {
         this.func_70691_i(1.0F);
      }

      if (!this.func_104002_bU()) {
         if (this.busy_fighting == 0) {
            if (this.was_spawnered == 0) {
               long t = this.field_70170_p.func_72820_D();
               t %= 24000L;
               if (t < 12000L && this.field_70170_p.field_73012_v.nextInt(500) == 1) {
                  this.func_70106_y();
               }

            }
         }
      }
   }

   public boolean canSeeTarget(double pX, double pY, double pZ) {
      return this.field_70170_p.func_72901_a(Vec3.func_72443_a(this.field_70165_t, this.field_70163_u + (double)0.75F, this.field_70161_v), Vec3.func_72443_a(pX, pY, pZ), false) == null;
   }

   protected void func_70619_bc() {
      int xdir = 1;
      int zdir = 1;
      int keep_trying = 50;
      EntityLivingBase e = null;
      if (!this.field_70128_L) {
         super.func_70619_bc();
         if (this.currentFlightTarget == null) {
            this.currentFlightTarget = new ChunkCoordinates((int)this.field_70165_t, (int)this.field_70163_u, (int)this.field_70161_v);
         }

         if (this.winded > 0) {
            --this.winded;
         }

         if (this.field_70146_Z.nextInt(300) == 0 || this.currentFlightTarget.func_71569_e((int)this.field_70165_t, (int)this.field_70163_u, (int)this.field_70161_v) < 2.1F) {
            for(Block bid = Blocks.field_150348_b; bid != Blocks.field_150350_a && keep_trying != 0; --keep_trying) {
               zdir = this.field_70146_Z.nextInt(14) + 10;
               xdir = this.field_70146_Z.nextInt(14) + 10;
               if (this.field_70146_Z.nextInt(2) == 0) {
                  zdir = -zdir;
               }

               if (this.field_70146_Z.nextInt(2) == 0) {
                  xdir = -xdir;
               }

               this.currentFlightTarget.func_71571_b((int)this.field_70165_t + xdir, (int)this.field_70163_u + this.field_70146_Z.nextInt(6) - 3, (int)this.field_70161_v + zdir);
               bid = this.field_70170_p.func_147439_a(this.currentFlightTarget.field_71574_a, this.currentFlightTarget.field_71572_b, this.currentFlightTarget.field_71573_c);
               if (bid == Blocks.field_150350_a && !this.canSeeTarget((double)this.currentFlightTarget.field_71574_a, (double)this.currentFlightTarget.field_71572_b, (double)this.currentFlightTarget.field_71573_c)) {
                  bid = Blocks.field_150348_b;
               }
            }
         }

         e = this.findSomethingToAttack();
         if (e != null) {
            this.currentFlightTarget.func_71571_b((int)e.field_70165_t, (int)e.field_70163_u, (int)e.field_70161_v);
            double d = this.func_70068_e(e);
            if (d < (double)81.0F && this.winded == 0) {
               double a = Math.atan2(this.field_70161_v - e.field_70161_v, this.field_70165_t - e.field_70165_t);
               double pm = (double)1.0F;
               if (e instanceof EntityPlayer) {
                  pm = (double)2.0F;
               }

               e.func_70024_g(Math.cos(a) * ((double)10.0F - Math.sqrt(d)) * (double)0.1F, ((double)10.0F - Math.sqrt(d)) * (double)0.05F * pm, Math.sin(a) * ((double)10.0F - Math.sqrt(d)) * (double)0.1F);
            }

            if (this.func_70068_e(e) < (double)((4.0F + e.field_70130_N / 2.0F) * (4.0F + e.field_70130_N / 2.0F)) && this.field_70146_Z.nextInt(8) == 2) {
               this.func_70652_k(e);
            }
         }

         double var1 = (double)this.currentFlightTarget.field_71574_a + (double)0.5F - this.field_70165_t;
         double var3 = (double)this.currentFlightTarget.field_71572_b + 0.1 - this.field_70163_u;
         double var5 = (double)this.currentFlightTarget.field_71573_c + (double)0.5F - this.field_70161_v;
         this.field_70159_w += (Math.signum(var1) * 0.4 - this.field_70159_w) * 0.2;
         this.field_70181_x += (Math.signum(var3) * (double)0.7F - this.field_70181_x) * 0.20000000149011612;
         this.field_70179_y += (Math.signum(var5) * 0.4 - this.field_70179_y) * 0.2;
         float var7 = (float)(Math.atan2(this.field_70179_y, this.field_70159_w) * (double)180.0F / Math.PI) - 90.0F;
         float var8 = MathHelper.func_76142_g(var7 - this.field_70177_z);
         this.field_70701_bs = 0.75F;
         this.field_70177_z += var8 / 4.0F;
      }
   }

   protected boolean func_70041_e_() {
      return true;
   }

   protected void func_70069_a(float par1) {
   }

   protected void func_70064_a(double par1, boolean par3) {
   }

   public boolean func_145773_az() {
      return true;
   }

   public boolean func_70097_a(DamageSource par1DamageSource, float par2) {
      boolean ret = false;
      Entity e = par1DamageSource.func_76346_g();
      ret = super.func_70097_a(par1DamageSource, par2);
      if (e != null && this.currentFlightTarget != null) {
         this.currentFlightTarget.func_71571_b((int)e.field_70165_t, (int)e.field_70163_u, (int)e.field_70161_v);
      }

      this.winded = 20;
      return ret;
   }

   public int func_70658_aO() {
      return OreSpawnMain.Vortex_stats.defense;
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
                  if (s != null && s.equals("Vortex")) {
                     this.was_spawnered = 1;
                     return true;
                  }
               }
            }
         }
      }

      for(int var11 = -2; var11 <= 2; ++var11) {
         for(int j = -2; j <= 2; ++j) {
            for(int i = 1; i < 4; ++i) {
               Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t + j, (int)this.field_70163_u + i, (int)this.field_70161_v + var11);
               if (bid != Blocks.field_150350_a) {
                  return false;
               }
            }
         }
      }

      if (!this.func_70814_o()) {
         return false;
      } else if (this.field_70163_u < (double)50.0F) {
         return false;
      } else {
         long t = this.field_70170_p.func_72820_D();
         t %= 24000L;
         if (t < 12000L) {
            return false;
         } else if (this.field_70170_p.field_73012_v.nextInt(2) != 1) {
            return false;
         } else {
            Vortex target = null;
            target = (Vortex)this.field_70170_p.func_72857_a(Vortex.class, this.field_70121_D.func_72314_b((double)20.0F, (double)16.0F, (double)20.0F), this);
            if (target != null) {
               return false;
            } else {
               return true;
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
      } else {
         MyUtils var10000 = OreSpawnMain.OreSpawnUtils;
         if (MyUtils.isIgnoreable(par1EntityLiving)) {
            return false;
         } else if (!this.func_70635_at().func_75522_a(par1EntityLiving)) {
            return false;
         } else {
            if (par1EntityLiving instanceof EntityPlayer) {
               EntityPlayer p = (EntityPlayer)par1EntityLiving;
               if (p.field_71075_bZ.field_75098_d) {
                  return false;
               }
            }

            if (par1EntityLiving instanceof Vortex) {
               return false;
            } else if (par1EntityLiving instanceof Rotator) {
               return false;
            } else if (par1EntityLiving instanceof Mothra) {
               return false;
            } else if (par1EntityLiving instanceof Brutalfly) {
               return false;
            } else if (par1EntityLiving instanceof Peacock) {
               return false;
            } else if (par1EntityLiving instanceof CrystalCow) {
               return false;
            } else if (par1EntityLiving instanceof Irukandji) {
               return false;
            } else if (par1EntityLiving instanceof Skate) {
               return false;
            } else if (par1EntityLiving instanceof Whale) {
               return false;
            } else if (par1EntityLiving instanceof Flounder) {
               return false;
            } else {
               return !(par1EntityLiving instanceof Urchin);
            }
         }
      }
   }

   private EntityLivingBase findSomethingToAttack() {
      if (OreSpawnMain.PlayNicely != 0) {
         return null;
      } else {
         List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)16.0F, (double)10.0F, (double)16.0F));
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

   private ItemStack dropItemRand(Item index, int par1) {
      EntityItem var3 = null;
      ItemStack is = new ItemStack(index, par1, 0);
      var3 = new EntityItem(this.field_70170_p, this.field_70165_t + (double)OreSpawnMain.OreSpawnRand.nextInt(6) - (double)OreSpawnMain.OreSpawnRand.nextInt(6), this.field_70163_u + (double)1.0F + (double)this.field_70170_p.field_73012_v.nextInt(10), this.field_70161_v + (double)OreSpawnMain.OreSpawnRand.nextInt(6) - (double)OreSpawnMain.OreSpawnRand.nextInt(6), is);
      if (var3 != null) {
         this.field_70170_p.func_72838_d(var3);
      }

      return is;
   }

   protected void func_70628_a(boolean par1, int par2) {
      this.dropItemRand(OreSpawnMain.VortexEye, 1);
      this.dropItemRand(Items.field_151160_bD, 1);
      int i = 5 + this.field_70170_p.field_73012_v.nextInt(7);

      for(int var4 = 0; var4 < i; ++var4) {
         int var3 = this.field_70170_p.field_73012_v.nextInt(10);
         if (var3 == 0) {
            this.dropItemRand(Items.field_151055_y, 1);
         }

         if (var3 == 1) {
            this.dropItemRand(OreSpawnMain.MyTigersEyeIngot, 1);
         }

         if (var3 == 2) {
            this.dropItemRand(OreSpawnMain.MyCrystalPinkIngot, 1);
         }

         if (var3 == 3) {
            this.dropItemRand(Items.field_151042_j, 1);
         }

         if (var3 == 4) {
            this.dropItemRand(OreSpawnMain.UraniumNugget, 1);
         }

         if (var3 == 6) {
            this.dropItemRand(OreSpawnMain.TitaniumNugget, 1);
         }

         if (var3 == 7) {
            this.dropItemRand(OreSpawnMain.MyIrukandji, 1);
         }

         if (var3 == 8) {
            this.dropItemRand(Item.func_150898_a(OreSpawnMain.CrystalCoal), 1);
         }
      }

   }

   protected Item func_146068_u() {
      return OreSpawnMain.FairyEgg;
   }
}
