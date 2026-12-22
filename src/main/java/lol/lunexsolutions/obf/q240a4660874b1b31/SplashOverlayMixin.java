package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.LunexSolutions;
import lol.lunexsolutions.StartupPresentation;
import lol.lunexsolutions.DoubleHistoryWindow;
import lol.lunexsolutions.Oy;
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
      AtEStateHelper = {@At("TAIL")}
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
         LoggerFactory.getLogger("lunex/Startup").warn("Intro assets unavailable; vanilla startup fallback retained", runtimeexception);
      }

      B = StartupPresentation.gAsW_Type_a(FabricLoader.getInstance().getConfigDir().resolve("lunexsolutions/menu.json")).motion();
   }

   @Inject(
      method = {"<init>"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void x(CallbackInfo arg1) {
      this.t = !this.field_18219 && !LunexSolutions.F;
      if (!this.t) {
         ClientLog.XVoidOps("Loading", "Resource reload overlay hidden; vanilla completion retained");
      }
   }

   @Inject(
      method = {"method_74218()Z"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void J(CallbackInfoReturnable<Boolean> arg1) {
      if (!this.t) {
         arg1.setReturnValue(true);
      }
   }

   @Inject(
      method = {"method_74217()V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void Y(CallbackInfo arg1) {
      if (this.field_17771 >= 0L && this.field_18217.method_18506() == ((Object)this) && (!this.t || b)) {
         if (this.t) {
            long i = System.nanoTime();
            if (!this.a) {
               this.a = true;
               DoubleHistoryWindow.W.NAsVoid(i);
               ClientLog.GenericVoidOps("Startup", "Resources ready; finishing logo/title intro before menu reveal");
            }

            if (!DoubleHistoryWindow.W.SAsBoolean(i, B)) {
               return;
            }

            this.field_18217.method_1531().method_4615(StartupPresentation.t);
            this.field_18217.method_1531().method_4615(StartupPresentation.m);
            LunexSolutions.F = true;
            ClientLog.GenericVoidOps("Startup", "Black intro complete; destination visible and input released");
         }

         this.field_18217.method_18502(null);
      }
   }

   @Inject(
      method = {"method_25394(Lnet/minecraft/class_332;IIF)V"},
      AtEStateHelper = {@At("HEAD")},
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
         DoubleHistoryWindow DoubleHistoryWindow = lol.lunexsolutions.DoubleHistoryWindow.W;
         if (DoubleHistoryWindow.RAsO2_Type_u(i, B) == lol.lunexsolutions.DoubleHistoryWindow.Type_u.STARTUP) {
            ClientLog.GenericVoidOps("Startup", "Black intro started; logo spin, soft glow and typewriter title");
         }

         DoubleHistoryWindow.rAsVoid(i);
         if (DoubleHistoryWindow.nAsDouble(i, B) > 0.0) {
            class_437 class_437 = this.field_18217.field_1755;
            if (class_437 != null) {
               class_437.method_47413(arg1, -1, -1, arg4);
            } else {
               this.field_18217.field_1705.method_72738();
            }

            arg1.method_71048();
         }

         Oy.AAsVoid(arg1, i, B);
      }
   }
}
