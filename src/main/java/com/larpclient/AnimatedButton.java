package com.larpclient;

import java.util.function.Consumer;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4185;

public final class AnimatedButton extends class_4185 {
   private final AnimatedButton.Type_u f;
   private final SmoothValue Z = new SmoothValue(0.0);
   private NetworkHandlerHelper.Type_q q = NetworkHandlerHelper.Type_q.REST;
   private double r;
   public Consumer<class_332> C;

   public AnimatedButton(class_2561 arg1, AnimatedButton.Type_u arg2, Runnable arg3, MenuLayout.Type_c arg4) {
      super(arg4.x(), arg4.y(), arg4.width(), arg4.height(), arg1, var1x -> arg3.run(), field_40754);
      this.f = arg2;
   }

   public static int zAsInt(AnimatedButton.Type_u arg0, double arg1) {
      int i = switch (arg0) {
         case PRIMARY -> -2171170;
         case SECONDARY -> -5592406;
         case QUIET -> -6513508;
         case SESSION -> -3618616;
      };
      return ColorMath.xAsInt(i, -657931, arg1);
   }

   public static int lAsInt(double arg0, boolean arg2) {
      return arg2 ? -657931 : ColorMath.XAsInt(-3092272, arg0 * 0.65);
   }

   public static void LAsVoid(class_332 arg0, float arg1, int arg2, float arg3, int arg4) {
      if (!(arg3 <= 0.0F) && arg4 >>> 24 != 0) {
         arg0.method_51448().pushMatrix();

         try {
            arg0.method_51448().translate(arg1, arg2);
            arg0.method_51448().scale(arg3 / 2.0F, 1.0F);
            arg0.method_25294(-1, 0, 1, 1, arg4);
         } finally {
            arg0.method_51448().popMatrix();
         }
      }
   }

   public void rAsVoid(NetworkHandlerHelper.Type_q arg1) {
      this.q = arg1;
   }

   public double eAsDouble() {
      return this.q.alpha();
   }

   public double HAsDouble() {
      return this.r;
   }

   public void method_75752(class_332 arg1, int arg2, int arg3, float arg4) {
      if (!(this.q.alpha() <= 0.0)) {
         arg1.method_51448().pushMatrix();

         try {
            float f = this.method_46426() + this.method_25368() / 2.0F;
            float f1 = this.method_46427() + this.method_25364() / 2.0F;
            arg1.method_51448().translate((float)(f + this.q.x()), (float)(f1 + this.q.y()));
            arg1.method_51448().rotate((float)this.q.rotation());
            arg1.method_51448().scale((float)this.q.scaleX(), (float)this.q.scaleY());
            arg1.method_51448().translate(-f, -f1);
            this.wAsVoid(arg1);
         } finally {
            arg1.method_51448().popMatrix();
         }
      }
   }

   private void wAsVoid(class_332 arg1) {
      boolean flag = LarpClient.CAsLarpClient().fAsBo().yAsN7().Z;
      boolean flag1 = class_310.method_1551().method_48186().method_48183();
      int i = this.field_22763 && this.method_25370() && flag1 ? 1 : 0;
      double d0 = this.field_22763 && this.method_49606() && !flag1 ? 1.0 : 0.0;
      double d1 = flag ? this.Z.bAsDouble(d0, 140) : d0;
      if (i != 0) {
         d1 = 1.0;
      }

      this.r = d1;
      if (this.C != null) {
         this.C.accept(arg1);
      } else {
         int j = this.method_46426();
         int k = this.method_46427();
         int l = this.method_25368();
         int i1 = this.method_25364();
         String s = TextDrawing.sAsString(this.method_25369().getString(), l - 40, TextDrawing.Type_x.MEDIUM);
         int j1 = TextDrawing.qAsInt(s, TextDrawing.Type_x.MEDIUM);
         int k1 = k + (i1 - 9) / 2;
         TextDrawing.oAsVoid(arg1, s, j + (l - j1) / 2, k1, ColorMath.pAsInt(zAsInt(this.f, d1), this.q.alpha()), TextDrawing.Type_x.MEDIUM);
         if (d1 > 0.0) {
            LAsVoid(arg1, j + l / 2.0F, Math.min(k1 + 13, k + i1 - 1), (float)(j1 * d1), ColorMath.pAsInt(lAsInt(d1, i != 0), this.q.alpha()));
         }
      }
   }

   public static enum Type_u {
      PRIMARY,
      SECONDARY,
      QUIET,
      SESSION;
   }
}
