package danger.orespawn;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.Teleporter;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public class OreSpawnTeleporter extends Teleporter {
   private WorldServer world;
   private World oldWorld;
   private Random random;
   private int newdim;

   public OreSpawnTeleporter(WorldServer par1WorldServer, int dim, World par2World) {
      super(par1WorldServer);
      this.world = par1WorldServer;
      this.oldWorld = par2World;
      this.random = new Random(par1WorldServer.func_72905_C());
      this.newdim = dim;
   }

   public void func_77185_a(Entity par1Entity, double par2, double par4, double par6, float par8) {
      this.justPutMe(par1Entity);
   }

   public boolean func_77184_b(Entity par1Entity, double par2, double par4, double par6, float par8) {
      this.justPutMe(par1Entity);
      return true;
   }

   public boolean func_85188_a(Entity par1Entity) {
      return true;
   }

   private boolean isGroundBlock(Block bid) {
      if (bid == Blocks.field_150350_a) {
         return false;
      } else if (bid == Blocks.field_150346_d) {
         return true;
      } else if (bid == Blocks.field_150349_c) {
         return true;
      } else if (bid == Blocks.field_150348_b) {
         return true;
      } else if (bid == Blocks.field_150377_bs) {
         return true;
      } else if (bid == Blocks.field_150424_aL) {
         return true;
      } else if (bid == Blocks.field_150347_e) {
         return true;
      } else if (bid == Blocks.field_150354_m) {
         return true;
      } else if (bid == Blocks.field_150322_A) {
         return true;
      } else {
         return bid == Blocks.field_150458_ak;
      }
   }

   public boolean justPutMe(Entity par1Entity) {
      int posX = (int)par1Entity.field_70165_t;
      int posZ = (int)par1Entity.field_70161_v;
      int posY = 120;
      int found = 0;
      int inarow = 0;
      int airfound = 0;

      for(int i = 0; i < 1000 && found == 0; ++i) {
         for(posY = 180; posY > 1; --posY) {
            Block bid = this.world.func_147439_a(posX, posY + 1, posZ);
            if (bid != Blocks.field_150350_a && bid != null) {
               if (this.isGroundBlock(bid)) {
                  ++inarow;
               }

               if (airfound != 0 && inarow >= 3) {
                  break;
               }
            } else {
               inarow = 0;
               bid = this.world.func_147439_a(posX, posY, posZ);
               if (bid == Blocks.field_150350_a || bid == null) {
                  airfound = 1;
                  bid = this.world.func_147439_a(posX, posY - 1, posZ);
                  if (bid != Blocks.field_150350_a && bid != null) {
                     if (this.world.func_147439_a(posX, posY - 1, posZ).func_149688_o().func_76220_a()) {
                        found = 1;
                     } else if (bid == Blocks.field_150329_H && this.world.func_147439_a(posX, posY - 2, posZ).func_149688_o().func_76220_a()) {
                        found = 1;
                        --posY;
                     }
                     break;
                  }
               }
            }
         }

         if (found == 0) {
            posX = (int)par1Entity.field_70165_t + this.world.field_73012_v.nextInt(3 + i / 5) - this.world.field_73012_v.nextInt(3 + i / 5);
            if (i > 100) {
               posX = posX + OreSpawnMain.OreSpawnRand.nextInt(2 + i / 5) - OreSpawnMain.OreSpawnRand.nextInt(2 + i / 5);
            }

            if (i > 500) {
               posX = posX + this.random.nextInt(2 + i / 5) - this.random.nextInt(2 + i / 5);
            }

            posZ = (int)par1Entity.field_70161_v + this.world.field_73012_v.nextInt(3 + i / 5) - this.world.field_73012_v.nextInt(3 + i / 5);
            if (i > 100) {
               posZ = posZ + OreSpawnMain.OreSpawnRand.nextInt(2 + i / 5) - OreSpawnMain.OreSpawnRand.nextInt(2 + i / 5);
            }

            if (i > 500) {
               posZ = posZ + this.random.nextInt(2 + i / 5) - this.random.nextInt(2 + i / 5);
            }

            airfound = 0;
            inarow = 0;
         }
      }

      if (found == 0) {
         posX = (int)par1Entity.field_70165_t;
         posZ = (int)par1Entity.field_70161_v;

         for(posY = 180; posY > 1 && (Blocks.field_150350_a != this.world.func_147439_a(posX, posY + 1, posZ) || Blocks.field_150350_a != this.world.func_147439_a(posX, posY, posZ) || Blocks.field_150350_a == this.world.func_147439_a(posX, posY - 1, posZ)); --posY) {
         }
      }

      double oldX = par1Entity.field_70165_t;
      double oldY = par1Entity.field_70163_u;
      double oldZ = par1Entity.field_70161_v;
      double newX = (double)posX;
      double newZ = (double)posZ;
      double newY = (double)posY;
      if (newX < (double)0.0F) {
         newX -= (double)0.5F;
      } else {
         newX += (double)0.5F;
      }

      if (newZ < (double)0.0F) {
         newZ -= (double)0.5F;
      } else {
         newZ += (double)0.5F;
      }

      par1Entity.func_70012_b(newX, newY, newZ, par1Entity.field_70177_z, 0.0F);
      par1Entity.field_70159_w = par1Entity.field_70181_x = par1Entity.field_70179_y = (double)0.0F;
      MinecraftServer minecraftserver = MinecraftServer.func_71276_C();
      WorldServer worldserver = minecraftserver.func_71218_a(this.oldWorld.field_73011_w.field_76574_g);
      WorldServer worldserver1 = minecraftserver.func_71218_a(this.newdim);
      if (par1Entity instanceof EntityPlayer) {
         EntityPlayer ep = (EntityPlayer)par1Entity;
         AxisAlignedBB bb = AxisAlignedBB.func_72330_a(oldX - (double)24.0F, oldY - (double)12.0F, oldZ - (double)24.0F, oldX + (double)24.0F, oldY + (double)12.0F, oldZ + (double)24.0F);

         for(Entity var3 : this.oldWorld.func_72872_a(EntityTameable.class, bb)) {
            EntityTameable et = (EntityTameable)var3;
            if (!et.func_70906_o()) {
               String p1 = ep.func_110124_au().toString();
               String p2 = et.func_152113_b();
               if (p1 != null && p2 != null && p1.equals(p2) || et.func_152114_e(ep)) {
                  this.sendToThisDimension(var3, newX, newY, newZ, (int)ep.field_70177_z);
               }
            }
         }
      }

      worldserver.func_82742_i();
      worldserver1.func_82742_i();
      return true;
   }

   public void sendToThisDimension(Entity e, double newX, double newY, double newZ, int ro) {
      if (!this.oldWorld.field_72995_K) {
         e.field_70170_p.func_72900_e(e);
         e.field_70128_L = false;
         e.func_70012_b(newX, newY, newZ, (float)ro, 0.0F);
         e.field_70159_w = e.field_70181_x = e.field_70179_y = (double)0.0F;
         e.func_70029_a(this.world);
         Entity var6 = EntityList.func_75620_a(EntityList.func_75621_b(e), this.world);
         if (var6 != null) {
            var6.func_82141_a(e, true);
            var6.func_70012_b(newX, newY, newZ, (float)ro, 0.0F);
            var6.field_70159_w = var6.field_70181_x = var6.field_70179_y = (double)0.0F;
            var6.func_70029_a(this.world);
            this.world.func_72838_d(var6);
         }

         e.field_70128_L = true;
      }
   }

   public void func_85189_a(long par1) {
   }
}
