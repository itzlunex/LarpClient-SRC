package com.larpclient;

import com.larpclient.module.SelfVisuals;
import net.minecraft.class_12075;
import org.joml.Vector4fc;

public final class EntityMaterialRenderer {
   private static EntityMaterialRenderer.Type_l P = new EntityMaterialRenderer.Type_l(0.65, 0.78, 0.8, 0.18, false);
   private static double x;
   private static int K = -7891281;
   private static int n = -1;

   public static void jAsVoid(class_12075 arg0) {
      SelfVisuals selfvisuals = SelfVisuals.zAsSelfVisuals();
      if (selfvisuals != null) {
         P = new EntityMaterialRenderer.Type_l(
            selfvisuals.G.getValue(), selfvisuals.g.getValue(), selfvisuals.P.getValue(), selfvisuals.l.getValue(), selfvisuals.p.getValue()
         );
      }

      x = HighResClock.RAsDouble();
      if (RenderContext.QAsBoolean()) {
         Vector4fc vector4fc = RenderContext.VAsVector4fc();
         K = 0xFF000000
            | Math.clamp((long)Math.round(vector4fc.x() * 255.0F), 0, 255) << 16
            | Math.clamp((long)Math.round(vector4fc.y() * 255.0F), 0, 255) << 8
            | Math.clamp((long)Math.round(vector4fc.z() * 255.0F), 0, 255);
      }
   }

   public static boolean YAsBoolean() {
      if (n == BloomQuality.J) {
         return false;
      } else {
         try {
            CosmeticSubmissionHandler.fAsVoid();
            return true;
         } catch (RuntimeException runtimeexception) {
            n = BloomQuality.J;
            ClientLog.lAsVoid("Liquid Glass", "Standard material unavailable; native skin retained until resource reload", runtimeexception);
            return false;
         }
      }
   }

   public static boolean kAsBoolean() {
      return P.armor;
   }

   public static void sAsVoid(RuntimeException arg0) {
      n = BloomQuality.J;
      ClientLog.lAsVoid("Liquid Glass", "Material submission failed; native geometry retained until resource reload", arg0);
   }

   public static int rAsInt(SelfVisuals arg0, double arg1) {
      return (int)(Math.clamp(arg1, 0.0, 1.0) * 255.0) << 24 | (int)(P.gloss * 255.0) << 16 | (int)(P.edge * 255.0) << 8 | (int)(P.iridescence * 255.0);
   }

   public static double qAsDouble(SelfVisuals arg0) {
      return x * P.flow % 6.283185307179586;
   }

   public static int IAsInt() {
      return K >>> 8 & 65535;
   }

   public static int YAsInt() {
      return K & 0xFF;
   }

   private EntityMaterialRenderer() {
   }

   private record Type_l(double flow, double gloss, double edge, double iridescence, boolean armor) {
   }
}
