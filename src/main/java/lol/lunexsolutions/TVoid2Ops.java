package lol.lunexsolutions;

import java.nio.ByteBuffer;
import java.util.Arrays;
import net.minecraft.class_243;

public final class TVoid2Ops {
   public static final int t = 48;
   public static final int W = 800;
   private final class_243[] m = new class_243[47];
   private final double[] o = new double[47];
   private int i;
   private int X;
   private int L = -1;
   private class_243 H;
   private class_243 g;
   private class_243 w;
   private double l = 0.0 / 0.0;

   public int dAsInt() {
      return this.i;
   }

   public void Obf_863015af() {
      Arrays.fill(this.m, null);
      this.i = this.X = 0;
      this.H = this.g = this.w = null;
      this.L = -1;
      this.l = 0.0 / 0.0;
   }

   public void vAsVoid(class_243 arg1, boolean arg2, double arg3, double arg5) {
      if (Double.isFinite(arg3) && Double.isFinite(arg1.field_1352 + arg1.field_1351 + arg1.field_1350)) {
         if (Double.isFinite(this.l) && (arg3 < this.l || this.H != null && this.H.method_1025(arg1) > 9.0)) {
            this.Obf_863015af();
         }

         this.l = arg3;
         this.H = arg1;

         for (int i = 0; i < this.m.length; i++) {
            if (this.m[i] != null && arg3 - this.o[i] >= arg5) {
               this.m[i] = null;
               this.i--;
            }
         }

         this.w = arg2 ? arg1 : null;
         if (!arg2) {
            this.g = null;
         } else if (this.g != null && this.g.method_1025(arg1) < 0.2025 && this.m[this.L] != null) {
            this.o[this.L] = arg3;
         } else {
            if (this.m[this.X] == null) {
               this.i++;
            }

            this.m[this.X] = arg1;
            this.o[this.X] = arg3;
            this.L = this.X;
            this.X = (this.X + 1) % this.m.length;
            this.g = arg1;
         }
      } else {
         this.Obf_863015af();
      }
   }

   public void DAsVoid(ByteBuffer arg1, class_243 arg2, class_243 arg3, double arg4, double arg6, boolean arg8) {
      int i = 0;
      float f = 1.0F / 0.0F;
      float f1 = f;
      float f2 = -1.0F / 0.0F;
      float f3 = f2;
      int j = arg1.position();
      arg1.position(j + 32);

      for (int k = -1; k < this.m.length; k++) {
         class_243 class_243 = k < 0 ? (this.w == null ? null : arg3) : this.m[k];
         float f4 = k < 0 ? 1.0F : (float)Math.clamp(1.0 - (arg4 - this.o[k]) / Math.max(0.1, arg6), 0.0, 1.0);
         f4 = f4 >= 0.35F ? 1.0F : f4 / 0.35F;
         if (arg8 && class_243 != null && !(f4 <= 0.0F) && !(class_243.method_1025(arg2) > 9216.0)) {
            float f5 = (float)(class_243.field_1352 - arg2.field_1352);
            float f6 = (float)(class_243.field_1351 - arg2.field_1351);
            float f7 = (float)(class_243.field_1350 - arg2.field_1350);
            arg1.putFloat(f5).putFloat(f6).putFloat(f7).putFloat(f4);
            f = Math.min(f, f5);
            f2 = Math.max(f2, f5);
            f1 = Math.min(f1, f7);
            f3 = Math.max(f3, f7);
            i++;
         }
      }

      for (int l = i; l < 48; l++) {
         arg1.putLong(0L).putLong(0L);
      }

      int i1 = arg1.position();
      arg1.position(j);
      arg1.putFloat(i).putFloat(0.0F).putFloat(0.0F).putFloat(0.0F);
      arg1.putFloat(i == 0 ? 0.0F : f - 1.8F).putFloat(i == 0 ? 0.0F : f1 - 1.8F).putFloat(i == 0 ? 0.0F : f2 + 1.8F).putFloat(i == 0 ? 0.0F : f3 + 1.8F);
      arg1.position(i1);
   }
}
