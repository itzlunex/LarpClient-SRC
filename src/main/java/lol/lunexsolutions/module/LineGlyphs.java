package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.EffectDrawBuffers;
import lol.lunexsolutions.GlyphAtlas;
import lol.lunexsolutions.bd;
import lol.lunexsolutions.bg;
import lol.lunexsolutions.mb;
import java.util.ArrayList;
import java.util.Random;
import net.minecraft.class_12075;
import net.minecraft.class_243;
import net.minecraft.class_4587;

public final class LineGlyphs extends Module {
   private static LineGlyphs P;
   private final NumberSetting h = this.addSetting(new NumberSetting("Count", "Active line glyphs", 70.0, 10.0, 200.0, 5.0));
   private final BooleanSetting m = this.addSetting(new BooleanSetting("Slow Speed", "Slow the segment growth", false));
   private final ModeSetting d = this.addSetting(new ModeSetting("Color", "Glyph palette", "Theme", "Theme", "Rainbow", "Single"));
   private final ArrayList<LineGlyphs.Type_x> x = new ArrayList<>();
   private final Random Q = new Random(40506L);
   private Object c;
   private Object G;
   private class_243 I;

   public LineGlyphs() {
      super("Line Glyphs", "Show animated angular lines around you", Category.VISUALS, -1);
      P = this;
   }

   public static LineGlyphs LAsLineGlyphs() {
      return P;
   }

