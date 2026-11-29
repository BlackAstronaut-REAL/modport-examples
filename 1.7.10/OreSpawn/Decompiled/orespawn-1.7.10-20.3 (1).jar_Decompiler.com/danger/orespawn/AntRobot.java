package danger.orespawn;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

public class AntRobot extends EntityLiving {
   private int boatPosRotationIncrements;
   private double boatX;
   private double boatY;
   private double boatZ;
   private double boatYaw;
   private double boatPitch;
   private int playing;
   private GenericTargetSorter TargetSorter;
   private float moveSpeed;
   private RenderSpiderRobotInfo renderdata;
   private int didonce;
   private int rideTicker;
   private int owned;

   public AntRobot(World par1World) {
      super(par1World);
      this.playing = 0;
      this.TargetSorter = null;
      this.moveSpeed = 0.3F;
      this.renderdata = new RenderSpiderRobotInfo();
      this.didonce = 0;
      this.rideTicker = 0;
      this.owned = 0;
      this.func_70105_a(2.75F, 1.25F);
      this.field_70153_n = null;
      this.TargetSorter = new GenericTargetSorter(this);
      this.field_70714_bg.func_75776_a(1, new EntityAIWatchClosest(this, EntityPlayer.class, 12.0F));
      this.field_70714_bg.func_75776_a(2, new EntityAILookIdle(this));
      this.field_70178_ae = true;
      this.field_70728_aV = OreSpawnMain.AntRobot_stats.health / 2;
   }

