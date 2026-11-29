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
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;

public class Rat extends EntityMob {
   private GenericTargetSorter TargetSorter = null;
   private float moveSpeed = 0.25F;
   private String myowner = null;

   public Rat(World par1World) {
      super(par1World);
      this.func_70105_a(0.25F, 0.5F);
      this.func_70661_as().func_75491_a(true);
      this.field_70728_aV = 5;
      this.field_70174_ab = 10;
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(1, new EntityAIPanic(this, (double)1.35F));
      this.field_70714_bg.func_75776_a(2, new EntityAIMoveThroughVillage(this, (double)1.0F, false));
      this.field_70714_bg.func_75776_a(3, new MyEntityAIWanderALot(this, 10, (double)1.0F));
      this.field_70714_bg.func_75776_a(4, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
      this.field_70714_bg.func_75776_a(5, new EntityAILookIdle(this));
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, false));
      this.TargetSorter = new GenericTargetSorter(this);
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)OreSpawnMain.Rat_stats.attack);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_75682_a(20, (byte)0);
   }

   protected boolean func_70692_ba() {
      if (this.func_104002_bU()) {
         return false;
      } else {
         return this.myowner == null;
      }
   }

   public final int getAttacking() {
      return this.field_70180_af.func_75683_a(20);
   }

   public final void setAttacking(int par1) {
      this.field_70180_af.func_75692_b(20, (byte)par1);
   }

   public int mygetMaxHealth() {
      return OreSpawnMain.Rat_stats.health;
   }

   public int func_70658_aO() {
      return OreSpawnMain.Rat_stats.defense;
   }

   protected boolean func_70650_aV() {
      return true;
   }

   public void func_70636_d() {
      super.func_70636_d();
   }

   public void func_70071_h_() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70071_h_();
   }

   protected void func_70664_aZ() {
      super.func_70664_aZ();
      this.field_70181_x += (double)0.25F;
      this.field_70163_u += (double)0.25F;
   }

   protected String func_70639_aQ() {
      return "orespawn:ratlive";
   }

   protected String func_70621_aR() {
      return "orespawn:rathit";
   }

   protected String func_70673_aS() {
      return "orespawn:ratdead";
   }

   protected float func_70599_aP() {
      return 0.45F;
   }

   protected float func_70647_i() {
      return 1.0F;
   }

   protected Item func_146068_u() {
      return Items.field_151078_bh;
   }

   public void initCreature() {
   }

   public boolean func_70085_c(EntityPlayer par1EntityPlayer) {
      return false;
   }

   protected void func_70619_bc() {
      if (!this.field_70128_L) {
         super.func_70619_bc();
         if (this.field_70170_p.field_73012_v.nextInt(200) == 1) {
            this.func_70604_c((EntityLivingBase)null);
         }

         if (this.field_70170_p.field_73012_v.nextInt(5) == 1) {
            EntityLivingBase e = this.findSomethingToAttack();
            if (e != null) {
               this.setAttacking(1);
               this.func_70661_as().func_75497_a(e, (double)1.25F);
               if (this.func_70068_e(e) < (double)4.0F && (this.field_70146_Z.nextInt(8) == 0 || this.field_70146_Z.nextInt(7) == 1)) {
                  this.func_70652_k(e);
               }
            } else {
               this.setAttacking(0);
               if (this.myowner != null) {
                  EntityPlayer p = this.field_70170_p.func_72924_a(this.myowner);
                  if (p != null) {
                     if (this.func_70068_e(p) > (double)64.0F) {
                        this.func_70661_as().func_75497_a(p, (double)1.75F);
                     }

                     if (this.func_70068_e(p) > (double)256.0F) {
                        this.func_70107_b(p.field_70165_t + (double)this.field_70170_p.field_73012_v.nextFloat() - (double)this.field_70170_p.field_73012_v.nextFloat(), p.field_70163_u, p.field_70161_v + (double)this.field_70170_p.field_73012_v.nextFloat() - (double)this.field_70170_p.field_73012_v.nextFloat());
                     }
                  }
               }
            }
         }

         if (this.field_70170_p.field_73012_v.nextInt(250) == 1) {
            this.func_70691_i(1.0F);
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
         } else if (par1EntityLiving instanceof Irukandji) {
            return false;
         } else if (par1EntityLiving instanceof Skate) {
            return false;
         } else if (par1EntityLiving instanceof Whale) {
            return false;
         } else if (par1EntityLiving instanceof Flounder) {
            return false;
         } else if (par1EntityLiving instanceof Rat) {
            return false;
         } else if (par1EntityLiving instanceof Ghost) {
            return false;
         } else if (par1EntityLiving instanceof GhostSkelly) {
            return false;
         } else if (par1EntityLiving instanceof DungeonBeast) {
            return false;
         } else {
            if (par1EntityLiving instanceof EntityPlayer) {
               EntityPlayer p = (EntityPlayer)par1EntityLiving;
               if (p.field_71075_bZ.field_75098_d) {
                  return false;
               }

               if (this.myowner != null) {
                  if (this.myowner.equals(p.func_110124_au().toString())) {
                     return false;
                  }

                  if (OreSpawnMain.RatPlayerFriendly != 0) {
                     return false;
                  }
               }
            }

            if (this.myowner != null && par1EntityLiving instanceof EntityTameable) {
               EntityTameable e = (EntityTameable)par1EntityLiving;
               if (OreSpawnMain.RatPetFriendly != 0 && e.func_70909_n()) {
                  return false;
               }

               if (e.func_152113_b() != null && this.myowner.equals(e.func_152113_b())) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   private EntityLivingBase findSomethingToAttack() {
      if (OreSpawnMain.PlayNicely != 0) {
         return null;
      } else {
         List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)9.0F, (double)2.0F, (double)9.0F));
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

   public void setOwner(EntityLivingBase e) {
      EntityPlayer p = null;
      if (e != null && e instanceof EntityPlayer) {
         p = (EntityPlayer)e;
         String s = p.func_110124_au().toString();
         if (s != null) {
            this.myowner = s;
         }
      }

   }

   public void func_70014_b(NBTTagCompound par1NBTTagCompound) {
      super.func_70014_b(par1NBTTagCompound);
      if (this.myowner == null) {
         this.myowner = "null";
      }

      par1NBTTagCompound.func_74778_a("MyOwner", this.myowner);
   }

   public void func_70037_a(NBTTagCompound par1NBTTagCompound) {
      super.func_70037_a(par1NBTTagCompound);
      this.myowner = par1NBTTagCompound.func_74779_i("MyOwner");
      if (this.myowner != null && this.myowner.equals("null")) {
         this.myowner = null;
      }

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

   public boolean func_70601_bi() {
      int sc = 0;

      for(int k = -2; k < 2; ++k) {
         for(int j = -2; j < 2; ++j) {
            for(int i = 0; i < 5; ++i) {
               Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t + j, (int)this.field_70163_u + i, (int)this.field_70161_v + k);
               if (bid == Blocks.field_150474_ac) {
                  TileEntityMobSpawner tileentitymobspawner = null;
                  tileentitymobspawner = (TileEntityMobSpawner)this.field_70170_p.func_147438_o((int)this.field_70165_t + j, (int)this.field_70163_u + i, (int)this.field_70161_v + k);
                  String s = tileentitymobspawner.func_145881_a().func_98276_e();
                  if (s != null && s.equals("Rat")) {
                     return true;
                  }
               }
            }
         }
      }

      if (!this.func_70814_o()) {
         return false;
      } else {
         if (this.field_70170_p.field_73011_w.field_76574_g == OreSpawnMain.DimensionID5) {
            if (this.field_70163_u > (double)50.0F) {
               return false;
            }

            for(int var10 = -1; var10 <= 1; ++var10) {
               for(int j = -1; j <= 1; ++j) {
                  Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t + j, (int)this.field_70163_u + 1, (int)this.field_70161_v + var10);
                  if (bid == Blocks.field_150350_a) {
                     ++sc;
                  }
               }
            }

            if (sc < 4) {
               return false;
            }
         }

         if (this.findBuddies() > 8) {
            return false;
         } else {
            return true;
         }
      }
   }

   private int findBuddies() {
      List var5 = this.field_70170_p.func_72872_a(Rat.class, this.field_70121_D.func_72314_b((double)20.0F, (double)10.0F, (double)20.0F));
      return var5.size();
   }
}
