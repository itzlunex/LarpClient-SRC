package lol.lunexsolutions;

import lol.lunexsolutions.module.ViewModel;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_1041;
import net.minecraft.class_10444;
import net.minecraft.class_1268;
import net.minecraft.class_310;
import net.minecraft.class_408;
import net.minecraft.class_4587;
import net.minecraft.class_630;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public final class ViewModelGate {
   private static final long m = 250000000L;
   private static final ViewModelGate.Type_p[] x = new ViewModelGate.Type_p[]{new ViewModelGate.Type_p(), new ViewModelGate.Type_p()};
   private static float s;
   private static float d;
   private static int X;
   private static int E;
   private static long Z;

   public static boolean nAsBoolean() {
      class_310 Lunexheadles = net.minecraft.class_310.method_1551();
      ViewModel viewmodel = ViewModel.qAsViewModel();
      return viewmodel != null
         && viewmodel.isRuntimeActive()
         && Lunexheadles.field_1724 != null
         && Lunexheadles.field_1755 != null
         && Lunexheadles.field_1755.getClass() == class_408.class;
   }

   public static void kAsVoid() {
      if (nAsBoolean()) {
         class_310 Lunexheadles = net.minecraft.class_310.method_1551();
         class_1041 class_1041 = Lunexheadles.method_22683();
         float f = XVoidOps.EntityDistanceCalc();
         if (!(f <= 0.0F) && class_1041.method_4506() > 0) {
            float f1 = (float)Math.tan(Math.toRadians(f) / 2.0);
            d = 1.0F / f1;
            s = d * class_1041.method_4506() / class_1041.method_4489();
            X = class_1041.method_4486();
            E = class_1041.method_4502();
            Z++;
         }
      }
   }

   public static void AAsVoid(class_1268 arg0, boolean arg1, class_4587 arg2, class_10444 arg3) {
      if (nAsBoolean() && d != 0.0F) {
         Matrix4f matrix4f = new Matrix4f(RenderSystem.getModelViewStack()).mul(arg2.method_23760().method_23761());
         ViewModelGate.Type_p ViewModelGate$type_p = wAsLi_Type_p(arg0, arg1);
         Vector3f vector3f = new Vector3f();
         arg3.method_67991(var3x -> ViewModelGate$type_p.PAsVoid(matrix4f.transformPosition(var3x, vector3f)));
      }
   }

   public static void WAsVoid(class_1268 arg0, boolean arg1, class_4587 arg2, class_630 arg3) {
      if (nAsBoolean() && d != 0.0F) {
         Matrix4f matrix4f = new Matrix4f(RenderSystem.getModelViewStack());
         ViewModelGate.Type_p ViewModelGate$type_p = wAsLi_Type_p(arg0, arg1);
         class_4587 class_4587 = new class_4587();
         class_4587.method_34425(arg2.method_23760().method_23761());
         Vector3f vector3f = new Vector3f();
         arg3.method_72152(class_4587, var3x -> ViewModelGate$type_p.PAsVoid(matrix4f.transformPosition(var3x, vector3f)));
      }
   }

   public static void dAsVoid(class_1268 arg0, boolean arg1, class_4587 arg2, float[] arg3, int arg4) {
      if (nAsBoolean() && d != 0.0F) {
         Matrix4f matrix4f = new Matrix4f(RenderSystem.getModelViewStack()).mul(arg2.method_23760().method_23761());
         ViewModelGate.Type_p ViewModelGate$type_p = wAsLi_Type_p(arg0, arg1);
         Vector3f vector3f = new Vector3f();

         for (int i = 0; i < arg3.length; i += 8) {
            ViewModelGate$type_p.PAsVoid(matrix4f.transformPosition(arg4 * arg3[i], arg3[i + 1], arg3[i + 2], vector3f));
         }
      }
   }

   public static ViewModelGate.Type_w YAsLi_Type_w(class_1268 arg0) {
      ViewModelGate.Type_p ViewModelGate$type_p = x[arg0.ordinal()];
      if (ViewModelGate$type_p.d != 0 && System.nanoTime() - ViewModelGate$type_p.v <= 250000000L) {
         double d0 = ViewModelGate$type_p.B / ViewModelGate$type_p.d;
         int i = (int)Math.floor(ViewModelGate$type_p.I);
         int j = (int)Math.floor(ViewModelGate$type_p.E);
         return new ViewModelGate.Type_w(
            arg0,
            ViewModelGate$type_p.U,
            i,
            j,
            Math.max(1, (int)Math.ceil(ViewModelGate$type_p.Y) - i),
            Math.max(1, (int)Math.ceil(ViewModelGate$type_p.s) - j),
            2.0 * d0 / (s * X),
            2.0 * d0 / (d * E)
         );
      } else {
         return null;
      }
   }

   private static ViewModelGate.Type_p wAsLi_Type_p(class_1268 arg0, boolean arg1) {
      ViewModelGate.Type_p ViewModelGate$type_p = x[arg0.ordinal()];
      if (ViewModelGate$type_p.o != Z) {
         ViewModelGate$type_p.QuaternionDoubleMath(Z, arg1);
      }

      ViewModelGate$type_p.v = System.nanoTime();
      return ViewModelGate$type_p;
   }

   private ViewModelGate() {
   }

   private static final class Type_p {
      long o = -1L;
      long v;
      boolean U;
      int d;
      double I;
      double E;
      double Y;
      double s;
      double B;

      void QuaternionDoubleMath(long arg1, boolean arg3) {
         this.o = arg1;
         this.U = arg3;
         this.d = 0;
         this.B = 0.0;
         this.I = this.E = 1.7976931348623157E308;
         this.Y = this.s = -1.7976931348623157E308;
      }

      void PAsVoid(Vector3fc arg1) {
         if (!(arg1.z() > -0.01F)) {
            float f = -arg1.z();
            double d0 = (ViewModelGate.s * arg1.x() / f + 1.0F) / 2.0F * ViewModelGate.X;
            double PDoubleOps = (1.0F - ViewModelGate.d * arg1.y() / f) / 2.0F * ViewModelGate.E;
            this.I = Math.min(this.I, d0);
            this.Y = Math.max(this.Y, d0);
            this.E = Math.min(this.E, PDoubleOps);
            this.s = Math.max(this.s, PDoubleOps);
            this.B += f;
            this.d++;
         }
      }
   }

   public record Type_w(class_1268 hand, boolean left, int x, int y, int width, int height, double unitsPerPixelX, double unitsPerPixelY) {
      public boolean contains(double arg1, double arg3) {
         return arg1 >= this.x && arg3 >= this.y && arg1 < this.x + this.width && arg3 < this.y + this.height;
      }
   }
}
