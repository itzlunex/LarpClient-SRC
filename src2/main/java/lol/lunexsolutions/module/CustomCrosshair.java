package lol.lunexsolutions.module;

import com.google.gson.JsonObject;
import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.CrosshairDrawingCodec;
import lol.lunexsolutions.CrosshairPreview;
import lol.lunexsolutions.CrosshairSettings;
import lol.lunexsolutions.CrosshairShape;
import lol.lunexsolutions.HudEditorScreen;
import lol.lunexsolutions.HudRenderer;
import lol.lunexsolutions.bd;
import lol.lunexsolutions.d7;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_408;
import net.minecraft.class_9779;

public final class CustomCrosshair extends Module {
   public static final String R = "Tung Tung";
   private static final Map<String, String> y = Map.of("6-7", "67", "Custom Image", "Tung Tung");
   private static CustomCrosshair m;
   private final ModeSetting B = this.addSetting(
      new ModeSetting("Style", "Crosshair geometry", "Star of David", Stream.concat(CrosshairShape.t.stream(), Stream.of("Tung Tung")).toArray(String[]::new)) {
         @Override
         public boolean acceptsValue(String arg1) {
            return CustomCrosshair.y.containsKey(arg1) || super.acceptsValue(arg1);
         }

         @Override
         public void setValue(String arg1) {
            super.setValue(CustomCrosshair.y.getOrDefault(arg1, arg1));
         }
      }
   );
   private final TextSetting c = this.addSetting(new TextSetting("Drawing", "Cells of the drawn crosshair", CrosshairDrawingCodec.O.eAsString()));
   private final NumberSetting G = this.addSetting(new NumberSetting("Size", "Shape radius; half the image width", 7.0, 2.0, 24.0, 1.0));
   private final NumberSetting V = this.addSetting(new NumberSetting("Thickness", "Line width", 1.0, 1.0, 5.0, 1.0));
   private final BooleanSetting H = this.addSetting(new BooleanSetting("Theme Color", "Follow the interface accent color", true));
   private final ColorSetting J = this.addSetting(new ColorSetting("Color", "Crosshair color and opacity", -16737281));
   private final BooleanSetting A = this.addSetting(new BooleanSetting("Outline", "Thin dark contour for bright and dark scenery", false));
   private final BooleanSetting e = this.addSetting(new BooleanSetting("Spin", "Continuously rotate the crosshair", true));
   private final NumberSetting i = this.addSetting(new NumberSetting("Spin Speed", "Degrees per second", 180.0, 30.0, 720.0, 15.0));
   private final BooleanSetting L = this.addSetting(new BooleanSetting("Click Spin", "Turn a quarter on each left click", false));
   private final NumberSetting o = this.addSetting(new NumberSetting("Click Spin Time", "Milliseconds per quarter turn", 350.0, 100.0, 1000.0, 25.0));
   private double s;
   private long F;
   private double P;
   private double u;
   private double I;
   private long r;
   private CrosshairSettings.Type_i S;
   private String Y;
   private CrosshairDrawingCodec T = CrosshairDrawingCodec.O;

   public CustomCrosshair() {
      super("CustomCrosshair", "Customize your crosshair", Category.RENDER, -1);
      m = this;
      this.i.visibleWhen(this.e::getValue);
      this.J.visibleWhen(() -> !this.H.getValue());
      this.o.visibleWhen(this.L::getValue);
      this.V.visibleWhen(() -> CrosshairShape.AAsBoolean(this.B.getValue()));
      this.A.visibleWhen(() -> !this.B.pAsBoolean("Tung Tung"));
      this.c.visibleWhen(() -> false);
      this.B.onChanged(arg0 -> ClientLog.GAsVoid("Crosshair", "Style selected: {}", arg0));
      this.e.onChanged(arg0 -> ClientLog.GAsVoid("Crosshair", "Spin {}", arg0 ? "enabled" : "disabled"));
      this.L.onChanged(arg1 -> {
         this.gAsVoid();
         ClientLog.GAsVoid("Crosshair", "Click Spin {}", arg1 ? "enabled" : "disabled");
      });
      HudElementRegistry.addLast(
         class_2960.method_60655("lunexsolutions", "customcrosshair"),
         (arg1, arg2) -> {
            class_310 class_310 = getMc();
            HudRenderer.wAsVoid(arg1);
            if (this.isOperational()
               && this.isInGame()
               && !class_310.field_1690.field_1842
               && class_310.field_1690.method_31044().method_31034()
               && (
                  class_310.field_1755 == null
                     || class_310.field_1755.getClass() == class_408.class
                     || class_310.field_1755 instanceof HudEditorScreen hudeditorscreen && hudeditorscreen.pAsBoolean()
               )) {
               HudRenderer.Type_m hudrenderer$type_m = HudRenderer.QAsLp_Type_m("crosshair");
               if (!hudrenderer$type_m.EAsBoolean()) {
                  hudrenderer$type_m.PAsVoid(class_310.method_22683().method_4486(), class_310.method_22683().method_4502());
                  hudrenderer$type_m.uAsVoid(
                     arg1, hudrenderer$type_m.PAsInt(class_310.method_22683().method_4486()), hudrenderer$type_m.ZAsInt(class_310.method_22683().method_4502())
                  );

                  try {
                     this.WAsVoid(
                        arg1,
                        hudrenderer$type_m.PAsInt(class_310.method_22683().method_4486()) + hudrenderer$type_m.v / 2,
                        hudrenderer$type_m.ZAsInt(class_310.method_22683().method_4502()) + hudrenderer$type_m.y / 2
                     );
                  } finally {
                     hudrenderer$type_m.IAsVoid(arg1);
                  }
               }
            }
         }
      );
   }

