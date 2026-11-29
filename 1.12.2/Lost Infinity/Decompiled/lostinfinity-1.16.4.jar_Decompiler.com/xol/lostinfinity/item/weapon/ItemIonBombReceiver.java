package xol.lostinfinity.item.weapon;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.BlockInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.init.TabsInit;
import xol.lostinfinity.item.basics.ItemCooldown;
import xol.lostinfinity.item.classify.ICustomRaytrace;
import xol.lostinfinity.item.classify.IModeSelect;
import xol.lostinfinity.mob.entity.misc.EntityIonExplosion;
import xol.lostinfinity.util.data.CustomRayTraceResult;

public class ItemIonBombReceiver extends ItemCooldown implements ICustomRaytrace, IModeSelect {
   public ItemIonBombReceiver(String regName) {
      super(regName);
      this.func_77637_a(TabsInit.TAB_AUXWEP);
   }

   protected boolean hasSimpleCooldown() {
      return false;
   }

   public ActionResult<ItemStack> func_77659_a(World worldIn, EntityPlayer playerIn, EnumHand handIn) {
      if (!this.showDurabilityBar(playerIn.func_184586_b(handIn))) {
         ItemStack stack = playerIn.func_184586_b(handIn);
         if (!worldIn.field_72995_K) {
            CustomRayTraceResult trace_result = this.simpleBlockTrace(worldIn, playerIn, 60);
            if (trace_result != null) {
               if (!stack.func_77978_p().func_74764_b("BombY0")) {
                  this.clearBombs(stack);
               }

               int foundEmpty = -1;

               for(int i = 0; i < 5; ++i) {
                  double yValue = stack.func_77978_p().func_74769_h("BombY" + i);
                  if (yValue == (double)-10.0F) {
                     foundEmpty = i;
                     break;
                  }

                  double xValue = stack.func_77978_p().func_74769_h("BombX" + i);
                  double zValue = stack.func_77978_p().func_74769_h("BombZ" + i);
                  BlockPos pos = new BlockPos(xValue, yValue, zValue);
                  if (worldIn.func_180495_p(pos).func_177230_c() != BlockInit.ionBomb) {
                     foundEmpty = i;
                     break;
                  }
               }

               if (foundEmpty == -1) {
                  BlockPos firstBomb = new BlockPos(stack.func_77978_p().func_74769_h("BombX0"), stack.func_77978_p().func_74769_h("BombY0"), stack.func_77978_p().func_74769_h("BombZ0"));
                  worldIn.func_175698_g(firstBomb);
                  foundEmpty = 0;
               }

               BlockPos resultPos = trace_result.getResultPos();
               stack.func_77978_p().func_74780_a("BombX" + foundEmpty, (double)resultPos.func_177958_n());
               stack.func_77978_p().func_74780_a("BombY" + foundEmpty, (double)resultPos.func_177956_o());
               stack.func_77978_p().func_74780_a("BombZ" + foundEmpty, (double)resultPos.func_177952_p());
               worldIn.func_175656_a(resultPos, BlockInit.ionBomb.func_176223_P());
               worldIn.func_184133_a((EntityPlayer)null, playerIn.func_180425_c(), SoundEvents.field_187772_dn, SoundCategory.MASTER, 1.5F, 0.9F + worldIn.field_73012_v.nextFloat() * 0.2F);
            }
         }

         stack.func_77978_p().func_74768_a("ComplexCooldown", 150);
         playerIn.func_184586_b(handIn).func_77978_p().func_74772_a("lastUse", System.currentTimeMillis());
      }

      return super.func_77659_a(worldIn, playerIn, handIn);
   }

   private boolean areNoBombs(ItemStack stack) {
      if (stack.func_77978_p().func_74764_b("BombY0")) {
         boolean foundBomb = false;

         for(int i = 0; i < 5; ++i) {
            double bombY = stack.func_77978_p().func_74769_h("BombY" + i);
            if (bombY != (double)-10.0F) {
               foundBomb = true;
            }
         }

         return !foundBomb;
      } else {
         return true;
      }
   }

   private void clearBombs(ItemStack stack) {
      for(int i = 0; i < 5; ++i) {
         stack.func_77978_p().func_74780_a("BombX" + i, (double)-10.0F);
         stack.func_77978_p().func_74780_a("BombY" + i, (double)-10.0F);
         stack.func_77978_p().func_74780_a("BombZ" + i, (double)-10.0F);
      }

   }

   @SideOnly(Side.CLIENT)
   public void func_77624_a(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      tooltip.add(TextFmt.Aqua + "Can place up to 5 Ion Bombs which can be detonated.");
      tooltip.add(TextFmt.Gold + "Ion Bomb Explosions Deal 200% Max Health Damage");
   }

   public void modeUpdate(ItemStack stack, EntityPlayer player) {
      if (!this.showDurabilityBar(stack)) {
         World worldIn = player.field_70170_p;
         if (!worldIn.field_72995_K) {
            if (this.areNoBombs(stack)) {
               player.func_145747_a(new TextComponentString(TextFmt.Red + "No bombs are placed."));
            } else {
               for(int i = 0; i < 5; ++i) {
                  double yValue = stack.func_77978_p().func_74769_h("BombY" + i);
                  if (yValue != (double)-10.0F) {
                     double xValue = stack.func_77978_p().func_74769_h("BombX" + i);
                     double zValue = stack.func_77978_p().func_74769_h("BombZ" + i);
                     BlockPos pos = new BlockPos(xValue, yValue, zValue);
                     if (worldIn.func_180495_p(pos).func_177230_c() == BlockInit.ionBomb) {
                        EntityIonExplosion bomb = new EntityIonExplosion(worldIn);
                        bomb.setCreator(player.func_110124_au());
                        bomb.func_70107_b((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p());
                        worldIn.func_72838_d(bomb);
                        worldIn.func_175698_g(pos);
                     }
                  }
               }

               this.clearBombs(stack);
               worldIn.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundInit.GENERIC_WEAPON_3, SoundCategory.MASTER, 1.5F, 0.9F + worldIn.field_73012_v.nextFloat() * 0.2F);
            }
         }

         stack.func_77978_p().func_74768_a("ComplexCooldown", 1500);
      }

   }
}
