package xol.lostinfinity.projectile.entity;

import java.util.regex.Pattern;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.util.data.IMaxAttack;

public class EntitySelectionLaser extends EntityBaseThrowable {
   private int selectionType = 0;
   static Pattern pattern_ah = Pattern.compile("[a-h]");
   static Pattern pattern_io = Pattern.compile("[i-o]");
   static Pattern pattern_pz = Pattern.compile("[p-z]");
   static Pattern pattern_09 = Pattern.compile("[0-9]");

   public EntitySelectionLaser(World par1World) {
      super(par1World);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntitySelectionLaser(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
      this.func_70105_a(0.75F, 0.75F);
   }

   public EntitySelectionLaser(World par1World, double par2, double par4, double par6) {
      super(par1World, par2, par4, par6);
      this.func_70105_a(0.75F, 0.75F);
   }

   public void setSelectionType(int type) {
      this.selectionType = type;
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (result.field_72308_g != null && this.func_85052_h() != null && !result.field_72308_g.equals(this.func_85052_h()) && result.field_72308_g instanceof EntityLivingBase) {
            EntityLivingBase target = (EntityLivingBase)result.field_72308_g;
            String hit_name = target.func_70005_c_().toLowerCase();
            if (!hit_name.isEmpty() && this.regexMatch(this.selectionType, hit_name.substring(0, 1))) {
               IMaxAttack.dealMaxHealth(this, target, 2, 3.0F);
            }
         }

         this.func_70106_y();
      }

   }

   @SideOnly(Side.CLIENT)
   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70170_p.field_72995_K) {
         for(int k = 0; k < 4; ++k) {
            this.field_70170_p.func_175688_a(ParticleInit.LASER_FIZZLE, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70146_Z.nextDouble(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
         }
      }

   }

   protected float func_70185_h() {
      return 0.0F;
   }

   private boolean regexMatch(int selection, String ch) {
      switch (selection) {
         case 0:
            return pattern_ah.matcher(ch).matches();
         case 1:
            return pattern_io.matcher(ch).matches();
         case 2:
            return pattern_pz.matcher(ch).matches();
         case 3:
            return pattern_09.matcher(ch).matches();
         default:
            return false;
      }
   }
}
