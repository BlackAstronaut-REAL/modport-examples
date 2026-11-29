package xol.lostinfinity.mob.entity.sea.seaserpent;

public class EntitySeaSerpentTail extends EntitySeaSerpentSegment {
   public EntitySeaSerpentTail(EntitySeaSerpentController parent, EntitySeaSerpentSegment parentSegment) {
      super(parent, parentSegment, 1.375F, 1.0F);
      this.dSocketOffset = 0.9375F;
      this.dOriginDistance = 0.9375F;
   }
}
