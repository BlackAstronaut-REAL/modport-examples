package xol.lostinfinity.item.weapon;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.init.TabsInit;
import xol.lostinfinity.item.basics.ItemBasic;
import xol.lostinfinity.item.classify.ICustomHoldPose;
import xol.lostinfinity.item.classify.ICustomRaytrace;
import xol.lostinfinity.item.classify.ISwitchModels;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.CustomRayTraceResult;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class ItemAttractorBeam extends ItemBasic implements ICustomRaytrace, ICustomHoldPose, ISwitchModels {
   public ItemAttractorBeam(String regName) {
      super(regName, TabsInit.TAB_AUXWEP);
      this.setModelSwitch("beamtype", this, 2);
   }

   public ActionResult<ItemStack> func_77659_a(World worldIn, EntityPlayer playerIn, EnumHand handIn) {
      ItemStack stack = playerIn.func_184586_b(handIn);
      if (!stack.func_77942_o()) {
         stack.func_77982_d(new NBTTagCompound());
         stack.func_77978_p().func_74768_a("beamtype_data", 0);
      }

      if (playerIn.func_70093_af()) {
         if (stack.func_77978_p().func_74762_e("beamtype_data") == 0) {
            stack.func_77978_p().func_74768_a("beamtype_data", 1);
         } else {
            stack.func_77978_p().func_74768_a("beamtype_data", 0);
         }

         worldIn.func_184133_a((EntityPlayer)null, playerIn.func_180425_c(), SoundEvents.field_187556_aj, SoundCategory.MASTER, 1.0F, 1.0F);
      } else if (!worldIn.field_72995_K) {
         CustomRayTraceResult trace_result = this.complexTrace(worldIn, playerIn, 90, (EnumParticleTypes)null, 3, 1, false, Entity.class, 1, 1.5F);
         if (trace_result != null && trace_result.getResultEntity() != null) {
            Entity beamed_entity = trace_result.getResultEntity();
            boolean repelling = stack.func_77978_p().func_74762_e("beamtype_data") == 1;
            double x_attract = 0.2;
            double z_attract = 0.2;
            double yDiff = Math.signum(playerIn.field_70163_u - beamed_entity.field_70163_u);
            boolean y_condition = yDiff > (double)0.0F && !repelling || yDiff < (double)0.0F && repelling;
            if (repelling) {
               x_attract *= (double)-1.0F;
               z_attract *= (double)-1.0F;
            }

            double xdifference = Math.signum(playerIn.field_70165_t - beamed_entity.field_70165_t);
            double zdifference = Math.signum(playerIn.field_70161_v - beamed_entity.field_70161_v);
            if (Math.abs(xdifference) < (double)2.0F) {
               x_attract *= (double)0.5F;
            }

            if (Math.abs(zdifference) < (double)2.0F) {
               z_attract *= (double)0.5F;
            }

            double xvelo = xdifference > (double)0.0F ? x_attract : -x_attract;
            double zvelo = zdifference > (double)0.0F ? z_attract : -z_attract;
            if (xvelo > (double)0.0F && beamed_entity.field_70159_w < 0.2 || xvelo < (double)0.0F && beamed_entity.field_70159_w > 0.2) {
               xvelo *= (double)4.0F;
            }

            if (zvelo > (double)0.0F && beamed_entity.field_70179_y < 0.2 || zvelo < (double)0.0F && beamed_entity.field_70179_y > 0.2) {
               zvelo *= (double)4.0F;
            }

            beamed_entity.func_70024_g(xvelo, y_condition ? (double)0.5F : (double)0.0F, zvelo);
            beamed_entity.field_70133_I = true;
            CustomParticleConfig config1 = new CustomParticleConfig();
            config1.createInstance().setParticle(repelling ? ParticleInit.REPEL_FIELD : ParticleInit.ATTRACT_FIELD).setSpread((double)1.0F, (double)1.0F, (double)1.0F).setCount(3).setIgnoreRange(true);
            IParticleSpawner.spawnParticle(worldIn, config1, beamed_entity.field_70165_t, beamed_entity.field_70163_u + (double)(beamed_entity.field_70131_O / 2.0F), beamed_entity.field_70161_v);
            worldIn.func_184133_a((EntityPlayer)null, playerIn.func_180425_c(), repelling ? SoundInit.ENTITY_PUSH : SoundInit.ENTITY_PULL, SoundCategory.MASTER, 1.0F, 1.0F);
         }
      }

      return super.func_77659_a(worldIn, playerIn, handIn);
   }

   @SideOnly(Side.CLIENT)
   public void func_77624_a(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      tooltip.add(TextFmt.Aqua + "Can be switched between a beam that pulls entities and pushes entities.");
   }
}
