package lol.lunexsolutions;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import net.minecraft.class_2338;

public final class BlockPositionHelper {
   private final Map<Integer, Long> R = new HashMap<>();
   private class_2338 i;
   private long Y;
   private long I;
   private long P;

   public void AAsVoid(long arg1, IntPredicate arg3, Predicate<class_2338> arg4) {
      this.R.entrySet().removeIf(var3xx -> arg1 >= var3xx.getValue() || !arg3.test(var3xx.getKey()));
      if (this.i != null && (arg1 >= this.Y || arg4.test(this.i))) {
         this.i = null;
      }
   }

   public boolean cAsBoolean(long arg1, int arg3) {
      return arg1 >= this.I && !this.R.containsKey(arg3);
   }

   public boolean IAsBoolean(long arg1) {
      return arg1 >= this.P && this.i == null && this.R.isEmpty();
   }

   public boolean UAsBoolean() {
      return !this.R.isEmpty();
   }

   public boolean JAsBoolean() {
      return this.i != null;
   }

   public void wAsVoid(long arg1, int arg3, int arg4) {
      this.gAsVoid(arg1, arg3, arg4, 10);
   }

   public void UAsVoid(long arg1, class_2338 arg3, int arg4, boolean arg5) {
      this.xAsVoid(arg1, arg3, arg4, arg5, 10);
   }

   public void gAsVoid(long arg1, int arg3, int arg4, int arg5) {
      this.I = arg1 + Math.max(1, arg4);
      this.R.put(arg3, arg1 + Math.clamp((long)arg5, 2, 40));
   }

   public void xAsVoid(long arg1, class_2338 arg3, int arg4, boolean arg5, int arg6) {
      this.P = arg1 + Math.max(1, arg4);
      if (arg5) {
         this.i = arg3.method_10062();
         this.Y = arg1 + Math.clamp((long)arg6, 2, 40);
      }
   }

   public void nAsVoid(long arg1, int arg3) {
      this.P = arg1 + Math.max(1, arg3);
   }

   public void zAsVoid() {
      this.R.clear();
      this.i = null;
      this.I = this.P = this.Y = 0L;
   }
}
