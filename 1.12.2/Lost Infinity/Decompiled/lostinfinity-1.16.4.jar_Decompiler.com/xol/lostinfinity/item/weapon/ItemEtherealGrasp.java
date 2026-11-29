package xol.lostinfinity.item.weapon;

import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xol.lostinfinity.client.TextFmt;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.init.TabsInit;
import xol.lostinfinity.item.basics.ItemChanneling;
import xol.lostinfinity.item.classify.IMovingSoundSource;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.CustomRayTraceResult;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.data.RayTraceBuilder;
import xol.lostinfinity.util.fx.IParticleSpawner;
import xol.lostinfinity.util.math.LMath;

public class ItemEtherealGrasp extends ItemChanneling implements IMaxAttack, IMovingSoundSource {
   private static final float PULL_STRENGTH = 0.5F;

   public ItemEtherealGrasp(String regName) {
      super(regName);
      this.func_77637_a(TabsInit.TAB_AUXWEP);
   }

   public void chargeTick(World worldIn, EntityPlayer player, EnumHand hand, ItemStack stack, int chargeTime) {
      if (!worldIn.field_72995_K) {
         if (chargeTime % 30 == 0) {
            worldIn.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundInit.GENERIC_WEAPON_12, SoundCategory.PLAYERS, 0.7F, 0.5F);
         }

         CustomRayTraceResult result = RayTraceBuilder.entity(Entity.class, 75).raySize(1.5F).trace(player, true);
         if (result != null) {
            for(Entity entity : result.getResultEntities()) {
               if (chargeTime % 10 == 0 && entity instanceof EntityLivingBase) {
                  int denom = Math.max(1, 8 - MathHelper.func_76141_d((float)chargeTime) / 60);
                  IMaxAttack.dealMaxHealth(player, (EntityLivingBase)entity, 6, Arrays.asList("Aquatic"));
               }

               float holdDistance = entity.field_70130_N * entity.field_70130_N * 2.25F;
               Vec3d entityMiddle = entity.func_174791_d().func_72441_c((double)0.0F, (double)(entity.field_70131_O / 2.0F), (double)0.0F);
               Vec3d playerEye = player.func_174824_e(1.0F);
               Vec3d dir = entityMiddle.func_178788_d(playerEye);
               if (dir.func_189985_c() > (double)holdDistance) {
                  dir = LMath.fastNormalize(dir).func_186678_a((double)0.5F);
                  entity.field_70159_w = -dir.field_72450_a;
                  entity.field_70181_x = -dir.field_72448_b;
                  entity.field_70179_y = -dir.field_72449_c;
               } else {
                  entity.field_70159_w = (double)0.0F;
                  entity.field_70181_x = (double)0.0F;
                  entity.field_70179_y = (double)0.0F;
               }

               entity.field_70133_I = true;
               if (chargeTime % 5 == 0) {
                  CustomParticleConfig config = new CustomParticleConfig();
                  config.createInstance().setParticle(ParticleInit.GRASP).setIgnoreRange(true);
                  IParticleSpawner.spawnParticle(worldIn, config, entityMiddle);
               }
            }

         }
      }
   }

   @SideOnly(Side.CLIENT)
   public void func_77624_a(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      tooltip.add(TextFmt.Aqua + "Can be channelled to pull all entities where you are looking.");
      tooltip.add(TextFmt.Gold + "Channeling can last forever.");
      tooltip.add(TextFmt.Red + "Deals 12.5%-100% Max Health Damage twice per second.");
      tooltip.add(TextFmt.Italic + "Damage ramps up the longer you channel.");
      tooltip.add(TextFmt.Aqua + "Aquatic");
   }
}
