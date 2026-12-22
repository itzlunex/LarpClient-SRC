package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.BladeGeometry;
import lol.lunexsolutions.CosmeticSubmissionHandler;
import lol.lunexsolutions.WeaponTrailRenderer;
import lol.lunexsolutions.ViewModelGate;
import lol.lunexsolutions.module.Animations;
import lol.lunexsolutions.module.ViewModel;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_1007;
import net.minecraft.class_10444;
import net.minecraft.class_11659;
import net.minecraft.class_12122;
import net.minecraft.class_1268;
import net.minecraft.class_1306;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_591;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_759;
import net.minecraft.class_811;
import net.minecraft.class_9334;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_759.class})
public class HeldItemRendererRenderItemMixin {
   @Unique
   private float I;
   @Unique
   private float J;
   @Unique
   private class_1268 S = class_1268.field_5808;

   @Inject(
      method = {"method_3233(Lnet/minecraft/class_1309;Lnet/minecraft/class_1799;Lnet/minecraft/class_811;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void R(class_1309 arg1, class_1799 arg2, class_811 arg3, class_4587 arg4, class_11659 arg5, int arg6, CallbackInfo arg7) {
      arg4.method_22903();
      if (arg3.method_29998() && arg1 == class_310.method_1551().field_1724) {
         ViewModel viewmodel = ViewModel.qAsViewModel();
         if (viewmodel != null && viewmodel.isRuntimeActive()) {
            viewmodel.yAsVoid(arg4, this.S, arg3 == class_811.field_4321);
         }

         Animations animations = Animations.oAsAnimations();
         if (animations != null && !arg2.method_7960() && !arg2.method_57826(class_9334.field_49646)) {
            animations.xAsVoid(arg4);
         }
      }
   }

   @Inject(
      method = {"method_3233(Lnet/minecraft/class_1309;Lnet/minecraft/class_1799;Lnet/minecraft/class_811;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void Z(class_1309 arg1, class_1799 arg2, class_811 arg3, class_4587 arg4, class_11659 arg5, int arg6, CallbackInfo arg7) {
      arg4.method_22909();
   }

   @Redirect(
      method = {"method_3233(Lnet/minecraft/class_1309;Lnet/minecraft/class_1799;Lnet/minecraft/class_811;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_10444;method_65604(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;III)V"
      )}
   )
   private void G(
      class_10444 arg1,
      class_4587 arg2,
      class_11659 arg3,
      int arg4,
      int arg5,
      int arg6,
      class_1309 arg7,
      class_1799 arg8,
      class_811 arg9,
      class_4587 arg10,
      class_11659 arg11,
      int arg12
   ) {
      class_11659 class_11659 = arg9.method_29998() && arg7 == class_310.method_1551().field_1724
         ? CosmeticSubmissionHandler.sAsOrderedRenderCommandQueue(arg3)
         : arg3;
      if (arg9.method_29998() && arg7 == class_310.method_1551().field_1724) {
         ViewModelGate.AAsVoid(this.S, arg9 == class_811.field_4321, arg2, arg1);
      }

      if (arg9.method_29998() && arg7 == class_310.method_1551().field_1724) {
         WeaponTrailRenderer.oAsVoid(arg1, arg2, class_11659, arg3, arg8, arg9, this.S, this.I, this.J, arg4, arg5, arg6);
      } else {
         arg1.method_65604(arg2, class_11659, arg4, arg5, arg6);
      }
   }

   @Shadow
   private void method_65816(float arg1, class_4587 arg2, int arg3, class_1306 arg4) {
      throw new AssertionError("Mixin shadow");
   }

   @Shadow
   private void method_3224(class_4587 arg1, class_1306 arg2, float arg3) {
      throw new AssertionError("Mixin shadow");
   }

   @Redirect(
      method = {"method_3228(Lnet/minecraft/class_742;FFLnet/minecraft/class_1268;FLnet/minecraft/class_1799;FLnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_759;method_65816(FLnet/minecraft/class_4587;ILnet/minecraft/class_1306;)V",
         ordinal = 2
      )},
      require = 1,
      allow = 1
   )
   private void C(class_759 arg1, float arg2, class_4587 arg3, int arg4, class_1306 arg5) {
      Animations animations = Animations.oAsAnimations();
      if (animations != null && animations.KAsBoolean(arg5)) {
         animations.sAsVoid(arg3, arg5, arg2);
      } else {
         this.method_65816(arg2, arg3, arg4, arg5);
      }
   }

