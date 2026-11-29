package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.init.DimensionInit;
import xol.lostinfinity.mob.entity.contest.controller.EntityControllerHunters;

public class EntityBloodhunterBlast extends EntityBaseThrowable {
   public EntityBloodhunterBlast(World par1World) {
      super(par1World);
   }

   public EntityBloodhunterBlast(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
      this.func_70105_a(1.0F, 1.0F);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (result.field_72308_g != null && result.field_72308_g != this.func_85052_h() && result.field_72308_g instanceof EntityPlayer && this.field_70170_p.field_73011_w.func_186058_p() == DimensionInit.grandmasterOutpost) {
            EntityPlayer player = (EntityPlayer)result.field_72308_g;

            for(EntityControllerHunters search_cont : this.field_70170_p.func_72872_a(EntityControllerHunters.class, this.getArenaAABB())) {
               search_cont.removePlayer(player);
            }
         }

         this.func_70106_y();
      }

   }

   protected AxisAlignedBB getArenaAABB() {
      return new AxisAlignedBB(new BlockPos(0, 20, 160), new BlockPos(62, 42, 222));
   }

   protected float func_70185_h() {
      return 0.05F;
   }

   @SideOnly(Side.CLIENT)
   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70170_p.field_72995_K) {
         this.field_70170_p.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
      }

   }
}
