package lol.lunexsolutions;

import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_310;
import net.minecraft.class_5223;
import net.minecraft.class_5250;
import net.minecraft.class_5348;

public final class DisplayAliasManager {
   private static Map<String, String> P = Map.of();
   private static Object B;
   private static long V;
   private static final ReferenceQueue<class_5348> f = new ReferenceQueue<>();
   private static final Set<DisplayAliasManager.Type_t> l = new HashSet<>();

   public static long CAsLong() {
      return V;
   }

   public static void kAsVoid() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      HashMap hashmap = new HashMap();
      if (class_310.field_1687 != null && ml.jAsBoolean()) {
         String s = ml.QAsString(class_310.method_1548().method_44717());
         CAsVoid(hashmap, class_310.method_1548().method_1676(), s);
         if (class_310.field_1724 != null) {
            CAsVoid(hashmap, class_310.field_1724.method_7334().name(), s);
         }
      }

      tAsVoid(class_310.field_1687, hashmap);

      for (Reference reference = f.poll(); reference != null; reference = f.poll()) {
         l.remove(reference);
      }
   }

   static void tAsVoid(Object arg0, Map<String, String> arg1) {
      if (B != arg0 || !arg1.equals(P)) {
         B = arg0;
         P = Map.copyOf(arg1);
         V++;
         l.clear();
         ClientLog.XAsVoid("Appearance", "Display aliases refreshed: {} participants; chat will reflow", P.size());
      }
   }

   private static void CAsVoid(Map<String, String> arg0, String arg1, String arg2) {
      if (!arg2.isEmpty() && !arg1.equals(arg2)) {
         arg0.put(arg1.toLowerCase(Locale.ROOT), arg2);
      }
   }

   public static class_2561 eAsText(class_2561 arg0) {
      return RecoveredRuntimeOperations.m2(5) != 278670771 ? arg0 : (class_2561)BAsStringVisitable(arg0);
   }

   public static class_5348 BAsStringVisitable(class_5348 arg0) {
      if (RecoveredRuntimeOperations.m2(6) != 1585040842) {
         return arg0;
      } else {
         return !P.isEmpty() && ml.jAsBoolean() && class_310.method_1551().field_1687 != null ? dAsStringVisitable(arg0) : arg0;
      }
   }

   static class_5348 dAsStringVisitable(class_5348 arg0) {
      if (l.contains(new DisplayAliasManager.Type_t(arg0, null))) {
         return arg0;
      } else {
         class_2561 class_2561 = cAsText(arg0, P);
         if (class_2561 != arg0) {
            l.add(new DisplayAliasManager.Type_t(class_2561, f));
         }

         return class_2561;
      }
   }

   public static class_2561 pAsText(UUID arg0, String arg1, class_2561 arg2) {
      if (RecoveredRuntimeOperations.m2(7) != 1266592547) {
         return arg2;
      } else {
         String s = ml.QAsString(arg0);
         if (s.isEmpty()) {
            return arg2;
         } else {
            class_2561 class_2561 = cAsText(arg2, Map.of(arg1.toLowerCase(Locale.ROOT), s));
            if (class_2561 != arg2) {
               l.add(new DisplayAliasManager.Type_t(class_2561, f));
            }

            return class_2561;
         }
      }
   }

   public static class_2561 cAsText(class_5348 arg0, Map<String, String> arg1) {
      if (arg1.isEmpty()) {
         return QAsText(arg0);
      } else {
         String s = arg0.getString();
         List list = null;
         if (s.indexOf(167) >= 0) {
            list = ZAsList(arg0);
            StringBuilder stringbuilder = new StringBuilder();

            for (Object _o : list) {
               DisplayAliasManager.Type_u displayaliasmanager$type_u = (DisplayAliasManager.Type_u)_o;
               stringbuilder.append(displayaliasmanager$type_u.text());
            }

            s = stringbuilder.toString();
         }

         ArrayList arraylist = new ArrayList();
         int i = 0;

         while (i < s.length()) {
            if (!FAsBoolean(s.charAt(i))) {
               i++;
            } else {
               int j = i;

               while (i < s.length() && FAsBoolean(s.charAt(i))) {
                  i++;
               }

               String s1 = arg1.get(s.substring(j, i).toLowerCase(Locale.ROOT));
               if (s1 != null && !s1.equals(s.substring(j, i))) {
                  arraylist.add(new DisplayAliasManager.Type_x(j, i, s1));
               }
            }
         }

         if (arraylist.isEmpty()) {
            return QAsText(arg0);
         } else {
            if (list == null) {
               list = ZAsList(arg0);
            }

            class_5250 class_5250 = class_2561.method_43473();
            int k = 0;

            for (Object _o : arraylist) {
               DisplayAliasManager.Type_x displayaliasmanager$type_x = (DisplayAliasManager.Type_x)_o;
               hAsVoid(class_5250, list, k, displayaliasmanager$type_x.start());
               class_2583 class_2583 = net.minecraft.class_2583.field_24360;

               for (Object _o2 : list) {
                  DisplayAliasManager.Type_u displayaliasmanager$type_u1 = (DisplayAliasManager.Type_u)_o2;
                  if (displayaliasmanager$type_u1.start() <= displayaliasmanager$type_x.start()
                     && displayaliasmanager$type_u1.end() > displayaliasmanager$type_x.start()) {
                     class_2583 = displayaliasmanager$type_u1.style();
                     break;
                  }
               }

               class_5250.method_10852(class_2561.method_43470(displayaliasmanager$type_x.name()).method_10862(class_2583));
               k = displayaliasmanager$type_x.end();
            }

            hAsVoid(class_5250, list, k, s.length());
            return class_5250;
         }
      }
   }

   private static List<DisplayAliasManager.Type_u> ZAsList(class_5348 arg0) {
      ArrayList arraylist = new ArrayList();
      int[] aint = new int[]{0};
      arg0.method_27658((var2xx, arg3) -> {
         if (arg3.indexOf(167) < 0) {
            arraylist.add(new DisplayAliasManager.Type_u(aint[0], aint[0] + arg3.length(), var2xx, arg3));
            aint[0] += arg3.length();
         } else {
            StringBuilder stringbuilder = new StringBuilder();
            class_2583[] aclass_2583 = new class_2583[]{var2xx};
            class_5223.method_27479(arg3, var2xx, (var4xx, var5xx, arg6) -> {
               if (!var5xx.equals(aclass_2583[0])) {
                  KAsVoid(arraylist, aint, aclass_2583[0], stringbuilder);
                  aclass_2583[0] = var5xx;
               }

               stringbuilder.appendCodePoint(arg6);
               return true;
            });
            KAsVoid(arraylist, aint, aclass_2583[0], stringbuilder);
         }

         return Optional.empty();
      }, class_2583.field_24360);
      return arraylist;
   }

   private static void KAsVoid(List<DisplayAliasManager.Type_u> arg0, int[] arg1, class_2583 arg2, StringBuilder arg3) {
      if (!arg3.isEmpty()) {
         String s = arg3.toString();
         arg0.add(new DisplayAliasManager.Type_u(arg1[0], arg1[0] + s.length(), arg2, s));
         arg1[0] += s.length();
         arg3.setLength(0);
      }
   }

   private static class_2561 QAsText(class_5348 arg0) {
      if (arg0 instanceof class_2561 class_2561) {
         return class_2561;
      } else {
         class_5250 class_5250 = class_2561.method_43473();
         arg0.method_27658((var1xx, var2x) -> {
            class_5250.method_10852(class_2561.method_43470(var2x).method_10862(var1xx));
            return Optional.empty();
         }, class_2583.field_24360);
         return class_5250;
      }
   }

   private static void hAsVoid(class_5250 arg0, List<DisplayAliasManager.Type_u> arg1, int arg2, int arg3) {
      for (DisplayAliasManager.Type_u displayaliasmanager$type_u : arg1) {
         int i = Math.max(arg2, displayaliasmanager$type_u.start());
         int j = Math.min(arg3, displayaliasmanager$type_u.end());
         if (i < j) {
            arg0.method_10852(
               class_2561.method_43470(
                     displayaliasmanager$type_u.text().substring(i - displayaliasmanager$type_u.start(), j - displayaliasmanager$type_u.start())
                  )
                  .method_10862(displayaliasmanager$type_u.style())
            );
         }
      }
   }

   private static boolean FAsBoolean(char arg0) {
      return arg0 >= 'a' && arg0 <= 'z' || arg0 >= 'A' && arg0 <= 'Z' || arg0 >= '0' && arg0 <= '9' || arg0 == '_';
   }

   private static final class Type_t extends WeakReference<class_5348> {
      private final int a;

      Type_t(class_5348 arg1, ReferenceQueue<class_5348> arg2) {
         super(arg1, arg2);
         this.a = System.identityHashCode(arg1);
      }

      @Override
      public int hashCode() {
         return this.a;
      }

      @Override
      public boolean equals(Object arg1) {
         return this == arg1
            || arg1 instanceof DisplayAliasManager.Type_t displayaliasmanager$type_t && this.get() != null && this.get() == displayaliasmanager$type_t.get();
      }
   }

   private record Type_u(int start, int end, class_2583 style, String text) {
   }

   private record Type_x(int start, int end, String name) {
   }
}
