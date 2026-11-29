package xol.lostinfinity.item.weapon;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.init.TabsInit;
import xol.lostinfinity.item.basics.ItemCooldown;
import xol.lostinfinity.item.classify.ICustomRaytrace;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.CustomRayTraceResult;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.fx.IParticleSpawner;

public class ItemRelicOfMirage extends ItemCooldown implements IMaxAttack, ICustomRaytrace {
   public ItemRelicOfMirage(String regName) {
      super(regName);
      this.func_77637_a(TabsInit.TAB_INFINITYWEP);
   }

   protected int getCooldown() {
      return 3000;
   }

   public ActionResult<ItemStack> func_77659_a(World worldIn, EntityPlayer playerIn, EnumHand handIn) {
      ItemStack stack = playerIn.func_184586_b(handIn);
      if (!this.showDurabilityBar(stack)) {
         if (!worldIn.field_72995_K) {
            CustomRayTraceResult trace_result = this.entityTrace(worldIn, playerIn, 60, EntityPlayer.class);
            if (trace_result != null && trace_result.getResultEntity() != null) {
               EntityPlayer tracedEntity = (EntityPlayer)trace_result.getResultEntity();
               if (!tracedEntity.func_184614_ca().func_190926_b()) {
                  ItemStack heldByTarget = tracedEntity.func_184614_ca();
                  ItemStack stolenCopy = heldByTarget.func_77946_l();
                  if (!stolenCopy.func_77942_o()) {
                     stolenCopy.func_77982_d(new NBTTagCompound());
                  }

                  stolenCopy.func_77978_p().func_74768_a("InfinityMiraged", playerIn.field_70173_aa);
                  stolenCopy.func_190920_e(1);
                  EntityItem stolenItem = new EntityItem(worldIn, playerIn.field_70165_t, playerIn.field_70163_u + (double)1.0F, playerIn.field_70161_v, stolenCopy);
                  stolenItem.field_70159_w = (double)0.0F;
                  stolenItem.field_70181_x = (double)0.0F;
                  stolenItem.field_70179_y = (double)0.0F;
                  worldIn.func_72838_d(stolenItem);
                  CustomParticleConfig config1 = new CustomParticleConfig();
                  config1.createInstance().setParticle(ParticleInit.ANCIENT_SPELL).setSpread((double)1.0F, (double)1.0F, (double)1.0F).setSpeed(0.3, (double)0.0F, 0.3).setVelSpread((double)1.0F, (double)0.0F, (double)1.0F).setCount(14).setIgnoreRange(true);
                  CustomParticleConfig config2 = new CustomParticleConfig();
                  config2.createInstance().setParticle(ParticleInit.ATTRACT_FIELD).setSpread((double)1.0F, (double)1.0F, (double)1.0F).setCount(3).setIgnoreRange(true);
                  IParticleSpawner.spawnParticle(worldIn, config1, playerIn.field_70165_t, playerIn.field_70163_u + (double)1.0F, playerIn.field_70161_v);
                  IParticleSpawner.spawnParticle(worldIn, config2, tracedEntity.field_70165_t, tracedEntity.field_70163_u + (double)1.0F, tracedEntity.field_70161_v);
                  worldIn.func_184133_a((EntityPlayer)null, playerIn.func_180425_c(), SoundInit.MAGIC_WEAPON_12, SoundCategory.PLAYERS, 1.0F, 0.8F + worldIn.field_73012_v.nextFloat() * 0.4F);
               }
            }
         }

         playerIn.func_184586_b(handIn).func_77978_p().func_74772_a("lastUse", System.currentTimeMillis());
      }

      return super.func_77659_a(worldIn, playerIn, handIn);
   }

   @SideOnly(Side.CLIENT)
   public void func_77624_a(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      tooltip.add(TextFmt.Gold + "Creates a miraged copy of target player's held item.");
      tooltip.add(TextFmt.Aqua + "Miraged items are fully functional but vanish when held after some time.");
   }
}
