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
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;

public class Triffid extends EntityMob {
   private GenericTargetSorter TargetSorter = null;
   private RenderInfo renderdata = new RenderInfo();
   private int hurt_timer = 0;
   private float moveSpeed = 0.13F;

   public Triffid(World par1World) {
      super(par1World);
      this.func_70105_a(2.0F, 4.0F);
      this.func_70661_as().func_75491_a(true);
      this.field_70728_aV = 50;
      this.field_70174_ab = 75;
      this.field_70178_ae = false;
      this.TargetSorter = new GenericTargetSorter(this);
      this.renderdata = new RenderInfo();
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(3, new EntityAIWatchClosest(this, EntityPlayer.class, 10.0F));
      this.field_70714_bg.func_75776_a(4, new EntityAILookIdle(this));
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, false));
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_75682_a(20, (byte)0);
      this.field_70180_af.func_75682_a(21, (byte)0);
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

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)OreSpawnMain.Triffid_stats.attack);
   }

   protected boolean func_70692_ba() {
      return !this.func_104002_bU();
   }

   public void func_70071_h_() {
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70071_h_();
      if (this.field_70170_p.field_73012_v.nextInt(100) == 1) {
         int ix = (int)this.field_70165_t;
         int iz = (int)this.field_70161_v;

         for(int k = -5; k <= 5; ++k) {
            Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t, (int)this.field_70163_u - 1, (int)this.field_70161_v + k);
            if (bid != Blocks.field_150350_a) {
               if (k < 0) {
                  --iz;
               }

               if (k > 0) {
                  ++iz;
               }
            }
         }

         for(int var7 = -5; var7 <= 5; ++var7) {
            Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t + var7, (int)this.field_70163_u - 1, (int)this.field_70161_v);
            if (bid != Blocks.field_150350_a) {
               if (var7 < 0) {
                  --ix;
               }

               if (var7 > 0) {
                  ++ix;
               }
            }
         }

         this.func_70661_as().func_75492_a((double)ix, this.field_70163_u, (double)iz, (double)1.0F);
      }

      if (this.hurt_timer <= 0) {
         EntityLivingBase e = this.findSomethingToAttack();
         if (e != null) {
            for(this.field_70177_z = (float)Math.toDegrees(Math.atan2(e.field_70161_v - this.field_70161_v, e.field_70165_t - this.field_70165_t)) - 90.0F; this.field_70177_z < 0.0F; this.field_70177_z += 360.0F) {
            }
         }
      }

   }

   public int mygetMaxHealth() {
      return OreSpawnMain.Triffid_stats.health;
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
      return OreSpawnMain.Triffid_stats.defense;
   }

   protected boolean func_70650_aV() {
      return true;
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K && this.hurt_timer > 0) {
         this.field_70159_w = this.field_70179_y = (double)0.0F;
      }

   }

   public int getTriffidHealth() {
      return (int)this.func_110143_aJ();
   }

   protected String func_70639_aQ() {
      return "orespawn:triffid_living";
   }

   protected String func_70621_aR() {
      return "orespawn:triffid_hit";
   }

   protected String func_70673_aS() {
      return "orespawn:triffid_dead";
   }

   protected float func_70599_aP() {
      return 0.75F;
   }

   protected float func_70647_i() {
      return 1.0F;
   }

   protected Item func_146068_u() {
      int i = this.field_70170_p.field_73012_v.nextInt(3);
      return i == 0 ? Items.field_151074_bl : null;
   }

   private ItemStack dropItemRand(Item index, int par1) {
      EntityItem var3 = null;
      ItemStack is = new ItemStack(index, par1, 0);
      var3 = new EntityItem(this.field_70170_p, this.field_70165_t + (double)OreSpawnMain.OreSpawnRand.nextInt(3) - (double)OreSpawnMain.OreSpawnRand.nextInt(3), this.field_70163_u + (double)1.0F, this.field_70161_v + (double)OreSpawnMain.OreSpawnRand.nextInt(3) - (double)OreSpawnMain.OreSpawnRand.nextInt(3), is);
      if (var3 != null) {
         this.field_70170_p.func_72838_d(var3);
      }

      return is;
   }

   protected void func_70628_a(boolean par1, int par2) {
      int i = 4 + this.field_70170_p.field_73012_v.nextInt(6);

      for(int var4 = 0; var4 < i; ++var4) {
         this.dropItemRand(OreSpawnMain.GreenGoo, 1);
      }

      this.dropItemRand(Items.field_151160_bD, 1);
   }

   public boolean func_70104_M() {
      return false;
   }

   public boolean func_70652_k(Entity par1Entity) {
      boolean ret = super.func_70652_k(par1Entity);
      return ret;
   }

   public boolean func_70097_a(DamageSource par1DamageSource, float par2) {
      boolean ret = false;
      if (this.hurt_timer <= 0 && this.getOpenClosed() != 0) {
         ret = super.func_70097_a(par1DamageSource, par2);
         this.hurt_timer = 300;
         this.setOpenClosed(0);
         this.setAttacking(0);
         return ret;
      } else {
         this.hurt_timer = 300;
         this.setAttacking(0);
         return false;
      }
   }

   protected void func_70619_bc() {
      if (!this.field_70128_L) {
         super.func_70619_bc();
         if (this.hurt_timer > 0) {
            --this.hurt_timer;
            this.func_70015_d(0);
            this.setOpenClosed(0);
         }

         if (this.field_70170_p.field_73012_v.nextInt(250) == 1 && this.func_110143_aJ() < (float)this.mygetMaxHealth()) {
            this.func_70691_i(1.0F);
         }

         if (this.field_70170_p.field_73012_v.nextInt(80) == 2 && this.hurt_timer <= 0) {
            if (this.field_70170_p.field_73012_v.nextInt(8) == 1) {
               this.setOpenClosed(1);
            } else {
               this.setOpenClosed(0);
            }
         }

         if (this.field_70170_p.field_73012_v.nextInt(10) == 1 && this.hurt_timer <= 0) {
            EntityLivingBase e = this.findSomethingToAttack();
            if (e != null) {
               this.setOpenClosed(1);
               if (this.func_70068_e(e) < (double)25.0F) {
                  for(this.field_70177_z = (float)Math.toDegrees(Math.atan2(e.field_70161_v - this.field_70161_v, e.field_70165_t - this.field_70165_t)) - 90.0F; this.field_70177_z < 0.0F; this.field_70177_z += 360.0F) {
                  }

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
         } else if (par1EntityLiving instanceof EntityCreeper) {
            return false;
         } else if (par1EntityLiving instanceof EnderReaper) {
            return false;
         } else if (par1EntityLiving instanceof Triffid) {
            return false;
         } else if (par1EntityLiving instanceof TerribleTerror) {
            return false;
         } else if (par1EntityLiving instanceof LurkingTerror) {
            return false;
         } else if (par1EntityLiving instanceof PitchBlack) {
            return false;
         } else if (par1EntityLiving instanceof Dragon) {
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
         List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)10.0F, (double)8.0F, (double)10.0F));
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

   public final int getAttacking() {
      return this.field_70180_af.func_75683_a(20);
   }

   public final void setAttacking(int par1) {
      this.field_70180_af.func_75692_b(20, (byte)par1);
   }

   public final int getOpenClosed() {
      return this.field_70180_af.func_75683_a(21);
   }

   public final void setOpenClosed(int par1) {
      this.field_70180_af.func_75692_b(21, (byte)par1);
   }

   public boolean func_70601_bi() {
      return true;
   }
}
