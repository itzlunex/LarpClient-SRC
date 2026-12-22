package lol.lunexsolutions.obf.q240a4660874b1b31.qd011e4617e5613bc.qf250714c26c9596d;

import lol.lunexsolutions.CrystalChams;
import lol.lunexsolutions.CrystalId;
import net.minecraft.class_10014;
import net.minecraft.class_11659;
import net.minecraft.class_12249;
import net.minecraft.class_1511;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_3879;
import net.minecraft.class_4587;
import net.minecraft.class_892;
import net.minecraft.class_11683.class_11792;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_892.class})
public class EndCrystalEntityRendererMixin {
   @Redirect(
      method = {"method_3908(Lnet/minecraft/class_10014;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4587;method_22905(FFF)V"
      )}
   )
   private void E(class_4587 arg1, float arg2, float arg3, float arg4) {
      CrystalChams crystalchams = CrystalChams.hAsCrystalChams();
      float f = crystalchams == null ? 1.0F : crystalchams.SAsFloat();
      arg1.method_22905(arg2 * f, arg3 * f, arg4 * f);
   }

   @Redirect(
      method = {"method_3908(Lnet/minecraft/class_10014;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11659;method_73489(Lnet/minecraft/class_3879;Ljava/lang/Object;Lnet/minecraft/class_4587;Lnet/minecraft/class_1921;IIILnet/minecraft/class_11683$class_11792;)V"
      )}
   )
   private <S> void K(class_11659 arg1, class_3879<S> arg2, S arg3, class_4587 arg4, class_1921 arg5, int arg6, int arg7, int arg8, class_11792 arg9) {
      CrystalChams crystalchams = CrystalChams.hAsCrystalChams();
      if (crystalchams == null || !crystalchams.YAsBoolean(arg3)) {
         if (crystalchams != null && crystalchams.AAsBoolean()) {
            class_2960 class_2960 = net.minecraft.class_2960.method_60656("textures/entity/end_crystal/end_crystal.png");
            class_1921 class_1921 = crystalchams.VAsBoolean()
               ? class_12249.method_76002(class_2960)
               : (crystalchams.JAsBoolean() ? class_12249.method_76000(class_2960) : arg2.method_23500(class_2960));
            int i = arg3 instanceof class_10014 class_10014 ? (int)(class_10014.field_53325 * 7.0 + class_10014.field_53327 * 13.0) : 0;
            arg1.method_73490(arg2, arg3, arg4, class_1921, crystalchams.VAsBoolean() ? 15728880 : arg6, arg7, crystalchams.IntBitOperations(i), null, arg8, arg9);
         } else {
            arg1.method_73489(arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9);
         }
      }
   }

   @Inject(
      method = {"method_23155(F)F"},
      AtEStateHelper = {@At("RETURN")},
      cancellable = true
   )
   private static void l(float arg0, CallbackInfoReturnable<Float> arg1) {
      CrystalChams crystalchams = CrystalChams.hAsCrystalChams();
      if (crystalchams != null) {
         arg1.setReturnValue(arg1.getReturnValueF() * crystalchams.kAsFloat());
      }
   }

   @Inject(
      method = {"method_62417(Lnet/minecraft/class_1511;Lnet/minecraft/class_10014;F)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void b(class_1511 arg1, class_10014 arg2, float arg3, CallbackInfo arg4) {
      ((CrystalId)arg2).crystalId(arg1.method_5628());
      CrystalChams crystalchams = CrystalChams.hAsCrystalChams();
      Boolean obool = crystalchams == null ? null : crystalchams.xAsBoolean2();
      if (obool != null) {
         arg2.field_53311 = obool;
      }
   }
}
