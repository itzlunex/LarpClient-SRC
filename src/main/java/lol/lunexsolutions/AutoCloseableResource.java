package lol.lunexsolutions;

public final class AutoCloseableResource {
   public static final int c = -1381654;
   public static final int H = -6250336;
   public static int w = -1381654;
   public static int Q = -6250336;
   public static int d = -434562791;
   public static int M = -920509918;
   public static int h = -534173399;
   public static int u = -1381654;
   public static int e = -6250336;
   public static int A = -13882324;
   public static int X = -1341058799;
   public static int W = -8947849;
   public static int _Z = -921036262;
   public static int V = -98426334;
   public static int m = -15132391;
   public static final int o = -1381654;
   public static final int B = -7873104;
   public static final int r = -996986;
   public static final int N = -24915;
   public static int R = 2;
   public static int T = 3;
   public static int p = 3;
   public static int l = 5;
   public static int q = 7;
   public static int E = 5;
   public static int J = 5;
   public static int j = 0;
   public static int k = 0;
   public static final int i = 100;
   public static final int b = 160;
   public static final int s = 180;
   public static final int C = 150;
   public static final int G = 160;
   public static final int _X = 160;
   public static final int F = 200;
   public static final int x = 280;
   public static final int f = 270;
   public static final int _n = 4;
   public static final int z = 26;
   public static final int O = 38;
   public static int y = -533976020;
   public static int __ = -233038818;
   public static int _C = 1075978786;
   public static int Z = -8947844;
   public static int I = 569043690;
   public static int a = 166390506;
   public static final int L = 8;
   public static final int g = 12;
   public static final int v = 8;
   public static final int t = 11;
   public static final int n = 22;
   public static final int _P = 22;
   public static final int _K = 20;
   public static final int D = 44;
   public static final int Y = 44;
   private static boolean K;
   private static boolean _1;
   private static long P;
   private static double S = 1.0;
   private static AutoCloseableResource.Type_p U = AutoCloseableResource.Type_p.ParticleEmitterConfig;

   public static AutoCloseableResource.Type_e rAsBd_Type_e(boolean arg0, double arg1) {
      return VAsBd_Type_e(arg0, arg1, false);
   }

   public static int MAsInt() {
      return Obf_fb0f88b2.pAsInt(m, S);
   }

   public static boolean hAsBoolean() {
      return _1;
   }

   public static int WAsInt(int arg0, int arg1) {
      return Mi.readableAccent(tAsInt(arg0), arg1 | 0xFF000000);
   }

   public static int tAsInt(int arg0) {
      return K ? NAsInt(0.5 + 0.5 * Math.sin(P / 800.0 + arg0 * 0.008)) : w;
   }

   public static AutoCloseableResource.Type_p yAsBd_Type_p() {
      return U;
   }

   public static AutoCloseableResource.Type_e VAsBd_Type_e(boolean arg0, double arg1, boolean arg3) {
      return jAsBd_Type_e(arg0, arg1, arg3, AutoCloseableResource.Type_p.ParticleEmitterConfig);
   }

   public static AutoCloseableResource.Type_e jAsBd_Type_e(boolean arg0, double arg1, boolean arg3, AutoCloseableResource.Type_p arg4) {
      int[] aint = PAsIntArray();
      boolean flag = K;
      boolean flag1 = _1;
      long i = P;
      double d0 = S;
      AutoCloseableResource.Type_p AutoCloseableResource$type_p = U;
      U = arg4;
      K = arg3;
      _1 = true;
      P = System.currentTimeMillis();
      S = arg1;
      if (arg0) {
         d = -592136;
         M = -1;
         h = -921100;
         u = -15263974;
         e = -10592664;
         A = -2302750;
         X = -1447443;
         W = -7697772;
         _Z = -1;
         V = -1;
         m = -1;
         y = -1052685;
         __ = -1184272;
         _C = -855307;
         Z = -6710880;
         I = 385875968;
         a = 520093696;
         j = -1250065;
         k = 706485284;
      } else {
         int j = vAsInt(-16119283, 0.09);
         int k = vAsInt(-15263973, 0.11);
         int l = vAsInt(-14079698, 0.2);
         u = -1184272;
         e = -6645085;
         W = -9934735;
         d = k;
         A = l;
         M = Obf_fb0f88b2.xAsInt(k, Obf_fb0f88b2.xAsInt(j, u, 0.035), 0.62);
         h = Obf_fb0f88b2.xAsInt(k, Obf_fb0f88b2.xAsInt(j, u, 0.06), 0.62);
         X = j;
         _Z = Obf_fb0f88b2.xAsInt(j, u, 0.04);
         V = Obf_fb0f88b2.xAsInt(k, u, 0.025);
         m = k;
         y = Obf_fb0f88b2.xAsInt(k, u, 0.05);
         __ = j;
         _C = Obf_fb0f88b2.Obf_fb0f88b2(k, 0.25);
         Z = -6908257;
         I = Obf_fb0f88b2.Obf_fb0f88b2(Obf_fb0f88b2.xAsInt(l, u, 0.12), 0.75);
         a = Obf_fb0f88b2.Obf_fb0f88b2(l, 0.6);
         j = Obf_fb0f88b2.Obf_fb0f88b2(j, 0.45);
         k = -1946157056;
      }

      j = Obf_fb0f88b2.pAsInt(j, 0.5 + 0.3 * Math.clamp(arg1, 0.0, 1.0));
      d = Obf_fb0f88b2.pAsInt(d, arg1);
      __ = Obf_fb0f88b2.pAsInt(__, arg1);
      double PDoubleOps = Math.clamp(arg4.rounding(), 0.0, 2.0);
      R = oAsInt(4, PDoubleOps);
      T = oAsInt(6, PDoubleOps);
      p = oAsInt(8, PDoubleOps);
      l = oAsInt(7, PDoubleOps);
      q = oAsInt(16, PDoubleOps);
      E = oAsInt(10, PDoubleOps);
      J = oAsInt(12, PDoubleOps);
      return new AutoCloseableResource.Type_e(aint, flag, flag1, i, d0, AutoCloseableResource$type_p);
   }

