package lol.lunexsolutions;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import lol.lunexsolutions.module.Animations;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Stream;

public final class ModuleMigrationNames {
   private static final List<String> b = List.of(
      "NameProtect",
      "AntiAFK",
      "Aimbot",
      "HitBoxes",
      "InventoryMove",
      "LongJump",
      "Spider",
      "Velocity",
      "Grim anti-KB",
      "Derp",
      "Spin",
      "Particles",
      "NoHurtCam",
      "FastEat",
      "Render Animations"
   );
   private static final List<String> N = List.of(
      "FOV",
      "Players",
      "Mobs",
      "Animals",
      "Invisibles",
      "FOV Cone",
      "Indicator Width",
      "Visible Lines",
      "Hit Zone",
      "Zone Width",
      "Zone Opacity",
      "Zone Fill",
      "Zone Bloom",
      "Zone Motion"
   );
   private static final List<String> a = List.of("Bitcoin", "Solana", "Ethereum", "Litecoin");
   private static final Map<String, Double> V = Map.ofEntries(
      Map.entry("Item Scale", 0.4),
      Map.entry("Hand X", 0.0),
      Map.entry("Hand Y", 0.2),
      Map.entry("Hand Z", 0.0),
      Map.entry("Pitch", 0.0),
      Map.entry("Yaw", 0.0),
      Map.entry("Roll", 0.0),
      Map.entry("Right X", 0.0),
      Map.entry("Right Y", 0.0),
      Map.entry("Right Z", 0.0),
      Map.entry("Left X", 0.0),
      Map.entry("Left Y", 0.0),
      Map.entry("Left Z", 0.0)
   );
   private static final List<String> J = List.of("Custom Position", "Offsets only with aura");
   private static final List<String> R = List.of(
      "Fast Place",
      "Place Delay",
      "Break Recovery",
      "Work with Crystal",
      "Work with Sword",
      "Work with Totem",
      "Work with Fist",
      "AuraEffectDispatcher Delay Min",
      "AuraEffectDispatcher Delay Max",
      "Place Delay Min",
      "Place Delay Max",
      "Break Delay Min",
      "Break Delay Max",
      "Swap Back",
      "Swap Back Delay Min",
      "Swap Back Delay Max",
      "Highlight",
      "Highlight Color Mode",
      "Highlight Color",
      "Highlight Opacity",
      "Highlight Thickness",
      "Highlight Fill",
      "Highlight Fill Opacity",
      "Highlight Glow"
   );
   public static boolean r;
   private static final String[] c = new String[]{
      "Staff Heads", "Staff Heads", "Staff List", "enabled", "Staff List", "Player Heads", "HUD", "keybind", "enabled", "settings", "settings"
   };

