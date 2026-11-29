package danger.orespawn;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class Whale extends EntityAnimal {
   private float moveSpeed = 0.35F;
   private int spray = 0;
   private int spray_timer = 0;
   private int closest = 99999;
   private int tx = 0;
   private int ty = 0;
   private int tz = 0;

   public Whale(World par1World) {
      super(par1World);
      this.func_70105_a(1.5F, 2.5F);
      this.moveSpeed = 0.35F;
      this.field_70174_ab = 100;
      this.field_70728_aV = 40;
      this.func_70661_as().func_75491_a(false);
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(1, new EntityAIMate(this, (double)1.0F));
      this.field_70714_bg.func_75776_a(2, new EntityAITempt(this, (double)1.2F, Items.field_151115_aP, false));
      this.field_70714_bg.func_75776_a(4, new EntityAIPanic(this, (double)1.5F));
      this.field_70714_bg.func_75776_a(5, new EntityAIWatchClosest(this, EntityPlayer.class, 12.0F));
      this.field_70714_bg.func_75776_a(6, new MyEntityAIWander(this, 1.0F));
      this.field_70714_bg.func_75776_a(7, new EntityAILookIdle(this));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)0.0F);
   }

   protected void func_70088_a() {
      super.func_70088_a();
   }

   public void func_70071_h_() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70071_h_();
      if (this.spray == 0) {
         if (this.spray_timer > 0) {
            --this.spray_timer;
         }

         if (this.spray_timer == 0) {
            this.spray_timer = 250 + this.field_70170_p.field_73012_v.nextInt(250);
            this.spray = 25 + this.field_70170_p.field_73012_v.nextInt(25);
         }
      }

      if (this.field_70170_p.field_72995_K && this.spray > 0) {
         for(int i = 0; i < 20; ++i) {
            double d = this.field_70170_p.field_73012_v.nextDouble() * (double)0.75F;
            d *= d;
            double dir = this.field_70170_p.field_73012_v.nextDouble() * (double)2.0F * Math.PI;
            dir -= Math.PI;
            double dx = Math.cos(dir) * d / (double)2.0F;
            double dz = Math.sin(dir) * d / (double)2.0F;
            ++dir;
            if (i < 10) {
               this.field_70170_p.func_72869_a("bubble", this.field_70165_t + dx, this.field_70163_u + (double)1.0F + d, this.field_70161_v + dz, Math.cos(dir) * (double)this.field_70170_p.field_73012_v.nextFloat() / (double)4.0F, (double)(this.field_70170_p.field_73012_v.nextFloat() * 2.0F), Math.sin(dir) * (double)this.field_70170_p.field_73012_v.nextFloat() / (double)4.0F);
            } else {
               this.field_70170_p.func_72869_a("splash", this.field_70165_t + dx, this.field_70163_u + (double)1.0F + d, this.field_70161_v + dz, Math.cos(dir) * (double)this.field_70170_p.field_73012_v.nextFloat() / (double)4.0F, (double)(this.field_70170_p.field_73012_v.nextFloat() * 2.0F), Math.sin(dir) * (double)this.field_70170_p.field_73012_v.nextFloat() / (double)4.0F);
            }
         }

         --this.spray;
      }

      if (this.field_70170_p.field_73012_v.nextInt(200) == 1) {
         this.func_70691_i(1.0F);
      }

   }

   public boolean func_70650_aV() {
      return true;
   }

   public boolean func_70648_aU() {
      return true;
   }

   public int mygetMaxHealth() {
      return 100;
   }

   protected String func_70639_aQ() {
      return "splash";
   }

   protected String func_70621_aR() {
      return "orespawn:little_splat";
   }

   protected String func_70673_aS() {
      return "orespawn:big_splat";
   }

   protected float func_70599_aP() {
      return 0.9F;
   }

   protected float func_70647_i() {
      return 0.5F;
   }

   protected Item func_146068_u() {
      return Items.field_151115_aP;
   }

   private void dropItemRand(Item index, int par1) {
      EntityItem var3 = new EntityItem(this.field_70170_p, this.field_70165_t + (double)OreSpawnMain.OreSpawnRand.nextInt(4) - (double)OreSpawnMain.OreSpawnRand.nextInt(4), this.field_70163_u + (double)1.0F, this.field_70161_v + (double)OreSpawnMain.OreSpawnRand.nextInt(4) - (double)OreSpawnMain.OreSpawnRand.nextInt(4), new ItemStack(index, par1, 0));
      this.field_70170_p.func_72838_d(var3);
   }

   protected void func_70628_a(boolean par1, int par2) {
      int var3 = 0;
      var3 = this.field_70146_Z.nextInt(25);
      var3 += 20;

      for(int var4 = 0; var4 < var3; ++var4) {
         this.dropItemRand(Items.field_151115_aP, 1);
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

   protected void func_70629_bd() {
      super.func_70629_bd();
      if (!this.field_70128_L) {
         if (this.field_70170_p.field_73012_v.nextInt(200) == 1) {
            this.func_70604_c((EntityLivingBase)null);
         }

         if (!this.func_70090_H() && this.field_70170_p.field_73012_v.nextInt(20) == 0) {
            this.closest = 99999;
            this.tx = this.ty = this.tz = 0;

            for(int i = 1; i < 11; ++i) {
               int j = i;
               if (i > 4) {
                  j = 4;
               }

               if (this.scan_it((int)this.field_70165_t, (int)this.field_70163_u - 1, (int)this.field_70161_v, i, j, i)) {
                  break;
               }

               if (i >= 5) {
                  ++i;
               }
            }

            if (this.closest < 99999) {
               this.func_70661_as().func_75492_a((double)this.tx, (double)(this.ty - 1), (double)this.tz, (double)1.0F);
            } else {
               if (this.field_70170_p.field_73012_v.nextInt(25) == 1) {
                  this.func_70691_i(-4.0F);
               }

               if (this.func_110143_aJ() <= 0.0F) {
                  this.func_70106_y();
                  return;
               }
            }
         }

         if (this.func_70090_H() && this.field_70170_p.field_73012_v.nextInt(50) == 0) {
            this.func_85030_a("splash", 1.0F, this.field_70170_p.field_73012_v.nextFloat() * 0.2F + 0.9F);
            this.func_70691_i(1.0F);
         }

      }
   }

   private int findBuddies() {
      List var5 = this.field_70170_p.func_72872_a(Whale.class, this.field_70121_D.func_72314_b((double)32.0F, (double)8.0F, (double)32.0F));
      return var5.size();
   }

   public boolean func_70601_bi() {
      if (this.field_70163_u < (double)50.0F) {
         return false;
      } else if (!this.field_70170_p.func_72935_r()) {
         return false;
      } else if (this.field_70170_p.field_73012_v.nextInt(50) != 1) {
         return false;
      } else {
         return this.findBuddies() <= 0;
      }
   }

   protected boolean func_70692_ba() {
      if (this.func_70631_g_()) {
         this.func_110163_bv();
         return false;
      } else {
         return !this.func_104002_bU();
      }
   }

   public EntityAgeable func_90011_a(EntityAgeable entityageable) {
      return this.spawnBabyAnimal(entityageable);
   }

   public Whale spawnBabyAnimal(EntityAgeable par1EntityAgeable) {
      return new Whale(this.field_70170_p);
   }

   public boolean isWheat(ItemStack par1ItemStack) {
      return par1ItemStack != null && par1ItemStack.func_77973_b() == Items.field_151115_aP;
   }

   public boolean func_70877_b(ItemStack par1ItemStack) {
      return par1ItemStack.func_77973_b() == OreSpawnMain.MyCrystalApple;
   }
}
