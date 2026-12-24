package com.larpclient;

import com.larpclient.module.HUD;
import com.larpclient.module.Module;
import com.larpclient.module.ModuleManager;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_10799;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_7923;

public final class FontTextRenderer {
   public static final int w = 32;
   public static final int u = 12;
   public static final int j = 13;
   public static final int f = -267645934;
   private static final Map<Module, Float> s = new IdentityHashMap<>();
   private static final Map<class_2960, Float> S = new HashMap<>();
   private static Object V;
   private static Object F;
   private static long B;
   private static long b;
   private static final Map<class_2960, FontTextRenderer.Type_x> Z = new HashMap<>();

   private FontTextRenderer() {
   }

   public static void KAsVoid() {
      s.clear();
      S.clear();
      Z.clear();
      F = null;
      V = null;
      b = 0L;
      B = 0L;
   }

   private static void tAsVoid() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (V != class_310.field_1687 || F != class_310.field_1724) {
         KAsVoid();
         V = class_310.field_1687;
         F = class_310.field_1724;
      }
   }

   public static int VAsInt(String arg0) {
      return WAsInt(arg0, 13.0);
   }

   public static int WAsInt(String arg0, double arg1) {
      return (int)Math.ceil(HudSdfAtlas.jAsFloat(arg0, arg1));
   }

   public static String xAsString(String arg0, double arg1, double arg3) {
      return HudSdfAtlas.bAsString(arg0, arg1, arg3);
   }

   public static int gAsInt(int arg0, int arg1) {
      return arg0 + arg1 + (int)Math.ceil(54.0);
   }

   public static int yAsInt(int arg0, int arg1, int arg2) {
      return 26 + (int)Math.ceil(16.799999999999997) + arg2 + arg0 + 48 + arg1;
   }

   public static float oAsFloat(float arg0, boolean arg1) {
      return vAsFloat(arg0, arg1, 0.016666666666666666);
   }

   public static float vAsFloat(float arg0, boolean arg1, double arg2) {
      double d0 = 1.0 - Math.pow(0.85, Math.clamp(arg2, 0.0, 0.25) * 60.0);
      return (float)(arg0 + ((arg1 ? 1 : 0) - arg0) * d0);
   }

   private static double YAsDouble(long arg0, long arg2) {
      return arg0 == 0L ? 0.016666666666666666 : Math.max(0L, arg2 - arg0) / 1.0E9;
   }

   public static String VAsString(int arg0, boolean arg1) {
      int i = Math.max(0, arg0 / 20);
      return arg1 ? "∞" : String.format(Locale.ROOT, "%d:%02d", i / 60, i % 60);
   }

   private static FontTextRenderer.Type_j wAsWw_Type_j(String arg0, List<FontTextRenderer.Type_x> arg1, boolean arg2) {
      int i = Math.max(168, VAsInt(arg0) + 28 + 24);
      double d0 = 48.0;

      for (FontTextRenderer.Type_x ww$type_x : arg1) {
         i = Math.max(i, ww$type_x.width());
         d0 += (arg2 ? 22 : 23) * ww$type_x.alpha();
      }

      return new FontTextRenderer.Type_j(arg0, List.copyOf(arg1), i, (int)Math.ceil(d0), arg2);
   }

   public static FontTextRenderer.Type_j lAsWw_Type_j(boolean arg0) {
      tAsVoid();
      long i = System.nanoTime();
      double d0 = YAsDouble(B, i);
      if (!arg0) {
         B = i;
      }

      ArrayList arraylist = new ArrayList();

      for (Module module : LarpClient.CAsLarpClient().mAsF().NAsList()) {
         HUD hud = HUD.EAsHUD();
         int j = module.getKeyBind() >= 0 && (module.isEnabled() || hud != null && hud.H.pAsBoolean("Always")) ? 1 : 0;
         float f = arg0 ? (j != 0 ? 1 : 0) : vAsFloat(s.getOrDefault(module, 0.0F), j != 0, d0);
         if (f < 0.05F && j == 0) {
            if (!arg0) {
               s.remove(module);
            }
         } else {
            if (!arg0) {
               s.put(module, f);
            }

            if (!(f <= 0.05F)) {
               String s = module.getDisplayName();
               String s1 = module.getKeyBind() < 0 ? "None" : KeybindNames.eAsString(module.getKeyBind()).toUpperCase(Locale.ROOT);
               arraylist.add(new FontTextRenderer.Type_x(s, s1, null, gAsInt(VAsInt(s), VAsInt(s1)), f));
            }
         }
      }

      if (arg0 && arraylist.isEmpty()) {
         arraylist.add(new FontTextRenderer.Type_x("Backtrack", "R", null, gAsInt(VAsInt("Backtrack"), VAsInt("R")), 1.0F));
         arraylist.add(new FontTextRenderer.Type_x("Speed", "V", null, gAsInt(VAsInt("Speed"), VAsInt("V")), 1.0F));
      }

      return wAsWw_Type_j("KeyBinds", arraylist, true);
   }

   public static FontTextRenderer.Type_j DAsWw_Type_j(boolean arg0) {
      tAsVoid();
      long i = System.nanoTime();
      double d0 = YAsDouble(b, i);
      if (!arg0) {
         b = i;
      }

      class_310 class_310 = net.minecraft.class_310.method_1551();
      ArrayList arraylist = new ArrayList();
      HashSet hashset = new HashSet();
      if (class_310.field_1724 != null) {
         for (class_1293 class_1293 : class_310.field_1724.method_6026()) {
            class_2960 class_2960 = class_7923.field_41174.method_10221((class_1291)class_1293.method_5579().comp_349());
            hashset.add(class_2960);
            float f = arg0 ? 1.0F : vAsFloat(S.getOrDefault(class_2960, 0.0F), true, d0);
            if (!arg0) {
               S.put(class_2960, f);
            }

            String s = ((class_1291)class_1293.method_5579().comp_349()).method_5560().getString()
               + (class_1293.method_5578() > 0 ? " " + (class_1293.method_5578() + 1) : "");
            String s1 = VAsString(class_1293.method_5584(), class_1293.method_48559());
            class_2960 class_2960x = class_2960.method_60655(class_2960.method_12836(), "mob_effect/" + class_2960.method_12832());
            FontTextRenderer.Type_x ww$type_x = new FontTextRenderer.Type_x(s, s1, class_2960x, yAsInt(VAsInt(s), VAsInt(s1), VAsInt(">")), f);
            arraylist.add(ww$type_x);
            if (!arg0) {
               Z.put(class_2960, ww$type_x);
            }
         }
      }

      if (!arg0) {
         Iterator iterator = S.entrySet().iterator();

         while (iterator.hasNext()) {
            Entry entry = (Entry)iterator.next();
            if (!hashset.contains(entry.getKey())) {
               float f1 = vAsFloat((Float)entry.getValue(), false, d0);
               if (f1 <= 0.05F) {
                  iterator.remove();
                  Z.remove(entry.getKey());
               } else {
                  entry.setValue(f1);
                  FontTextRenderer.Type_x ww$type_x = Z.get(entry.getKey());
                  if (ww$type_x != null) {
                     arraylist.add(new FontTextRenderer.Type_x(ww$type_x.label(), ww$type_x.value(), ww$type_x.icon(), ww$type_x.width(), f1));
                  }
               }
            }
         }
      }

      if (arg0 && arraylist.isEmpty()) {
         for (String[] astring : List.of(new String[]{"Speed 2", "0:45", "speed"}, new String[]{"Strength", "0:30", "strength"})) {
            arraylist.add(
               new FontTextRenderer.Type_x(
                  astring[0],
                  astring[1],
                  class_2960.method_60656("mob_effect/" + astring[2]),
                  yAsInt(VAsInt(astring[0]), VAsInt(astring[1]), VAsInt(">")),
                  1.0F
               )
            );
         }
      }

      arraylist.sort(Comparator.comparingInt(FontTextRenderer.Type_x::width).reversed());
      return wAsWw_Type_j("Potions", arraylist, false);
   }

   public static void aAsVoid(class_332 arg0, String arg1, double arg2, double arg4, int arg6) {
      fAsVoid(arg0, arg1, arg2, arg4, 13.0, arg6);
   }

   public static void fAsVoid(class_332 arg0, String arg1, double arg2, double arg4, double arg6, int arg8) {
      HudSdfAtlas.DAsVoid(arg0, arg1, arg2, arg4, arg6, arg8);
   }

   public static void sAsVoid(class_332 arg0, String arg1, int arg2, int arg3, int arg4, int arg5) {
      class_2960 class_2960 = net.minecraft.class_2960.method_60655("lunexsolutions", "textures/gui/larp/" + arg1 + ".png");
      arg0.method_25293(class_10799.field_56883, class_2960, arg2, arg3, 0.0F, 0.0F, arg4, arg4, 16, 16, 16, 16, AlphaScope.iAsInt(arg5));
   }

   public static void aAsVoid(class_332 arg0, String arg1, int arg2, int arg3, int arg4, int arg5) {
      if (!HudSdfAtlas.NAsBoolean(arg0, arg1, arg2, arg3, arg4, arg5)) {
         GuiIcons.aAsVoid(arg0, GuiIcons.PAsIdentifier(arg1), arg2, arg3, arg4, arg5);
      }
   }

   public static List<HudBounds.Type_p> KAsList(FontTextRenderer.Type_j arg0, int arg1, int arg2, boolean arg3) {
      ArrayList arraylist = new ArrayList();
      arraylist.add(new HudBounds.Type_p(arg1, arg2, arg0.width(), arg0.height()));
      double d0 = arg2 + 39;

      for (FontTextRenderer.Type_x ww$type_x : arg0.rows()) {
         int i = arg0.keys() ? 22 : 23;
         arraylist.add(new HudBounds.Type_p(arg1, (int)Math.floor(d0), arg0.width(), (int)Math.ceil(i * ww$type_x.alpha())));
         d0 += i * ww$type_x.alpha();
      }

      return arraylist;
   }

   public static void XAsVoid(class_332 arg0, FontTextRenderer.Type_j arg1, int arg2, int arg3, boolean arg4) {
      RenderLayerHelper.CAsVoid(arg0, arg2, arg3, arg1.width(), arg1.height(), arg1.title(), arg1.keys() ? "keyboard" : "flask-conical", true);
      List list = KAsList(arg1, arg2, arg3, arg4);

      for (int i = 0; i < arg1.rows().size(); i++) {
         FontTextRenderer.Type_x ww$type_x = arg1.rows().get(i);
         HudBounds.Type_p d7$type_p = (HudBounds.Type_p)list.get(i + 1);
         int j = d7$type_p.y();
         int k = d7$type_p.height();
         double d0 = ww$type_x.alpha();
         arg0.method_44379(arg2, j, arg2 + arg1.width(), j + k);

         try {
            double d1 = j + (k - 13) / 2.0;
            int l = arg2 + 12;
            if (!arg1.keys()) {
               arg0.method_52707(class_10799.field_56883, ww$type_x.icon(), l, j + (k - 15) / 2, 15, 15, ColorMath.pAsInt(-1, d0));
               l += 22;
            }

            int i1 = VAsInt(ww$type_x.value());
            int j1 = i1 + 12;
            int k1 = arg2 + arg1.width() - 12 - i1;
            int l1 = -1250068;
            if (arg1.keys()) {
               ModuleManager modulemanager = LarpClient.CAsLarpClient().mAsF();
               boolean flag = modulemanager.NAsList().stream().anyMatch(var1x -> var1x.isEnabled() && var1x.getDisplayName().equals(ww$type_x.label()));
               l1 = flag ? ShaderOverlayStyle.w : -1494422292;
               GuiTextureDrawing.AAsVoid(arg0, k1 - 6, j + (k - 17) / 2, j1, 17.0F, 4.0F, ColorMath.pAsInt(-1275068416, d0));
            }

            String s = xAsString(ww$type_x.label(), k1 - l - 14, 13.0);
            aAsVoid(arg0, s, l, d1, ColorMath.pAsInt(l1, d0));
            aAsVoid(arg0, ww$type_x.value(), k1, d1, ColorMath.pAsInt(-4671294, d0));
         } finally {
            arg0.method_44380();
         }
      }
   }

   public record Type_j(String title, List<FontTextRenderer.Type_x> rows, int width, int height, boolean keys) {
   }

   public record Type_x(String label, String value, class_2960 icon, int width, float alpha) {
   }
}
