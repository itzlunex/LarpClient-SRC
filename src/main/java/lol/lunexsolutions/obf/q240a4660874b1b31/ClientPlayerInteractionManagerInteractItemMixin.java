package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.PlayerActionHandler;
import lol.lunexsolutions.module.AutoDrain;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_636.class})
public abstract class ClientPlayerInteractionManagerInteractItemMixin {
   @Inject(
      method = {"method_2919(Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void o(class_1657 arg1, class_1268 arg2, CallbackInfoReturnable<class_1269> arg3) {
      AutoDrain.QAsVoid(arg1, arg2);
   }

   @Inject(
      method = {"method_2919(Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void x(class_1657 arg1, class_1268 arg2, CallbackInfoReturnable<class_1269> arg3) {
      PlayerActionHandler.PlayerActionHandler(arg1);
   }

   @Inject(
      method = {"method_2896(Lnet/minecraft/class_746;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_1269;"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void W(class_746 arg1, class_1268 arg2, class_3965 arg3, CallbackInfoReturnable<class_1269> arg4) {
      PlayerActionHandler.PlayerActionHandler(arg1);
   }

   @Inject(
      method = {"method_2917(Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;Lnet/minecraft/class_3966;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void R(class_1657 arg1, class_1297 arg2, class_3966 arg3, class_1268 arg4, CallbackInfoReturnable<class_1269> arg5) {
      PlayerActionHandler.PlayerActionHandler(arg1);
   }

   @Inject(
      method = {"method_2905(Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void J(class_1657 arg1, class_1297 arg2, class_1268 arg3, CallbackInfoReturnable<class_1269> arg4) {
      PlayerActionHandler.PlayerActionHandler(arg1);
   }

   @Inject(
      method = {"method_2897(Lnet/minecraft/class_1657;)V"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void k(class_1657 arg1, CallbackInfo arg2) {
      PlayerActionHandler.PlayerActionHandler(arg1);
   }
}
