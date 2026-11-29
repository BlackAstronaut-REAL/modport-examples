package danger.orespawn;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class Beaver extends EntityAnimal {
   private float moveSpeed = 0.15F;
   private GenericTargetSorter TargetSorter = null;
   private int closest = 99999;
   private int tx = 0;
   private int ty = 0;
   private int tz = 0;

   public Beaver(World par1World) {
      super(par1World);
      this.func_70105_a(0.6F, 0.8F);
      this.moveSpeed = 0.2F;
      this.field_70174_ab = 100;
      this.func_70661_as().func_75491_a(false);
      this.field_70728_aV = 5;
      this.TargetSorter = new GenericTargetSorter(this);
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(1, new EntityAIMate(this, (double)1.0F));
      this.field_70714_bg.func_75776_a(2, new EntityAIAvoidEntity(this, EntityMob.class, 8.0F, (double)1.0F, (double)1.5F));
      this.field_70714_bg.func_75776_a(4, new EntityAIPanic(this, (double)1.5F));
      this.field_70714_bg.func_75776_a(5, new EntityAIAvoidEntity(this, EntityPlayer.class, 8.0F, (double)1.0F, (double)1.5F));
      this.field_70714_bg.func_75776_a(6, new EntityAIWatchClosest(this, EntityPlayer.class, 6.0F));
      this.field_70714_bg.func_75776_a(7, new MyEntityAIWanderALot(this, 10, (double)1.0F));
      this.field_70714_bg.func_75776_a(8, new EntityAILookIdle(this));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
   }

   protected void func_70088_a() {
      super.func_70088_a();
   }

   public void func_70071_h_() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70071_h_();
   }

   public boolean isWood(Block bid) {
      if (bid != Blocks.field_150364_r && bid != OreSpawnMain.MyDT && bid != OreSpawnMain.MySkyTreeLog) {
         return bid == Blocks.field_150422_aJ || bid == Blocks.field_150396_be || bid == Blocks.field_150472_an;
      } else {
         return true;
      }
   }

   private boolean scan_it(int x, int y, int z, int dx, int dy, int dz) {
      int found = 0;

      for(int i = -dy; i <= dy; ++i) {
         for(int j = -dz; j <= dz; ++j) {
            Block bid = this.field_70170_p.func_147439_a(x + dx, y + i, z + j);
            if (this.isWood(bid)) {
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
            if (this.isWood(bid)) {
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
            if (this.isWood(bid)) {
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
            if (this.isWood(bid)) {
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
            if (this.isWood(bid)) {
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
            if (this.isWood(bid)) {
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

   private ItemStack dropItemRand(Item index, int par1) {
      EntityItem var3 = null;
      ItemStack is = new ItemStack(index, par1, 0);
      var3 = new EntityItem(this.field_70170_p, this.field_70165_t + (double)OreSpawnMain.OreSpawnRand.nextInt(4) - (double)OreSpawnMain.OreSpawnRand.nextInt(4), this.field_70163_u + (double)4.0F + (double)this.field_70170_p.field_73012_v.nextInt(4), this.field_70161_v + (double)OreSpawnMain.OreSpawnRand.nextInt(4) - (double)OreSpawnMain.OreSpawnRand.nextInt(4), is);
      if (var3 != null) {
         this.field_70170_p.func_72838_d(var3);
      }

      return is;
   }

   public void breakRecursor(World world, int x, int y, int z, int xf, int yf, int zf, int recursion) {
      int var7 = 1;
      if (recursion <= 200) {
         for(int var9 = -var7; var9 <= var7; ++var9) {
            for(int var10 = -var7; var10 <= var7; ++var10) {
               for(int var11 = -var7; var11 <= var7; ++var11) {
                  if ((var9 != 0 || var10 != 0 || var11 != 0) && (x + var9 != xf || y + var10 != yf || z + var11 != zf) && (recursion <= 0 || x + var9 < xf - var7 || x + var9 > xf + var7 || y + var10 < yf - var7 || y + var10 > yf + var7 || z + var11 < zf - var7 || z + var11 > zf + var7)) {
                     Block var12 = world.func_147439_a(x + var9, y + var10, z + var11);
                     if (this.isWood(var12)) {
                        world.func_147465_d(x + var9, y + var10, z + var11, Blocks.field_150350_a, 0, 2);
                        this.dropItemRand(Item.func_150898_a(var12), 1);
                        this.breakRecursor(world, x + var9, y + var10, z + var11, x, y, z, recursion + 1);
                     }
                  }
               }
            }
         }

      }
   }

   protected void func_70629_bd() {
      if (!this.field_70128_L) {
         if (this.field_70170_p.field_73012_v.nextInt(200) == 1) {
            this.func_70604_c((EntityLivingBase)null);
         }

         if ((this.field_70170_p.field_73012_v.nextInt(30) == 0 && this.getBeaverHealth() < this.mygetMaxHealth() || this.field_70170_p.field_73012_v.nextInt(350) == 1) && OreSpawnMain.PlayNicely == 0) {
            this.closest = 99999;
            this.tx = this.ty = this.tz = 0;

            for(int i = 1; i < 11; ++i) {
               int j = i;
               if (i > 2) {
                  j = 2;
               }

               if (this.scan_it((int)this.field_70165_t, (int)this.field_70163_u + 1, (int)this.field_70161_v, i, j, i)) {
                  break;
               }

               if (i >= 6) {
                  ++i;
               }
            }

            int var4 = 0;
            if (this.closest < 99999) {
               this.func_70661_as().func_75492_a((double)this.tx, (double)this.ty, (double)this.tz, (double)1.0F);
               if (this.closest < 12) {
                  if (this.field_70170_p.func_82736_K().func_82766_b("mobGriefing")) {
                     this.field_70170_p.func_147465_d(this.tx, this.ty, this.tz, Blocks.field_150350_a, 0, 2);
                     this.breakRecursor(this.field_70170_p, this.tx, this.ty, this.tz, this.tx, this.ty, this.tz, var4);
                  }

                  this.func_70691_i(1.0F);
                  this.func_85030_a("orespawn:chainsaw", 1.0F, this.field_70170_p.field_73012_v.nextFloat() * 0.2F + 0.9F);
               }
            }
         }

         if (this.field_70170_p.field_73012_v.nextInt(200) == 1) {
            Beaver buddy = this.findBuddy();
            if (buddy != null) {
               this.func_70661_as().func_75492_a(buddy.field_70165_t, buddy.field_70163_u, buddy.field_70161_v, (double)0.5F);
            }
         }

         super.func_70629_bd();
      }
   }

   private Beaver findBuddy() {
      List var5 = this.field_70170_p.func_72872_a(Beaver.class, this.field_70121_D.func_72314_b((double)16.0F, (double)6.0F, (double)16.0F));
      Collections.sort(var5, this.TargetSorter);
      Iterator var2 = var5.iterator();
      Entity var3 = null;
      Beaver var4 = null;
      if (var2.hasNext()) {
         var3 = (Entity)var2.next();
         var4 = (Beaver)var3;
         return var4;
      } else {
         return null;
      }
   }

   public boolean func_70650_aV() {
      return true;
   }

   public boolean func_70648_aU() {
      return true;
   }

   public int mygetMaxHealth() {
      return 15;
   }

   public int getBeaverHealth() {
      return (int)this.func_110143_aJ();
   }

   protected String func_70639_aQ() {
      return null;
   }

   protected String func_70621_aR() {
      return "orespawn:scorpion_hit";
   }

   protected String func_70673_aS() {
      return "orespawn:cryo_death";
   }

   protected float func_70599_aP() {
      return 0.4F;
   }

   protected Item func_146068_u() {
      return Items.field_151147_al;
   }

   protected float func_70647_i() {
      return this.func_70631_g_() ? (this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.1F + 1.5F : (this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.1F + 1.0F;
   }

   public boolean func_70601_bi() {
      if (this.field_70163_u < (double)50.0F) {
         return false;
      } else if (this.field_70163_u > (double)100.0F) {
         return false;
      } else {
         Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t, (int)this.field_70163_u - 1, (int)this.field_70161_v);
         return bid == Blocks.field_150346_d || bid == Blocks.field_150349_c || bid == Blocks.field_150329_H || bid == Blocks.field_150362_t;
      }
   }

   protected boolean func_70692_ba() {
      return false;
   }

   public EntityAgeable func_90011_a(EntityAgeable entityageable) {
      return this.spawnBabyAnimal(entityageable);
   }

   public Beaver spawnBabyAnimal(EntityAgeable par1EntityAgeable) {
      return new Beaver(this.field_70170_p);
   }

   public boolean isWheat(ItemStack par1ItemStack) {
      return par1ItemStack != null && par1ItemStack.func_77973_b() == Items.field_151034_e;
   }

   public boolean func_70877_b(ItemStack par1ItemStack) {
      return par1ItemStack.func_77973_b() == OreSpawnMain.MyCrystalApple;
   }
}
