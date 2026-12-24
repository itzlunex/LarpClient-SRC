package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClickGuiScreen;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.GuiIcons;
import lol.lunexsolutions.GuiTextureDrawing;
import lol.lunexsolutions.HudEditorScreen;
import lol.lunexsolutions.bd;
import lol.lunexsolutions.bg;
import lol.lunexsolutions.ov;
import lol.lunexsolutions.qg;
import lol.lunexsolutions.w2;
import lol.lunexsolutions.w3;
import lol.lunexsolutions.xm;
import lol.lunexsolutions.xt;
import java.util.Locale;
import net.minecraft.class_1041;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_11910;
import net.minecraft.class_156;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4184;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Matrix4f;

public final class WorldMenu extends Module {
   private static WorldMenu n;
   private final ModeSetting M = this.addSetting(
      new ModeSetting("Placement", "Pinned stays where you leave it and closes once you walk away; Follow moves along with you", "Pinned", "Pinned", "Follow")
   );
   private final NumberSetting k = this.addSetting(
      new NumberSetting("Close Distance", "A pinned menu closes once you are this many blocks from it", 15.0, 4.0, 48.0, 1.0)
   );
   private final NumberSetting P = this.addSetting(
      new NumberSetting("Menu Height", "Share of your view the menu fills when it opens in front of you, in percent", 50.0, 30.0, 90.0, 1.0)
   );
   private final NumberSetting Q = this.addSetting(new NumberSetting("Panel Size", "Height of the menu panel in blocks", 1.5, 0.5, 4.0, 0.1));
   private static final double c = 0.5;
   private static final double z = 16.0;
   private static final long l = 50000000L;
   private static final long b = 250L;
   private static final int A = 76;
   private static final int T = 6;
   private static final int C = 9;
   private static final int u = 16;
   private static final int e = 9;
   private static final int R = 16;
   private static final int D = 22;
   private ov.Type_v f;
   private Object N;
   private ClickGuiScreen X;
   private ClickGuiScreen p;
   private class_243 F;
   private boolean q;
   private double V;
   private double L;
   private int O;
   private double w;
   private double x;
   private long j;
   private int Y = -1;
   private WorldMenu.Type_d I;
   private final w2 t = new w2(0.0);
   private final w2 s = new w2(0.0);
   private double K = 1.0;
   private long o;

   public WorldMenu() {
      super("World Menu", "Opens the ClickGUI on a panel in the world while you keep playing", Category.RENDER, -1);
      n = this;
   }

   public static WorldMenu lAsWorldMenu() {
      return n;
   }

   @Override
   public String getDisplayName() {
      return "3D Click UI";
   }

   private boolean rAsBoolean() {
      class_310 class_310 = getMc();
      return this.isRuntimeActive() && class_310.field_1724 != null && class_310.field_1687 != null && class_310.field_1773.method_19418().method_19332();
   }

   private boolean PAsBoolean() {
      class_310 class_310 = getMc();
      return class_310.field_1755 == null && class_310.method_18506() == null && class_310.field_1729.method_1613();
   }

   private double oAsDouble(ClickGuiScreen arg1) {
      double[] adouble = arg1.TAsDoubleArray2();
      return this.Q.getValue() / Math.max(1.0, adouble[3] - adouble[1]);
   }

   private xt.Type_f xAsXt_Type_f(ClickGuiScreen arg1, ov.Type_v arg2) {
      class_4184 class_4184 = getMc().field_1773.method_19418();
      class_243 class_243 = class_4184.method_71156();
      return ov.AAsXt_Type_f(
         arg2,
         this.oAsDouble(arg1),
         arg1.field_22789 / 2.0,
         arg1.field_22790 / 2.0,
         class_243.field_1352,
         class_243.field_1351,
         class_243.field_1350,
         w3.pAsMatrix4f(new Matrix4f()),
         arg1.field_22789,
         arg1.field_22790
      );
   }

