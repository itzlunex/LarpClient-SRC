package lol.lunexsolutions;

import java.util.List;
import net.minecraft.class_243;

public final class DcStateHelper {
   public static DcStateHelper.Type_g iAsDc_Type_g(List<IntegerHelper.Type_l> arg0, double arg1, DcStateHelper.Type_c arg3) {
      if (arg0.size() >= 2 && !(arg1 - arg0.getLast().time() >= arg3.duration)) {
         int i = arg3.smoothing ? Math.clamp((long)arg3.subdivisions, 1, 4) : 1;
         DcStateHelper.Type_l DcStateHelper$type_l = new DcStateHelper.Type_l(arg0.size() * i * 12);
         DcStateHelper.Type_l DcStateHelper$type_lx = new DcStateHelper.Type_l(arg0.size() * i * 20 + arg0.size() * 4);

         for (int j = 1; j < arg0.size(); j++) {
            IntegerHelper.Type_l IntegerHelper$type_l = arg0.get(j - 1);
            IntegerHelper.Type_l IntegerHelper$type_lx = arg0.get(j);
            if (IntegerHelper$type_l.stroke() == IntegerHelper$type_lx.stroke() && !(IntegerHelper$type_l.tip().method_1025(IntegerHelper$type_lx.tip()) < 1.0E-9)) {
               IntegerHelper.Type_l IntegerHelper$type_lxx = j > 1 && arg0.get(j - 2).stroke() == IntegerHelper$type_l.stroke() ? arg0.get(j - 2) : IntegerHelper$type_l;
               IntegerHelper.Type_l IntegerHelper$type_lxxx = j + 1 < arg0.size() && arg0.get(j + 1).stroke() == IntegerHelper$type_l.stroke() ? arg0.get(j + 1) : IntegerHelper$type_lx;
               int k = j - 1;

               while (k > 0 && arg0.get(k - 1).stroke() == IntegerHelper$type_l.stroke()) {
                  k--;
               }

               int l = j;

               while (l + 1 < arg0.size() && arg0.get(l + 1).stroke() == IntegerHelper$type_l.stroke()) {
                  l++;
               }

               DcStateHelper.Type_o DcStateHelper$type_o = gAsDc_Type_o(IntegerHelper$type_lxx, IntegerHelper$type_l, IntegerHelper$type_lx, IntegerHelper$type_lxxx, 0.0, j - 1 - k, l - k, arg1, arg3);

               for (int i1 = 1; i1 <= i; i1++) {
                  double d0 = (double)i1 / i;
                  DcStateHelper.Type_o DcStateHelper$type_ox = gAsDc_Type_o(IntegerHelper$type_lxx, IntegerHelper$type_l, IntegerHelper$type_lx, IntegerHelper$type_lxxx, d0, j - 1 - k + d0, l - k, arg1, arg3);
                  WAsVoid(DcStateHelper$type_l, DcStateHelper$type_lx, DcStateHelper$type_o, DcStateHelper$type_ox, arg3, IntegerHelper$type_l.serial() + (IntegerHelper$type_lx.serial() - IntegerHelper$type_l.serial()) * d0);
                  DcStateHelper$type_o = DcStateHelper$type_ox;
               }

               if (arg3.sparks && IntegerHelper$type_lx.serial() % 7L == 0L && j > 1) {
                  JDoubleOps(DcStateHelper$type_lx, IntegerHelper$type_l, IntegerHelper$type_lx, arg1, arg3);
               }
            }
         }

         return new DcStateHelper.Type_g(DcStateHelper$type_l, DcStateHelper$type_lx);
      } else {
         return DcStateHelper.Type_g.EMPTY;
      }
   }

   private static DcStateHelper.Type_o gAsDc_Type_o(
      IntegerHelper.Type_l arg0, IntegerHelper.Type_l arg1, IntegerHelper.Type_l arg2, IntegerHelper.Type_l arg3, double arg4, double arg6, int arg8, double arg9, DcStateHelper.Type_c arg11
   ) {
      class_243 class_243 = arg11.smoothing
         ? RibbonCapacity.dAsVec3d(arg0.tip(), arg1.tip(), arg2.tip(), arg3.tip(), arg4)
         : arg1.tip().method_35590(arg2.tip(), arg4);
      class_243 class_243x = arg11.smoothing
         ? RibbonCapacity.dAsVec3d(arg0.root(), arg1.root(), arg2.root(), arg3.root(), arg4)
         : arg1.root().method_35590(arg2.root(), arg4);
      class_243 class_243xx = class_243x.method_1020(class_243);
      double d0 = class_243xx.method_1033();
      if (d0 < 1.0E-8) {
         class_243xx = new class_243(0.0, -1.0, 0.0);
      } else {
         class_243xx = class_243xx.method_1021(1.0 / d0);
      }

      double PDoubleOps = Math.clamp((arg9 - (arg1.time() + (arg2.time() - arg1.time()) * arg4)) / arg11.duration, 0.0, 1.0);
      double d2 = Math.clamp(arg6 / Math.max(1.0, arg8 * 0.2), 0.0, 1.0);
      d2 = d2 * d2 * (3.0 - 2.0 * d2);
      double d3 = Math.pow(1.0 - PDoubleOps, 1.65) * d2;
      double VoidPredicate3 = d0 * arg11.width * (0.78 + 0.22 * Math.cos(PDoubleOps * 3.0)) * Math.sqrt(d3);
      if (arg11.style.equals("Void")) {
         VoidPredicate3 *= 0.7 + 0.3 * (1.0 - PDoubleOps);
      }

      int i = Obf_fb0f88b2.xAsInt(arg11.secondary, arg11.primary, 1.0 - PDoubleOps * 0.8);
      if (arg11.style.equals("Prismatic")) {
         int j = Obf_fb0f88b2.sAsInt((float)((0.53 + PDoubleOps * 0.35 + arg9 * 0.08) % 1.0), 0.5F, 1.0F);
         i = Obf_fb0f88b2.xAsInt(i, j, 0.45);
      }

      return new DcStateHelper.Type_o(class_243, class_243xx, VoidPredicate3, i, d3 * arg11.intensity);
   }

