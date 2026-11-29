package xol.lostinfinity.util.math;

import java.util.TreeMap;
import javax.annotation.Nullable;

public class ComplexInterpolator<T, R> extends TreeMap<Float, T> {
   private Interpolation<T, R> interpolateFunc;
   private Parse<T, R> parseFunc;
   private R defaultValue = null;

   public ComplexInterpolator<T, R> setInterpolateFunc(Interpolation<T, R> interpolateFunc) {
      this.interpolateFunc = interpolateFunc;
      return this;
   }

   public ComplexInterpolator<T, R> setParseFunc(Parse<T, R> parseFunc) {
      this.parseFunc = parseFunc;
      return this;
   }

   public ComplexInterpolator<T, R> setDefaultValue(R value) {
      this.defaultValue = value;
      return this;
   }

   @Nullable
   public R interpolate(float key) {
      if (this.isEmpty()) {
         return this.defaultValue;
      } else if (this.containsKey(key)) {
         return this.parseFunc.parse(this.get(key));
      } else {
         float nextKey = this.getHigherKey(key);
         float lastKey = this.getLowerKey(key);
         if (nextKey == lastKey) {
            return this.parseFunc.parse(this.get(lastKey));
         } else {
            float t = (key - lastKey) / (nextKey - lastKey);
            T next = (T)this.get(nextKey);
            T prev = (T)this.get(lastKey);
            return this.interpolateFunc.interpolate(new Context(lastKey, nextKey), prev, next, t);
         }
      }
   }

   public float getHigherKey(float time) {
      Float high = (Float)this.higherKey(time);
      return high == null ? (Float)this.lastKey() : high;
   }

   public float getLowerKey(float time) {
      Float low = (Float)this.lowerKey(time);
      return low == null ? (Float)this.firstKey() : low;
   }

   public static class Context {
      public final float prevKey;
      public final float nextKey;

      public Context(float prevKey, float nextKey) {
         this.prevKey = prevKey;
         this.nextKey = nextKey;
      }
   }

   @FunctionalInterface
   public interface Interpolation<T, R> {
      R interpolate(Context var1, T var2, T var3, float var4);
   }

   @FunctionalInterface
   public interface Parse<T, R> {
      R parse(T var1);
   }
}