   public AntRobot(World par1World, double par2, double par4, double par6) {
      this(par1World);
      this.func_70107_b(par2, par4 + (double)this.field_70129_M, par6);
      this.field_70159_w = (double)0.0F;
      this.field_70181_x = (double)0.0F;
      this.field_70179_y = (double)0.0F;
      this.field_70169_q = par2;
      this.field_70167_r = par4;
      this.field_70166_s = par6;
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)OreSpawnMain.AntRobot_stats.health);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)OreSpawnMain.AntRobot_stats.attack);
   }

   protected boolean func_70692_ba() {
      return false;
   }

   public void setOwned() {
      this.owned = 1;
   }

   public int getOwned() {
      return this.owned;
   }

   public int func_70658_aO() {
      return OreSpawnMain.AntRobot_stats.defense;
   }

   protected void func_70619_bc() {
      EntityLivingBase e = null;
      if (!this.field_70128_L) {
         if (this.field_70153_n == null) {
            super.func_70619_bc();
            if (this.owned == 0 && this.field_70170_p.field_73013_u != EnumDifficulty.PEACEFUL) {
               if (this.field_70170_p.field_73012_v.nextInt(20) == 0) {
                  this.feetFindSomethingToHit();
               }

               if (this.field_70170_p.field_73012_v.nextInt(150) == 0) {
                  this.func_70624_b((EntityLivingBase)null);
               }

               e = this.func_70638_az();
               if (e != null && !e.func_70089_S()) {
                  this.func_70624_b((EntityLivingBase)null);
                  e = null;
               }

               if (e == null) {
                  e = this.findSomethingToAttack(2.0F, false);
               }

               if (e != null) {
                  this.func_70625_a(e, 10.0F, 10.0F);
                  if (this.func_70068_e(e) > (double)16.0F) {
                     double d1 = e.field_70161_v - this.field_70161_v;
                     double d2 = e.field_70165_t - this.field_70165_t;
                     double dd = Math.atan2(d1, d2);
                     this.goThisWay(0.2 * Math.cos(dd), 0.2 * Math.sin(dd));
                  }
               } else {
                  this.setAttacking(0);
               }

               if (e != null && this.field_70170_p.field_73012_v.nextInt(15) == 0) {
                  e = this.func_70638_az();
                  if (e == null) {
                     e = this.findSomethingToAttack(2.0F, true);
                  }

                  if (e != null) {
                     if (this.func_70068_e(e) < (double)((6.0F + e.field_70130_N / 2.0F) * (6.0F + e.field_70130_N / 2.0F))) {
                        this.setAttacking(1);
                        this.func_70652_k(e);
                     } else {
                        this.setAttacking(0);
                     }
                  } else {
                     this.setAttacking(0);
                  }
               }
            }

         }
      }
   }

   protected void func_70629_bd() {
      if (this.field_70153_n == null) {
         super.func_70629_bd();
      }
   }

   private void initLegData() {
      if (this.renderdata == null) {
         this.renderdata = new RenderSpiderRobotInfo();
      }

      for(int i = 0; i < 6; ++i) {
         this.renderdata.ycurrentangle[i] = 0.0F;
         this.renderdata.ywantedangle[i] = 0.0F;
         this.renderdata.ydisplayangle[i] = 0.0F;
         this.renderdata.yvelocity[i] = 0.0F;
         this.renderdata.ymid[i] = 0.0F;
         this.renderdata.yoff[i] = 0.0F;
         this.renderdata.yrange[i] = 0.0F;
         this.renderdata.udcurrentangle[i] = 0.0F;
         this.renderdata.udwantedangle[i] = 0.0F;
         this.renderdata.uddisplayangle[i] = 0.0F;
         this.renderdata.udvelocity[i] = 0.0F;
         this.renderdata.p1xangle[i] = (Math.PI / 4D);
         this.renderdata.p2xangle[i] = (double)0.0F;
         this.renderdata.p3xangle[i] = (-Math.PI / 4D);
         this.renderdata.pxvelocity[i] = 0.0F;
         this.renderdata.foot_xpos[i] = (float)this.field_70165_t;
         this.renderdata.foot_ypos[i] = (float)this.field_70163_u;
         this.renderdata.foot_zpos[i] = (float)this.field_70161_v;
         this.renderdata.realposx[i] = 0.0F;
         this.renderdata.realposy[i] = 0.0F;
         this.renderdata.realposz[i] = 0.0F;
         this.renderdata.legoff[i] = 0.0F;
         this.renderdata.footup[i] = 1;
         this.renderdata.uppoint[i] = 0.0F;
         this.renderdata.footingticker[i] = 0;
         this.renderdata.gpcounter = 0;
         if (i == 0) {
            this.renderdata.legoff[i] = 0.75F;
            this.renderdata.ymid[i] = 0.0F;
            this.renderdata.yrange[i] = 0.2617994F;
            this.renderdata.pairedwith[i] = 1;
            this.renderdata.yoff[i] = -0.75F;
         }

         if (i == 1) {
            this.renderdata.legoff[i] = 0.75F;
            this.renderdata.ymid[i] = (float)Math.PI;
            this.renderdata.yrange[i] = -0.2617994F;
            this.renderdata.pairedwith[i] = 0;
            this.renderdata.yoff[i] = -0.75F;
         }

         if (i == 2) {
            this.renderdata.legoff[i] = 1.0F;
            this.renderdata.ymid[i] = (-(float)Math.PI / 4F);
            this.renderdata.yrange[i] = 0.2617994F;
            this.renderdata.pairedwith[i] = 3;
            this.renderdata.yoff[i] = -0.75F;
         }

         if (i == 3) {
            this.renderdata.legoff[i] = 1.0F;
            this.renderdata.ymid[i] = 3.9269907F;
            this.renderdata.yrange[i] = -0.2617994F;
            this.renderdata.pairedwith[i] = 2;
            this.renderdata.yoff[i] = -0.75F;
         }

         if (i == 4) {
            this.renderdata.legoff[i] = 1.15F;
            this.renderdata.ymid[i] = ((float)Math.PI / 4F);
            this.renderdata.yrange[i] = 0.2617994F;
            this.renderdata.pairedwith[i] = 5;
            this.renderdata.yoff[i] = -0.75F;
         }

         if (i == 5) {
            this.renderdata.legoff[i] = 1.15F;
            this.renderdata.ymid[i] = 2.3561945F;
            this.renderdata.yrange[i] = -0.2617994F;
            this.renderdata.pairedwith[i] = 4;
            this.renderdata.yoff[i] = -0.75F;
         }
      }

   }

   private float getNewVelocity(float v, float diff, float curval) {
      float tv = v * 18.0F;
      if (tv < 2.0F) {
         tv = 2.0F;
      }

      if (tv > 8.0F) {
         tv = 8.0F;
      }

      if (diff > 0.0F) {
         if ((double)diff < 0.008726646259971648 * (double)tv) {
            curval = 0.0F;
         } else {
            curval = (float)((double)curval + 0.004363323129985824 * (double)tv);
            if ((double)diff < 0.06981317007977318 * (double)tv) {
               curval = (float)((Math.PI / 180D) * (double)tv);
            }

            if ((double)diff < 0.03490658503988659 * (double)tv) {
               curval = (float)(0.008726646259971648 * (double)tv);
            }

            if ((double)curval > 0.06981317007977318 * (double)tv) {
               curval = (float)(0.06981317007977318 * (double)tv);
            }
         }
      } else if ((double)diff > -0.008726646259971648 * (double)tv) {
         curval = 0.0F;
      } else {
         curval = (float)((double)curval - 0.004363323129985824 * (double)tv);
         if ((double)diff > -0.06981317007977318 * (double)tv) {
            curval = -((float)((Math.PI / 180D) * (double)tv));
         }

         if ((double)diff > -0.03490658503988659 * (double)tv) {
            curval = -((float)(0.008726646259971648 * (double)tv));
         }

         if ((double)curval < -0.06981317007977318 * (double)tv) {
            curval = -((float)(0.06981317007977318 * (double)tv));
         }
      }

      return curval;
   }

   public void updateLegs() {
      if (this.field_70170_p.field_72995_K) {
         for(this.field_70177_z %= 360.0F; this.field_70177_z < 0.0F; this.field_70177_z += 360.0F) {
         }

         ++this.renderdata.gpcounter;
         if (this.didonce == 0) {
            this.didonce = 1;
            this.initLegData();
         }

         float d1 = (float)(this.field_70169_q - this.field_70165_t);
         float d2 = (float)(this.field_70167_r - this.field_70163_u);
         float d3 = (float)(this.field_70166_s - this.field_70161_v);
         float realv = (float)Math.sqrt((double)(d1 * d1 + d2 * d2 + d3 * d3));
         int i = 0;

         for(int var22 = 0; var22 < 6; ++var22) {
            int fcount = 0;
            int var10002 = this.renderdata.footingticker[var22]++;
            this.renderdata.realposx[var22] = (float)(this.field_70165_t - (double)this.renderdata.legoff[var22] * Math.sin(Math.toRadians(MathHelper.func_76138_g((double)(this.field_70177_z + 90.0F))) + (double)this.renderdata.ymid[var22]));
            this.renderdata.realposz[var22] = (float)(this.field_70161_v + (double)this.renderdata.legoff[var22] * Math.cos(Math.toRadians(MathHelper.func_76138_g((double)(this.field_70177_z + 90.0F))) + (double)this.renderdata.ymid[var22]));
            this.renderdata.realposy[var22] = (float)this.field_70163_u + this.renderdata.yoff[var22];
            int it = this.renderdata.footingticker[var22] + this.renderdata.footingticker[this.renderdata.pairedwith[var22]];
            if (it > 50 && this.renderdata.footingticker[var22] > this.renderdata.footingticker[this.renderdata.pairedwith[var22]]) {
               this.renderdata.footingticker[var22] = 0;
            }

            d1 = this.renderdata.realposx[var22] - this.renderdata.foot_xpos[var22];
            d2 = this.renderdata.realposy[var22] - this.renderdata.foot_ypos[var22];
            d3 = this.renderdata.realposz[var22] - this.renderdata.foot_zpos[var22];
            float dd = (float)Math.sqrt((double)(d1 * d1 + d2 * d2 + d3 * d3));
            dd *= 16.0F;
            float da = (float)(Math.abs((double)this.renderdata.ycurrentangle[var22] - (Math.toRadians(MathHelper.func_76138_g((double)this.field_70177_z)) + (double)this.renderdata.ymid[var22])) % (Math.PI * 2D));
            if ((double)da > Math.PI) {
               da = (float)((double)da - (Math.PI * 2D));
            }

            if ((double)da < -Math.PI) {
               da = (float)((double)da + (Math.PI * 2D));
            }

            da = Math.abs(da);
            if (dd > 144.0F || dd < 22.0F || da > Math.abs(this.renderdata.yrange[var22]) * 8.0F / 6.0F || (double)Math.abs(this.renderdata.udcurrentangle[var22]) > (double)1.25F || this.renderdata.footingticker[var22] == 0) {
               this.findNewFooting(var22);
               d1 = this.renderdata.realposx[var22] - this.renderdata.foot_xpos[var22];
               d2 = this.renderdata.realposy[var22] - this.renderdata.foot_ypos[var22];
               d3 = this.renderdata.realposz[var22] - this.renderdata.foot_zpos[var22];
               dd = (float)Math.sqrt((double)(d1 * d1 + d2 * d2 + d3 * d3));
               dd *= 16.0F;
            }

            float c1 = (float)((double)49.0F * Math.cos(this.renderdata.p2xangle[var22] - this.renderdata.p1xangle[var22]));
            float c2 = 49.0F;
            float c3 = (float)((double)49.0F * Math.cos(this.renderdata.p2xangle[var22] - this.renderdata.p3xangle[var22]));
            float cc = c1 + c2 + c3;
            float diff = cc - dd;
            this.renderdata.pxvelocity[var22] = this.getNewVelocity(realv, (float)((double)diff * Math.PI / (double)360.0F), this.renderdata.pxvelocity[var22]);
            if (this.renderdata.pxvelocity[var22] == 0.0F || Math.abs(diff) < 8.0F) {
               ++fcount;
            }

            double[] var44 = this.renderdata.p1xangle;
            var44[var22] += (double)this.renderdata.pxvelocity[var22];
            this.renderdata.p2xangle[var22] = (double)0.0F;
            this.renderdata.p3xangle[var22] = -this.renderdata.p1xangle[var22];
            if (this.renderdata.uppoint[var22] != 0.0F) {
               dd = (float)Math.atan2((double)dd, (double)(this.renderdata.realposy[var22] - this.renderdata.uppoint[var22]) * (double)16.0F);
            } else {
               dd = (float)Math.atan2((double)dd, (double)(this.renderdata.realposy[var22] - this.renderdata.foot_ypos[var22]) * (double)16.0F);
            }

            for(this.renderdata.udwantedangle[var22] = (float)((double)dd - (Math.PI / 2D)); (double)this.renderdata.udwantedangle[var22] > Math.PI; var45[var22] = (float)((double)var45[var22] - (Math.PI * 2D))) {
               var45 = this.renderdata.udwantedangle;
            }

            while((double)this.renderdata.udwantedangle[var22] < -Math.PI) {
               float[] var46 = this.renderdata.udwantedangle;
               var46[var22] = (float)((double)var46[var22] + (Math.PI * 2D));
            }

            double rhm = (double)this.renderdata.udwantedangle[var22];
            double rhdir = (double)this.renderdata.udcurrentangle[var22];

            double rdv;
            for(rdv = (rhm - rhdir) % (Math.PI * 2D); rdv > Math.PI; rdv -= (Math.PI * 2D)) {
            }

            while(rdv < -Math.PI) {
               rdv += (Math.PI * 2D);
            }

            diff = (float)rdv;
            this.renderdata.udvelocity[var22] = this.getNewVelocity(realv * 2.0F, diff, this.renderdata.udvelocity[var22]);
            if (this.renderdata.udvelocity[var22] == 0.0F || (double)Math.abs(diff) < 0.03490658503988659) {
               this.renderdata.uppoint[var22] = 0.0F;
               ++fcount;
            }

            for(rhdir += (double)this.renderdata.udvelocity[var22]; rhdir > Math.PI; rhdir -= (Math.PI * 2D)) {
            }

            while(rhdir < -Math.PI) {
               rhdir += (Math.PI * 2D);
            }

            dd = this.renderdata.udcurrentangle[var22] = (float)rhdir;
            this.renderdata.uddisplayangle[var22] = dd;
            d1 = this.renderdata.realposx[var22] - this.renderdata.foot_xpos[var22];
            d3 = this.renderdata.realposz[var22] - this.renderdata.foot_zpos[var22];
            dd = (float)Math.atan2((double)d3, (double)d1);
            rhm = (double)(this.renderdata.ywantedangle[var22] = dd);
            rhdir = (double)this.renderdata.ycurrentangle[var22];
            rdv = (rhm - rhdir) % (Math.PI * 2D);
            if (rdv > Math.PI) {
               rdv -= (Math.PI * 2D);
            }

            if (rdv < -Math.PI) {
               rdv += (Math.PI * 2D);
            }

            diff = (float)rdv;
            this.renderdata.yvelocity[var22] = this.getNewVelocity(realv, diff, this.renderdata.yvelocity[var22]);
            if (this.renderdata.yvelocity[var22] == 0.0F || (double)Math.abs(diff) < 0.03490658503988659) {
               ++fcount;
            }

            float[] var47 = this.renderdata.ycurrentangle;

            for(var47[var22] += this.renderdata.yvelocity[var22]; (double)this.renderdata.ycurrentangle[var22] > Math.PI; var47[var22] = (float)((double)var47[var22] - (Math.PI * 2D))) {
               var47 = this.renderdata.ycurrentangle;
            }

            while((double)this.renderdata.ycurrentangle[var22] < -Math.PI) {
               var47 = this.renderdata.ycurrentangle;
               var47[var22] = (float)((double)var47[var22] + (Math.PI * 2D));
            }

            for(dd = (float)((double)this.renderdata.ycurrentangle[var22] - Math.toRadians(MathHelper.func_76138_g((double)this.field_70177_z)) - (Math.PI / 2D)); (double)dd > Math.PI; dd = (float)((double)dd - (Math.PI * 2D))) {
            }

            while((double)dd < -Math.PI) {
               dd = (float)((double)dd + (Math.PI * 2D));
            }

            this.renderdata.ydisplayangle[var22] = dd;
            if (fcount == 3) {
               this.renderdata.footup[var22] = 0;
            }
         }

      }
   }

   private void findNewFooting(int i) {
      float f = 9.0F;
      int found = 0;
      float range = 0.0F;
      double rhdir = Math.toRadians((double)((this.field_70177_z + 90.0F) % 360.0F));
      double pi = 3.1415926545;
      this.renderdata.footingticker[i] = 0;
      float d1 = (float)(this.field_70165_t - this.field_70169_q);
      float d3 = (float)(this.field_70161_v - this.field_70166_s);
      double rhm = Math.atan2((double)d3, (double)d1);
      double velocity = Math.sqrt((double)(d1 * d1 + d3 * d3));
      double rdv = Math.abs(rhm - rhdir) % (pi * (double)2.0F);
      if (rdv > pi) {
         rdv -= pi * (double)2.0F;
      }

      rdv = Math.abs(rdv);
      if (Math.abs(velocity) < 0.01) {
         rdv = (double)0.0F;
      }

      range = this.renderdata.yrange[i];
      range *= 0.8F;
      if (Math.abs((this.field_70126_B - this.field_70177_z) % 360.0F) > 0.75F) {
         range = 0.0F;
      }

      if (i >= 4) {
         f = 4.0F;
      }

      if (rdv > (double)1.5F) {
         range = -range;
         f = 4.0F;
         if (i >= 4) {
            f = 9.0F;
         }
      }

      if (i == 0 || i == 1) {
         f = 6.0F;
      }

      float fx;
      float deffx = fx = (float)((double)this.renderdata.realposx[i] - (double)(f / 2.0F) * Math.sin(Math.toRadians(MathHelper.func_76138_g((double)(this.field_70177_z + 90.0F))) + (double)this.renderdata.ymid[i]));
      float fz;
      float deffz = fz = (float)((double)this.renderdata.realposz[i] + (double)(f / 2.0F) * Math.cos(Math.toRadians(MathHelper.func_76138_g((double)(this.field_70177_z + 90.0F))) + (double)this.renderdata.ymid[i]));
      float fy;
      float deffy = fy = this.renderdata.realposy[i] - 1.0F;
      float oldf = f;
      int span = 1;

      while(found == 0 && f > 2.5F) {
         fx = (float)((double)this.renderdata.realposx[i] - (double)f * Math.sin(Math.toRadians(MathHelper.func_76138_g((double)(this.field_70177_z + 90.0F))) + (double)this.renderdata.ymid[i] - (double)range));
         fz = (float)((double)this.renderdata.realposz[i] + (double)f * Math.cos(Math.toRadians(MathHelper.func_76138_g((double)(this.field_70177_z + 90.0F))) + (double)this.renderdata.ymid[i] - (double)range));
         fy = this.renderdata.realposy[i];

         for(int j = 8; found == 0 && j > -9; --j) {
            for(int m = -span; found == 0 && m <= span; ++m) {
               for(int n = -span; found == 0 && n <= span; ++n) {
                  Block blk = this.field_70170_p.func_147439_a((int)fx + m, (int)fy + j, (int)fz + n);
                  if (blk != Blocks.field_150350_a && this.field_70170_p.func_147439_a((int)fx + m, (int)fy + j, (int)fz + n).func_149688_o().func_76220_a()) {
                     d1 = this.renderdata.realposx[i] - (fx + (float)m);
                     float d2 = this.renderdata.realposy[i] - (fy + (float)j + 1.0F);
                     d3 = this.renderdata.realposz[i] - (fz + (float)n);
                     float dd = (float)Math.sqrt((double)(d1 * d1 + d2 * d2 + d3 * d3));
                     dd *= 16.0F;
                     if (!(dd > 144.0F)) {
                        fy += (float)(j + 1);
                        fx += (float)m;
                        fz += (float)n;
                        found = 1;
                        break;
                     }
                  }
               }
            }
         }

         --f;
         if (f < 2.5F && range != 0.0F) {
            range = 0.0F;
            span = 3;
            f = oldf;
         }
      }

      if (found == 0) {
         fx = deffx;
         fy = deffy;
         fz = deffz;
      }

      float sfx = this.renderdata.foot_xpos[i];
      float sfy = this.renderdata.foot_ypos[i];
      float sfz = this.renderdata.foot_zpos[i];
      this.renderdata.foot_xpos[i] = fx;
      this.renderdata.foot_ypos[i] = fy;
      this.renderdata.foot_zpos[i] = fz;
      if (this.renderdata.footup[i] == 0) {
         this.renderdata.footup[i] = 1;
         d1 = sfx - fx;
         float d2 = sfy - fy;
         d3 = sfz - fz;
         float dd = (float)Math.sqrt((double)(d1 * d1 + d2 * d2 + d3 * d3));
         dd *= 16.0F;
         d1 = (sfy + fy) / 2.0F;
         if (dd > 3.0F) {
            d1 += 0.3F;
         }

         if (dd > 24.0F) {
            d1 += 0.6F;
         }

         if (dd > 50.0F) {
            d1 += 0.6F;
         }

         this.renderdata.uppoint[i] = d1;
      }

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

   protected boolean func_70041_e_() {
      return true;
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.func_110163_bv();
      this.initLegData();
      int i = 0;
      this.field_70180_af.func_75682_a(20, i);
   }

   public RenderSpiderRobotInfo getRenderSpiderRobotInfo() {
      return this.renderdata;
   }

   public boolean func_70104_M() {
      return false;
   }

   public double func_70042_X() {
      return 0.55 + Math.cos((double)((float)this.rideTicker * 0.19F)) * 0.02;
   }

   public void func_70043_V() {
      if (this.field_70153_n != null) {
         float f = -1.25F;
         f = (float)((double)f + Math.cos((double)((float)this.rideTicker * 0.33F)) * 0.05);
         this.field_70153_n.func_70107_b(this.field_70165_t - (double)f * Math.sin(Math.toRadians((double)this.field_70177_z)), this.field_70163_u + this.func_70042_X() + this.field_70153_n.func_70033_W(), this.field_70161_v + (double)f * Math.cos(Math.toRadians((double)this.field_70177_z)));
      }

   }

   public boolean func_70097_a(DamageSource par1DamageSource, float par2) {
      if (par1DamageSource.func_76355_l().equals("inWall")) {
         return false;
      } else if (par1DamageSource.func_76355_l().equals("cactus")) {
         return false;
      } else if (par1DamageSource.func_76355_l().equals("inFire")) {
         return false;
      } else if (par1DamageSource.func_76355_l().equals("onFire")) {
         return false;
      } else if (par1DamageSource.func_76355_l().equals("magic")) {
         return false;
      } else if (par1DamageSource.func_76355_l().equals("starve")) {
         return false;
      } else {
         Entity e = par1DamageSource.func_76346_g();
         if (e != null && e instanceof EntityLiving) {
            this.func_70624_b((EntityLiving)e);
            this.func_70625_a(e, 20.0F, 20.0F);
         }

         return super.func_70097_a(par1DamageSource, par2);
      }
   }

   protected void func_70069_a(float par1) {
   }

   protected void func_70064_a(double par1, boolean par3) {
   }

   public boolean func_70067_L() {
      return !this.field_70128_L;
   }

   @SideOnly(Side.CLIENT)
   public void func_70056_a(double par1, double par3, double par5, float par7, float par8, int par9) {
      if (this.field_70153_n != null) {
         this.boatPosRotationIncrements = par9 + 8;
      } else {
         this.boatPosRotationIncrements = par9 + 6;
      }

      this.boatX = par1;
      this.boatY = par3;
      this.boatZ = par5;
      this.boatYaw = (double)par7;
      this.boatPitch = (double)par8;
   }

   @SideOnly(Side.CLIENT)
   public void func_70016_h(double par1, double par3, double par5) {
      if (this.field_70153_n == null) {
         super.func_70016_h(par1, par3, par5);
      }

   }

   public void func_70071_h_() {
      super.func_70071_h_();
      this.func_70015_d(0);
      if (this.field_70170_p.field_73013_u != EnumDifficulty.PEACEFUL && !this.field_70170_p.field_72995_K && this.field_70153_n != null && this.field_70170_p.field_73012_v.nextInt(50) == 0) {
         this.feetFindSomethingToHit();
      }

      if (this.field_70170_p.field_73013_u != EnumDifficulty.PEACEFUL && !this.field_70170_p.field_72995_K && this.field_70153_n != null && this.field_70170_p.field_73012_v.nextInt(9) == 0) {
         EntityLivingBase e = null;
         e = this.findSomethingToAttack(1.0F, true);
         if (e != null) {
            if (this.func_70068_e(e) < (double)((6.0F + e.field_70130_N / 2.0F) * (6.0F + e.field_70130_N / 2.0F))) {
               this.setAttacking(1);
               this.func_70652_k(e);
            }
         } else {
            this.setAttacking(0);
         }
      }

      float f = 4.0F;
      float dx = (float)((double)f * Math.cos(Math.toRadians((double)(this.field_70177_z - 80.0F))));
      float dz = (float)((double)f * Math.sin(Math.toRadians((double)(this.field_70177_z - 80.0F))));
      float dx2 = (float)((double)f * Math.cos(Math.toRadians((double)(this.field_70177_z - 90.0F))));
      float dz2 = (float)((double)f * Math.sin(Math.toRadians((double)(this.field_70177_z - 90.0F))));
      if (this.field_70170_p.field_73012_v.nextInt(18) == 0) {
         this.field_70170_p.func_72869_a("flame", this.field_70165_t + (double)dx, this.field_70163_u + (double)0.5F, this.field_70161_v + (double)dz, (double)(dx2 / f + (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) / 20.0F), (double)((this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) / 10.0F), (double)(dz2 / f + (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) / 20.0F));
      }

      if (this.field_70170_p.field_73012_v.nextInt(7) == 0) {
         this.field_70170_p.func_72869_a("smoke", this.field_70165_t + (double)dx, this.field_70163_u + (double)0.5F, this.field_70161_v + (double)dz, (double)(dx2 / f + (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) / 20.0F), (double)((this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) / 10.0F), (double)(dz2 / f + (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) / 20.0F));
      }

      if (this.field_70170_p.field_73012_v.nextInt(16) == 0) {
         this.field_70170_p.func_72869_a("fireworksSpark", this.field_70165_t + (double)dx, this.field_70163_u + (double)0.5F, this.field_70161_v + (double)dz, (double)(dx2 / f + (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) / 20.0F), (double)((this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) / 5.0F), (double)(dz2 / f + (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) / 20.0F));
      }

      dx = (float)((double)f * Math.cos(Math.toRadians((double)(this.field_70177_z - 100.0F))));
      dz = (float)((double)f * Math.sin(Math.toRadians((double)(this.field_70177_z - 100.0F))));
      if (this.field_70170_p.field_73012_v.nextInt(18) == 0) {
         this.field_70170_p.func_72869_a("flame", this.field_70165_t + (double)dx, this.field_70163_u + (double)0.5F, this.field_70161_v + (double)dz, (double)(dx2 / f + (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) / 20.0F), (double)((this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) / 10.0F), (double)(dz2 / f + (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) / 20.0F));
      }

      if (this.field_70170_p.field_73012_v.nextInt(7) == 0) {
         this.field_70170_p.func_72869_a("smoke", this.field_70165_t + (double)dx, this.field_70163_u + (double)0.5F, this.field_70161_v + (double)dz, (double)(dx2 / f + (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) / 20.0F), (double)((this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) / 10.0F), (double)(dz2 / f + (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) / 20.0F));
      }

      if (this.field_70170_p.field_73012_v.nextInt(16) == 0) {
         this.field_70170_p.func_72869_a("fireworksSpark", this.field_70165_t + (double)dx, this.field_70163_u + (double)0.5F, this.field_70161_v + (double)dz, (double)(dx2 / f + (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) / 20.0F), (double)((this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) / 5.0F), (double)(dz2 / f + (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) / 20.0F));
      }

   }

   public void func_70636_d() {
      List list = null;
      double velocity = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
      double d6 = (double)(this.field_70146_Z.nextFloat() * 2.0F - 1.0F);
      double d7 = (double)(this.field_70146_Z.nextInt(2) * 2 - 1) * 0.7;
      double obstruction_factor = (double)0.0F;
      double relative_g = (double)0.0F;
      double max_speed = 0.3;
      double gh = (double)1.75F;
      int dist = 2;
      if (!this.field_70128_L) {
         if (this.field_70153_n == null) {
            super.func_70636_d();
         }

         if (this.field_70181_x > (double)0.85F) {
            this.field_70181_x = (double)0.85F;
         }

         if (this.field_70181_x < (double)-0.85F) {
            this.field_70181_x = (double)-0.85F;
         }

         if (this.field_70159_w < (double)-1.25F) {
            this.field_70159_w = (double)-1.25F;
         }

         if (this.field_70159_w > (double)1.25F) {
            this.field_70159_w = (double)1.25F;
         }

         if (this.field_70179_y < (double)-1.25F) {
            this.field_70179_y = (double)-1.25F;
         }

         if (this.field_70179_y > (double)1.25F) {
            this.field_70179_y = (double)1.25F;
         }

         this.field_70169_q = this.field_70165_t;
         this.field_70167_r = this.field_70163_u;
         this.field_70166_s = this.field_70161_v;
         this.rideTicker += this.field_70170_p.field_73012_v.nextInt(3);
         if (this.playing > 0) {
            --this.playing;
         }

         if (this.field_70153_n != null && this.playing == 0 && this.field_70170_p.field_73012_v.nextInt(80) == 1) {
            this.field_70170_p.func_72956_a(this, "orespawn:robotspider", 0.35F, 1.0F);
            this.playing = 125;
         }

         if (this.field_70170_p.field_72995_K) {
            if (this.field_70153_n == null) {
               Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t, (int)((float)this.field_70163_u - (float)gh + 1.0F), (int)this.field_70161_v);
               if (bid == Blocks.field_150350_a) {
                  bid = this.field_70170_p.func_147439_a((int)this.field_70165_t, (int)((float)this.field_70163_u - (float)gh), (int)this.field_70161_v);
               }

               if (bid != Blocks.field_150350_a && bid != Blocks.field_150355_j && bid != Blocks.field_150358_i && bid != Blocks.field_150353_l && bid != Blocks.field_150356_k) {
                  this.field_70181_x += 0.12;
                  this.field_70163_u += 0.12;
                  this.boatY += 0.12;
               } else {
                  this.field_70181_x -= 0.002;
               }
            }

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
            } else {
               double d4 = this.field_70165_t + this.field_70159_w;
               double d5 = this.field_70163_u + this.field_70181_x;
               double d11 = this.field_70161_v + this.field_70179_y;
               this.func_70107_b(d4, d5, d11);
               this.field_70159_w *= 0.99;
               this.field_70181_x *= 0.95;
               this.field_70179_y *= 0.99;
            }

            this.updateLegs();
         } else {
            if (this.field_70153_n != null) {
               gh = (double)2.25F;
               Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t, (int)((float)this.field_70163_u - (float)gh), (int)this.field_70161_v);
               if (bid != Blocks.field_150350_a && bid != Blocks.field_150355_j && bid != Blocks.field_150358_i && bid != Blocks.field_150353_l && bid != Blocks.field_150356_k) {
                  this.field_70181_x += 0.06;
                  this.field_70163_u += 0.03;
               } else {
                  this.field_70181_x -= 0.02;
               }
            } else {
               Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t, (int)((float)this.field_70163_u - (float)gh + 1.0F), (int)this.field_70161_v);
               if (bid == Blocks.field_150350_a) {
                  bid = this.field_70170_p.func_147439_a((int)this.field_70165_t, (int)((float)this.field_70163_u - (float)gh), (int)this.field_70161_v);
               }

               if (bid != Blocks.field_150350_a && bid != Blocks.field_150355_j && bid != Blocks.field_150358_i && bid != Blocks.field_150353_l && bid != Blocks.field_150356_k) {
                  this.field_70181_x += 0.15;
                  this.field_70163_u += 0.15;
                  this.boatY += 0.15;
               } else {
                  this.field_70181_x -= 0.002;
               }
            }

            if (this.field_70153_n != null) {
               EntityPlayer pp = (EntityPlayer)this.field_70153_n;
               obstruction_factor = (double)0.0F;
               dist = 3;
               dist += (int)(velocity * (double)6.0F);

               for(int k = 1; k < dist; ++k) {
                  for(int i = 1; i < dist * 2; ++i) {
                     for(int j = -90; j <= 90; j += 30) {
                        double dx = (double)i * Math.cos(Math.toRadians((double)(this.field_70177_z + 90.0F + (float)j)));
                        double dz = (double)i * Math.sin(Math.toRadians((double)(this.field_70177_z + 90.0F + (float)j)));
                        Block var77 = this.field_70170_p.func_147439_a((int)(this.field_70165_t + dx), (int)this.field_70163_u - k, (int)(this.field_70161_v + dz));
                        if (var77 != Blocks.field_150350_a && var77 != Blocks.field_150355_j && var77 != Blocks.field_150358_i && var77 != Blocks.field_150353_l && var77 != Blocks.field_150356_k) {
                           obstruction_factor += 0.02;
                        }
                     }
                  }
               }

               this.field_70181_x += obstruction_factor * 0.05;
               this.field_70163_u += obstruction_factor * 0.05;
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

               relative_g = Math.abs(relative_g) * velocity;
               if (relative_g > (double)50.0F) {
                  relative_g = (double)0.0F;
               }

               this.field_70125_A = 0.0F;
               this.func_70101_b(this.field_70177_z, this.field_70125_A);
               double newvelocity = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
               double rr = Math.atan2(this.field_70153_n.field_70179_y, this.field_70153_n.field_70159_w);
               double rhm = Math.atan2(this.field_70179_y, this.field_70159_w);
               double rhdir = Math.toRadians((double)((this.field_70153_n.field_70177_z + 90.0F) % 360.0F));
               double rt = (double)0.0F;
               double pi = 3.1415926545;
               double deltav = (double)0.0F;
               float im = pp.field_70701_bs;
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
                     deltav = 0.05;
                  } else {
                     max_speed = (double)0.25F;
                     deltav = -0.05;
                  }

                  newvelocity += deltav;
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
               this.field_70159_w *= 0.98;
               this.field_70181_x *= 0.98;
               this.field_70179_y *= 0.98;
            }

            this.func_70091_d(this.field_70159_w, this.field_70181_x, this.field_70179_y);
            this.field_70159_w *= 0.8;
            this.field_70181_x *= 0.98;
            this.field_70179_y *= 0.8;
            if (this.field_70153_n != null && this.field_70153_n.field_70128_L) {
               this.field_70153_n = null;
            }
         }

      }
   }

   public void goThisWay(double mx, double mz) {
      this.field_70159_w = mx;
      this.field_70179_y = mz;
   }

   public boolean func_70650_aV() {
      return this.field_70153_n == null;
   }

   public void func_70014_b(NBTTagCompound par1NBTTagCompound) {
      super.func_70014_b(par1NBTTagCompound);
      par1NBTTagCompound.func_74768_a("AntRobotOwned", this.owned);
   }

   public void func_70037_a(NBTTagCompound par1NBTTagCompound) {
      super.func_70037_a(par1NBTTagCompound);
      this.owned = par1NBTTagCompound.func_74762_e("AntRobotOwned");
   }

   public float func_70053_R() {
      return 0.95F;
   }

   public boolean func_70085_c(EntityPlayer par1EntityPlayer) {
      ItemStack var2 = par1EntityPlayer.field_71071_by.func_70448_g();
      if (var2 != null && var2.field_77994_a <= 0) {
         par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
         var2 = null;
      }

      if (this.owned == 0) {
         return true;
      } else if (var2 != null && var2.func_77973_b() == Items.field_151042_j && par1EntityPlayer.func_70068_e(this) < (double)25.0F) {
         if (!this.field_70170_p.field_72995_K) {
            float f = this.func_110138_aP() - this.func_110143_aJ();
            if (f > 100.0F) {
               f = 100.0F;
            }

            if (f > 0.0F) {
               this.func_70691_i(f);
            }
         }

         if (!par1EntityPlayer.field_71075_bZ.field_75098_d) {
            --var2.field_77994_a;
            if (var2.field_77994_a <= 0) {
               par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
            }
         }

         return true;
      } else if (this.field_70153_n != null && this.field_70153_n instanceof EntityPlayer && this.field_70153_n != par1EntityPlayer) {
         return true;
      } else {
         if (!this.field_70170_p.field_72995_K && this.field_70153_n == null && par1EntityPlayer.func_70068_e(this) < (double)16.0F) {
            par1EntityPlayer.func_70078_a(this);
            this.field_70170_p.func_72956_a(this, "orespawn:robotspidermount", 0.45F, 1.0F);
         }

         return true;
      }
   }

   private void feetFindSomethingToHit() {
      if (OreSpawnMain.PlayNicely == 0) {
         List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)10.0F, (double)8.0F, (double)10.0F));
         Iterator var2 = var5.iterator();
         Entity var3 = null;
         EntityLivingBase var4 = null;

         while(var2.hasNext()) {
            var3 = (Entity)var2.next();
            var4 = (EntityLivingBase)var3;
            if (this.feetisSuitableTarget(var4, false)) {
               this.feetattackEntityAsMob(var4);
            }
         }

      }
   }

   private boolean feetisSuitableTarget(EntityLivingBase par1EntityLiving, boolean par2) {
      if (par1EntityLiving == null) {
         return false;
      } else if (par1EntityLiving == this) {
         return false;
      } else if (!par1EntityLiving.func_70089_S()) {
         return false;
      } else if (par1EntityLiving instanceof AntRobot) {
         return false;
      } else if (par1EntityLiving == this.field_70153_n) {
         return false;
      } else {
         MyUtils var10000 = OreSpawnMain.OreSpawnUtils;
         if (MyUtils.isIgnoreable(par1EntityLiving)) {
            return false;
         } else if (!this.func_70635_at().func_75522_a(par1EntityLiving)) {
            return false;
         } else {
            float d1 = (float)(par1EntityLiving.field_70165_t - this.field_70165_t);
            float d2 = (float)(par1EntityLiving.field_70163_u - this.field_70163_u);
            float d3 = (float)(par1EntityLiving.field_70161_v - this.field_70161_v);
            float dd = (float)Math.sqrt((double)(d1 * d1 + d2 * d2 + d3 * d3));
            if (dd > 9.0F) {
               return false;
            } else if (dd < 6.0F) {
               return false;
            } else if (par1EntityLiving instanceof EntityPlayer) {
               EntityPlayer p = (EntityPlayer)par1EntityLiving;
               return !p.field_71075_bZ.field_75098_d;
            } else {
               return true;
            }
         }
      }
   }

   public boolean feetattackEntityAsMob(Entity par1Entity) {
      boolean ret = false;
      if (par1Entity != null && par1Entity instanceof EntityLivingBase) {
         double ks = 0.6;
         double inair = 0.1;
         float f3 = (float)Math.atan2(par1Entity.field_70161_v - this.field_70161_v, par1Entity.field_70165_t - this.field_70165_t);
         ret = par1Entity.func_70097_a(DamageSource.func_76358_a(this), (float)OreSpawnMain.AntRobot_stats.attack / 10.0F);
         if (par1Entity.field_70128_L || par1Entity instanceof EntityPlayer) {
            inair *= (double)2.0F;
         }

         if (ret) {
            par1Entity.func_70024_g(Math.cos((double)f3) * ks, inair, Math.sin((double)f3) * ks);
         }
      }

      return ret;
   }

   private EntityLivingBase findSomethingToAttack(float distmul, boolean dircheck) {
      if (OreSpawnMain.PlayNicely != 0) {
         return null;
      } else {
         List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)12.0F * (double)distmul, (double)12.0F, (double)12.0F * (double)distmul));
         Iterator var2 = var5.iterator();
         Entity var3 = null;
         EntityLivingBase var4 = null;

         while(var2.hasNext()) {
            var3 = (Entity)var2.next();
            var4 = (EntityLivingBase)var3;
            if (this.isSuitableTarget(var4, dircheck)) {
               return var4;
            }
         }

         return null;
      }
   }

   private boolean isSuitableTarget(EntityLivingBase par1EntityLiving, boolean par2) {
      if (par1EntityLiving == null) {
         return false;
      } else if (par1EntityLiving == this) {
         return false;
      } else if (!par1EntityLiving.func_70089_S()) {
         return false;
      } else if (par1EntityLiving instanceof AntRobot) {
         return false;
      } else if (par1EntityLiving == this.field_70153_n) {
         return false;
      } else {
         MyUtils var10000 = OreSpawnMain.OreSpawnUtils;
         if (MyUtils.isIgnoreable(par1EntityLiving)) {
            return false;
         } else if (!this.func_70635_at().func_75522_a(par1EntityLiving)) {
            return false;
         } else {
            if (par2) {
               double rr = Math.atan2(par1EntityLiving.field_70161_v - this.field_70161_v, par1EntityLiving.field_70165_t - this.field_70165_t);
               double rhdir = Math.toRadians((double)((this.field_70177_z + 90.0F) % 360.0F));
               double pi = 3.1415926545;
               double rdd = Math.abs(rr - rhdir) % (pi * (double)2.0F);
               if (rdd > pi) {
                  rdd -= pi * (double)2.0F;
               }

               rdd = Math.abs(rdd);
               if (this.func_70068_e(par1EntityLiving) < (double)36.0F) {
                  return true;
               }

               if (rdd > (double)0.75F) {
                  return false;
               }
            }

            if (par1EntityLiving instanceof EntityPlayer) {
               EntityPlayer p = (EntityPlayer)par1EntityLiving;
               return !p.field_71075_bZ.field_75098_d;
            } else {
               return true;
            }
         }
      }
   }

   public boolean func_70652_k(Entity par1Entity) {
      boolean ret = false;
      if (par1Entity != null && par1Entity instanceof EntityLivingBase) {
         double ks = 0.7;
         double inair = 0.1;
         float f3 = (float)Math.atan2(par1Entity.field_70161_v - this.field_70161_v, par1Entity.field_70165_t - this.field_70165_t);
         ret = par1Entity.func_70097_a(DamageSource.func_76358_a(this), (float)OreSpawnMain.AntRobot_stats.attack);
         if (par1Entity.field_70128_L || par1Entity instanceof EntityPlayer) {
            inair *= (double)2.0F;
         }

         if (ret) {
            par1Entity.func_70024_g(Math.cos((double)f3) * ks, inair, Math.sin((double)f3) * ks);
         }
      }

      return ret;
   }

   public int getAttacking() {
      return this.field_70180_af.func_75679_c(20);
   }

   public void setAttacking(int par1) {
      this.field_70180_af.func_75692_b(20, par1);
   }

   protected Item func_146068_u() {
      return null;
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
      int i = 7 + this.field_70170_p.field_73012_v.nextInt(7);

      for(int var4 = 0; var4 < i; ++var4) {
         int var3 = this.field_70170_p.field_73012_v.nextInt(12);
         switch (var3) {
            case 0:
               is = this.dropItemRand(Items.field_151137_ax, 1);
               break;
            case 1:
               is = this.dropItemRand(Items.field_151107_aW, 1);
               break;
            case 2:
               is = this.dropItemRand(Items.field_151132_bS, 1);
               break;
            case 3:
               is = this.dropItemRand(Item.func_150898_a(Blocks.field_150451_bX), 1);
               break;
            case 4:
               is = this.dropItemRand(Item.func_150898_a(Blocks.field_150367_z), 1);
               break;
            case 5:
               is = this.dropItemRand(Item.func_150898_a(Blocks.field_150320_F), 1);
               break;
            case 6:
               is = this.dropItemRand(Item.func_150898_a(Blocks.field_150331_J), 1);
               break;
            case 7:
               is = this.dropItemRand(Item.func_150898_a(Blocks.field_150442_at), 1);
               break;
            case 8:
               is = this.dropItemRand(Item.func_150898_a(Blocks.field_150451_bX), 1);
               break;
            case 9:
               is = this.dropItemRand(Item.func_150898_a(Blocks.field_150445_bS), 1);
               break;
            case 10:
               is = this.dropItemRand(Items.field_151042_j, 1);
         }
      }

   }
}
