package com.larpclient;

import com.larpclient.module.HUD;
import com.larpclient.module.MCFriend;
import com.larpclient.module.StaffList;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1796;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_640;
import net.minecraft.class_7532;

public final class RenderLayerHelper {
   private static final List<String> e = List.of(
      "helper", "admin", "owner", "founder", "manager", "curator", "developer", "staff", "куратор", "админ", "хелпер", "помощн", "стаж", "владел", "разраб"
   );
   private static final String N = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡʏᴢ";
   private static final String m = "abcdefghijklmnopqrstuvwyz";
   private static final Pattern p = Pattern.compile("§.?");
   private static final Pattern Z = Pattern.compile("[^\\p{L}]+");
   private static final Map<String, Boolean> I = new ConcurrentHashMap<>();

   private RenderLayerHelper() {
   }

   public static boolean cAsBoolean(String arg0) {
      if (arg0.isBlank()) {
         return false;
      } else {
         if (I.size() > 1024) {
            I.clear();
         }

         return I.computeIfAbsent(arg0, RenderLayerHelper::SAsBoolean);
      }
   }

   private static boolean SAsBoolean(String arg0) {
      String s = Normalizer.normalize(p.matcher(arg0).replaceAll(""), Form.NFKC).toLowerCase(Locale.ROOT);
      StringBuilder stringbuilder = new StringBuilder(s.length());

      for (int i = 0; i < s.length(); i++) {
         int j = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡʏᴢ".indexOf(s.charAt(i));
         stringbuilder.append(j < 0 ? s.charAt(i) : "abcdefghijklmnopqrstuvwyz".charAt(j));
      }

      String s2 = stringbuilder.toString();
      if (e.stream().anyMatch(s2::contains)) {
         return true;
      } else {
         for (String s1 : Z.split(s2)) {
            if (s1.endsWith("mod")
               || s1.endsWith("мод")
               || s1.equals("mods")
               || s1.equals("dev")
               || s1.contains("moder") && !s1.contains("modern")
               || s1.contains("модер") && !s1.contains("модерн")) {
               return true;
            }
         }

         return false;
      }
   }

   public static double[] nAsDoubleArray2(double arg0, double arg2, double arg4, double arg6) {
      double d0 = Math.hypot(arg0, arg2);
      if (d0 > arg6) {
         return null;
      } else {
         double d1 = Math.atan2(arg2, arg0) - Math.toRadians(arg4 + 180.0);
         return new double[]{42.0 + d0 / arg6 * 24.0 * Math.cos(d1), 42.0 + d0 / arg6 * 24.0 * Math.sin(d1)};
      }
   }

