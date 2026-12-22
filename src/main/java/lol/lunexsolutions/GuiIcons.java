package lol.lunexsolutions;

import lol.lunexsolutions.module.Category;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_10799;
import net.minecraft.class_2960;
import net.minecraft.class_332;

public final class GuiIcons {
   public static final class_2960 w = yAsIdentifier("toggle-left");
   public static final class_2960 X = yAsIdentifier("toggle-right");
   public static final class_2960 C = yAsIdentifier("chevron-down");
   public static final class_2960 S = yAsIdentifier("chevron-up");
   private static final Map<String, class_2960> i = new HashMap<>();

   public static class_2960 PAsIdentifier(String arg0) {
      return i.computeIfAbsent(arg0, GuiIcons::yAsIdentifier);
   }

   public static String NAsString(Category arg0) {
      return switch (arg0) {
         case COMBAT -> "swords";
         case MOVEMENT -> "footprints";
         case RENDER -> "eye";
         case VISUALS -> "sparkles";
         case PLAYER -> "user";
      };
   }

   public static String XAsString(String arg0) {
      return switch (arg0) {
         case "watermark" -> "gauge";
         case "info" -> "map-pin";
         case "speed", "cooldowns" -> "gauge";
         case "staffs" -> "user";
         case "inventory" -> "panels-top-left";
         case "radar" -> "crosshair";
         case "music", "island" -> "bell";
         case "modules" -> "list";
         case "target", "crosshair" -> "crosshair";
         case "keybinds", "keystrokes" -> "keyboard";
         case "effects" -> "flask-conical";
         case "armor" -> "shield";
         default -> "bell";
      };
   }

   private GuiIcons() {
   }

   public static class_2960 yAsIdentifier(String arg0) {
      return class_2960.method_60655("lunexsolutions", "textures/gui/icons/" + arg0 + ".png");
   }

   public static void aAsVoid(class_332 arg0, class_2960 arg1, int arg2, int arg3, int arg4, int arg5) {
      arg0.method_25293(class_10799.field_56883, arg1, arg2, arg3, 0.0F, 0.0F, arg4, arg4, 96, 96, 96, 96, AutoCloseableQg.iAsInt(arg5));
   }
}
