package danger.orespawn;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMoveThroughVillage;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.pathfinding.PathEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.DamageSource;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;

public class Godzilla extends EntityMob {
   private GenericTargetSorter TargetSorter = null;
   private float moveSpeed = 0.75F;
   private int hurt_timer = 0;
   private int jumped = 0;
   private int jump_timer = 0;
   private int ticker = 0;
   private RenderInfo renderdata = new RenderInfo();
   private int stream_count = 8;
   private MyEntityAIWanderALot wander = null;
   private int head_found = 0;
   private int large_unknown_detected = 0;

   public Godzilla(World par1World) {
      super(par1World);
      if (OreSpawnMain.PlayNicely == 0) {
         this.func_70105_a(9.9F, 25.0F);
      } else {
         this.func_70105_a(2.475F, 6.25F);
      }

      this.func_70661_as().func_75491_a(true);
      this.field_70728_aV = 10000;
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(1, new EntityAIMoveThroughVillage(this, (double)1.0F, false));
      this.wander = new MyEntityAIWanderALot(this, 15, (double)1.0F);
      this.field_70714_bg.func_75776_a(2, this.wander);
      this.field_70714_bg.func_75776_a(3, new EntityAIWatchClosest(this, EntityLiving.class, 50.0F));
      this.field_70714_bg.func_75776_a(4, new EntityAILookIdle(this));
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, false));
      this.TargetSorter = new GenericTargetSorter(this);
      this.field_70174_ab = 10000;
      this.field_70178_ae = true;
      this.field_70155_l = (double)12.0F;
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)OreSpawnMain.Godzilla_stats.attack);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_75682_a(20, (byte)0);
      this.field_70180_af.func_75682_a(21, OreSpawnMain.PlayNicely);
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

   public int getPlayNicely() {
      return this.field_70180_af.func_75679_c(21);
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

   protected boolean func_70692_ba() {
      if (this.func_104002_bU()) {
         return false;
      } else {
         return OreSpawnMain.PlayNicely != 0;
      }
   }

   public int mygetMaxHealth() {
      return OreSpawnMain.Godzilla_stats.health;
   }

   public int func_70658_aO() {
      return this.large_unknown_detected != 0 ? 25 : OreSpawnMain.Godzilla_stats.defense;
   }

   protected boolean func_70650_aV() {
      return true;
   }

   public void func_70071_h_() {
      double xzoff = (double)0.0F;
      double myoff = (double)20.0F;
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)this.moveSpeed);
      super.func_70071_h_();
      if (this.field_70160_al) {
         this.func_70661_as().func_75484_a((PathEntity)null, (double)0.0F);
      }

   }

   public void func_70636_d() {
      super.func_70636_d();
   }

   protected void func_70069_a(float par1) {
   }

   protected void func_70064_a(double par1, boolean par3) {
   }

   protected String func_70639_aQ() {
      return this.field_70170_p.field_73012_v.nextInt(5) == 0 ? "orespawn:godzilla_living" : null;
   }

   protected String func_70621_aR() {
      return "orespawn:alo_hurt";
   }

   protected String func_70673_aS() {
      return "orespawn:godzilla_death";
   }

   protected float func_70599_aP() {
      return 1.65F;
   }

   protected float func_70647_i() {
      return 1.1F;
   }

   protected Item func_146068_u() {
      return null;
   }

   protected void func_70664_aZ() {
      while(this.field_70177_z < 0.0F) {
         this.field_70177_z += 360.0F;
      }

      while(this.field_70759_as < 0.0F) {
         this.field_70759_as += 360.0F;
      }

      while(this.field_70177_z > 360.0F) {
         this.field_70177_z -= 360.0F;
      }

      while(this.field_70759_as > 360.0F) {
         this.field_70759_as -= 360.0F;
      }

      this.field_70181_x += (double)0.45F;
      this.field_70163_u += (double)0.5F;
      float f = 0.2F + Math.abs(this.field_70170_p.field_73012_v.nextFloat() * 0.45F);
      this.field_70159_w += (double)f * Math.cos(Math.toRadians((double)(this.field_70759_as + 90.0F)));
      this.field_70179_y += (double)f * Math.sin(Math.toRadians((double)(this.field_70759_as + 90.0F)));
      this.field_70160_al = true;
      this.func_70661_as().func_75484_a((PathEntity)null, (double)0.0F);
   }

   protected void jumpAtEntity(EntityLivingBase e) {
      ++this.field_70181_x;
      ++this.field_70163_u;
      double d1 = e.field_70165_t - this.field_70165_t;
      double d2 = e.field_70161_v - this.field_70161_v;
      float d = (float)Math.atan2(d2, d1);
      float f2 = (float)((double)d * (double)180.0F / Math.PI) - 90.0F;
      this.field_70177_z = f2;
      d1 = Math.sqrt(d1 * d1 + d2 * d2);
      this.field_70159_w += d1 * 0.05 * Math.cos((double)d);
      this.field_70179_y += d1 * 0.05 * Math.sin((double)d);
      this.field_70160_al = true;
      this.func_70661_as().func_75484_a((PathEntity)null, (double)0.0F);
   }

   private double getHorizontalDistanceSqToEntity(Entity e) {
      double d1 = e.field_70161_v - this.field_70161_v;
      double d2 = e.field_70165_t - this.field_70165_t;
      return d1 * d1 + d2 * d2;
   }

   public double MygetDistanceSqToEntity(Entity par1Entity) {
      double d0 = this.field_70165_t - par1Entity.field_70165_t;
      double d1 = par1Entity.field_70163_u - this.field_70163_u;
      double d2 = this.field_70161_v - par1Entity.field_70161_v;
      if (d1 > (double)0.0F && d1 < (double)20.0F) {
         d1 = (double)0.0F;
      }

      if (d1 > (double)20.0F) {
         d1 -= (double)10.0F;
      }

      return d0 * d0 + d1 * d1 + d2 * d2;
   }

   protected void func_70619_bc() {
      EntityLivingBase e = null;
      int xzrange = 9;
      if (!this.field_70128_L) {
         if (!this.field_70170_p.field_72995_K) {
            this.field_70180_af.func_75692_b(21, OreSpawnMain.PlayNicely);
            super.func_70619_bc();
            ++this.ticker;
            if (this.ticker > 30000) {
               this.ticker = 0;
            }

            if (this.ticker % 100 == 0) {
               this.stream_count = 8;
            }

            if (this.hurt_timer > 0) {
               --this.hurt_timer;
            }

            if (this.jump_timer > 0) {
               --this.jump_timer;
            }

            OreSpawnMain.godzilla_has_spawned = 1;
            if (this.field_70170_p.field_73012_v.nextInt(200) == 0) {
               this.func_70624_b((EntityLivingBase)null);
            }

            if (OreSpawnMain.PlayNicely == 0) {
               if (this.field_70181_x < -0.95) {
                  this.jumped = 1;
               }

               if (this.field_70181_x < (double)-1.5F) {
                  this.jumped = 2;
               }

               if (this.jumped != 0 && this.field_70181_x > -0.1) {
                  double df = (double)1.0F;
                  if (this.jumped == 2) {
                     df = (double)1.5F;
                  }

                  this.doJumpDamage(this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)10.0F, (double)OreSpawnMain.Godzilla_stats.attack * df, 0);
                  this.doJumpDamage(this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)15.0F, (double)(OreSpawnMain.Godzilla_stats.attack / 2) * df, 0);
                  this.doJumpDamage(this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)25.0F, (double)(OreSpawnMain.Godzilla_stats.attack / 4) * df, 0);
                  this.jumped = 0;
               }
            }

            xzrange = 12;
            if (this.getAttacking() != 0) {
               xzrange = 16;
            }

            int k = -3 + this.ticker % 30;
            if (OreSpawnMain.PlayNicely == 0) {
               for(int i = -xzrange; i <= xzrange; ++i) {
                  for(int j = -xzrange; j <= xzrange; ++j) {
                     Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t + i, (int)this.field_70163_u + k, (int)this.field_70161_v + j);
                     if (this.isCrushable(bid)) {
                        this.field_70170_p.func_147449_b((int)this.field_70165_t + i, (int)this.field_70163_u + k, (int)this.field_70161_v + j, Blocks.field_150350_a);
                        if (this.field_70170_p.field_73012_v.nextInt(15) == 1) {
                           this.dropItemRand(Item.func_150898_a(bid), 1);
                        }
                     } else {
                        if (bid == Blocks.field_150349_c && this.field_70170_p.func_82736_K().func_82766_b("mobGriefing")) {
                           this.field_70170_p.func_147449_b((int)this.field_70165_t + i, (int)this.field_70163_u + k, (int)this.field_70161_v + j, Blocks.field_150346_d);
                        }

                        if (bid == Blocks.field_150458_ak && this.field_70170_p.func_82736_K().func_82766_b("mobGriefing")) {
                           this.field_70170_p.func_147449_b((int)this.field_70165_t + i, (int)this.field_70163_u + k, (int)this.field_70161_v + j, Blocks.field_150346_d);
                        }
                     }
                  }
               }
            }

            double dx = this.field_70165_t + (double)16.0F * Math.sin(Math.toRadians((double)this.field_70759_as));
            double dz = this.field_70161_v - (double)16.0F * Math.cos(Math.toRadians((double)this.field_70759_as));
            k = -3 + this.ticker % 12;
            if (OreSpawnMain.PlayNicely == 0) {
               for(int i = -xzrange; i <= xzrange; ++i) {
                  for(int j = -xzrange; j <= xzrange; ++j) {
                     Block bid = this.field_70170_p.func_147439_a((int)dx + i, (int)this.field_70163_u + k, (int)dz + j);
                     if (this.isCrushable(bid)) {
                        this.field_70170_p.func_147449_b((int)dx + i, (int)this.field_70163_u + k, (int)dz + j, Blocks.field_150350_a);
                        if (this.field_70170_p.field_73012_v.nextInt(15) == 1) {
                           this.dropItemRandAt(Item.func_150898_a(bid), 1, dx, dz);
                        }
                     } else {
                        if (bid == Blocks.field_150349_c && this.field_70170_p.func_82736_K().func_82766_b("mobGriefing")) {
                           this.field_70170_p.func_147449_b((int)dx + i, (int)this.field_70163_u + k, (int)dz + j, Blocks.field_150346_d);
                        }

                        if (bid == Blocks.field_150458_ak && this.field_70170_p.func_82736_K().func_82766_b("mobGriefing")) {
                           this.field_70170_p.func_147449_b((int)dx + i, (int)this.field_70163_u + k, (int)dz + j, Blocks.field_150346_d);
                        }
                     }
                  }
               }
            }

            if (OreSpawnMain.PlayNicely == 0 && k == 0) {
               this.doJumpDamage(dx, this.field_70163_u, dz, (double)15.0F, (double)(OreSpawnMain.Godzilla_stats.attack / 2), 1);
            }

            if (this.field_70170_p.field_73012_v.nextInt(5 - this.large_unknown_detected) == 1) {
               e = this.func_70638_az();
               if (OreSpawnMain.PlayNicely != 0) {
                  e = null;
               }

               if (e != null) {
                  if (!e.func_70089_S()) {
                     this.func_70624_b((EntityLivingBase)null);
                     e = null;
                  } else if (e instanceof Godzilla || e instanceof GodzillaHead) {
                     this.func_70624_b((EntityLivingBase)null);
                     e = null;
                  }
               }

               if (e == null) {
                  e = this.findSomethingToAttack();
                  if (this.head_found == 0) {
                     EntityLiving var10000 = (EntityLiving)spawnCreature(this.field_70170_p, "MobzillaHead", this.field_70165_t, this.field_70163_u + (double)20.0F, this.field_70161_v);
                  }
               }

               if (e != null) {
                  this.wander.setBusy(1);
                  this.func_70625_a(e, 10.0F, 10.0F);
                  if (this.field_70170_p.field_73012_v.nextInt(65) == 1 && this.MygetDistanceSqToEntity(e) > (double)300.0F) {
                     this.doLightningAttack(e);
                  } else if (this.field_70170_p.field_73012_v.nextInt(20 - this.large_unknown_detected * 5) == 1 && this.jump_timer == 0) {
                     this.jumpAtEntity(e);
                     this.jump_timer = 30;
                  } else if (this.MygetDistanceSqToEntity(e) < (double)(300.0F + e.field_70130_N / 2.0F * (e.field_70130_N / 2.0F))) {
                     this.setAttacking(1);
                     this.func_70661_as().func_75497_a(e, (double)1.0F);
                     if (this.field_70170_p.field_73012_v.nextInt(4 - this.large_unknown_detected) == 0 || this.field_70170_p.field_73012_v.nextInt(3 - this.large_unknown_detected) == 1) {
                        this.func_70652_k(e);
                     }
                  } else {
                     this.func_70661_as().func_75497_a(e, (double)1.0F);
                     if (this.getHorizontalDistanceSqToEntity(e) > (double)625.0F) {
                        if (this.stream_count > 0) {
                           this.setAttacking(1);
                           double rr = Math.atan2(e.field_70161_v - this.field_70161_v, e.field_70165_t - this.field_70165_t);
                           double rhdir = Math.toRadians((double)((this.field_70759_as + 90.0F) % 360.0F));
                           double pi = 3.1415926545;
                           double rdd = Math.abs(rr - rhdir) % (pi * (double)2.0F);
                           if (rdd > pi) {
                              rdd -= pi * (double)2.0F;
                           }

                           rdd = Math.abs(rdd);
                           if (rdd < (double)0.5F) {
                              this.firecanon(e);
                           }
                        } else {
                           this.setAttacking(0);
                        }
                     } else {
                        this.setAttacking(0);
                     }
                  }
               } else {
                  this.setAttacking(0);
                  this.wander.setBusy(0);
                  this.stream_count = 8;
               }
            }

            if (this.field_70170_p.field_73012_v.nextInt(35) == 1 && this.func_110143_aJ() < (float)this.mygetMaxHealth()) {
               this.func_70691_i(5.0F);
            }

         }
      }
   }

   public static Entity spawnCreature(World par0World, String par1, double par2, double par4, double par6) {
      Entity var8 = null;
      var8 = EntityList.func_75620_a(par1, par0World);
      if (var8 != null) {
         var8.func_70012_b(par2, par4, par6, par0World.field_73012_v.nextFloat() * 360.0F, 0.0F);
         par0World.func_72838_d(var8);
      }

      return var8;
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
         } else if (par1EntityLiving instanceof Godzilla) {
            return false;
         } else if (par1EntityLiving instanceof GodzillaHead) {
            return false;
         } else if (par1EntityLiving instanceof EntityCreeper) {
            return false;
         } else if (par1EntityLiving instanceof EntityZombie) {
            return false;
         } else if (par1EntityLiving instanceof EntitySpider) {
            return false;
         } else if (par1EntityLiving instanceof EntitySkeleton) {
            return false;
         } else if (par1EntityLiving instanceof Ghost) {
            return false;
         } else if (par1EntityLiving instanceof GhostSkelly) {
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

   private boolean isVillagerTarget(EntityLivingBase par1EntityLiving, boolean par2) {
      if (par1EntityLiving == null) {
         return false;
      } else if (par1EntityLiving == this) {
         return false;
      } else if (!par1EntityLiving.func_70089_S()) {
         return false;
      } else if (!this.func_70635_at().func_75522_a(par1EntityLiving)) {
         return false;
      } else {
         return par1EntityLiving instanceof EntityVillager;
      }
   }

   private EntityLivingBase doJumpDamage(double X, double Y, double Z, double dist, double damage, int knock) {
      AxisAlignedBB bb = AxisAlignedBB.func_72330_a(X - dist, Y - (double)10.0F, Z - dist, X + dist, Y + (double)10.0F, Z + dist);
      List var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, bb);
      Collections.sort(var5, this.TargetSorter);
      Iterator var2 = var5.iterator();
      Entity var3 = null;
      EntityLivingBase var4 = null;

      while(var2.hasNext()) {
         var3 = (Entity)var2.next();
         var4 = (EntityLivingBase)var3;
         if (var4 != null && var4 != this && var4.func_70089_S() && !(var4 instanceof Godzilla) && !(var4 instanceof GodzillaHead) && !(var4 instanceof Ghost) && !(var4 instanceof GhostSkelly)) {
            DamageSource var21 = null;
            var21 = DamageSource.func_94539_a((Explosion)null);
            var21.func_94540_d();
            var4.func_70097_a(var21, (float)damage / 2.0F);
            var4.func_70097_a(DamageSource.field_76379_h, (float)damage / 2.0F);
            this.field_70170_p.func_72956_a(var4, "random.explode", 0.85F, 1.0F + (this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.5F);
            if (knock != 0) {
               double ks = (double)3.5F;
               double inair = (double)0.75F;
               float f3 = (float)Math.atan2(var4.field_70161_v - this.field_70161_v, var4.field_70165_t - this.field_70165_t);
               var4.func_70024_g(Math.cos((double)f3) * ks, inair, Math.sin((double)f3) * ks);
            }
         }
      }

      return null;
   }

   private EntityLivingBase findSomethingToAttack() {
      if (OreSpawnMain.PlayNicely != 0) {
         this.head_found = 1;
         return null;
      } else {
         List var5 = null;
         Iterator var2 = null;
         Entity var3 = null;
         EntityLivingBase var4 = null;
         EntityLivingBase ret = null;
         int vf = 0;
         var5 = this.field_70170_p.func_72872_a(EntityLivingBase.class, this.field_70121_D.func_72314_b((double)64.0F, (double)40.0F, (double)64.0F));
         if (var5 == null) {
            return null;
         } else {
            Collections.sort(var5, this.TargetSorter);
            var2 = var5.iterator();
            this.head_found = 0;

            while(var2.hasNext()) {
               var3 = (Entity)var2.next();
               var4 = (EntityLivingBase)var3;
               if (var4 instanceof GodzillaHead) {
                  this.head_found = 1;
               }

               if (vf == 0 && this.isVillagerTarget(var4, false)) {
                  ret = var4;
                  vf = 1;
               }

               if (ret == null && vf == 0 && this.isSuitableTarget(var4, false)) {
                  ret = var4;
               }
            }

            return ret;
         }
      }
   }

   public boolean func_70601_bi() {
      if (!this.func_70814_o()) {
         return false;
      } else if (this.field_70170_p.func_72935_r()) {
         return false;
      } else if (this.field_70163_u < (double)50.0F) {
         return false;
      } else if (OreSpawnMain.godzilla_has_spawned != 0) {
         return false;
      } else if (this.field_70170_p.field_73012_v.nextInt(40) != 1) {
         return false;
      } else {
         for(int k = -8; k <= 8; ++k) {
            for(int j = -8; j <= 8; ++j) {
               for(int i = 5; i < 15; ++i) {
                  Block bid = this.field_70170_p.func_147439_a((int)this.field_70165_t + j, (int)this.field_70163_u + i, (int)this.field_70161_v + k);
                  if (bid != Blocks.field_150350_a) {
                     return false;
                  }
               }
            }
         }

         Godzilla target = null;
         target = (Godzilla)this.field_70170_p.func_72857_a(Godzilla.class, this.field_70121_D.func_72314_b((double)64.0F, (double)16.0F, (double)64.0F), this);
         if (target != null) {
            return false;
         } else {
            if (!this.field_70170_p.field_72995_K) {
               OreSpawnMain.godzilla_has_spawned = 1;
            }

            return true;
         }
      }
   }

   public final int getAttacking() {
      return this.field_70180_af.func_75683_a(20);
   }

   public final void setAttacking(int par1) {
      this.field_70180_af.func_75692_b(20, (byte)par1);
   }

   private ItemStack dropItemRand(Item index, int par1) {
      EntityItem var3 = null;
      ItemStack is = new ItemStack(index, par1, 0);
      var3 = new EntityItem(this.field_70170_p, this.field_70165_t + (double)OreSpawnMain.OreSpawnRand.nextInt(10) - (double)OreSpawnMain.OreSpawnRand.nextInt(10), this.field_70163_u + (double)4.0F + (double)this.field_70170_p.field_73012_v.nextInt(10), this.field_70161_v + (double)OreSpawnMain.OreSpawnRand.nextInt(10) - (double)OreSpawnMain.OreSpawnRand.nextInt(10), is);
      if (var3 != null) {
         this.field_70170_p.func_72838_d(var3);
      }

      return is;
   }

   private ItemStack dropItemRandAt(Item index, int par1, double dx, double dz) {
      EntityItem var3 = null;
      ItemStack is = new ItemStack(index, par1, 0);
      var3 = new EntityItem(this.field_70170_p, dx + (double)OreSpawnMain.OreSpawnRand.nextInt(10) - (double)OreSpawnMain.OreSpawnRand.nextInt(10), this.field_70163_u + (double)4.0F + (double)this.field_70170_p.field_73012_v.nextInt(6), dz + (double)OreSpawnMain.OreSpawnRand.nextInt(10) - (double)OreSpawnMain.OreSpawnRand.nextInt(10), is);
      if (var3 != null) {
         this.field_70170_p.func_72838_d(var3);
      }

      return is;
   }

   private boolean isCrushable(Block bid) {
      if (bid == null) {
         return false;
      } else if (!this.field_70170_p.func_82736_K().func_82766_b("mobGriefing")) {
         return false;
      } else if (bid == Blocks.field_150349_c) {
         return false;
      } else if (bid == Blocks.field_150346_d) {
         return false;
      } else if (bid == Blocks.field_150348_b) {
         return false;
      } else if (bid == Blocks.field_150458_ak) {
         return false;
      } else if (bid == Blocks.field_150355_j) {
         return false;
      } else if (bid == Blocks.field_150358_i) {
         return false;
      } else if (bid == Blocks.field_150353_l) {
         return false;
      } else if (bid == Blocks.field_150356_k) {
         return false;
      } else if (bid == Blocks.field_150357_h) {
         return false;
      } else if (bid == Blocks.field_150343_Z) {
         return false;
      } else if (bid == Blocks.field_150354_m) {
         return false;
      } else if (bid == Blocks.field_150351_n) {
         return false;
      } else if (bid == Blocks.field_150339_S) {
         return false;
      } else if (bid == Blocks.field_150484_ah) {
         return false;
      } else if (bid == Blocks.field_150475_bE) {
         return false;
      } else if (bid == Blocks.field_150340_R) {
         return false;
      } else if (bid == Blocks.field_150424_aL) {
         return false;
      } else if (bid == Blocks.field_150377_bs) {
         return false;
      } else if (bid == OreSpawnMain.MyBlockAmethystBlock) {
         return false;
      } else if (bid == OreSpawnMain.MyBlockRubyBlock) {
         return false;
      } else if (bid == OreSpawnMain.MyBlockUraniumBlock) {
         return false;
      } else if (bid == OreSpawnMain.MyBlockTitaniumBlock) {
         return false;
      } else if (bid == OreSpawnMain.CrystalStone) {
         return false;
      } else {
         return bid != OreSpawnMain.CrystalGrass;
      }
   }

   private void firecanon(EntityLivingBase e) {
      double yoff = (double)19.0F;
      double xzoff = (double)22.0F;
      BetterFireball bf = null;
      double cx = this.field_70165_t - xzoff * Math.sin(Math.toRadians((double)this.field_70177_z));
      double cz = this.field_70161_v + xzoff * Math.cos(Math.toRadians((double)this.field_70177_z));
      if (this.stream_count > 0) {
         bf = new BetterFireball(this.field_70170_p, this, e.field_70165_t - cx, e.field_70163_u + (double)(e.field_70131_O / 2.0F) - (this.field_70163_u + yoff), e.field_70161_v - cz);
         bf.func_70012_b(cx, this.field_70163_u + yoff, cz, this.field_70177_z, 0.0F);
         bf.func_70107_b(cx, this.field_70163_u + yoff, cz);
         bf.setBig();
         this.field_70170_p.func_72956_a(this, "random.fuse", 1.0F, 1.0F / (this.func_70681_au().nextFloat() * 0.4F + 0.8F));
         this.field_70170_p.func_72838_d(bf);

         for(int i = 0; i < 5; ++i) {
            float r1 = 5.0F * (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat());
            float r2 = 3.0F * (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat());
            float r3 = 5.0F * (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat());
            bf = new BetterFireball(this.field_70170_p, this, e.field_70165_t - cx + (double)r1, e.field_70163_u + (double)(e.field_70131_O / 2.0F) - (this.field_70163_u + yoff) + (double)r2, e.field_70161_v - cz + (double)r3);
            bf.func_70012_b(cx, this.field_70163_u + yoff, cz, this.field_70177_z, 0.0F);
            bf.func_70107_b(cx, this.field_70163_u + yoff, cz);
            if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
               bf.setSmall();
            }

            this.field_70170_p.func_72956_a(this, "random.bow", 1.0F, 1.0F / (this.func_70681_au().nextFloat() * 0.4F + 0.8F));
            this.field_70170_p.func_72838_d(bf);
         }

         --this.stream_count;
      }

   }

   public boolean func_70652_k(Entity par1Entity) {
      if (par1Entity != null && par1Entity instanceof EntityLivingBase) {
         float s = par1Entity.field_70131_O * par1Entity.field_70130_N;
         if (s > 30.0F && !MyUtils.isRoyalty(par1Entity) && !(par1Entity instanceof Godzilla) && !(par1Entity instanceof GodzillaHead) && !(par1Entity instanceof PitchBlack) && !(par1Entity instanceof Kraken)) {
            EntityLivingBase e = (EntityLivingBase)par1Entity;
            e.func_70606_j(e.func_110143_aJ() / 2.0F);
            e.func_70097_a(DamageSource.func_76358_a(this), (float)OreSpawnMain.Godzilla_stats.attack * 10.0F);
            this.large_unknown_detected = 1;
         }
      }

      if (par1Entity != null && par1Entity instanceof EntityDragon) {
         EntityDragon dr = (EntityDragon)par1Entity;
         DamageSource var21 = null;
         var21 = DamageSource.func_94539_a((Explosion)null);
         var21.func_94540_d();
         if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
            dr.func_70965_a(dr.field_70986_h, var21, (float)OreSpawnMain.Godzilla_stats.attack / 2.0F);
         } else {
            dr.func_70965_a(dr.field_70987_i, var21, (float)OreSpawnMain.Godzilla_stats.attack / 2.0F);
         }
      }

      if (!super.func_70652_k(par1Entity)) {
         return false;
      } else {
         if (par1Entity != null && par1Entity instanceof EntityLivingBase) {
            double ks = 3.2;
            double inair = 0.3;
            float f3 = (float)Math.atan2(par1Entity.field_70161_v - this.field_70161_v, par1Entity.field_70165_t - this.field_70165_t);
            if (par1Entity.field_70128_L || par1Entity instanceof EntityPlayer) {
               inair *= (double)2.0F;
            }

            par1Entity.func_70024_g(Math.cos((double)f3) * ks, inair, Math.sin((double)f3) * ks);
         }

         return true;
      }
   }

   public boolean func_70097_a(DamageSource par1DamageSource, float par2) {
      boolean ret = false;
      float dm = par2;
      float s = 0.0F;
      if (this.hurt_timer > 0) {
         return false;
      } else {
         if (par2 > 750.0F) {
            dm = 750.0F;
         }

         Entity e = par1DamageSource.func_76346_g();
         if (e != null && e instanceof EntityLivingBase) {
            EntityLivingBase enl = (EntityLivingBase)e;
            s = enl.field_70131_O * enl.field_70130_N;
            if (s > 30.0F && !MyUtils.isRoyalty(enl) && !(enl instanceof Godzilla) && !(enl instanceof GodzillaHead) && !(enl instanceof PitchBlack) && !(enl instanceof Kraken)) {
               dm /= 10.0F;
               this.hurt_timer = 50;
               this.large_unknown_detected = 1;
            }
         }

         if (!par1DamageSource.func_76355_l().equals("cactus")) {
            ret = super.func_70097_a(par1DamageSource, dm);
            this.hurt_timer = 20;
            e = par1DamageSource.func_76346_g();
            if (e != null && e instanceof EntityLivingBase && !(e instanceof GodzillaHead) && !(e instanceof Godzilla)) {
               this.func_70624_b((EntityLivingBase)e);
               this.func_70784_b(e);
               this.func_70661_as().func_75497_a((EntityLivingBase)e, 1.2);
            }
         }

         return ret;
      }
   }

   public void func_70077_a(EntityLightningBolt par1EntityLightningBolt) {
   }

   private void doLightningAttack(EntityLivingBase e) {
      if (e != null) {
         float var2 = 100.0F;
         e.func_70097_a(DamageSource.func_76358_a(this), var2);
         e.func_70015_d(5);

         for(int var3 = 0; var3 < 20; ++var3) {
            this.field_70170_p.func_72869_a("smoke", e.field_70165_t + (double)this.field_70146_Z.nextFloat() - (double)this.field_70146_Z.nextFloat(), e.field_70163_u + (double)this.field_70146_Z.nextFloat() - (double)this.field_70146_Z.nextFloat(), e.field_70161_v + (double)this.field_70146_Z.nextFloat(), (double)0.0F, (double)0.0F, (double)0.0F);
            this.field_70170_p.func_72869_a("largesmoke", e.field_70165_t + (double)this.field_70146_Z.nextFloat() - (double)this.field_70146_Z.nextFloat(), e.field_70163_u + (double)this.field_70146_Z.nextFloat() - (double)this.field_70146_Z.nextFloat(), e.field_70161_v + (double)this.field_70146_Z.nextFloat() - (double)this.field_70146_Z.nextFloat(), (double)0.0F, (double)0.0F, (double)0.0F);
            this.field_70170_p.func_72869_a("fireworksSpark", e.field_70165_t, e.field_70163_u, e.field_70161_v, this.field_70170_p.field_73012_v.nextGaussian(), this.field_70170_p.field_73012_v.nextGaussian(), this.field_70170_p.field_73012_v.nextGaussian());
         }

         this.field_70170_p.func_72956_a(e, "random.explode", 0.5F, 1.0F + (this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.5F);
         if (!this.field_70170_p.field_72995_K) {
            this.field_70170_p.func_72876_a(this, e.field_70165_t, e.field_70163_u, e.field_70161_v, 3.0F, this.field_70170_p.func_82736_K().func_82766_b("mobGriefing"));
         }

         this.field_70170_p.func_72942_c(new EntityLightningBolt(this.field_70170_p, e.field_70165_t, e.field_70163_u + (double)1.0F, e.field_70161_v));
         this.field_70170_p.func_72942_c(new EntityLightningBolt(this.field_70170_p, this.field_70165_t, this.field_70163_u + (double)15.0F, this.field_70161_v));
      }
   }

   protected void func_70628_a(boolean par1, int par2) {
      ItemStack is = null;
      this.dropItemRand(Items.field_151160_bD, 1);
      int var5 = 50 + this.field_70170_p.field_73012_v.nextInt(30);

      for(int var4 = 0; var4 < var5; ++var4) {
         this.dropItemRand(OreSpawnMain.MyGodzillaScale, 1);
      }

      var5 = 100 + this.field_70170_p.field_73012_v.nextInt(160);

      for(int var9 = 0; var9 < var5; ++var9) {
         this.dropItemRand(Items.field_151082_bd, 1);
      }

      var5 = 50 + this.field_70170_p.field_73012_v.nextInt(60);

      for(int var10 = 0; var10 < var5; ++var10) {
         this.dropItemRand(Items.field_151103_aS, 1);
      }

      int i = 25 + this.field_70170_p.field_73012_v.nextInt(15);

      for(int var11 = 0; var11 < i; ++var11) {
         int var3 = this.field_70170_p.field_73012_v.nextInt(80);
         switch (var3) {
            case 0:
               is = this.dropItemRand(OreSpawnMain.MyUltimateSword, 1);
               break;
            case 1:
               is = this.dropItemRand(Items.field_151045_i, 1);
               break;
            case 2:
               is = this.dropItemRand(Item.func_150898_a(Blocks.field_150484_ah), 1);
               break;
            case 3:
               is = this.dropItemRand(Items.field_151048_u, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77338_j, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77336_l, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77337_m, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77335_o, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77334_n, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77338_j, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 4:
               is = this.dropItemRand(Items.field_151047_v, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 5:
               is = this.dropItemRand(Items.field_151046_w, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77346_s, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 6:
               is = this.dropItemRand(Items.field_151056_x, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 7:
               is = this.dropItemRand(Items.field_151012_L, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 8:
               is = this.dropItemRand(Items.field_151161_ac, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77340_h, 1 + this.field_70170_p.field_73012_v.nextInt(2));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77341_i, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 9:
               is = this.dropItemRand(Items.field_151163_ad, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 10:
               is = this.dropItemRand(Items.field_151173_ae, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 11:
               is = this.dropItemRand(Items.field_151175_af, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77330_e, 5 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 12:
               is = this.dropItemRand(OreSpawnMain.MyUltimateBow, 1);
               break;
            case 13:
               is = this.dropItemRand(OreSpawnMain.MyUltimateAxe, 1);
               break;
            case 14:
               is = this.dropItemRand(Items.field_151042_j, 1);
               break;
            case 15:
               is = this.dropItemRand(OreSpawnMain.MyUltimatePickaxe, 1);
               break;
            case 16:
               is = this.dropItemRand(Items.field_151040_l, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77338_j, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77336_l, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77337_m, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77335_o, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77334_n, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77338_j, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 17:
               is = this.dropItemRand(Items.field_151037_a, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 18:
               is = this.dropItemRand(Items.field_151035_b, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77346_s, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 19:
               is = this.dropItemRand(Items.field_151036_c, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 20:
               is = this.dropItemRand(Items.field_151019_K, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 21:
               is = this.dropItemRand(Items.field_151028_Y, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77340_h, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77341_i, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 22:
               is = this.dropItemRand(Items.field_151030_Z, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 23:
               is = this.dropItemRand(Items.field_151165_aa, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 24:
               is = this.dropItemRand(Items.field_151167_ab, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77330_e, 5 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 25:
               is = this.dropItemRand(OreSpawnMain.MyUltimateShovel, 1);
               break;
            case 26:
               this.dropItemRand(Item.func_150898_a(Blocks.field_150339_S), 1);
               break;
            case 27:
               is = this.dropItemRand(Items.field_151074_bl, 1);
               break;
            case 28:
               is = this.dropItemRand(Items.field_151043_k, 1);
               break;
            case 29:
               is = this.dropItemRand(Items.field_151150_bK, 1);
               break;
            case 30:
               is = this.dropItemRand(Items.field_151010_B, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77338_j, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77336_l, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77337_m, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77335_o, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77334_n, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77338_j, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 31:
               is = this.dropItemRand(Items.field_151011_C, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 32:
               is = this.dropItemRand(Items.field_151005_D, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77346_s, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 33:
               is = this.dropItemRand(Items.field_151006_E, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 34:
               is = this.dropItemRand(Items.field_151013_M, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 35:
               is = this.dropItemRand(Items.field_151169_ag, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77340_h, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77341_i, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 36:
               is = this.dropItemRand(Items.field_151171_ah, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 37:
               is = this.dropItemRand(Items.field_151149_ai, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 38:
               is = this.dropItemRand(Items.field_151151_aj, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77330_e, 5 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 39:
               this.dropItemRand(Items.field_151153_ao, 1);
               break;
            case 40:
               this.dropItemRand(Item.func_150898_a(Blocks.field_150340_R), 1);
               break;
            case 41:
               EntityItem var33 = null;
               is = new ItemStack(Items.field_151153_ao, 1, 1);
               var33 = new EntityItem(this.field_70170_p, this.field_70165_t + (double)OreSpawnMain.OreSpawnRand.nextInt(3) - (double)OreSpawnMain.OreSpawnRand.nextInt(3), this.field_70163_u + (double)1.0F, this.field_70161_v + (double)OreSpawnMain.OreSpawnRand.nextInt(3) - (double)OreSpawnMain.OreSpawnRand.nextInt(3), is);
               if (var33 != null) {
                  this.field_70170_p.func_72838_d(var33);
               }
               break;
            case 42:
               is = this.dropItemRand(OreSpawnMain.MyExperienceSword, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77338_j, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77336_l, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77337_m, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77335_o, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77334_n, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77338_j, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 43:
               is = this.dropItemRand(OreSpawnMain.ExperienceHelmet, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77340_h, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77341_i, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 44:
               is = this.dropItemRand(OreSpawnMain.ExperienceBody, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 45:
               is = this.dropItemRand(OreSpawnMain.ExperienceLegs, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 46:
               is = this.dropItemRand(OreSpawnMain.ExperienceBoots, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77330_e, 5 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 47:
               is = this.dropItemRand(OreSpawnMain.MyAmethystSword, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77338_j, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77336_l, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77337_m, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77335_o, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77334_n, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77338_j, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 48:
               is = this.dropItemRand(OreSpawnMain.MyAmethystShovel, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 49:
               is = this.dropItemRand(OreSpawnMain.MyAmethystPickaxe, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77346_s, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 50:
               is = this.dropItemRand(OreSpawnMain.MyAmethystAxe, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 51:
               is = this.dropItemRand(OreSpawnMain.MyAmethystHoe, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 52:
               is = this.dropItemRand(Item.func_150898_a(OreSpawnMain.MyBlockAmethystBlock), 1);
               break;
            case 53:
               is = this.dropItemRand(OreSpawnMain.AmethystHelmet, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77340_h, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77341_i, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 54:
               is = this.dropItemRand(OreSpawnMain.AmethystBody, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 55:
               is = this.dropItemRand(OreSpawnMain.AmethystLegs, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 56:
               is = this.dropItemRand(OreSpawnMain.AmethystBoots, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77330_e, 5 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 57:
               is = this.dropItemRand(OreSpawnMain.RubyHelmet, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77340_h, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77341_i, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 58:
               is = this.dropItemRand(OreSpawnMain.RubyBody, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 59:
               is = this.dropItemRand(OreSpawnMain.RubyLegs, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 60:
               is = this.dropItemRand(OreSpawnMain.RubyBoots, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77330_e, 5 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 61:
               is = this.dropItemRand(OreSpawnMain.MyRubySword, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77338_j, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77336_l, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77337_m, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77335_o, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77334_n, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77338_j, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 62:
               is = this.dropItemRand(OreSpawnMain.MyRubyShovel, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 63:
               is = this.dropItemRand(OreSpawnMain.MyRubyPickaxe, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77346_s, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 64:
               is = this.dropItemRand(OreSpawnMain.MyRubyAxe, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 65:
               is = this.dropItemRand(OreSpawnMain.MyRubyHoe, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 66:
               is = this.dropItemRand(Item.func_150898_a(OreSpawnMain.MyBlockRubyBlock), 1);
               break;
            case 67:
               is = this.dropItemRand(OreSpawnMain.UltimateHelmet, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77340_h, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77341_i, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 68:
               is = this.dropItemRand(OreSpawnMain.UltimateBody, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 69:
               is = this.dropItemRand(OreSpawnMain.UltimateLegs, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77332_c, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77327_f, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77329_d, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77328_g, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 70:
               is = this.dropItemRand(OreSpawnMain.UltimateBoots, 1);
               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77330_e, 5 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }
               break;
            case 71:
               is = this.dropItemRand(OreSpawnMain.MyUltimateShovel, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
            case 72:
            default:
               break;
            case 73:
               is = this.dropItemRand(OreSpawnMain.MyUltimatePickaxe, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77346_s, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 74:
               is = this.dropItemRand(OreSpawnMain.MyUltimateAxe, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
               break;
            case 75:
               is = this.dropItemRand(OreSpawnMain.MyUltimateHoe, 1);
               if (this.field_70170_p.field_73012_v.nextInt(2) == 1) {
                  is.func_77966_a(Enchantment.field_77347_r, 2 + this.field_70170_p.field_73012_v.nextInt(4));
               }

               if (this.field_70170_p.field_73012_v.nextInt(6) == 1) {
                  is.func_77966_a(Enchantment.field_77349_p, 1 + this.field_70170_p.field_73012_v.nextInt(5));
               }
         }
      }

   }
}
