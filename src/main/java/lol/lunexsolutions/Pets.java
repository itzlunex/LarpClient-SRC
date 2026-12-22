package lol.lunexsolutions;

import lol.lunexsolutions.module.BooleanSetting;
import lol.lunexsolutions.module.Category;
import lol.lunexsolutions.module.ColorSetting;
import lol.lunexsolutions.module.ModeSetting;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.NumberSetting;
import lol.lunexsolutions.module.Setting;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import net.minecraft.class_12075;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class Pets extends Module {
   private static Pets y;
   private final ModeSetting w = this.addSetting(
      new ModeSetting("Pet", "Companion style", "Tung Tung Tung Sahur", "Dragon", "Jellyfish", "Rune Orb", "Ghost", "Tung Tung Tung Sahur")
   );
   private final BooleanSetting O = this.addSetting(new BooleanSetting("Realism", "Detailed anatomy, natural finishes and reactive gaze", false));
   private final ModeSetting m = this.addSetting(
      new ModeSetting(
         "Realistic Pet", "Detailed companion style", "Tung Tung Tung Sahur", "Dragon", "Jellyfish", "Rune Orb", "Bee", "Ghost", "Tung Tung Tung Sahur"
      )
   );
   private final NumberSetting l = this.addSetting(new NumberSetting("Realistic Size", "Detailed companion size", 1.0, 0.5, 2.5, 0.05));
   private final NumberSetting N = this.addSetting(new NumberSetting("Size", "Pet size", 1.3, 0.5, 2.5, 0.05));
   private final ModeSetting q = this.addSetting(new ModeSetting("Position", "Where the companion follows", "Shoulder", "Shoulder", "Orbit", "Behind"));
   private final BooleanSetting R = this.addSetting(new BooleanSetting("Sparkle trail", "Sparks follow the companion", true));
   private final BooleanSetting a = this.addSetting(new BooleanSetting("In first person", "Show the companion in first person", true));
   private final BooleanSetting G = this.addSetting(new BooleanSetting("Speech bubbles", "Show notifications above an on-screen companion", true));
   private final ModeSetting X = this.addSetting(new ModeSetting("Color mode", "Realistic companion palette", "Natural", "Natural", "Theme", "Custom"));
   private final ColorSetting u = this.addSetting(new ColorSetting("Custom color", "Realistic companion glow", -1459895));
   private final Map<String, Pets.Type_t> Y = new LinkedHashMap<>();
   private Object U;
   private Object p;
   private class_243 J;
   private class_243 T = class_243.field_1353;
   private float j = 0.0F / 0.0F;
   private float K;
   private float Z;
   private double F;
   private double b;
   private double M;
   private double c;
   private double D;
   private double n;
   private double e = 6.5;
   private double W;
   private double x;
   private double S;
   private int h;
   private boolean B;
   private String v;
   private final ArrayDeque<Pets.Type_v> f = new ArrayDeque<>();
   private final ArrayDeque<Pets.Type_g> V = new ArrayDeque<>();
   private Pets.Type_g s;
   private long C;
   private long g;
   private Pets.Type_w z;
   private final Random A = new Random(1279349328L);
   private double r;

   public Pets() {
      super("Pets", "A local companion with reactive motion and speech bubbles", Category.RENDER, -1);
      y = this;
      this.w.visibleWhen(() -> !this.O.getValue());
      this.N.visibleWhen(() -> !this.O.getValue());
      this.m.visibleWhen(() -> this.O.getValue());
      this.l.visibleWhen(() -> this.O.getValue());
      this.Y.put("Dragon", new Pets.Type_t("Dragon", 50, "Scales", "Obsidian", "Gold"));
      this.Y.put("Jellyfish", new Pets.Type_t("Jellyfish", 70, "Glass", "Energy", "Crystal"));
      this.Y.put("Rune Orb", new Pets.Type_t("Rune Orb", 70, "Glass", "Crystal", "Obsidian"));
      this.Y.put("Ghost", new Pets.Type_t("Ghost", 50, "Wisp", "Silk", "Glass"));
      this.G.onChanged(arg1 -> {
         if (!arg1) {
            this.EAsVoid();
            this.V.clear();
            this.s = null;
         }
      });
      this.X.visibleWhen(() -> this.O.getValue() && !uAsBoolean(this.m.getValue()));
      this.u.visibleWhen(() -> this.X.isVisible() && this.X.pAsBoolean("Custom"));
   }

   public static Pets VAsPets() {
      return y;
   }

   public List<Setting<?>> lAsList() {
      return List.of(this.O, this.w, this.m, this.N, this.l);
   }

   public List<Setting<?>> WAsList() {
      return List.of(this.q, this.a, this.R, this.G);
   }

   public List<Setting<?>> FAsList() {
      ArrayList arraylist = new ArrayList<>(List.of(this.X, this.u));

      for (Pets.Type_t pets$type_t : this.Y.values()) {
         arraylist.addAll(List.of(pets$type_t.f, pets$type_t.a, pets$type_t.q));
      }

      return List.copyOf(arraylist);
   }

   public List<Setting<?>> LAsList() {
      ArrayList arraylist = new ArrayList();

      for (Pets.Type_t pets$type_t : this.Y.values()) {
         arraylist.addAll(List.of(pets$type_t.o, pets$type_t.s));
      }

      return List.copyOf(arraylist);
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.DAsVoid();
         ClientLog.XVoidOps("Pets", "Local companion activated: {}", this.w.getValue());
      }
   }

   @Override
   public void onDisable() {
      this.DAsVoid();
   }

   public void DAsVoid() {
      this.z = null;
      this.g = 0L;
      this.EAsVoid();
      this.U = this.p = null;
      this.J = null;
      this.T = class_243.field_1353;
      this.j = 0.0F / 0.0F;
      this.z = null;
      this.f.clear();
      this.V.clear();
      this.s = null;
      this.g = 0L;
      this.S = JDoubleOps.RDoubleOps();
      this.v = null;
      this.F = this.b = this.M = this.c = this.n = this.W = this.x = 0.0;
      this.D = 1.0;
      this.e = 6.5;
      this.h = 0;
      this.B = false;
      this.r = 0.0;
      this.A.setSeed(1279349328L);
   }

   private void EAsVoid() {
      Pets.Type_g pets$type_g = this.s;
      long i = this.C;
      List list = List.copyOf(this.V);
      this.s = null;
      this.V.clear();
      NotificationHud notificationhud = NotificationHud.GAsW8();
      if (pets$type_g != null) {
         long j = pets$type_g.duration - (System.nanoTime() - i) / 1000000L;
         if (j > 0L) {
            notificationhud.oAsVoid(pets$type_g.title, pets$type_g.text, pets$type_g.type, j);
         }
      }

      for (Object oG : list) {
         Pets.Type_g pets$type_g1 = (Pets.Type_g)oG;
         notificationhud.oAsVoid(pets$type_g1.title, pets$type_g1.text, pets$type_g1.type, pets$type_g1.duration);
      }
   }

   public void UAsVoid() {
      if (this.isEnabled() && true && this.isRuntimeActive()) {
         this.c = Math.max(this.c, 1.5);
         this.D = 0.0;
      }
   }

   public void pAsVoid(float arg1, class_12075 arg2) {
      if (this.isEnabled() && true) {
         this.z = null;
         if (this.isRuntimeActive() && this.isInGame()) {
            class_310 class_310 = getMc();
            boolean flag = this.O.getValue();
            String s = flag ? this.m.getValue() : this.w.getValue();
            boolean flag1 = uAsBoolean(s);
            if (this.U != class_310.field_1687 || this.p != class_310.field_1724 || !Objects.equals(this.v, s + ":" + flag)) {
               this.DAsVoid();
               this.U = class_310.field_1687;
               this.p = class_310.field_1724;
               this.v = s + ":" + flag;
               this.S = JDoubleOps.RDoubleOps();
            }

            double d0 = Math.clamp(JDoubleOps.RDoubleOps() - this.S, 0.0, 0.1);
            this.S = JDoubleOps.RDoubleOps();
            this.x += d0;
            double PDoubleOps = qAsDouble(s, flag ? this.l.getValue() : this.N.getValue());
            class_243 class_243 = class_310.field_1724.method_5836(arg1);
            class_243 class_243x = class_310.field_1724.method_18798();
            float f = (float)Math.toRadians(class_310.field_1724.method_5705(arg1));
            if (Float.isNaN(this.j)) {
               this.j = f;
            }

            if (class_243x.method_37267() * 20.0 > 1.0) {
               this.j = this.j + MAsFloat((float)Math.atan2(-class_243x.field_1352, class_243x.field_1350) - this.j) * (float)Math.min(1.0, d0 * 3.0);
            } else if ((class_310.field_1690.field_1904.method_1434() || class_310.field_1690.field_1886.method_1434()) && this.J != null) {
               class_243 class_243xx = this.J.method_1020(class_243);
               if (class_243xx.method_1033() < 6.0
                  && class_243xx.method_1033() > 0.001
                  && class_243xx.method_1029().method_1026(class_310.field_1724.method_5828(arg1)) > Math.cos(Math.toRadians(28.0))) {
                  this.j = this.j + MAsFloat(f - this.j) * (float)Math.min(1.0, d0 * 6.0);
               }
            }

            class_243 fwd = new class_243(-Math.sin(this.j), 0.0, Math.cos(this.j));
            class_243 right = new class_243(-fwd.field_1350, 0.0, fwd.field_1352);
            String arg48 = this.q.getValue();

            class_243 class_243xx = switch (arg48) {
               case "Orbit" -> class_243.method_1031(
                  Math.cos(this.x * 0.9) * 1.3 * PDoubleOps, -0.15 + Math.sin(this.x * 1.7) * 0.15, Math.sin(this.x * 0.9) * 1.3 * PDoubleOps
               );
               case "Behind" -> class_243.method_1019(fwd.method_1021(-1.4 * PDoubleOps)).method_1019(right.method_1021(0.35)).method_1031(0.0, -0.95, 0.0);
               default -> class_243.method_1019(fwd.method_1021(0.72 * PDoubleOps)).method_1019(right.method_1021(-0.35)).method_1031(0.0, 0.28 * PDoubleOps, 0.0);
            };
            class_3965 class_3965 = class_310.field_1687
               .method_17742(new class_3959(class_243, class_243xx, class_3960.field_17558, class_242.field_1348, class_310.field_1724));
            if (class_3965.method_17783() == class_240.field_1332) {
               class_243xx = class_3965.method_17784().method_1020(class_243xx.method_1020(class_243).method_1029().method_1021(0.3 * PDoubleOps));
            }

            if (this.J == null || this.J.method_1025(class_243xx) > 400.0) {
               this.J = class_243xx;
               this.T = class_243.field_1353;
               this.f.clear();
            }

            int j1 = class_310.field_1724.field_6235;
            if (!flag1 && j1 > this.h && j1 >= 6) {
               this.M = 1.0;
               this.T = this.T.method_1019(this.J.method_1020(class_243).method_1029().method_1021(2.5));
            }

            this.h = j1;
            this.M = Math.max(0.0, this.M - d0 * 1.6);
            this.c = Math.max(0.0, this.c - d0);
            if (class_310.field_1724.field_6252 && !this.B) {
               this.c = Math.max(this.c, 1.1);
               this.D = 0.0;
            }

            this.B = class_310.field_1724.field_6252;
            this.D = Math.min(1.0, this.D + d0 / 0.65);
            this.T = this.T.method_1019(class_243xx.method_1020(this.J).method_1021(26.0 * d0)).method_1021(Math.pow(0.004, d0));
            this.J = this.J.method_1019(this.T.method_1021(d0));
            double d2 = this.T.method_1033();
            float f1 = d2 > 0.6 ? (float)Math.atan2(-this.T.field_1352, this.T.field_1350) : this.j;
            this.K = this.K + MAsFloat(f1 - this.K) * (float)Math.min(1.0, d0 * 6.0);
            this.Z = this.Z + ((float)Math.clamp(-this.T.field_1351 * 0.35, -0.6, 0.6) - this.Z) * (float)Math.min(1.0, d0 * 5.0);
            class_243 class_243xxx = this.J
               .method_1031(0.0, Math.sin(this.x * 2.1) * 0.05 * PDoubleOps + (!flag1 && this.D < 1.0 ? Math.sin(this.D * 3.141592653589793) * 0.12 * PDoubleOps : 0.0), 0.0);
            class_243 class_243xxxx = (class_310.field_1765 != null && class_310.field_1765.method_17783() != class_240.field_1333
                  ? class_310.field_1765.method_17784()
                  : class_243.method_1019(class_310.field_1724.method_5828(arg1).method_1021(6.0)))
               .method_1020(class_243xxx);
            double d3 = MAsFloat((float)(Math.atan2(-class_243xxxx.field_1352, class_243xxxx.field_1350) - this.K));
            double VoidPredicate3 = -Math.atan2(class_243xxxx.field_1351, class_243xxxx.method_37267());
            int i = Math.abs(d3) < 1.6 ? 1 : 0;
            this.F = this.F + ((i != 0 ? Math.clamp(d3, -1.1, 1.1) : Math.sin(this.x * 0.6) * 0.35) - this.F) * (1.0 - Math.exp(-4.0 * d0));
            this.b = this.b + ((i != 0 ? Math.clamp(VoidPredicate3, -0.6, 0.6) : 0.0) - this.b) * (1.0 - Math.exp(-4.0 * d0));
            this.W = this.W + (Math.clamp((d2 - 2.5) / 3.0, 0.0, 1.0) - this.W) * Math.min(1.0, d0 * 3.0);
            this.e = this.e + (6.5 + Math.min(d2, 2.5) * 0.6 - this.W * 3.0 - this.e) * Math.min(1.0, d0 * 2.0);
            this.n = (this.n + d0 * this.e) % 6.283185307179586;
            double Obf_37bd83b7 = Math.sin(this.n) * (1.0 - this.W * 0.75) + this.W * 0.15;
            int j = class_310.field_1690.method_31044().method_31034() && !this.a.getValue() ? 0 : 1;
            if (j != 0) {
               if (flag1) {
                  SahurPetRenderer.bAsVoid();
               }

               Pets.Type_t pets$type_t = this.Y.getOrDefault(s, this.Y.get("Dragon"));
               int k;
               int l;
               double d6;
               if (flag1) {
                  k = -1;
                  l = AutoCloseableResource.w;
                  d6 = this.R.getValue() ? 0.5 : 0.0;
               } else if (flag) {
                  int i1 = switch (s) {
                     case "Dragon" -> -10976403;
                     case "Ghost" -> -1840922;
                     case "Jellyfish" -> -7288099;
                     case "Rune Orb" -> -4025601;
                     default -> -2116013;
                  };
                  k = i1;
                  String arg53 = this.X.getValue();

                  l = switch (arg53) {
                     case "Theme" -> AutoCloseableResource.w;
                     case "Custom" -> this.u.getValue();
                     default -> i1;
                  };
                  d6 = 0.6;
               } else {
                  k = pets$type_t.YAsInt();
                  l = pets$type_t.eAsInt();
                  d6 = pets$type_t.o.getValue() / 100.0;
               }

               this.f.removeIf(var1x -> this.x - var1x.birth > var1x.lifetime);
               if (this.R.getValue() && d0 > 0.0) {
                  this.r = this.r + d0 * (15.0 + Math.min(36.0, d2 * 18.0));

                  while (this.r >= 1.0) {
                     this.r--;
                     class_243 class_243xxxxx = class_243xxx.method_1031(
                        this.A.nextGaussian() * 0.06 * PDoubleOps, this.A.nextGaussian() * 0.06 * PDoubleOps, this.A.nextGaussian() * 0.06 * PDoubleOps
                     );
                     this.f.addLast(new Pets.Type_v(class_243xxxxx, this.x, 0.8 + this.A.nextDouble() * 0.8, 0.8 + this.A.nextDouble() * 0.8));

                     while (this.f.size() > 96) {
                        this.f.removeFirst();
                     }
                  }
               }

               if (!this.R.getValue()) {
                  this.f.clear();
                  this.r = 0.0;
               }

               class_3965 class_3965x = class_310.field_1687
                  .method_17742(
                     new class_3959(class_243xxx, class_243xxx.method_1031(0.0, -4.5, 0.0), class_3960.field_17558, class_242.field_1347, class_310.field_1724)
                  );
               class_243 class_243xxxxx = class_3965x.method_17783() == class_240.field_1332 ? class_3965x.method_17784().method_1031(0.0, 0.012, 0.0) : null;
               double d8 = class_243xxxxx == null ? 0.0 : Math.pow(Math.max(0.0, 1.0 - (class_243xxx.field_1351 - class_243xxxxx.field_1351) / 4.5), 2.0) * 0.4;
               Matrix4f matrix4f = new Matrix4f(XVoidOps.CAsMatrix4fc()).mul(XVoidOps.VAsMatrix4fc());
               Vector3f vector3f = new Quaternionf(arg2.field_63081).transform(new Vector3f(0.0F, 1.0F, 0.0F));
               lol.lunexsolutions.Obf_37bd83b7.Type_e Obf_37bd83b7$type_e = lol.lunexsolutions.Obf_37bd83b7.vAsD5_Type_e(
                  class_243xxx.method_1031(0.0, 0.32 * PDoubleOps, 0.0),
                  arg2.field_63078,
                  matrix4f,
                  vector3f,
                  class_310.method_22683().method_4486(),
                  class_310.method_22683().method_4502(),
                  false
               );
               if (Obf_37bd83b7$type_e != null) {
                  this.g = System.nanoTime();
               }

               double Obf_e9a65e8b = this.D < 1.0 ? (1.0 - Math.pow(1.0 - this.D, 3.0)) * 3.141592653589793 * 2.0 : 0.0;
               Quaternionf quaternionf = flag1 ? new Quaternionf().rotationY(-this.K) : new Quaternionf().rotationY((float)(-this.K + Obf_e9a65e8b)).rotateX(this.Z);
               this.z = new Pets.Type_w(
                  s,
                  pets$type_t.f.getValue(),
                  flag,
                  class_243xxx,
                  arg2.field_63078.method_1020(class_243xxx).method_1029(),
                  quaternionf,
                  PDoubleOps,
                  this.x,
                  d2,
                  Obf_37bd83b7,
                  this.F,
                  this.b,
                  Math.max(this.c, this.M),
                  k,
                  l,
                  d6,
                  class_243xxxxx,
                  d8,
                  List.copyOf(this.f),
                  Obf_37bd83b7$type_e
               );
            }
         }
      }
   }

   private static float MAsFloat(float arg0) {
      return (float)Math.atan2(Math.sin(arg0), Math.cos(arg0));
   }

   public static double qAsDouble(String arg0, double arg1) {
      return arg1 * (arg0.equals("Tung Tung Tung Sahur") ? 1.2 : 1.0);
   }

   static boolean uAsBoolean(String arg0) {
      return arg0.equals("Tung Tung Tung Sahur");
   }

   public boolean TAsBoolean() {
      return this.isEnabled() && true ? this.z != null && this.z.glowStrength > 0.0 : false;
   }

   public void JDoubleOps(EffectGeometryRenderer arg1, boolean arg2) {
      if (this.isEnabled() && true) {
         Pets.Type_w pets$type_w = this.z;
         if (pets$type_w != null && (!arg2 || !(pets$type_w.glowStrength <= 0.0))) {
            if (!arg2 && pets$type_w.shadow != null) {
               arg1.oAsVoid(pets$type_w.shadow, 0.18 * pets$type_w.scale, 0.16 * pets$type_w.scale, Obf_fb0f88b2.Obf_fb0f88b2(-16777216, pets$type_w.shadowAlpha));
            }

            lol.lunexsolutions.PetStyleRenderer.jAsVoid(arg1, pets$type_w, arg2);

            for (Pets.Type_v pets$type_v : pets$type_w.sparks) {
               double d0 = Math.clamp(1.0 - (pets$type_w.time - pets$type_v.birth) / pets$type_v.lifetime, 0.0, 1.0);
               arg1.QuaternionDoubleMath(
                  pets$type_v.point.field_1352,
                  pets$type_v.point.field_1351 + 0.08 * (1.0 - d0),
                  pets$type_v.point.field_1350,
                  0.035 * pets$type_w.scale * d0 * pets$type_v.scale,
                  pets$type_w.time,
                  Obf_fb0f88b2.Obf_fb0f88b2(pets$type_w.glow, d0 * d0 * pets$type_w.glowStrength)
               );
            }
         }
      }
   }

   public boolean sAsBoolean(String arg1, String arg2, NotificationHud.Type_u arg3, long arg4) {
      if (this.isEnabled() && true) {
         int i = switch (arg3) {
            case WARNING -> -996986;
            case DANGER -> -1415819;
            default -> AutoCloseableResource.w;
         };
         if (this.isRuntimeActive()
            && SharedRenderEffects.RAsBoolean()
            && !getMc().field_1690.field_1842
            && !(getMc().field_1755 instanceof ClickGuiScreen)
            && this.G.getValue()
            && this.z != null
            && this.z.label != null
            && System.nanoTime() - this.g <= 250000000L) {
            this.V.removeIf(var1xx -> var1xx.title.equals(arg1));
            if (this.s != null && this.s.title.equals(arg1)) {
               this.s = null;
            }

            this.V.addLast(new Pets.Type_g(arg1, arg2 == null ? "" : arg2, i, Math.max(0L, arg4), arg3));

            while (this.V.size() > 4) {
               this.V.removeFirst();
            }

            this.c = Math.max(this.c, 0.6);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void IAsVoid(String arg1) {
      this.V.removeIf(var1xx -> var1xx.title.equals(arg1));
      if (this.s != null && this.s.title.equals(arg1)) {
         this.s = null;
      }
   }

   public void XVoidOps(class_332 arg1) {
      if (this.isEnabled() && true) {
         Pets.Type_w pets$type_w = this.z;
         if (this.isRuntimeActive() && this.G.getValue() && pets$type_w != null && pets$type_w.label != null) {
            long i = System.nanoTime();
            if (this.s != null && (i - this.C) / 1000000L > this.s.duration + 220L) {
               this.s = null;
            }

            if (this.s == null && !this.V.isEmpty()) {
               this.s = this.V.removeFirst();
               this.C = i;
            }

            if (this.s != null) {
               double d0 = (i - this.C) / 1000000.0;
               double PDoubleOps = Math.clamp(d0 / 120.0, 0.0, 1.0) * (1.0 - Math.clamp((d0 - this.s.duration) / 220.0, 0.0, 1.0));
               double d2 = Math.clamp(d0 / 220.0, 0.0, 1.0);
               double d3 = 1.0 + 2.70158 * Math.pow(d2 - 1.0, 3.0) + 1.70158 * Math.pow(d2 - 1.0, 2.0);
               String s = TextDrawing.sAsString(this.s.title, 220, TextDrawing.Type_x.MEDIUM);
               String s1 = TextDrawing.sAsString(this.s.text, 220, TextDrawing.Type_x.REGULAR);
               int j = Math.max(90, Math.max(TextDrawing.qAsInt(s, TextDrawing.Type_x.MEDIUM), TextDrawing.nAsInt(s1)) + 24);
               int k = Math.clamp((long)Math.round(pets$type_w.label.x() - j / 2.0F), 4, Math.max(4, getMc().method_22683().method_4486() - j - 4));
               int l = Math.max(4, Math.round(pets$type_w.label.y()) - 42);
               arg1.method_51448().pushMatrix();

               try {
                  arg1.method_51448().translate(pets$type_w.label.x(), pets$type_w.label.y());
                  arg1.method_51448().scale((float)d3, (float)d3);
                  arg1.method_51448().translate(-pets$type_w.label.x(), -pets$type_w.label.y());
                  GuiTextureDrawing.AAsVoid(arg1, k, l, j, 34.0F, 7.0F, Obf_fb0f88b2.pAsInt(-185207568, PDoubleOps));
                  int i1 = Math.clamp((long)Math.round(pets$type_w.label.x()), k + 10, k + j - 10);

                  for (int j1 = 0; j1 < 6; j1++) {
                     arg1.method_25294(i1 - 5 + j1, l + 34 + j1, i1 + 5 - j1, l + 35 + j1, Obf_fb0f88b2.pAsInt(-185207568, PDoubleOps));
                  }

                  GuiTextureDrawing.AAsVoid(arg1, k + 8, l + 9, 3.0F, 3.0F, 1.0F, Obf_fb0f88b2.pAsInt(this.s.color, PDoubleOps));
                  TextDrawing.oAsVoid(arg1, s, k + 16, l + 5, Obf_fb0f88b2.pAsInt(-14539990, PDoubleOps), TextDrawing.Type_x.MEDIUM);
                  TextDrawing.EmptyActionMarker(arg1, s1, k + 8, l + 19, Obf_fb0f88b2.pAsInt(-11381667, PDoubleOps));
               } finally {
                  arg1.method_51448().popMatrix();
               }
            }
         }
      }
   }

   private record Type_g(String title, String text, int color, long duration, NotificationHud.Type_u type) {
   }

   private final class Type_t {
      final ModeSetting f;
      final BooleanSetting a;
      final ColorSetting q;
      final NumberSetting o;
      final ColorSetting s;

      Type_t(String arg2, int arg3, String... arg4) {
         this.f = Pets.this.addSetting(new ModeSetting(arg2 + " finish", "Companion surface finish", arg4[0], arg4));
         this.a = Pets.this.addSetting(new BooleanSetting(arg2 + " natural colours", "Use the finish palette", false));
         this.q = Pets.this.addSetting(new ColorSetting(arg2 + " colour", "Main companion color", -1459895));
         this.o = Pets.this.addSetting(new NumberSetting(arg2 + " glow", "Magic glow strength in percent", arg3, 0.0, 100.0, 5.0));
         this.s = Pets.this.addSetting(new ColorSetting(arg2 + " glow colour", "Companion glow color", -1459895));
         this.f.visibleWhen(() -> Pets.this.w.pAsBoolean(arg2) && !Pets.this.O.getValue());
         this.a.visibleWhen(() -> this.f.isVisible());
         this.q.visibleWhen(() -> this.f.isVisible() && !this.a.getValue());
         this.o.visibleWhen(() -> this.f.isVisible());
         this.s.visibleWhen(() -> this.f.isVisible() && this.o.getValue() > 0.0);
      }

      int YAsInt() {
         int i;
         if (this.a.getValue()) {
            String sx = this.f.getValue();

            i = switch (sx) {
               case "Scales" -> -10252932;
               case "Obsidian" -> -13356471;
               case "Gold" -> -2247330;
               case "Energy" -> -5341185;
               case "Crystal" -> -6496791;
               case "Wisp" -> -2037525;
               case "Silk" -> -4412714;
               default -> -5054483;
            };
         } else {
            i = this.q.getValue().equals(this.q.getDefaultValue()) ? AutoCloseableResource.w : this.q.getValue();
         }

         String s1 = this.f.getValue();

         return switch (s1) {
            case "Gold" -> Obf_fb0f88b2.xAsInt(i, -12168, 0.4);
            case "Obsidian" -> Obf_fb0f88b2.xAsInt(i, -15724259, 0.65);
            case "Crystal" -> Obf_fb0f88b2.xAsInt(i, -1639937, 0.25);
            case "Silk" -> Obf_fb0f88b2.xAsInt(i, -1122056, 0.18);
            default -> i;
         };
      }

      int eAsInt() {
         return this.s.getValue().equals(this.s.getDefaultValue()) ? AutoCloseableResource.w : this.s.getValue();
      }
   }

   private record Type_v(class_243 point, double birth, double lifetime, double scale) {
   }

   public record Type_w(
      String style,
      String finish,
      boolean realism,
      class_243 center,
      class_243 view,
      Quaternionf rotation,
      double scale,
      double time,
      double speed,
      double wings,
      double gazeYaw,
      double gazePitch,
      double reaction,
      int body,
      int glow,
      double glowStrength,
      class_243 shadow,
      double shadowAlpha,
      List<Pets.Type_v> sparks,
      Obf_37bd83b7.Type_e label
   ) {
   }
}