   public static JsonObject oAsJsonObject(JsonObject arg0) {
      JsonObject jsonobject = arg0.deepCopy();
      JsonObject jsonobject1 = jsonobject.has("modules") ? jsonobject.getAsJsonObject("modules") : jsonobject;
      PetGeometryBuilder.forEach(jsonobject1::remove);

      for (String s : new String[]{"Base Finder", "SusChunkFinder"}) {
         if (jsonobject1.has(s) && jsonobject1.get(s).isJsonObject()) {
            JsonObject jsonobject2 = jsonobject1.getAsJsonObject(s);
            JsonObject jsonobject3 = lAsJsonObject(jsonobject2);
            int i = s.equals("Base Finder") ? 320 : 128;

            for (String s1 : new String[]{"Min Scan Y", "Max Scan Y"}) {
               JsonElement jsonelement = jsonobject3.get(s1);
               if (jsonelement != null && jsonelement.isJsonPrimitive() && jsonelement.getAsJsonPrimitive().isNumber()) {
                  double d0 = jsonelement.getAsDouble();
                  if (Double.isFinite(d0) && d0 > 60.0 && d0 <= i) {
                     XVoidOps(jsonobject2, s1, jsonelement);
                     jsonobject3.addProperty(s1, 60);
                  }
               }
            }
         }
      }

      if (jsonobject1.has("AltLook") && jsonobject1.get("AltLook").isJsonObject()) {
         JsonObject jsonobject4 = jsonobject1.remove("AltLook").getAsJsonObject();
         boolean flag = jsonobject1.has("Freelook");
         JsonObject jsonobject11 = flag ? jsonobject1.getAsJsonObject("Freelook") : jsonobject4.deepCopy();
         JsonObject jsonobject12 = lAsJsonObject(jsonobject11);
         JsonObject jsonobject13 = lAsJsonObject(jsonobject4);
         if (flag) {
            if (jsonobject4.has("enabled")) {
               XVoidOps(jsonobject11, "AltLook Enabled", jsonobject4.get("enabled"));
            }

            if (jsonobject4.has("keybind")) {
               XVoidOps(jsonobject11, "AltLook Keybind", jsonobject4.get("keybind"));
            }

            if (jsonobject13.has("Distance")) {
               XVoidOps(jsonobject11, "AltLook Distance", jsonobject13.get("Distance"));
            }
         }

         for (String s5 : new String[]{"Sensitivity", "Smoothing"}) {
            if (jsonobject13.has(s5)) {
               XVoidOps(jsonobject11, s5, jsonobject13.get(s5));
            }

            jsonobject12.remove(s5);
         }

         jsonobject1.add("Freelook", jsonobject11);
      }

      WAsVoid(jsonobject1, "Criticals", "Mode", "Packet", "Jump");
      WAsVoid(jsonobject1, "Reach", "Mode", "Spoof", "Normal");
      WAsVoid(jsonobject1, "Reach", "Mode", "Backtrack", "Normal");
      if (jsonobject1.has("Reach") && jsonobject1.get("Reach").isJsonObject()) {
         JsonObject jsonobject5 = jsonobject1.getAsJsonObject("Reach");
         JsonObject jsonobject9 = lAsJsonObject(jsonobject5);

         for (String s4 : new String[]{"LagComp", "PacketSpoof", "Backtrack"}) {
            if (jsonobject9.has(s4)) {
               XVoidOps(jsonobject5, s4, jsonobject9.remove(s4));
            }
         }
      }

      dAsVoid(jsonobject1);
      if (jsonobject1.has("Animations") && jsonobject1.get("Animations").isJsonObject()) {
         JsonObject jsonobject6 = jsonobject1.getAsJsonObject("Animations");
         JsonObject jsonobject10 = lAsJsonObject(jsonobject6);
         if (jsonobject10.has("Swing") && jsonobject10.get("Swing").isJsonPrimitive() && jsonobject10.getAsJsonPrimitive("Swing").isString()) {
            String s2 = jsonobject10.get("Swing").getAsString();
            String s3 = Animations.KAsString(s2);
            if (!s2.equals(s3)) {
               XVoidOps(jsonobject6, "Mode", jsonobject10.get("Swing"));
            }
         }

         Animations.QAsVoid(jsonobject10);
      }

      GenericVoidOps(jsonobject1);
      if (jsonobject1.has("Aim Assist") && jsonobject1.get("Aim Assist").isJsonObject()) {
         jsonobject1.add("Aim Assist", RAsJsonObject(jsonobject1.getAsJsonObject("Aim Assist")));
      }

      if (jsonobject1.get("Player Model") instanceof JsonObject jsonobject7) {
         jsonobject1.add("Player Model", ZAsJsonObject(jsonobject7));
      }

      if (jsonobject1.get("Jesus") instanceof JsonObject jsonobject8) {
         jsonobject1.add("Jesus", nAsJsonObject(jsonobject8));
      }

      eAsVoid(jsonobject1);
      IAsVoid(jsonobject1);
      zAsVoid(jsonobject1);
      vAsVoid(jsonobject1);
      ScanVisualizationSettings.bAsVoid(jsonobject1);
      return jsonobject;
   }

