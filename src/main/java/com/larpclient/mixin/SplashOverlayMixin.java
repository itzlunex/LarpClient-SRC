package com.larpclient.mixin;

import com.larpclient.ClientLog;
import com.larpclient.LarpClient;
import com.larpclient.StartupPresentation;
import com.larpclient.StartupOverlay;
import com.larpclient.StaffHudHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1060;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_425;
import net.minecraft.class_437;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_425.class})
public class SplashOverlayMixin {
   @Shadow
   @Final
   private class_310 field_18217;
   @Shadow
   @Final
   private boolean field_18219;
   @Shadow
   private long field_17771;
   @Unique
   private boolean t;
   @Unique
   private boolean a;
   @Unique
   private static boolean b;
   @Unique
   private static boolean B = true;

   @Inject(
      method = {"method_18819(Lnet/minecraft/class_1060;)V"},
      at = {@At("TAIL")}
   )
   private static void P(class_1060 arg0, CallbackInfo arg1) {
      try {
         arg0.method_65876(StartupPresentation.t, new StartupPresentation());
         arg0.method_65876(StartupPresentation.m, new StartupPresentation(StartupPresentation.m, "textures/gui/startup-brand.png"));
         b = true;
      } catch (RuntimeException runtimeexception) {
         arg0.method_4615(StartupPresentation.t);
         arg0.method_4615(StartupPresentation.m);
         b = false;
         LoggerFactory.getLogger("Larp/Startup").warn("Intro assets unavailable; vanilla startup fallback retained", runtimeexception);
      }

      B = StartupPresentation.gAsW_Type_a(FabricLoader.getInstance().getConfigDir().resolve("lunexsolutions/menu.json")).motion();
   }

   @Inject(
      method = {"<init>"},
      at = {@At("RETURN")}
   )
   private void x(CallbackInfo arg1) {
      this.t = !this.field_18219 && !LarpClient.F;
      if (!this.t) {
         ClientLog.XAsVoid("Loading", "Resource reload overlay hidden; vanilla completion retained");
      }
   }

   @Inject(
      method = {"method_74218()Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void J(CallbackInfoReturnable<Boolean> arg1) {
      if (!this.t) {
         arg1.setReturnValue(true);
      }
   }

   @Inject(
      method = {"method_74217()V"},
      at = {@At("TAIL")}
   )
   private void Y(CallbackInfo arg1) {
      if (this.field_17771 >= 0L && this.field_18217.method_18506() == ((Object)this) && (!this.t || b)) {
         if (this.t) {
            long i = System.nanoTime();
            if (!this.a) {
               this.a = true;
               StartupOverlay.W.NAsVoid(i);
               ClientLog.GAsVoid("Startup", "Resources ready; finishing logo/title intro before menu reveal");
            }

            if (!StartupOverlay.W.SAsBoolean(i, B)) {
               return;
            }

            this.field_18217.method_1531().method_4615(StartupPresentation.t);
            this.field_18217.method_1531().method_4615(StartupPresentation.m);
            LarpClient.F = true;
            ClientLog.GAsVoid("Startup", "Black intro complete; destination visible and input released");
         }

         this.field_18217.method_18502(null);
      }
   }

   @Inject(
      method = {"method_25394(Lnet/minecraft/class_332;IIF)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void C(class_332 arg1, int arg2, int arg3, float arg4, CallbackInfo arg5) {
      if (!this.t) {
         arg5.cancel();
         class_437 class_437 = this.field_18217.field_1755;
         if (class_437 != null) {
            class_437.method_47413(arg1, arg2, arg3, arg4);
         } else {
            this.field_18217.field_1705.method_72738();
         }
      } else if (b) {
         arg5.cancel();
         long i = System.nanoTime();
         StartupOverlay o2 = com.larpclient.StartupOverlay.W;
         if (o2.RAsO2_Type_u(i, B) == com.larpclient.StartupOverlay.Type_u.STARTUP) {
            ClientLog.GAsVoid("Startup", "Black intro started; logo spin, soft glow and typewriter title");
         }

         o2.rAsVoid(i);
         if (o2.nAsDouble(i, B) > 0.0) {
            class_437 class_437 = this.field_18217.field_1755;
            if (class_437 != null) {
               class_437.method_47413(arg1, -1, -1, arg4);
            } else {
               this.field_18217.field_1705.method_72738();
            }

            arg1.method_71048();
         }

         StaffHudHelper.AAsVoid(arg1, i, B);
      }
   }
}