   @Redirect(
      method = {"method_3228(Lnet/minecraft/class_742;FFLnet/minecraft/class_1268;FLnet/minecraft/class_1799;FLnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_759;method_3224(Lnet/minecraft/class_4587;Lnet/minecraft/class_1306;F)V",
         ordinal = 4
      )},
      require = 1,
      allow = 1
   )
   private void D(
      class_759 arg1,
      class_4587 arg2,
      class_1306 arg3,
      float arg4,
      class_742 arg5,
      float arg6,
      float arg7,
      class_1268 arg8,
      float arg9,
      class_1799 arg10,
      float arg11,
      class_4587 arg12,
      class_11659 arg13,
      int arg14
   ) {
      Animations animations = Animations.oAsAnimations();
      boolean flag = animations != null && animations.KAsBoolean(arg3) && arg10.method_75218().comp_4975() == class_12122.field_63399;
      if (!flag) {
         this.method_3224(arg2, arg3, arg4);
      }
   }

   @Inject(
      method = {"method_3228(Lnet/minecraft/class_742;FFLnet/minecraft/class_1268;FLnet/minecraft/class_1799;FLnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void s(
      class_742 arg1,
      float arg2,
      float arg3,
      class_1268 arg4,
      float arg5,
      class_1799 arg6,
      float arg7,
      class_4587 arg8,
      class_11659 arg9,
      int arg10,
      CallbackInfo arg11
   ) {
      this.S = arg4;
      this.I = arg5;
      this.J = arg7;
      if (BladeGeometry.KAsBoolean(arg1, arg4, arg6, arg5, arg7, arg2, arg8, arg9, arg10)) {
         arg11.cancel();
      } else {
         arg8.method_22903();
         ViewModel viewmodel = ViewModel.qAsViewModel();
         if (viewmodel != null && viewmodel.isRuntimeActive()) {
            boolean flag = arg4 == class_1268.field_5808 ? arg1.method_6068() == class_1306.field_6182 : arg1.method_6068() != class_1306.field_6182;
            viewmodel.GenericVoidOps(arg8, arg4, flag);
         }
      }
   }

   @Inject(
      method = {"method_22976(FLnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_746;I)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void N(float arg1, class_4587 arg2, class_11659 arg3, class_746 arg4, int arg5, CallbackInfo arg6) {
      ViewModelGate.kAsVoid();
   }

   @WrapOperation(
      method = {"method_3219(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;IFFLnet/minecraft/class_1306;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1007;method_4220(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_2960;Z)V"
      )},
      require = 1,
      allow = 1
   )
   private void U(class_1007 arg1, class_4587 arg2, class_11659 arg3, int arg4, class_2960 arg5, boolean arg6, Operation<Void> arg7) {
      Y(arg2, false);
      arg7.call(new Object[]{arg1, arg2, arg3, arg4, arg5, arg6});
      ViewModelGate.WAsVoid(class_1268.field_5808, false, arg2, ((class_591)arg1.method_4038()).field_3401);
   }

   @WrapOperation(
      method = {"method_3219(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;IFFLnet/minecraft/class_1306;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1007;method_4221(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_2960;Z)V"
      )},
      require = 1,
      allow = 1
   )
   private void q(class_1007 arg1, class_4587 arg2, class_11659 arg3, int arg4, class_2960 arg5, boolean arg6, Operation<Void> arg7) {
      Y(arg2, true);
      arg7.call(new Object[]{arg1, arg2, arg3, arg4, arg5, arg6});
      ViewModelGate.WAsVoid(class_1268.field_5808, true, arg2, ((class_591)arg1.method_4038()).field_27433);
   }

   @Unique
   private static void Y(class_4587 arg0, boolean arg1) {
      ViewModel viewmodel = ViewModel.qAsViewModel();
      if (viewmodel != null && viewmodel.isRuntimeActive()) {
         viewmodel.nAsVoid(arg0, class_1268.field_5808, arg1);
      }
   }

   @Inject(
      method = {"method_3228(Lnet/minecraft/class_742;FFLnet/minecraft/class_1268;FLnet/minecraft/class_1799;FLnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void u(
      class_742 arg1,
      float arg2,
      float arg3,
      class_1268 arg4,
      float arg5,
      class_1799 arg6,
      float arg7,
      class_4587 arg8,
      class_11659 arg9,
      int arg10,
      CallbackInfo arg11
   ) {
      arg8.method_22909();
   }
}
