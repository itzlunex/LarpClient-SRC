package lol.lunexsolutions;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class SelectionSettings {
   public static final int v = 32;
   public static final String S = "Selection Version";
   public static final String a = "Selection Error";
   public static final String U = "Item Mode";
   public static final String Z = "Protect Hotbar";
   public static final String J = "Protect Named Items";
   public static final String i = "Protect Enchanted Items";
   public static final String f = "Protect Filled Containers";
   public static final List<String> F = List.of("Selected items", "All except excluded", "All inventory items");

   public static String CAsString(int arg0) {
      return "Selected Item " + (arg0 + 1);
   }

   public static String RAsString(int arg0) {
      return "Excluded Item " + (arg0 + 1);
   }

   public static boolean HAsBoolean(String arg0) {
      return arg0 != null && arg0.length() <= 128 && arg0.matches("[a-z0-9_.-]+:[a-z0-9/._-]+");
   }

   public static SelectionSettings.Type_r gAsP7_Type_r(Map<String, ?> arg0) {
      try {
         if (!"1".equals(arg0.get("Selection Version"))) {
            throw new IllegalArgumentException("Unsupported item selection version");
         } else {
            String s = xAsString(arg0.get("Selection Error"));
            String s1 = xAsString(arg0.get("Item Mode"));
            if (!F.contains(s1)) {
               throw new IllegalArgumentException("Invalid item selection mode");
            } else {
               return new SelectionSettings.Type_r(
                  s1,
                  OAsSet(arg0, false),
                  OAsSet(arg0, true),
                  MAsBoolean(arg0.get("Protect Hotbar")),
                  MAsBoolean(arg0.get("Protect Named Items")),
                  MAsBoolean(arg0.get("Protect Enchanted Items")),
                  MAsBoolean(arg0.get("Protect Filled Containers")),
                  s
               );
            }
         }
      } catch (RuntimeException runtimeexception) {
         return new SelectionSettings.Type_r(
            F.getFirst(), Set.of(), Set.of(), true, true, true, true, "Invalid item selection. Open Choose items and save to repair."
         );
      }
   }

   private static Set<String> OAsSet(Map<String, ?> arg0, boolean arg1) {
      LinkedHashSet linkedhashset = new LinkedHashSet();

      for (int i = 0; i < 32; i++) {
         String s = xAsString(arg0.get(arg1 ? RAsString(i) : CAsString(i)));
         if (!s.isEmpty() && !HAsBoolean(s)) {
            throw new IllegalArgumentException("Invalid item ID");
         }

         if (!s.isEmpty()) {
            linkedhashset.add(s);
         }
      }

      return linkedhashset;
   }

   private static String xAsString(Object arg0) {
      if (arg0 instanceof String s) {
         return s;
      } else {
         throw new IllegalArgumentException("Expected selection text");
      }
   }

   private static boolean MAsBoolean(Object arg0) {
      if (arg0 instanceof Boolean obool) {
         return obool;
      } else {
         throw new IllegalArgumentException("Expected selection boolean");
      }
   }

   public static List<String> cAsList(Collection<String> arg0) {
      LinkedHashSet linkedhashset = new LinkedHashSet();

      for (String s : arg0) {
         if (!HAsBoolean(s)) {
            throw new IllegalArgumentException("Use an exact namespaced item ID: " + s);
         }

         linkedhashset.add(s);
      }

      if (linkedhashset.size() > 32) {
         throw new IllegalArgumentException("Each item list supports up to 32 items.");
      } else {
         return List.copyOf(linkedhashset);
      }
   }

   public static Set<String> eAsSet() {
      LinkedHashSet linkedhashset = new LinkedHashSet<>(
         List.of(
            "Selection Version",
            "Selection Error",
            "Item Mode",
            "Protect Hotbar",
            "Protect Named Items",
            "Protect Enchanted Items",
            "Protect Filled Containers"
         )
      );

      for (int i = 0; i < 32; i++) {
         linkedhashset.add(CAsString(i));
         linkedhashset.add(RAsString(i));
      }

      return Set.copyOf(linkedhashset);
   }

   public static void EAsVoid(JsonObject arg0) {
      boolean flag = arg0.keySet()
         .stream()
         .noneMatch(
            var0x -> eAsSet().contains(var0x) || var0x.startsWith("Selected Item ") || var0x.startsWith("Excluded Item ") || var0x.startsWith("Selection ")
         );
      if (flag) {
         Obf_863015af(arg0, true, "");
      } else {
         try {
            if (arg0.keySet()
               .stream()
               .anyMatch(var0x -> (var0x.startsWith("Selected Item ") || var0x.startsWith("Excluded Item ")) && !eAsSet().contains(var0x))) {
               throw new IllegalArgumentException("Unsupported item selection slot");
            }

            LinkedHashMap linkedhashmap = new LinkedHashMap();

            for (String s : eAsSet()) {
               JsonElement jsonelement = arg0.get(s);
               if (jsonelement == null || !jsonelement.isJsonPrimitive()) {
                  throw new IllegalArgumentException("Missing selection field");
               }

               JsonPrimitive jsonprimitive = jsonelement.getAsJsonPrimitive();
               if (List.of("Protect Hotbar", "Protect Named Items", "Protect Enchanted Items", "Protect Filled Containers").contains(s)) {
                  if (!jsonprimitive.isBoolean()) {
                     throw new IllegalArgumentException("Invalid protection");
                  }

                  linkedhashmap.put(s, jsonprimitive.getAsBoolean());
               } else {
                  if (!jsonprimitive.isString()) {
                     throw new IllegalArgumentException("Invalid item ID field");
                  }

                  linkedhashmap.put(s, jsonprimitive.getAsString());
               }
            }

            SelectionSettings.Type_r selectionsettings$type_r = gAsP7_Type_r(linkedhashmap);
            if (!selectionsettings$type_r.error.isEmpty()) {
               throw new IllegalArgumentException(selectionsettings$type_r.error);
            }
         } catch (RuntimeException runtimeexception) {
            Obf_863015af(arg0, false, "Invalid item selection. Open Choose items and save to repair.");
         }
      }
   }

   private static void Obf_863015af(JsonObject arg0, boolean arg1, String arg2) {
      arg0.addProperty("Selection Version", "1");
      arg0.addProperty("Selection Error", arg2);
      arg0.addProperty("Item Mode", arg1 ? F.get(2) : F.getFirst());

      for (String s : List.of("Protect Hotbar", "Protect Named Items", "Protect Enchanted Items", "Protect Filled Containers")) {
         arg0.addProperty(s, !arg1);
      }

      for (int i = 0; i < 32; i++) {
         arg0.addProperty(CAsString(i), "");
         arg0.addProperty(RAsString(i), "");
      }
   }

   private SelectionSettings() {
   }

   public record Type_o(String id, int count, int inventorySlot, boolean named, boolean enchanted, boolean filled) {
   }

   public record Type_r(String mode, Set<String> selected, Set<String> excluded, boolean hotbar, boolean named, boolean enchanted, boolean filled, String error) {
      public Type_r(String mode, Set<String> selected, Set<String> excluded, boolean hotbar, boolean named, boolean enchanted, boolean filled, String error) {
         selected = Set.copyOf(selected);
         excluded = Set.copyOf(excluded);
         this.mode = mode;
         this.selected = selected;
         this.excluded = excluded;
         this.hotbar = hotbar;
         this.named = named;
         this.enchanted = enchanted;
         this.filled = filled;
         this.error = error;
      }

      public String rejection(SelectionSettings.Type_o arg1) {
         if (!this.error.isEmpty()) {
            return this.error;
         } else if (arg1.count <= 0 || arg1.id.equals("minecraft:air")) {
            return "Empty stack";
         } else if (this.excluded.contains(arg1.id)) {
            return "Excluded item";
         } else if (this.mode.equals(SelectionSettings.F.getFirst()) && !this.selected.contains(arg1.id)) {
            return "Item is not selected";
         } else if (this.hotbar && arg1.inventorySlot >= 0 && arg1.inventorySlot < 9) {
            return "Protected hotbar";
         } else if (this.named && arg1.named) {
            return "Protected custom name";
         } else if (this.enchanted && arg1.enchanted) {
            return "Protected enchantments";
         } else {
            return this.filled && arg1.filled ? "Protected container contents" : "";
         }
      }

      public boolean eligible(SelectionSettings.Type_o arg1) {
         return this.rejection(arg1).isEmpty();
      }

      public boolean needsSelection() {
         return this.error.isEmpty() && this.mode.equals(SelectionSettings.F.getFirst()) && this.selected.isEmpty();
      }
   }
}
