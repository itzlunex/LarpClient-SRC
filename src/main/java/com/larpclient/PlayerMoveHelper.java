package com.larpclient;

import java.util.function.DoubleSupplier;
import net.minecraft.class_1101;
import net.minecraft.class_1113;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import net.minecraft.class_1113.class_1114;

public final class PlayerMoveHelper extends class_1101 {
   private final DoubleSupplier W;
   private final int i;
   private int l = -1;

   public PlayerMoveHelper(EmoteCatalog.Type_a arg1, DoubleSupplier arg2, int arg3) {
      super(class_3414.method_47908(arg1.music()), class_3419.field_15248, class_1113.method_43221());
      this.W = arg2;
      this.i = Math.max(1, arg3);
      this.field_5446 = true;
      this.field_18936 = true;
      this.field_5440 = class_1114.field_5478;
      this.field_5442 = (float)arg2.getAsDouble();
   }

   public void fAsVoid() {
      if (this.l < 0) {
         this.l = this.i;
      }
   }

   public void KAsVoid() {
      this.method_24876();
   }

   public void method_16896() {
      float f = (float)Math.clamp(this.W.getAsDouble(), 0.0, 1.0);
      if (this.l >= 0) {
         if (this.l-- <= 0) {
            this.method_24876();
            return;
         }

         f *= (float)(this.l + 1) / (this.i + 1);
      }

      this.field_5442 = f;
   }

   public boolean method_4785() {
      return true;
   }
}
