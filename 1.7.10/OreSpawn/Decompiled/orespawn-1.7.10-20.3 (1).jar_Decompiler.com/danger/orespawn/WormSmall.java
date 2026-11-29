package danger.orespawn;

import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;

public class WormSmall extends EntityMob {
   public int upcount = 50;
   public int downcount = 0;

   public WormSmall(World par1World) {
      super(par1World);
      this.func_70105_a(0.25F, 1.0F);
      this.func_70661_as().func_75491_a(true);
      this.field_70728_aV = 0;
      this.field_70145_X = true;
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.1F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)OreSpawnMain.WormSmall_stats.attack);
   }

   protected void func_70088_a() {
      super.func_70088_a();
   }

   protected boolean func_70692_ba() {
      return false;
   }

   protected float func_70599_aP() {
      return 0.5F;
   }

   protected float func_70647_i() {
      return 1.5F;
   }

   protected String func_70639_aQ() {
      return null;
   }

   protected String func_70621_aR() {
      return "orespawn:little_splat";
   }

   protected String func_70673_aS() {
      return null;
   }

   public boolean func_70104_M() {
      return true;
   }

   protected void func_82167_n(Entity par1Entity) {
   }

   protected void func_85033_bc() {
   }

   public int mygetMaxHealth() {
      return OreSpawnMain.WormSmall_stats.health;
   }

   public int func_70658_aO() {
      return OreSpawnMain.WormSmall_stats.defense;
   }

   protected boolean func_70650_aV() {
      return true;
   }

   public void func_70636_d() {
      EntityPlayer target = null;
      super.func_70636_d();
      target = (EntityPlayer)this.field_70170_p.func_72857_a(EntityPlayer.class, this.field_70121_D.func_72314_b((double)8.0F, (double)8.0F, (double)8.0F), this);
      if (target == null && OreSpawnMain.PlayNicely == 0) {
         this.upcount = this.field_70170_p.field_73012_v.nextInt(50);
         this.downcount = 0;
         Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t, (int)this.field_70163_u + 2, (int)this.field_70161_v);
         if (bid == Blocks.field_150329_H) {
            bid = Blocks.field_150350_a;
         }

         if (bid != Blocks.field_150350_a) {
            if (bid != Blocks.field_150349_c && bid != Blocks.field_150346_d && bid != Blocks.field_150348_b) {
               this.func_70106_y();
            }

            this.field_70181_x += (double)0.1F;
            this.field_70163_u += (double)0.05F;
         }
      } else if (this.upcount > 0) {
         --this.upcount;
         if (this.upcount == 0) {
            this.downcount = 100 + this.field_70170_p.field_73012_v.nextInt(150);
         }

         if (target != null) {
            this.pointAtEntity(target);
         }

         Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t, (int)(this.field_70163_u + (double)0.25F), (int)this.field_70161_v);
         if (bid == Blocks.field_150329_H) {
            bid = Blocks.field_150350_a;
         }

         if (bid != Blocks.field_150350_a) {
            if (bid != Blocks.field_150349_c && bid != Blocks.field_150346_d && bid != Blocks.field_150348_b) {
               this.func_70106_y();
            }

            this.field_70181_x += (double)0.15F;
            this.field_70163_u += (double)0.1F;
         }
      } else {
         if (this.downcount > 0) {
            --this.downcount;
         } else {
            this.upcount = 25 + this.field_70170_p.field_73012_v.nextInt(50);
         }

         Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t, (int)this.field_70163_u + 2, (int)this.field_70161_v);
         if (bid == Blocks.field_150329_H) {
            bid = Blocks.field_150350_a;
         }

         if (bid != Blocks.field_150350_a) {
            if (bid != Blocks.field_150349_c && bid != Blocks.field_150346_d && bid != Blocks.field_150348_b) {
               this.func_70106_y();
            }

            this.field_70181_x += (double)0.2F;
            this.field_70163_u += (double)0.05F;
         }
      }

      this.field_70181_x -= 0.01;
      this.field_70159_w = (double)0.0F;
      this.field_70179_y = (double)0.0F;
      this.field_70701_bs = 0.0F;
   }

   public void func_70071_h_() {
      if (this.func_104002_bU()) {
         this.field_70145_X = false;
      }

      super.func_70071_h_();
      this.field_70181_x *= (double)0.75F;
   }

   public void pointAtEntity(EntityLivingBase e) {
      double d1 = e.field_70165_t - this.field_70165_t;
      double d2 = e.field_70161_v - this.field_70161_v;
      float d = (float)Math.atan2(d2, d1);
      float f2 = (float)((double)d * (double)180.0F / Math.PI) - 90.0F;
      this.field_70177_z = this.field_70759_as = f2;
   }

   protected void func_70619_bc() {
      int bid = 0;
      EntityPlayer target = null;
      if (!this.field_70128_L) {
         super.func_70619_bc();
         if (OreSpawnMain.PlayNicely == 0) {
            target = (EntityPlayer)this.field_70170_p.func_72857_a(EntityPlayer.class, this.field_70121_D.func_72314_b((double)1.5F, (double)4.0F, (double)1.5F), this);
            if (target != null && target.field_71075_bZ.field_75098_d) {
               target = null;
            }

            if (target != null) {
               this.pointAtEntity(target);
               if (this.upcount > 0 && this.field_70170_p.field_73012_v.nextInt(15) == 1 && !target.field_71075_bZ.field_75098_d) {
                  super.func_70652_k(target);
                  if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                     ItemStack boots = target.func_71124_b(1);
                     if (boots != null) {
                        target.func_70062_b(1, (ItemStack)null);
                        bid = boots.func_77958_k() - boots.func_77960_j();
                        if (bid > 20) {
                           bid /= 20;
                        } else {
                           bid = 1;
                        }

                        boots.func_77972_a(bid, this);
                        EntityItem var3 = new EntityItem(this.field_70170_p, this.field_70165_t + (double)OreSpawnMain.OreSpawnRand.nextInt(5) - (double)OreSpawnMain.OreSpawnRand.nextInt(5), this.field_70163_u + (double)3.0F, this.field_70161_v + (double)OreSpawnMain.OreSpawnRand.nextInt(5) - (double)OreSpawnMain.OreSpawnRand.nextInt(5), boots);
                        this.field_70170_p.func_72838_d(var3);
                     }
                  }
               }
            }

         }
      }
   }

   protected boolean func_70041_e_() {
      return false;
   }

   protected void func_70069_a(float par1) {
   }

   protected void func_70064_a(double par1, boolean par3) {
   }

   public boolean func_145773_az() {
      return true;
   }

   public boolean func_70601_bi() {
      return !this.field_70170_p.func_72935_r();
   }

   public void initCreature() {
   }

   public boolean func_70097_a(DamageSource par1DamageSource, float par2) {
      boolean ret = false;
      if (par1DamageSource.func_76355_l().equals("inWall")) {
         return ret;
      } else {
         ret = super.func_70097_a(par1DamageSource, par2);
         return ret;
      }
   }

   protected Item func_146068_u() {
      return null;
   }
}
