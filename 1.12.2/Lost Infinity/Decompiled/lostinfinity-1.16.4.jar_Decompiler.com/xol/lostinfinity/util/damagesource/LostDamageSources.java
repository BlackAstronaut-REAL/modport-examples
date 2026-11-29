package xol.lostinfinity.util.damagesource;

import net.minecraft.util.DamageSource;

public enum LostDamageSources {
   ACIDIC_GEL(new AcidicGelSource("acidic_gel")),
   CONCENTRATED_ACID(new ConcentratedAcidSource("concentrated_acid"));

   public DamageSource source;

   private LostDamageSources(Object source) {
      this.source = source instanceof DamageSource ? (DamageSource)source : DamageSource.field_76380_i;
   }
}