   public static double ZAsDouble() {
      int i = w >>> 16 & 0xFF;
      int j = w >>> 8 & 0xFF;
      int k = w & 0xFF;
      int l = Math.max(i, Math.max(j, k));
      int i1 = Math.min(i, Math.min(j, k));
      return 0.4 + 0.6 * (l == 0 ? 0.0 : (double)(l - i1) / l);
   }

   static int vAsInt(int arg0, double arg1) {
      int i = w >>> 16 & 0xFF;
      int j = w >>> 8 & 0xFF;
      int k = w & 0xFF;
      double d0 = 0.2126 * i + 0.7152 * j + 0.0722 * k;
      int[] aint = new int[]{arg0 >>> 16 & 0xFF, arg0 >>> 8 & 0xFF, arg0 & 0xFF};
      int[] aint1 = new int[]{i, j, k};
      int l = arg0 & 0xFF000000;

      for (int i1 = 0; i1 < 3; i1++) {
         l |= Math.clamp(Math.round(aint[i1] + (aint1[i1] - d0) * arg1), 0, 255) << 16 - 8 * i1;
      }

      return l;
   }

   private static int[] PAsIntArray() {
      return new int[]{d, M, h, u, e, A, X, W, _Z, V, m, y, __, _C, Z, I, a, j, k, R, T, p, l, q, E, J};
   }

   private static int oAsInt(int arg0, double arg1) {
      return (int)Math.round(arg0 * arg1);
   }

   public static double IAsDouble() {
      return S;
   }

   public static int RAsInt(int arg0, double arg1) {
      return Obf_fb0f88b2.Obf_fb0f88b2(tAsInt(arg0), Math.clamp(arg1, 0.0, 1.0) * 0.2);
   }

   public static int NAsInt(double arg0) {
      return Obf_fb0f88b2.xAsInt(w, Q, arg0);
   }

   public record Type_e(int[] previous, boolean animatedAccent, boolean style, long millis, double opacity, AutoCloseableResource.Type_p look) implements AutoCloseable {
      @Override
      public void close() {
         AutoCloseableResource.d = this.previous[0];
         AutoCloseableResource.M = this.previous[1];
         AutoCloseableResource.h = this.previous[2];
         AutoCloseableResource.u = this.previous[3];
         AutoCloseableResource.e = this.previous[4];
         AutoCloseableResource.A = this.previous[5];
         AutoCloseableResource.X = this.previous[6];
         AutoCloseableResource.W = this.previous[7];
         AutoCloseableResource._Z = this.previous[8];
         AutoCloseableResource.V = this.previous[9];
         AutoCloseableResource.m = this.previous[10];
         AutoCloseableResource.y = this.previous[11];
         AutoCloseableResource.__ = this.previous[12];
         AutoCloseableResource._C = this.previous[13];
         AutoCloseableResource.Z = this.previous[14];
         AutoCloseableResource.I = this.previous[15];
         AutoCloseableResource.a = this.previous[16];
         AutoCloseableResource.j = this.previous[17];
         AutoCloseableResource.k = this.previous[18];
         AutoCloseableResource.R = this.previous[19];
         AutoCloseableResource.T = this.previous[20];
         AutoCloseableResource.p = this.previous[21];
         AutoCloseableResource.l = this.previous[22];
         AutoCloseableResource.q = this.previous[23];
         AutoCloseableResource.E = this.previous[24];
         AutoCloseableResource.J = this.previous[25];
         AutoCloseableResource.K = this.animatedAccent;
         AutoCloseableResource._1 = this.style;
         AutoCloseableResource.P = this.millis;
         AutoCloseableResource.S = this.opacity;
         AutoCloseableResource.U = this.look;
      }
   }

   public record Type_p(String card, String enabled, String switches, String slider, double rounding, boolean accentGlow, boolean ripple, boolean hoverLift) {
      public static final AutoCloseableResource.Type_p ParticleEmitterConfig = new AutoCloseableResource.Type_p("Filled", "Glow", "Pill", "Pill", 1.0, true, true, true);
   }
}
