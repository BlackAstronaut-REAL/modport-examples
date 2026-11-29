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
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;

public class Crab extends EntityMob {
   private GenericTargetSorter TargetSorter = null;
   private int hurt_timer = 0;
   private float moveSpeed = 0.55F;
   private int closest = 99999;
   private int tx = 0;
   private int ty = 0;
   private int tz = 0;

   public Crab(World par1World) {
      super(par1World);
      this.moveSpeed = 0.55F;
      this.func_70105_a(1.25F, 2.5F);
      this.func_70661_as().func_75491_a(false);
      this.field_70728_aV = 150;
      this.field_70174_ab = 30;
      this.field_70178_ae = false;
      this.TargetSorter = new GenericTargetSorter(this);
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(1, new MyEntityAIWanderALot(this, 16, (double)1.0F));
      this.field_70714_bg.func_75776_a(2, new EntityAIWatchClosest(this, EntityPlayer.class, 10.0F));
      this.field_70714_bg.func_75776_a(3, new EntityAIWatchClosest(this, EntityLiving.class, 8.0F));
      this.field_70714_bg.func_75776_a(4, new EntityAILookIdle(this));
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, false));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)(this.moveSpeed * this.getCrabScale()));
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)((float)OreSpawnMain.Crab_stats.attack * this.getCrabScale()));
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_75682_a(20, (byte)0);
      this.field_70180_af.func_75682_a(21, 0);
      float t = 0.25F;
      if (this.field_70170_p != null) {
         if (this.field_70170_p.field_73012_v.nextInt(4) == 1) {
            t = 0.5F;
         }

         if (this.field_70170_p.field_73012_v.nextInt(8) == 2) {
            t = 1.0F;
         }
      } else {
         if (OreSpawnMain.OreSpawnRand.nextInt(4) == 1) {
            t = 0.5F;
         }

         if (OreSpawnMain.OreSpawnRand.nextInt(8) == 2) {
            t = 1.0F;
         }
      }

      this.setCrabScale(t);
      this.field_70728_aV = (int)(400.0F * t);
      this.field_70174_ab = (int)(10.0F * t);
      this.func_70105_a(3.75F * this.getCrabScale(), 3.5F * this.getCrabScale());
   }

   public float getCrabScale() {
      int i = this.field_70180_af.func_75679_c(21);
      float f = (float)i;
      return f / 100.0F;
   }

   public void setCrabScale(float par1) {
      float f = par1 * 100.0F;
      int i = (int)f;
      this.field_70180_af.func_75692_b(21, i);
   }

   public void func_70037_a(NBTTagCompound par1NBTTagCompound) {
      super.func_70037_a(par1NBTTagCompound);
      this.setCrabScale(par1NBTTagCompound.func_74760_g("Fscale"));
      this.func_70105_a(3.75F * this.getCrabScale(), 3.5F * this.getCrabScale());
      this.field_70728_aV = (int)(400.0F * this.getCrabScale());
      this.field_70174_ab = (int)(10.0F * this.getCrabScale());
   }

   public void func_70014_b(NBTTagCompound par1NBTTagCompound) {
      super.func_70014_b(par1NBTTagCompound);
      par1NBTTagCompound.func_74776_a("Fscale", this.getCrabScale());
   }

   protected boolean func_70692_ba() {
      return !this.func_104002_bU();
   }

   public void func_70071_h_() {
      if (this.func_70090_H()) {
         this.moveSpeed = 0.95F;
      } else {
         this.moveSpeed = 0.55F;
      }

      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)(this.moveSpeed * this.getCrabScale()));
      super.func_70071_h_();
      this.func_70105_a(2.5F * this.getCrabScale(), 3.5F * this.getCrabScale());
   }

   public int mygetMaxHealth() {
      return (int)((float)OreSpawnMain.PitchBlack_stats.health * this.getCrabScale());
   }

   public int func_70658_aO() {
      return OreSpawnMain.Crab_stats.defense + (int)(2.0F * this.getCrabScale());
   }

   protected boolean func_70650_aV() {
      return true;
   }

   public void func_70636_d() {
      super.func_70636_d();
   }

   public int getCrabHealth() {
      return (int)this.func_110143_aJ();
   }

   protected String func_70639_aQ() {
      return null;
   }

   protected String func_70621_aR() {
      return "orespawn:leaves_hit";
   }

   protected String func_70673_aS() {
      return null;
   }

   protected float func_70599_aP() {
      return 0.75F;
   }

   protected float func_70647_i() {
      return 2.0F - 0.3F * (1.0F / this.getCrabScale());
   }

   protected Item func_146068_u() {
      return Items.field_151115_aP;
   }

   private ItemStack dropItemRand(Item index, int par1) {
      EntityItem var3 = null;
      ItemStack is = new ItemStack(index, par1, 0);
      var3 = new EntityItem(this.field_70170_p, this.field_70165_t + (double)OreSpawnMain.OreSpawnRand.nextInt(2) - (double)OreSpawnMain.OreSpawnRand.nextInt(2), this.field_70163_u + (double)1.0F, this.field_70161_v + (double)OreSpawnMain.OreSpawnRand.nextInt(2) - (double)OreSpawnMain.OreSpawnRand.nextInt(2), is);
      if (var3 != null) {
         this.field_70170_p.func_72838_d(var3);
      }

      return is;
   }

   protected void func_70628_a(boolean par1, int par2) {
      ItemStack is = null;
      int var5 = 4 + this.field_70170_p.field_73012_v.nextInt(8);
      var5 = (int)((float)var5 * this.getCrabScale());
      if (var5 < 1) {
         var5 = 1;
      }

      for(int var4 = 0; var4 < var5; ++var4) {
         this.dropItemRand(OreSpawnMain.MyRawCrabMeat, 1);
      }

   }

   public void initCreature() {
   }

   public boolean func_70085_c(EntityPlayer par1EntityPlayer) {
      return false;
   }

   public boolean func_70652_k(Entity par1Entity) {
      boolean var4 = par1Entity.func_70097_a(DamageSource.func_76358_a(this), (float)OreSpawnMain.Crab_stats.attack * this.getCrabScale());
      if (var4 && par1Entity != null && par1Entity instanceof EntityLivingBase) {
         double ks = 1.15 * (double)this.getCrabScale();
         double inair = 0.48 * (double)this.getCrabScale();
         float f3 = (float)Math.atan2(par1Entity.field_70161_v - this.field_70161_v, par1Entity.field_70165_t - this.field_70165_t);
         if (par1Entity.field_70128_L || par1Entity instanceof EntityPlayer) {
            inair *= (double)2.0F;
         }

         par1Entity.func_70024_g(Math.cos((double)f3) * ks, inair, Math.sin((double)f3) * ks);
      }

      return var4;
   }

   public boolean func_70097_a(DamageSource par1DamageSource, float par2) {
      boolean ret = false;
      if (par1DamageSource.func_76355_l().equals("cactus")) {
         return false;
      } else {
         Entity e = par1DamageSource.func_76346_g();
         if (this.hurt_timer <= 0) {
            ret = super.func_70097_a(par1DamageSource, par2);
            this.hurt_timer = 8;
         }

         if (e != null && e instanceof EntityLiving) {
            if (e instanceof Crab) {
               return false;
            }

            this.func_70624_b((EntityLiving)e);
            this.func_70784_b(e);
            this.func_70661_as().func_75497_a((EntityLiving)e, 1.2);
         }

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
         if (this.hurt_timer > 0) {
            --this.hurt_timer;
         }

         if (!this.func_70090_H() && this.field_70170_p.field_73012_v.nextInt(25) == 0) {
            this.closest = 99999;
            this.tx = this.ty = this.tz = 0;

            for(int i = 1; i < 12; ++i) {
               int j = i;
               if (i > 10) {
                  j = 10;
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
               if (this.field_70170_p.field_73012_v.nextInt(100) == 1) {
                  this.func_70691_i(-1.0F * this.getCrabScale());
               }

               if (this.func_110143_aJ() <= 0.0F) {
                  this.func_70106_y();
                  return;
               }
            }
         }

         if (this.field_70170_p.field_73012_v.nextInt(5) == 1) {
            EntityLivingBase e = null;
            if (this.field_70170_p.field_73012_v.nextInt(100) == 1) {
               this.func_70624_b((EntityLivingBase)null);
            }

            e = this.func_70638_az();
            if (e != null && !e.func_70089_S()) {
               this.func_70624_b((EntityLivingBase)null);
               e = null;
            }

            if (e == null) {
               e = this.findSomethingToAttack();
            }

            if (e != null) {
               this.func_70625_a(e, 10.0F, 10.0F);
               if (this.func_70068_e(e) < (double)((6.0F + e.field_70130_N / 2.0F) * (6.0F + e.field_70130_N / 2.0F) * this.getCrabScale())) {
                  this.setAttacking(1);
                  if (this.field_70170_p.field_73012_v.nextInt(4) == 0 || this.field_70170_p.field_73012_v.nextInt(5) == 1) {
                     this.func_70652_k(e);
                     if (!this.field_70170_p.field_72995_K) {
                        if (this.field_70170_p.field_73012_v.nextInt(3) == 1) {
                           this.field_70170_p.func_72956_a(e, "orespawn:scorpion_attack", 0.75F, 1.5F);
                        } else {
                           this.field_70170_p.func_72956_a(e, "orespawn:scorpion_living", 0.75F, 1.5F);
                        }
                     }
                  }
               } else {
                  this.func_70661_as().func_75497_a(e, (double)1.0F);
               }
            } else {
               this.setAttacking(0);
            }
         }

         if (this.field_70170_p.field_73012_v.nextInt(120) == 1 && this.func_70090_H() && this.func_110143_aJ() < (float)this.mygetMaxHealth()) {
            this.func_85030_a("splash", 1.5F, this.field_70170_p.field_73012_v.nextFloat() * 0.2F + 0.9F);
            this.func_70691_i(4.0F * this.getCrabScale());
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
      } else if (par1EntityLiving instanceof Crab) {
         return false;
      } else if (par1EntityLiving instanceof EntityMob) {
         return true;
      } else if (par1EntityLiving instanceof Lizard) {
         return true;
      } else if (par1EntityLiving instanceof RubberDucky) {
         return true;
      } else if (par1EntityLiving instanceof EntityVillager) {
         return true;
      } else if (par1EntityLiving instanceof Girlfriend) {
         return true;
      } else if (par1EntityLiving instanceof Boyfriend) {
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
         List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)16.0F, (double)6.0F, (double)16.0F));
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
      List var5 = this.field_70170_p.func_72872_a(Crab.class, this.field_70121_D.func_72314_b((double)24.0F, (double)8.0F, (double)24.0F));
      return var5.size();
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
                  if (s != null && s.equals("Crab")) {
                     this.setCrabScale(0.35F);
                     return true;
                  }
               }
            }
         }
      }

      if (this.field_70163_u < (double)50.0F) {
         return false;
      } else if (!this.field_70170_p.func_72935_r()) {
         return false;
      } else {
         if (this.field_70170_p.field_73011_w.field_76574_g == OreSpawnMain.DimensionID5) {
            if (this.field_70170_p.field_73012_v.nextInt(40) != 1) {
               return false;
            }

            if (this.findBuddies() > 3) {
               return false;
            }
         }

         return true;
      }
   }

   public boolean func_70648_aU() {
      return true;
   }
}