   private static void WAsVoid(DcStateHelper.Type_l arg0, DcStateHelper.Type_l arg1, DcStateHelper.Type_o arg2, DcStateHelper.Type_o arg3, DcStateHelper.Type_c arg4, double arg5) {
      if (!(arg2.width < 1.0E-7) || !(arg3.width < 1.0E-7)) {
         boolean flag = arg4.style.equals("Void");
         int i = flag ? Obf_fb0f88b2.xAsInt(arg2.color, -16317420, 0.95) : arg2.color;
         int j = flag ? Obf_fb0f88b2.xAsInt(arg3.color, -16317420, 0.95) : arg3.color;
         DAsVoid(arg0, arg2, arg3, 1.0, 0.8, i, j, 0.0, flag ? 0.68 : 0.09);
         DAsVoid(arg0, arg2, arg3, 0.8, 0.12, i, j, flag ? 0.68 : 0.09, flag ? 0.85 : 0.32);
         DAsVoid(arg0, arg2, arg3, 0.12, 0.0, i, j, flag ? 0.85 : 0.32, 0.05);
         double d0 = arg4.style.equals("Prismatic") ? 0.009 : 0.014;
         EmptyActionMarker(arg1, arg2, arg3, 0.0, d0, Obf_fb0f88b2.xAsInt(arg2.color, -1, 0.72), Obf_fb0f88b2.xAsInt(arg3.color, -1, 0.72), 0.92);
         EmptyActionMarker(arg1, arg2, arg3, 0.56, d0 * 0.46, arg2.color, arg3.color, 0.34);
         if (flag) {
            EmptyActionMarker(arg1, arg2, arg3, 0.95, d0 * 0.65, arg2.color, arg3.color, 0.7);
         }

         if (arg4.style.equals("Prismatic")) {
            double PDoubleOps = Math.sin(arg5 * 1.3);
            double d2 = Math.max(0.0, PDoubleOps) * Math.max(0.0, PDoubleOps);
            EmptyActionMarker(arg1, arg2, arg3, 0.84, d0 * 0.5, Obf_fb0f88b2.xAsInt(arg2.color, arg4.secondary, 0.7), Obf_fb0f88b2.xAsInt(arg3.color, arg4.secondary, 0.7), 0.48 * d2);
         }

         if (arg4.halo) {
            EmptyActionMarker(arg1, arg2, arg3, 0.0, d0 * 4.5, arg2.color, arg3.color, 0.085);
            EmptyActionMarker(arg1, arg2, arg3, 0.0, d0 * 2.5, arg2.color, arg3.color, 0.13);
         }
      }
   }

   private static void DAsVoid(DcStateHelper.Type_l arg0, DcStateHelper.Type_o arg1, DcStateHelper.Type_o arg2, double arg3, double arg5, int arg7, int arg8, double arg9, double arg11) {
      AAsVoid(
         arg0,
         arg1.atAsVec3d(arg3),
         arg2.atAsVec3d(arg3),
         arg2.atAsVec3d(arg5),
         arg1.atAsVec3d(arg5),
         Obf_fb0f88b2.pAsInt(arg7, arg1.opacity * arg9),
         Obf_fb0f88b2.pAsInt(arg8, arg2.opacity * arg9),
         Obf_fb0f88b2.pAsInt(arg8, arg2.opacity * arg11),
         Obf_fb0f88b2.pAsInt(arg7, arg1.opacity * arg11)
      );
   }