   public static RenderLayerHelper.Type_y cAsLj_Type_y(String arg0, boolean arg1) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      HUD hud = HUD.EAsHUD();
      ArrayList arraylist = new ArrayList();
      switch (arg0) {
         case "cooldowns":
            if (class_310.field_1724 != null) {
               HashSet hashset = new HashSet();
               class_1796 class_1796 = class_310.field_1724.method_7357();

               for (int i = 0; i < class_310.field_1724.method_31548().method_5439(); i++) {
                  class_1799 class_1799 = class_310.field_1724.method_31548().method_5438(i);
                  if (!class_1799.method_7960()
                     && (hud == null || !hud.V.pAsBoolean("Combat") || RenderLayerHelper.Type_o.j.contains(class_1799.method_7909()))
                     && class_1796.method_7904(class_1799)
                     && hashset.add(class_1796.method_62836(class_1799))) {
                     arraylist.add(
                        new RenderLayerHelper.Type_r(
                           class_1799.method_7964().getString(),
                           String.format(Locale.ROOT, "%.1fs", class_1796.method_7905(class_1799, 0.0F) * 3.0F),
                           class_1799.method_7972(),
                           null,
                           -1250068
                        )
                     );
                  }
               }
            }

            if (arg1 && arraylist.isEmpty()) {
               arraylist.add(new RenderLayerHelper.Type_r("Ender Pearl", "1.8s", new class_1799(class_1802.field_8634), null, -1250068));
            }

            return YAsLj_Type_y("Cooldowns", "gauge", arraylist, 23);
         case "staffs":
            for (StaffList.Type_u stafflist$type_u : StaffList.kAsList()) {
               arraylist.add(
                  new RenderLayerHelper.Type_r(
                     stafflist$type_u.name(), stafflist$type_u.status().x, class_1799.field_8037, stafflist$type_u.info(), stafflist$type_u.status().i
                  )
               );
            }

            if (arg1 && arraylist.isEmpty()) {
               arraylist.add(new RenderLayerHelper.Type_r("Staff", "Online", class_1799.field_8037, null, -10551483));
            }

            if (arraylist.isEmpty()) {
               arraylist.add(new RenderLayerHelper.Type_r("No staff online", "", class_1799.field_8037, null, -7697772));
            }

            return YAsLj_Type_y("StaffList", "user", arraylist, 19);
         case "inventory":
            return new RenderLayerHelper.Type_y("Inventory", "panels-top-left", 250, hud != null && !hud.G.getValue() ? 90 : 120, List.of());
         case "radar":
            return new RenderLayerHelper.Type_y("Radar", "crosshair", 84, 84, List.of());
         default:
            throw new IllegalArgumentException(arg0);
      }
   }

   private static RenderLayerHelper.Type_y YAsLj_Type_y(String arg0, String arg1, List<RenderLayerHelper.Type_r> arg2, int arg3) {
      int i = 168;

      for (RenderLayerHelper.Type_r lj$type_r : arg2) {
         i = Math.max(i, Math.min(300, FontTextRenderer.WAsInt(lj$type_r.label(), 13.0) + FontTextRenderer.WAsInt(lj$type_r.value(), 13.0) + 64));
      }

      return new RenderLayerHelper.Type_y(arg0, arg1, i, 48 + arg2.size() * arg3, List.copyOf(arg2));
   }

   public static boolean AAsBoolean(String arg0, RenderLayerHelper.Type_y arg1) {
      return switch (arg0) {
         case "cooldowns" -> arg1 != null && !arg1.rows().isEmpty();
         default -> true;
      };
   }

   public static void CAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4, String arg5, String arg6, boolean arg7) {
      GuiTextureDrawing.AAsVoid(arg0, arg1, arg2, arg3, arg4, 12.0F, -603321844);
      if (arg7) {
         arg0.method_44379(arg1, arg2, arg1 + arg3, arg2 + 32);

         try {
            GuiTextureDrawing.AAsVoid(arg0, arg1, arg2, arg3, arg4, 12.0F, -267645934);
         } finally {
            arg0.method_44380();
         }
      }

      MenuLogoLayout.yAsVoid(arg0, arg1, arg2, arg3, arg4, 12);
      if (arg7) {
         RoundedShapePipeline.nAsVoid(arg0, arg1 + 2, arg2 + 32, arg3 - 4, 1.0F, 0.5F, 675036230);
         FontTextRenderer.fAsVoid(arg0, arg5, arg1 + 12, arg2 + 10, 13.0, -1250068);
         FontTextRenderer.aAsVoid(arg0, arg6, arg1 + arg3 - 26, arg2 + 9, 14, ShaderOverlayStyle.w);
      }
   }

   public static void XAsVoid(class_332 arg0, String arg1, RenderLayerHelper.Type_y arg2, int arg3, int arg4, boolean arg5) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      HUD hud = HUD.EAsHUD();
      switch (arg1) {
         case "inventory":
            int i = hud != null && !hud.G.getValue() ? 0 : 1;
            CAsVoid(arg0, arg3, arg4, arg2.width(), arg2.height(), arg2.title(), arg2.icon(), i != 0);
            int j = arg4 + (i != 0 ? 37 : 8);

            for (int l1 = 0; l1 < 27; l1++) {
               int k = arg3 + 8 + l1 % 9 * 26;
               int i2 = j + l1 / 9 * 26;
               GuiTextureDrawing.AAsVoid(arg0, k, i2, 25.0F, 25.0F, 2.0F, 676352089);
               class_1799 class_1799 = class_310.field_1724 == null ? net.minecraft.class_1799.field_8037 : class_310.field_1724.method_31548().method_5438(l1 + 9);
               if (arg5 && class_1799.method_7960() && l1 < 3) {
                  class_1799 = new class_1799(l1 == 0 ? class_1802.field_8634 : (l1 == 1 ? class_1802.field_8802 : class_1802.field_8463));
               }

               if (!class_1799.method_7960()) {
                  arg0.method_51427(class_1799, k + 5, i2 + 5);
                  arg0.method_51431(class_310.field_1772, class_1799, k + 5, i2 + 5);
               }
            }
            break;
         case "radar":
            CAsVoid(arg0, arg3, arg4, 84, 84, "", "", false);
            GuiTextureDrawing.CAsVoid(arg0, arg3 + 42, arg4 + 14, 1, 56, ColorMath.XAsInt(ShaderOverlayStyle.w, 0.23));
            GuiTextureDrawing.CAsVoid(arg0, arg3 + 14, arg4 + 42, 56, 1, ColorMath.XAsInt(ShaderOverlayStyle.w, 0.23));
            GuiTextureDrawing.RAsVoid(arg0, arg3 + 42, arg4 + 42, 2, ShaderOverlayStyle.w);
            double d0 = hud == null ? 47.0 : hud.p.getValue();
            if (class_310.field_1724 != null && class_310.field_1687 != null) {
               MCFriend mcfriend = LarpClient.CAsLarpClient().mAsF().EAsModule(MCFriend.class);

               for (class_1297 class_1297 : class_310.field_1687.method_18112()) {
                  boolean flag = class_1297 instanceof class_1657;
                  if (class_1297 != class_310.field_1724
                     && class_1297.method_5805()
                     && (flag || hud != null && hud.s.getValue() && class_1297 instanceof class_1308)) {
                     double[] adouble = nAsDoubleArray2(
                        class_1297.method_23317() - class_310.field_1724.method_23317(),
                        class_1297.method_23321() - class_310.field_1724.method_23321(),
                        class_310.field_1724.method_36454(),
                        d0
                     );
                     if (adouble != null) {
                        int j2 = !flag
                           ? -922768896
                           : (
                              class_1297 == SharedRenderEffects.HAsLivingEntity()
                                 ? -44462
                                 : (mcfriend != null && mcfriend.SAsBoolean(class_1297.method_5477().getString()) ? -10551483 : -335544321)
                           );
                        GuiTextureDrawing.RAsVoid(arg0, arg3 + (int)Math.round(adouble[0]), arg4 + (int)Math.round(adouble[1]), 2, j2);
                     }
                  }
               }
            }

            if (arg5) {
               GuiTextureDrawing.RAsVoid(arg0, arg3 + 54, arg4 + 29, 2, -335544321);
            }
            break;
         default:
            CAsVoid(arg0, arg3, arg4, arg2.width(), arg2.height(), arg2.title(), arg2.icon(), true);
            int l = arg1.equals("staffs") ? 19 : 23;
            int i1 = arg4 + 39;

            for (RenderLayerHelper.Type_r lj$type_r : arg2.rows()) {
               int j1 = arg3 + 12;
               if (!lj$type_r.item().method_7960()) {
                  arg0.method_51427(lj$type_r.item(), j1, i1 + 2);
                  j1 += 22;
               } else if (lj$type_r.player() != null && StaffList.FAsBoolean()) {
                  class_7532.method_52722(arg0, lj$type_r.player().method_52810(), j1, i1 + 2, 15);
                  j1 += 21;
               }

               int k1 = lj$type_r.value().isEmpty() ? 0 : FontTextRenderer.WAsInt(lj$type_r.value(), 13.0) + 8;
               FontTextRenderer.fAsVoid(
                  arg0,
                  FontTextRenderer.xAsString(lj$type_r.label(), arg3 + arg2.width() - 12 - k1 - j1, 13.0),
                  j1,
                  FontPreset.vAsDouble(i1, l, 13.0),
                  13.0,
                  lj$type_r.value().isEmpty() ? lj$type_r.tint() : -1250068
               );
               FontTextRenderer.fAsVoid(
                  arg0,
                  lj$type_r.value(),
                  arg3 + arg2.width() - 12 - FontTextRenderer.WAsInt(lj$type_r.value(), 13.0),
                  FontPreset.vAsDouble(i1, l, 13.0),
                  13.0,
                  lj$type_r.tint()
               );
               i1 += l;
            }
      }
   }

   private static final class Type_o {
      static final Set<class_1792> j = Set.of(class_1802.field_8634, class_1802.field_8233, class_1802.field_8463, class_1802.field_8367, class_1802.field_8255);
   }

   public record Type_r(String label, String value, class_1799 item, class_640 player, int tint) {
   }

   public record Type_y(String title, String icon, int width, int height, List<RenderLayerHelper.Type_r> rows) {
   }
}