   private static void dAsVoid(JsonObject arg0) {
      if (arg0.get("KillAura") instanceof JsonObject jsonobject) {
         JsonObject jsonobject2 = jsonobject.get("settings") instanceof JsonObject jsonobject1 ? jsonobject1 : new JsonObject();
         rAsVoid(arg0, jsonobject, jsonobject2);
         if (!arg0.has("Aura")) {
            JsonObject jsonobject3 = new JsonObject();
            if (jsonobject.get("enabled") instanceof JsonPrimitive jsonprimitive && jsonprimitive.isBoolean()) {
               jsonobject3.add("enabled", jsonprimitive.deepCopy());
            }

            if (jsonobject.get("keybind") instanceof JsonPrimitive jsonprimitive1 && jsonprimitive1.isNumber()) {
               jsonobject3.add("keybind", jsonprimitive1.deepCopy());
            }

            JsonObject jsonobject4 = new JsonObject();

            for (String s : N) {
               if (jsonobject2.has(s)) {
                  jsonobject4.add(s, jsonobject2.get(s).deepCopy());
               }
            }

            if (jsonobject2.has("Range")) {
               jsonobject4.add("Attack Range", jsonobject2.get("Range").deepCopy());
            }

            jsonobject3.add("settings", jsonobject4);
            arg0.add("Aura", jsonobject3);
            ClientLog.GenericVoidOps("Config", "Replaced KillAura with Aura; shared range, target and indicator values carried over");
         }

         arg0.remove("KillAura");
      }
   }

   private static void rAsVoid(JsonObject arg0, JsonObject arg1, JsonObject arg2) {
      if (!arg0.has("TargetAura") && arg2.has("Indicator")) {
         if (arg2.remove("Indicator") instanceof JsonPrimitive jsonprimitive && jsonprimitive.isBoolean()) {
            JsonObject jsonobject = new JsonObject();
            jsonobject.addProperty(
               "enabled",
               jsonprimitive.getAsBoolean()
                  && arg1.get("enabled") instanceof JsonPrimitive jsonprimitive1
                  && jsonprimitive1.isBoolean()
                  && jsonprimitive1.getAsBoolean()
            );
            JsonObject jsonobject1 = new JsonObject();
            jsonobject1.addProperty("Style", "Orbit");
            jsonobject1.addProperty("Source", "Aura");
            jsonobject.add("settings", jsonobject1);
            arg0.add("TargetAura", jsonobject);
            ClientLog.GenericVoidOps("Config", "Migrated KillAura.Indicator to TargetAura (explicit TargetAura settings take priority)");
         } else {
            ClientLog.oAsVoid("Config", "Invalid legacy target indicator ignored");
         }
      }
   }

   private static void zAsVoid(JsonObject arg0) {
      int i = ClientPreferences.j;
      String[] astring = c;
      if (arg0.get(astring[6]) instanceof JsonObject jsonobject && jsonobject.get(astring[9]) instanceof JsonObject jsonobject1 && i == 0) {
         astring = c;
         JsonPrimitive jsonprimitive1 = jsonobject1.get(astring[4]) instanceof JsonPrimitive jsonprimitive && jsonprimitive.isBoolean() ? jsonprimitive : null;
         astring = c;
         JsonPrimitive jsonprimitive2 = jsonobject1.get(astring[1]) instanceof JsonPrimitive jsonprimitive3 && jsonprimitive3.isBoolean()
            ? jsonprimitive3
            : null;
         if (jsonprimitive1 != null || jsonprimitive2 != null) {
            if (jsonprimitive1 != null) {
               astring = c;
               XVoidOps(jsonobject, astring[2], jsonobject1.remove(astring[2]));
            }

            if (jsonprimitive2 != null) {
               astring = c;
               XVoidOps(jsonobject, astring[0], jsonobject1.remove(astring[0]));
            }

            astring = c;
            if (!arg0.has(astring[2])) {
               astring = c;
               int j = !(jsonobject.get(astring[3]) instanceof JsonPrimitive jsonprimitive4 && jsonprimitive4.isBoolean() && !jsonprimitive4.getAsBoolean())
                  ? 1
                  : 0;
               JsonObject jsonobject2 = new JsonObject();
               astring = c;
               jsonobject2.addProperty(astring[8], j != 0 && jsonprimitive1 != null && jsonprimitive1.getAsBoolean());
               astring = c;
               jsonobject2.addProperty(astring[7], -1);
               JsonObject jsonobject3 = new JsonObject();
               if (jsonprimitive2 != null) {
                  jsonobject3.add(astring[5], jsonprimitive2.deepCopy());
               }

               astring = c;
               jsonobject2.add(astring[10], jsonobject3);
               arg0.add(astring[2], jsonobject2);
            }
         }
      }
   }

