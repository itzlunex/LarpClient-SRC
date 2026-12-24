package com.larpclient;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class Vec3TrackHelper {
   public static final double D = 1.5;
   public static final double B = 0.03;
   public static final double A = 0.99;
   public static final double Z = 0.8;
   public static final double p = 0.0172275;
   public static final double P = 0.10000000149011612;
   public static final int s = 60;
   static final int G = 8;
   static final double h = 0.15625;
   static final double o = 0.15000000596046448;
   static final double c = 0.3125;
   static final double m = 0.30000001192092896;
   static final double R = 1.7999999523162842;
   private static final double a = 0.0103365;
   private static final class_243[] E = new class_243[]{
      class_243.field_1353,
      new class_243(0.0103365, 0.0, 0.0),
      new class_243(-0.0103365, 0.0, 0.0),
      new class_243(0.0, 0.0103365, 0.0),
      new class_243(0.0, -0.0103365, 0.0),
      new class_243(0.0, 0.0, 0.0103365),
      new class_243(0.0, 0.0, -0.0103365)
   };
   public static final Vec3TrackHelper.Type_q Y = new Vec3TrackHelper.Type_t();

   public static Vec3TrackHelper.Type_d FAsOi_Type_d(Vec3TrackHelper.Type_x arg0, Vec3TrackHelper.Type_q arg1) {
      Vec3TrackHelper.Type_d oi$type_d = new Vec3TrackHelper.Type_d();
      class_243 class_243 = arg0.position();
      class_243 class_243x = arg0.velocity();

      for (int i = 0; i < 60; i++) {
         double d0 = arg1.water(class_243) ? 0.8 : 0.99;
         class_243x = new class_243(class_243x.field_1352, class_243x.field_1351 - 0.03, class_243x.field_1350).method_1021(d0);
         class_243 class_243xx = class_243.method_1019(class_243x);
         double d1 = arg1.clip(class_243, class_243xx);
         oi$type_d.S[i] = class_243;
         oi$type_d.Z[i] = d1 < 1.0 ? class_243.method_1019(class_243x.method_1021(d1)) : class_243xx;
         oi$type_d.t[i] = NAsDouble(arg0.age() + i + 1);
         oi$type_d.b = i + 1;
         if (d1 < 1.0) {
            oi$type_d.P = oi$type_d.Z[i];
            break;
         }

         class_243 = class_243xx;
      }

      return oi$type_d;
   }

   public static List<Vec3TrackHelper.Type_d> wAsList(Vec3TrackHelper.Type_x arg0, Vec3TrackHelper.Type_q arg1) {
      ArrayList arraylist = new ArrayList(3);
      arraylist.add(FAsOi_Type_d(arg0, arg1));
      arraylist.add(FAsOi_Type_d(arg0.step(arg1), arg1));
      if (arg0.age() > 0) {
         arraylist.add(FAsOi_Type_d(arg0.back(), arg1));
      }

      return arraylist;
   }

   public static List<Vec3TrackHelper.Type_d> NAsList(class_243 arg0, class_243 arg1, class_243 arg2, int arg3, Vec3TrackHelper.Type_q arg4) {
      List list = wAsList(Vec3TrackHelper.Type_x.thrown(arg0, arg1, arg2).after(arg3, arg4), arg4);

      for (int i = 1; i < E.length; i++) {
         list.add(FAsOi_Type_d(Vec3TrackHelper.Type_x.thrown(arg0, arg1.method_1019(E[i]), arg2).after(arg3, arg4), arg4));
      }

      return list;
   }

   public static List<Vec3TrackHelper.Type_d> jAsList(class_243 arg0, class_243 arg1, class_243 arg2, Vec3TrackHelper.Type_q arg3) {
      ArrayList arraylist = new ArrayList(E.length);

      for (class_243 class_243 : E) {
         arraylist.add(FAsOi_Type_d(Vec3TrackHelper.Type_x.thrown(arg0, arg1.method_1019(class_243), arg2), arg3));
      }

      return arraylist;
   }

   public static Vec3TrackHelper.Type_y iAsOi_Type_y(class_243 arg0, float arg1, float arg2, class_243 arg3, Vec3TrackHelper.Type_q arg4, double arg5) {
      float f = Math.max(-90.0F, Math.min(arg2, 0.0F));
      int i = 0;

      while (true) {
         float f1 = Math.max(-90.0F, f - i);
         class_243 class_243 = uAsVec3d(arg1, f1);
         if (nAsOi_Type_r(FAsOi_Type_d(Vec3TrackHelper.Type_x.thrown(arg0, class_243, arg3), arg4), arg0, class_243.method_1021(1.5).method_1019(arg3), arg4) != null) {
            Vec3TrackHelper.Type_v oi$type_v = uAsOi_Type_v(jAsList(arg0, class_243, arg3, arg4), arg0, arg3, class_243, arg4);
            if (oi$type_v != null && oi$type_v.reliability() >= arg5) {
               return new Vec3TrackHelper.Type_y(f1, oi$type_v);
            }
         }

         if (f1 <= -90.0F) {
            return null;
         }

         i++;
      }
   }

   public static double NAsDouble(int arg0) {
      return Math.max(0.0F, Math.min(0.3F, (arg0 - 2) / 20.0F));
   }

   static class_238 KAsBox(class_243 arg0) {
      return new class_238(
         arg0.field_1352 - 0.15625,
         arg0.field_1351 - 0.15000000596046448,
         arg0.field_1350 - 0.15625,
         arg0.field_1352 + 0.15625,
         arg0.field_1351 - 0.15000000596046448 + 0.3125,
         arg0.field_1350 + 0.15625
      );
   }

   static class_238 qAsBox(class_243 arg0) {
      return new class_238(
         arg0.field_1352 - 0.30000001192092896,
         arg0.field_1351,
         arg0.field_1350 - 0.30000001192092896,
         arg0.field_1352 + 0.30000001192092896,
         arg0.field_1351 + 1.7999999523162842,
         arg0.field_1350 + 0.30000001192092896
      );
   }

   public static class_243 uAsVec3d(float arg0, float arg1) {
      float f = 0.017453292F;
      return new class_243(
            -class_3532.method_15374(arg0 * f) * class_3532.method_15362(arg1 * f),
            -class_3532.method_15374(arg1 * f),
            class_3532.method_15362(arg0 * f) * class_3532.method_15362(arg1 * f)
         )
         .method_1029();
   }

   public static Vec3TrackHelper.Type_r nAsOi_Type_r(Vec3TrackHelper.Type_d arg0, class_243 arg1, class_243 arg2, Vec3TrackHelper.Type_q arg3) {
      for (int i = 0; i < arg0.b; i++) {
         class_243 class_243 = arg1.method_1019(arg2.method_1021(i));
         if (!KAsBox(class_243).method_1014(arg0.t[i]).method_992(arg0.S[i], arg0.Z[i]).isEmpty()) {
            if (i > 0 && arg3.clip(arg1, class_243) < 1.0) {
               return null;
            }

            class_243 class_243x = arg0.S[i];
            boolean flag = qAsBox(class_243x).method_1014(NAsDouble(i + 1)).method_992(class_243, class_243.method_1019(arg2)).isPresent();
            return new Vec3TrackHelper.Type_r(i + 1, class_243x, flag);
         }
      }

      return null;
   }

   public static Vec3TrackHelper.Type_v uAsOi_Type_v(List<Vec3TrackHelper.Type_d> arg0, class_243 arg1, class_243 arg2, class_243 arg3, Vec3TrackHelper.Type_q arg4) {
      class_243 class_243 = arg3.method_1029();
      Vec3TrackHelper.Type_r oi$type_r = nAsOi_Type_r(arg0.get(0), arg1, class_243.method_1021(1.5).method_1019(arg2), arg4);
      return oi$type_r == null ? null : OAsOi_Type_v(arg0, arg1, arg2, class_243, oi$type_r);
   }

   private static Vec3TrackHelper.Type_v OAsOi_Type_v(List<Vec3TrackHelper.Type_d> arg0, class_243 arg1, class_243 arg2, class_243 arg3, Vec3TrackHelper.Type_r arg4) {
      int i = 0;
      int j = 0;

      for (Vec3TrackHelper.Type_d oi$type_d : arg0) {
         for (class_243 class_243 : E) {
            j++;
            if (nAsOi_Type_r(oi$type_d, arg1, arg3.method_1019(class_243).method_1021(1.5).method_1019(arg2), Y) != null) {
               i++;
            }
         }
      }

      return new Vec3TrackHelper.Type_v(arg3, arg4, i, j);
   }

   public static Vec3TrackHelper.Type_v SAsOi_Type_v(List<Vec3TrackHelper.Type_d> arg0, class_243 arg1, class_243 arg2, Vec3TrackHelper.Type_q arg3) {
      Vec3TrackHelper.Type_d oi$type_d = arg0.get(0);
      class_243 class_243 = arg1.method_1031(0.0, 0.0062499940395355225, 0.0);
      ArrayList arraylist = new ArrayList();

      for (int i = 1; i < oi$type_d.b; i++) {
         class_243 class_243x = class_243.method_1019(arg2.method_1021(i));
         class_243 class_243xx = oi$type_d.S[i];
         class_243 class_243xxx = oi$type_d.Z[i].method_1020(class_243xx);
         double d0 = class_243xxx.method_1027();
         if (!(d0 < 1.0E-9)) {
            class_243 class_243xxxx = class_243xx.method_1020(class_243x);
            double d1 = 1.5 * i;
            double d2 = 2.0 * class_243xxx.method_1026(class_243xxxx);
            double d3 = class_243xxxx.method_1027() - d1 * d1;
            double d4 = d2 * d2 - 4.0 * d0 * d3;
            if (!(d4 < 0.0)) {
               double d5 = (0.15625 + oi$type_d.t[i]) / Math.sqrt(d0);
               double d6 = Math.sqrt(d4);

               for (double d7 : new double[]{(-d2 - d6) / (2.0 * d0), (-d2 + d6) / (2.0 * d0)}) {
                  if (d7 >= -d5 && d7 <= 1.0 + d5) {
                     arraylist.add(class_243xx.method_1019(class_243xxx.method_1021(d7)).method_1020(class_243x));
                  }
               }
            }
         }
      }

      ArrayList<Vec3TrackHelper.Type_v> arraylist1 = new ArrayList<>();

      for (Object _o : arraylist) {
         class_243 class_243x = (class_243)_o;
         if (!(class_243x.method_1027() < 1.0E-12)) {
            class_243 class_243xx = class_243x.method_1029();
            Vec3TrackHelper.Type_r oi$type_r = nAsOi_Type_r(oi$type_d, arg1, class_243xx.method_1021(1.5).method_1019(arg2), arg3);
            if (oi$type_r != null) {
               arraylist1.add(new Vec3TrackHelper.Type_v(class_243xx, oi$type_r, 0, 0));
            }
         }
      }

      arraylist1.sort(Comparator.comparingInt(var0x -> var0x.nominal().tick()));
      Vec3TrackHelper.Type_v oi$type_v = null;

      for (int j = 0; j < Math.min(8, arraylist1.size()); j++) {
         Vec3TrackHelper.Type_v oi$type_vx = OAsOi_Type_v(arg0, arg1, arg2, arraylist1.get(j).direction(), arraylist1.get(j).nominal());
         if (oi$type_v == null || oi$type_vx.score() > oi$type_v.score()) {
            oi$type_v = oi$type_vx;
         }
      }

      return oi$type_v;
   }

   private Vec3TrackHelper() {
   }

   public static final class Type_d {
      final class_243[] S = new class_243[60];
      final class_243[] Z = new class_243[60];
      final double[] t = new double[60];
      int b;
      class_243 P;

      public int IAsInt() {
         return this.b;
      }

      public class_243 BAsVec3d() {
         return this.P;
      }
   }

   public interface Type_q {
      double clip(class_243 arg1, class_243 arg2);

      boolean water(class_243 arg1);
   }

   public record Type_r(int tick, class_243 point, boolean burst) {
   }

   private static final class Type_t implements Vec3TrackHelper.Type_q {
      @Override
      public double clip(class_243 arg1, class_243 arg2) {
         return 1.0;
      }

      @Override
      public boolean water(class_243 arg1) {
         return false;
      }
   }

   public record Type_v(class_243 direction, Vec3TrackHelper.Type_r nominal, int score, int samples) {
      public double reliability() {
         return this.samples == 0 ? 0.0 : (double)this.score / this.samples;
      }
   }

   public record Type_x(class_243 position, class_243 velocity, int age) {
      public static Vec3TrackHelper.Type_x thrown(class_243 arg0, class_243 arg1, class_243 arg2) {
         return new Vec3TrackHelper.Type_x(arg0.method_1023(0.0, 0.10000000149011612, 0.0), arg1.method_1021(1.5).method_1019(arg2), 0);
      }

      public Vec3TrackHelper.Type_x step(Vec3TrackHelper.Type_q arg1) {
         double d0 = arg1.water(this.position) ? 0.8 : 0.99;
         class_243 class_243 = new class_243(this.velocity.field_1352, this.velocity.field_1351 - 0.03, this.velocity.field_1350).method_1021(d0);
         return new Vec3TrackHelper.Type_x(this.position.method_1019(class_243), class_243, this.age + 1);
      }

      public Vec3TrackHelper.Type_x back() {
         return new Vec3TrackHelper.Type_x(this.position.method_1020(this.velocity), this.velocity.method_1021(1.0101010101010102).method_1031(0.0, 0.03, 0.0), this.age - 1);
      }

      public Vec3TrackHelper.Type_x after(int arg1, Vec3TrackHelper.Type_q arg2) {
         Vec3TrackHelper.Type_x oi$type_x = this;

         for (int i = 0; i < arg1; i++) {
            oi$type_x = oi$type_x.step(arg2);
         }

         return oi$type_x;
      }
   }

   public record Type_y(float pitch, Vec3TrackHelper.Type_v plan) {
   }
}
