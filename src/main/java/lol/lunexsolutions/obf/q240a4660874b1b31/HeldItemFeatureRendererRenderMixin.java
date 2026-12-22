package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.CashFanRenderer;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.RiflePropRenderer;
import net.minecraft.class_10055;
import net.minecraft.class_10426;
import net.minecraft.class_11659;
import net.minecraft.class_3887;
import net.minecraft.class_4587;
import net.minecraft.class_591;
import net.minecraft.class_989;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_989.class})
public abstract class HeldItemFeatureRendererRenderMixin {
   @Inject(
      method = {"method_17162(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_10426;FF)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void I(class_4587 arg1, class_11659 arg2, int arg3, class_10426 arg4, float arg5, float arg6, CallbackInfo arg7) {
      if (arg4 instanceof class_10055 class_10055 && ((class_3887)(Object)this).method_17165() instanceof class_591 class_591) {
         try {
            if (CashFanRenderer.WAsBoolean(class_591, class_10055, arg1, arg2, arg3)) {
               arg7.cancel();
               return;
            }
         } catch (RuntimeException runtimeexception1) {
            ClientLog.hAsVoid("Emotes", "Cash fan submission failed; held items stay visible", runtimeexception1);
         }

         try {
            if (RiflePropRenderer.vAsBoolean(class_591, class_10055, arg1, arg2, arg3)) {
               arg7.cancel();
            }
         } catch (RuntimeException runtimeexception) {
            ClientLog.hAsVoid("Emotes", "Rifle submission failed; held items stay visible", runtimeexception);
         }
      }
   }
}
