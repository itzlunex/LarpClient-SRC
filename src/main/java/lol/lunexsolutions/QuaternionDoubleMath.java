package lol.lunexsolutions;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.ToDoubleFunction;
import org.joml.Quaterniond;
import org.joml.Quaterniondc;
import org.joml.Vector3d;

public final class QuaternionDoubleMath {
   public static final int M = 32;
   public static final double d = 0.01890625;
   private final ArrayDeque<QuaternionDoubleMath.Type_r> S = new ArrayDeque<>();
   private final Quaterniond F = new Quaterniond();
   private final Vector3d f = new Vector3d();
   private final Vector3d i = new Vector3d();
   private String v = "";
   private QuaternionDoubleMath.Type_x s;
   private int t = 16;
   private int z;
   private int g = -1;
   private boolean R;
   private double h;
   private double C;
   private double J = 1.0;
   private double V;
   private double n;
   private double w = 8.0;
   private QuaternionDoubleMath.Type_x U;
   private double y = 8.0;

   public void QuaternionDoubleMath() {
      this.R = false;
      this.h = this.C = 0.0;
      this.v = "";
      this.g = -1;
      this.z = 0;
      this.s = null;
      this.U = null;
      this.y = 8.0;
      this.S.clear();
   }

   public void nAsVoid(int arg1) {
      this.t = Math.clamp((long)arg1, 4, 32);
      this.wAsVoid();
   }

   public void XVoidOps(double arg1) {
      this.y = Math.clamp(arg1, 0.6, 8.0);
   }

   private void wAsVoid() {
      int i = 1 + (this.t - 4) * 3 / 28;

      while (this.S.size() > i) {
         this.S.removeLast();
      }
   }

   public void UAsVoid(List<String> arg1) {
      String s = arg1.isEmpty() ? "" : arg1.getFirst();
      this.Obf_863015af(arg1, this.v.equals(s) ? this.g : this.g + 1);
   }

   public void Obf_863015af(List<String> arg1, int arg2) {
      String s = arg1.isEmpty() ? "" : arg1.getFirst();
      if (!this.v.equals(s) || this.g != arg2) {
         if (this.s != null && this.s.opacity >= 0.00392156862745098) {
            this.S.addFirst(new QuaternionDoubleMath.Type_r(this.s));
         }

         this.wAsVoid();
         this.v = s;
         this.g = arg2;
         this.z++;
         this.J = this.z % 2 == 0 ? -1.0 : 1.0;
         this.V = this.J * 0.1;
         this.n = 0.17 + 0.035 * Math.sin(this.z * 2.399);
         this.w = Math.min(7.5 + 0.6 * Math.sin(this.z * 1.7), this.y);
         this.h = this.C = 0.0;
         this.R = false;
         this.s = null;
      }
   }

   public List<QuaternionDoubleMath.Type_x> ModuleKeyList(
      double arg1,
      double arg3,
      double arg5,
      Quaterniondc arg7,
      double arg8,
      double arg10,
      double arg12,
      double arg14,
      double arg16,
      ToDoubleFunction<String> arg18
   ) {
      arg16 = Math.clamp(arg16, 0.0, 0.1);
      this.f.set(arg1, arg3, arg5);
      ArrayList arraylist = new ArrayList(5);
      double d0 = 0.65 + this.t / 32.0 * 0.65;
      Iterator iterator = this.S.iterator();

      while (iterator.hasNext()) {
         QuaternionDoubleMath.Type_r QuaternionDoubleMath$type_r = (QuaternionDoubleMath.Type_r)iterator.next();
         QuaternionDoubleMath$type_r.n += arg16;
         if (QuaternionDoubleMath$type_r.n >= d0) {
            iterator.remove();
         } else {
            double PDoubleOps = ODoubleOps.ODoubleOps(QuaternionDoubleMath$type_r.n / d0);
            QuaternionDoubleMath.Type_x QuaternionDoubleMath$type_x = QuaternionDoubleMath$type_r.O;
            double d3 = QuaternionDoubleMath$type_x.opacity * (1.0 - PDoubleOps);
            if (d3 >= 0.00392156862745098) {
               arraylist.add(this.GAsRv_Type_x(QuaternionDoubleMath$type_x, d3, QuaternionDoubleMath$type_x.age, QuaternionDoubleMath$type_r.n / d0));
            }
         }
      }

      if (this.v.isBlank()) {
         return List.copyOf(arraylist);
      } else {
         if (!this.R) {
            double d6 = Math.clamp(Math.abs(arg8), 0.1, 8.0);
            double d2 = Math.clamp(Math.abs(arg10), 0.1, 8.0);
            double Obf_e9a65e8b = 0.7 * Math.clamp(d6 / d2, 0.25, 4.0);
            double VoidPredicate3 = 0.75 + Math.clamp(arg14, 0.0, 2.2) * 0.25;
            this.i.set(this.V * d6 * this.w, this.n * d2 * this.w, -this.w).rotate(arg7);
            this.F.set(arg7).rotateXYZ(0.07 * Math.sin(this.z * 1.7), this.J * 0.16 * VoidPredicate3, this.J * 0.1 * VoidPredicate3);
            double Obf_37bd83b7 = 0.098 * this.w / 0.75625 * arg12;
            Obf_37bd83b7 = Math.min(Obf_37bd83b7, 1.3 * Obf_e9a65e8b * this.w / (0.01890625 * Math.max(1.0, arg18.applyAsDouble(this.v))));
            Obf_37bd83b7 = Math.min(Obf_37bd83b7, 0.154 * this.w / 0.75625);
            this.U = new QuaternionDoubleMath.Type_x(this.v, this.i.x, this.i.y, this.i.z, Obf_37bd83b7, 1.0, this.F.x, this.F.y, this.F.z, this.F.w, 0.0, 0.0);
            this.R = true;
         }

         this.h = Math.min(1.0, this.h + arg16 / 0.28);
         this.C += arg16;
         QuaternionDoubleMath.Type_x QuaternionDoubleMath$type_x = new QuaternionDoubleMath.Type_x(
            this.v, this.U.x, this.U.y, this.U.z, this.U.scale, ODoubleOps.ODoubleOps(this.h), this.U.qx, this.U.MatrixStackHelper, this.U.qz, this.U.qw, this.C, 0.0
         );
         this.s = QuaternionDoubleMath$type_x;
         if (QuaternionDoubleMath$type_x.opacity >= 0.00392156862745098) {
            arraylist.add(this.GAsRv_Type_x(QuaternionDoubleMath$type_x, QuaternionDoubleMath$type_x.opacity, this.C, 0.0));
         }

         return List.copyOf(arraylist);
      }
   }

   private QuaternionDoubleMath.Type_x GAsRv_Type_x(QuaternionDoubleMath.Type_x arg1, double arg2, double arg4, double arg6) {
      return new QuaternionDoubleMath.Type_x(arg1.text, this.f.x + arg1.x, this.f.y + arg1.y, this.f.z + arg1.z, arg1.scale, arg2, arg1.qx, arg1.MatrixStackHelper, arg1.qz, arg1.qw, arg4, arg6);
   }

   private static final class Type_r {
      final QuaternionDoubleMath.Type_x O;
      double n;

      Type_r(QuaternionDoubleMath.Type_x arg1) {
         this.O = arg1;
      }
   }

   public record Type_x(
      String text, double x, double y, double z, double scale, double opacity, double qx, double MatrixStackHelper, double qz, double qw, double age, double exit
   ) {
   }
}
