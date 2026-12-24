package com.larpclient;

import net.minecraft.class_1799;

public final class FakeSpawnerItemAccess {
   private FakeSpawnerItemAccess() {
   }

   public static boolean dAsBoolean(class_1799 arg0) {
      return arg0 != null && (Object)arg0 instanceof FakeSpawnerItemAccess.Type_l w0$type_l && w0$type_l.fakeSpawner$isWithdrawnBone();
   }

   public static void HAsVoid(class_1799 arg0, boolean arg1) {
      if (arg0 != null && !arg0.method_7960() && (Object)arg0 instanceof FakeSpawnerItemAccess.Type_l w0$type_l) {
         w0$type_l.fakeSpawner$setWithdrawnBone(arg1);
      }
   }

   public interface Type_l {
      boolean fakeSpawner$isWithdrawnBone();

      void fakeSpawner$setWithdrawnBone(boolean arg1);
   }
}
