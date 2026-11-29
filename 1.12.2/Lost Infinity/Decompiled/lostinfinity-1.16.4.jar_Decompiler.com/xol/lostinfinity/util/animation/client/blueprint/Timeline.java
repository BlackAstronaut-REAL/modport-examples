package xol.lostinfinity.util.animation.client.blueprint;

import net.minecraft.util.math.Vec3d;
import xol.lostinfinity.util.animation.client.keyframe.AbstractKeyframe;
import xol.lostinfinity.util.animation.client.keyframe.KeyframeType;
import xol.lostinfinity.util.animation.client.keyframe.PositionKeyframe;
import xol.lostinfinity.util.animation.client.keyframe.RotationKeyframe;
import xol.lostinfinity.util.animation.client.keyframe.ScaleKeyframe;
import xol.lostinfinity.util.math.ComplexInterpolator;
import xol.lostinfinity.util.math.EulerAngle;

public class Timeline {
   public final ComplexInterpolator<PositionKeyframe, Vec3d> position = (new ComplexInterpolator<PositionKeyframe, Vec3d>()).setParseFunc(AbstractKeyframe::getValue);
   public final ComplexInterpolator<RotationKeyframe, EulerAngle> rotation = (new ComplexInterpolator<RotationKeyframe, EulerAngle>()).setParseFunc(AbstractKeyframe::getValue);
   public final ComplexInterpolator<ScaleKeyframe, Vec3d> scale = (new ComplexInterpolator<ScaleKeyframe, Vec3d>()).setParseFunc(AbstractKeyframe::getValue);

   public Timeline() {
      this.position.setInterpolateFunc((ctx, prev, next, ratio) -> {
         switch (getType(prev, next)) {
            case LINEAR:
               return XLerp.lerp((Vec3d)prev.getValue(), (Vec3d)next.getValue(), (double)ratio);
            case SMOOTH:
               PositionKeyframe pPrev = (PositionKeyframe)this.position.get(this.position.getLowerKey(ctx.prevKey));
               PositionKeyframe nNext = (PositionKeyframe)this.position.get(this.position.getHigherKey(ctx.nextKey));
               return XLerp.smoothLerp((Vec3d)pPrev.getValue(), (Vec3d)prev.getValue(), (Vec3d)next.getValue(), (Vec3d)nNext.getValue(), (double)ratio);
            case STEP:
               return (Vec3d)prev.getValue();
            default:
               return Vec3d.field_186680_a;
         }
      });
      this.rotation.setInterpolateFunc((ctx, prev, next, ratio) -> {
         switch (getType(prev, next)) {
            case LINEAR:
               return XLerp.lerp((EulerAngle)prev.getValue(), (EulerAngle)next.getValue(), (double)ratio);
            case SMOOTH:
               RotationKeyframe pPrev = (RotationKeyframe)this.rotation.get(this.rotation.getLowerKey(ctx.prevKey));
               RotationKeyframe nNext = (RotationKeyframe)this.rotation.get(this.rotation.getHigherKey(ctx.nextKey));
               return XLerp.smoothLerp((EulerAngle)pPrev.getValue(), (EulerAngle)prev.getValue(), (EulerAngle)next.getValue(), (EulerAngle)nNext.getValue(), (double)ratio);
            case STEP:
               return (EulerAngle)prev.getValue();
            default:
               return new EulerAngle(0.0F, 0.0F, 0.0F);
         }
      });
      this.scale.setInterpolateFunc((ctx, prev, next, ratio) -> {
         switch (getType(prev, next)) {
            case LINEAR:
               return XLerp.lerp((Vec3d)prev.getValue(), (Vec3d)next.getValue(), (double)ratio);
            case SMOOTH:
               ScaleKeyframe pPrev = (ScaleKeyframe)this.scale.get(this.scale.getLowerKey(ctx.prevKey));
               ScaleKeyframe nNext = (ScaleKeyframe)this.scale.get(this.scale.getHigherKey(ctx.nextKey));
               return XLerp.smoothLerp((Vec3d)pPrev.getValue(), (Vec3d)prev.getValue(), (Vec3d)next.getValue(), (Vec3d)nNext.getValue(), (double)ratio);
            case STEP:
               return (Vec3d)prev.getValue();
            default:
               return new Vec3d((double)1.0F, (double)1.0F, (double)1.0F);
         }
      });
   }

   public static KeyframeType getType(AbstractKeyframe<?> last, AbstractKeyframe<?> next) {
      if (last.getType() == KeyframeType.STEP) {
         return KeyframeType.STEP;
      } else {
         return last.getType() != KeyframeType.SMOOTH && next.getType() != KeyframeType.SMOOTH ? KeyframeType.LINEAR : KeyframeType.SMOOTH;
      }
   }
}
