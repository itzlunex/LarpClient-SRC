package lol.lunexsolutions;

public final class AtEStateHelper {
   private static final long a = 511L;
   private static final long C = 68719476735L;

   public static boolean oAsBoolean(boolean arg0, boolean arg1, boolean arg2, double arg3, double arg5, boolean arg7, double arg8) {
      return !arg0 && (arg2 || arg1 || arg3 + (arg7 ? arg5 : 0.0) <= arg8);
   }

   public static AtEStateHelper.Type_e rAsAt_Type_e(long arg0, int arg2, boolean arg3, boolean arg4, boolean arg5, int arg6) {
      arg0 &= 68719476735L;
      long i = arg0 & 511L;
      long j = arg0 & -512L;
      arg2 &= 511;
      if (arg3 && arg4 && i != 0L) {
         return new AtEStateHelper.Type_e(Long.numberOfTrailingZeros(i), 40, true);
      } else if (arg3 && arg0 != 0L) {
         int k = Long.numberOfTrailingZeros(j != 0L ? j : arg0);
         return arg4 && arg2 != 0 ? new AtEStateHelper.Type_e(k, Integer.numberOfTrailingZeros(arg2), false) : new AtEStateHelper.Type_e(k, 40, true);
      } else {
         return !arg3 && arg5 && Long.bitCount(i) < Math.clamp((long)arg6, 1, 9) && j != 0L && arg2 != 0
            ? new AtEStateHelper.Type_e(Long.numberOfTrailingZeros(j), Integer.numberOfTrailingZeros(arg2), false)
            : null;
      }
   }

   public static boolean cAsBoolean(boolean arg0, boolean arg1, boolean arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6) {
      return MxAStateHelper.uAsBoolean(arg0, arg1, arg2, arg3, arg4, arg5, arg6);
   }

   public static int yAsInt(int arg0, int arg1, double arg2) {
      int i = Math.max(0, Math.min(arg0, arg1));
      int j = Math.max(0, Math.max(arg0, arg1));
      return i + (int)Math.floor(Math.clamp(arg2, 0.0, 0.999999) * (j - i + 1));
   }

   private AtEStateHelper() {
   }

   public static final class Type_a {
      public static final long h = 1000L;
      public static final long d = 4000L;
      public static final int S = 6;
      private AtEStateHelper.Type_a.Type_u i = AtEStateHelper.Type_a.Type_u.IDLE;
      private long B;
      private long R;
      private int l;
      private boolean n;

      public void GenericVoidOps(long arg1, boolean arg3) {
         this.i = AtEStateHelper.Type_a.Type_u.STOPPING;
         this.B = this.R = arg1;
         this.l = 0;
         this.n = arg3;
      }

      public AtEStateHelper.Type_a.Type_u iAsAt_Type_a_Type_u() {
         return this.i;
      }

      public boolean pAsBoolean() {
         return this.i != AtEStateHelper.Type_a.Type_u.IDLE;
      }

      public int PAsInt() {
         return this.l;
      }

      public boolean nAsBoolean() {
         return this.n;
      }

      public boolean PAsBoolean(long arg1, boolean arg3, int arg4) {
         if (this.i == AtEStateHelper.Type_a.Type_u.STOPPING && arg3) {
            this.i = AtEStateHelper.Type_a.Type_u.CLICKING;
            this.R = arg1 + Math.max(0, arg4);
            return true;
         } else {
            return false;
         }
      }

      public boolean mAsBoolean(long arg1, boolean arg3) {
         return this.i == AtEStateHelper.Type_a.Type_u.CLICKING && arg3 && arg1 >= this.R && this.l < 6;
      }

      public void xAsVoid(long arg1, int arg3) {
         this.l++;
         this.R = arg1 + Math.max(0, arg3);
      }

