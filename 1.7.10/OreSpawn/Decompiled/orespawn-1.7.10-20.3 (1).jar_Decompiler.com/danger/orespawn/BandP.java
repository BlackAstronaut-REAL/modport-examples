package danger.orespawn;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMoveIndoors;
import net.minecraft.entity.ai.EntityAIMoveThroughVillage;
import net.minecraft.entity.ai.EntityAIOpenDoor;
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
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.world.World;

public class BandP extends EntityMob {
   private GenericTargetSorter TargetSorter = null;
   private float moveSpeed = 0.32F;
   private int whatset = 0;
   private int whatami = 0;
   public ItemStack[] MymainInventory = new ItemStack[100];
   int got_stuff = 0;

   public BandP(World par1World) {
      super(par1World);
      this.func_70105_a(0.75F, 1.75F);
      this.func_70661_as().func_75491_a(true);
      this.field_70728_aV = 1000;
      this.field_70174_ab = 2;
      this.TargetSorter = new GenericTargetSorter(this);
      this.field_70714_bg.func_75776_a(0, new EntityAIMoveThroughVillage(this, (double)0.5F, false));
      this.field_70714_bg.func_75776_a(1, new MyEntityAIWanderALot(this, 16, (double)0.5F));
      this.field_70714_bg.func_75776_a(2, new EntityAIWatchClosest(this, EntityPlayer.class, 10.0F));
      this.field_70714_bg.func_75776_a(3, new EntityAILookIdle(this));
      this.field_70714_bg.func_75776_a(4, new EntityAIOpenDoor(this, true));
      this.field_70714_bg.func_75776_a(5, new EntityAIMoveIndoors(this));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)OreSpawnMain.BandP_stats.attack);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_75682_a(20, (byte)0);
   }

   protected boolean func_70692_ba() {
      if (this.func_104002_bU()) {
         return false;
      } else {
         return this.got_stuff == 0;
      }
   }

   public void func_70071_h_() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70071_h_();
      if (!this.field_70170_p.field_72995_K && this.whatset == 0) {
         this.whatset = 1;
         this.whatami = this.field_70170_p.field_73012_v.nextInt(2);
         this.setWhat(this.whatami);
      }

   }

   public int mygetMaxHealth() {
      return OreSpawnMain.BandP_stats.health;
   }

   public int func_70658_aO() {
      return OreSpawnMain.BandP_stats.defense;
   }

   protected boolean func_70650_aV() {
      return true;
   }

   public void func_70636_d() {
      super.func_70636_d();
   }

   protected String func_70639_aQ() {
      return "mob.villager.idle";
   }

   protected String func_70621_aR() {
      return "mob.villager.hit";
   }

   protected String func_70673_aS() {
      return "mob.villager.death";
   }

   protected float func_70599_aP() {
      return 1.5F;
   }

   protected float func_70647_i() {
      return 1.0F;
   }

   protected Item func_146068_u() {
      return Items.field_151166_bC;
   }

   private ItemStack dropItemRand(Item index, int par1) {
      EntityItem var3 = null;
      if (index == null) {
         return null;
      } else {
         ItemStack is = new ItemStack(index, par1, 0);
         var3 = new EntityItem(this.field_70170_p, this.field_70165_t + (double)OreSpawnMain.OreSpawnRand.nextInt(2) - (double)OreSpawnMain.OreSpawnRand.nextInt(2), this.field_70163_u + (double)1.0F, this.field_70161_v + (double)OreSpawnMain.OreSpawnRand.nextInt(2) - (double)OreSpawnMain.OreSpawnRand.nextInt(2), is);
         if (var3 != null) {
            this.field_70170_p.func_72838_d(var3);
         }

         return is;
      }
   }

   protected void func_70628_a(boolean par1, int par2) {
      int var4 = 10 + this.field_70170_p.field_73012_v.nextInt(5);

      for(int i = 0; i < var4; ++i) {
         this.dropItemRand(Items.field_151166_bC, 1);
      }

      if (this.getWhat() == 0) {
         var4 = 2 + this.field_70170_p.field_73012_v.nextInt(3);

         for(int var7 = 0; var7 < var4; ++var7) {
            this.dropItemRand(OreSpawnMain.UraniumNugget, 1);
            this.dropItemRand(OreSpawnMain.TitaniumNugget, 1);
         }
      }

      for(int var8 = 0; var8 < this.MymainInventory.length; ++var8) {
         if (this.MymainInventory[var8] != null && this.MymainInventory[var8].field_77994_a != 0) {
            ItemStack is = this.dropItemRand(this.MymainInventory[var8].func_77973_b(), this.MymainInventory[var8].field_77994_a);
            if (this.MymainInventory[var8].field_77994_a == 1) {
               is.func_77964_b(this.MymainInventory[var8].func_77960_j());
            }
         }
      }

   }

   public boolean func_70085_c(EntityPlayer par1EntityPlayer) {
      return false;
   }

   public boolean func_70652_k(Entity par1Entity) {
      return super.func_70652_k(par1Entity);
   }

   protected void func_70619_bc() {
      if (!this.field_70128_L) {
         super.func_70619_bc();
         if (this.field_70170_p.field_73012_v.nextInt(12) == 1) {
            EntityLivingBase e = this.findSomethingToAttack();
            if (e != null) {
               this.func_70625_a(e, 10.0F, 10.0F);
               if (this.func_70068_e(e) < (double)9.0F) {
                  this.func_70652_k(e);
                  if (e instanceof EntityPlayer) {
                     EntityPlayer p = (EntityPlayer)e;
                     int k = -1;
                     int kp = -1;

                     for(int i = 0; i < this.MymainInventory.length; ++i) {
                        if (this.MymainInventory[i] == null) {
                           k = i;
                           break;
                        }
                     }

                     if (k >= 0) {
                        for(int var6 = p.field_71071_by.field_70460_b.length - 1; var6 >= 0; --var6) {
                           if (p.field_71071_by.field_70460_b[var6] != null) {
                              kp = var6;
                              break;
                           }
                        }

                        if (kp >= 0) {
                           this.MymainInventory[k] = p.field_71071_by.field_70460_b[kp];
                           p.field_71071_by.field_70460_b[kp] = null;
                           ++this.got_stuff;
                        }

                        if (kp < 0) {
                           for(int var7 = p.field_71071_by.field_70462_a.length - 1; var7 >= 0; --var7) {
                              if (p.field_71071_by.field_70462_a[var7] != null) {
                                 kp = var7;
                                 break;
                              }
                           }

                           if (kp >= 0) {
                              this.MymainInventory[k] = p.field_71071_by.field_70462_a[kp];
                              p.field_71071_by.field_70462_a[kp] = null;
                              ++this.got_stuff;
                           }
                        }
                     }
                  }
               } else {
                  this.func_70661_as().func_75497_a(e, (double)1.25F);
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
      } else if (!this.func_70635_at().func_75522_a(par1EntityLiving)) {
         return false;
      } else if (par1EntityLiving instanceof EntityPlayer) {
         EntityPlayer p = (EntityPlayer)par1EntityLiving;
         return !p.field_71075_bZ.field_75098_d;
      } else if (par1EntityLiving instanceof EntityVillager) {
         return true;
      } else if (par1EntityLiving instanceof Girlfriend) {
         return true;
      } else {
         return par1EntityLiving instanceof Boyfriend;
      }
   }

   private EntityLivingBase findSomethingToAttack() {
      if (OreSpawnMain.PlayNicely != 0) {
         return null;
      } else {
         List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)20.0F, (double)6.0F, (double)20.0F));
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

   public int getWhat() {
      return this.field_70180_af.func_75683_a(20);
   }

   public void setWhat(int par1) {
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
                  if (s != null && s.equals("Criminal")) {
                     return true;
                  }
               }
            }
         }
      }

      if (!this.field_70170_p.func_72935_r()) {
         return false;
      } else if (this.field_70163_u < (double)50.0F) {
         return false;
      } else if (this.field_70163_u < (double)100.0F) {
         return false;
      } else {
         BandP target = null;
         target = (BandP)this.field_70170_p.func_72857_a(BandP.class, this.field_70121_D.func_72314_b((double)32.0F, (double)12.0F, (double)32.0F), this);
         if (target != null) {
            return false;
         } else {
            EntityVillager target2 = null;
            target2 = (EntityVillager)this.field_70170_p.func_72857_a(EntityVillager.class, this.field_70121_D.func_72314_b((double)36.0F, (double)12.0F, (double)36.0F), this);
            if (target2 == null) {
               return false;
            } else {
               return true;
            }
         }
      }
   }

   public void func_70014_b(NBTTagCompound par1NBTTagCompound) {
      super.func_70014_b(par1NBTTagCompound);
      if (this.got_stuff != 0) {
         par1NBTTagCompound.func_74782_a("Inventory", this.writeToNBT(new NBTTagList()));
      }

      par1NBTTagCompound.func_74768_a("GotStuff", this.got_stuff);
   }

   public void func_70037_a(NBTTagCompound par1NBTTagCompound) {
      super.func_70037_a(par1NBTTagCompound);
      this.got_stuff = par1NBTTagCompound.func_74762_e("GotStuff");
      if (this.got_stuff != 0) {
         NBTTagList nbttaglist = par1NBTTagCompound.func_150295_c("Inventory", 10);
         this.readFromNBT(nbttaglist);
      }

   }

   public NBTTagList writeToNBT(NBTTagList par1NBTTagList) {
      for(int i = 0; i < this.MymainInventory.length; ++i) {
         if (this.MymainInventory[i] != null) {
            NBTTagCompound nbttagcompound = new NBTTagCompound();
            nbttagcompound.func_74774_a("Slot", (byte)i);
            this.MymainInventory[i].func_77955_b(nbttagcompound);
            par1NBTTagList.func_74742_a(nbttagcompound);
         }
      }

      return par1NBTTagList;
   }

   public void readFromNBT(NBTTagList par1NBTTagList) {
      this.MymainInventory = new ItemStack[100];

      for(int i = 0; i < par1NBTTagList.func_74745_c(); ++i) {
         NBTTagCompound nbttagcompound = par1NBTTagList.func_150305_b(i);
         int j = nbttagcompound.func_74771_c("Slot") & 255;
         ItemStack itemstack = ItemStack.func_77949_a(nbttagcompound);
         if (itemstack != null && j >= 0 && j < this.MymainInventory.length) {
            this.MymainInventory[j] = itemstack;
         }
      }

   }
}
