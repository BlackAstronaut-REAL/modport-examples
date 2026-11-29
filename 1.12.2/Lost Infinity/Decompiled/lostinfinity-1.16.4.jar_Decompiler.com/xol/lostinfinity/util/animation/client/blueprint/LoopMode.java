package xol.lostinfinity.util.animation.client.blueprint;

public enum LoopMode {
   NONE,
   LOOP,
   HOLD;

   public static LoopMode parse(String val) {
      if ("hold_on_last_frame".equals(val)) {
         return HOLD;
      } else {
         return "true".equals(val) ? LOOP : NONE;
      }
   }
}