   private static void vAsVoid(JsonObject arg0) {
      if (arg0.get("Pets") instanceof JsonObject jsonobject && jsonobject.get("settings") instanceof JsonObject jsonobject1) {
         int i = jsonobject1.get("Realism") instanceof JsonPrimitive jsonprimitive && jsonprimitive.isBoolean() && jsonprimitive.getAsBoolean() ? 1 : 0;
         String s1 = null;

         for (String s : List.of("Pet", "Realistic Pet")) {
            if (jsonobject1.get(s) instanceof JsonPrimitive jsonprimitive1 && jsonprimitive1.isString() && ModuleArmorHud.contains(jsonprimitive1.getAsString())) {
               if (s.equals(i != 0 ? "Realistic Pet" : "Pet")) {
                  s1 = jsonprimitive1.getAsString();
               }

               XVoidOps(jsonobject, s, jsonobject1.remove(s));
            }
         }

         if (s1 != null && !arg0.has("Crypto Pets")) {
            JsonObject jsonobject2 = new JsonObject();
            jsonobject2.addProperty("enabled", qAsBoolean(jsonobject));
            jsonobject2.addProperty("keybind", -1);
            JsonObject jsonobject3 = new JsonObject();

            for (String s2 : a) {
               jsonobject3.addProperty(s2, s2.equals(s1));
            }

            jsonobject3.addProperty("Count", 1);
            if (jsonobject1.get(i != 0 ? "Realistic Size" : "Size") instanceof JsonPrimitive jsonprimitive2
               && jsonprimitive2.isNumber()
               && Double.isFinite(jsonprimitive2.getAsDouble())) {
               jsonobject3.addProperty("Size", Math.clamp(jsonprimitive2.getAsDouble(), 0.5, 2.5));
            }

            jsonobject2.add("settings", jsonobject3);
            arg0.add("Crypto Pets", jsonobject2);
            if (qAsBoolean(jsonobject)) {
               XVoidOps(jsonobject, "Coin enabled", jsonobject.get("enabled"));
               jsonobject.addProperty("enabled", false);
            }
         }
      }
   }

   public static JsonObject RAsJsonObject(JsonObject arg0) {
      JsonObject jsonobject = arg0.deepCopy();
      JsonObject jsonobject1 = lAsJsonObject(jsonobject);
      JsonElement jsonelement = jsonobject1.remove("Mode");
      if (jsonelement != null) {
         if (!jsonelement.isJsonPrimitive()
            || jsonelement.toString().length() > 128
            || jsonelement.getAsJsonPrimitive().isNumber() && !Double.isFinite(jsonelement.getAsDouble())) {
            ClientLog.oAsVoid("Config", "Invalid retired Aim Assist.Mode ignored");
         } else {
            XVoidOps(jsonobject, "Mode", jsonelement);
         }
      }

      return jsonobject;
   }

   public static JsonObject nAsJsonObject(JsonObject arg0) {
      JsonObject jsonobject = arg0.deepCopy();
      JsonElement jsonelement = lAsJsonObject(jsonobject).remove("Mode");
      if (jsonelement == null
         || !jsonelement.isJsonPrimitive()
         || jsonelement.toString().length() > 128
         || jsonelement.getAsJsonPrimitive().isNumber() && !Double.isFinite(jsonelement.getAsDouble())) {
         if (jsonelement != null) {
            ClientLog.oAsVoid("Config", "Invalid retired Jesus.Mode ignored");
         }
      } else {
         XVoidOps(jsonobject, "Mode", jsonelement);
      }

      return jsonobject;
   }

   public static JsonObject ZAsJsonObject(JsonObject arg0) {
      JsonObject jsonobject = arg0.deepCopy();
      JsonObject jsonobject1 = lAsJsonObject(jsonobject);

      for (String s : List.of("Model", "Through Walls")) {
         JsonElement jsonelement = jsonobject1.remove(s);
         if (jsonelement != null) {
            if (!jsonelement.isJsonPrimitive()
               || jsonelement.toString().length() > 128
               || jsonelement.getAsJsonPrimitive().isNumber() && !Double.isFinite(jsonelement.getAsDouble())) {
               ClientLog.oAsVoid("Config", "Invalid retired Player Model.{} ignored", s);
            } else {
               XVoidOps(jsonobject, s, jsonelement);
            }
         }
      }

      return jsonobject;
   }

