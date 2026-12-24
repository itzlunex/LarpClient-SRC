package com.larpclient;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientWorldEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientWorldEvents.AfterClientWorldChange;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.minecraft.class_1923;
import net.minecraft.class_2818;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_6606;

public final class ChunkLightCapture {
   private static final GuiDrawHelper q = new GuiDrawHelper();
   private static class_638 B;
   private static boolean l;

   public static void CAsVoid() {
      if (!l) {
         l = true;
         ClientWorldEvents.AFTER_CLIENT_WORLD_CHANGE.register((AfterClientWorldChange)(arg0, arg1) -> HAsS(arg1));
         ClientChunkEvents.CHUNK_UNLOAD.register((Unload)(arg0, arg1) -> {
            if (arg0 == B) {
               q.GAsVoid(arg1.method_12004().method_8324());
            }
         });
         ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(arg0, arg1) -> {
            q.YAsVoid();
            B = null;
         });
      }
   }

   public static GuiDrawHelper HAsS(class_638 arg0) {
      if (arg0 != B) {
         q.YAsVoid();
         B = arg0;
      }

      return q;
   }

   public static void RAsVoid(class_638 arg0, int arg1, int arg2, class_6606 arg3) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (arg0 != null && class_310.field_1687 == arg0 && class_310.field_1724 != null && class_310.method_18854()) {
         try {
            class_1923 class_1923 = class_310.field_1724.method_31476();
            GuiDrawHelper s = HAsS(arg0);
            s.UAsVoid(
               var2x -> {
                  class_1923 class_1923x = new class_1923(var2x);
                  return Math.abs((long)class_1923x.field_9181 - class_1923.field_9181) <= 12L
                     && Math.abs((long)class_1923x.field_9180 - class_1923.field_9180) <= 12L
                     && arg0.method_2935().method_21730(class_1923x.field_9181, class_1923x.field_9180) != null;
               }
            );
            if (Math.abs((long)arg1 - class_1923.field_9181) > 12L
               || Math.abs((long)arg2 - class_1923.field_9180) > 12L
               || arg0.method_2935().method_21730(arg1, arg2) == null) {
               return;
            }

            s.vAsVoid(arg1, arg2, (arg0.method_31607() >> 4) - 1, arg3.method_38608(), arg3.method_38609(), arg3.method_38610());
         } catch (RuntimeException runtimeexception) {
            ClientLog.hAsVoid("BaseFinding", "Received light capture failed; ordinary block scans remain available", runtimeexception);
         }
      }
   }

   private ChunkLightCapture() {
   }
}
