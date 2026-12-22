package lol.lunexsolutions;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

public final class RemoveEldestEntry {
   private final Map<RemoveEldestEntry.Type_c, Integer> L = lAsMap();
   private final Map<RemoveEldestEntry.Type_c, String> c = lAsMap();
   private Object O;
   private int q;

   private static <V> Map<RemoveEldestEntry.Type_c, V> lAsMap() {
      return new LinkedHashMap<RemoveEldestEntry.Type_c, V>(64, 0.75F, true) {
         @Override
         protected boolean removeEldestEntry(Entry<RemoveEldestEntry.Type_c, V> arg1) {
            return this.size() > 512;
         }
      };
   }

   public void DAsVoid(Object arg1, int arg2) {
      if (this.O != arg1 || this.q != arg2) {
         this.L.clear();
         this.c.clear();
         this.O = arg1;
         this.q = arg2;
      }
   }

   public int aAsInt(String arg1, int arg2, IntSupplier arg3) {
      return arg1.length() > 256 ? arg3.getAsInt() : this.L.computeIfAbsent(new RemoveEldestEntry.Type_c(arg1, arg2, 0), var1x -> arg3.getAsInt());
   }

   public String nAsString(String arg1, int arg2, int arg3, Supplier<String> arg4) {
      return arg1.length() > 256 ? arg4.get() : this.c.computeIfAbsent(new RemoveEldestEntry.Type_c(arg1, arg2, arg3), var1x -> arg4.get());
   }

   int lAsInt() {
      return this.L.size();
   }

   int OAsInt() {
      return this.c.size();
   }

   private record Type_c(String text, int style, int width) {
   }
}
