package xol.lostinfinity.projectile.entity;

import java.util.ArrayList;
import java.util.Collections;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.RayTraceResult.Type;
import net.minecraft.world.World;
import xol.lostinfinity.init.BlockInit;

public class EntityTentacleSeed extends EntityBaseThrowable {
   public EntityTentacleSeed(World par1World) {
      super(par1World);
   }

   public EntityTentacleSeed(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
   }

   public EntityTentacleSeed(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (result.field_72313_a == Type.BLOCK) {
            BlockPos startPos = result.func_178782_a();
            int max = 30;
            int count = 0;
            ArrayList<BlockPos> visited = new ArrayList();
            visited.add(startPos);

            for(; count < max; ++count) {
               ArrayList<BlockPos> neighbours = this.getNeighbours(startPos);
               Collections.shuffle(neighbours);

               for(BlockPos neighbour : neighbours) {
                  if (!visited.contains(neighbour)) {
                     Boolean canAdd = true;

                     for(BlockPos subNeighbour : this.getNeighbours(neighbour)) {
                        if (visited.contains(subNeighbour)) {
                           canAdd = false;
                           break;
                        }
                     }

                     if (canAdd) {
                        this.field_70170_p.func_175656_a(neighbour, BlockInit.viralGrowth.func_176223_P());
                        startPos = neighbour;
                        visited.add(neighbour);
                        break;
                     }
                  }
               }
            }
         }

         this.func_70106_y();
      }

   }

   private ArrayList<BlockPos> getNeighbours(BlockPos pos) {
      ArrayList<BlockPos> neighbours = new ArrayList();
      ArrayList<BlockPos> positions = new ArrayList();
      positions.add(pos.func_177982_a(1, 0, 0));
      positions.add(pos.func_177982_a(-1, 0, 0));
      positions.add(pos.func_177982_a(0, 1, 0));
      positions.add(pos.func_177982_a(0, -1, 0));
      positions.add(pos.func_177982_a(0, 0, 1));
      positions.add(pos.func_177982_a(0, 0, -1));

      for(BlockPos position : positions) {
         if (this.field_70170_p.func_175623_d(position)) {
            neighbours.add(position);
         }
      }

      return neighbours;
   }

   protected float func_70185_h() {
      return 0.05F;
   }
}
