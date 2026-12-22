package lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25;

import lol.lunexsolutions.FakeSpawnerController;
import net.minecraft.class_1297;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_7923;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_638.class})
public abstract class ClientWorldMixin {
   @Inject(
      method = {"method_30092(Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;II)Z"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void t(class_2338 arg1, class_2680 arg2, int arg3, int arg4, CallbackInfoReturnable<Boolean> arg5) {
      FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
      if ((Boolean)arg5.getReturnValue() && fakespawnercontroller.XAsBoolean()) {
         fakespawnercontroller.ItemStackHelper(arg1, arg2);
      }
   }

   @Inject(
      method = {"method_41926(Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_243;)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void h(class_2338 arg1, class_2680 arg2, class_243 arg3, CallbackInfo arg4) {
      FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
      if (fakespawnercontroller.XAsBoolean()) {
         fakespawnercontroller.zAsVoid(arg1, arg2);
      }
   }

   @Redirect(
      method = {"method_30092(Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;II)Z", "method_41926(Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_243;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_638;method_8320(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;"
      )}
   )
   private class_2680 i(class_638 arg1, class_2338 arg2) {
      if (!FakeSpawnerController.ZAsMa().XAsBoolean()) {
         return arg1.method_8320(arg2);
      } else if (arg1.method_31606(arg2)) {
         return class_2246.field_10124.method_9564();
      } else {
         class_2818 class_2818 = arg1.method_8500(arg2);
         return class_2818.method_38259(class_2818.method_31602(arg2.method_10264()))
            .method_12254(arg2.method_10263() & 15, arg2.method_10264() & 15, arg2.method_10260() & 15);
      }
   }

   @Inject(
      method = {"method_41928(Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;I)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void B(class_2338 arg1, class_2680 arg2, int arg3, CallbackInfo arg4) {
      FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
      if (fakespawnercontroller.XAsBoolean()) {
         fakespawnercontroller.zAsVoid(arg1, arg2);
      }
   }

   @ModifyVariable(
      method = {"method_31595(Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V"},
      AtEStateHelper = {@At("HEAD")},
      argsOnly = true,
      ordinal = 0
   )
   private class_2680 j(class_2680 arg1, class_2338 arg2, class_2680 arg3) {
      return FakeSpawnerController.ZAsMa().AAsBlockState(arg2, arg1);
   }

   @Redirect(
      method = {"method_74254(Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_638;method_8320(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;"
      )}
   )
   private class_2680 E(class_638 arg1, class_2338 arg2) {
      return FakeSpawnerController.ZAsMa().AAsBlockState(arg2, arg1.method_8320(arg2));
   }

   @Inject(
      method = {"method_8465(Lnet/minecraft/class_1297;DDDLnet/minecraft/class_6880;Lnet/minecraft/class_3419;FFJ)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void G(
      class_1297 arg1,
      double arg2,
      double arg4,
      double arg6,
      class_6880<class_3414> arg8,
      class_3419 arg9,
      float arg10,
      float arg11,
      long arg12,
      CallbackInfo arg14
   ) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310.method_18854() && arg9 == class_3419.field_15245) {
         FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
         FakeSpawnerController.Type_d fakespawnercontroller$type_d = fakespawnercontroller.PAsMa_Type_d(
            class_2338.method_49637(arg2, arg4, arg6), (class_3414)arg8.comp_349(), arg10, arg11
         );
         if (fakespawnercontroller$type_d != null) {
            arg14.cancel();
            ((class_638)(Object)this)
               .method_8465(
                  arg1,
                  arg2,
                  arg4,
                  arg6,
                  class_7923.field_41172.method_47983(fakespawnercontroller$type_d.event()),
                  arg9,
                  fakespawnercontroller$type_d.volume(),
                  fakespawnercontroller$type_d.pitch(),
                  arg12
               );
         }
      }
   }
}
