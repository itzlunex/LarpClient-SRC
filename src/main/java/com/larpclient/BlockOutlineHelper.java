package com.larpclient;

import net.minecraft.class_238;
import net.minecraft.class_243;

public final class BlockOutlineHelper {
   public static BlockOutlineHelper.Type_d kAsM3_Type_d(class_243 arg0, float arg1, float arg2) {
      double d0 = Math.toRadians(arg1);
      class_243 class_243 = new class_243(-Math.sin(d0), 0.0, Math.cos(d0));
      class_243 class_243x = new class_243(class_243.field_1352, Math.clamp(-Math.tan(Math.toRadians(arg2)), -5.0, 5.0), class_243.field_1350);
      return new BlockOutlineHelper.Type_d(arg0.method_1019(class_243.method_1021(0.3)), class_243x.method_1021(0.6 / class_243x.method_1033() + 0.5));
   }

   public static double rAsDouble(class_243 arg0, class_243 arg1, class_238 arg2) {
      return arg2.method_1006(arg0) ? 0.0 : arg2.method_992(arg0, arg1).<Double>map(arg0::method_1025).orElse(1.0 / 0.0);
   }

   public static double XAsDouble(int arg0) {
      return Math.clamp((arg0 - 1) / 20.0, 0.0, 0.3);
   }

   public static class_243 EAsVec3d(class_243 arg0, int arg1) {
      double d0 = arg0.method_1033();
      return arg0.method_1021((d0 > 0.6 ? 0.6 / d0 : 1.0) * Math.min(arg1, 6));
   }

   public static boolean kAsBoolean(double arg0, double arg2, double arg4) {
      return Double.isFinite(arg0) && arg0 > arg2 + 0.75 && arg0 <= arg4;
   }

   public static boolean EAsBoolean(class_243 arg0, class_243 arg1) {
      return arg0.method_18805(1.0, 0.0, 1.0).method_1029().method_1026(arg1.method_18805(1.0, 0.0, 1.0)) < -0.02;
   }

   private BlockOutlineHelper() {
   }

   public record Type_d(class_243 position, class_243 velocity) {
      public class_243 collisionEnd() {
         return this.position.method_1019(this.velocity);
      }

      public BlockOutlineHelper.Type_d next() {
         class_243 class_243 = this.velocity.method_1031(0.0, -0.03, 0.0);
         return new BlockOutlineHelper.Type_d(this.position.method_1019(class_243), class_243.method_1021(0.92));
      }
   }
}
