package danger.orespawn;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAIMoveIndoors;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class Ostrich extends EntityCannonFodder {
   private float moveSpeed = 0.2F;
   private RenderInfo renderdata = new RenderInfo();
   private int boatPosRotationIncrements;
   private double boatX;
   private double boatY;
   private double boatZ;
   private double boatYaw;
   private double boatPitch;
   private double boatYawHead;
   private double velocityX;
   private double velocityY;
   private double velocityZ;
   float deltasmooth = 0.0F;
   private int didjump = 0;

   public Ostrich(World par1World) {
      super(par1World);
      this.func_70105_a(0.85F, 2.1F);
      this.moveSpeed = 0.38F;
      this.field_70174_ab = 100;
      this.func_70661_as().func_75491_a(true);
      this.func_70904_g(false);
      this.field_70728_aV = 10;
      this.renderdata = new RenderInfo();
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(1, new EntityAIMate(this, (double)1.0F));
      this.field_70714_bg.func_75776_a(2, new MyEntityAIFollowOwner(this, 2.0F, 10.0F, 2.0F));
      this.field_70714_bg.func_75776_a(3, new MyEntityAIAvoidEntity(this, EntityMob.class, 8.0F, (double)1.0F, (double)1.9F));
      this.field_70714_bg.func_75776_a(4, new EntityAITempt(this, (double)1.2F, Items.field_151034_e, false));
      this.field_70714_bg.func_75776_a(5, new EntityAIPanic(this, (double)1.5F));
      this.field_70714_bg.func_75776_a(6, new EntityAIWatchClosest(this, EntityPlayer.class, 6.0F));
      this.field_70714_bg.func_75776_a(7, new EntityAIWatchClosest(this, EntityLiving.class, 5.0F));
      this.field_70714_bg.func_75776_a(8, new MyEntityAIWander(this, 1.0F));
      this.field_70714_bg.func_75776_a(9, new EntityAILookIdle(this));
      this.field_70714_bg.func_75776_a(10, new EntityAIMoveIndoors(this));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)6.0F);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.func_70904_g(false);
      if (this.renderdata == null) {
         this.renderdata = new RenderInfo();
      }

      this.renderdata.rf1 = 0.0F;
      this.renderdata.rf2 = 0.0F;
      this.renderdata.rf3 = 0.0F;
      this.renderdata.rf4 = 0.0F;
      this.renderdata.ri1 = 0;
      this.renderdata.ri2 = 0;
      this.renderdata.ri3 = 0;
      this.renderdata.ri4 = 0;
   }

   public RenderInfo getRenderInfo() {
      return this.renderdata;
   }

   public void setRenderInfo(RenderInfo r) {
      this.renderdata.rf1 = r.rf1;
      this.renderdata.rf2 = r.rf2;
      this.renderdata.rf3 = r.rf3;
      this.renderdata.rf4 = r.rf4;
      this.renderdata.ri1 = r.ri1;
      this.renderdata.ri2 = r.ri2;
      this.renderdata.ri3 = r.ri3;
      this.renderdata.ri4 = r.ri4;
   }

   public void func_70071_h_() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70071_h_();
   }

   public void func_70014_b(NBTTagCompound par1NBTTagCompound) {
      super.func_70014_b(par1NBTTagCompound);
   }

   public void func_70037_a(NBTTagCompound par1NBTTagCompound) {
      super.func_70037_a(par1NBTTagCompound);
   }

   public boolean func_70097_a(DamageSource par1DamageSource, float par2) {
      if (!par1DamageSource.func_76355_l().equals("cactus")) {
         super.func_70097_a(par1DamageSource, par2);
      }

      return false;
   }

   protected void func_70629_bd() {
      if (!this.field_70128_L) {
         if (this.field_70170_p.field_73012_v.nextInt(200) == 1) {
            this.func_70604_c((EntityLivingBase)null);
         }

         if (this.field_70170_p.field_73012_v.nextInt(250) == 0) {
            this.func_70691_i(1.0F);
         }

         if (this.field_70153_n == null) {
            super.func_70629_bd();
         }
      }
   }

   public boolean func_70650_aV() {
      return true;
   }

   public boolean func_70648_aU() {
      return false;
   }

   public int mygetMaxHealth() {
      return 25;
   }

   public int getOstrichHealth() {
      return (int)this.func_110143_aJ();
   }

   public boolean func_70085_c(EntityPlayer par1EntityPlayer) {
      ItemStack var2 = par1EntityPlayer.field_71071_by.func_70448_g();
      if (var2 != null && var2.field_77994_a <= 0) {
         par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
         var2 = null;
      }

      if (super.func_70085_c(par1EntityPlayer)) {
         return true;
      } else if (var2 != null && var2.func_77973_b() == Items.field_151034_e && par1EntityPlayer.func_70068_e(this) < (double)16.0F) {
         if (!this.func_70909_n()) {
            if (!this.field_70170_p.field_72995_K) {
               if (this.field_70146_Z.nextInt(2) == 0) {
                  this.func_70903_f(true);
                  this.func_152115_b(par1EntityPlayer.func_110124_au().toString());
                  this.func_70908_e(true);
                  this.field_70170_p.func_72960_a(this, (byte)7);
                  this.func_70691_i((float)this.mygetMaxHealth() - this.func_110143_aJ());
               } else {
                  this.func_70908_e(false);
                  this.field_70170_p.func_72960_a(this, (byte)6);
               }
            }
         } else if (this.func_152114_e(par1EntityPlayer)) {
            if (this.field_70170_p.field_72995_K) {
               this.func_70908_e(true);
               this.field_70170_p.func_72960_a(this, (byte)7);
            }

            if ((float)this.mygetMaxHealth() > this.func_110143_aJ()) {
               this.func_70691_i((float)this.mygetMaxHealth() - this.func_110143_aJ());
            }
         }

         if (!par1EntityPlayer.field_71075_bZ.field_75098_d) {
            --var2.field_77994_a;
            if (var2.field_77994_a <= 0) {
               par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
            }
         }

         return true;
      } else if (this.func_70909_n() && var2 != null && var2.func_77973_b() == Item.func_150898_a(Blocks.field_150330_I) && par1EntityPlayer.func_70068_e(this) < (double)16.0F && this.func_152114_e(par1EntityPlayer)) {
         if (!this.field_70170_p.field_72995_K) {
            this.func_70903_f(false);
            this.func_152115_b("");
            this.func_70908_e(false);
            this.field_70170_p.func_72960_a(this, (byte)6);
         }

         if (!par1EntityPlayer.field_71075_bZ.field_75098_d) {
            --var2.field_77994_a;
            if (var2.field_77994_a <= 0) {
               par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
            }
         }

         return true;
      } else if (var2 != null && this.func_70909_n() && this.func_152114_e(par1EntityPlayer) && par1EntityPlayer.func_70068_e(this) < (double)16.0F) {
         if (!this.field_70170_p.field_72995_K) {
            if (!this.func_70906_o()) {
               Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t, (int)this.field_70163_u - 1, (int)this.field_70161_v);
               if (bid == Blocks.field_150354_m || bid == Blocks.field_150351_n || bid == Blocks.field_150346_d || bid == Blocks.field_150458_ak || bid == Blocks.field_150349_c) {
                  this.func_70904_g(true);
               }
            } else {
               this.func_70904_g(false);
            }
         }

         return true;
      } else if (this.func_70909_n() && var2 != null && var2.func_77973_b() == Items.field_151057_cb && par1EntityPlayer.func_70068_e(this) < (double)16.0F && this.func_152114_e(par1EntityPlayer)) {
         this.func_94058_c(var2.func_82833_r());
         if (!par1EntityPlayer.field_71075_bZ.field_75098_d) {
            --var2.field_77994_a;
            if (var2.field_77994_a <= 0) {
               par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
            }
         }

         return true;
      } else if (var2 == null && par1EntityPlayer.func_70068_e(this) < (double)16.0F) {
         if (!this.field_70170_p.field_72995_K) {
            par1EntityPlayer.func_70078_a(this);
            this.func_70904_g(false);
         }

         return true;
      } else {
         return false;
      }
   }

   protected String func_70639_aQ() {
      return this.func_70906_o() ? null : null;
   }

   protected String func_70621_aR() {
      return "orespawn:cryo_hurt";
   }

   protected String func_70673_aS() {
      return "orespawn:cryo_death";
   }

   protected float func_70599_aP() {
      return 0.4F;
   }

   protected Item func_146068_u() {
      return Items.field_151008_G;
   }

   protected void func_70628_a(boolean par1, int par2) {
      int var3 = 0;
      if (this.func_70909_n()) {
         var3 = this.field_70146_Z.nextInt(5);
         var3 += 2;

         for(int var4 = 0; var4 < var3; ++var4) {
            this.func_145779_a(Item.func_150898_a(Blocks.field_150328_O), 1);
         }
      } else {
         super.func_70628_a(par1, par2);
      }

   }

   protected float func_70647_i() {
      return this.func_70631_g_() ? (this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.1F + 1.5F : (this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.1F + 1.0F;
   }

   public boolean shouldRiderSit() {
      return true;
   }

   public int getTrackingRange() {
      return 128;
   }

   public int getUpdateFrequency() {
      return 10;
   }

   public boolean sendsVelocityUpdates() {
      return true;
   }

   protected void func_70664_aZ() {
      this.field_70181_x += (double)0.25F;
      super.func_70664_aZ();
   }

   public double func_70042_X() {
      return 1.4;
   }

   public boolean func_70601_bi() {
      if (this.field_70163_u < (double)50.0F) {
         return false;
      } else if (!this.field_70170_p.func_72935_r()) {
         return false;
      } else if (this.field_70170_p.field_73012_v.nextInt(4) != 1) {
         return false;
      } else {
         Ostrich target = null;
         target = (Ostrich)this.field_70170_p.func_72857_a(Ostrich.class, this.field_70121_D.func_72314_b((double)16.0F, (double)6.0F, (double)16.0F), this);
         return target == null;
      }
   }

   @SideOnly(Side.CLIENT)
   public void func_70056_a(double par1, double par3, double par5, float par7, float par8, int par9) {
      this.boatPosRotationIncrements = 10;
      this.boatX = par1;
      this.boatY = par3;
      this.boatZ = par5;
      this.boatYaw = (double)par7;
      this.boatPitch = (double)par8;
      this.boatYawHead = (double)par9;
      this.field_70159_w = this.velocityX;
      this.field_70181_x = this.velocityY;
      this.field_70179_y = this.velocityZ;
   }

   @SideOnly(Side.CLIENT)
   public void func_70016_h(double par1, double par3, double par5) {
      this.velocityX = this.field_70159_w = par1;
      this.velocityY = this.field_70181_x = par3;
      this.velocityZ = this.field_70179_y = par5;
   }

   public void func_70636_d() {
      List list = null;
      Entity listEntity = null;
      double d6 = (double)(this.field_70146_Z.nextFloat() * 2.0F - 1.0F);
      double d7 = (double)(this.field_70146_Z.nextInt(2) * 2 - 1) * 0.7;
      double obstruction_factor = (double)0.0F;
      double relative_g = (double)0.0F;
      double max_speed = (double)0.75F;
      double gh = (double)1.0F;
      double rt = (double)0.0F;
      double pi = 3.1415926545;
      double deltav = (double)0.0F;
      int dist = 2;
      if (this.field_70153_n == null && !this.field_70170_p.field_72995_K) {
         super.func_70636_d();
      } else if (!this.field_70128_L) {
         if (this.field_70153_n == null) {
            float var7 = (float)(Math.atan2(this.field_70179_y, this.field_70159_w) * (double)180.0F / Math.PI) - 90.0F;
            float var8 = MathHelper.func_76142_g(var7 - this.field_70177_z);
            this.field_70177_z += var8 / 5.0F;
         }

         if (this.field_70170_p.field_72995_K) {
            if (this.boatPosRotationIncrements > 0) {
               double d4 = this.field_70165_t + (this.boatX - this.field_70165_t) / (double)this.boatPosRotationIncrements;
               double d5 = this.field_70163_u + (this.boatY - this.field_70163_u) / (double)this.boatPosRotationIncrements;
               double d11 = this.field_70161_v + (this.boatZ - this.field_70161_v) / (double)this.boatPosRotationIncrements;
               this.func_70107_b(d4, d5, d11);
               this.field_70125_A = (float)((double)this.field_70125_A + (this.boatPitch - (double)this.field_70125_A) / (double)this.boatPosRotationIncrements);
               double d10 = MathHelper.func_76138_g(this.boatYaw - (double)this.field_70177_z);
               if (this.field_70153_n != null) {
                  d10 = MathHelper.func_76138_g((double)this.field_70153_n.field_70177_z - (double)this.field_70177_z);
               }

               this.field_70177_z = (float)((double)this.field_70177_z + d10 / (double)this.boatPosRotationIncrements);
               this.func_70101_b(this.field_70177_z, this.field_70125_A);
               --this.boatPosRotationIncrements;
            }
         } else if (this.field_70153_n != null) {
            EntityPlayer pp = (EntityPlayer)this.field_70153_n;
            if (this.field_70159_w < (double)-2.0F) {
               this.field_70159_w = (double)-2.0F;
            }

            if (this.field_70159_w > (double)2.0F) {
               this.field_70159_w = (double)2.0F;
            }

            if (this.field_70179_y < (double)-2.0F) {
               this.field_70179_y = (double)-2.0F;
            }

            if (this.field_70179_y > (double)2.0F) {
               this.field_70179_y = (double)2.0F;
            }

            double velocity = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
            obstruction_factor = (double)0.0F;
            dist = 1 + (int)(velocity * (double)10.0F);

            for(int k = 0; k < dist; ++k) {
               for(int i = 1; i < dist * 2; ++i) {
                  double dx = (double)i * Math.cos(Math.toRadians((double)(this.field_70177_z + 90.0F)));
                  double dz = (double)i * Math.sin(Math.toRadians((double)(this.field_70177_z + 90.0F)));
                  Block bid = this.field_70170_p.func_147439_a((int)(this.field_70165_t + dx), (int)this.field_70163_u - 1 + k, (int)(this.field_70161_v + dz));
                  if (bid != Blocks.field_150350_a) {
                     obstruction_factor += 0.075;
                  }
               }
            }

            this.field_70181_x += obstruction_factor;
            this.field_70163_u += obstruction_factor;
            if (this.field_70181_x > (double)4.0F) {
               this.field_70181_x = (double)4.0F;
            }

            double d4 = (double)this.field_70153_n.field_70177_z;

            for(d4 %= (double)360.0F; d4 < (double)0.0F; d4 += (double)360.0F) {
            }

            double d5 = (double)this.field_70177_z;

            for(d5 %= (double)360.0F; d5 < (double)0.0F; d5 += (double)360.0F) {
            }

            for(relative_g = (d4 - d5) % (double)180.0F; relative_g < (double)0.0F; relative_g += (double)180.0F) {
            }

            if (relative_g > (double)90.0F) {
               relative_g -= (double)180.0F;
            }

            if (velocity > 0.01) {
               d4 = 1.85 - velocity;
               d4 = Math.abs(d4);
               if (d4 < 0.01) {
                  d4 = 0.01;
               }

               if (d4 > 0.9) {
                  d4 = 0.9;
               }

               this.field_70177_z = this.field_70153_n.field_70177_z + (float)(relative_g * d4);
            } else {
               this.field_70177_z = this.field_70153_n.field_70177_z;
            }

            this.field_70125_A = 2.0F * (float)velocity;
            this.func_70101_b(this.field_70177_z, this.field_70125_A);
            double newvelocity = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
            double rr = Math.atan2(this.field_70153_n.field_70179_y, this.field_70153_n.field_70159_w);
            double rhm = Math.atan2(this.field_70179_y, this.field_70159_w);
            double rhdir = Math.toRadians((double)((this.field_70153_n.field_70177_z + 90.0F) % 360.0F));
            rt = (double)0.0F;
            pi = 3.1415926545;
            deltav = (double)0.0F;
            float im = pp.field_70701_bs;
            if (OreSpawnMain.flyup_keystate != 0) {
               if (this.didjump == 0) {
                  ++this.field_70181_x;
                  this.field_70181_x += velocity * (double)6.0F;
                  this.didjump = 20;
               }
            } else if (this.didjump > 0) {
               --this.didjump;
            }

            double rdv = Math.abs(rhm - rhdir) % (pi * (double)2.0F);
            if (rdv > pi) {
               rdv -= pi * (double)2.0F;
            }

            rdv = Math.abs(rdv);
            if (Math.abs(newvelocity) < 0.01) {
               rdv = (double)0.0F;
            }

            if (rdv > (double)1.5F) {
               newvelocity = -newvelocity;
            }

            if (Math.abs(im) > 0.001F) {
               if (im > 0.0F) {
                  deltav = 0.045;
                  if (this.deltasmooth < 0.0F) {
                     this.deltasmooth = 0.0F;
                  }

                  this.deltasmooth = (float)((double)this.deltasmooth + deltav / (double)10.0F);
                  if ((double)this.deltasmooth > deltav) {
                     this.deltasmooth = (float)deltav;
                  }
               } else {
                  max_speed = (double)0.25F;
                  deltav = -0.03;
                  if (this.deltasmooth > 0.0F) {
                     this.deltasmooth = 0.0F;
                  }

                  this.deltasmooth = (float)((double)this.deltasmooth + deltav / (double)10.0F);
                  if ((double)this.deltasmooth < deltav) {
                     this.deltasmooth = (float)deltav;
                  }
               }

               newvelocity += (double)this.deltasmooth;
               if (newvelocity >= (double)0.0F) {
                  if (newvelocity > max_speed) {
                     newvelocity = max_speed;
                  }

                  this.field_70159_w = Math.cos(Math.toRadians((double)(this.field_70177_z + 90.0F))) * newvelocity;
                  this.field_70179_y = Math.sin(Math.toRadians((double)(this.field_70177_z + 90.0F))) * newvelocity;
               } else {
                  if (newvelocity < -max_speed) {
                     newvelocity = -max_speed;
                  }

                  newvelocity = -newvelocity;
                  this.field_70159_w = Math.cos(Math.toRadians((double)(this.field_70177_z + 270.0F))) * newvelocity;
                  this.field_70179_y = Math.sin(Math.toRadians((double)(this.field_70177_z + 270.0F))) * newvelocity;
               }
            } else if (newvelocity >= (double)0.0F) {
               this.field_70159_w = Math.cos(Math.toRadians((double)(this.field_70177_z + 90.0F))) * newvelocity;
               this.field_70179_y = Math.sin(Math.toRadians((double)(this.field_70177_z + 90.0F))) * newvelocity;
            } else {
               this.field_70159_w = Math.cos(Math.toRadians((double)(this.field_70177_z + 270.0F))) * newvelocity * (double)-1.0F;
               this.field_70179_y = Math.sin(Math.toRadians((double)(this.field_70177_z + 270.0F))) * newvelocity * (double)-1.0F;
            }

            this.func_70091_d(this.field_70159_w, this.field_70181_x, this.field_70179_y);
            this.field_70181_x -= (double)0.25F;
            this.field_70159_w *= 0.95;
            this.field_70181_x *= 0.85;
            this.field_70179_y *= 0.95;
            if (this.field_70153_n != null && this.field_70153_n.field_70128_L) {
               this.field_70153_n = null;
            }
         }

      }
   }

   public void func_70043_V() {
      if (this.field_70153_n != null) {
         float f = -0.15F;
         this.field_70153_n.func_70107_b(this.field_70165_t - (double)f * Math.sin(Math.toRadians((double)this.field_70177_z)), this.field_70163_u + this.func_70042_X() + this.field_70153_n.func_70033_W(), this.field_70161_v + (double)f * Math.cos(Math.toRadians((double)this.field_70177_z)));
      }

   }

   protected void func_70908_e(boolean par1) {
      String s = "heart";
      if (!par1) {
         s = "smoke";
      }

      for(int i = 0; i < 20; ++i) {
         double d0 = this.field_70146_Z.nextGaussian() * 0.08;
         double d1 = this.field_70146_Z.nextGaussian() * 0.08;
         double d2 = this.field_70146_Z.nextGaussian() * 0.08;
         this.field_70170_p.func_72869_a(s, this.field_70165_t + (double)((this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 2.5F), this.field_70163_u + (double)0.5F + (double)this.field_70146_Z.nextFloat() * (double)1.5F, this.field_70161_v + (double)((this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 2.5F), d0, d1, d2);
      }

   }

   protected void func_70069_a(float par1) {
   }

   protected void func_70064_a(double par1, boolean par3) {
   }

   protected boolean func_70692_ba() {
      if (this.func_70631_g_()) {
         this.func_110163_bv();
         return false;
      } else if (this.field_70153_n != null) {
         return false;
      } else if (this.func_104002_bU()) {
         return false;
      } else {
         return !this.func_70909_n();
      }
   }

   public EntityAgeable func_90011_a(EntityAgeable entityageable) {
      return this.spawnBabyAnimal(entityageable);
   }

   public Ostrich spawnBabyAnimal(EntityAgeable par1EntityAgeable) {
      return new Ostrich(this.field_70170_p);
   }

   public boolean isWheat(ItemStack par1ItemStack) {
      return par1ItemStack != null && par1ItemStack.func_77973_b() == Items.field_151034_e;
   }

   public boolean func_70877_b(ItemStack par1ItemStack) {
      return par1ItemStack.func_77973_b() == OreSpawnMain.MyCrystalApple;
   }
}