   private static double CAsDouble(ClickGuiScreen arg0, xt.Type_f arg1) {
      double[] adouble = arg0.TAsDoubleArray2();
      double[] adouble1 = arg1.bounds(adouble[0], adouble[1], adouble[2], adouble[3]);
      if (adouble1[0] == -10000.0) {
         return 0.0;
      } else {
         double d0 = w3.pAsFloat();
         double d1 = ((Integer)getMc().field_1690.method_41808().method_41753()).intValue();
         double d2 = d0 > 1.0 && d0 < 179.0 && d1 > 1.0 && d1 < 179.0 ? Math.tan(Math.toRadians(d0) / 2.0) / Math.tan(Math.toRadians(d1) / 2.0) : 1.0;
         return (adouble1[3] - adouble1[1]) / Math.max(1, arg0.field_22790) * d2;
      }
   }

   private double GAsDouble() {
      return this.M.pAsBoolean("Pinned") ? Math.clamp(this.k.getValue() - 1.0, 0.5, 16.0) : 16.0;
   }

   public static boolean gAsBoolean(ClickGuiScreen arg0) {
      if (n != null && n.isEnabled() && RecoveredRuntimeOperations.m2(68) == 1212072552) {
         WorldMenu worldmenu = n;
         return worldmenu != null && worldmenu.mAsBoolean(arg0);
      } else {
         return false;
      }
   }

   private boolean mAsBoolean(ClickGuiScreen arg1) {
      if (!this.rAsBoolean()) {
         return false;
      } else if (arg1 == this.X) {
         return true;
      } else if (arg1.QAsScreen() != null) {
         return false;
      } else {
         if (this.X != null) {
            this.iAsVoid("a new window replaced it");
         }

         this.p = null;
         this.X = arg1;
         this.KAsVoid();
         class_1041 class_1041 = getMc().method_22683();
         arg1.method_25423(class_1041.method_4486(), class_1041.method_4502());
         this.mAsVoid(arg1);
         return true;
      }
   }

   private void mAsVoid(ClickGuiScreen arg1) {
      class_4184 class_4184 = getMc().field_1773.method_19418();
      class_243 class_243 = class_4184.method_71156();
      ov.Type_v ov$type_v = ov.LAsOv_Type_v(
         class_243.field_1352, class_243.field_1351, class_243.field_1350, class_4184.method_19330(), class_4184.method_19329(), 1.0
      );
      double d0 = CAsDouble(arg1, this.xAsXt_Type_f(arg1, ov$type_v));
      double d1 = d0 > 0.0 ? Math.clamp(d0 / (this.P.getValue() / 100.0), 0.5, 16.0) : 2.0;
      this.f = ov.LAsOv_Type_v(class_243.field_1352, class_243.field_1351, class_243.field_1350, class_4184.method_19330(), class_4184.method_19329(), d1);
      this.N = getMc().field_1687;
      this.F = class_243;
      this.t.aAsVoid(1.0);
      this.K = 1.0;
      this.o = 0L;
      ClientLog.XAsVoid(
         "GUI",
         "World Menu opened in the world, {} blocks ahead, yaw {}, pitch {}, {}",
         OAsString(d1),
         Math.round(this.f.yaw()),
         Math.round(this.f.pitch()),
         this.M.pAsBoolean("Pinned") ? "closes beyond " + this.k.getValue().intValue() + " blocks" : "following"
      );
   }

   private double DAsDouble() {
      if (this.f == null) {
         return 0.0;
      } else {
         class_243 class_243 = getMc().field_1773.method_19418().method_71156();
         return this.f.distance(class_243.field_1352, class_243.field_1351, class_243.field_1350);
      }
   }

   private static String OAsString(double arg0) {
      return String.format(Locale.ROOT, "%.2f", arg0);
   }

   public static boolean dAsBoolean() {
      if (n != null && n.isEnabled() && RecoveredRuntimeOperations.m2(69) == 1924636543) {
         WorldMenu worldmenu = n;
         return worldmenu != null && worldmenu.X != null && worldmenu.rAsBoolean();
      } else {
         return false;
      }
   }

