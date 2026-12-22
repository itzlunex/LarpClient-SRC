package lol.lunexsolutions;

import lol.lunexsolutions.module.BooleanSetting;
import lol.lunexsolutions.module.CustomCrosshair;
import lol.lunexsolutions.module.HUD;
import lol.lunexsolutions.module.IslandLyrics;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.ModuleManager;
import lol.lunexsolutions.module.Setting;
import lol.lunexsolutions.module.StaffList;
import lol.lunexsolutions.module.TargetHUD;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Function;
import java.util.function.Predicate;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.class_10017;
import net.minecraft.class_10042;
import net.minecraft.class_10799;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_408;
import net.minecraft.class_742;
import net.minecraft.class_7532;
import net.minecraft.class_8030;
import net.minecraft.class_897;
import net.minecraft.class_9779;
import org.joml.Quaternionf;
import org.joml.Vector2f;
import org.joml.Vector3f;

public final class HudRenderer {
   public static final String BUILD_WATERMARK = "LunexSolutions.lol";
   private static final Map<HudRenderer.Type_m, List<Obf_e9a65e8b.Type_p>> X = new LinkedHashMap<>();
   private static Object M;
   private static Object z;
   private static int d;
   private static int a;
   private static long y;
   private static List<HudRenderer.Type_p> L = List.of();
   private static long u;
   private static boolean R;
   private static final int q = 224;
   private static final int J = 72;
   public static final List<HudRenderer.Type_m> S = List.of(
      new HudRenderer.Type_m("watermark", 170, 22, 0.015, 0.02),
      new HudRenderer.Type_m("info", 178, 27, 0.015, 0.85),
      new HudRenderer.Type_m("modules", 130, 100, 0.98, 0.06),
      new HudRenderer.Type_m("target", 224, 72, 0.55, 0.62),
      new HudRenderer.Type_m("effects", 150, 58, 0.015, 0.7),
      new HudRenderer.Type_m("keybinds", 120, 58, 0.015, 0.35),
      new HudRenderer.Type_m("armor", 84, 22, 0.5, 0.9),
      new HudRenderer.Type_m("notifications", 260, 178, 0.98, 0.08),
      new HudRenderer.Type_m("crosshair", 84, 84, 0.5, 0.5),
      new HudRenderer.Type_m("speed", 172, 72, 0.015, 0.55),
      new HudRenderer.Type_m("cooldowns", 168, 48, 0.78, 0.08),
      new HudRenderer.Type_m("staffs", 168, 48, 0.35, 0.65),
      new HudRenderer.Type_m("inventory", 250, 120, 0.04, 0.48),
      new HudRenderer.Type_m("radar", 84, 84, 0.34, 0.45),
      new HudRenderer.Type_m("keystrokes", 81, 98, 0.985, 0.93),
      new HudRenderer.Type_m("island", 300, 20, 0.5, 0.015)
   );
   private static final W2 j = new W2(1.0);
   private static final W2 T = new W2(0.0);
   private static final W2 i = new W2(1.0);
   private static double W = 1.0;
   private static long U;
   private static final class_2960 I = class_2960.method_60656("hud/heart/container");
   private static final class_2960 k = class_2960.method_60656("hud/heart/full");
   private static class_1309 N;
   private static final Obf_863015af s = new Obf_863015af();
   private static float b;
   private static long m;
   private static final GuiWorkspace.Type_z v = new GuiWorkspace.Type_z(1.0, false);
   private static final class_1304[] c = new class_1304[]{
      class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166, class_1304.field_6173, class_1304.field_6171
   };
   private static final SVoid3Ops l = new SVoid3Ops();
   private static final ModuleKeyList Q = new ModuleKeyList();
   private static List<class_1799> G;

