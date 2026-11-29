package danger.orespawn;

import java.util.Collections;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMoveThroughVillage;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;

public class Robot2 extends EntityMob {
   private GenericTargetSorter TargetSorter = null;
   private RenderInfo renderdata = new RenderInfo();
   private int just_for_fun = 0;
   private float moveSpeed = 0.3F;

   public Robot2(World par1World) {
      super(par1World);
      this.func_70105_a(3.0F, 6.2F);
      this.func_70661_as().func_75491_a(true);
      this.field_70728_aV = 100;
      this.field_70174_ab = 200;
      this.field_70178_ae = true;
      this.TargetSorter = new GenericTargetSorter(this);
      this.renderdata = new RenderInfo();
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(1, new MyEntityAIWanderALot(this, 14, (double)1.0F));
      this.field_70714_bg.func_75776_a(2, new EntityAIMoveThroughVillage(this, (double)0.9F, false));
      this.field_70714_bg.func_75776_a(3, new EntityAIWatchClosest(this, EntityPlayer.class, 10.0F));
      this.field_70714_bg.func_75776_a(4, new EntityAILookIdle(this));
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, false));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)OreSpawnMain.Robot2_stats.attack);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_75682_a(20, (byte)0);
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

   protected boolean func_70692_ba() {
      return !this.func_104002_bU();
   }

   public void func_70071_h_() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70071_h_();
   }

   public int mygetMaxHealth() {
      return OreSpawnMain.Robot2_stats.health;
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

   public int func_70658_aO() {
      return OreSpawnMain.Robot2_stats.defense;
   }

   protected boolean func_70650_aV() {
      return true;
   }

   public void func_70636_d() {
      super.func_70636_d();
   }

   protected void func_70664_aZ() {
      this.field_70181_x += (double)0.25F;
      super.func_70664_aZ();
   }

   protected String func_70639_aQ() {
      return this.field_70146_Z.nextInt(4) == 0 ? "orespawn:robot_living" : null;
   }

   protected String func_70621_aR() {
      return "orespawn:robot_hurt";
   }

   protected String func_70673_aS() {
      return "orespawn:robot_death";
   }

   protected float func_70599_aP() {
      return 1.0F;
   }

   protected float func_70647_i() {
      return 1.0F;
   }

   protected Item func_146068_u() {
      return Item.func_150898_a(Blocks.field_150339_S);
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
      int var5 = 2 + this.field_70170_p.field_73012_v.nextInt(8);

      for(int var4 = 0; var4 < var5; ++var4) {
         this.dropItemRand(Item.func_150898_a(Blocks.field_150339_S), 1);
      }

      var5 = 5 + this.field_70170_p.field_73012_v.nextInt(6);

      for(int var8 = 0; var8 < var5; ++var8) {
         this.dropItemRand(Items.field_151042_j, 1);
      }

      int i = 5 + this.field_70170_p.field_73012_v.nextInt(10);

      for(int var9 = 0; var9 < i; ++var9) {
         int var3 = this.field_70170_p.field_73012_v.nextInt(15);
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
         }
      }

   }

   public boolean func_70085_c(EntityPlayer par1EntityPlayer) {
      return false;
   }

   public boolean func_70652_k(Entity par1Entity) {
      return super.func_70652_k(par1Entity);
   }

   protected void destroyBlock(EntityLivingBase e) {
      double x = e.field_70165_t + (double)this.field_70170_p.field_73012_v.nextFloat() - (double)this.field_70170_p.field_73012_v.nextFloat();
      double y = e.field_70163_u - (double)1.0F;
      double z = e.field_70161_v + (double)this.field_70170_p.field_73012_v.nextFloat() - (double)this.field_70170_p.field_73012_v.nextFloat();
      Block bid = this.field_70170_p.func_147439_a((int)x, (int)y, (int)z);
      if (bid != Blocks.field_150343_Z) {
         if (bid != Blocks.field_150357_h) {
            if (bid != Blocks.field_150371_ca) {
               if (bid != Blocks.field_150474_ac) {
                  if (bid != Blocks.field_150451_bX) {
                     if (bid != Blocks.field_150339_S) {
                        if (bid != Blocks.field_150486_ae) {
                           if (bid != Blocks.field_150350_a && this.field_70170_p.func_82736_K().func_82766_b("mobGriefing")) {
                              this.field_70170_p.func_147449_b((int)x, (int)y, (int)z, Blocks.field_150350_a);
                           }

                        }
                     }
                  }
               }
            }
         }
      }
   }

   protected void destroyNearbyBlocks() {
      for(int i = 0; i < 50; ++i) {
         double x = this.field_70165_t + (double)this.field_70170_p.field_73012_v.nextFloat() * (double)6.5F - (double)this.field_70170_p.field_73012_v.nextFloat() * (double)6.5F;
         double y = this.field_70163_u + 0.1 + (double)this.field_70170_p.field_73012_v.nextFloat() * (double)8.5F;
         double z = this.field_70161_v + (double)this.field_70170_p.field_73012_v.nextFloat() * (double)6.5F - (double)this.field_70170_p.field_73012_v.nextFloat() * (double)6.5F;
         Block bid = this.field_70170_p.func_147439_a((int)x, (int)y, (int)z);
         if (bid != Blocks.field_150343_Z && bid != Blocks.field_150357_h && bid != Blocks.field_150371_ca && bid != Blocks.field_150474_ac && bid != Blocks.field_150451_bX && bid != Blocks.field_150339_S && bid != Blocks.field_150486_ae && bid != Blocks.field_150350_a && this.field_70170_p.func_82736_K().func_82766_b("mobGriefing")) {
            this.field_70170_p.func_147449_b((int)x, (int)y, (int)z, Blocks.field_150350_a);
         }
      }

   }

   protected void func_70619_bc() {
      if (!this.field_70128_L) {
         super.func_70619_bc();
         if (this.field_70170_p.field_73012_v.nextInt(6) == 1 && OreSpawnMain.PlayNicely == 0) {
            EntityLivingBase e = null;
            if (this.field_70170_p.field_73012_v.nextInt(50) == 1) {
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
               double rr = Math.atan2(e.field_70161_v - this.field_70161_v, e.field_70165_t - this.field_70165_t);
               double rhdir = Math.toRadians((double)((this.field_70177_z + 90.0F) % 360.0F));
               double pi = 3.1415926545;
               double rdd = Math.abs(rr - rhdir) % (pi * (double)2.0F);
               if (rdd > pi) {
                  rdd -= pi * (double)2.0F;
               }

               rdd = Math.abs(rdd);
               this.func_70625_a(e, 10.0F, 10.0F);
               if (rdd < (double)1.25F) {
                  if (this.func_70068_e(e) < (double)((5.0F + e.field_70130_N / 2.0F) * (5.0F + e.field_70130_N / 2.0F))) {
                     this.setAttacking(1);
                     if (this.field_70170_p.field_73012_v.nextInt(5) == 0 || this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                        this.func_70652_k(e);

                        for(int i = 0; i < 6; ++i) {
                           this.destroyBlock(e);
                        }
                     }

                     this.destroyNearbyBlocks();
                  }
               } else {
                  this.setAttacking(0);
               }

               this.func_70661_as().func_75497_a(e, (double)1.0F);
            } else {
               this.setAttacking(0);
            }
         }

         if (this.getAttacking() == 0 && OreSpawnMain.PlayNicely == 0) {
            if (this.field_70170_p.field_73012_v.nextInt(450) == 1) {
               this.just_for_fun = 50;
            }

            if (this.just_for_fun > 0) {
               --this.just_for_fun;
            }

            if (this.just_for_fun > 0) {
               this.setAttacking(1);
               if (this.field_70170_p.field_73012_v.nextInt(3) == 1) {
                  this.destroyNearbyBlocks();
               }
            } else {
               this.setAttacking(0);
            }
         }

      }
   }

   public boolean func_70097_a(DamageSource par1DamageSource, float par2) {
      boolean ret = false;
      if (!par1DamageSource.func_76355_l().equals("cactus")) {
         ret = super.func_70097_a(par1DamageSource, par2);
         Entity e = par1DamageSource.func_76346_g();
         if (e != null && e instanceof EntityLiving) {
            this.func_70624_b((EntityLiving)e);
            this.func_70784_b(e);
            this.func_70661_as().func_75497_a((EntityLiving)e, 1.2);
         }

         return ret;
      } else {
         return false;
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
         } else if (par1EntityLiving instanceof EntityMob) {
            return false;
         } else {
            if (par1EntityLiving instanceof EntityPlayer) {
               EntityPlayer p = (EntityPlayer)par1EntityLiving;
               if (p.field_71075_bZ.field_75098_d) {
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
         List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)14.0F, (double)3.0F, (double)14.0F));
         Collections.sort(var5, this.TargetSorter);

         for(Entity var3 : var5) {
            EntityLivingBase var4 = (EntityLivingBase)var3;
            if (this.isSuitableTarget(var4, false)) {
               return var4;
            }
         }

         return null;
      }
   }

   public final int getAttacking() {
      return this.field_70180_af.func_75683_a(20);
   }

   public final void setAttacking(int par1) {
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
                  if (s != null && s.equals("Robo-Pounder")) {
                     return true;
                  }
               }
            }
         }
      }

      if (this.field_70163_u < (double)50.0F) {
         return false;
      } else if (this.field_70170_p.func_72935_r()) {
         return false;
      } else {
         for(int var10 = -1; var10 < 1; ++var10) {
            for(int j = -1; j <= 1; ++j) {
               for(int i = 1; i < 6; ++i) {
                  Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t + j, (int)this.field_70163_u + i, (int)this.field_70161_v + var10);
                  if (bid != Blocks.field_150350_a && bid != Blocks.field_150329_H) {
                     return false;
                  }
               }
            }
         }

         if (!this.func_70814_o()) {
            return false;
         } else {
            return true;
         }
      }
   }
}
