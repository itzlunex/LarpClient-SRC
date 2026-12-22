package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.LunexSolutions;
import lol.lunexsolutions.b_;
import lol.lunexsolutions.PlayerActionHandler;
import lol.lunexsolutions.Obf_92df4ff1;
import lol.lunexsolutions.module.Aura;
import lol.lunexsolutions.module.AutoSprint;
import lol.lunexsolutions.module.GrimSpeed;
import lol.lunexsolutions.module.Mace;
import lol.lunexsolutions.module.TargetStrafe;
import lol.lunexsolutions.module.WTap;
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
      AtEStateHelper = {@At(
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
      class_746.field_3913.field_54155 = Obf_92df4ff1.eAsPlayerInput(class_746, class_746.field_3913.field_54155);
      if (Mace.uAsBoolean() || Aura.rAsBoolean()) {
         class_746.field_3913.field_54155 = PlayerActionHandler.cAsPlayerInput(class_746.field_3913.field_54155);
      }

      Aura.bAsVoid(class_746, "input-final");
   }

   @Inject(
      method = {"method_48300()Z"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void J(CallbackInfoReturnable<Boolean> arg1) {
      if (WTap.MAsBoolean() || Mace.uAsBoolean() || Aura.rAsBoolean()) {
         arg1.setReturnValue(false);
      }
   }

   @Inject(
      method = {"method_5773()V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void S(CallbackInfo arg1) {
      if (LunexSolutions.CAsLunexSolutions() != null && LunexSolutions.CAsLunexSolutions().mAsF() != null) {
         LunexSolutions.CAsLunexSolutions().mAsF().rAsVoid();
      }
   }

   @Inject(
      method = {"method_5773()V"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void r(CallbackInfo arg1) {
      Aura.bAsVoid((class_746)(Object)this, "tick-end");
   }

   @Inject(
      method = {"method_67270(Lnet/minecraft/class_241;)Lnet/minecraft/class_241;"},
      AtEStateHelper = {@At("RETURN")},
      cancellable = true
   )
   private void V(class_241 arg1, CallbackInfoReturnable<class_241> arg2) {
      arg2.setReturnValue(Obf_92df4ff1.hAsVec2f((class_241)arg2.getReturnValue()));
   }

   @Inject(
      method = {"method_5773()V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_742;method_5773()V"
      )}
   )
   private void W(CallbackInfo arg1) {
      b_.wAsVoid();
      b_.aAsVoid();
   }
}