   public static void drawBuildWatermark(class_332 context) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310 != null && class_310.field_1772 != null) {
         int i = class_310.field_1772.method_1727("LunexSolutions.lol");
         int j = Math.max(4, class_310.method_22683().method_4486() - i - 6);
         int k = Math.max(4, class_310.method_22683().method_4502() - 9 - 5);
         context.method_25294(j - 3, k - 2, j + i + 3, k + 9 + 2, -1441787883);
         context.method_25303(class_310.field_1772, "LunexSolutions.lol", j, k, -1);
      }
   }

   public static boolean TAsBoolean() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      return class_310.field_1724 != null
         && class_310.field_1687 != null
         && class_310.method_1569()
         && class_310.field_1755 != null
         && class_310.field_1755.getClass() == class_408.class;
   }

   public static void QAsVoid() {
      L = List.of();
      X.clear();
      M = null;
      z = null;
      HudRenderer.RenderKStage();
   }

   public static void wAsVoid(class_332 arg0) {
      if (M != arg0) {
         X.clear();
         M = arg0;
         class_310 class_310 = net.minecraft.class_310.method_1551();
         z = class_310.field_1687;
         d = arg0.method_51421();
         a = arg0.method_51443();
         y = GuiWorkspace.m;
      }
   }

   public static void xAsVoid(HudRenderer.Type_m arg0, Obf_e9a65e8b.Type_p arg1) {
      if (arg1.width() > 0 && arg1.height() > 0) {
         X.computeIfAbsent(arg0, var0x -> new ArrayList<>()).add(arg1);
      }
   }

   public static List<HudRenderer.Type_p> pAsList() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (z == class_310.field_1687
         && y == GuiWorkspace.m
         && class_310.field_1724 != null
         && d == class_310.method_22683().method_4486()
         && a == class_310.method_22683().method_4502()
         && !class_310.field_1690.field_1842) {
         ArrayList arraylist = new ArrayList();
         X.forEach((var1xx, arg2) -> {
            if (HAsBoolean(var1xx)) {
               for (Obf_e9a65e8b.Type_p Obf_e9a65e8b$type_p : arg2) {
                  arraylist.add(new HudRenderer.Type_p(var1xx, Obf_e9a65e8b$type_p));
               }
            }
         });
         return List.copyOf(arraylist);
      } else {
         return List.of();
      }
   }

   public static Optional<Obf_e9a65e8b.Type_p> qAsOptional(List<HudRenderer.Type_p> arg0, HudRenderer.Type_m arg1) {
      return arg0.stream()
         .filter(var1xx -> var1xx.element() == arg1)
         .map(HudRenderer.Type_p::bounds)
         .reduce(
            (var0x, var1x) -> new Obf_e9a65e8b.Type_p(
               Math.min(var0x.x(), var1x.x()),
               Math.min(var0x.y(), var1x.y()),
               Math.max(var0x.x() + var0x.width(), var1x.x() + var1x.width()) - Math.min(var0x.x(), var1x.x()),
               Math.max(var0x.y() + var0x.height(), var1x.y() + var1x.height()) - Math.min(var0x.y(), var1x.y())
            )
         );
   }

   public static List<Setting<?>> HAsList(HudRenderer.Type_m arg0) {
      if (arg0.a.equals("crosshair")) {
         ModuleManager modulemanager1 = LunexSolutions.CAsLunexSolutions().mAsF();
         Module module1 = modulemanager1.TAsModule("CustomCrosshair");
         return module1 == null ? List.of() : module1.getSettings();
      } else {
         HUD hud = HUD.EAsHUD();
         if (arg0.a.equals("island")) {
            IslandLyrics islandlyrics = IslandLyrics.zAsIslandLyrics();
            return islandlyrics == null ? List.of() : islandlyrics.getSettings();
         } else if (!arg0.a.equals("target") && !arg0.a.equals("staffs")) {
            return hud == null ? List.of() : hud.LAsList(arg0.a);
         } else {
            ModuleManager modulemanager = LunexSolutions.CAsLunexSolutions().mAsF();
            Module module = (Module)(arg0.a.equals("target") ? modulemanager.EAsModule(TargetHUD.class) : modulemanager.EAsModule(StaffList.class));
            ArrayList arraylist = new ArrayList();
            if (module != null) {
               arraylist.addAll(module.getSettings());
            }

            if (hud != null) {
               arraylist.addAll(hud.LAsList(arg0.a));
            }

            return List.copyOf(arraylist);
         }
      }
   }

   public static boolean XAsBoolean(List<class_1799> arg0) {
      return arg0.stream().anyMatch(var0x -> !var0x.method_7960());
   }

   public static String hAsString(HudRenderer.Type_m arg0) {
      if (arg0.EAsBoolean()) {
         return "Hidden";
      } else if (!HAsBoolean(arg0)) {
         return "Disabled";
      } else {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         if (class_310.field_1724 == null) {
            return "Waiting for world";
         } else {
            String sx = arg0.a;

            int i = switch (sx) {
               case "notifications" -> NotificationHud.GAsW8().XAsBoolean() ? 1 : 0;
               case "target" -> SharedRenderEffects.HAsLivingEntity() != null || N != null && T.yAsDouble() > 0.01 ? 1 : 0;
               case "effects" -> !class_310.field_1724.method_6026().isEmpty() ? 1 : 0;
               case "keybinds" -> 1;
               case "modules" -> LunexSolutions.CAsLunexSolutions().mAsF().NAsList().stream().anyMatch(var0x -> var0x.isOperational()) ? 1 : 0;
               case "armor" -> {
                  HUD hud = HUD.EAsHUD();
                  yield hud != null
                        && Arrays.stream(c)
                           .filter(var1x -> hud.j.getValue() || var1x != class_1304.field_6173 && var1x != class_1304.field_6171)
                           .anyMatch(var1xx -> !class_310.field_1724.method_6118(var1xx).method_7960())
                     ? 1
                     : 0;
               }
               case "cooldowns", "staffs" -> HudRenderer.AAsBoolean(arg0.a, HudRenderer.cAsLj_Type_y(arg0.a, false)) ? 1 : 0;
               case "crosshair" -> class_310.field_1690.method_31044().method_31034() ? 1 : 0;
               case "island" -> IslandLyrics.tAsBoolean() ? 1 : 0;
               default -> 1;
            };
            return i != 0 ? "Visible" : "Waiting for content";
         }
      }
   }

   public static HudRenderer.Type_m QAsLp_Type_m(String arg0) {
      return S.stream().filter(arg1 -> arg1.a.equals(arg0)).findFirst().orElseThrow();
   }

   public static String XAsString(String arg0) {
      return switch (arg0) {
         case "watermark" -> "Watermark / server / FPS";
         case "speed" -> "Speed graph";
         case "info" -> "Coordinates";
         case "modules" -> "Active modules";
         case "target" -> "TargetHUD";
         case "effects" -> "Potions";
         case "keybinds" -> "Keybinds";
         case "armor" -> "Armor";
         case "notifications" -> "Notifications";
         case "crosshair" -> "Custom crosshair";
         case "cooldowns" -> "Cooldowns";
         case "staffs" -> "Staff List";
         case "inventory" -> "Inventory";
         case "radar" -> "Radar";
         case "keystrokes" -> "Keystrokes";
         case "island" -> "Island Lyrics";
         default -> arg0;
      };
   }

   public static boolean HAsBoolean(HudRenderer.Type_m arg0) {
      if (arg0.EAsBoolean()) {
         return false;
      } else {
         HUD hud = HUD.EAsHUD();
         String sx = arg0.a;

         return switch (sx) {
            case "crosshair" -> CustomCrosshair.qAsBoolean();
            case "notifications" -> true;
            case "target" -> {
               TargetHUD targethud = LunexSolutions.CAsLunexSolutions().mAsF().EAsModule(TargetHUD.class);
               yield targethud != null && targethud.isOperational();
            }
            case "watermark" -> hud != null && hud.RAsBoolean();
            case "info" -> hud != null && hud.zAsBoolean();
            case "modules" -> hud != null && hud.UAsBoolean();
            case "armor" -> hud != null && hud.BAsBoolean();
            case "keybinds" -> hud != null && hud.cAsBoolean();
            case "effects" -> hud != null && hud.rAsBoolean();
            case "speed" -> hud != null && hud.VAsBoolean();
            case "staffs" -> StaffList.yAsBoolean();
            case "island" -> IslandLyrics.cAsBoolean();
            case "cooldowns", "inventory", "radar", "keystrokes" -> hud != null && hud.fAsBoolean(arg0.a);
            default -> hud != null && hud.isOperational();
         };
      }
   }

   public static void DAsVoid() {
      dAsVoid(arg0 -> true);
   }

   public static void dAsVoid(Predicate<HudRenderer.Type_m> arg0) {
      for (HudRenderer.Type_m hudrenderer$type_m : S) {
         if (arg0.test(hudrenderer$type_m)) {
            GuiWorkspace.B.remove(hudrenderer$type_m.a);
            GuiWorkspace.Type_z guiworkspace$type_z = GuiWorkspace.v.get(hudrenderer$type_m.a);
            if (guiworkspace$type_z != null) {
               GuiWorkspace.v.put(hudrenderer$type_m.a, new GuiWorkspace.Type_z(hudrenderer$type_m.lAsDouble(), guiworkspace$type_z.hidden()));
            }
         }
      }
   }

   public static void IAsVoid(HudRenderer.Type_m arg0, boolean arg1) {
      mAsVoid(arg0, arg1, var0x -> LunexSolutions.CAsLunexSolutions().mAsF().TAsModule(var0x));
   }

   public static void mAsVoid(HudRenderer.Type_m arg0, boolean arg1, Function<String, Module> arg2) {
      arg0.xAsVoid(!arg1);
      if (arg1 && !arg0.a.equals("notifications")) {
         Module module = arg2.apply(
            arg0.a.equals("crosshair")
               ? "CustomCrosshair"
               : (arg0.a.equals("target") ? "TargetHUD" : (arg0.a.equals("staffs") ? "Staff List" : (arg0.a.equals("island") ? "Island Lyrics" : "HUD")))
         );
         if (module != null) {
            String s1 = arg0.a;

            String s = switch (s1) {
               case "watermark" -> "Watermark";
               case "info" -> "Info Panel";
               case "modules" -> "Module List";
               case "armor" -> "Armor";
               case "keybinds" -> "Keybinds";
               case "effects" -> "Potions";
               case "speed" -> "Speed";
               case "cooldowns" -> "Cooldowns";
               case "inventory" -> "Inventory";
               case "radar" -> "Radar";
               case "keystrokes" -> "Keystrokes";
               default -> "";
            };

            for (Setting setting : module.getSettings()) {
               if (setting.getName().equals(s) && setting instanceof BooleanSetting booleansetting) {
                  booleansetting.setValue(true);
               }
            }

            module.setEnabled(true);
         }
      }
   }

   public void lAsVoid() {
      HudElementRegistry.addLast(
         class_2960.method_60655("lunexsolutions", "hudoverlay"),
         (arg0, arg1) -> {
            class_310 class_310 = net.minecraft.class_310.method_1551();
            wAsVoid(arg0);
            if (class_310.field_1724 != null && !class_310.field_1690.field_1842 && !(class_310.field_1755 instanceof ClickGuiScreen)) {
               drawBuildWatermark(arg0);
            }

            if (class_310.field_1724 != null
               && !class_310.field_1690.field_1842
               && !ModuleSearchPanel.lAsBoolean(class_310.field_1755)
               && !(class_310.field_1755 instanceof HudEditorScreen)) {
               wAsVoid(arg0, false);
            }
         }
      );
      ClientLog.GenericVoidOps("HUD", "Registered {} lunex-styled movable elements; native fonts, saved placement and chat controls retained", S.size());
   }

   public static void EmptyActionMarker(class_310 arg0) {
      HUD hud = HUD.EAsHUD();
      if (arg0.field_1687 == null || arg0.field_1724 == null || hud == null || !hud.isOperational()) {
         JumpFX.fAsVoid();
      } else if (!arg0.method_1493() && arg0.field_1687.method_54719().method_54751()) {
         JumpFX.cAsVoid(
            arg0.field_1687, arg0.field_1724, arg0.field_1724.method_23317(), arg0.field_1724.method_23321(), arg0.field_1687.method_54719().method_54748()
         );
      } else {
         JumpFX.TextStyleHelper();
      }
   }

   private static List<class_1799> xAsList() {
      if (G == null) {
         G = List.of(
            new class_1799(class_1802.field_8805),
            new class_1799(class_1802.field_8058),
            new class_1799(class_1802.field_8348),
            new class_1799(class_1802.field_8285)
         );
      }

      return G;
   }

   public static void wAsVoid(class_332 arg0, boolean arg1) {
      fAsVoid(arg0, arg1, null, false);
   }

   public static void tAsVoid(class_332 arg0, HudRenderer.Type_m arg1, boolean arg2) {
      fAsVoid(arg0, true, arg1, arg2);
   }

   public static List<HudRenderer.Type_p> NAsList() {
      return u == GuiWorkspace.m ? L : List.of();
   }

   public static void EmptyActionMarker() {
      L = List.of();
   }

   public static void ChunkRegionHelper(class_332 arg0, HudRenderer.Type_m arg1, boolean arg2, boolean arg3) {
      if (arg3) {
         wAsVoid(arg0);
         wAsVoid(arg0, false);
         L = pAsList();
         u = GuiWorkspace.m;
      } else {
         tAsVoid(arg0, arg1, arg2);
      }
   }

   private static void fAsVoid(class_332 arg0, boolean arg1, HudRenderer.Type_m arg2, boolean arg3) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310.field_1724 != null || arg1) {
         ArrayList arraylist = arg1 ? new ArrayList() : null;
         if (arg1) {
            L = List.of();
         }

         long i = Obf_258fd3b6.RAsLong();
         HUD hud = HUD.EAsHUD();
         int j = class_310.method_22683().method_4486();
         int k = class_310.method_22683().method_4502();
         int l = !arg1 && TAsBoolean() ? 1 : 0;
         if (!arg1 && l != (R ? 1 : 0)) {
            R = l != 0;
            ClientLog.XVoidOps("HUD", l != 0 ? "Chat open; enabled overlays without content show samples" : "Chat closed; overlay samples removed");
         }

         List<ModuleKeyList.Type_x> list = Q.ModuleKeyList(
            ModuleNk.sAsList(LunexSolutions.CAsLunexSolutions().mAsF().NAsList(), LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7()),
            class_310.field_1772,
            TextDrawing.lAsInt(),
            BloomQuality.J,
            Ww::VAsInt
         );
         if ((arg1 || l != 0) && list.isEmpty()) {
            list = List.of(new ModuleKeyList.Type_x("Sprint", HudRenderer.VAsInt("Sprint")), new ModuleKeyList.Type_x("Fullbright", HudRenderer.VAsInt("Fullbright")));
         }

         HudRenderer.Type_m hudrenderer$type_m = QAsLp_Type_m("modules");
         double d0 = hudrenderer$type_m.BowChargeMath();
         int i1 = Math.max(1, (int)((k - 24) / d0 / 17.0));
         int j1 = Math.max(1, (list.size() + i1 - 1) / i1);
         int k1 = Math.max(20, list.stream().mapToInt(var0x -> MenuLogoLayout.xAsInt(var0x.width())).max().orElse(0));
         hudrenderer$type_m.v = j1 * k1 + (j1 - 1) * 8;
         hudrenderer$type_m.y = Math.max(20, Math.min(i1, list.size()) * 17);
         hudrenderer$type_m.d = Math.max(0.1, Math.min(2.5, Math.min((j - 16.0) / hudrenderer$type_m.v, (k - 16.0) / hudrenderer$type_m.y)));
         ArrayList<class_1799> arraylist1 = new ArrayList<>();
         if (class_310.field_1724 != null && hud != null) {
            for (class_1304 class_1304 : c) {
               if (class_1304 != class_1304.field_6173 && class_1304 != class_1304.field_6171 || hud.j.getValue()) {
                  class_1799 class_1799 = class_310.field_1724.method_6118(class_1304);
                  if (!class_1799.method_7960() || hud.W.getValue()) {
                     arraylist1.add(class_1799);
                  }
               }
            }

            if (hud.N.getValue()) {
               Collections.reverse(arraylist1);
            }
         }

         if ((arg1 || l != 0) && arraylist1.stream().allMatch(class_1799::method_7960)) {
            arraylist1.clear();
            arraylist1.addAll(xAsList());
            if (hud != null && hud.N.getValue()) {
               Collections.reverse(arraylist1);
            }
         }

         int j5 = hud != null && hud.q.pAsBoolean("Remaining") ? 46 : 26;
         int k5 = hud != null && !hud.q.pAsBoolean("Off") ? 37 : 27;
         int L5 = hud == null ? 5 : hud.d.getValue().intValue();
         int i6 = hud != null && hud.w.pAsBoolean("Vertical") ? 1 : 0;
         if (i6 != 0 && hud != null && !hud.q.pAsBoolean("Off")) {
            j5 += 38;
            k5 = 26;
         }

         int j6 = Math.max(1, arraylist1.size());
         QAsLp_Type_m("armor").v = 6 + (i6 != 0 ? j5 : j6 * (j5 + L5) - L5);
         QAsLp_Type_m("armor").y = 6 + (i6 != 0 ? j6 * (k5 + L5) - L5 : k5);
         String s = class_310.method_47599() + " fps";
         String s1 = class_310.field_1724 == null ? "Player" : SkinNameChanger.cAsString(class_310.field_1724.method_5667(), class_310.field_1724.method_5477().getString());
         s1 = HudRenderer.xAsString(s1, 130.0, 13.0);
         String s2 = !class_310.method_1496() && class_310.method_1558() != null ? class_310.method_1558().field_3761 : "singleplayer";
         s2 = HudRenderer.xAsString(s2, 154.0, 13.0);
         String s3 = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));
         QAsLp_Type_m("watermark").v = MenuLogoLayout.QAsInt(s1, s2, s, s3);
         QAsLp_Type_m("watermark").y = 42;
         String s4 = class_310.field_1724 == null
            ? "128.0, 64.0, -32.0"
            : String.format(
               Locale.ROOT, "%.1f, %.1f, %.1f", class_310.field_1724.method_23317(), class_310.field_1724.method_23318(), class_310.field_1724.method_23321()
            );
         QAsLp_Type_m("info").v = MenuLogoLayout.OAsInt(s4);
         int l1 = l != 0 && SharedRenderEffects.HAsLivingEntity() == null && (N == null || T.yAsDouble() < 0.01) ? 1 : 0;
         HashMap hashmap = new HashMap();

         for (String s5 : List.of("cooldowns", "staffs", "inventory", "radar")) {
            D7.Type_y Lj$type_y = HudRenderer.cAsLj_Type_y(s5, arg1);
            hashmap.put(s5, Lj$type_y);
            QAsLp_Type_m(s5).v = Lj$type_y.width();
            QAsLp_Type_m(s5).y = Lj$type_y.height();
         }

         if (hud != null) {
            QAsLp_Type_m("keystrokes").v = KeystrokesHud.uAsInt(hud);
            QAsLp_Type_m("keystrokes").y = KeystrokesHud.QAsInt(hud);
         }

         D7.Type_j Ww$type_j = HudRenderer.lAsWw_Type_j(arg1);
         D7.Type_j Ww$type_jx = HudRenderer.DAsWw_Type_j(arg1);
         int k6 = l != 0 && (class_310.field_1724 == null || class_310.field_1724.method_6026().isEmpty()) ? 1 : 0;
         if (k6 != 0) {
            Ww$type_jx = HudRenderer.DAsWw_Type_j(true);
         }

         QAsLp_Type_m("keybinds").v = Ww$type_j.width();
         QAsLp_Type_m("keybinds").y = Ww$type_j.height();
         QAsLp_Type_m("effects").v = Ww$type_jx.width();
         QAsLp_Type_m("effects").y = Ww$type_jx.height();
         Iterator iterator = S.iterator();

         while (true) {
            HudRenderer.Type_m hudrenderer$type_m1;
            boolean flag;
            label1025:
            while (true) {
               if (!iterator.hasNext()) {
                  if (arg1) {
                     L = List.copyOf(arraylist);
                     u = GuiWorkspace.m;
                  }

                  if (!arg1 && Boolean.getBoolean("lunex.debug")) {
                     int l6 = k - 15;

                     for (Entry entry : Obf_258fd3b6.gAsMap().entrySet()) {
                        String s8 = (String)entry.getKey() + " " + entry.getValue();
                        TextDrawing.EmptyActionMarker(arg0, s8, j - TextDrawing.nAsInt(s8) - 5, l6, AutoCloseableResource.e);
                        l6 -= 11;
                     }

                     for (Entry entry1 : Obf_258fd3b6.pAsMap().entrySet()) {
                        String s9 = String.format(Locale.ROOT, "%s %.2f Ms CPU", entry1.getKey(), entry1.getValue());
                        TextDrawing.EmptyActionMarker(arg0, s9, j - TextDrawing.nAsInt(s9) - 5, l6, AutoCloseableResource.e);
                        l6 -= 11;
                     }
                  }

                  Obf_258fd3b6.aAsVoid("HUD", i);
                  return;
               }

               hudrenderer$type_m1 = (HudRenderer.Type_m)iterator.next();
               hudrenderer$type_m1.PAsVoid(j, k);
               int i2 = hudrenderer$type_m1.PAsInt(j);
               int j2 = hudrenderer$type_m1.ZAsInt(k);
               flag = HAsBoolean(hudrenderer$type_m1);
               if ((arg1 ? Obf_e9a65e8b.oAsBoolean(flag, arg3, arg2 == hudrenderer$type_m1) : flag)
                  && (
                     arg1
                        || (!hudrenderer$type_m1.a.equals("modules") || !list.isEmpty()) && (!hudrenderer$type_m1.a.equals("armor") || XAsBoolean(arraylist1))
                  )
                  && (
                     arg1
                        || l != 0
                        || !hashmap.containsKey(hudrenderer$type_m1.a)
                        || HudRenderer.AAsBoolean(hudrenderer$type_m1.a, (D7.Type_y)hashmap.get(hudrenderer$type_m1.a))
                  )
                  && (
                     arg1
                        || k6 != 0
                        || !hudrenderer$type_m1.a.equals("effects")
                        || class_310.field_1724 != null && !class_310.field_1724.method_6026().isEmpty()
                  )) {
                  int k2 = arg1 || l != 0 && !IslandLyrics.tAsBoolean() ? 1 : 0;
                  if (arg1 || !hudrenderer$type_m1.a.equals("island") || k2 != 0 || IslandLyrics.tAsBoolean()) {
                     int l2 = !hudrenderer$type_m1.a.equals("notifications") && !hudrenderer$type_m1.a.equals("crosshair") ? 0 : 1;
                     if (l2 == 0 || arg1) {
                        hudrenderer$type_m1.uAsVoid(arg0, i2, j2);

                        try {
                           String s6 = hudrenderer$type_m1.a;
                           switch (s6) {
                              case "cooldowns":
                              case "staffs":
                              case "inventory":
                              case "radar":
                                 HudRenderer.XVoidOps(arg0, hudrenderer$type_m1.a, (D7.Type_y)hashmap.get(hudrenderer$type_m1.a), i2, j2, arg1);
                                 break label1025;
                              case "island":
                                 IslandLyrics islandlyrics = IslandLyrics.zAsIslandLyrics();
                                 if (islandlyrics == null) {
                                    break;
                                 }

                                 islandlyrics.WAsVoid(arg0, i2, j2, hudrenderer$type_m1.v, k2 != 0);
                                 break label1025;
                              case "keystrokes":
                                 if (hud == null) {
                                    break;
                                 }

                                 if (hud.wAsBoolean() && !(class_310.field_1755 instanceof ClickGuiScreen)) {
                                    hAsVoid(arg0, i2, j2, hudrenderer$type_m1.v, hudrenderer$type_m1.y);
                                 }

                                 KeystrokesHud.IAsVoid(arg0, hud, i2, j2, arg1);
                                 break label1025;
                              case "notifications":
                                 NotificationHud.xAsVoid(arg0, i2, j2);
                                 break label1025;
                              case "crosshair":
                                 CustomCrosshair.yAsVoid(arg0, i2 + hudrenderer$type_m1.v / 2, j2 + hudrenderer$type_m1.y / 2);
                                 break label1025;
                              case "watermark":
                                 if (!arg1 && !hud.RAsBoolean()) {
                                    break;
                                 }

                                 if (hud != null && hud.wAsBoolean() && !(class_310.field_1755 instanceof ClickGuiScreen)) {
                                    hAsVoid(arg0, i2, j2, hudrenderer$type_m1.v, hudrenderer$type_m1.y);
                                 }

                                 MenuLogoLayout.iAsVoid(arg0, i2, j2, hudrenderer$type_m1.v, s1, s2, s, s3);
                                 break label1025;
                              case "speed":
                                 MenuLogoLayout.zAsVoid(arg0, i2, j2, HudRenderer.l, arg1);
                                 break label1025;
                              case "info":
                                 if (!arg1 && !hud.zAsBoolean()) {
                                    break;
                                 }

                                 if (hud != null && hud.wAsBoolean() && !(class_310.field_1755 instanceof ClickGuiScreen)) {
                                    hAsVoid(arg0, i2, j2, hudrenderer$type_m1.v, hudrenderer$type_m1.y);
                                 }

                                 MenuLogoLayout.Obf_5819aee9(arg0, i2, j2, hudrenderer$type_m1.v, s4);
                                 break label1025;
                              case "modules":
                                 if (!arg1 && !hud.UAsBoolean()) {
                                    break;
                                 }

                                 int i3 = 0;

                                 for (; i3 < list.size(); i3++) {
                                    String s10 = list.get(i3).name();
                                    int i7 = i3 / i1;
                                    int j7 = i3 % i1;
                                    int k7 = i2 + hudrenderer$type_m1.vAsInt() / 2 > j / 2 ? 1 : 0;
                                    int l7 = k7 != 0
                                       ? i2 + hudrenderer$type_m1.v - i7 * (k1 + 8)
                                       : i2 + i7 * (k1 + 8) + MenuLogoLayout.xAsInt(list.get(i3).width());
                                    int i8 = list.get(i3).width();
                                    int j8 = MenuLogoLayout.xAsInt(i8);
                                    int k8 = l7 - j8;
                                    int L8 = j2 + j7 * 17;
                                    MenuLogoLayout.aAsVoid(arg0, s10, i8, l7, L8, k7 != 0);
                                    if (!arg1) {
                                       xAsVoid(
                                          hudrenderer$type_m1,
                                          new Obf_e9a65e8b.Type_p(
                                             i2 + (int)Math.floor((k8 - i2) * hudrenderer$type_m1.vAsDouble()),
                                             j2 + (int)Math.floor((L8 - j2) * hudrenderer$type_m1.vAsDouble()),
                                             (int)Math.ceil(j8 * hudrenderer$type_m1.vAsDouble()),
                                             (int)Math.ceil(17.0 * hudrenderer$type_m1.vAsDouble())
                                          )
                                       );
                                    }
                                 }

                                 if (arg1 && list.isEmpty()) {
                                    TextDrawing.EmptyActionMarker(arg0, "No active modules", i2 + 4, j2 + 5, AutoCloseableResource.e);
                                 }
                                 break label1025;
                              case "target":
                                 if (!arg1 && l1 == 0) {
                                    iAsVoid(arg0, i2, j2);
                                    break label1025;
                                 }

                                 mAsVoid(arg0, i2, j2);
                                 break label1025;
                              case "keybinds":
                              case "effects":
                                 D7.Type_j Ww$type_jxx = hudrenderer$type_m1.a.equals("keybinds") ? Ww$type_j : Ww$type_jx;
                                 int j3 = i2 + hudrenderer$type_m1.vAsInt() / 2 > j / 2 ? 1 : 0;
                                 if (hud != null && hud.wAsBoolean() && !(class_310.field_1755 instanceof ClickGuiScreen)) {
                                    for (Obf_e9a65e8b.Type_p Obf_e9a65e8b$type_p : HudRenderer.ModuleKeyList(Ww$type_jxx, i2, j2, j3 != 0)) {
                                       hAsVoid(arg0, Obf_e9a65e8b$type_p.x(), Obf_e9a65e8b$type_p.y(), Obf_e9a65e8b$type_p.width(), Obf_e9a65e8b$type_p.height());
                                    }
                                 }

                                 HudRenderer.XVoidOps(arg0, Ww$type_jxx, i2, j2, j3 != 0);
                                 if (arg1) {
                                    break label1025;
                                 }

                                 Iterator iterator1 = HudRenderer.ModuleKeyList(Ww$type_jxx, i2, j2, j3 != 0).iterator();

                                 while (true) {
                                    if (!iterator1.hasNext()) {
                                       break label1025;
                                    }

                                    Obf_e9a65e8b.Type_p Obf_e9a65e8b$type_p = (Obf_e9a65e8b.Type_p)iterator1.next();
                                    xAsVoid(
                                       hudrenderer$type_m1,
                                       new Obf_e9a65e8b.Type_p(
                                          i2 + (int)Math.floor((Obf_e9a65e8b$type_p.x() - i2) * hudrenderer$type_m1.vAsDouble()),
                                          j2 + (int)Math.floor((Obf_e9a65e8b$type_p.y() - j2) * hudrenderer$type_m1.vAsDouble()),
                                          (int)Math.ceil(Obf_e9a65e8b$type_p.width() * hudrenderer$type_m1.vAsDouble()),
                                          (int)Math.ceil(Obf_e9a65e8b$type_p.height() * hudrenderer$type_m1.vAsDouble())
                                       )
                                    );
                                 }
                              case "armor":
                                 if (!arg1 && !hud.BAsBoolean()) {
                                    break;
                                 }

                                 if (hud.F.getValue() && XAsBoolean(arraylist1)) {
                                    GuiTextureDrawing.AAsVoid(arg0, i2, j2, hudrenderer$type_m1.v, hudrenderer$type_m1.y, 6.0F, MenuLogoLayout.zAsInt());
                                    MenuLogoLayout.yAsVoid(arg0, i2, j2, hudrenderer$type_m1.v, hudrenderer$type_m1.y, 6);
                                 }

                                 for (int k3 = 0; k3 < arraylist1.size(); k3++) {
                                    class_1799 class_1799 = arraylist1.get(k3);
                                    int l3 = i2 + 3 + (i6 != 0 ? 0 : k3 * (j5 + L5));
                                    int i4 = j2 + 3 + (i6 != 0 ? k3 * (k5 + L5) : 0);
                                    if (!class_1799.method_7960()) {
                                       int j4 = i6 != 0 ? l3 : l3 + (j5 - 21) / 2;
                                       arg0.method_51448().pushMatrix();
                                       arg0.method_51448().translate(j4, i4).scale(1.3125F);
                                       arg0.method_51427(class_1799, 0, 0);
                                       arg0.method_51448().popMatrix();
                                       if (class_1799.method_7963()) {
                                          int k4 = Math.max(0, class_1799.method_7936() - class_1799.method_7919());
                                          double PDoubleOps = (double)k4 / Math.max(1, class_1799.method_7936());
                                          int l4 = Obf_fb0f88b2.xAsInt(-43434, -8790368, PDoubleOps);
                                          if (hud.e.getValue()) {
                                             GuiTextureDrawing.EmptyActionMarker(arg0, l3 + 2, i4 + 23, j5 - 4, 2, 1879048192);
                                             GuiTextureDrawing.EmptyActionMarker(arg0, l3 + 2, i4 + 23, (int)Math.round((j5 - 4) * PDoubleOps), 2, l4);
                                          }

                                          if (!hud.q.pAsBoolean("Off")) {
                                             String s7 = hud.q.pAsBoolean("Percent") ? (int)Math.ceil(PDoubleOps * 100.0) + "%" : Integer.toString(k4);
                                             int i5 = i6 != 0 ? l3 + 28 : l3 + (j5 - HudRenderer.WAsInt(s7, 10.4)) / 2;
                                             HudRenderer.fAsVoid(arg0, s7, i5, i4 + (i6 != 0 ? 7 : 28), 10.4, l4);
                                          }
                                       }
                                    }
                                 }
                              default:
                                 break label1025;
                           }
                        } finally {
                           hudrenderer$type_m1.IAsVoid(arg0);
                        }
                     }
                  }
               }
            }

            if (!arg1
               && (
                  hudrenderer$type_m1.a.equals("target")
                     ? l1 != 0
                     : !hudrenderer$type_m1.a.equals("modules") && !hudrenderer$type_m1.a.equals("keybinds") && !hudrenderer$type_m1.a.equals("effects")
               )) {
               xAsVoid(hudrenderer$type_m1, hudrenderer$type_m1.mAsD7_Type_p(j, k));
            }

            if (arg1) {
               arraylist.add(new HudRenderer.Type_p(hudrenderer$type_m1, hudrenderer$type_m1.mAsD7_Type_p(j, k)));
            }

            if (arg1 && !flag) {
               Obf_e9a65e8b.Type_p Obf_e9a65e8b$type_p = hudrenderer$type_m1.mAsD7_Type_p(j, k);
               GuiTextureDrawing.EmptyActionMarker(arg0, Obf_e9a65e8b$type_p.x(), Obf_e9a65e8b$type_p.y(), Obf_e9a65e8b$type_p.width(), Obf_e9a65e8b$type_p.height(), 1882207290);
            }
         }
      }
   }

   private static void hAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4) {
      Vector2f vector2f = arg0.method_51448().transformPosition(arg1, arg2, new Vector2f());
      BloomQuality.XVoidOps(
         Math.round(vector2f.x), Math.round(vector2f.y), Math.round(arg3 * arg0.method_51448().m00()), Math.round(arg4 * arg0.method_51448().m11())
      );
   }

   public static void UAsVoid() {
      N = null;
      PetMaterialCache.aAsVoid(1.0);
      i.aAsVoid(1.0);
      W = 1.0;
      U = 0L;
      T.aAsVoid(0.0);
      s.eAsVoid();
      m = 0L;
      b = 0.0F;
   }

   public static void mAsVoid(class_332 arg0, int arg1, int arg2) {
      sAsVoid(arg0, arg1, arg2, class_310.method_1551().field_1724, "Sample opponent", 14.0F, 20.0F, 2.0F, 6.0, 1.0, 0.7, 0.7, true);
   }

   private static void iAsVoid(class_332 arg0, int arg1, int arg2) {
      long i = Obf_258fd3b6.RAsLong();

      try {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         if (N != null && Aura.method_73183() != class_310.field_1687) {
            UAsVoid();
         }

         class_1309 class_1309 = SharedRenderEffects.HAsLivingEntity();
         if (class_1309 != null && class_1309 != N) {
            N = class_1309;
            ClientLog.XVoidOps(
               "TargetHUD",
               "Target {}: {} x {} blocks, portrait scale {} before HUD transform",
               class_1309.method_5864(),
               class_1309.method_17681(),
               class_1309.method_17682(),
               gAsFloat(class_1309.method_17681(), class_1309.method_17682())
            );
            s.eAsVoid();
            b = ScoreboardHealthResolver.UAsFloat(class_1309);
            m = System.nanoTime();
            double d0 = ScoreboardHealthResolver.jAsDouble(class_1309);
            HudRenderer.j.aAsVoid(d0);
            HudRenderer.i.aAsVoid(d0);
            W = d0;
            U = 0L;
         }

         long now = System.nanoTime();
         if (m != 0L) {
            s.sAsVoid((now - m) / 1.0E9);
         }

         m = now;
         float f = N == null ? 0.0F : ScoreboardHealthResolver.UAsFloat(N);
         if (N != null) {
            s.Obf_863015af(b - f, ThreadLocalRandom.current());
            b = f;
         }

         double PDoubleOps = T.bAsDouble(class_1309 == null ? 0.0 : 1.0, 200);
         if (N == null || PDoubleOps < 0.01) {
            if (class_1309 == null) {
               N = null;
               s.eAsVoid();
            }

            return;
         }

         HudRenderer.Type_m hudrenderer$type_m = QAsLp_Type_m("target");
         double d2 = 0.92 + 0.08 * PDoubleOps;
         xAsVoid(hudrenderer$type_m, vAsD7_Type_p(arg1, arg2, hudrenderer$type_m.vAsDouble(), d2, new Obf_e9a65e8b.Type_p(0, 0, 224, 72)));
         double d3 = Math.clamp(f / Math.max(1.0F, Aura.method_6063()), 0.0F, 1.0F);
         double VoidPredicate3 = PetMaterialCache.bAsDouble(d3, 220);
         sAsVoid(
            arg0,
            arg1,
            arg2,
            N,
            SkinNameChanger.cAsString(Aura.method_5667(), Aura.method_5477().getString()),
            Math.max(0.0F, f),
            Math.max(1.0F, Aura.method_6063()),
            Math.max(0.0F, Aura.method_6067()),
            class_310.field_1724 == null ? 0.0 : class_310.field_1724.method_5739(N),
            PDoubleOps,
            VoidPredicate3,
            rAsDouble(d3, VoidPredicate3, now),
            false
         );
      } finally {
         Obf_258fd3b6.aAsVoid("TargetHUD", i);
      }
   }

   private static double rAsDouble(double arg0, double arg2, long arg4) {
      if (arg0 < W) {
         i.aAsVoid(Math.max(i.yAsDouble(), arg2));
         U = arg4 + 400000000L;
      }

      W = arg0;
      double d0 = arg4 < U ? i.yAsDouble() : i.YAsDouble(arg0, 450, W2.Type_e.QUAD_OUT);
      return Math.max(d0, arg2);
   }

   public static Obf_e9a65e8b.Type_p vAsD7_Type_p(int arg0, int arg1, double arg2, double arg4, Obf_e9a65e8b.Type_p arg6) {
      double d0 = 112.0;
      double PDoubleOps = 36.0;
      double d2 = arg0 + (d0 + (arg6.x() - d0) * arg4) * arg2;
      double d3 = arg1 + (PDoubleOps + (arg6.y() - PDoubleOps) * arg4) * arg2;
      int i = (int)Math.floor(d2);
      int j = (int)Math.floor(d3);
      return new Obf_e9a65e8b.Type_p(i, j, (int)Math.ceil(d2 + arg6.width() * arg4 * arg2) - i, (int)Math.ceil(d3 + arg6.height() * arg4 * arg2) - j);
   }

   public static float gAsFloat(float arg0, float arg1) {
      return Float.isFinite(arg0) && Float.isFinite(arg1) && !(arg0 <= 0.0F) && !(arg1 <= 0.0F) ? Math.min(32.0F, 42.0F / Math.max(arg0, arg1)) : 0.0F;
   }

   private static void EmptyActionMarker(class_332 arg0, int arg1, int arg2, class_1309 arg3) {
      class_897 class_897 = class_310.method_1551().method_1561().method_3953(arg3);
      class_10017 class_10017 = class_897.method_62425(arg3, 1.0F);
      float f = gAsFloat(class_10017.field_53329, class_10017.field_53330);
      if (f <= 0.0F) {
         ClientLog.hAsVoid("TargetHUD", "Invalid portrait dimensions; using an icon until target state recovers", null);
         HudRenderer.aAsVoid(arg0, "user", arg1 + 10, arg2 + 10, 30, -5592406);
      } else {
         class_10017.field_61823.clear();
         class_10017.field_61821 = 0;
         if (class_10017 instanceof class_10042 class_10042) {
            class_10042.field_53446 = 180.0F;
            class_10042.field_53447 = 0.0F;
            class_10042.field_53448 = 0.0F;
         }

         class_8030 class_8030 = new class_8030(arg1, arg2, 50, 50).method_65185(arg0.method_51448());
         arg0.method_44379(arg1, arg2, arg1 + 50, arg2 + 50);

         try {
            arg0.method_70856(
               class_10017,
               f * arg0.method_51448().m00(),
               new Vector3f(0.0F, class_10017.field_53330 / 2.0F, 0.0F),
               new Quaternionf().rotateZ(3.1415927F),
               new Quaternionf(),
               class_8030.method_49620(),
               class_8030.method_49618(),
               class_8030.method_49621(),
               class_8030.method_49619()
            );
         } finally {
            arg0.method_44380();
         }
      }
   }

   private static void sAsVoid(
      class_332 arg0,
      int arg1,
      int arg2,
      class_1309 arg3,
      String arg4,
      float arg5,
      float arg6,
      float arg7,
      double arg8,
      double arg10,
      double arg12,
      double arg14,
      boolean arg16
   ) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      TargetHUD targethud = LunexSolutions.CAsLunexSolutions().mAsF().EAsModule(TargetHUD.class);
      short short1 = 224;
      byte AuraEffectDispatcher = 72;
      double d0 = 0.92 + 0.08 * arg10;
      arg0.method_51448().pushMatrix();
      arg0.method_51448().translate(arg1 + short1 / 2.0F, arg2 + AuraEffectDispatcher / 2.0F).scale((float)d0).translate(-arg1 - short1 / 2.0F, -arg2 - AuraEffectDispatcher / 2.0F);

      try {
         HUD hud = HUD.EAsHUD();
         if (hud != null && hud.wAsBoolean() && !(class_310.field_1755 instanceof ClickGuiScreen)) {
            hAsVoid(arg0, arg1, arg2, short1, AuraEffectDispatcher);
         }

         GuiTextureDrawing.AAsVoid(arg0, arg1, arg2, short1, AuraEffectDispatcher, 12.0F, Obf_fb0f88b2.pAsInt(-603321844, arg10));
         if (!arg16 && !s.tAsList().isEmpty()) {
            arg0.method_44379(arg1, arg2, arg1 + short1, arg2 + AuraEffectDispatcher);

            try {
               for (Obf_863015af.Type_v Obf_863015af$type_v : s.tAsList()) {
                  double PDoubleOps = Math.clamp(Obf_863015af$type_v.T / Obf_863015af$type_v.a, 0.0, 1.0);
                  double d2 = arg10 * (1.0 - PDoubleOps) * (Obf_863015af$type_v.p ? 1.0 : 0.72);
                  int k = Math.max(1, (int)Math.round(Obf_863015af$type_v.z * (1.0 - PDoubleOps * 0.35)));
                  int l = arg1 + 36 + (int)Math.round(Obf_863015af$type_v.U);
                  int i1 = arg2 + 36 + (int)Math.round(Obf_863015af$type_v.R);
                  int j1 = Obf_863015af$type_v.p ? AutoCloseableResource.w : -419430401;
                  GuiTextureDrawing.RAsVoid(arg0, l, i1, (int)Math.ceil(k * 1.125), Obf_fb0f88b2.pAsInt(j1, d2 * 0.22));
                  GuiTextureDrawing.RAsVoid(arg0, l, i1, Math.max(1, k / 2), Obf_fb0f88b2.pAsInt(j1, d2));
               }
            } finally {
               arg0.method_44380();
            }
         }

         if (arg3 instanceof class_742 class_742) {
            int l4 = Math.min(140, class_742.field_6235 * 16);
            arg0.method_51448().pushMatrix();
            float f = (float)Math.sin(class_742.field_6235 / 10.0 * 3.141592653589793 * 2.0) * 0.07F;
            arg0.method_51448().translate(arg1 + 36, arg2 + 36).rotate(f).translate(-arg1 - 36, -arg2 - 36);
            class_7532.method_44443(arg0, class_742.method_52814(), arg1 + 11, arg2 + 11, 50, Obf_fb0f88b2.pAsInt(-65536 | 255 - l4 << 8 | 255 - l4, arg10));
            arg0.method_51448().popMatrix();
         } else if (arg3 != null) {
            EmptyActionMarker(arg0, arg1 + 11, arg2 + 11, arg3);
         } else {
            HudRenderer.aAsVoid(arg0, "user", arg1 + 21, arg2 + 21, 30, Obf_fb0f88b2.pAsInt(-5592406, arg10));
         }

         int k4 = targethud != null && !targethud.S.pAsBoolean("Above") ? 0 : 1;
         int i5 = targethud != null && targethud.P.pAsBoolean("Above") ? 1 : 0;
         int j5 = arg1 + 72;
         int i = arg1 + short1 - 11;
         int k5 = i - j5;
         int j = arg2 + 10;
         int L5 = k4 != 0 ? j : j + 17 + 6 + 5 + 6;
         int i6 = k4 != 0 ? j + 19 + 6 : j;
         int j6 = i5 != 0 ? i6 + 5 + 6 : i6;
         int k6 = i5 != 0 ? i6 : i6 + 17 + 6;
         String s = String.format(Locale.ROOT, "%.1f", arg5);
         int k1 = i - HudRenderer.WAsInt(s, 16.0);
         HudRenderer.fAsVoid(arg0, s, k1, j6 - 1, 16.0, Obf_fb0f88b2.pAsInt(-1, arg10));
         int l1 = k1 - 13;
         int i2 = j6 + 3;
         arg0.method_52707(class_10799.field_56883, I, l1, i2, 9, 9, Obf_fb0f88b2.pAsInt(-1, arg10));
         arg0.method_52707(class_10799.field_56883, k, l1, i2, 9, 9, Obf_fb0f88b2.pAsInt(-1, arg10));
         int j2 = l1 - 6;
         if (arg7 > 0.0F) {
            String s1 = String.format(Locale.ROOT, "+%.1f", arg7);
            int k2 = l1 - 4 - HudRenderer.WAsInt(s1, 11.0);
            HudRenderer.fAsVoid(arg0, s1, k2, j6 + 3, 11.0, Obf_fb0f88b2.pAsInt(-11443, arg10));
            j2 = k2 - 6;
         }

         String s2 = HudRenderer.xAsString(arg4, Math.max(0, j2 - j5), 13.0);
         HudRenderer.fAsVoid(arg0, s2, j5, j6 + 1, 13.0, Obf_fb0f88b2.pAsInt(-1, arg10));
         double d3 = arg6 / (arg6 + Math.max(0.0F, arg7));
         GuiTextureDrawing.AAsVoid(arg0, j5, k6, k5, 5.0F, 2.0F, Obf_fb0f88b2.pAsInt(788529151, arg10));
         int l2 = (int)Math.round(k5 * Math.clamp(arg12, 0.0, 1.0) * d3);
         int i3 = (int)Math.round(k5 * Math.clamp(arg14, 0.0, 1.0) * d3);
         if (i3 > l2) {
            GuiTextureDrawing.AAsVoid(arg0, j5, k6, i3, 5.0F, 2.0F, Obf_fb0f88b2.pAsInt(-922746881, arg10));
         }

         if (l2 > 0) {
            RoundedShapePipeline.gAsVoid(
               arg0, j5, k6, l2, 5.0F, 2.0F, Obf_fb0f88b2.pAsInt(-3790808, arg10), Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(-3790808, -38050, (double)l2 / k5), arg10)
            );
         }

         if (arg7 > 0.0F) {
            int j3 = Math.min(k5 - l2, Math.round(k5 * arg7 / (arg6 + arg7)));
            if (j3 > 0) {
               GuiTextureDrawing.AAsVoid(arg0, j5 + l2, k6, j3, 5.0F, 2.0F, Obf_fb0f88b2.pAsInt(-11443, arg10));
            }
         }

         String s3 = String.format(Locale.ROOT, arg8 >= 100.0 ? "%.0fm" : "%.1fm", arg8);
         int k3 = Obf_fb0f88b2.pAsInt(-5592406, arg10);
         if (arg3 instanceof class_742) {
            int l3 = targethud != null && targethud.Z.pAsBoolean("Left") ? 1 : 0;
            int i4 = l3 != 0 ? j5 + 36 + 6 : j5;
            int j4 = l3 != 0 ? j5 : j5 + 72 + 6;
            RAsVoid(arg0, arg3, i4, L5, Arrays.copyOfRange(c, 0, 4), arg10);
            RAsVoid(arg0, arg3, j4, L5, Arrays.copyOfRange(c, 4, 6), arg10);
            HudRenderer.fAsVoid(arg0, s3, i - HudRenderer.WAsInt(s3, 11.0), L5 + 4, 11.0, k3);
         } else {
            HudRenderer.fAsVoid(arg0, s3, j5, L5 + 4, 11.0, k3);
         }
      } finally {
         arg0.method_51448().popMatrix();
      }
   }

   private static void RAsVoid(class_332 arg0, class_1309 arg1, int arg2, int arg3, class_1304[] arg4, double arg5) {
      for (int i = 0; i < arg4.length; i++) {
         class_1799 class_1799 = arg1.method_6118(arg4[i]);
         int j = arg2 + i * 18;
         if (class_1799.method_7960()) {
            GuiTextureDrawing.AAsVoid(arg0, j + 2, arg3 + 2, 12.0F, 12.0F, 3.0F, Obf_fb0f88b2.pAsInt(352321535, arg5));
         } else {
            if (arg5 > 0.5) {
               arg0.method_51427(class_1799, j, arg3);
            }

            if (class_1799.method_7963()) {
               double d0 = Math.clamp((double)(class_1799.method_7936() - class_1799.method_7919()) / Math.max(1, class_1799.method_7936()), 0.0, 1.0);
               GuiTextureDrawing.AAsVoid(arg0, j, arg3 + 17, 16.0F, 2.0F, 1.0F, Obf_fb0f88b2.pAsInt(-938208236, arg5));
               GuiTextureDrawing.AAsVoid(arg0, j, arg3 + 17, (int)Math.round(16.0 * d0), 2.0F, 1.0F, Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(-43434, -13710223, d0), arg5));
            }
         }
      }
   }

   public static final class Type_m {
      public final String a;
      public int v;
      public int y;
      private double d = 2.5;
      private final GuiWorkspace.Type_g z;

      Type_m(String arg1, int arg2, int arg3, double arg4, double arg6) {
         this.a = arg1;
         this.v = arg2;
         this.y = arg3;
         this.z = new GuiWorkspace.Type_g(arg4, arg6);
      }

      public double lAsDouble() {
         String s = this.a;

         return switch (s) {
            case "watermark" -> 0.55;
            case "keybinds", "modules", "info" -> 0.7;
            case "inventory" -> 0.7;
            default -> 1.0;
         };
      }

      public double BowChargeMath() {
         GuiWorkspace.Type_z guiworkspace$type_z = GuiWorkspace.v.get(this.a);
         return guiworkspace$type_z == null ? this.lAsDouble() : guiworkspace$type_z.scale();
      }

      public double vAsDouble() {
         return Math.min(this.d, this.BowChargeMath());
      }

      public void PAsVoid(int arg1, int arg2) {
         this.d = Math.max(0.1, Math.min(2.5, Math.min((double)Math.max(1, arg1) / this.v, (double)Math.max(1, arg2) / this.y)));
      }

      public Obf_e9a65e8b.Type_p mAsD7_Type_p(int arg1, int arg2) {
         if (this.a.equals("crosshair")) {
            int i = CustomCrosshair.JAsInt();
            return new Obf_e9a65e8b.Type_p(
               this.PAsInt(arg1) + (int)Math.round((this.v / 2.0 - i) * this.vAsDouble()),
               this.ZAsInt(arg2) + (int)Math.round((this.y / 2.0 - i) * this.vAsDouble()),
               (int)Math.ceil(i * 2 * this.vAsDouble()),
               (int)Math.ceil(i * 2 * this.vAsDouble())
            );
         } else {
            return new Obf_e9a65e8b.Type_p(
               this.PAsInt(arg1), this.ZAsInt(arg2), this.vAsInt(), this.a.equals("notifications") ? (int)Math.round(30.0 * this.vAsDouble()) : this.IntTableOps()
            );
         }
      }

      public Obf_e9a65e8b.Type_p hAsD7_Type_p(int arg1, int arg2) {
         return new Obf_e9a65e8b.Type_p(this.PAsInt(arg1), this.ZAsInt(arg2), this.vAsInt(), this.IntTableOps());
      }

      public void AAsVoid() {
         GuiWorkspace.B.remove(this.a);
         this.iAsVoid(this.lAsDouble());
      }

      public void ZAsVoid() {
         GuiWorkspace.B.remove(this.a);
         GuiWorkspace.v.remove(this.a);
      }

      public void DAsVoid() {
         GuiWorkspace.B.put(this.a, new GuiWorkspace.Type_g(0.5, 0.5));
      }

      public boolean EAsBoolean() {
         return GuiWorkspace.v.getOrDefault(this.a, HudRenderer.v).hidden();
      }

      public int vAsInt() {
         return (int)Math.round(this.v * this.vAsDouble());
      }

      public int IntTableOps() {
         return (int)Math.round(this.y * this.vAsDouble());
      }

      public void xAsVoid(boolean arg1) {
         GuiWorkspace.v.put(this.a, new GuiWorkspace.Type_z(this.BowChargeMath(), arg1));
      }

      public void iAsVoid(double arg1) {
         GuiWorkspace.v.put(this.a, new GuiWorkspace.Type_z(arg1, this.EAsBoolean()));
      }

      public void uAsVoid(class_332 arg1, int arg2, int arg3) {
         arg1.method_51448().pushMatrix();
         arg1.method_51448().translate(arg2, arg3).scale((float)this.vAsDouble()).translate(-arg2, -arg3);
      }

      public void IAsVoid(class_332 arg1) {
         arg1.method_51448().popMatrix();
      }

      public int PAsInt(int arg1) {
         return this.a.equals("crosshair") && !GuiWorkspace.B.containsKey(this.a)
            ? Math.max(0, arg1 / 2 - this.vAsInt() / 2)
            : (int)Math.round(GuiWorkspace.B.getOrDefault(this.a, this.z).x() * Math.max(0, arg1 - this.vAsInt()));
      }

      public int ZAsInt(int arg1) {
         return this.a.equals("crosshair") && !GuiWorkspace.B.containsKey(this.a)
            ? Math.max(0, arg1 / 2 - this.IntTableOps() / 2)
            : (int)Math.round(GuiWorkspace.B.getOrDefault(this.a, this.z).y() * Math.max(0, arg1 - this.IntTableOps()));
      }

      public void TextStyleHelper(int arg1, int arg2, int arg3, int arg4) {
         GuiWorkspace.B
            .put(this.a, new GuiWorkspace.Type_g((double)arg1 / Math.max(1, arg3 - this.vAsInt()), (double)arg2 / Math.max(1, arg4 - this.IntTableOps())));
      }
   }

   public record Type_p(HudRenderer.Type_m element, Obf_e9a65e8b.Type_p bounds) {
   }
}