   private static void GenericVoidOps(JsonObject arg0) {
      if (arg0.get("Animations") instanceof JsonObject jsonobject) {
         JsonObject jsonobject1 = eAsJsonObject(jsonobject);
         int i = !PetMaterialCache.stream().anyMatch(jsonobject1::has) && !FontPreset.keySet().stream().anyMatch(jsonobject1::has) ? 0 : 1;
         if (i != 0 || qAsBoolean(jsonobject)) {
            HashMap hashmap = new HashMap();
            FontPreset.forEach(
               (arg2, var3x) -> hashmap.put(
                  arg2,
                  jsonobject1.get(arg2) instanceof JsonPrimitive jsonprimitive3 && jsonprimitive3.isNumber() && Double.isFinite(jsonprimitive3.getAsDouble())
                     ? jsonprimitive3.getAsDouble()
                     : var3x
               )
            );
            int j = jsonobject1.get("Custom Position") instanceof JsonPrimitive jsonprimitive1
                  && jsonprimitive1.isBoolean()
                  && jsonprimitive1.getAsBoolean()
                  && !(
                     jsonobject1.get("Offsets only with aura") instanceof JsonPrimitive jsonprimitive
                        && jsonprimitive.isBoolean()
                        && jsonprimitive.getAsBoolean()
                  )
               ? 1
               : 0;

            for (String s3 : Stream.concat(FontPreset.keySet().stream(), PetMaterialCache.stream()).sorted().toList()) {
               JsonElement jsonelement = jsonobject1.remove(s3);
               if (jsonelement instanceof JsonPrimitive jsonprimitive2
                  && jsonprimitive2.toString().length() <= 128
                  && (!jsonprimitive2.isNumber() || Double.isFinite(jsonprimitive2.getAsDouble()))) {
                  XVoidOps(jsonobject, s3, jsonprimitive2);
               } else if (jsonelement != null) {
                  ClientLog.oAsVoid("Config", "Invalid retired Animations.{} ignored", s3);
               }
            }

            if (!arg0.has("ViewModel")) {
               JsonObject jsonobject2 = new JsonObject();

               for (String s : new String[]{"Main", "Off"}) {
                  String s1 = s.equals("Main") ? "Right" : "Left";
                  jsonobject2.addProperty(s + " Scale", Math.clamp((Double)hashmap.get("Item Scale"), 0.1, 2.0));
                  jsonobject2.addProperty(s + " X", Math.clamp((Double)hashmap.get("Hand X") + (j != 0 ? (Double)hashmap.get(s1 + " X") : 0.0), -2.5, 2.5));
                  jsonobject2.addProperty(s + " Y", Math.clamp((Double)hashmap.get("Hand Y") + (j != 0 ? (Double)hashmap.get(s1 + " Y") : 0.0), -2.0, 2.0));
                  jsonobject2.addProperty(s + " Z", Math.clamp((Double)hashmap.get("Hand Z") + (j != 0 ? (Double)hashmap.get(s1 + " Z") : 0.0), -2.0, 1.0));

                  for (String s2 : new String[]{"Pitch", "Yaw", "Roll"}) {
                     jsonobject2.addProperty(s + " " + s2, Math.clamp((Double)hashmap.get(s2), -180.0, 180.0));
                  }
               }

               JsonObject jsonobject3 = new JsonObject();
               jsonobject3.addProperty("enabled", qAsBoolean(jsonobject));
               jsonobject3.addProperty("keybind", -1);
               jsonobject3.add("settings", jsonobject2);
               arg0.add("ViewModel", jsonobject3);
               ClientLog.GenericVoidOps("Config", "Moved SwingAnimation hand size and position to ViewModel; old values archived");
            }
         }
      }
   }

