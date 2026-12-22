package lol.lunexsolutions;

import java.util.IdentityHashMap;
import java.util.Map.Entry;
import java.util.function.Predicate;

public final class SVoid5Ops {
   public static final int O = 64;
   public static final double D = 3.0;
   private final IdentityHashMap<Object, Double> Z = new IdentityHashMap<>();
   private final IdentityHashMap<Object, Double> y = new IdentityHashMap<>();

   public void TextStyleHelper(Object arg1, boolean arg2, double arg3) {
      this.JDoubleOps(arg3, arg0 -> true);
      if (!arg2) {
         this.Z.remove(arg1);
      } else {
         if (this.Z.size() >= 64 && !this.Z.containsKey(arg1)) {
            sAsVoid(this.Z);
         }

         this.Z.put(arg1, arg3);
      }
   }

   public boolean VAsBoolean(Object arg1, double arg2) {
      this.JDoubleOps(arg2, arg0 -> true);
      Double d0 = this.Z.remove(arg1);
      if (this.y.containsKey(arg1)) {
         return false;
      } else {
         if (this.y.size() >= 64) {
            sAsVoid(this.y);
         }

         this.y.put(arg1, arg2);
         return d0 != null && arg2 >= d0 && arg2 - d0 <= 3.0;
      }
   }

   public void UAsVoid(Object arg1) {
      this.Z.remove(arg1);
   }

   public void JDoubleOps(double arg1, Predicate<Object> arg3) {
      this.Z.entrySet().removeIf(var3xx -> arg1 < var3xx.getValue() || arg1 - var3xx.getValue() > 3.0 || !arg3.test(var3xx.getKey()));
      this.y.entrySet().removeIf(var3xx -> arg1 < var3xx.getValue() || arg1 - var3xx.getValue() > 12.0 || !arg3.test(var3xx.getKey()));
   }

   public int UAsInt() {
      return this.Z.size();
   }

   public int uAsInt() {
      return this.y.size();
   }

   public void vAsVoid() {
      this.Z.clear();
      this.y.clear();
   }

   private static void sAsVoid(IdentityHashMap<Object, Double> arg0) {
      Object object = null;
      double d0 = 1.0 / 0.0;

      for (Entry entry : arg0.entrySet()) {
         if ((Double)entry.getValue() < d0) {
            object = entry.getKey();
            d0 = (Double)entry.getValue();
         }
      }

      arg0.remove(object);
   }
}
