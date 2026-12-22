package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.SkyEffectManager;
import lol.lunexsolutions.module.CustomSky;
import lol.lunexsolutions.module.SkyShader;
import net.minecraft.class_12076;
import net.minecraft.class_12131;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_638;
import net.minecraft.class_9975;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_9975.class})
public class SkyRenderingMixin {
   @Unique
   private final SkyEffectManager r = new SkyEffectManager();

   @Inject(
      method = {"method_62302(I)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void Q(int arg1, CallbackInfo arg2) {
      if (this.r.QAsBoolean(class_310.method_1551().method_1522())) {
         arg2.cancel();
      } else if (CustomSky.yAsBoolean()) {
         if (this.r.SAsBoolean(class_310.method_1551().method_1522(), CustomSky.NAsCustomSky())) {
            arg2.cancel();
         }
      } else {
         SkyShader skyshader = SkyShader.EAsSkyShader();
         if (skyshader != null && skyshader.CAsBoolean() && skyshader.ZAsBoolean(class_310.method_1551().method_1522())) {
            arg2.cancel();
         }
      }
   }

   @Unique
   private static boolean x() {
      SkyShader skyshader = SkyShader.EAsSkyShader();
      return SkyEffectManager.AAsBoolean() || skyshader != null && skyshader.aAsBoolean();
   }

   @Inject(
      method = {"method_62307(Lnet/minecraft/class_4587;FFFLnet/minecraft/class_12131;FF)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void n(class_4587 arg1, float arg2, float arg3, float arg4, class_12131 arg5, float arg6, float arg7, CallbackInfo arg8) {
      if (x()) {
         arg8.cancel();
      }
   }

   @Inject(
      method = {"method_74926(Lnet/minecraft/class_638;FLnet/minecraft/class_4184;Lnet/minecraft/class_12076;)V"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void f(class_638 arg1, float arg2, class_4184 arg3, class_12076 arg4, CallbackInfo arg5) {
      if (CustomSky.yAsBoolean()) {
         arg4.field_63094 = CustomSky.NAsCustomSky().uAsBoolean() ? 0.0F : CustomSky.NAsCustomSky().KAsFloat() * arg4.field_63093;
      }
   }

   @Inject(
      method = {"method_62303(FLnet/minecraft/class_4587;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void w(float arg1, class_4587 arg2, CallbackInfo arg3) {
      if (CustomSky.yAsBoolean() && !CustomSky.NAsCustomSky().EAsBoolean()) {
         arg3.cancel();
      }
   }

   @Inject(
      method = {"method_62304(Lnet/minecraft/class_12131;FLnet/minecraft/class_4587;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void C(class_12131 arg1, float arg2, class_4587 arg3, CallbackInfo arg4) {
      if (CustomSky.yAsBoolean() && !CustomSky.NAsCustomSky().UAsBoolean()) {
         arg4.cancel();
      }
   }

   @Inject(
      method = {"method_62305()V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void w(CallbackInfo arg1) {
      if (CustomSky.yAsBoolean() || x()) {
         arg1.cancel();
      }
   }

   @Inject(
      method = {"method_62306(Lnet/minecraft/class_4587;FI)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void E(class_4587 arg1, float arg2, int arg3, CallbackInfo arg4) {
      if (CustomSky.yAsBoolean() || x()) {
         arg4.cancel();
      }
   }

   @Inject(
      method = {"close"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void a(CallbackInfo arg1) {
      this.r.close();
   }
}