   public static boolean nAsBoolean() {
      if (n != null && n.isEnabled() && RecoveredRuntimeOperations.m2(70) == 2115194410) {
         WorldMenu worldmenu = n;
         if (worldmenu != null && worldmenu.X != null && worldmenu.rAsBoolean()) {
            ClientLog.XAsVoid("GUI", "World Menu closed with the menu key");
            worldmenu.X.method_25419();
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean QAsBoolean(ClickGuiScreen arg0) {
      if (n != null && n.isEnabled() && RecoveredRuntimeOperations.m2(71) == 328284493) {
         WorldMenu worldmenu = n;
         return worldmenu != null && worldmenu.hAsBoolean(arg0);
      } else {
         return false;
      }
   }

   private boolean hAsBoolean(ClickGuiScreen arg1) {
      if (arg1 != null && arg1 == this.X) {
         this.X = null;
         this.p = arg1;
         this.KAsVoid();
         arg1.method_25432();
         ClientLog.XAsVoid("GUI", "World Menu closing {} blocks away", OAsString(this.DAsDouble()));
         return true;
      } else {
         return false;
      }
   }

   private void iAsVoid(String arg1) {
      ClickGuiScreen clickguiscreen = this.X;
      this.X = this.p = null;
      this.KAsVoid();
      this.f = null;
      this.N = null;
      this.F = null;
      if (clickguiscreen != null) {
         ClientLog.XAsVoid("GUI", "World Menu removed its panel ({})", arg1);

         try {
            clickguiscreen.method_25432();
         } catch (RuntimeException runtimeexception) {
            ClientLog.oAsVoid("GUI", "World Menu window cleanup failed after {}: {}", arg1, runtimeexception.toString());
         }
      }
   }

   private void KAsVoid() {
      this.O = 0;
      this.I = null;
      this.q = false;
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(72) == 1556213198) {
         ClickGuiScreen clickguiscreen = this.X;
         if (clickguiscreen != null) {
            if (RecoveredRuntimeOperations.m4(this.rAsBoolean(), 0, 328764342) == 0 && this.N == getMc().field_1687) {
               clickguiscreen.method_25393();
               if (this.X == clickguiscreen && RecoveredRuntimeOperations.m4(this.M.pAsBoolean("Pinned"), 0, 1552183857) == 0 && this.I == null) {
                  double d0 = this.DAsDouble();
                  double d1;
                  if (RecoveredRuntimeOperations.m4((d1 = d0 - this.k.getValue()) == 0.0 ? 0 : (d1 < 0.0 ? -1 : 1), 0, 977642735) != 0) {
                     ClientLog.XAsVoid(
                        "GUI", "World Menu closed: you are {} blocks from it, past Close Distance {}", OAsString(d0), this.k.getValue().intValue()
                     );
                     clickguiscreen.method_25419();
                  }
               }
            } else {
               this.iAsVoid("left the level");
            }
         }
      }
   }

   public static void WAsVoid(class_332 arg0, float arg1) {
      if (n != null && n.isEnabled() && RecoveredRuntimeOperations.m2(73) == 1115613770) {
         WorldMenu worldmenu = n;
         if (worldmenu != null) {
            worldmenu.iAsVoid(arg0, arg1);
         }
      }
   }

   private void iAsVoid(class_332 arg1, float arg2) {
      this.q = false;
      ClickGuiScreen clickguiscreen = this.X != null ? this.X : this.p;
      if (clickguiscreen != null) {
         class_310 class_310 = getMc();
         if (!this.rAsBoolean() || this.f == null || this.N != class_310.field_1687) {
            this.iAsVoid(this.rAsBoolean() ? "left the level" : "unavailable");
         } else if (clickguiscreen == this.p && clickguiscreen.pAsBoolean()) {
            this.p = null;
         } else {
            if (clickguiscreen.field_22789 != arg1.method_51421() || clickguiscreen.field_22790 != arg1.method_51443()) {
               if (clickguiscreen != this.X) {
                  this.p = null;
                  return;
               }

               clickguiscreen.method_25423(arg1.method_51421(), arg1.method_51443());
               ClientLog.XAsVoid("GUI", "World Menu window laid out again at {}x{}", clickguiscreen.field_22789, clickguiscreen.field_22790);
            }

            if (!class_310.field_1690.field_1842 && !(class_310.field_1755 instanceof HudEditorScreen)) {
               class_243 class_243 = class_310.field_1773.method_19418().method_71156();
               if (this.M.pAsBoolean("Follow") && this.F != null && this.I == null) {
                  this.f = new ov.Type_v(
                     this.f.x() + class_243.field_1352 - this.F.field_1352,
                     this.f.y() + class_243.field_1351 - this.F.field_1351,
                     this.f.z() + class_243.field_1350 - this.F.field_1350,
                     this.f.yaw(),
                     this.f.pitch()
                  );
               }

               this.F = class_243;
               if (this.I != null) {
                  this.gAsVoid(clickguiscreen);
               }

               if (!this.f.faces(class_243.field_1352, class_243.field_1351, class_243.field_1350)) {
                  this.t.aAsVoid(0.0);
               } else {
                  xt.Type_f xt$type_f = this.xAsXt_Type_f(clickguiscreen, this.f);
                  double[] adouble = clickguiscreen.TAsDoubleArray2();
                  double[] adouble1 = xt$type_f.bounds(0.0, 0.0, clickguiscreen.field_22789, Math.max((double)clickguiscreen.field_22790, adouble[3] + 24.0));
                  if (!(adouble1[2] < 0.0)
                     && !(adouble1[3] < 0.0)
                     && !(adouble1[0] > clickguiscreen.field_22789)
                     && !(adouble1[1] > clickguiscreen.field_22790)) {
                     long i = System.nanoTime();
                     if (i - this.o >= 50000000L) {
                        this.o = i;
                        this.K = this.EAsDouble(clickguiscreen, class_243);
                     }

                     double d0 = this.t.bAsDouble(this.K, 160);
                     if (!(d0 < 0.01)) {
                        double[] adouble2 = xt$type_f.inverse(clickguiscreen.field_22789 / 2.0, clickguiscreen.field_22790 / 2.0);
                        int j = clickguiscreen == this.X && adouble2[0] != -10000.0 ? 1 : 0;
                        this.q = j != 0
                           && d0 > 0.5
                           && this.PAsBoolean()
                           && clickguiscreen.pAsBoolean(adouble2[0], adouble2[1])
                           && !this.RAsBoolean(clickguiscreen, adouble2, class_243);
                        if (this.q) {
                           this.V = adouble2[0];
                           this.L = adouble2[1];
                        }

                        if (j != 0 && this.O != 0 && this.I == null && (adouble2[0] != this.w || adouble2[1] != this.x)) {
                           class_11910 class_11910 = new class_11910(Integer.numberOfTrailingZeros(this.O), 0);
                           clickguiscreen.method_25403(new class_11909(adouble2[0], adouble2[1], class_11910), adouble2[0] - this.w, adouble2[1] - this.x);
                           this.w = adouble2[0];
                           this.x = adouble2[1];
                        }

                        int i1 = this.q || j != 0 && this.O != 0 ? 1 : 0;
                        int k = i1 != 0 ? (int)Math.floor(adouble2[0]) : -10000;
                        int l = i1 != 0 ? (int)Math.floor(adouble2[1]) : -10000;
                        arg1.method_71048();
                        xt.oAsVoid(arg1, xt$type_f, false, () -> {
                           arg1.method_71048();

                           try (qg qg = lol.lunexsolutions.qg.nAsQg(d0)) {
                              clickguiscreen.method_25394(arg1, k, l, arg2);
                           }
                        });
                        arg1.method_71048();
                     }
                  } else {
                     this.t.aAsVoid(0.0);
                  }
               }
            }
         }
      }
   }

   private boolean RAsBoolean(ClickGuiScreen arg1, double[] arg2, class_243 arg3) {
      class_239 class_239 = getMc().field_1765;
      if (class_239 != null && class_239.method_17783() != class_240.field_1333) {
         double d0 = this.oAsDouble(arg1);
         double[] adouble = this.f.point((arg2[0] - arg1.field_22789 / 2.0) * d0, (arg1.field_22790 / 2.0 - arg2[1]) * d0);
         return class_239.method_17784().method_1022(arg3) < new class_243(adouble[0], adouble[1], adouble[2]).method_1022(arg3);
      } else {
         return false;
      }
   }

   private void gAsVoid(ClickGuiScreen arg1) {
      class_4184 class_4184 = getMc().field_1773.method_19418();
      double[] adouble = ov.rAsDoubleArray2(w3.pAsMatrix4f(new Matrix4f()), arg1.field_22789 / 2.0, arg1.field_22790 / 2.0, arg1.field_22789, arg1.field_22790);
      if (adouble != null) {
         class_243 class_243 = class_4184.method_71156();
         this.f = ov.UAsOv_Type_v(class_243.field_1352, class_243.field_1351, class_243.field_1350, adouble, this.I.distance(), this.I.right(), this.I.up());
      }
   }

   private double EAsDouble(ClickGuiScreen arg1, class_243 arg2) {
      class_310 class_310 = getMc();
      double[] adouble = arg1.TAsDoubleArray2();
      double d0 = this.oAsDouble(arg1);
      double d1 = arg1.field_22789 / 2.0;
      double d2 = arg1.field_22790 / 2.0;
      double d3 = (adouble[0] + adouble[2]) / 2.0;
      double d4 = (adouble[1] + adouble[3]) / 2.0;
      double d5 = (adouble[2] - adouble[0]) * 0.4;
      double d6 = (adouble[3] - adouble[1]) * 0.4;
      double[][] adouble1 = new double[][]{{d3, d4}, {d3 - d5, d4 - d6}, {d3 + d5, d4 - d6}, {d3 - d5, d4 + d6}, {d3 + d5, d4 + d6}};
      int i = 0;

      for (double[] adouble2 : adouble1) {
         double[] adouble3 = this.f.point((adouble2[0] - d1) * d0, (d2 - adouble2[1]) * d0);
         class_243 class_243 = new class_243(adouble3[0], adouble3[1], adouble3[2]);
         class_3965 class_3965 = class_310.field_1687
            .method_17742(new class_3959(arg2, class_243, class_3960.field_23142, class_242.field_1348, class_310.field_1724));
         if (class_3965.method_17783() == class_240.field_1333 || class_3965.method_17784().method_1022(arg2) >= class_243.method_1022(arg2) - 0.05) {
            i++;
         }
      }

      return (double)i / adouble1.length;
   }

   public static boolean zAsBoolean(class_11910 arg0, int arg1) {
      if (n != null && n.isEnabled() && RecoveredRuntimeOperations.m2(74) == 427730139) {
         WorldMenu worldmenu = n;
         return worldmenu != null && worldmenu.AAsBoolean(arg0, arg1);
      } else {
         return false;
      }
   }

   private boolean AAsBoolean(class_11910 arg1, int arg2) {
      ClickGuiScreen clickguiscreen = this.X;
      int i = 1 << Math.clamp((long)arg1.comp_4801(), 0, 30);
      if (arg2 == 0) {
         if ((this.O & i) == 0) {
            return false;
         } else {
            this.O &= ~i;
            if (arg1.comp_4801() == 0) {
               this.kAsVoid();
            }

            if (clickguiscreen != null) {
               clickguiscreen.method_25406(new class_11909(this.w, this.x, arg1));
            }

            return getMc().field_1755 == null;
         }
      } else if (arg2 != 1 || clickguiscreen == null || !this.rAsBoolean() || !this.PAsBoolean()) {
         return false;
      } else if (!this.q) {
         if (clickguiscreen.rAsBoolean()) {
            clickguiscreen.bAsVoid();
            ClientLog.XAsVoid("GUI", "World Menu typing ended by a click in the world");
         }

         return false;
      } else {
         long j = class_156.method_658();
         int k = arg1.comp_4801() == this.Y && j - this.j < 250L ? 1 : 0;
         this.j = j;
         this.Y = arg1.comp_4801();
         this.O |= i;
         this.w = this.V;
         this.x = this.L;
         clickguiscreen.method_25402(new class_11909(this.V, this.L, arg1), k != 0);
         return true;
      }
   }

   public static boolean FAsBoolean() {
      if (n != null && n.isEnabled() && RecoveredRuntimeOperations.m2(75) == 425411828) {
         WorldMenu worldmenu = n;
         return worldmenu != null && worldmenu.X != null && (worldmenu.q || worldmenu.O != 0) && worldmenu.PAsBoolean();
      } else {
         return false;
      }
   }

   public static boolean lAsBoolean(double arg0) {
      if (n != null && n.isEnabled() && RecoveredRuntimeOperations.m2(76) == 1992205465) {
         WorldMenu worldmenu = n;
         return worldmenu != null && worldmenu.VAsBoolean(arg0);
      } else {
         return false;
      }
   }

   private boolean VAsBoolean(double arg1) {
      ClickGuiScreen clickguiscreen = this.X;
      if (clickguiscreen == null || !this.rAsBoolean() || !this.PAsBoolean()) {
         return false;
      } else if (this.I != null) {
         this.I = new WorldMenu.Type_d(Math.clamp(this.I.distance() * Math.pow(1.12, arg1), 0.5, this.GAsDouble()), this.I.right(), this.I.up());
         return true;
      } else if (!this.q) {
         return false;
      } else {
         clickguiscreen.method_25401(this.V, this.L, 0.0, arg1);
         return true;
      }
   }

   private boolean jAsBoolean(ClickGuiScreen arg1) {
      return arg1 != null && arg1 == this.X && this.rAsBoolean() && this.PAsBoolean() && arg1.rAsBoolean();
   }

   public static boolean IAsBoolean() {
      if (n != null && n.isEnabled() && RecoveredRuntimeOperations.m2(77) == 844733819) {
         WorldMenu worldmenu = n;
         return worldmenu != null && worldmenu.jAsBoolean(worldmenu.X);
      } else {
         return false;
      }
   }

   public static boolean JAsBoolean(int arg0, class_11908 arg1) {
      if (n != null && n.isEnabled() && RecoveredRuntimeOperations.m2(78) == 862422903) {
         WorldMenu worldmenu = n;
         if (worldmenu != null && arg0 != 0 && worldmenu.jAsBoolean(worldmenu.X)) {
            if (arg1.comp_4795() == 256) {
               worldmenu.X.iAsVoid();
               ClientLog.XAsVoid("GUI", "World Menu typing ended with Escape");
            } else {
               worldmenu.X.method_25404(arg1);
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean AAsBoolean(class_11905 arg0) {
      if (n != null && n.isEnabled() && RecoveredRuntimeOperations.m2(79) == 1983404193) {
         WorldMenu worldmenu = n;
         if (worldmenu != null && worldmenu.jAsBoolean(worldmenu.X)) {
            worldmenu.X.method_25400(arg0);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean IAsBoolean(ClickGuiScreen arg0) {
      if (n != null && n.isEnabled() && RecoveredRuntimeOperations.m2(80) == 1614128108) {
         WorldMenu worldmenu = n;
         return worldmenu != null && arg0 != null && (arg0 == worldmenu.X || arg0 == worldmenu.p) && worldmenu.rAsBoolean();
      } else {
         return false;
      }
   }

   private static int[] lAsIntArray(xm arg0) {
      return new int[]{arg0.left() + (arg0.width() - 76) / 2, arg0.top() + arg0.height() + 9, 76, 6};
   }

   private static boolean TAsBoolean(xm arg0, double arg1, double arg3) {
      int[] aint = lAsIntArray(arg0);
      return arg1 >= aint[0] - 16 && arg1 < aint[0] + aint[2] + 16 && arg3 >= aint[1] - 9 && arg3 < aint[1] + aint[3] + 9;
   }

   private static int[] dAsIntArray(xm arg0) {
      int[] aint = lAsIntArray(arg0);
      return new int[]{aint[0] + aint[2] + 22, aint[1] + aint[3] / 2 - 8, 16, 16};
   }

   private static boolean jAsBoolean(xm arg0, double arg1, double arg3) {
      int[] aint = dAsIntArray(arg0);
      return arg1 >= aint[0] - 4 && arg1 < aint[0] + aint[2] + 4 && arg3 >= aint[1] - 4 && arg3 < aint[1] + aint[3] + 4;
   }

   public static boolean IAsBoolean(xm arg0, double arg1, double arg3) {
      return TAsBoolean(arg0, arg1, arg3) || jAsBoolean(arg0, arg1, arg3);
   }

   public static void eAsVoid(class_332 arg0, ClickGuiScreen arg1, xm arg2, int arg3, int arg4) {
      if (n != null && n.isEnabled() && RecoveredRuntimeOperations.m2(81) == 1473124036) {
         WorldMenu worldmenu = n;
         if (worldmenu != null && IAsBoolean(arg1)) {
            worldmenu.nAsVoid(arg0, arg1, arg2, arg3, arg4);
         }
      }
   }

   private void nAsVoid(class_332 arg1, ClickGuiScreen arg2, xm arg3, int arg4, int arg5) {
      int i = arg2 == this.X ? 1 : 0;
      int j = i != 0 && this.I != null ? 1 : 0;
      int k = j != 0 || i != 0 && TAsBoolean(arg3, arg4, arg5) ? 1 : 0;
      double d0 = this.s.bAsDouble(k != 0 ? 1.0 : 0.0, 180);
      int[] aint = lAsIntArray(arg3);
      int l = aint[2] + (int)Math.round(18.0 * d0);
      int i1 = aint[0] - (l - aint[2]) / 2;
      int j1 = j != 0 ? bd.WAsInt(i1, bd.m) : bg.XAsInt(bd.u, 0.34 + 0.42 * d0);
      GuiTextureDrawing.AAsVoid(arg1, i1, aint[1], l, aint[3], aint[3] / 2, j1);
      int[] aint1 = dAsIntArray(arg3);
      int k1 = i != 0 && this.I == null && jAsBoolean(arg3, arg4, arg5) ? 1 : 0;
      GuiTextureDrawing.AAsVoid(arg1, aint1[0], aint1[1], aint1[2], aint1[3], aint1[2] / 2, k1 != 0 ? -1750963 : bg.XAsInt(bd.u, 0.16));
      GuiIcons.aAsVoid(arg1, GuiIcons.PAsIdentifier("x"), aint1[0] + 3, aint1[1] + 3, aint1[2] - 6, k1 != 0 ? -1 : bg.XAsInt(bd.u, 0.8));
   }

   public static boolean jAsBoolean(ClickGuiScreen arg0, double arg1, double arg3, int arg5, xm arg6) {
      if (n != null && n.isEnabled() && RecoveredRuntimeOperations.m2(82) == 214654299) {
         WorldMenu worldmenu = n;
         return worldmenu != null && worldmenu.ZAsBoolean(arg0, arg1, arg3, arg5, arg6);
      } else {
         return false;
      }
   }

   private boolean ZAsBoolean(ClickGuiScreen arg1, double arg2, double arg4, int arg6, xm arg7) {
      if (arg6 != 0 || arg1 != this.X || !this.rAsBoolean()) {
         return false;
      } else if (jAsBoolean(arg7, arg2, arg4)) {
         ClientLog.XAsVoid("GUI", "World Menu closed with its X");
         arg1.method_25419();
         return true;
      } else if (TAsBoolean(arg7, arg2, arg4) && this.q) {
         double d0 = this.oAsDouble(arg1);
         double d1 = (this.V - arg1.field_22789 / 2.0) * d0;
         double d2 = (arg1.field_22790 / 2.0 - this.L) * d0;
         double[] adouble = this.f.point(d1, d2);
         class_243 class_243 = getMc().field_1773.method_19418().method_71156();
         double d3 = new class_243(adouble[0], adouble[1], adouble[2]).method_1022(class_243);
         this.I = new WorldMenu.Type_d(Math.clamp(d3, 0.5, this.GAsDouble()), d1, d2);
         ClientLog.XAsVoid("GUI", "World Menu grabbed {} blocks away", OAsString(d3));
         return true;
      } else {
         return false;
      }
   }

   private void kAsVoid() {
      if (this.I != null) {
         this.I = null;
         ClientLog.XAsVoid(
            "GUI",
            "World Menu set down {} blocks away, yaw {}, pitch {}",
            OAsString(this.DAsDouble()),
            this.f == null ? 0L : Math.round(this.f.yaw()),
            this.f == null ? 0L : Math.round(this.f.pitch())
         );
      }
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(83) != 1135024671) {
         throw new AuthorizationChangedException();
      } else {
         ClientLog.XAsVoid(
            "GUI",
            "World Menu active: placement={}, close distance={}, height={}%, size={}",
            this.M.getValue(),
            this.k.getValue().intValue(),
            this.P.getValue().intValue(),
            this.Q.getValue()
         );
      }
   }

   @Override
   public void onDisable() {
      this.iAsVoid("turned off");
      this.t.aAsVoid(0.0);
   }

   private record Type_d(double distance, double right, double up) {
   }
}
