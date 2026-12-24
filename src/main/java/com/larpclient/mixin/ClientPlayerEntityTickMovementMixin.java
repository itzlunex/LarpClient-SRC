package com.larpclient.mixin;

import com.larpclient.LarpClient;
import com.larpclient.BlockPlaceQueue;
import com.larpclient.PacketQueueHelper;
import com.larpclient.MatrixStackHelper;
import com.larpclient.module.Aura;
import com.larpclient.module.AutoSprint;
import com.larpclient.module.GrimSpeed;
import com.larpclient.module.Mace;
import com.larpclient.module.TargetStrafe;
import com.larpclient.module.WTap;
import net.minecraft.class_241;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_746.class})
public class ClientPlayerEntityTickMovementMixin {
   @Inject(
      method = {"method_6007()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_744;method_3129()V",
         shift = Shift.AFTER
      )}
   )
   private void x(CallbackInfo arg1) {
      class_746 class_746 = (class_746)(Object)this;
      class_746.field_3913.field_54155 = AutoSprint.qAsPlayerInput(class_746, class_746.field_3913.field_54155);
      class_746.field_3913.field_54155 = Aura.qAsPlayerInput(class_746, class_746.field_3913.field_54155);
      class_746.field_3913.field_54155 = TargetStrafe.HAsPlayerInput(class_746, class_746.field_3913.field_54155);
      class_746.field_3913.field_54155 = GrimSpeed.xAsPlayerInput(class_746, class_746.field_3913.field_54155);
      class_746.field_3913.field_54155 = WTap.JAsPlayerInput(class_746, class_746.field_3913.field_54155);
      class_746.field_3913.field_54155 = Mace.TAsPlayerInput(class_746, class_746.field_3913.field_54155);
      class_746.field_3913.field_54155 = MatrixStackHelper.eAsPlayerInput(class_746, class_746.field_3913.field_54155);
      if (Mace.uAsBoolean() || Aura.rAsBoolean()) {
         class_746.field_3913.field_54155 = PacketQueueHelper.cAsPlayerInput(class_746.field_3913.field_54155);
      }

      Aura.bAsVoid(class_746, "input-final");
   }

   @Inject(
      method = {"method_48300()Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void J(CallbackInfoReturnable<Boolean> arg1) {
      if (WTap.MAsBoolean() || Mace.uAsBoolean() || Aura.rAsBoolean()) {
         arg1.setReturnValue(false);
      }
   }

   @Inject(
      method = {"method_5773()V"},
      at = {@At("HEAD")}
   )
   private void S(CallbackInfo arg1) {
      if (LarpClient.CAsLarpClient() != null && LarpClient.CAsLarpClient().mAsF() != null) {
         LarpClient.CAsLarpClient().mAsF().rAsVoid();
      }
   }

   @Inject(
      method = {"method_5773()V"},
      at = {@At("RETURN")}
   )
   private void r(CallbackInfo arg1) {
      Aura.bAsVoid((class_746)(Object)this, "tick-end");
   }

   @Inject(
      method = {"method_67270(Lnet/minecraft/class_241;)Lnet/minecraft/class_241;"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void V(class_241 arg1, CallbackInfoReturnable<class_241> arg2) {
      arg2.setReturnValue(MatrixStackHelper.hAsVec2f((class_241)arg2.getReturnValue()));
   }

   @Inject(
      method = {"method_5773()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_742;method_5773()V"
      )}
   )
   private void W(CallbackInfo arg1) {
      BlockPlaceQueue.wAsVoid();
      BlockPlaceQueue.aAsVoid();
   }
}
