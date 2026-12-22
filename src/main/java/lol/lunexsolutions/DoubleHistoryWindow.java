package lol.lunexsolutions;

public final class DoubleHistoryWindow {
   public static final DoubleHistoryWindow W = new DoubleHistoryWindow();
   public static final int h = 900;
   public static final int v = 750;
   public static final int A = 75;
   public static final int I = 750 + "LunexSolutions".length() * 75 + 425;
   public static final int i = 400;
   public static final int c = 500;
   private long V = -1L;
   private long N = -1L;

   public void rAsVoid(long arg1) {
      if (this.V < 0L) {
         this.V = arg1;
      }
   }

   public void NAsVoid(long arg1) {
      if (this.N < 0L) {
         this.N = arg1;
      }
   }

   public boolean OAsBoolean() {
      return this.N >= 0L;
   }

   public double TAsDouble(long arg1) {
      return this.V < 0L ? 0.0 : Math.max(0L, arg1 - this.V) / 1000000.0;
   }

   public double iAsDouble(long arg1) {
      return this.V >= 0L && this.N >= 0L ? Math.max(0L, arg1 - Math.max(this.N, this.V + I * 1000000L)) / 1000000.0 : 0.0;
   }

   public double ZAsDouble(long arg1, boolean arg3) {
      return arg3 ? nAsDouble(this.TAsDouble(arg1) / 450.0) : 1.0;
   }

   public double NAsDouble(long arg1, boolean arg3) {
      return arg3 ? 0.82 + 0.18 * DoubleFormatter(this.TAsDouble(arg1) / 900.0) : 1.0;
   }

   public double PDoubleOps(long arg1, boolean arg3) {
      return arg3 ? -6.283185307179586 * (1.0 - DoubleFormatter(this.TAsDouble(arg1) / 900.0)) : 0.0;
   }

   public int DAsInt(long arg1, boolean arg3) {
      return arg3 ? Math.clamp((long)((int)((this.TAsDouble(arg1) - 750.0) / 75.0)), 0, "LunexSolutions".length()) : "LunexSolutions".length();
   }

   public double jAsDouble(long arg1, boolean arg3) {
      return this.N < 0L ? 1.0 : (arg3 ? 1.0 - nAsDouble(this.iAsDouble(arg1) / 400.0) : 0.0);
   }

   public double nAsDouble(long arg1, boolean arg3) {
      if (this.N < 0L) {
         return 0.0;
      } else {
         return arg3 ? nAsDouble((this.iAsDouble(arg1) - 400.0) / 500.0) : 1.0;
      }
   }

   public boolean SAsBoolean(long arg1, boolean arg3) {
      return this.nAsDouble(arg1, arg3) >= 1.0;
   }

   public DoubleHistoryWindow.Type_u RAsO2_Type_u(long arg1, boolean arg3) {
      if (this.V < 0L) {
         return DoubleHistoryWindow.Type_u.STARTUP;
      } else if (this.N >= 0L && (!arg3 || !(this.TAsDouble(arg1) < I))) {
         if (this.jAsDouble(arg1, arg3) > 0.0) {
            return DoubleHistoryWindow.Type_u.BRAND_FADE;
         } else {
            return this.SAsBoolean(arg1, arg3) ? DoubleHistoryWindow.Type_u.MENU_ACTIVE : DoubleHistoryWindow.Type_u.BACKGROUND_REVEAL;
         }
      } else {
         return DoubleHistoryWindow.Type_u.LOADING;
      }
   }

   public static double nAsDouble(double arg0) {
      arg0 = Math.clamp(arg0, 0.0, 1.0);
      return arg0 * arg0 * (3.0 - 2.0 * arg0);
   }

   private static double DoubleFormatter(double arg0) {
      arg0 = Math.clamp(arg0, 0.0, 1.0);
      return 1.0 - Math.pow(1.0 - arg0, 3.0);
   }

   public static enum Type_u {
      STARTUP,
      LOADING,
      BRAND_FADE,
      BACKGROUND_REVEAL,
      MENU_ACTIVE;
   }
}
