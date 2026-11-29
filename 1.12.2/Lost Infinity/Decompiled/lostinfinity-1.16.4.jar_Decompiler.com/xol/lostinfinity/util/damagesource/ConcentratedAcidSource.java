package xol.lostinfinity.util.damagesource;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;

public class ConcentratedAcidSource extends DamageSource {
   public ConcentratedAcidSource(String damageTypeIn) {
      super("lostinfinity." + damageTypeIn);
   }

   public ITextComponent func_151519_b(EntityLivingBase entityLivingBaseIn) {
      EntityLivingBase entitylivingbase = entityLivingBaseIn.func_94060_bK();
      String baseMsg = "%l$s decided to take a bath, in acid";
      baseMsg = baseMsg.replace("%l$s", entityLivingBaseIn.func_145748_c_().func_150254_d());
      return entitylivingbase == null ? new TextComponentString(baseMsg) : new TextComponentString((baseMsg + ",  while running from %2$s").replace("%2$s", entitylivingbase.func_145748_c_().func_150254_d()));
   }
}
