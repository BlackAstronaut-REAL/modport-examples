package danger.orespawn;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.DamageSource;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

public class Termite extends EntityAnt {
   int attack_delay = 20;
   private int closest = 99999;
   private int tx = 0;
   private int ty = 0;
   private int tz = 0;

   public Termite(World par1World) {
      super(par1World);
      this.func_70105_a(0.2F, 0.2F);
      this.moveSpeed = (double)0.2F;
      this.field_70728_aV = 1;
      this.func_70661_as().func_75491_a(true);
      this.field_70714_bg.func_75776_a(0, new EntityAIPanic(this, (double)1.4F));
      this.field_70714_bg.func_75776_a(1, new EntityAIAttackOnCollide(this, EntityPlayer.class, (double)1.0F, false));
      this.field_70714_bg.func_75776_a(2, new MyEntityAIWanderALot(this, 8, (double)1.0F));
      if (OreSpawnMain.PlayNicely == 0) {
         this.field_70715_bh.func_75776_a(1, new EntityAINearestAttackableTarget(this, EntityPlayer.class, 6, true));
      }

   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)this.mygetMaxHealth());
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(this.moveSpeed);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)2.0F);
   }

   public int mygetMaxHealth() {
      return 5;
   }

   public boolean func_70652_k(Entity par1Entity) {
      if (OreSpawnMain.OreSpawnRand.nextInt(15) != 0) {
         return false;
      } else if (this.field_70170_p.field_73013_u == EnumDifficulty.PEACEFUL) {
         return false;
      } else {
         boolean var4 = par1Entity.func_70097_a(DamageSource.func_76358_a(this), 1.0F);
         return var4;
      }
   }

   public boolean func_70085_c(EntityPlayer par1EntityPlayer) {
      if (par1EntityPlayer == null) {
         return false;
      } else if (!(par1EntityPlayer instanceof EntityPlayerMP)) {
         return false;
      } else {
         ItemStack var2 = par1EntityPlayer.field_71071_by.func_70448_g();
         if (var2 != null && var2.field_77994_a <= 0) {
            par1EntityPlayer.field_71071_by.func_70299_a(par1EntityPlayer.field_71071_by.field_70461_c, (ItemStack)null);
            var2 = null;
         }

         if (var2 != null) {
            par1EntityPlayer.func_146105_b(new ChatComponentText("Empty your hand!"));
            return false;
         } else {
            if (par1EntityPlayer.field_71093_bK != OreSpawnMain.DimensionID5) {
               for(int i = 0; i < par1EntityPlayer.field_71071_by.field_70462_a.length; ++i) {
                  if (par1EntityPlayer.field_71071_by.field_70462_a[i] != null) {
                     par1EntityPlayer.func_146105_b(new ChatComponentText("Empty your inventory!"));
                     return false;
                  }
               }

               for(int var4 = 0; var4 < par1EntityPlayer.field_71071_by.field_70460_b.length; ++var4) {
                  if (par1EntityPlayer.field_71071_by.field_70460_b[var4] != null) {
                     par1EntityPlayer.func_146105_b(new ChatComponentText("Take off your armor!"));
                     return false;
                  }
               }

               MinecraftServer.func_71276_C().func_71203_ab().transferPlayerToDimension((EntityPlayerMP)par1EntityPlayer, OreSpawnMain.DimensionID5, new OreSpawnTeleporter(MinecraftServer.func_71276_C().func_71218_a(OreSpawnMain.DimensionID5), OreSpawnMain.DimensionID5, this.field_70170_p));
            } else {
               MinecraftServer.func_71276_C().func_71203_ab().transferPlayerToDimension((EntityPlayerMP)par1EntityPlayer, 0, new OreSpawnTeleporter(MinecraftServer.func_71276_C().func_71218_a(0), 0, this.field_70170_p));
            }

            return true;
         }
      }
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (!this.field_70128_L) {
         if (this.attack_delay > 0) {
            --this.attack_delay;
         }

         if (this.attack_delay <= 0) {
            this.attack_delay = 20;
            if (this.field_70170_p.field_73013_u != EnumDifficulty.PEACEFUL) {
               EntityLivingBase e = this.field_70170_p.func_72856_b(this, (double)1.5F);
               if (e != null) {
                  this.func_70652_k(e);
               }

            }
         }
      }
   }

   public boolean isWood(Block bid) {
      if (bid != Blocks.field_150422_aJ && bid != Blocks.field_150396_be && bid != Blocks.field_150344_f && bid != Blocks.field_150376_bx) {
         if (bid != Blocks.field_150373_bw && bid != Blocks.field_150324_C && bid != Blocks.field_150462_ai) {
            if (bid != Blocks.field_150472_an && bid != Blocks.field_150342_X && bid != Blocks.field_150466_ao && bid != Blocks.field_150452_aw) {
               if (bid != Blocks.field_150487_bG && bid != Blocks.field_150476_ad && bid != Blocks.field_150481_bH && bid != Blocks.field_150485_bF) {
                  return bid == OreSpawnMain.CrystalPlanksBlock;
               } else {
                  return true;
               }
            } else {
               return true;
            }
         } else {
            return true;
         }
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

   public void func_70629_bd() {
      if (!this.field_70128_L) {
         if (this.field_70170_p.field_73012_v.nextInt(200) == 1) {
            this.func_70604_c((EntityLivingBase)null);
         }

         if (this.field_70170_p.field_73012_v.nextInt(200) == 1 && OreSpawnMain.PlayNicely == 0) {
            this.closest = 99999;
            this.tx = this.ty = this.tz = 0;

            for(int i = 1; i < 8; ++i) {
               int j = i;
               if (i > 4) {
                  j = 4;
               }

               if (this.scan_it((int)this.field_70165_t, (int)this.field_70163_u + 1, (int)this.field_70161_v, i, j, i)) {
                  break;
               }

               if (i >= 5) {
                  ++i;
               }
            }

            int var3 = false;
            if (this.closest < 99999) {
               this.func_70661_as().func_75492_a((double)this.tx, (double)this.ty, (double)this.tz, (double)1.0F);
               if (this.closest < 6) {
                  if (this.field_70170_p.field_73012_v.nextInt(3) != 0) {
                     if (this.field_70170_p.func_82736_K().func_82766_b("mobGriefing")) {
                        this.field_70170_p.func_147465_d(this.tx, this.ty, this.tz, Blocks.field_150346_d, 0, 2);
                     }

                     if (this.findBuddies() < 10) {
                        spawnCreature(this.field_70170_p, "Termite", this.field_70165_t + (double)0.1F, this.field_70163_u + (double)0.1F, this.field_70161_v + (double)0.1F);
                     }
                  } else {
                     if (this.field_70170_p.func_82736_K().func_82766_b("mobGriefing")) {
                        this.field_70170_p.func_147465_d(this.tx, this.ty, this.tz, Blocks.field_150350_a, 0, 2);
                     }

                     if (this.findBuddies() < 10) {
                        spawnCreature(this.field_70170_p, "Termite", (double)((float)this.tx + 0.1F), (double)((float)this.ty + 0.1F), (double)((float)this.tz + 0.1F));
                     }
                  }

                  this.func_70691_i(1.0F);
               }
            }
         }

         super.func_70629_bd();
      }
   }

   private int findBuddies() {
      List var5 = this.field_70170_p.func_72872_a(Termite.class, this.field_70121_D.func_72314_b((double)3.0F, (double)3.0F, (double)3.0F));
      return var5.size();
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
}
