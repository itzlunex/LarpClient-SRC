package lol.lunexsolutions;

import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.module.CustomSky;
import lol.lunexsolutions.module.KeybindSetting;
import lol.lunexsolutions.module.ModeSetting;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.Setting;
import lol.lunexsolutions.module.SkyShader;
import java.util.ArrayList;
import java.util.List;

public final class nk extends Module {
   private final CustomSky j;
   private final SkyShader O;
   private final ClientPreferences r;
   private final ModeSetting B;
   private static nk i;
   private static List<Module> L = List.of();
   private static List<Module> Y = List.of();

   public nk(CustomSky arg1, SkyShader arg2, ClientPreferences arg3) {
      super(arg1.getName(), "Choose a sky effect and adjust its appearance", arg1.getCategory(), -1);
      this.j = arg1;
      this.O = arg2;
      this.r = arg3;
      ArrayList<String> arraylist = new ArrayList<>();
      arg1.YAsModeSetting().getModes().forEach(var1x -> arraylist.add("World: " + var1x));
      arg2.kAsModeSetting().getModes().forEach(var1x -> arraylist.add("Shader: " + var1x));
      this.B = new ModeSetting(
         "Style", "Choose a sky. Classic and shader skies retain their own appearance settings", "World: Nebula", arraylist.toArray(String[]::new)
      ) {
         public String getValue() {
            return nk.this.BAsString() + ": " + (nk.this.BAsString().equals("World") ? arg1.YAsModeSetting() : arg2.kAsModeSetting()).getValue();
         }

         @Override
         public String getModeLabel(String var1x) {
            String s = var1x.substring(var1x.indexOf(": ") + 2);
            return var1x.startsWith("World:") ? s + " (Classic)" : s;
         }

         @Override
         public boolean isSearchable() {
            return true;
         }

         @Override
         public void setValue(String var1x) {
            if (!this.acceptsValue(var1x)) {
               throw new IllegalArgumentException("Unknown sky: " + var1x);
            } else {
               boolean flag = nk.this.isEnabled();
               boolean flag1 = var1x.startsWith("World:");
               (flag1 ? arg1.YAsModeSetting() : arg2.kAsModeSetting()).setValue(var1x.substring(var1x.indexOf(": ") + 2));
               arg3.i = flag1 ? "World" : "Shader";
               if (flag) {
                  nk.this.QAsVoid(flag1);
               }

               ClientLog.GAsVoid("Sky", "Selected {}; enabled={}", var1x, flag);
            }
         }
      };
   }

   private static KeybindSetting xAsU(String arg0, Module arg1) {
      KeybindSetting keybindsetting = new KeybindSetting(
         arg0, "Retains the original sky shortcut. Takes a key or a middle or side mouse button; Escape/Delete clears it", arg1.getKeyBind()
      );
      keybindsetting.onChanged(arg1::setKeyBind);
      return keybindsetting;
   }

   private String BAsString() {
      if (this.j.isEnabled()) {
         this.r.i = "World";
      } else if (this.O.isEnabled()) {
         this.r.i = "Shader";
      }

      return this.r.i;
   }

   private void QAsVoid(boolean arg1) {
      if (arg1) {
         this.O.disable();
         this.j.enable();
      } else {
         this.j.disable();
         this.O.enable();
      }
   }

   public ModeSetting wAsModeSetting() {
      return this.B;
   }

   public List<Setting<?>> CAsList() {
      return List.of(xAsU("Classic sky keybind", this.j), xAsU("Larp sky keybind", this.O));
   }

   public Module IAsModule() {
      return (Module)(this.BAsString().equals("World") ? this.j : this.O);
   }

   public List<Setting<?>> BAsList() {
      Module module = (Module)(this.BAsString().equals("World") ? this.j : this.O);
      ModeSetting modesetting = module == this.j ? this.j.YAsModeSetting() : this.O.kAsModeSetting();
      return module.getSettings().stream().filter(var1x -> var1x != modesetting).toList();
   }

   @Override
   public String getDisplayName() {
      return "Sky";
   }

   @Override
   public boolean hasSettings() {
      return true;
   }

   @Override
   public List<Setting<?>> getSettings() {
      ArrayList arraylist = new ArrayList<>(this.j.getSettings());
      arraylist.addAll(this.O.getSettings());
      return arraylist;
   }

   @Override
   public boolean isEnabled() {
      return this.j.isEnabled() || this.O.isEnabled();
   }

   @Override
   public boolean isOperational() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(530) == 395791311 ? this.j.isOperational() || this.O.isOperational() : false;
   }

   @Override
   public boolean isRuntimeActive() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(531) == 1837380750 ? this.j.isRuntimeActive() || this.O.isRuntimeActive() : false;
   }

   @Override
   public void toggle() {
      this.setEnabled(!this.isEnabled());
   }

   @Override
   public void setEnabled(boolean arg1) {
      if (arg1) {
         this.enable();
      } else {
         this.disable();
      }
   }

   @Override
   public void enable() {
      this.QAsVoid(this.BAsString().equals("World"));
   }

   @Override
   public void disable() {
      this.BAsString();
      this.j.disable();
      this.O.disable();
   }

   public static List<Module> sAsList(List<Module> arg0, ClientPreferences arg1) {
      if (i != null && i.r == arg1 && L.equals(arg0)) {
         return Y;
      } else {
         CustomSky customsky = null;
         SkyShader skyshader = null;

         for (Module module : arg0) {
            if (module instanceof CustomSky customsky1) {
               customsky = customsky1;
            }

            if (module instanceof SkyShader skyshader1) {
               skyshader = skyshader1;
            }
         }

         if (customsky != null && skyshader != null) {
            if (i == null || i.j != customsky || i.O != skyshader || i.r != arg1) {
               i = new nk(customsky, skyshader, arg1);
            }

            ArrayList arraylist = new ArrayList(arg0.size() - 1);

            for (Module module1 : arg0) {
               if (module1 == customsky) {
                  arraylist.add(i);
               } else if (module1 != skyshader) {
                  arraylist.add(module1);
               }
            }

            L = List.copyOf(arg0);
            Y = List.copyOf(arraylist);
            return Y;
         } else {
            return arg0;
         }
      }
   }

   public static Module YAsModule(Module arg0, List<Module> arg1, ClientPreferences arg2) {
      return !(arg0 instanceof CustomSky) && !(arg0 instanceof SkyShader)
         ? arg0
         : sAsList(arg1, arg2).stream().filter(var0x -> var0x instanceof nk).findFirst().orElse(arg0);
   }
}
