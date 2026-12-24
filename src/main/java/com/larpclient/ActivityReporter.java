package com.larpclient;

import com.google.gson.JsonObject;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1657;
import net.minecraft.class_2663;
import net.minecraft.class_310;
import net.minecraft.class_642;
import net.minecraft.class_8143;

public final class ActivityReporter {
   private static ActivityReporter V;
   private final ActivityQueueStore w;
   private final CompletableFuture<JsonObject> C;
   private ActivityPreferenceSync s;
   private long v;
   private long I;
   private long h = -1L;
   private Object J;
   private boolean E;

   private ActivityReporter() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      this.w = new ActivityQueueStore(
         FabricLoader.getInstance().getConfigDir().resolve("lunexsolutions/activity.json"),
         var1xx -> class_310.execute(() -> ClientLog.hAsVoid("Activity", var1xx, null))
      );
      this.C = this.w.gAsCompletableFuture();
   }

   public static void mAsVoid() {
      if (V == null) {
         V = new ActivityReporter();
      }
   }

   private static long RAsLong() {
      return System.nanoTime() / 1000000L;
   }

   public static void HAsVoid(class_310 arg0) {
      if (V != null) {
         V.WAsVoid(arg0);
      }
   }

   private void WAsVoid(class_310 arg1) {
      if (!this.E && this.C.isDone()) {
         long i = RAsLong();
         if (this.s == null) {
            this.s = new ActivityPreferenceSync(
               (var1x, var2x) -> this.w
                  .<CompletableFuture<JsonObject>>PAsCompletableFuture(
                     () -> {
                        CloudRequestContext cloudrequestcontext = SessionManager.sAsXe();
                        if (!cloudrequestcontext.CAsString().equals(var1x)) {
                           throw new AuthException(401, "UNAUTHENTICATED");
                        } else {
                           return PlatformService.x
                              .o
                              .xAsCompletableFuture(
                                 var2x == null ? "GET" : "POST",
                                 var2x == null ? "/api/activity/preferences" : "/api/activity",
                                 var2x,
                                 true,
                                 null,
                                 cloudrequestcontext
                              );
                        }
                     }
                  )
                  .thenCompose(arg0 -> (CompletionStage<JsonObject>)arg0),
               arg0 -> ClientLog.XAsVoid("Activity", arg0),
               this.C.join()
            );
         }

         if (i >= this.v) {
            this.v = i + 1000L;
            if (this.J != arg1.field_1687) {
               this.J = arg1.field_1687;
               this.s.JAsVoid();
            }

            class_642 class_642 = arg1.method_1558();
            String s = arg1.field_1724 != null && arg1.field_1687 != null && !arg1.method_1542() && class_642 != null ? class_642.field_3761 : null;
            this.s.bAsVoid(SessionManager.MAsString(), s, s != null && !arg1.method_1493(), i, System.currentTimeMillis());
            if (i >= this.I || this.h != this.s.eAsLong()) {
               this.h = this.s.eAsLong();
               this.I = i + 30000L;
               this.w.oAsVoid(this.s.fAsJsonObject());
            }
         }
      }
   }

   public static void pAsVoid(class_8143 arg0) {
      ActivityReporter activityreporter = V;
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (activityreporter != null && activityreporter.s != null && class_310.field_1687 != null && class_310.field_1724 != null) {
         if (activityreporter.J != class_310.field_1687) {
            activityreporter.J = class_310.field_1687;
            activityreporter.s.JAsVoid();
         }

         if (class_310.field_1687.method_8469(arg0.comp_1267()) instanceof class_1657 class_1657 && class_1657 != class_310.field_1724) {
            activityreporter.s.DAsVoid(class_1657.method_5667(), arg0.comp_1269() == class_310.field_1724.method_5628(), RAsLong());
         }
      }
   }

   public static void qAsVoid(class_2663 arg0) {
      ActivityReporter activityreporter = V;
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (activityreporter != null && activityreporter.s != null && class_310.field_1687 != null && arg0.method_11470() == 3) {
         if (activityreporter.J != class_310.field_1687) {
            activityreporter.J = class_310.field_1687;
            activityreporter.s.JAsVoid();
         }

         if (arg0.method_11469(class_310.field_1687) instanceof class_1657 class_1657 && class_1657 != class_310.field_1724) {
            activityreporter.s.bAsVoid(class_1657.method_5667(), RAsLong());
         }
      }
   }

   public static void bAsVoid() {
      ActivityReporter activityreporter = V;
      if (activityreporter != null && activityreporter.s != null) {
         activityreporter.s.qAsVoid();
         activityreporter.w.oAsVoid(activityreporter.s.fAsJsonObject());
         activityreporter.J = null;
      }
   }

   public static void lAsVoid() {
      ActivityReporter activityreporter = V;
      if (activityreporter != null) {
         bAsVoid();
         activityreporter.E = true;
         activityreporter.w.close();
      }
   }
}
