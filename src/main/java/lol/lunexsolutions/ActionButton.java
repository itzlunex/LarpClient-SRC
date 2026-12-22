package lol.lunexsolutions;

import net.minecraft.class_10799;
import net.minecraft.class_2960;
import net.minecraft.class_332;

public final class ActionButton extends GuiWidget {
   public String X;
   public boolean i;
   public boolean o;
   public boolean e;
   public boolean p;
   public boolean A;
   public boolean N;
   public Boolean g;
   public Runnable z;
   public GuiSounds.Type_o a = GuiSounds.Type_o.CLICK;
   public String E = "";
   public String q = "";
   public String D = "";
   public boolean r;
   public boolean t;
   public boolean M;
   public boolean W;
   public boolean K;
   public boolean l;
   public boolean u;
   public double h = 1.0;
   public double H = 1.0;
   public boolean v;
   private final Runnable G;
   private final W2 b = new W2(0.0);
   private final W2 f = new W2(0.0);
   private final W2 J = new W2(0.0);
   private final W2 I = new W2(0.0);
   private boolean U;
   private Mi R = Mi.atAsMi(0.0, 0.0, AutoCloseableResource.tAsInt(this.k));
   private long j;
   private long c;
   private float s;
   private float n;
   private float S;

   public Mi IAsMi() {
      return this.R;
   }

   public float JAsFloat() {
      return this.S;
   }

   public double bAsDouble(int arg1, int arg2) {
      return this.b.bAsDouble(this.contains(arg1, arg2) || this.y && this.Q ? 1.0 : 0.0, 160);
   }

   public ActionButton(String arg1, Runnable arg2) {
      this.X = arg1;
      this.G = arg2;
   }

   public static int rAsInt(int arg0) {
      return (arg0 < 144 ? 18 : 34) + 14;
   }

   public int eAsInt() {
      return Math.max(1, this.V - (this.t ? 82 : 54));
   }

   public int lAsInt() {
      return this.x + (this.F - 13) / 2;
   }