   private static void EmptyActionMarker(DcStateHelper.Type_l arg0, DcStateHelper.Type_o arg1, DcStateHelper.Type_o arg2, double arg3, double arg5, int arg7, int arg8, double arg9) {
      class_243 class_243 = arg1.atAsVec3d(arg3);
      class_243 class_243x = arg2.atAsVec3d(arg3);
      class_243 class_243xx = arg1.axis.method_1021(arg5 * Math.sqrt(Math.max(0.0, arg1.opacity)) * 0.5);
      class_243 class_243xxx = arg2.axis.method_1021(arg5 * Math.sqrt(Math.max(0.0, arg2.opacity)) * 0.5);
      int i = Obf_fb0f88b2.pAsInt(arg7, arg1.opacity * arg9);
      int j = Obf_fb0f88b2.pAsInt(arg8, arg2.opacity * arg9);
      AAsVoid(
         arg0,
         class_243.method_1019(class_243xx),
         class_243x.method_1019(class_243xxx),
         class_243x.method_1020(class_243xxx),
         class_243.method_1020(class_243xx),
         i,
         j,
         j,
         i
      );
   }

   private static void JDoubleOps(DcStateHelper.Type_l arg0, IntegerHelper.Type_l arg1, IntegerHelper.Type_l arg2, double arg3, DcStateHelper.Type_c arg5) {
      double d0 = arg3 - arg2.time();
      double PDoubleOps = Math.min(0.3, arg5.duration * 1.2);
      if (!(d0 < 0.0) && !(d0 >= PDoubleOps)) {
         class_243 class_243 = arg2.tip().method_1020(arg1.tip());
         if (!(class_243.method_1027() < 1.0E-4)) {
            class_243 class_243x = arg2.root().method_1020(arg2.tip()).method_1029();
            double d2 = (arg2.serial() & 1L) == 0L ? -1.0 : 1.0;
            class_243 class_243xx = class_243.method_1029()
               .method_1021(0.3)
               .method_1019(class_243x.method_1036(new class_243(0.0, 0.0, 1.0)).method_1021(d2 * 0.25));
            class_243 class_243xxx = arg2.tip().method_1019(class_243xx.method_1021(d0)).method_1031(0.0, -0.18 * d0 * d0, 0.0);
            class_243 class_243xxxx = class_243xxx.method_1020(class_243xx.method_1021(0.035));
            class_243 class_243xxxxx = new class_243(-class_243xx.field_1351, class_243xx.field_1352, 0.0).method_1029().method_1021(0.0025 * (1.0 - d0 / PDoubleOps));
            int i = Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(arg5.primary, -1, 0.55), (1.0 - d0 / PDoubleOps) * arg5.intensity * 0.8);
            AAsVoid(
               arg0,
               class_243xxx.method_1019(class_243xxxxx),
               class_243xxxx.method_1019(class_243xxxxx),
               class_243xxxx.method_1020(class_243xxxxx),
               class_243xxx.method_1020(class_243xxxxx),
               i,
               0,
               0,
               i
            );
         }
      }
   }

   private static void AAsVoid(DcStateHelper.Type_l arg0, class_243 arg1, class_243 arg2, class_243 arg3, class_243 arg4, int arg5, int arg6, int arg7, int arg8) {
      arg0.QAsVoid(arg1, arg5);
      arg0.QAsVoid(arg2, arg6);
      arg0.QAsVoid(arg3, arg7);
      arg0.QAsVoid(arg4, arg8);
   }

   private DcStateHelper() {
   }

   public record Type_c(
      String style,
      double duration,
      double width,
      double intensity,
      int primary,
      int secondary,
      boolean halo,
      boolean sparks,
      boolean smoothing,
      int subdivisions
   ) {
   }

   public record Type_g(DcStateHelper.Type_l body, DcStateHelper.Type_l light) {
      public static final DcStateHelper.Type_g EMPTY = new DcStateHelper.Type_g(new DcStateHelper.Type_l(0), new DcStateHelper.Type_l(0));

      public int vertices() {
         return this.body.DAsInt() + this.light.DAsInt();
      }
   }

   public static final class Type_l {
      private final float[] R;
      private final int[] h;
      private int C;

      private Type_l(int arg1) {
         this.R = new float[arg1 * 3];
         this.h = new int[arg1];
      }

      public int DAsInt() {
         return this.C;
      }

      public boolean AAsBoolean() {
         return this.C == 0;
      }

      public float NAsFloat(int arg1) {
         return this.R[arg1 * 3];
      }

      public float ZAsFloat(int arg1) {
         return this.R[arg1 * 3 + 1];
      }

      public float JAsFloat(int arg1) {
         return this.R[arg1 * 3 + 2];
      }

      public int BAsInt(int arg1) {
         return this.h[arg1];
      }

      private void QAsVoid(class_243 arg1, int arg2) {
         this.R[this.C * 3] = (float)arg1.field_1352;
         this.R[this.C * 3 + 1] = (float)arg1.field_1351;
         this.R[this.C * 3 + 2] = (float)arg1.field_1350;
         this.h[this.C++] = arg2;
      }
   }

   private record Type_o(class_243 tip, class_243 axis, double width, int color, double opacity) {
      class_243 atAsVec3d(double arg1) {
         return this.tip.method_1019(this.axis.method_1021(this.width * arg1));
      }
   }
}
