package com.larpclient;

import java.util.Objects;
import net.minecraft.class_1799;

public final class MixinReflectionBridge {
   private class_1799 x;
   private ChatOverlayHelper.Type_c A;
   private Object W;

   public void FAsVoid() {
      this.x = null;
      this.A = null;
      this.W = null;
   }

   public Object ZAsObject(class_1799 arg1, ChatOverlayHelper.Type_c arg2) {
      if (this.x == null || !class_1799.method_31577(this.x, arg1) || !Objects.equals(this.A, arg2)) {
         this.x = arg1.method_7972();
         this.A = arg2;
         this.W = new Object();
      }

      return this.W;
   }
}
