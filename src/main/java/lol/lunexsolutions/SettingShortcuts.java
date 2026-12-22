package lol.lunexsolutions;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import lol.lunexsolutions.module.BooleanSetting;
import lol.lunexsolutions.module.ModeSetting;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.Setting;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class SettingShortcuts {
   private static final int F = 256;
   private final Map<String, Map<String, Integer>> j = new LinkedHashMap<>();
   private List<SettingShortcuts.Type_x> q;
   private List<Module> n;

   public static boolean lAsBoolean(Setting<?> arg0) {
      return arg0 instanceof BooleanSetting || arg0 instanceof ModeSetting modesetting && !modesetting.isSearchable();
   }

   public static Module aAsModule(List<Module> arg0, Setting<?> arg1) {
      for (Module module : arg0) {
         for (Setting setting : module.getSettings()) {
            if (setting == arg1) {
               return module;
            }
         }
      }

      return null;
   }

   public int KAsInt(Module arg1, Setting<?> arg2) {
      Map<String, Integer> map = this.j.get(arg1.getName());
      return map == null ? -1 : map.getOrDefault(arg2.getName(), -1);
   }

   public void bAsVoid(Module arg1, Setting<?> arg2, int arg3) {
      if (!lAsBoolean(arg2)) {
         throw new IllegalArgumentException("Only toggle and choice settings take a shortcut");
      } else if (arg3 != -1 && !KeybindNames.hAsBoolean(arg3)) {
         throw new IllegalArgumentException("Invalid bind code");
      } else {
         String s = EAsString(arg1.getName());
         String s1 = hAsString(arg2.getName());
         if (arg3 == -1) {
            Map map = this.j.get(s);
            if (map != null && map.remove(s1) != null && map.isEmpty()) {
               this.j.remove(s);
            }
         } else {
            if (this.KAsInt(arg1, arg2) == -1 && this.GAsInt() >= 256) {
               throw new IllegalArgumentException("Too many setting shortcuts");
            }

            this.j.computeIfAbsent(s, arg0 -> new LinkedHashMap<>()).put(s1, arg3);
         }

         this.q = null;
      }
   }

   public int GAsInt() {
      return this.j.values().stream().mapToInt(Map::size).sum();
   }

   public List<SettingShortcuts.Type_x> oAsList(List<Module> arg1) {
      if (this.q != null && this.n == arg1) {
         return this.q;
      } else {
         ArrayList arraylist = new ArrayList();

         for (Module module : arg1) {
            Map map = this.j.get(module.getName());
            if (map != null) {
               for (Setting setting : module.getSettings()) {
                  Integer integer = (Integer)map.get(setting.getName());
                  if (integer != null && lAsBoolean(setting)) {
                     arraylist.add(new SettingShortcuts.Type_x(module, setting, integer));
                  }
               }
            }
         }

         this.n = arg1;
         return this.q = List.copyOf(arraylist);
      }
   }

   public SettingShortcuts VAsXn() {
      return aAsXn(this.uAsJsonObject());
   }

   public JsonObject uAsJsonObject() {
      JsonObject jsonobject = new JsonObject();
      this.j.forEach((var1xx, arg2) -> {
         JsonObject jsonobject1 = new JsonObject();
         arg2.forEach(jsonobject1::addProperty);
         jsonobject.add(var1xx, jsonobject1);
      });
      return jsonobject;
   }

   public static SettingShortcuts aAsXn(JsonElement arg0) {
      SettingShortcuts settingshortcuts = new SettingShortcuts();
      if (arg0 != null && arg0.isJsonObject()) {
         for (Entry entry : arg0.getAsJsonObject().entrySet()) {
            if (((JsonElement)entry.getValue()).isJsonObject()) {
               for (Entry entry1 : ((JsonElement)entry.getValue()).getAsJsonObject().entrySet()) {
                  try {
                     if (settingshortcuts.GAsInt() >= 256) {
                        return settingshortcuts;
                     }

                     JsonElement jsonelement = (JsonElement)entry1.getValue();
                     if (jsonelement.isJsonPrimitive() && jsonelement.getAsJsonPrimitive().isNumber()) {
                        double d0 = jsonelement.getAsDouble();
                        if (d0 == Math.rint(d0) && KeybindNames.hAsBoolean((int)d0)) {
                           settingshortcuts.j
                              .computeIfAbsent(EAsString((String)entry.getKey()), var0x -> new LinkedHashMap<>())
                              .put(hAsString((String)entry1.getKey()), (int)d0);
                        }
                     }
                  } catch (RuntimeException runtimeexception) {
                  }
               }
            }
         }

         return settingshortcuts;
      } else {
         return settingshortcuts;
      }
   }

   private static String EAsString(String arg0) {
      if (arg0 != null && arg0.matches("[A-Za-z0-9 _-]{1,128}") && !arg0.isBlank()) {
         return arg0;
      } else {
         throw new IllegalArgumentException("Invalid module identifier");
      }
   }

   private static String hAsString(String arg0) {
      if (arg0 != null && !arg0.isEmpty() && arg0.length() <= 128 && !arg0.chars().anyMatch(Character::isISOControl)) {
         return arg0;
      } else {
         throw new IllegalArgumentException("Invalid setting identifier");
      }
   }

   public record Type_x(Module module, Setting<?> setting, int code) {
   }
}