   public static void yAsVoid(class_332 arg0, int arg1, int arg2) {
      if (m != null) {
         m.KAsVoid(arg0, arg1, arg2, true);
      }
   }

   public static int JAsInt() {
      return m == null ? 10 : m.qAsInt(m.B.pAsBoolean("Tung Tung") ? m.S : null);
   }

   private int qAsInt(CrosshairSettings.Type_i arg1) {
      int i = this.G.getValue().intValue();
      return arg1 != null
         ? CrosshairPreview.hAsInt(arg1, i, this.e.getValue() || this.L.getValue())
         : CrosshairShape.nAsInt(this.B.getValue(), i, this.V.getValue().intValue(), this.A.getValue());
   }

   public List<Setting<?>> yAsList() {
      return List.of(this.B, this.c, this.G, this.V);
   }

   public List<Setting<?>> CAsList() {
      return List.of(this.H, this.J, this.A, this.e, this.i, this.L, this.o);
   }

   public boolean TAsBoolean() {
      return this.B.pAsBoolean("Tung Tung");
   }

   public boolean YAsBoolean() {
      return this.B.pAsBoolean("Draw Your Own");
   }

   public CrosshairDrawingCodec mAsXp() {
      String s = this.c.getValue();
      if (!s.equals(this.Y)) {
         this.Y = s;

         try {
            this.T = CrosshairDrawingCodec.dAsXp(s);
         } catch (IllegalArgumentException illegalargumentexception) {
            this.T = CrosshairDrawingCodec.O;
            ClientLog.oAsVoid("Crosshair", "Saved drawing is unreadable ({}); showing the default until it is edited", illegalargumentexception.getMessage());
         }
      }

      return this.T;
   }

   public void bAsVoid(int arg1, int arg2, boolean arg3) {
      CrosshairDrawingCodec crosshairdrawingcodec = this.mAsXp().qAsXp(arg1, arg2, arg3);
      if (crosshairdrawingcodec != this.T) {
         this.c.dAsVoid(crosshairdrawingcodec.eAsString());
      }
   }

   public void TAsVoid() {
      this.c.dAsVoid(CrosshairDrawingCodec.g.eAsString());
      ClientLog.GAsVoid("Crosshair", "Drawing cleared");
   }

   public static void aAsVoid(JsonObject arg0) {
      if (!arg0.has("Theme Color") && arg0.has("Color")) {
         try {
            int i = (int)((long)arg0.get("Color").getAsDouble());
            arg0.addProperty("Theme Color", i == -1381654 || i == bd.w);
         } catch (RuntimeException runtimeexception) {
         }
      }
   }

   private int gAsInt() {
      return this.H.getValue() ? bd.w | 0xFF000000 : this.J.getValue();
   }

