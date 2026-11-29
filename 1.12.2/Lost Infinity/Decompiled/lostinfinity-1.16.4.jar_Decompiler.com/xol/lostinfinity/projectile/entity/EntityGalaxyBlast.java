package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.RayTraceResult.Type;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.ItemInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntityGalaxyBlast extends EntityBaseThrowable {
   public EntityGalaxyBlast(World par1World) {
      super(par1World);
      this.func_70105_a(0.5F, 0.5F);
   }

   public EntityGalaxyBlast(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
   }

   public EntityGalaxyBlast(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (result.field_72308_g != null && this.func_85052_h() != null) {
            if (result.field_72308_g != this.func_85052_h() && result.field_72308_g instanceof EntityPlayer) {
               IMaxAttack.dealMaxHealth(this, (EntityLivingBase)result.field_72308_g, 5);
               this.func_70106_y();
            }
         } else if (result.field_72313_a == Type.BLOCK) {
            if (this.field_70170_p.func_180495_p(result.func_178782_a()).func_177230_c().equals(BlockInit.galDungeonTarget)) {
               EntityItem crystal = new EntityItem(this.field_70170_p, (double)result.func_178782_a().func_177958_n(), (double)result.func_178782_a().func_177956_o(), (double)result.func_178782_a().func_177952_p(), new ItemStack(ItemInit.chargedGalaxyCrystal));
               crystal.field_70159_w = (double)0.0F;
               crystal.field_70181_x = (double)0.0F;
               crystal.field_70179_y = (double)0.0F;
               this.field_70170_p.func_72838_d(crystal);
               this.func_184185_a(SoundInit.GAME_DING, 1.0F, 1.0F);
            }

            this.func_70106_y();
         }
      }

   }

   protected float func_70185_h() {
      return 0.0F;
   }

   @SideOnly(Side.CLIENT)
   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70170_p.field_72995_K) {
         for(int k = 0; k < 4; ++k) {
            this.field_70170_p.func_175688_a(EnumParticleTypes.SPELL_INSTANT, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70146_Z.nextDouble(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
         }
      }

   }
}