   public void LAsVoid() {
      this.x.clear();
      this.c = this.G = null;
      this.I = null;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(354) != 1105153648) {
         throw new AuthorizationChangedException();
      } else {
         this.LAsVoid();
         ClientLog.GAsVoid("LineGlyphs", "Enabled; bounded world-fixed glyphs, count={}", this.h.getValue());
      }
   }

   @Override
   public void onDisable() {
      this.LAsVoid();
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(355) == 1925411311) {
         if (this.isRuntimeActive() && this.isInGame()) {
            class_243 class_243 = this.getPlayer().method_73189();
            double d0;
            if (this.c != getMc().field_1687
               || this.G != this.getPlayer()
               || this.I != null
                  && RecoveredRuntimeOperations.m4((d0 = class_243.method_1025(this.I) - 256.0) == 0.0 ? 0 : (d0 < 0.0 ? -1 : 1), 0, 464627024) == 0) {
               this.LAsVoid();
            }

            this.c = getMc().field_1687;
            this.G = this.getPlayer();
            this.I = class_243;
            double d1 = mb.dAsDouble();
            this.x.removeIf(var2xx -> var2xx.TAsBoolean(d1));
            int i = this.h.getValue().intValue();

            while (this.x.size() > i) {
               this.x.removeFirst();
            }

            for (int j = 0; j < 8 && this.x.size() < i; j++) {
               double d2 = ((Integer)getMc().field_1690.method_41808().method_41753()).intValue();
               double d3 = Math.toRadians(this.getPlayer().method_36454() + (this.Q.nextDouble() - 0.5) * d2 * 1.5);
               int k = this.Q.nextInt(6, 24);
               class_243 class_243x = new class_243(
                  (int)class_243.field_1352 - (int)(Math.sin(d3) * k),
                  (int)class_243.field_1351 + this.Q.nextInt(12),
                  (int)class_243.field_1350 + (int)(Math.cos(d3) * k)
               );
               this.x.add(new LineGlyphs.Type_x(class_243x, this.Q.nextInt(7, 13), d1, this.Q));
            }

            for (LineGlyphs.Type_x lineglyphs$type_x : this.x) {
               lineglyphs$type_x.NAsVoid(d1, this.m.getValue(), this.Q);
            }
         } else {
            this.LAsVoid();
         }
      }
   }

   public boolean xAsBoolean(double arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(356) == 2046198617) {
         if (this.isRuntimeActive() && this.isInGame() && this.c == getMc().field_1687) {
            int i = 0;

            for (LineGlyphs.Type_x lineglyphs$type_x : this.x) {
               double d0 = lineglyphs$type_x.uAsDouble(arg1);

               for (int j = 1; j < lineglyphs$type_x.L.size() && d0 > 0.0; j++) {
                  int k = this.vAsInt(i + j * 180, arg1, d0 * (0.25 + (j - 1.0) / lineglyphs$type_x.L.size() / 1.75));
                  int l = this.vAsInt(i + (j + 1) * 180, arg1, d0 * (0.25 + (double)j / lineglyphs$type_x.L.size() / 1.75));
                  if ((k | l) >>> 24 != 0 && lineglyphs$type_x.L.get(j - 1).method_1025(this.FAsVec3d(lineglyphs$type_x, j)) >= 1.0E-10) {
                     return true;
                  }
               }

               i++;
            }

            return false;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private class_243 FAsVec3d(LineGlyphs.Type_x arg1, int arg2) {
      class_243 class_243 = arg1.L.get(arg2);
      return arg2 == arg1.L.size() - 1
         ? arg1.L
            .get(arg2 - 1)
            .method_35590(class_243, Math.clamp(1.0 - (arg1.Y - mb.LAsFloat() * (this.m.getValue() ? 1 : 2)) / Math.max(1.0, (double)arg1.b), 0.0, 1.0))
         : class_243;
   }

   public void CAsVoid(class_4587 arg1, EffectDrawBuffers arg2, class_12075 arg3, double arg4, boolean arg6) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(357) == 2107427451 && this.isRuntimeActive() && this.c == getMc().field_1687) {
         GlyphAtlas glyphatlas = new GlyphAtlas(arg1, arg2, arg3);
         int i = 0;

         for (LineGlyphs.Type_x lineglyphs$type_x : this.x) {
            double d0 = lineglyphs$type_x.uAsDouble(arg4);
            double d1 = (0.15 + 2.85 * Math.clamp(1.0 - lineglyphs$type_x.o.method_1022(arg3.field_63078) / 20.0, 0.0, 1.0)) * 0.008;

            for (int j = 1; j < lineglyphs$type_x.L.size(); j++) {
               class_243 class_243 = lineglyphs$type_x.L.get(j - 1);
               class_243 class_243x = this.FAsVec3d(lineglyphs$type_x, j);
               int k = this.vAsInt(i + j * 180, arg4, d0 * (0.25 + (j - 1.0) / lineglyphs$type_x.L.size() / 1.75));
               int l = this.vAsInt(i + (j + 1) * 180, arg4, d0 * (0.25 + (double)j / lineglyphs$type_x.L.size() / 1.75));
               if (!arg6) {
                  glyphatlas.aAsVoid(class_243, class_243x, d1 * 3.0, bg.pAsInt(k, 0.35), bg.pAsInt(l, 0.35));
               }

               glyphatlas.aAsVoid(class_243, class_243x, d1, k, l);
               int i1 = bg.xAsInt(k, k & 0xFF000000 | 16777215, 0.28);
               int j1 = bg.xAsInt(l, l & 0xFF000000 | 16777215, j == lineglyphs$type_x.L.size() - 1 ? 0.6 : 0.35);
               glyphatlas.aAsVoid(class_243, class_243x, d1 * 0.42, i1, j1);
            }

            i++;
         }
      }
   }

   private int vAsInt(int arg1, double arg2, double arg4) {
      int i = this.d.pAsBoolean("Rainbow")
         ? bg.sAsInt((float)((arg2 * 0.1 + arg1 / 360.0) % 1.0), 1.0F, 1.0F)
         : (this.d.pAsBoolean("Single") ? bd.w : bg.xAsInt(bd.w, bd.Q, 0.5 + 0.5 * Math.sin(arg2 * 2.0 + arg1 * 0.02)));
      return bg.XAsInt(i, arg4);
   }

   private static final class Type_x {
      final class_243 o;
      final ArrayList<class_243> L = new ArrayList<>();
      final double l;
      int z;
      int Y;
      int b;
      int e;
      int V;
      double n = 0.0 / 0.0;

      Type_x(class_243 arg1, int arg2, double arg3, Random arg5) {
         this.o = arg1;
         this.z = arg2;
         this.l = arg3;
         this.L.add(arg1);
         this.e = arg5.nextInt(4) * 90;
         this.V = arg5.nextInt(-1, 2) * 90;
      }

      void NAsVoid(double arg1, boolean arg3, Random arg4) {
         if (this.z == 0) {
            if (Double.isNaN(this.n)) {
               this.n = arg1;
            }
         } else if (this.Y > 0) {
            this.Y = Math.max(0, this.Y - (arg3 ? 1 : 2));
         } else {
            int i = this.e;
            int j = this.V;

            for (int k = 0; k < 150 && Math.abs(this.V - j) != 90; k++) {
               this.V = arg4.nextInt(-2, 2) * 90;
            }

            for (int l = 0; l < 5 && Math.abs(this.e - i) != 90; l++) {
               this.e = arg4.nextInt(4) * 90;
            }

            this.Y = this.b = arg4.nextInt(3);
            int i1 = Math.max(1, this.Y);
            class_243 class_243 = this.L.getLast();
            this.L
               .add(
                  class_243.method_1031(
                     this.V == 0 ? Math.round(-Math.sin(Math.toRadians(this.e)) * i1) : 0.0,
                     Math.round(Math.sin(Math.toRadians(this.V)) * i1),
                     this.V == 0 ? Math.round(Math.cos(Math.toRadians(this.e)) * i1) : 0.0
                  )
               );
            this.z--;
         }
      }

      double uAsDouble(double arg1) {
         return Double.isNaN(this.n) ? Math.clamp((arg1 - this.l) / 0.6, 0.0, 1.0) : Math.clamp(1.0 - (arg1 - this.n) / 0.4, 0.0, 1.0);
      }

      boolean TAsBoolean(double arg1) {
         return !Double.isNaN(this.n) && arg1 - this.n >= 0.4 || arg1 - this.l > 5.0;
      }
   }
}
