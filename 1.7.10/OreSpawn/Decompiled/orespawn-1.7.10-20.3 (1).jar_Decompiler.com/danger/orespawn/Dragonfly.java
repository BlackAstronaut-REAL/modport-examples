package danger.orespawn;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.ChunkCoordinates;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

public class Dragonfly extends EntityAnimal {
   private ChunkCoordinates currentFlightTarget = null;
   private GenericTargetSorter TargetSorter = null;

   public Dragonfly(World par1World) {
      super(par1World);
      this.func_70105_a(1.5F, 0.5F);
      this.func_70661_as().func_75491_a(false);
      this.field_70728_aV = 5;
      this.field_70178_ae = false;
      this.field_70174_ab = 5;
      this.TargetSorter = new GenericTargetSorter(this);
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.33F);
      this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)2.0F);
   }

   protected void func_70088_a() {
      super.func_70088_a();
   }

   protected boolean func_70692_ba() {
      return !this.func_104002_bU();
   }

   protected float func_70599_aP() {
      return 0.25F;
   }

   protected float func_70647_i() {
      return 1.0F;
   }

   protected String func_70639_aQ() {
      return "orespawn:dragonfly_living";
   }

   protected String func_70621_aR() {
      return "orespawn:dragonfly_hurt";
   }

   protected String func_70673_aS() {
      return "orespawn:dragonfly_death";
   }

   public boolean func_70104_M() {
      return true;
   }

   protected void func_82167_n(Entity par1Entity) {
   }

   public int mygetMaxHealth() {
      return 10;
   }

   protected boolean func_70650_aV() {
      return true;
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      this.field_70181_x *= 0.6;
   }

   public boolean func_70652_k(Entity par1Entity) {
      boolean var4 = par1Entity.func_70097_a(DamageSource.func_76358_a(this), 2.0F);
      return var4;
   }

   public boolean canSeeTarget(double pX, double pY, double pZ) {
      return this.field_70170_p.func_72901_a(Vec3.func_72443_a(this.field_70165_t, this.field_70163_u + (double)0.25F, this.field_70161_v), Vec3.func_72443_a(pX, pY, pZ), false) == null;
   }

   protected void func_70619_bc() {
      int xdir = 1;
      int zdir = 1;
      int keep_trying = 50;
      if (!this.field_70128_L) {
         super.func_70619_bc();
         if (this.currentFlightTarget == null) {
            this.currentFlightTarget = new ChunkCoordinates((int)this.field_70165_t, (int)this.field_70163_u, (int)this.field_70161_v);
         }

         if (this.field_70146_Z.nextInt(300) != 0 && !(this.currentFlightTarget.func_71569_e((int)this.field_70165_t, (int)this.field_70163_u, (int)this.field_70161_v) < 2.1F)) {
            if (this.field_70146_Z.nextInt(12) == 0 && this.field_70170_p.field_73013_u != EnumDifficulty.PEACEFUL) {
               EntityLivingBase e = null;
               e = this.findSomethingToAttack();
               if (e != null) {
                  this.currentFlightTarget.func_71571_b((int)e.field_70165_t, (int)(e.field_70163_u + (double)1.0F), (int)e.field_70161_v);
                  if (this.func_70068_e(e) < (double)6.0F) {
                     this.func_70652_k(e);
                  }
               }
            }
         } else {
            for(Block bid = Blocks.field_150348_b; bid != Blocks.field_150350_a && keep_trying != 0; --keep_trying) {
               zdir = this.field_70146_Z.nextInt(5) + 5;
               xdir = this.field_70146_Z.nextInt(5) + 5;
               if (this.field_70146_Z.nextInt(2) == 0) {
                  zdir = -zdir;
               }

               if (this.field_70146_Z.nextInt(2) == 0) {
                  xdir = -xdir;
               }

               this.currentFlightTarget.func_71571_b((int)this.field_70165_t + xdir, (int)this.field_70163_u + this.field_70146_Z.nextInt(5) - 2, (int)this.field_70161_v + zdir);
               bid = this.field_70170_p.func_147439_a(this.currentFlightTarget.field_71574_a, this.currentFlightTarget.field_71572_b, this.currentFlightTarget.field_71573_c);
               if (bid == Blocks.field_150350_a && !this.canSeeTarget((double)this.currentFlightTarget.field_71574_a, (double)this.currentFlightTarget.field_71572_b, (double)this.currentFlightTarget.field_71573_c)) {
                  bid = Blocks.field_150348_b;
               }
            }
         }

         double var1 = (double)this.currentFlightTarget.field_71574_a + (double)0.5F - this.field_70165_t;
         double var3 = (double)this.currentFlightTarget.field_71572_b + 0.1 - this.field_70163_u;
         double var5 = (double)this.currentFlightTarget.field_71573_c + (double)0.5F - this.field_70161_v;
         this.field_70159_w += (Math.signum(var1) * (double)0.5F - this.field_70159_w) * 0.30000000149011613;
         this.field_70181_x += (Math.signum(var3) * (double)0.7F - this.field_70181_x) * 0.20000000149011612;
         this.field_70179_y += (Math.signum(var5) * (double)0.5F - this.field_70179_y) * 0.30000000149011613;
         float var7 = (float)(Math.atan2(this.field_70179_y, this.field_70159_w) * (double)180.0F / Math.PI) - 90.0F;
         float var8 = MathHelper.func_76142_g(var7 - this.field_70177_z);
         this.field_70701_bs = 1.0F;
         this.field_70177_z += var8 / 4.0F;
      }
   }

   protected boolean func_70041_e_() {
      return true;
   }

   protected void func_70069_a(float par1) {
   }

   protected void func_70064_a(double par1, boolean par3) {
   }

   public boolean func_145773_az() {
      return false;
   }

   public boolean func_70097_a(DamageSource par1DamageSource, float par2) {
      boolean ret = super.func_70097_a(par1DamageSource, par2);
      Entity e = par1DamageSource.func_76346_g();
      if (e != null && this.currentFlightTarget != null) {
         this.currentFlightTarget.func_71571_b((int)e.field_70165_t, (int)e.field_70163_u, (int)e.field_70161_v);
      }

      return ret;
   }

   public boolean func_70601_bi() {
      if (this.field_70163_u < (double)50.0F) {
         return false;
      } else {
         return this.field_70170_p.func_72935_r();
      }
   }

   public void initCreature() {
   }

   private boolean isSuitableTarget(EntityLivingBase par1EntityLiving, boolean par2) {
      if (this.field_70170_p.field_73013_u == EnumDifficulty.PEACEFUL) {
         return false;
      } else if (par1EntityLiving == null) {
         return false;
      } else if (par1EntityLiving == this) {
         return false;
      } else if (!par1EntityLiving.func_70089_S()) {
         return false;
      } else if (!this.func_70635_at().func_75522_a(par1EntityLiving)) {
         return false;
      } else if (par1EntityLiving instanceof EntityAnt) {
         return true;
      } else if (par1EntityLiving instanceof EntityButterfly) {
         return true;
      } else if (par1EntityLiving instanceof Cockateil) {
         return true;
      } else if (par1EntityLiving instanceof EntityMosquito) {
         return true;
      } else if (par1EntityLiving instanceof Firefly) {
         return true;
      } else {
         return par1EntityLiving instanceof EntityHorse && OreSpawnMain.DragonflyHorseFriendly == 0;
      }
   }

   private EntityLivingBase findSomethingToAttack() {
      if (OreSpawnMain.PlayNicely != 0) {
         return null;
      } else {
         List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)10.0F, (double)6.0F, (double)10.0F));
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

   protected Item func_146068_u() {
      int i = this.field_70170_p.field_73012_v.nextInt(6);
      if (i == 0) {
         return Items.field_151074_bl;
      } else if (i == 1) {
         return OreSpawnMain.UraniumNugget;
      } else {
         return i == 2 ? OreSpawnMain.TitaniumNugget : null;
      }
   }

   public EntityAgeable func_90011_a(EntityAgeable var1) {
      return null;
   }
}
