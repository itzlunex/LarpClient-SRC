package com.larpclient;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;

final class EntityFilterHelper<T> {
   private final Executor n;
   private final BooleanSupplier N;
   private CompletableFuture<T> X;

   EntityFilterHelper(Executor arg1, BooleanSupplier arg2) {
      this.n = arg1;
      this.N = arg2;
   }

   boolean BAsBoolean(CompletableFuture<T> arg1, BiConsumer<T, Throwable> arg2) {
      if (this.X != null) {
         arg1.cancel(true);
         return false;
      } else {
         this.X = arg1;
         arg1.whenComplete((arg3, arg4) -> this.n.execute(() -> {
            if (this.X == arg1) {
               this.X = null;
               if (this.N.getAsBoolean()) {
                  arg2.accept((T)arg3, arg4);
               }
            }
         }));
         return true;
      }
   }

   void dAsVoid() {
      CompletableFuture completablefuture = this.X;
      this.X = null;
      if (completablefuture != null) {
         completablefuture.cancel(true);
      }
   }
}
