package lol.lunexsolutions;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_3944;
import net.minecraft.class_490;
import net.minecraft.class_7923;
import net.minecraft.class_9290;
import net.minecraft.class_9334;

public final class ShopPurchaseController {
   private static final Map<Integer, class_1799> h = new LinkedHashMap<>();
   private static final Map<class_1792, Integer> D = new LinkedHashMap<>();
   private static final Map<class_1792, Integer> a = new LinkedHashMap<>();
   private static Object W;
   private static Object T;
   private static class_2338 O;
   private static class_1703 E;
   private static boolean l;
   private static boolean u;
   private static boolean v;
   private static boolean V;
   private static boolean w;
   private static boolean z;
   private static int g;
   private static int y;
   private static int B;
   private static int K;
   private static int m;
   private static int s;
   private static int R = -1;
   private static int I;
   private static class_1792 X;
   private static boolean e;

   public static boolean UAsBoolean(int arg0) {
      return h.containsKey(arg0);
   }

   public static int kAsInt(class_1792 arg0) {
      int i = 0;

      for (class_1799 class_1799 : h.values()) {
         if (class_1799.method_31574(arg0)) {
            i += class_1799.method_7947();
         }
      }

      return i;
   }

   public static class_1799 tAsItemStack(int arg0, class_1799 arg1) {
      if (!arg1.method_7960()) {
         return arg1;
      } else {
         class_1799 class_1799 = h.get(arg0);
         if (class_1799 == null) {
            return arg1;
         } else {
            int i = ModuleArmorHud.getOrDefault(class_1799.method_7909(), 0);

            for (Entry entry : h.entrySet()) {
               if (((class_1799)entry.getValue()).method_31574(class_1799.method_7909())) {
                  if ((Integer)entry.getKey() == arg0) {
                     int j = class_1799.method_7947() - Math.min(i, class_1799.method_7947());
                     return j <= 0 ? arg1 : Sha256Digest.fAsItemStack(new class_1799(class_1799.method_7909(), j));
                  }

                  i = Math.max(0, i - ((class_1799)entry.getValue()).method_7947());
               }
            }

            return arg1;
         }
      }
   }

