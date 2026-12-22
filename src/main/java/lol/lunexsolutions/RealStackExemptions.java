package lol.lunexsolutions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1661;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_310;

public final class RealStackExemptions {
   private static Map<Integer, ItemProvenanceQuantity.Type_h> N = new HashMap<>();
   private static String t;
   private static long M;
   private static Path f;
   private static final Map<String, RealStackExemptions.Type_z> E = new HashMap<>();
   private static Map<Integer, class_1799> s = Map.of();
   private static Object U;
   private static boolean y;

   public static void TextStyleHelper(class_1799 arg0, int arg1) {
      String s = Sha256Digest.DAsString(arg0);
      RealStackExemptions.Type_z realstackexemptions$type_z = PetAnimationController.get(s);
      PetAnimationController.put(
         s,
         new RealStackExemptions.Type_z(
            Math.max(0, arg1) + (realstackexemptions$type_z == null ? 0 : realstackexemptions$type_z.count()), System.currentTimeMillis() + 10000L
         )
      );
   }

   public static void yAsVoid() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310.method_18854() && !FakeSpawnerTransaction.aAsBoolean()) {
         if (class_310.field_1724 != null && class_310.field_1687 != null) {
            String s = class_310.method_1558() == null ? "local" : class_310.method_1558().field_3761;
            int i = !s.equals(t) ? 1 : 0;
            if (i != 0) {
               t = s;
               M = 0L;
               Aura.clear();
               f = FabricLoader.getInstance().getConfigDir().resolve("lunexsolutions/fake-spawner-real-stacks-v2-" + Sha256Digest.EAsString(t) + ".txt");

               try {
                  if (Files.exists(f)) {
                     for (String s1 : Files.readAllLines(f)) {
                        String[] astring = s1.split("\t");
                        if (astring.length == 4) {
                           Aura.put(
                              Integer.parseInt(astring[0]),
                              new ItemProvenanceQuantity.Type_h(astring[1], Integer.parseInt(astring[2]), Integer.parseInt(astring[3]))
                           );
                        }
                     }
                  }
               } catch (NumberFormatException | IOException ioexception) {
                  ClientLog.oAsVoid("FakeSpawner", "Could not load auction stack exemptions", ioexception);
               }
            }

            long i1 = System.currentTimeMillis();
            boolean flag = AuctionMenuText.BAsBoolean();
            if (flag) {
               M = i1 + 10000L;
            } else if (class_310.field_1724.field_7512 != class_310.field_1724.field_7498) {
               M = 0L;
            }

            HashMap<Integer, class_1799> hashmap = new HashMap<>();
            class_1661 class_1661 = class_310.field_1724.method_31548();

            for (int j = 0; j < class_1661.method_5439(); j++) {
               WAsVoid(hashmap, j, class_1661.method_5438(j));
            }

            WAsVoid(hashmap, -1, class_310.field_1724.field_7512.method_34255());
            if (!flag) {
               for (class_1735 class_1735 : class_310.field_1724.field_7512.field_7761) {
                  if (class_1735.field_7871 != class_1661) {
                     WAsVoid(hashmap, 1000 + class_1735.field_7874, class_1735.method_7677());
                  }
               }
            }

            PetAnimationController.values().removeIf(var2x -> var2x.until() < i1);
            int j1 = i == 0
                  && U == class_310.field_1724.field_7512
                  && y == flag
                  && hashmap.size() == RealStackExemptions.s.size()
                  && hashmap.entrySet()
                     .stream()
                     .allMatch(var0x -> class_1799.method_7973(var0x.getValue(), RealStackExemptions.s.getOrDefault(var0x.getKey(), class_1799.field_8037)))
               ? 1
               : 0;
            if (j1 == 0) {
               RealStackExemptions.s = new HashMap<>();
               hashmap.forEach((var0x, var1x) -> RealStackExemptions.s.put(var0x, var1x.method_7972()));
               U = class_310.field_1724.field_7512;
               y = flag;
               HashMap<Integer, ItemProvenanceQuantity.Type_h> hashmap1 = new HashMap<>();
               hashmap.forEach((var1x, var2x) -> {
                  String s2 = Sha256Digest.DAsString(var2x);
                  ItemProvenanceQuantity.Type_h itemprovenancequantity$type_h2 = Aura.get(var1x);
                  int l1 = Sha256Digest.RAsBoolean(var2x) ? var2x.method_7947() : 0;
                  if (l1 > 0 && itemprovenancequantity$type_h2 != null && itemprovenancequantity$type_h2.item().equals(s2)) {
                     l1 = Math.min(l1, itemprovenancequantity$type_h2.purchased());
                  }

                  hashmap1.put(var1x, new ItemProvenanceQuantity.Type_h(s2, var2x.method_7947(), l1));
               });
               if (i != 0) {
                  Aura.entrySet()
                     .removeIf(
                        var1x -> !hashmap1.containsKey(var1x.getKey())
                           || !hashmap1.get(var1x.getKey()).item().equals(var1x.getValue().item())
                           || hashmap1.get(var1x.getKey()).count() != var1x.getValue().count()
                     );
               }

               Map<Integer, ItemProvenanceQuantity.Type_h> map = ItemProvenanceQuantity.CAsMap(N, hashmap1, i == 0 && i1 < M);
               PetAnimationController.values().removeIf(var2x -> var2x.until() < i1);

               for (Entry<Integer, ItemProvenanceQuantity.Type_h> entry : new TreeMap<>(map).entrySet()) {
                  ItemProvenanceQuantity.Type_h itemprovenancequantity$type_h = entry.getValue();
                  RealStackExemptions.Type_z realstackexemptions$type_z = PetAnimationController.get(itemprovenancequantity$type_h.item());
                  if (realstackexemptions$type_z != null) {
                     ItemProvenanceQuantity.Type_h itemprovenancequantity$type_h1 = Aura.get(entry.getKey());
                     int k = itemprovenancequantity$type_h.count()
                        - (
                           itemprovenancequantity$type_h1 != null && itemprovenancequantity$type_h1.item().equals(itemprovenancequantity$type_h.item())
                              ? itemprovenancequantity$type_h1.count()
                              : 0
                        );
                     int l = Math.min(
                        Math.max(0, k),
                        Math.min(realstackexemptions$type_z.count(), itemprovenancequantity$type_h.count() - itemprovenancequantity$type_h.purchased())
                     );
                     if (l > 0) {
                        map.put(
                           (Integer)entry.getKey(),
                           new ItemProvenanceQuantity.Type_h(
                              itemprovenancequantity$type_h.item(), itemprovenancequantity$type_h.count(), itemprovenancequantity$type_h.purchased() + l
                           )
                        );
                        if (l == realstackexemptions$type_z.count()) {
                           PetAnimationController.remove(itemprovenancequantity$type_h.item());
                        } else {
                           PetAnimationController.put(
                              itemprovenancequantity$type_h.item(),
                              new RealStackExemptions.Type_z(realstackexemptions$type_z.count() - l, realstackexemptions$type_z.until())
                           );
                        }
                     }
                  }
               }

               hashmap.forEach(
                  (var1x, var2x) -> Sha256Digest.RAsVoid(var2x, ((ItemProvenanceQuantity.Type_h)map.get(var1x)).purchased() == var2x.method_7947())
               );
               int k1 = !map.equals(N) ? 1 : 0;
               N = map;
               boolean flag1 = dAsBoolean(class_310);
               if (k1 != 0 || flag1) {
                  IAsVoid();
               }
            }
         } else {
            t = null;
            Aura.clear();
            PetAnimationController.clear();
            M = 0L;
            s = Map.of();
            U = null;
         }
      }
   }

   private static void IAsVoid() {
      try {
         Files.createDirectories(f.getParent());
         List list = Aura.entrySet()
            .stream()
            .filter(var0x -> var0x.getKey() < 1000 && var0x.getValue().purchased() > 0)
            .map(var0x -> var0x.getKey() + "\t" + var0x.getValue().item() + "\t" + var0x.getValue().count() + "\t" + var0x.getValue().purchased())
            .sorted()
            .toList();
         FakeSpawnerStateStore.VAsVoid(f, String.join("\n", list));
      } catch (IOException ioexception) {
         ClientLog.oAsVoid("FakeSpawner", "Could not save auction stack exemptions", ioexception);
      }
   }

   private static boolean dAsBoolean(class_310 arg0) {
      if (arg0.field_1761 != null && arg0.field_1724.field_7512 == arg0.field_1724.field_7498 && arg0.field_1724.field_7498.method_34255().method_7960()) {
         for (Entry entry : new TreeMap<>(N).entrySet()) {
            int i = (Integer)entry.getKey();
            ItemProvenanceQuantity.Type_h itemprovenancequantity$type_h = (ItemProvenanceQuantity.Type_h)entry.getValue();
            if (i >= 0
               && i < 36
               && itemprovenancequantity$type_h.purchased() > 0
               && itemprovenancequantity$type_h.purchased() < itemprovenancequantity$type_h.count()) {
               int j = -1;

               for (int k = 0; k < 36; k++) {
                  if (arg0.field_1724.method_31548().method_5438(k).method_7960()) {
                     j = k;
                     break;
                  }
               }

               if (j < 0) {
                  return false;
               }

               if (i < 9) {
                  int l = i + 36;
               }

               if (j < 9) {
                  int i1 = j + 36;
               }

               if (!FakeSpawnerController.ZAsMa().vAsBoolean(i)) {
                  int j1 = j;
                  return FakeSpawnerTransaction.nAsBoolean(
                     "separate purchased backing",
                     FakeSpawnerTransaction.VAsList(i, j1, itemprovenancequantity$type_h.purchased(), itemprovenancequantity$type_h.count()),
                     () -> {
                        Sha256Digest.RAsVoid(arg0.field_1724.method_31548().method_5438(j1), true);
                        Aura.put(
                           i,
                           new ItemProvenanceQuantity.Type_h(
                              itemprovenancequantity$type_h.item(), itemprovenancequantity$type_h.count() - itemprovenancequantity$type_h.purchased(), 0
                           )
                        );
                        Aura.put(
                           j1,
                           new ItemProvenanceQuantity.Type_h(
                              itemprovenancequantity$type_h.item(), itemprovenancequantity$type_h.purchased(), itemprovenancequantity$type_h.purchased()
                           )
                        );
                        s = Map.of();
                        IAsVoid();
                     },
                     () -> {
                        s = Map.of();
                        M = 0L;
                     }
                  );
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static void WAsVoid(Map<Integer, class_1799> arg0, int arg1, class_1799 arg2) {
      if (!arg2.method_7960()) {
         String s = arg2.method_7909().method_40131().method_40237().method_29177().toString();
         if (FakeSpawnerController.ZAsMa().LAsNa(arg2.method_7909()) != null) {
            arg0.put(arg1, arg2);
         }
      }
   }

   private record Type_z(int count, long until) {
   }
}
