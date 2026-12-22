package lol.lunexsolutions;

import lol.lunexsolutions.module.WorldMenu;
import java.util.Locale;
import net.minecraft.class_1109;
import net.minecraft.class_1113;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3419;
import net.minecraft.class_408;
import net.minecraft.class_1113.class_1114;

public final class GuiSounds {
   private static long U;
   private static boolean A;

   private GuiSounds() {
   }

   public static class_1109 JAsPositionedSoundInstance(GuiSounds.Type_o arg0) {
      return new class_1109(
         arg0.OAsIdentifier(), class_3419.field_15250, arg0.x, 1.0F, class_1113.method_43221(), false, 0, class_1114.field_5478, 0.0, 0.0, 0.0, true
      );
   }

   public static void rAsVoid(GuiSounds.Type_o arg0) {
      if (arg0 != null) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         if (class_310 != null
            && class_310.field_1705 != null
            && (ModuleSearchPanel.lAsBoolean(class_310.field_1755) || class_310.field_1755 instanceof class_408 || WorldMenu.dAsBoolean())) {
            if (arg0 == GuiSounds.Type_o.SLIDER) {
               long i = System.nanoTime();
               if (i - U < 40000000L) {
                  return;
               }

               U = i;
            }

            try {
               class_310.method_1483().method_4873(JAsPositionedSoundInstance(arg0));
            } catch (RuntimeException runtimeexception) {
               if (!A) {
                  A = true;
                  ClientLog.lAsVoid("GUI", "GUI sample playback failed; controls remain available", runtimeexception);
               }
            }
         }
      }
   }

   public static enum Type_o {
      OPEN("open-gui", 0.8F),
      CLOSE("close-gui", 0.8F),
      CLICK("buttonclick", 0.8F),
      SLIDER("slider", 0.8F),
      TYPING("searchtyping", 0.7F),
      CATEGORY("switchcategory", 0.8F),
      OFF("switch-left", 0.8F),
      ON("switch-right", 0.8F),
      SETTINGS_OPEN("settings-open", 0.8F),
      SETTINGS_CLOSE("settings-close", 0.8F);

      public final String u;
      public final float x;

      private Type_o(String arg3, float arg4) {
         this.u = arg3;
         this.x = arg4;
      }

      public class_2960 OAsIdentifier() {
         return class_2960.method_60655("lunexsolutions", "gui." + this.name().toLowerCase(Locale.ROOT));
      }
   }
}