   public static int GAsInt(class_1792 arg0, int arg1) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (!l
         && arg1 > 0
         && SpawnerEntityCatalog.oAsBoolean(arg0)
         && class_310.field_1724 != null
         && class_310.field_1724.field_7512 == class_310.field_1724.field_7498
         && class_310.field_1724.field_7498.method_34255().method_7960()) {
         if (W != class_310.field_1724 || T != class_310.field_1687) {
            aAsVoid();
         }

         W = class_310.field_1724;
         T = class_310.field_1687;

         for (int i = 0; i < 36; i++) {
            int j = VisualInventory.rAsInt(i);
            if (j >= 0 && !FakeSpawnerController.ZAsMa().vAsBoolean(j) && class_310.field_1724.method_31548().method_5438(j).method_7960()) {
               class_1799 class_1799 = h.get(j);
               if (class_1799 == null || class_1799.method_31574(arg0) && class_1799.method_7947() < 64) {
                  int k = Math.min(arg1, 64 - (class_1799 == null ? 0 : class_1799.method_7947()));
                  h.put(j, new class_1799(arg0, k + (class_1799 == null ? 0 : class_1799.method_7947())));
                  VisualInventory.Obf_5819aee9(i, j);
                  return k;
               }
            }
         }

         return 0;
      } else {
         return 0;
      }
   }

   public static void gAsVoid() {
      wAsVoid((class_2338)null);
   }

   public static void wAsVoid(class_2338 arg0) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (!h.isEmpty() && !l && class_310.field_1724 != null) {
         if (class_310.field_1724.field_7512 == class_310.field_1724.field_7498 && class_310.field_1724.field_7498.method_34255().method_7960()) {
            PetParticleEmitter.clear();
            O = arg0 == null ? null : arg0.method_10062();

            for (class_1799 class_1799 : h.values()) {
               PetParticleEmitter.merge(class_1799.method_7909(), class_1799.method_7947(), Integer::sum);
            }

            PetParticleEmitter.replaceAll((var0x, var1x) -> lol.lunexsolutions.PetShadowBaker.mAsInt(var1x));
            u = true;
            l = true;
            B = g + 120;
            y = g + 100;
            class_310.field_1724.field_3944.method_45730("shop");
         } else {
            wAsVoid("Empty your cursor before withdrawing loot.");
         }
      }
   }

   public static boolean TAsBoolean(class_3944 arg0) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (!class_310.method_18854() || !u || class_310.field_1724 == null) {
         return false;
      } else if (class_310.field_1755 == null && class_310.field_1724 == W && class_310.field_1687 == T && g <= y) {
         class_1703 class_1703 = arg0.method_17593().method_17434(arg0.method_17592(), class_310.field_1724.method_31548());
         if (!(class_1703 instanceof class_1707)) {
            wAsVoid("Unsupported shop menu.");
            return false;
         } else {
            E = class_1703;
            class_310.field_1724.field_7512 = class_1703;
            u = false;
            y = g + 100;
            return true;
         }
      } else {
         wAsVoid("Shop purchase stopped: another screen opened or the request expired.");
         return false;
      }
   }

   public static void Obf_5819aee9() {
      if (class_310.method_1551().method_18854()) {
         K++;
         if (l && v && !z) {
            z = true;
            Al.UAsVoid(0L, () -> {
               z = false;
               if (l && v) {
                  rAsVoid(class_310.method_1551());
               }
            });
         }
      }
   }

   public static boolean DAsBoolean() {
      return class_310.method_1551().method_18854() && g < B;
   }

   public static boolean pAsBoolean(class_2561 arg0, boolean arg1) {
      if (!DAsBoolean()) {
         return false;
      } else {
         String s = arg0.getString().toLowerCase(Locale.ROOT);
         int i = !s.contains("not enough")
               && !s.contains("insufficient")
               && !s.contains("inventory full")
               && !s.contains("inventory is full")
               && !s.contains("cannot afford")
               && !s.contains("can't afford")
            ? 0
            : 1;
         int j = i == 0
               && !s.contains("bought")
               && !s.contains("purchas")
               && !s.contains("paid")
               && !s.contains("shop")
               && !s.contains("received")
               && !s.contains("successfully")
               && !s.contains("deducted")
            ? 0
            : 1;
         if (i != 0 && l) {
            wAsVoid("Shop purchase failed; remaining withdrawals cancelled.");
         }

         return arg1 || j != 0;
      }
   }

   public static void AAsVoid(class_310 arg0) {
      g++;
      rAsVoid(arg0);
   }

   private static void rAsVoid(class_310 arg0) {
      if (W == null || W == arg0.field_1724 && T == arg0.field_1687 && FakeSpawnerController.ZAsMa().XAsBoolean()) {
         if (!l) {
            if (!h.isEmpty() && !(arg0.field_1755 instanceof SpawnerLootScreen)) {
               aAsVoid();
            }
         } else if (arg0.field_1724 != null && arg0.field_1761 != null) {
            if (arg0.field_1755 instanceof class_490) {
               w = true;
               arg0.method_1507(null);
            }

            if (arg0.field_1755 != null || arg0.field_1724.method_29504()) {
               wAsVoid("Shop purchase cancelled.");
            } else if (g > y) {
               wAsVoid(e ? "Shop purchase stopped: cannot read the server price (details in latest.log)." : "Shop purchase timed out; no retry was sent.");
            } else if (!u) {
               if (V) {
                  JDoubleOps(arg0);
               } else if (E != null && arg0.field_1724.field_7512 == E) {
                  if (v) {
                     if (K <= m || OAsInt(X) < s + 64 || !PetAnimationController.method_34255().method_7960()) {
                        return;
                     }

                     PetParticleEmitter.computeIfPresent(X, (var0x, arg1) -> arg1 - 1);
                     ModuleArmorHud.merge(X, 64, Integer::sum);
                     B = g + 20;
                     v = false;
                     y = g + 100;
                  }

                  X = PetParticleEmitter.entrySet().stream().filter(var0x -> var0x.getValue() > 0).map(Entry::getKey).findFirst().orElse(null);
                  if (X == null) {
                     arg0.field_1724.method_7346();
                     E = null;
                     V = true;
                     y = g + 100;
                  } else {
                     for (class_1735 class_1735 : E.field_7761) {
                        if (class_1735.field_7871 != arg0.field_1724.method_31548() && class_1735.method_7677().method_31574(X)) {
                           class_9290 class_9290 = (class_9290)class_1735.method_7677().method_58694(class_9334.field_49632);
                           List list = class_9290 == null ? List.of() : class_9290.comp_2400().stream().map(class_2561::getString).toList();
                           PetShadowBaker.Type_i m$type_i = lol.lunexsolutions.PetShadowBaker.CAsM_Type_i(list);
                           if (m$type_i == lol.lunexsolutions.PetShadowBaker.Type_i.SAFE) {
                              if (PetAnimationController.method_34255().method_7960() && MAsInt(X) >= 64) {
                                 e = false;
                                 s = OAsInt(X);
                                 m = K;
                                 v = true;
                                 B = g + 120;
                                 y = g + 100;
                                 arg0.field_1761.method_2906(E.field_7763, class_1735.field_7874, 0, class_1713.field_7790, arg0.field_1724);
                                 return;
                              }

                              wAsVoid("Shop purchase stopped: inventory or cursor is full.");
                              return;
                           }

                           if (m$type_i == lol.lunexsolutions.PetShadowBaker.Type_i.UNREADABLE && !e) {
                              ClientLog.oAsVoid("FakeSpawner", "Waiting for shop price for {}. Server lore: {}", class_7923.field_41178.method_10221(X), list);
                           }

                           if (m$type_i != lol.lunexsolutions.PetShadowBaker.Type_i.UNREADABLE) {
                              ClientLog.oAsVoid(
                                 "FakeSpawner", "Purchase blocked for {}: {}. Server lore: {}", class_7923.field_41178.method_10221(X), m$type_i, list
                              );
                              wAsVoid("Shop purchase blocked: server listing is above $3M.");
                              return;
                           }

                           e = true;
                        }
                     }
                  }
               } else {
                  wAsVoid("Shop closed before purchases completed.");
               }
            }
         } else {
            aAsVoid();
         }
      } else {
         wAsVoid((String)null);
         B = 0;
      }
   }

   private static int OAsInt(class_1792 arg0) {
      class_1661 class_1661 = class_310.method_1551().field_1724.method_31548();
      int i = 0;

      for (int j = 0; j < 36; j++) {
         if (class_1661.method_5438(j).method_31574(arg0)) {
            i += class_1661.method_5438(j).method_7947();
         }
      }

      return i;
   }

   private static int MAsInt(class_1792 arg0) {
      class_1661 class_1661 = class_310.method_1551().field_1724.method_31548();
      int i = 0;

      for (int j = 0; j < 36; j++) {
         if (!FakeSpawnerController.ZAsMa().vAsBoolean(j)) {
            class_1799 class_1799 = class_1661.method_5438(j);
            if (class_1799.method_7960()) {
               i += 64;
            } else if (class_1799.method_31574(arg0)) {
               i += Math.max(0, class_1799.method_7914() - class_1799.method_7947());
            }
         }
      }

      return i;
   }

   private static int rAsInt(int arg0) {
      return arg0 < 9 ? arg0 + 36 : arg0;
   }

   private static void JDoubleOps(class_310 arg0) {
      if (arg0.field_1724.field_7512 != arg0.field_1724.field_7498) {
         wAsVoid("Inventory changed; purchased loot kept.");
      } else if (!FakeSpawnerTransaction.aAsBoolean()) {
         if (R >= 0) {
            if (arg0.field_1724.method_31548().method_5438(R).method_7947() < I || !arg0.field_1724.field_7498.method_34255().method_7960()) {
               return;
            }

            R = -1;
         }

         if (arg0.field_1724.field_7498.method_34255().method_7960()) {
            for (Entry entry : h.entrySet()) {
               int i = (Integer)entry.getKey();
               class_1799 class_1799 = (class_1799)entry.getValue();
               class_1799 class_1799x = arg0.field_1724.method_31548().method_5438(i);
               if (class_1799x.method_7960() || class_1799x.method_31574(class_1799.method_7909())) {
                  int j = class_1799.method_7947() - class_1799x.method_7947();
                  if (j > 0) {
                     for (int k = 0; k < 36; k++) {
                        if (k != i) {
                           class_1799 class_1799xx = arg0.field_1724.method_31548().method_5438(k);
                           if (class_1799xx.method_31574(class_1799.method_7909())) {
                              int l = h.containsKey(k) && h.get(k).method_31574(class_1799xx.method_7909()) ? h.get(k).method_7947() : 0;
                              int i1 = Math.min(j, class_1799xx.method_7947() - l);
                              if (i1 > 0) {
                                 R = i;
                                 I = class_1799x.method_7947() + i1;
                                 m = K;
                                 y = g + 100;
                                 int j1 = class_1799xx.method_7947();
                                 FakeSpawnerTransaction.nAsBoolean(
                                    "arrange purchased loot",
                                    FakeSpawnerTransaction.VAsList(k, i, i1, j1),
                                    VisualInventory::vAsVoid,
                                    () -> wAsVoid("Inventory corrected; purchased loot kept in its real slots.")
                                 );
                                 return;
                              }
                           }
                        }
                     }
                  }
               }
            }

            wAsVoid((String)null);
         }
      }
   }

   private static void wAsVoid(String arg0) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      int i = w && class_310.field_1724 == W ? 1 : 0;
      if (O != null && class_310.field_1724 == W && class_310.field_1687 == T) {
         LinkedHashMap<class_1792, Integer> linkedhashmap = new LinkedHashMap<>();

         for (class_1799 class_1799 : h.values()) {
            linkedhashmap.merge(class_1799.method_7909(), class_1799.method_7947(), Integer::sum);
         }

         linkedhashmap.forEach((var0x, var1x) -> FakeSpawnerController.ZAsMa().oAsVoid(O, var0x, Math.min(var1x, ModuleArmorHud.getOrDefault(var0x, 0))));
      }

      if (class_310.field_1724 == W && E != null && class_310.field_1724.field_7512 == E) {
         class_310.field_1724.method_7346();
      }

      aAsVoid();
      B = g + 20;
      if (arg0 != null && class_310.field_1724 != null) {
         ChatMessages.RAsVoid(class_2561.method_43470(arg0), false);
      }

      if (i != 0 && class_310.field_1724 != null) {
         class_310.method_1507(new class_490(class_310.field_1724));
      }
   }

   public static void WAsVoid() {
      wAsVoid((String)null);
      B = 0;
   }

   private static void aAsVoid() {
      h.clear();
      PetParticleEmitter.clear();
      ModuleArmorHud.clear();
      E = null;
      O = null;
      T = null;
      W = null;
      z = false;
      w = false;
      e = false;
      V = false;
      v = false;
      u = false;
      l = false;
      R = -1;
      VisualInventory.vAsVoid();
   }
}
