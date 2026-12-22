package lol.lunexsolutions;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_310;

public final class FakeSpawnerTransaction {
   private static class_1703 p;
   private static Object r;
   private static Object Z;
   private static List<FakeSpawnerTransaction.Type_z> y = List.of();
   private static List<class_1799> k = List.of();
   private static class_1799 X = class_1799.field_8037;
   private static class_1799 l = class_1799.field_8037;
   private static Runnable x;
   private static Runnable E;
   private static String e;
   private static int C;
   private static int G;
   private static boolean n;

   private FakeSpawnerTransaction() {
   }

   public static boolean aAsBoolean() {
      return p != null;
   }

   public static boolean SAsBoolean() {
      return n;
   }

   public static void QAsVoid(Runnable arg0) {
      if (!aAsBoolean() || n) {
         boolean flag = n;
         n = true;

         try {
            arg0.run();
         } finally {
            n = flag;
         }
      }
   }

   public static int xAsInt(int arg0) {
      return arg0 == 40 ? 45 : (arg0 < 9 ? arg0 + 36 : arg0);
   }

   public static List<FakeSpawnerTransaction.Type_z> VAsList(int arg0, int arg1, int arg2, int arg3) {
      if (arg0 != arg1 && arg2 > 0 && arg2 <= arg3 && arg3 <= 64) {
         ArrayList arraylist = new ArrayList();
         arraylist.add(new FakeSpawnerTransaction.Type_z(xAsInt(arg0), 0, class_1713.field_7790));
         if (arg2 == arg3) {
            arraylist.add(new FakeSpawnerTransaction.Type_z(xAsInt(arg1), 0, class_1713.field_7790));
         } else {
            for (int i = 0; i < arg2; i++) {
               arraylist.add(new FakeSpawnerTransaction.Type_z(xAsInt(arg1), 1, class_1713.field_7790));
            }

            arraylist.add(new FakeSpawnerTransaction.Type_z(xAsInt(arg0), 0, class_1713.field_7790));
         }

         return arraylist;
      } else {
         throw new IllegalArgumentException("Invalid backing transfer");
      }
   }

   public static boolean nAsBoolean(String arg0, List<FakeSpawnerTransaction.Type_z> arg1, Runnable arg2, Runnable arg3) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      return class_310.field_1724 != null && RAsBoolean(class_310.field_1724.field_7498, arg0, arg1, arg2, arg3);
   }

   public static boolean RAsBoolean(class_1703 arg0, String arg1, List<FakeSpawnerTransaction.Type_z> arg2, Runnable arg3, Runnable arg4) {
      return QAsBoolean(arg0, arg1, arg2, class_1799.field_8037, arg3, arg4);
   }

   public static boolean QAsBoolean(class_1703 arg0, String arg1, List<FakeSpawnerTransaction.Type_z> arg2, class_1799 arg3, Runnable arg4, Runnable arg5) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (!aAsBoolean()
         && !arg2.isEmpty()
         && arg2.size() <= 132
         && class_310.field_1724 != null
         && class_310.field_1761 != null
         && class_310.field_1724.field_7512 == arg0
         && arg0.method_34255().method_7960()) {
         p = arg0;
         r = class_310.field_1724;
         Z = class_310.field_1687;
         y = List.copyOf(arg2);
         G = 0;
         C = 0;
         x = arg4;
         E = arg5;
         e = arg1;
         l = arg3.method_7972();
         VAsVoid();
         ClientLog.XVoidOps("FakeSpawner", "Transaction started: {} clicks={} container={}", arg1, arg2.size(), p.field_7763);
         return true;
      } else {
         return false;
      }
   }

   private static void VAsVoid() {
      k = p.field_7761.stream().map(arg0 -> arg0.method_7677().method_7972()).toList();
      X = p.method_34255().method_7972();
   }

   static boolean mAsBoolean(class_1703 arg0, List<class_1799> arg1, class_1799 arg2) {
      if (arg0.field_7761.size() == arg1.size() && class_1799.method_7973(arg0.method_34255(), arg2)) {
         for (int i = 0; i < arg1.size(); i++) {
            if (!class_1799.method_7973(arg0.method_7611(i).method_7677(), arg1.get(i))) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static void cAsVoid() {
      if (aAsBoolean() && !mAsBoolean(p, k, X)) {
         uAsVoid("server inventory correction");
      }

      VisualInventory.vAsVoid();
   }

   public static void LAsVoid() {
      if (aAsBoolean()) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         if (class_310.field_1724 == r
            && class_310.field_1687 == Z
            && class_310.field_1724.field_7512 == p
            && class_310.field_1724.method_5805()
            && FakeSpawnerController.ZAsMa().XAsBoolean()) {
            if (++G <= 200 && mAsBoolean(p, k, X)) {
               if (C == y.size()) {
                  if (!class_1799.method_7973(p.method_34255(), l)) {
                     uAsVoid("unexpected cursor AtEStateHelper completion");
                  } else {
                     Runnable runnable = x;
                     ClientLog.XVoidOps("FakeSpawner", "Transaction predicted complete: {} clicks={}", e, C);
                     jAsVoid();
                     if (runnable != null) {
                        runnable.run();
                     }

                     VisualInventory.vAsVoid();
                  }
               } else {
                  for (int i = 0; i < 4 && C < y.size(); i++) {
                     FakeSpawnerTransaction.Type_z fakespawnertransaction$type_z = y.get(C++);
                     n = true;

                     try {
                        class_310.field_1761
                           .method_2906(
                              p.field_7763,
                              fakespawnertransaction$type_z.slot,
                              fakespawnertransaction$type_z.button,
                              fakespawnertransaction$type_z.type,
                              class_310.field_1724
                           );
                     } finally {
                        n = false;
                     }

                     VAsVoid();
                     VisualInventory.vAsVoid();
                  }
               }
            } else {
               uAsVoid(G > 200 ? "timeout" : "inventory changed");
            }
         } else {
            uAsVoid("owner or container changed");
         }
      }
   }

   public static void uAsVoid(String arg0) {
      if (aAsBoolean()) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         Runnable runnable = E;
         int i = class_310.field_1724 == r && class_310.field_1687 == Z && class_310.field_1724.field_7512 == p ? 1 : 0;
         ClientLog.XVoidOps("FakeSpawner", "Transaction cancelled: {} step={}/{} reason={}; native cursor recovery={}", e, C, y.size(), arg0, i != 0);
         jAsVoid();
         if (i != 0) {
            class_310.field_1724.method_7346();
         }

         if (runnable != null) {
            runnable.run();
         }

         VisualInventory.vAsVoid();
      }
   }

   private static void jAsVoid() {
      p = null;
      Z = null;
      r = null;
      y = List.of();
      k = List.of();
      X = l = class_1799.field_8037;
      E = null;
      x = null;
      e = null;
      G = 0;
      C = 0;
   }

   public record Type_z(int slot, int button, class_1713 type) {
   }
}
