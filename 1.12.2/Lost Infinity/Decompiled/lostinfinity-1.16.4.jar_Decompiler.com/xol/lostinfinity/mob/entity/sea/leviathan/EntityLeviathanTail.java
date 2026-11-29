package xol.lostinfinity.mob.entity.sea.leviathan;

public class EntityLeviathanTail extends EntityLeviathanSegment {
   public EntityLeviathanTail(EntityLeviathanController parent, EntityLeviathanSegment parentSegment) {
      super(parent, parentSegment, 1.375F, 1.0F);
      this.dSocketOffset = 0.9375F;
      this.dOriginDistance = 0.9375F;
   }
}
