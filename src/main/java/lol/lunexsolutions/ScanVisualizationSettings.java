package lol.lunexsolutions;

import com.google.gson.JsonObject;
import java.util.Set;

public final class ScanVisualizationSettings {
   private static final Set<String> o = Set.of(
      "Text List",
      "Count",
      "Minimum Radius",
      "Maximum Radius",
      "Minimum Height",
      "Maximum Height",
      "Minimum Spacing",
      "Base Scale",
      "Scale Variation",
      "Follow Speed",
      "Field Orientation",
      "Text Orientation",
      "Placement Bias",
      "Animation",
      "Float Speed",
      "Float Amount",
      "Rotation Amount",
      "Spawn Duration",
      "Fade Duration",
      "Lifetime",
      "Distance Fade",
      "Fade Start Distance",
      "Maximum Distance",
      "Depth Mode",
      "Opacity",
      "Color Mode",
      "Primary Color",
      "Secondary Color",
      "Shadow",
      "Glow Strength"
   );

   public static void bAsVoid(JsonObject arg0) {
      if (arg0.get("WorldLyrics") instanceof JsonObject jsonobject && jsonobject.get("settings") instanceof JsonObject jsonobject1) {
         RAsVoid(jsonobject1, "Count", "Density");
         RAsVoid(jsonobject1, "Base Scale", "Size");
         RAsVoid(jsonobject1, "Primary Color", "Color");
         if (!jsonobject1.has("Style") && jsonobject1.has("Animation") && jsonobject1.get("Animation").isJsonPrimitive()) {
            String s1 = jsonobject1.get("Animation").getAsString();
            jsonobject1.addProperty("Style", s1.equals("DREAMY") ? "Dreamy" : (s1.equals("FLOATING") ? "Floating" : "Calm"));
         }

         for (String s : o) {
            if (jsonobject1.has(s)) {
               JsonObject jsonobject2 = jsonobject.get("legacySettings") instanceof JsonObject jsonobject3 ? jsonobject3 : new JsonObject();
               jsonobject2.add(s, jsonobject1.remove(s));
               jsonobject.add("legacySettings", jsonobject2);
            }
         }
      }
   }

   private static void RAsVoid(JsonObject arg0, String arg1, String arg2) {
      if (!arg0.has(arg2) && arg0.has(arg1)) {
         arg0.add(arg2, arg0.get(arg1).deepCopy());
      }
   }

   private ScanVisualizationSettings() {
   }
}