   private static void eAsVoid(JsonObject arg0) {
      if (arg0.get("Crystal Optimizer") instanceof JsonObject jsonobject && jsonobject.get("settings") instanceof JsonObject jsonobject1) {
         for (String s : R) {
            if (jsonobject1.get(s) instanceof JsonPrimitive jsonprimitive) {
               XVoidOps(jsonobject, s, jsonprimitive);
               jsonobject1.remove(s);
            }
         }
      }
   }

   private static void IAsVoid(JsonObject arg0) {
      JsonObject jsonobject = arg0.get("AutoLunge") instanceof JsonObject jsonobject1 ? jsonobject1 : null;
      JsonObject jsonobject4 = arg0.get("Spear Swap") instanceof JsonObject jsonobject5 ? jsonobject5 : null;
      if (jsonobject != null || jsonobject4 != null) {
         if (!arg0.has("Lunge Swap")) {
            int i = jsonobject == null ? -1 : jAsInt(eAsJsonObject(jsonobject).get("Lunge Bind"));
            int j = jsonobject4 == null ? -1 : iAsInt(eAsJsonObject(jsonobject4));
            JsonObject jsonobject2 = VAsJsonObject(jsonobject, i, jsonobject4, j);
            JsonObject jsonobject3 = new JsonObject();
            jsonobject3.addProperty("enabled", qAsBoolean(jsonobject) || qAsBoolean(jsonobject4));
            if (jsonobject2.get("keybind") instanceof JsonPrimitive jsonprimitive && jsonprimitive.isNumber()) {
               jsonobject3.add("keybind", jsonprimitive.deepCopy());
            }

            JsonObject jsonobject6 = new JsonObject();
            int k = jsonobject2 == jsonobject ? i : j;
            if (k < 0) {
               k = i >= 0 ? i : j;
            }

            if (k >= 0) {
               jsonobject6.addProperty("Activation Key", k);
            }

            if ((jsonobject2 == jsonobject ? eAsJsonObject(jsonobject).get("Swap Back") : eAsJsonObject(jsonobject4).get("AuraEffectDispatcher Back")) instanceof JsonPrimitive jsonprimitive1
               && jsonprimitive1.isBoolean()) {
               jsonobject6.add("Swap Back", jsonprimitive1.deepCopy());
            }

            if (jsonobject != null && eAsJsonObject(jsonobject).get("Bind Hold Loop") instanceof JsonPrimitive jsonprimitive2 && jsonprimitive2.isBoolean()) {
               jsonobject6.add("Hold To Lunge", jsonprimitive2.deepCopy());
            }

            jsonobject3.add("settings", jsonobject6);
            arg0.add("Lunge Swap", jsonobject3);
            ClientLog.GenericVoidOps("Config", "Replaced AutoLunge and Spear Swap with Lunge Swap; toggle, binds and swap back carried over");
         }

         arg0.remove("AutoLunge");
         arg0.remove("Spear Swap");
      }
   }

   private static JsonObject VAsJsonObject(JsonObject arg0, int arg1, JsonObject arg2, int arg3) {
      if (qAsBoolean(arg0) && arg1 >= 0) {
         return arg0;
      } else if (qAsBoolean(arg2) && arg3 >= 0) {
         return arg2;
      } else if (qAsBoolean(arg0)) {
         return arg0;
      } else if (qAsBoolean(arg2)) {
         return arg2;
      } else if (arg1 >= 0) {
         return arg0;
      } else if (arg3 >= 0) {
         return arg2;
      } else {
         return arg0 != null ? arg0 : arg2;
      }
   }

   private static boolean qAsBoolean(JsonObject arg0) {
      return arg0 != null && arg0.get("enabled") instanceof JsonPrimitive jsonprimitive && jsonprimitive.isBoolean() && jsonprimitive.getAsBoolean();
   }

   private static JsonObject eAsJsonObject(JsonObject arg0) {
      return arg0.get("settings") instanceof JsonObject jsonobject ? jsonobject : new JsonObject();
   }

   private static int jAsInt(JsonElement arg0) {
      if (arg0 instanceof JsonPrimitive jsonprimitive && jsonprimitive.isNumber()) {
         double d0 = jsonprimitive.getAsDouble();
         return d0 == Math.rint(d0) && KeybindNames.hAsBoolean((int)d0) ? (int)d0 : -1;
      } else {
         return -1;
      }
   }

