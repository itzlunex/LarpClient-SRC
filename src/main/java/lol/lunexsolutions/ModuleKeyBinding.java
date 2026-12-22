package lol.lunexsolutions;

import lol.lunexsolutions.module.Module;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3675.class_306;
import org.lwjgl.glfw.GLFW;

public final class ModuleKeyBinding {
   public static boolean NAsBoolean(String arg0) {
      LunexSolutions lunexsolutions = LunexSolutions.CAsLunexSolutions();
      if (lunexsolutions != null && lunexsolutions.mAsF() != null) {
         Module module = lunexsolutions.mAsF().TAsModule(arg0);
         return module != null && module.isRuntimeActive();
      } else {
         return false;
      }
   }

   public static boolean VAsBoolean() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      return class_310.field_1687 != null && class_310.field_1724 != null && class_310.field_1724.method_5805() && !AuraCombatState.oAsBoolean();
   }

   public static boolean hAsBoolean() {
      return VAsBoolean();
   }

   public static boolean pAsBoolean(class_304 arg0) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      class_306 class_306 = KeyBindingHelper.getBoundKeyOf(arg0);
      if (class_306.method_1444() < 0) {
         return false;
      } else {
         return switch (class_306.method_1442()) {
            case field_1668 -> GLFW.glfwGetKey(class_310.method_22683().method_4490(), class_306.method_1444()) == 1;
            case field_1672 -> GLFW.glfwGetMouseButton(class_310.method_22683().method_4490(), class_306.method_1444()) == 1;
            default -> false;
         };
      }
   }

   public static class_243 JAsVec3d() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      double d0 = (class_310.field_1690.field_1894.method_1434() ? 1 : 0) - (class_310.field_1690.field_1881.method_1434() ? 1 : 0);
      double PDoubleOps = (class_310.field_1690.field_1913.method_1434() ? 1 : 0) - (class_310.field_1690.field_1849.method_1434() ? 1 : 0);
      float f = Obf_92df4ff1.hAsBoolean() ? AuraCombatState.jAsFloat() : class_310.field_1724.method_36454();
      double d2 = Math.toRadians(f);
      return new class_243(-Math.sin(d2) * d0 + Math.cos(d2) * PDoubleOps, 0.0, Math.cos(d2) * d0 + Math.sin(d2) * PDoubleOps).method_1029();
   }

   public static class_243 PAsVec3d(class_243 arg0, class_243 arg1, double arg2) {
      class_243 class_243 = arg1.method_1020(arg0);
      return arg0.method_1019(class_243.method_1033() > arg2 ? class_243.method_1029().method_1021(arg2) : class_243);
   }

   private ModuleKeyBinding() {
   }
}
