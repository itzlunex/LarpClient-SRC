package lol.lunexsolutions;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_1263;
import net.minecraft.class_1277;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1723;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_481.class_483;
import net.minecraft.class_481.class_484;

public final class VisualInventory {
   private static InventorySlotSnapshot X = new InventorySlotSnapshot();
   private static Object z;
   private static int[] B;
   private static int P;
   private static int t = -1;
   private static boolean F;
   private static class_1703 c;
   private static class_1703 G;
   private static final Map<class_1735, VisualInventory.Type_m> V = new IdentityHashMap<>();
   private static final Map<class_1735, class_484> x = new IdentityHashMap<>();
   private static final class_1277 E = new class_1277(1);
   private static boolean p = true;
   private static Object A;
   private static long h;
   private static int b = -1;

   public static boolean DAsBoolean() {
      return FakeSpawnerTransaction.aAsBoolean();
   }

   public static void vAsVoid() {
      p = true;
   }

   public static long jAsLong() {
      return h;
   }

   public static void XVoidOps() {
      A = null;
      z = null;
      B = null;
      G = null;
      c = null;
      FontPreset.clear();
      x.clear();
      b = -1;
      t = -1;
      F = false;
      X = new InventorySlotSnapshot();
      p = true;
   }

   public static boolean jAsBoolean() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      return class_310.field_1724 != null && FakeSpawnerController.ZAsMa().XAsBoolean();
   }

   public static void GenericVoidOps() {
      p = true;
      wAsVoid();
   }

   private static void wAsVoid() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (!jAsBoolean()) {
         z = null;
         B = null;
      } else {
         if (class_310.field_1724.field_7512.method_34255().method_7960()) {
            b = -1;
         }

         if (z != class_310.field_1724) {
            z = class_310.field_1724;
            X = new InventorySlotSnapshot();
            B = null;
            t = class_310.field_1724.method_31548().method_67532();
            P = t;
            F = false;
            p = true;
            ClientLog.XVoidOps("FakeSpawner", "Visual inventory initialized; ordinary slot positions retained");
         }

         if (A != class_310.field_1724.field_7512) {
            A = class_310.field_1724.field_7512;
            p = true;
         }

         if ((p || B == null) && (B == null || !DAsBoolean())) {
            long i = 0L;
            long j = 0L;

            for (int k = 0; k < 36; k++) {
               if (!class_310.field_1724.method_31548().method_5438(k).method_7960()
                  || ShopPurchaseController.UAsBoolean(k)
                  || FakeSpawnerController.ZAsMa().qAsBoolean(k)) {
                  i |= 1L << k;
               }

               if (FakeSpawnerController.ZAsMa().vAsBoolean(k)
                  && FakeSpawnerController.ZAsMa().hAsInt(k, class_310.field_1724.method_31548().method_5438(k)) == 0) {
                  j |= 1L << k;
               }
            }

            p = false;
            int[] aint = X.zAsIntArray(i, j);
            if (aint != B) {
               B = aint;
               h++;
               ClientLog.XVoidOps("FakeSpawner", "Mapping snapshot {} occupancy={} reserved={}", h, Long.toHexString(i), Long.toHexString(j));
            }
         }
      }
   }

   public static int rAsInt(int arg0) {
      wAsVoid();
      return B != null && arg0 >= 0 && arg0 < 36 ? B[arg0] : arg0;
   }

   public static class_1799 QAsItemStack(int arg0) {
      int i = rAsInt(arg0);
      return i < 0 ? class_1799.field_8037 : pAsItemStack(i, class_310.method_1551().field_1724.method_31548().method_5438(i));
   }

   public static class_1799 pAsItemStack(int arg0, class_1799 arg1) {
      return FakeSpawnerController.ZAsMa().vAsBoolean(arg0)
         ? FakeSpawnerController.ZAsMa().sAsItemStack(arg0, arg1)
         : FakeSpawnerController.ZAsMa().MAsItemStack(arg0, ShopPurchaseController.tAsItemStack(arg0, arg1));
   }

   public static int nAsInt(int arg0) {
      wAsVoid();
      if (!jAsBoolean()) {
         return arg0;
      } else {
         if (arg0 != t) {
            P = arg0;
            F = false;
         }

         t = arg0;
         if (F && B != null && P >= 0 && P < 9 && B[P] < 0) {
            return P;
         } else {
            F = false;
            if (B != null) {
               for (int i = 0; i < 9; i++) {
                  if (B[i] == arg0) {
                     P = i;
                     break;
                  }
               }
            }

            return P;
         }
      }
   }

   public static int JAsInt() {
      wAsVoid();

      for (int i = 0; i < 36; i++) {
         int j = B == null ? i : B[i];
         if (j < 0
            || class_310.method_1551().field_1724.method_31548().method_5438(j).method_7960()
               && !FakeSpawnerController.ZAsMa().qAsBoolean(j)
               && !ShopPurchaseController.UAsBoolean(j)) {
            return i;
         }
      }

      return -1;
   }

   public static void AAsVoid(int arg0, class_1799 arg1, int arg2) {
      if (arg2 >= 0) {
         X.RenderKStage(arg2, arg0);
      }

      GenericVoidOps();
   }

   public static void oAsVoid(int arg0, class_1799 arg1) {
      AAsVoid(arg0, arg1, JAsInt());
   }

   public static class_1735 eAsSlot(class_1703 arg0, class_1735 arg1) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (arg0 instanceof class_483) {
         if (jAsBoolean() && arg1 instanceof class_484 class_484 && !(class_484.field_2898 instanceof VisualInventory.Type_m)) {
            dAsVoid(arg0);
            return qAsSlot(arg1, eAsSlot(class_310.field_1724.field_7498, class_484.field_2898));
         } else {
            return arg1;
         }
      } else if (jAsBoolean()
         && !(arg1 instanceof VisualInventory.Type_m)
         && arg1.field_7871 == class_310.field_1724.method_31548()
         && arg1.method_34266() >= 0
         && arg1.method_34266() < 36) {
         int i = rAsInt(arg1.method_34266());
         class_1735 class_1735 = null;
         if (i >= 0) {
            for (class_1735 class_1735x : arg0.field_7761) {
               if (class_1735x.field_7871 == arg1.field_7871 && class_1735x.method_34266() == i) {
                  class_1735 = class_1735x;
                  break;
               }
            }
         }

         if (c != arg0) {
            FontPreset.clear();
            x.clear();
            c = arg0;
         }

         VisualInventory.Type_m visualinventory$type_m = FontPreset.get(arg1);
         if (visualinventory$type_m == null || visualinventory$type_m.l != class_1735) {
            visualinventory$type_m = new VisualInventory.Type_m(arg1, class_1735);
            FontPreset.put(arg1, visualinventory$type_m);
         }

         return visualinventory$type_m;
      } else {
         return arg1;
      }
   }

   private static class_1735 qAsSlot(class_1735 arg0, class_1735 arg1) {
      class_484 class_484 = x.get(arg0);
      if (class_484 == null || class_484.field_2898 != arg1) {
         class_484 = new class_484(arg1, arg0.method_34266(), arg0.field_7873, arg0.field_7872);
         class_484.field_7874 = arg0.field_7874;
         x.put(arg0, class_484);
      }

      return class_484;
   }

   private static void dAsVoid(class_1703 arg0) {
      if (G != arg0) {
         x.clear();
         G = arg0;
      }
   }

   public static class_1735 UAsSlot(class_1735 arg0) {
      return arg0 instanceof class_484 class_484 ? class_484.field_2898 : arg0;
   }

   public static class_1735 tAsSlot(class_1703 arg0, class_1735 arg1, Set<class_1735> arg2) {
      if (jAsBoolean() && arg0 instanceof class_483 && arg1 instanceof class_484 class_484) {
         dAsVoid(arg0);
         class_1723 class_1723 = class_310.method_1551().field_1724.field_7498;
         HashSet hashset = new HashSet();

         for (class_1735 class_1735 : arg2) {
            hashset.add(UAsSlot(class_1735));
         }

         class_1735 class_1735 = tAsSlot(class_1723, class_484.field_2898, hashset);
         if (!arg2.isEmpty()) {
            arg2.clear();

            for (Object _o : hashset) {
               class_1735 class_1735x = (class_1735)_o;
               for (class_1735 class_1735xx : arg0.field_7761) {
                  class_1735 class_1735xxx = eAsSlot(arg0, class_1735xx);
                  if (UAsSlot(class_1735xxx) == class_1735x) {
                     arg2.add(class_1735xxx);
                     break;
                  }
               }
            }
         }

         return qAsSlot(arg1, class_1735);
      } else {
         class_1735 class_1735 = eAsSlot(arg0, arg1);
         if (class_1735 instanceof VisualInventory.Type_m visualinventory$type_m
            && visualinventory$type_m.l == null
            && !DAsBoolean()
            && arg0.field_7763 >= 0
            && !arg0.method_34255().method_7960()
            && !Sha256Digest.oAsBoolean(arg0.method_34255())) {
            class_1661 class_1661 = class_310.method_1551().field_1724.method_31548();

            for (int i = 0; i < 2; i++) {
               for (class_1735 class_1735x : arg0.field_7761) {
                  int j = class_1735x.method_34266();
                  if (class_1735x.field_7871 == class_1661
                     && j >= 0
                     && j < 36
                     && !class_1735x.method_7681()
                     && (i != 0 || j != b)
                     && (i != 1 || j == b)
                     && !qAsBoolean(j, class_1735x.method_7677())
                     && class_1735x.method_7680(arg0.method_34255())
                     && class_1735x.method_7682()
                     && class_1735x.method_7676(arg0.method_34255()) >= 1
                     && !arg2.stream().anyMatch(var2x -> var2x.field_7871 == class_1661 && var2x.method_34266() == j)) {
                     X.RenderKStage(visualinventory$type_m.D, j);
                     vAsVoid();
                     wAsVoid();
                     if (!arg2.isEmpty()) {
                        ArrayList arraylist = new ArrayList(arg2.size());

                        for (class_1735 class_1735xxx : arg2) {
                           class_1735 class_1735xxxx = class_1735xxx;
                           if (class_1735xxx.field_7871 == class_1661) {
                              for (class_1735 class_1735xxxxx : arg0.field_7761) {
                                 if (class_1735xxxxx.field_7871 == class_1661
                                    && class_1735xxxxx.method_34266() >= 0
                                    && class_1735xxxxx.method_34266() < 36
                                    && rAsInt(class_1735xxxxx.method_34266()) == class_1735xxx.method_34266()) {
                                    class_1735xxxx = eAsSlot(arg0, class_1735xxxxx);
                                    break;
                                 }
                              }
                           }

                           arraylist.add(class_1735xxxx);
                        }

                        arg2.clear();
                        arg2.addAll(arraylist);
                     }

                     ClientLog.XVoidOps("FakeSpawner", "Visual gap bound logical={} physical={} menu={}", visualinventory$type_m.D, j, arg0.field_7763);
                     return eAsSlot(arg0, arg1);
                  }
               }
            }

            return class_1735;
         } else {
            return class_1735;
         }
      }
   }

   public static class_1735 PAsSlot(class_1703 arg0, class_1735 arg1) {
      if (arg1 instanceof VisualInventory.Type_m visualinventory$type_m && visualinventory$type_m.l != null) {
         for (class_1735 class_1735 : arg0.field_7761) {
            if (class_1735.field_7871 == arg1.field_7871 && class_1735.method_34266() == arg1.method_34266()) {
               return new VisualInventory.Type_m(new class_1735(arg1.field_7871, visualinventory$type_m.D, arg1.field_7873, arg1.field_7872), class_1735);
            }
         }

         return arg1;
      } else {
         return arg1;
      }
   }

   public static void ZAsVoid(class_1735 arg0) {
      if (!DAsBoolean() && arg0 instanceof VisualInventory.Type_m visualinventory$type_m && visualinventory$type_m.l != null) {
         if (class_310.method_1551().field_1724.field_7512.method_34255().method_7960() && visualinventory$type_m.method_7681()) {
            b = visualinventory$type_m.l.method_34266();
         }

         X.RenderKStage(visualinventory$type_m.D, visualinventory$type_m.l.method_34266());
         vAsVoid();
      }
   }

   private static boolean qAsBoolean(int arg0, class_1799 arg1) {
      return arg0 < 0
         || FakeSpawnerController.ZAsMa().vAsBoolean(arg0)
         || ShopPurchaseController.UAsBoolean(arg0)
         || FakeSpawnerController.ZAsMa().qAsBoolean(arg0);
   }

   public static boolean YAsBoolean(class_1735 arg0) {
      return arg0 instanceof VisualInventory.Type_m visualinventory$type_m
         && (visualinventory$type_m.l == null || qAsBoolean(visualinventory$type_m.l.method_34266(), visualinventory$type_m.l.method_7677()));
   }

   public static void Obf_5819aee9(int arg0, int arg1) {
      X.RenderKStage(arg0, arg1);
      GenericVoidOps();
   }

   public static void PlayerActionHandler(class_1703 arg0, class_1735 arg1, int arg2) {
      if (!DAsBoolean()) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         if (arg1 != null && !YAsBoolean(arg1) && class_310.field_1761 != null && arg0.method_34255().method_7960()) {
            int i = rAsInt(arg2);
            class_1735 class_1735 = null;

            for (class_1735 class_1735x : arg0.field_7761) {
               if (class_1735x.field_7871 == class_310.field_1724.method_31548() && class_1735x.method_34266() == i) {
                  class_1735 = class_1735x;
                  break;
               }
            }

            if (class_1735 != null
               && class_1735.field_7874 != arg1.field_7874
               && !qAsBoolean(i, class_1735.method_7677())
               && arg1.method_7674(class_310.field_1724)
               && class_1735.method_7674(class_310.field_1724)
               && (
                  class_1735.method_7677().method_7960()
                     || arg1.method_7680(class_1735.method_7677()) && class_1735.method_7677().method_7947() <= arg1.method_7676(class_1735.method_7677())
               )
               && (arg1.method_7677().method_7960() || class_1735.method_7680(arg1.method_7677()))) {
               if (i < 9) {
                  if (!FakeSpawnerController.ZAsMa().XAsBoolean(arg0, List.of(new FakeSpawnerTransaction.Type_z(arg1.field_7874, i, class_1713.field_7791)))) {
                     class_310.field_1761.method_2906(arg0.field_7763, arg1.field_7874, i, class_1713.field_7791, class_310.field_1724);
                  }
               } else {
                  int j = 0;

                  while (arg1.field_7871 == class_310.field_1724.method_31548() && arg1.method_34266() == j) {
                     j++;
                  }

                  if (FakeSpawnerController.ZAsMa().vAsBoolean(j)) {
                     return;
                  }

                  List list = List.of(
                     new FakeSpawnerTransaction.Type_z(arg1.field_7874, j, class_1713.field_7791),
                     new FakeSpawnerTransaction.Type_z(class_1735.field_7874, j, class_1713.field_7791),
                     new FakeSpawnerTransaction.Type_z(arg1.field_7874, j, class_1713.field_7791)
                  );
                  if (!FakeSpawnerController.ZAsMa().XAsBoolean(arg0, list)) {
                     FakeSpawnerTransaction.RAsBoolean(arg0, "visual number-key swap", list, VisualInventory::vAsVoid, VisualInventory::vAsVoid);
                  }
               }

               X.RenderKStage(arg2, i);
               if (arg1 instanceof VisualInventory.Type_m) {
                  ZAsVoid(arg1);
               } else if (arg1.field_7871 == class_310.field_1724.method_31548()) {
                  X.RenderKStage(arg1.method_34266(), arg1.method_34266());
               }

               GenericVoidOps();
            }
         }
      }
   }

   public static void aAsVoid(int arg0) {
      if (!DAsBoolean()) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         if (!jAsBoolean()) {
            class_310.field_1724.method_31548().method_61496(arg0);
         } else {
            int i = rAsInt(arg0);
            if (i >= 0) {
               F = false;
               if (i < 9) {
                  class_310.field_1724.method_31548().method_61496(i);
                  t = i;
                  P = arg0;
               } else if (class_310.field_1761 != null
                  && class_310.field_1724.field_7512 == class_310.field_1724.field_7498
                  && class_310.field_1724.field_7498.method_34255().method_7960()) {
                  for (int j = 0; j < 9; j++) {
                     if (!FakeSpawnerController.ZAsMa().vAsBoolean(j)) {
                        FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
                        if (class_310.field_1724.method_31548().method_5438(i).method_31574(class_1802.field_8606)) {
                           fakespawnercontroller.nAsVoid(j);
                        }

                        if (class_310.field_1724.method_31548().method_5438(j).method_31574(class_1802.field_8606)) {
                           fakespawnercontroller.nAsVoid(i);
                        }

                        class_310.field_1761.method_2906(0, i, j, class_1713.field_7791, class_310.field_1724);
                        X.NAsVoid(i, j);
                        vAsVoid();
                        class_310.field_1724.method_31548().method_61496(j);
                        t = j;
                        P = arg0;
                        return;
                     }
                  }

                  if (FakeSpawnerController.ZAsMa().WAsBoolean(i, arg0)) {
                     X.NAsVoid(i, arg0);
                     X.RenderKStage(arg0, arg0);
                     class_310.field_1724.method_31548().method_61496(arg0);
                     t = arg0;
                     P = arg0;
                     GenericVoidOps();
                  }
               }
            } else {
               int l = 0;

               int i1;
               while (true) {
                  if (l >= 36) {
                     l = arg0;

                     for (int k = 0; k < 9; k++) {
                        if (FakeSpawnerController.ZAsMa().vAsBoolean(k)) {
                           l = k;
                           break;
                        }
                     }

                     class_310.field_1724.method_31548().method_61496(l);
                     t = l;
                     P = arg0;
                     F = true;
                     return;
                  }

                  if (!qAsBoolean(l, class_310.field_1724.method_31548().method_5438(l)) && class_310.field_1724.method_31548().method_5438(l).method_7960()) {
                     i1 = l;
                     if (l < 9) {
                        break;
                     }

                     i1 = arg0;
                     if (FakeSpawnerController.ZAsMa().WAsBoolean(l, arg0)) {
                        X.NAsVoid(l, arg0);
                        X.RenderKStage(arg0, arg0);
                        vAsVoid();
                        break;
                     }
                  }

                  l++;
               }

               class_310.field_1724.method_31548().method_61496(i1);
               t = i1;
               P = arg0;
               F = true;
            }
         }
      }
   }

   public static final class Type_m extends class_1735 {
      private final class_1735 l;
      private final int D;

      Type_m(class_1735 arg1, class_1735 arg2) {
         super((class_1263)(arg2 == null ? VisualInventory.E : arg2.field_7871), arg2 == null ? 0 : arg2.method_34266(), arg1.field_7873, arg1.field_7872);
         this.l = arg2;
         this.D = arg1.method_34266();
         this.field_7874 = arg2 == null ? -1 : arg2.field_7874;
      }

      public class_1799 method_7677() {
         return this.l == null ? class_1799.field_8037 : VisualInventory.pAsItemStack(this.l.method_34266(), this.l.method_7677());
      }

      public boolean method_7680(class_1799 arg1) {
         return this.l != null && !VisualInventory.YAsBoolean(this) && this.l.method_7680(arg1);
      }

      public boolean method_7674(class_1657 arg1) {
         return this.l != null
            && (!VisualInventory.YAsBoolean(this) || FakeSpawnerController.ZAsMa().hAsInt(this.l.method_34266(), this.l.method_7677()) > 0)
            && this.l.method_7674(arg1);
      }

      public int method_7675() {
         return this.l == null ? 0 : this.l.method_7675();
      }

      public int method_7676(class_1799 arg1) {
         return this.l == null ? 0 : this.l.method_7676(arg1);
      }

      public boolean method_7682() {
         return this.l != null && this.l.method_7682();
      }

      public class_2960 method_7679() {
         return this.l == null ? null : this.l.method_7679();
      }

      public boolean method_55059() {
         return this.l != null && this.l.method_55059();
      }
   }
}
