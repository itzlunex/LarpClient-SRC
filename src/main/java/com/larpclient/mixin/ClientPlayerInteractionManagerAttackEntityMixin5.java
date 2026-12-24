package com.larpclient.mixin;

import com.larpclient.BlockPlaceQueue;
import com.larpclient.FreecamCamera;
import com.larpclient.module.Aura;
import com.larpclient.module.AutoTool;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_636.class})
public class ClientPlayerInteractionManagerAttackEntityMixin5 {
   @Shadow
   private void method_2911() {
      throw new AssertionError();
   }

   @Inject(
      method = {"method_2918(Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void T(class_1657 arg1, class_1297 arg2, CallbackInfo arg3) {
      if (!BlockPlaceQueue.YAsBoolean(arg2)) {
         arg3.cancel();
      }
   }

   @Inject(
      method = {"method_2896(Lnet/minecraft/class_746;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_1269;", "method_2919(Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;", "method_2905(Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;", "method_2917(Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;Lnet/minecraft/class_3966;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void q(CallbackInfoReturnable<class_1269> arg1) {
      if (Aura.WAsBoolean() || !BlockPlaceQueue.JAsBoolean()) {
         arg1.setReturnValue(class_1269.field_5811);
      }
   }

   @Inject(
      method = {"method_75407(Lnet/minecraft/class_12125;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void e(CallbackInfo arg1) {
      if (!BlockPlaceQueue.JAsBoolean()) {
         arg1.cancel();
      }
   }

   @Inject(
      method = {"method_2910(Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z", "method_2902(Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void U(class_2338 arg1, class_2350 arg2, CallbackInfoReturnable<Boolean> arg3) {
      if (FreecamCamera.oAsBoolean()) {
         arg3.setReturnValue(false);
      } else if (AutoTool.UAsBoolean(arg1)) {
         this.method_2911();
      }
   }
}
