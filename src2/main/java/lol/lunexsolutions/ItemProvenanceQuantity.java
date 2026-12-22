package lol.lunexsolutions;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;

public final class ItemProvenanceQuantity {
   public static Map<Integer, ItemProvenanceQuantity.Type_h> CAsMap(
      Map<Integer, ItemProvenanceQuantity.Type_h> arg0, Map<Integer, ItemProvenanceQuantity.Type_h> arg1, boolean arg2
   ) {
      HashMap<String, Integer> hashmap = new HashMap<>();
      HashMap<String, Integer> hashmap1 = new HashMap<>();
      HashMap<String, Integer> hashmap2 = new HashMap<>();
      arg0.values().forEach(var2x -> {
         hashmap.merge(var2x.item, var2x.purchased, Integer::sum);
         hashmap1.merge(var2x.item, var2x.count, Integer::sum);
      });
      arg1.values().forEach(var1x -> hashmap2.merge(var1x.item, var1x.count, Integer::sum));
      arg1.values().forEach(var1x -> hashmap.merge(var1x.item, var1x.purchased, Math::max));
      if (arg2) {
         hashmap2.forEach((var2x, var3xx) -> hashmap.merge(var2x, Math.max(0, var3xx - hashmap1.getOrDefault(var2x, 0)), Integer::sum));
      }

      HashMap<Integer, ItemProvenanceQuantity.Type_h> hashmap3 = new HashMap<>();

      for (Entry entry : new TreeMap<>(arg1).entrySet()) {
         ItemProvenanceQuantity.Type_h itemprovenancequantity$type_h = (ItemProvenanceQuantity.Type_h)entry.getValue();
         ItemProvenanceQuantity.Type_h itemprovenancequantity$type_h1 = arg0.get(entry.getKey());
         int i = Math.max(
            itemprovenancequantity$type_h.purchased,
            itemprovenancequantity$type_h1 != null && itemprovenancequantity$type_h1.item.equals(itemprovenancequantity$type_h.item)
               ? Math.min(itemprovenancequantity$type_h.count, itemprovenancequantity$type_h1.purchased)
               : 0
         );
         int j = Math.min(i, hashmap.getOrDefault(itemprovenancequantity$type_h.item, 0));
         hashmap3.put((Integer)entry.getKey(), new ItemProvenanceQuantity.Type_h(itemprovenancequantity$type_h.item, itemprovenancequantity$type_h.count, j));
         hashmap.merge(itemprovenancequantity$type_h.item, -j, Integer::sum);
      }

      for (Entry entry1 : new TreeMap<>(hashmap3).entrySet()) {
         ItemProvenanceQuantity.Type_h itemprovenancequantity$type_h2 = (ItemProvenanceQuantity.Type_h)entry1.getValue();
         ItemProvenanceQuantity.Type_h itemprovenancequantity$type_h3 = arg0.get(entry1.getKey());
         int k = itemprovenancequantity$type_h2.count
            - (
               itemprovenancequantity$type_h3 != null && itemprovenancequantity$type_h3.item.equals(itemprovenancequantity$type_h2.item)
                  ? itemprovenancequantity$type_h3.count
                  : 0
            );
         int l = Math.min(
            Math.max(0, k),
            Math.min(
               itemprovenancequantity$type_h2.count - itemprovenancequantity$type_h2.purchased, hashmap.getOrDefault(itemprovenancequantity$type_h2.item, 0)
            )
         );
         hashmap3.put(
            (Integer)entry1.getKey(),
            new ItemProvenanceQuantity.Type_h(
               itemprovenancequantity$type_h2.item, itemprovenancequantity$type_h2.count, itemprovenancequantity$type_h2.purchased + l
            )
         );
         hashmap.merge(itemprovenancequantity$type_h2.item, -l, Integer::sum);
      }

      return hashmap3;
   }

   public record Type_h(String item, int count, int purchased) {
      public Type_h(String item, int count, int purchased) {
         if (count >= 0 && purchased >= 0 && purchased <= count) {
            this.item = item;
            this.count = count;
            this.purchased = purchased;
         } else {
            throw new IllegalArgumentException("Invalid provenance quantity");
         }
      }
   }
}
