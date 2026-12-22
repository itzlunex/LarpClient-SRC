package lol.lunexsolutions.module;

import net.minecraft.class_1268;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;

public final class ModuleVelocityHud {
   private static final long J = 350L;
   private int K;
   private int e = 40;
   private int r = 35;
   private boolean s;
   private long n;
   private int u;
   private float Y;
   private float b;

   public void AAsVoid() {
      this.K++;
   }

   public void GenericVoidOps(int arg1) {
      this.e = Math.max(10, arg1);
      if (this.r == 35 || this.r < 10) {
         this.Obf_863015af();
      }
   }

   private void Obf_863015af() {
      int i = Math.max(2, this.e / 5);
      this.r = this.e + (int)((Math.random() - 0.5) * 2.0 * i);
   }

   public void yAsVoid() {
      if (!this.s && this.K >= this.r) {
         this.s = true;
         this.n = System.currentTimeMillis();
         this.K = 0;
         this.u = 0;
         this.Obf_863015af();
         float f = Math.random() < 0.5 ? -1.0F : 1.0F;
         float f1 = Math.random() < 0.5 ? -1.0F : 1.0F;
         this.Y = f * (2.2F + (float)(Math.random() * 2.3));
         this.b = f1 * (1.2F + (float)(Math.random() * 1.8));
      }

      if (this.s) {
         long i = System.currentTimeMillis() - this.n;
         class_310 class_310 = net.minecraft.class_310.method_1551();
         class_746 class_746 = class_310 == null ? null : class_310.field_1724;
         if (class_746 != null && this.u == 0 && i >= 60L) {
            class_746.method_6104(class_1268.field_5808);
            this.u++;
         }

         if (i >= 350L) {
            this.s = false;
            this.Y = 0.0F;
            this.b = 0.0F;
         }
      }
   }

   public RotationAngles SAsL6(RotationAngles arg1) {
      if (arg1 != null && this.s) {
         long i = System.currentTimeMillis() - this.n;
         float f = Math.min(1.0F, (float)i / 350.0F);
         float f1 = (float)Math.sin(f * 3.141592653589793);
         return new RotationAngles(arg1.n + this.Y * f1, class_3532.method_15363(arg1.m + this.b * f1, -90.0F, 90.0F));
      } else {
         return arg1;
      }
   }

   public void oAsVoid() {
      this.K = 0;
      this.s = false;
      this.u = 0;
      this.Y = 0.0F;
      this.b = 0.0F;
      this.Obf_863015af();
   }

   public boolean UAsBoolean() {
      return this.s;
   }
}