   private static int iAsInt(JsonObject arg0) {
      int i = arg0.get("Lunge Input") instanceof JsonPrimitive jsonprimitive && jsonprimitive.isString() && jsonprimitive.getAsString().equals("Mouse") ? 1 : 0;
      if (i == 0) {
         return jAsInt(arg0.get("Lunge Key"));
      } else if (arg0.get("Lunge Mouse") instanceof JsonPrimitive jsonprimitive1 && jsonprimitive1.isString()) {
         int j = List.of("Unbound", "Left", "Right", "Middle", "Mouse 4", "Mouse 5", "Mouse 6", "Mouse 7", "Mouse 8").indexOf(jsonprimitive1.getAsString());
         return j > 0 ? KeybindNames.ZAsInt(j - 1) : -1;
      } else {
         return -1;
      }
   }

   private static JsonObject lAsJsonObject(JsonObject arg0) {
      if (!arg0.has("settings")) {
         arg0.add("settings", new JsonObject());
      }

      return arg0.getAsJsonObject("settings");
   }

   private static void WAsVoid(JsonObject arg0, String arg1, String arg2, String arg3, String arg4) {
      if (arg0.has(arg1) && arg0.get(arg1).isJsonObject()) {
         JsonObject jsonobject = arg0.getAsJsonObject(arg1);
         JsonObject jsonobject1 = lAsJsonObject(jsonobject);
         if (jsonobject1.has(arg2)
            && jsonobject1.get(arg2).isJsonPrimitive()
            && jsonobject1.get(arg2).getAsJsonPrimitive().isString()
            && jsonobject1.get(arg2).getAsString().equals(arg3)) {
            XVoidOps(jsonobject, arg2, jsonobject1.get(arg2));
            jsonobject1.addProperty(arg2, arg4);
         }
      }
   }

   private static void XVoidOps(JsonObject arg0, String arg1, JsonElement arg2) {
      if (!arg0.has("legacySettings")) {
         arg0.add("legacySettings", new JsonObject());
      }

      arg0.getAsJsonObject("legacySettings").add(arg1, arg2.deepCopy());
   }

   public static void RAsVoid(JsonObject arg0) {
      if (arg0.has("legacySettings")) {
         JsonObject jsonobject = ProfileCodec.DAsJsonObject(arg0.get("legacySettings"));
         if (jsonobject.size() > 200) {
            throw new IllegalArgumentException("Too many legacy settings");
         }

         ProfileCodec.PAsVoid(jsonobject, false);

         for (Entry entry : jsonobject.entrySet()) {
            JsonElement jsonelement = (JsonElement)entry.getValue();
            if (!((String)entry.getKey()).equals("Text List")
               || !jsonelement.isJsonPrimitive()
               || !jsonelement.getAsJsonPrimitive().isString()
               || jsonelement.getAsString().length() > 8192) {
               if (!jsonelement.isJsonPrimitive() || jsonelement.toString().length() > 128) {
                  throw new IllegalArgumentException("Invalid legacy value");
               }

               if (jsonelement.getAsJsonPrimitive().isNumber() && !Double.isFinite(jsonelement.getAsDouble())) {
                  throw new IllegalArgumentException("Invalid legacy number");
               }
            }
         }
      }
   }

   public static void qAsVoid(JsonObject arg0, JsonObject arg1) {
      JsonObject jsonobject = arg0.deepCopy();
      JsonObject jsonobject1 = jsonobject.has("modules") ? jsonobject.getAsJsonObject("modules") : jsonobject;
      ArrayList arraylist = new ArrayList();

      for (String s : b) {
         if (jsonobject1.remove(s) != null) {
            arraylist.add(s);
         }
      }

      if (!arraylist.isEmpty()) {
         ClientLog.GenericVoidOps("Config", "Ignored retired modules {}; original profile bytes retained until explicit save", arraylist);
      }

      if (!jsonobject.equals(arg1)) {
         ClientLog.GenericVoidOps(
            "Config",
            "Migrated gameplay settings; retired values preserved in legacySettings. Unsupported combat variation/range claims retired; original values retained."
         );
      }
   }

   private ModuleMigrationNames() {
   }
}
