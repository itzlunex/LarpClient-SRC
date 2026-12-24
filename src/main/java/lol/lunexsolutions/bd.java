package lol.lunexsolutions;

public final class bd {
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
   private static bd.Type_p U = bd.Type_p.DEFAULT;

   public static bd.Type_e rAsBd_Type_e(boolean arg0, double arg1) {
      return VAsBd_Type_e(arg0, arg1, false);
   }

   public static int MAsInt() {
      return bg.pAsInt(m, S);
   }

   public static boolean hAsBoolean() {
      return _1;
   }

   public static int WAsInt(int arg0, int arg1) {
      return mi.readableAccent(tAsInt(arg0), arg1 | 0xFF000000);
   }

   public static int tAsInt(int arg0) {
      return K ? NAsInt(0.5 + 0.5 * Math.sin(P / 800.0 + arg0 * 0.008)) : w;
   }

   public static bd.Type_p yAsBd_Type_p() {
      return U;
   }

   public static bd.Type_e VAsBd_Type_e(boolean arg0, double arg1, boolean arg3) {
      return jAsBd_Type_e(arg0, arg1, arg3, bd.Type_p.DEFAULT);
   }

   public static bd.Type_e jAsBd_Type_e(boolean arg0, double arg1, boolean arg3, bd.Type_p arg4) {
      int[] aint = PAsIntArray();
      boolean flag = K;
      boolean flag1 = _1;
      long i = P;
      double d0 = S;
      bd.Type_p bd$type_p = U;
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
         M = bg.xAsInt(k, bg.xAsInt(j, u, 0.035), 0.62);
         h = bg.xAsInt(k, bg.xAsInt(j, u, 0.06), 0.62);
         X = j;
         _Z = bg.xAsInt(j, u, 0.04);
         V = bg.xAsInt(k, u, 0.025);
         m = k;
         y = bg.xAsInt(k, u, 0.05);
         __ = j;
         _C = bg.XAsInt(k, 0.25);
         Z = -6908257;
         I = bg.XAsInt(bg.xAsInt(l, u, 0.12), 0.75);
         a = bg.XAsInt(l, 0.6);
         j = bg.XAsInt(j, 0.45);
         k = -1946157056;
      }

      j = bg.pAsInt(j, 0.5 + 0.3 * Math.clamp(arg1, 0.0, 1.0));
      d = bg.pAsInt(d, arg1);
      __ = bg.pAsInt(__, arg1);
      double d1 = Math.clamp(arg4.rounding(), 0.0, 2.0);
      R = oAsInt(4, d1);
      T = oAsInt(6, d1);
      p = oAsInt(8, d1);
      l = oAsInt(7, d1);
      q = oAsInt(16, d1);
      E = oAsInt(10, d1);
      J = oAsInt(12, d1);
      return new bd.Type_e(aint, flag, flag1, i, d0, bd$type_p);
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
      return bg.XAsInt(tAsInt(arg0), Math.clamp(arg1, 0.0, 1.0) * 0.2);
   }

   public static int NAsInt(double arg0) {
      return bg.xAsInt(w, Q, arg0);
   }

   public record Type_e(int[] previous, boolean animatedAccent, boolean style, long millis, double opacity, bd.Type_p look) implements AutoCloseable {
      @Override
      public void close() {
         bd.d = this.previous[0];
         bd.M = this.previous[1];
         bd.h = this.previous[2];
         bd.u = this.previous[3];
         bd.e = this.previous[4];
         bd.A = this.previous[5];
         bd.X = this.previous[6];
         bd.W = this.previous[7];
         bd._Z = this.previous[8];
         bd.V = this.previous[9];
         bd.m = this.previous[10];
         bd.y = this.previous[11];
         bd.__ = this.previous[12];
         bd._C = this.previous[13];
         bd.Z = this.previous[14];
         bd.I = this.previous[15];
         bd.a = this.previous[16];
         bd.j = this.previous[17];
         bd.k = this.previous[18];
         bd.R = this.previous[19];
         bd.T = this.previous[20];
         bd.p = this.previous[21];
         bd.l = this.previous[22];
         bd.q = this.previous[23];
         bd.E = this.previous[24];
         bd.J = this.previous[25];
         bd.K = this.animatedAccent;
         bd._1 = this.style;
         bd.P = this.millis;
         bd.S = this.opacity;
         bd.U = this.look;
      }
   }

   public record Type_p(String card, String enabled, String switches, String slider, double rounding, boolean accentGlow, boolean ripple, boolean hoverLift) {
      public static final bd.Type_p DEFAULT = new bd.Type_p("Filled", "Glow", "Pill", "Pill", 1.0, true, true, true);
   }
}
