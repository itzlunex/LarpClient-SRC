package lol.lunexsolutions;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class CustomSkySettings {
   public static void wAsVoid(JsonObject arg0) {
      if (arg0.get("CustomSky") instanceof JsonObject jsonobject && jsonobject.get("settings") instanceof JsonObject jsonobject1) {
         JsonElement jsonelement1 = jsonobject1.remove("Sun and Moon");
         if (jsonelement1 != null) {
            if (!jsonobject1.has("Show Vanilla Sun")) {
               jsonobject1.add("Show Vanilla Sun", jsonelement1.deepCopy());
            }

            if (!jsonobject1.has("Show Vanilla Moon")) {
               jsonobject1.add("Show Vanilla Moon", jsonelement1.deepCopy());
            }
         }
      }

      if (arg0.get("SelfVisuals") instanceof JsonObject jsonobject2
         && jsonobject2.get("settings") instanceof JsonObject jsonobject3
         && jsonobject3.get("Style") != null
         && jsonobject3.get("Style").isJsonPrimitive()
         && jsonobject3.get("Style").getAsString().equals("Theme Gradient")) {
         jsonobject3.addProperty("Style", "Rainbow Outline");
      }

      for (String s : new String[]{"Trails", "BreadCrumbs"}) {
         JsonElement jsonelement = arg0.remove(s);
         if (jsonelement != null && !arg0.has("Player Trail")) {
            arg0.add("Player Trail", jsonelement);
         }
      }
   }

   private CustomSkySettings() {
   }
}