   @Override
   public void render(class_332 arg1, int arg2, int arg3) {
      if (this.Y) {
         double d0 = this.bAsDouble(arg2, arg3);
         double PDoubleOps = this.f.bAsDouble(this.i && !this.N ? 1.0 : 0.0, 180);
         double d2 = this.I.bAsDouble(System.nanoTime() < this.j ? 1.0 : 0.0, 100);
         if (this.l) {
            int i = this.p ? (this.A ? -24915 : Mi.readableAccent(AutoCloseableResource.tAsInt(this.k), AutoCloseableResource.m)) : AutoCloseableResource._Z;
            if (!this.B) {
               d0 = 0.0;
            }

            int j = AutoCloseableResource.T;
            if (this.p && AutoCloseableResource.hAsBoolean()) {
               GuiDrawing.HAsVoid(arg1, this.k, this.x, this.V, this.F, j, 5.0F, Obf_fb0f88b2.Obf_fb0f88b2(i, 0.18 + 0.14 * d0));
            }

            if (!this.p && AutoCloseableResource.hAsBoolean()) {
               if (d0 > 0.001) {
                  GuiDrawing.EmptyActionMarker(arg1, this.k, this.x, this.V, this.F, j, Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.u, d0 * 0.045));
               }

               RoundedShapePipeline.TextStyleHelper(arg1, this.k, this.x, this.V, this.F, j, Obf_fb0f88b2.pAsInt(AutoCloseableResource.I, 1.3 + d0 * 0.7), Obf_fb0f88b2.pAsInt(AutoCloseableResource.a, 1.6 + d0 * 0.9));
            } else {
               GuiDrawing.EmptyActionMarker(arg1, this.k, this.x, this.V, this.F, j, Obf_fb0f88b2.xAsInt(i, AutoCloseableResource.h, d0 * 0.15));
            }

            int k = !this.B ? AutoCloseableResource.W : (this.p ? Mi.controlInk(i) : (this.A ? -24915 : Obf_fb0f88b2.xAsInt(AutoCloseableResource.e, AutoCloseableResource.u, d0)));
            if (!this.q.isEmpty()) {
               GuiIcons.aAsVoid(arg1, GuiIcons.PAsIdentifier(this.q), this.k + (this.V - 10) / 2, this.x + (this.F - 10) / 2, 10, k);
            } else {
               String s = TextDrawing.zAsString(this.X, this.V - 8, TextDrawing.Type_s.HELP);
               int l = AutoCloseableResource.hAsBoolean() ? this.k + (this.V - TextDrawing.jAsInt(s, TextDrawing.Type_s.HELP)) / 2 : this.k + 4;
               TextDrawing.NAsVoid(arg1, s, l, this.x + (this.F - TextDrawing.Type_s.HELP.zAsInt()) / 2, k, TextDrawing.Type_s.HELP);
            }

            if (this.y && this.Q) {
               GuiDrawing.dAsVoid(arg1, this.k, this.x, this.V, this.F, j);
            }
         } else if (this.K) {
            int k1 = AutoCloseableResource.hAsBoolean() ? AutoCloseableResource.E : 6;
            if (AutoCloseableResource.hAsBoolean()) {
               GuiDrawing.PAsVoid(arg1, this.k, this.x, this.V, this.F, k1, Obf_fb0f88b2.xAsInt(AutoCloseableResource.M, AutoCloseableResource.h, d0), 0.4 + 0.6 * d0);
            } else {
               GuiDrawing.EmptyActionMarker(arg1, this.k, this.x, this.V, this.F, k1, Obf_fb0f88b2.xAsInt(AutoCloseableResource.m, AutoCloseableResource.h, d0 * 0.35));
            }

            int l1 = rAsInt(this.V);
            int i2 = l1 - 14;
            GuiDrawing.EmptyActionMarker(arg1, this.k + 7, this.x + 7, i2, i2, 6, AutoCloseableResource.V);
            arg1.method_25293(
               class_10799.field_56883,
               class_2960.method_60655("minecraft", "textures/misc/unknown_server.png"),
               this.k + 7,
               this.x + 7,
               0.0F,
               0.0F,
               i2,
               i2,
               64,
               64,
               64,
               64,
               AutoCloseableQg.iAsInt(-1)
            );
            TextDrawing.NAsVoid(
               arg1, TextDrawing.zAsString(this.X, this.V - l1 - 7, TextDrawing.Type_s.MODULE), this.k + l1, this.x + 6, AutoCloseableResource.u, TextDrawing.Type_s.MODULE
            );
            TextDrawing.NAsVoid(
               arg1, TextDrawing.zAsString(this.E, this.V - l1 - 7, TextDrawing.Type_s.HELP), this.k + l1, this.x + 19, AutoCloseableResource.e, TextDrawing.Type_s.HELP
            );
            if (this.y && this.Q) {
               GuiDrawing.dAsVoid(arg1, this.k, this.x, this.V, this.F, k1);
            }
         } else if (this.M) {
            this.Obf_863015af(arg1, d0, d2);
         } else if (this.W) {
            this.QuaternionDoubleMath(arg1, d0, PDoubleOps, d2);
         } else {
            if (!this.U && this.g != null) {
               this.J.aAsVoid(this.g ? 1.0 : 0.0);
               this.U = true;
            }

            double d3 = this.J.bAsDouble(Boolean.TRUE.equals(this.g) ? 1.0 : 0.0, 180);
            arg1.method_51448().pushMatrix();

            try {
               if (this.r && AutoCloseableResource.hAsBoolean()) {
                  this.R = Mi.atAsMi(d3, d0, AutoCloseableResource.tAsInt(this.k));
                  AutoCloseableResource.Type_p AutoCloseableResource$type_p = AutoCloseableResource.yAsBd_Type_p();
                  int i3 = this.R.accent();
                  boolean flag = AutoCloseableResource$type_p.enabled().equals("Glow");
                  int k3 = !flag && !AutoCloseableResource$type_p.enabled().equals("Tint") ? 0 : 1;
                  int i1 = AutoCloseableResource.E;
                  this.S = AutoCloseableResource$type_p.hoverLift() ? (float)d0 : 0.0F;
                  if (this.S > 0.01F && !AutoCloseableResource$type_p.card().equals("Flat")) {
                     RoundedShapePipeline.EmptyActionMarker(
                        arg1, this.k, this.x + 1.5F, this.V, this.F, i1, 8.0F, Obf_fb0f88b2.pAsInt(AutoCloseableResource.k, 0.4 * this.S), Obf_fb0f88b2.pAsInt(AutoCloseableResource.k, 0.6 * this.S)
                     );
                  }

                  arg1.method_51448().translate(0.0F, -this.S);
                  if (flag && d3 > 0.01) {
                     GuiDrawing.HAsVoid(arg1, this.k, this.x, this.V, this.F, i1, 9.0F, Obf_fb0f88b2.Obf_fb0f88b2(i3, 0.14 * d3));
                  }

                  String arg49 = AutoCloseableResource$type_p.card();
                  switch (arg49) {
                     case "Outline":
                        if (d0 > 0.001) {
                           GuiDrawing.EmptyActionMarker(arg1, this.k, this.x, this.V, this.F, i1, Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.u, 0.035 * d0));
                        }
                        break;
                     case "Flat":
                        GuiDrawing.EmptyActionMarker(arg1, this.k, this.x, this.V, this.F, i1, Obf_fb0f88b2.pAsInt(this.R.background(), 0.75));
                        break;
                     default:
                        GuiDrawing.EmptyActionMarker(arg1, this.k, this.x, this.V, this.F, i1, this.R.background());
                  }

                  if (k3 != 0 && d3 > 0.01) {
                     RoundedShapePipeline.gAsVoid(arg1, this.k, this.x, this.V * 0.7F, this.F, i1, Obf_fb0f88b2.Obf_fb0f88b2(i3, (flag ? 0.15 : 0.22) * d3), Obf_fb0f88b2.Obf_fb0f88b2(i3, 0.0));
                  }

                  if (!AutoCloseableResource$type_p.card().equals("Flat")) {
                     double Obf_37bd83b7 = (AutoCloseableResource$type_p.card().equals("Outline") ? 0.85 : 0.55) + 0.25 * d0;
                     int j1 = Obf_fb0f88b2.xAsInt(Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.A, Obf_37bd83b7), Obf_fb0f88b2.Obf_fb0f88b2(i3, 0.55), k3 != 0 ? 0.8 * d3 : 0.0);
                     RoundedShapePipeline.TextStyleHelper(arg1, this.k, this.x, this.V, this.F, i1, j1, j1);
                  }

                  double d6 = (System.nanoTime() - this.c) / 6.5E8;
                  if (AutoCloseableResource$type_p.ripple() && d6 < 1.0) {
                     float f = 10.0F + (float)W2.Type_e.CUBIC_OUT.zAsDouble(d6) * this.V * 0.9F;
                     RoundedShapePipeline.pAsVoid(arg1, this.k, this.x, this.V, this.F, i1, this.s, this.n, f, Obf_fb0f88b2.Obf_fb0f88b2(i3, 0.22 * (1.0 - d6)));
                  }

                  if (PDoubleOps > 0.001) {
                     GuiDrawing.EmptyActionMarker(arg1, this.k, this.x, this.V, this.F, AutoCloseableResource.E, Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.u, 0.045 * PDoubleOps));
                     RoundedShapePipeline.TextStyleHelper(
                        arg1, this.k, this.x, this.V, this.F, AutoCloseableResource.E, Obf_fb0f88b2.Obf_fb0f88b2(this.R.accent(), 0.28 * PDoubleOps), Obf_fb0f88b2.Obf_fb0f88b2(this.R.accent(), 0.18 * PDoubleOps)
                     );
                     GuiDrawing.aAsVoid(arg1, this.k, this.x, this.V, this.F, AutoCloseableResource.E, Obf_fb0f88b2.Obf_fb0f88b2(this.R.accent(), PDoubleOps));
                  }

                  int l3 = Obf_fb0f88b2.xAsInt(Obf_fb0f88b2.xAsInt(this.R.subtitle(), this.R.title(), 0.75 + 0.25 * d0), this.R.title(), d3);
                  if (AutoCloseableResource$type_p.enabled().equals("Text")) {
                     l3 = Obf_fb0f88b2.xAsInt(l3, i3, d3);
                  }

                  TextDrawing.NAsVoid(
                     arg1,
                     TextDrawing.zAsString(this.X, this.eAsInt(), TextDrawing.Type_s.MODULE),
                     this.k + 12,
                     this.x + this.F / 2 - 12,
                     l3,
                     TextDrawing.Type_s.MODULE
                  );
                  TextDrawing.NAsVoid(
                     arg1,
                     TextDrawing.zAsString(this.E, this.eAsInt(), TextDrawing.Type_s.BODY),
                     this.k + 12,
                     this.x + this.F / 2 + 2,
                     this.R.subtitle(),
                     TextDrawing.Type_s.BODY
                  );
                  GuiDrawing.ItemStackHelper(arg1, this.k + this.V - 32, this.lAsInt(), d3, this.R.accent(), this.R.light());
               } else if (this.r) {
                  this.R = Mi.atAsMi(d3, d0, AutoCloseableResource.tAsInt(this.k));
                  GuiDrawing.PlayerActionHandler(arg1, this.k, this.x, this.V, this.F, AutoCloseableResource.E, Obf_fb0f88b2.xAsInt(this.R.background(), AutoCloseableResource.y, PDoubleOps), 0.9 + d0 * 0.6);
                  if (PDoubleOps > 0.001) {
                     RoundedShapePipeline.TextStyleHelper(arg1, this.k, this.x, this.V, this.F, AutoCloseableResource.E, Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.u, 0.34 * PDoubleOps), Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.u, 0.26 * PDoubleOps));
                  }

                  TextDrawing.NAsVoid(
                     arg1,
                     TextDrawing.zAsString(this.X, this.eAsInt(), TextDrawing.Type_s.MODULE),
                     this.k + 12,
                     this.x + this.F / 2 - 12,
                     this.R.title(),
                     TextDrawing.Type_s.MODULE
                  );
                  TextDrawing.NAsVoid(
                     arg1,
                     TextDrawing.zAsString(this.E, this.eAsInt(), TextDrawing.Type_s.BODY),
                     this.k + 12,
                     this.x + this.F / 2 + 2,
                     this.R.subtitle(),
                     TextDrawing.Type_s.BODY
                  );
                  if (this.o) {
                     GuiIcons.aAsVoid(arg1, GuiIcons.PAsIdentifier("star"), this.k + this.V - 27, this.x + (this.F - 11) / 2, 11, this.R.accent());
                  } else {
                     GuiDrawing.ItemStackHelper(arg1, this.k + this.V - 32, this.lAsInt(), d3, this.R.accent(), this.R.light());
                  }
               } else if (this.u) {
                  if (d0 > 0.001) {
                     GuiDrawing.EmptyActionMarker(arg1, this.k, this.x, this.V, this.F, AutoCloseableResource.T, Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.u, d0 * 0.045));
                  }

                  RoundedShapePipeline.TextStyleHelper(arg1, this.k, this.x, this.V, this.F, AutoCloseableResource.T, Obf_fb0f88b2.pAsInt(AutoCloseableResource.I, 1.3 + d0 * 0.7), Obf_fb0f88b2.pAsInt(AutoCloseableResource.a, 1.6 + d0 * 0.9));
                  String s2 = TextDrawing.HAsString(this.X, Math.max(1, this.V - 12));
                  TextDrawing.UAsVoid(
                     arg1, s2, this.k + (this.V - TextDrawing.UAsInt(s2)) / 2, this.x + (this.F - 9) / 2, this.B ? Obf_fb0f88b2.xAsInt(AutoCloseableResource.e, AutoCloseableResource.u, d0) : AutoCloseableResource.W
                  );
               } else {
                  if (this.e) {
                     double VoidPredicate3 = Math.max(PDoubleOps, d0 * 0.6);
                     if (VoidPredicate3 > 0.001) {
                        GuiDrawing.EmptyActionMarker(arg1, this.k, this.x, this.V, this.F, AutoCloseableResource.T, Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.u, 0.065 * VoidPredicate3));
                     }
                  } else {
                     GuiDrawing.PlayerActionHandler(arg1, this.k, this.x, this.V, this.F, AutoCloseableResource.p, Obf_fb0f88b2.xAsInt(AutoCloseableResource.M, AutoCloseableResource.h, Math.max(PDoubleOps * 0.65, d0)), 0.9 + d0 * 0.6);
                  }

                  int j2 = this.q.isEmpty() ? 8 : 27;
                  int l2 = Math.min(13, Math.max(1, this.F - 2));
                  if (!this.q.isEmpty()) {
                     GuiIcons.aAsVoid(
                        arg1,
                        GuiIcons.PAsIdentifier(this.q),
                        this.k + (this.X.isEmpty() ? (this.V - l2) / 2 : 8),
                        this.x + (this.F - l2) / 2,
                        l2,
                        this.i ? AutoCloseableResource.u : Obf_fb0f88b2.xAsInt(AutoCloseableResource.e, AutoCloseableResource.u, d0)
                     );
                  }

                  int j3 = this.V - j2 - (this.g == null ? 8 : 34);
                  if (j3 > 4 && this.H > 0.001) {
                     if (this.v) {
                        arg1.method_44379(this.k + j2, this.x, this.k + this.V - 8, this.x + this.F);
                     }

                     try (AutoCloseableQg AutoCloseableQg = lol.lunexsolutions.AutoCloseableQg.nAsQg(this.H)) {
                        TextDrawing.UAsVoid(
                           arg1,
                           this.v ? this.X : TextDrawing.HAsString(this.X, j3),
                           this.k + j2,
                           this.x + (this.E.isEmpty() ? (this.F - 9) / 2 : 4),
                           this.B ? (this.A ? -24915 : (this.p ? AutoCloseableResource.tAsInt(this.k) : (this.N && !this.i ? Obf_fb0f88b2.xAsInt(AutoCloseableResource.e, AutoCloseableResource.u, d0) : AutoCloseableResource.u))) : AutoCloseableResource.e
                        );
                     } finally {
                        if (this.v) {
                           arg1.method_44380();
                        }
                     }
                  }

                  if (!this.E.isEmpty()) {
                     TextDrawing.UAsVoid(arg1, TextDrawing.HAsString(this.E, this.V - 42), this.k + 8, this.x + 16, AutoCloseableResource.e);
                  }

                  if (this.g != null) {
                     GuiDrawing.uAsVoid(arg1, this.k + this.V - 32, this.x + (this.F - 12) / 2, d3);
                  }
               }

               int k2 = this.r ? AutoCloseableResource.E : AutoCloseableResource.T;
               if (d2 > 0.001) {
                  GuiDrawing.EmptyActionMarker(arg1, this.k, this.x, this.V, this.F, k2, Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.u, d2 * 0.07));
               }

               if (this.y && this.Q) {
                  GuiDrawing.dAsVoid(arg1, this.k, this.x, this.V, this.F, k2);
               }
            } finally {
               arg1.method_51448().popMatrix();
            }
         }
      }
   }

   private void QuaternionDoubleMath(class_332 arg1, double arg2, double arg4, double arg6) {
      double d0 = Math.max(arg2, arg6) * (1.0 - arg4);
      if (d0 > 0.001) {
         GuiTextureDrawing.AAsVoid(arg1, this.k, this.x, this.V, this.F, AutoCloseableResource.l, Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.u, 0.05 * d0));
      }

      int i = Obf_fb0f88b2.xAsInt(AutoCloseableResource.e, AutoCloseableResource.u, 0.45);
      int j = Obf_fb0f88b2.xAsInt(Obf_fb0f88b2.xAsInt(i, AutoCloseableResource.u, arg2 * 0.85), AutoCloseableResource.u, arg4);
      int k = Math.min(12, this.F - 2);
      int l = AutoCloseableResource.WAsInt(this.k, AutoCloseableResource.m);
      if (Mi.controlInk(AutoCloseableResource.m) == -1) {
         l = Obf_fb0f88b2.xAsInt(l, -1, 0.12);
      }

      if (!this.q.isEmpty()) {
         GuiIcons.aAsVoid(arg1, GuiIcons.PAsIdentifier(this.q), this.k + 8, this.x + (this.F - k) / 2, k, Obf_fb0f88b2.xAsInt(Obf_fb0f88b2.xAsInt(AutoCloseableResource.e, AutoCloseableResource.u, arg2 * 0.7), l, arg4));
      }

      if (this.H > 0.001) {
         byte AuraEffectDispatcher = 27;
         arg1.method_44379(this.k + AuraEffectDispatcher, this.x, this.k + this.V - 4, this.x + this.F);

         try (AutoCloseableQg AutoCloseableQg = lol.lunexsolutions.AutoCloseableQg.nAsQg(this.H)) {
            TextDrawing.Type_s textdrawing$type_s = TextDrawing.Type_s.NAVIGATION;
            TextDrawing.NAsVoid(
               arg1,
               TextDrawing.zAsString(this.X, Math.max(1, this.V - AuraEffectDispatcher - 4), textdrawing$type_s),
               this.k + AuraEffectDispatcher,
               this.x + (this.F - textdrawing$type_s.zAsInt()) / 2,
               j,
               textdrawing$type_s
            );
         } finally {
            arg1.method_44380();
         }
      }

      if (this.y && this.Q) {
         GuiDrawing.dAsVoid(arg1, this.k, this.x, this.V, this.F, AutoCloseableResource.l);
      }
   }

   private void Obf_863015af(class_332 arg1, double arg2, double arg4) {
      arg1.method_51448().pushMatrix();

      try {
         arg1.method_51448().translate(this.k + this.V / 2.0F, this.x + this.F / 2.0F);
         float f = (float)(1.0 + 0.018 * arg2 - 0.025 * arg4);
         arg1.method_51448().scale(f, f);
         arg1.method_51448().translate(-this.k - this.V / 2.0F, -this.x - this.F / 2.0F);
         GuiDrawing.EmptyActionMarker(arg1, this.k, this.x, this.V, this.F, 2, Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(-2144326101, -1337177788, arg2), this.h));
         int i = Obf_fb0f88b2.pAsInt(this.B ? -1711656 : -6711922, this.h);
         int j = this.q.isEmpty() ? 7 : 22;
         if (!this.q.isEmpty()) {
            GuiIcons.aAsVoid(arg1, GuiIcons.PAsIdentifier(this.q), this.k + 6, this.x + (this.F - 10) / 2, 10, i);
         }

         TextDrawing.UAsVoid(arg1, TextDrawing.HAsString(this.X, this.V - j - 6), this.k + j + (int)Math.round(arg2 * 2.0), this.x + (this.F - 9) / 2, i);
         if (this.y && this.Q) {
            GuiDrawing.vAsVoid(arg1, this.k, this.x, this.V, this.F, Obf_fb0f88b2.pAsInt(-1711656, this.h));
         }
      } finally {
         arg1.method_51448().popMatrix();
      }
   }

   @Override
   public boolean click(double arg1, double arg3, int arg5) {
      if (this.B && arg5 == 0 && this.contains(arg1, arg3)) {
         this.j = System.nanoTime() + 110000000L;
         if (this.r) {
            this.c = System.nanoTime();
            this.s = (float)arg1;
            this.n = (float)arg3;
         }

         GuiSounds.rAsVoid(this.a);
         if (this.z != null && arg1 >= this.k + this.V - 38) {
            this.z.run();
         } else {
            this.G.run();
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean key(int arg1) {
      if (this.Y && this.y && this.B && (arg1 == 257 || arg1 == 32)) {
         this.j = System.nanoTime() + 110000000L;
         GuiSounds.rAsVoid(this.a);
         if (this.r && arg1 == 32 && this.z != null) {
            this.z.run();
         } else {
            this.G.run();
         }

         return true;
      } else {
         return false;
      }
   }
}
