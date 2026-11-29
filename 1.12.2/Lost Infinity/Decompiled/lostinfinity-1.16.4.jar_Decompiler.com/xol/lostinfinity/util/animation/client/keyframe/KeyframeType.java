package xol.lostinfinity.util.animation.client.keyframe;

public enum KeyframeType {
   LINEAR,
   SMOOTH,
   STEP;

   public static KeyframeType parse(String val) {
      if ("catmullrom".equals(val)) {
         return SMOOTH;
      } else {
         return "step".equals(val) ? STEP : LINEAR;
      }
   }
}