   public int yAsInt() {
      return this.gAsInt() | 0xFF000000;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(302) != 2128160373) {
         throw new AuthorizationChangedException();
      } else {
         this.s = 0.0;
         this.gAsVoid();
      }
   }

   @Override
   public void onDisable() {
      this.s = 0.0;
      this.gAsVoid();
      this.S = null;
      CrosshairSettings.yAsVoid();
   }

   public static void MAsVoid(int arg0) {
      if (m != null && m.isEnabled() && RecoveredRuntimeOperations.m2(303) == 1085234238) {
         CustomCrosshair customcrosshair = m;
         if (arg0 == 0
            && customcrosshair != null
            && customcrosshair.isOperational()
            && customcrosshair.L.getValue()
            && getMc().field_1724 != null
            && getMc().field_1755 == null) {
            customcrosshair.qAsVoid(System.nanoTime());
         }
      }
   }

   private void gAsVoid() {
      this.P = this.u = this.I = 0.0;
      this.r = 0L;
   }

   private void qAsVoid(long arg1) {
      double d0 = this.o.getValue() / 1000.0;
      double d1 = this.r == 0L ? 1.0 : Math.clamp((arg1 - this.r) / 1.0E9 / d0, 0.0, 1.0);
      double d2 = this.TAsDouble(d1);
      double d3 = this.WAsDouble(d1);
      double d4 = Math.floor(d2 / 6.283185307179586) * 2.0 * 3.141592653589793;
      this.P = d2 - d4;
      this.u = this.u - d4 + 1.5707963267948966;
      this.I = d3;
      this.r = arg1;
   }

   private double TAsDouble(double arg1) {
      double d0 = this.o.getValue() / 1000.0;
      double d1 = arg1 * arg1;
      double d2 = d1 * arg1;
      return (2.0 * d2 - 3.0 * d1 + 1.0) * this.P + (d2 - 2.0 * d1 + arg1) * this.I * d0 + (3.0 * d1 - 2.0 * d2) * this.u;
   }

   private double WAsDouble(double arg1) {
      double d0 = this.o.getValue() / 1000.0;
      double d1 = arg1 * arg1;
      return ((6.0 * d1 - 6.0 * arg1) * this.P + (3.0 * d1 - 4.0 * arg1 + 1.0) * this.I * d0 + (6.0 * arg1 - 6.0 * d1) * this.u) / d0;
   }

   private double sAsDouble() {
      if (this.L.getValue() && this.r != 0L) {
         double d0 = Math.clamp((System.nanoTime() - this.r) / 1.0E9 / (this.o.getValue() / 1000.0), 0.0, 1.0);
         return this.TAsDouble(d0);
      } else {
         return this.u;
      }
   }

   private double OAsDouble() {
      long i = System.nanoTime();
      if (!this.e.getValue()) {
         this.s = 0.0;
         this.F = i;
         return 0.0;
      } else {
         double d0 = Math.clamp((i - this.F) / 1.0E9, 0.0, 0.1);
         this.F = i;
         this.s = (this.s + d0 * Math.toRadians(this.i.getValue())) % 6.283185307179586;
         return this.s;
      }
   }

   private void WAsVoid(class_332 arg1, int arg2, int arg3) {
      this.KAsVoid(arg1, arg2, arg3, false);
   }

   private void KAsVoid(class_332 arg1, int arg2, int arg3, boolean arg4) {
      class_310 class_310 = getMc();
      int i = this.G.getValue().intValue();
      int j = this.V.getValue().intValue();
      int k = this.gAsInt();
      CrosshairSettings.Type_i crosshairsettings$type_i = null;
      if (this.B.pAsBoolean("Tung Tung")) {
         double d0 = Math.hypot(arg1.method_51448().m00(), arg1.method_51448().m01()) * class_310.method_22683().method_4495();
         crosshairsettings$type_i = CrosshairSettings.dAsA0_Type_i((int)Math.ceil(2 * i * d0), arg4);
      }

      if (!arg4) {
         this.S = crosshairsettings$type_i;
      }

      if (!arg4 && k >>> 24 != 0) {
         HudRenderer.Type_m hudrenderer$type_m = HudRenderer.QAsLp_Type_m("crosshair");
         int l = this.qAsInt(crosshairsettings$type_i);
         HudRenderer.xAsVoid(
            hudrenderer$type_m,
            new d7.Type_p(
               hudrenderer$type_m.PAsInt(class_310.method_22683().method_4486())
                  + (int)Math.floor((hudrenderer$type_m.v / 2.0 - l) * hudrenderer$type_m.vAsDouble()),
               hudrenderer$type_m.ZAsInt(class_310.method_22683().method_4502())
                  + (int)Math.floor((hudrenderer$type_m.y / 2.0 - l) * hudrenderer$type_m.vAsDouble()),
               (int)Math.ceil(2 * l * hudrenderer$type_m.vAsDouble()),
               (int)Math.ceil(2 * l * hudrenderer$type_m.vAsDouble())
            )
         );
      }

      double d1 = this.OAsDouble() + this.sAsDouble();
      if (crosshairsettings$type_i != null) {
         CrosshairPreview.PAsVoid(arg1, arg2, arg3, crosshairsettings$type_i, i, k, d1);
      } else {
         CrosshairPreview.EAsVoid(
            arg1, arg2, arg3, this.B.pAsBoolean("Tung Tung") ? "Star of David" : this.B.getValue(), i, j, this.mAsXp(), k, this.A.getValue(), d1, arg4
         );
      }
   }

   public static boolean qAsBoolean() {
      return m != null && m.isEnabled() && RecoveredRuntimeOperations.m2(304) == 1801552998 ? m != null && m.isOperational() : false;
   }
}