      public boolean dAsBoolean(long arg1, int arg3) {
         if (this.l > 0 && this.n) {
            this.i = AtEStateHelper.Type_a.Type_u.CLOSING;
            this.R = arg1 + Math.max(0, arg3);
            return true;
         } else {
            this.i = AtEStateHelper.Type_a.Type_u.IDLE;
            return false;
         }
      }

      public boolean gAsBoolean(long arg1, boolean arg3) {
         return this.i == AtEStateHelper.Type_a.Type_u.CLOSING && arg3 && arg1 >= this.R;
      }

      public boolean LAsBoolean(long arg1) {
         return this.pAsBoolean() && arg1 - this.B > (this.i == AtEStateHelper.Type_a.Type_u.STOPPING ? 1000L : 4000L);
      }

      public void XVoidOps() {
         this.i = AtEStateHelper.Type_a.Type_u.IDLE;
         this.l = 0;
         this.n = false;
      }

      public static enum Type_u {
         IDLE,
         STOPPING,
         CLICKING,
         CLOSING;
      }
   }

   public record Type_e(int source, int button, boolean equips) {
      public int menuSlot() {
         return this.source < 9 ? this.source + 36 : this.source;
      }
   }

   public static final class Type_r {
      public static final long P = 2000L;
      private AtEStateHelper.Type_r.Type_v I = AtEStateHelper.Type_r.Type_v.IDLE;
      private int J = -1;
      private int q = -1;
      private long n;
      private long z;

      public void QAsVoid(long arg1, int arg3, int arg4, int arg5) {
         this.J = arg3;
         this.q = arg4;
         this.I = arg3 == arg4 ? AtEStateHelper.Type_r.Type_v.SWAP : AtEStateHelper.Type_r.Type_v.SELECT;
         this.n = arg1;
         this.z = arg1 + Math.max(0, arg5);
      }

      public AtEStateHelper.Type_r.Type_v aAsAt_Type_r_Type_v() {
         return this.I;
      }

      public boolean iAsBoolean() {
         return this.I != AtEStateHelper.Type_r.Type_v.IDLE;
      }

      public int sAsInt() {
         return this.J;
      }

      public int PAsInt() {
         return this.q;
      }

      public boolean fAsBoolean(long arg1) {
         return this.iAsBoolean() && arg1 >= this.z;
      }

      public void mAsVoid(long arg1, int arg3) {
         this.I = switch (this.I) {
            case SELECT -> AtEStateHelper.Type_r.Type_v.SWAP;
            case SWAP -> this.J == this.q ? AtEStateHelper.Type_r.Type_v.IDLE : AtEStateHelper.Type_r.Type_v.RESTORE;
            default -> AtEStateHelper.Type_r.Type_v.IDLE;
         };
         this.z = arg1 + Math.max(0, arg3);
      }

      public boolean GAsBoolean(int arg1) {
         return this.J != this.q && arg1 == this.q;
      }

      public boolean kAsBoolean(long arg1) {
         return this.iAsBoolean() && arg1 - this.n > 2000L;
      }

      public void oAsVoid() {
         this.I = AtEStateHelper.Type_r.Type_v.IDLE;
         this.J = this.q = -1;
      }

      public static enum Type_v {
         IDLE,
         SELECT,
         SWAP,
         RESTORE;
      }
   }

   public static final class Type_s {
      private long k = -1L;
      private long X;

      public boolean lAsBoolean() {
         return this.k >= 0L;
      }

      public boolean eAsBoolean(long arg1, int arg3) {
         if (this.k < 0L) {
            this.k = arg1 + Math.max(0, arg3);
         }

         return arg1 >= this.k && arg1 >= this.X;
      }

      public boolean nAsBoolean(long arg1) {
         return arg1 >= this.X;
      }

      public void cAsVoid(long arg1, boolean arg3) {
         this.X = arg1 + 100L;
         if (arg3) {
            this.k = -1L;
         }
      }

      public void TextStyleHelper() {
         this.k = -1L;
      }

      public void ChunkRegionHelper() {
         this.k = -1L;
         this.X = 0L;
      }
   }
}
