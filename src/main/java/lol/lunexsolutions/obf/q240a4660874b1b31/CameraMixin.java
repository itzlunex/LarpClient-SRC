package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.AuraCombatState;
import lol.lunexsolutions.module.Freelook;
import lol.lunexsolutions.module.GUIAnimation;
import lol.lunexsolutions.module.Module3DUI;
import lol.lunexsolutions.module.Removals;
import lol.lunexsolutions.module.SmoothCamera;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_5134;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_4184.class})
public abstract class CameraMixin {
   @Unique
   private float R = 4.0F;
   @Shadow
   private float field_18721;
   @Shadow
   private float field_18722;

   @Shadow
   protected abstract void method_19325(float arg1, float arg2);

   @Shadow
   protected abstract void method_19324(float arg1, float arg2, float arg3);

   @Invoker("method_19318")
   protected abstract float invokeGetMaxZoom(float arg1);

   @Shadow
   protected abstract void method_19327(double arg1, double arg3, double arg5);

   @Inject(
      method = {"method_19321(Lnet/minecraft/class_1937;Lnet/minecraft/class_1297;ZZF)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4184;method_19327(DDD)V",
         shift = Shift.AFTER
      ), @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4184;method_19322(Lnet/minecraft/class_243;)V",
         shift = Shift.AFTER
      )}
   )
   private void f(CallbackInfo arg1) {
      if (!AuraCombatState.TAsBoolean()) {
         SmoothCamera smoothcamera = SmoothCamera.XAsSmoothCamera();
         if (smoothcamera != null) {
            class_4184 class_4184 = (class_4184)(Object)this;
            class_243 class_243 = smoothcamera.JAsVec3d(class_4184, class_4184.method_71156());
            this.method_19327(class_243.field_1352, class_243.field_1351, class_243.field_1350);
         }
      }
   }

   @ModifyArg(
      method = {"method_19321(Lnet/minecraft/class_1937;Lnet/minecraft/class_1297;ZZF)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4184;method_19318(F)F"
      )},
      index = 0
   )
   private float N(float arg1) {
      this.R = arg1;
      GUIAnimation guianimation = GUIAnimation.kAsGUIAnimation();
      return guianimation != null && guianimation.xAsBoolean() ? arg1 * guianimation.LAsFloat(true) : arg1;
   }

   @Inject(
      method = {"method_19321(Lnet/minecraft/class_1937;Lnet/minecraft/class_1297;ZZF)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void N(CallbackInfo arg1) {
      class_310 Lunexheadles = net.minecraft.class_310.method_1551();
      GUIAnimation guianimation = GUIAnimation.kAsGUIAnimation();
      if (guianimation != null
         && guianimation.xAsBoolean()
         && Lunexheadles.field_1690.method_31044().method_31034()
         && Lunexheadles.field_1724 != null
         && !Lunexheadles.field_1724.method_6113()) {
         float f = guianimation.LAsFloat(false);
         if (f > 0.001F) {
            this.method_19324(-this.invokeGetMaxZoom(this.R * f), 0.0F, 0.0F);
         }
      }
   }

   @Inject(
      method = {"method_19321(Lnet/minecraft/class_1937;Lnet/minecraft/class_1297;ZZF)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void m(class_1937 arg1, class_1297 arg2, boolean arg3, boolean arg4, float arg5, CallbackInfo arg6) {
      class_1297 class_1297 = ((class_4184)(Object)this).method_19331();
      if (AuraCombatState.oAsBoolean()) {
         class_243 class_243 = AuraCombatState.dAsVec3d(((class_4184)(Object)this).method_55437());
         this.method_19325(AuraCombatState.JAsFloat(), AuraCombatState.mAsFloat());
         this.method_19327(class_243.field_1352, class_243.field_1351, class_243.field_1350);
      } else if (AuraCombatState.TAsBoolean() && class_1297 != null) {
         class_310 Lunexheadles = net.minecraft.class_310.method_1551();
         float f5 = AuraCombatState.JAsFloat();
         float f6 = AuraCombatState.mAsFloat();
         this.method_19325(f5, f6);
         class_243 class_243 = class_1297.method_30950(arg5).method_1031(0.0, class_1297.method_5751(), 0.0);
         SmoothCamera smoothcamera = SmoothCamera.XAsSmoothCamera();
         if (smoothcamera != null) {
            class_243 = smoothcamera.JAsVec3d((class_4184)(Object)this, class_243);
         }

         this.method_19327(class_243.field_1352, class_243.field_1351, class_243.field_1350);
         if (!Lunexheadles.field_1690.method_31044().method_31034()) {
            float f7 = 4.0F;
            float f3 = 1.0F;
            if (class_1297 instanceof class_1309 class_1309) {
               f7 = (float)class_1309.method_45325(class_5134.field_59674);
               f3 = class_1309.method_55693();
            }

            this.method_19324(-this.invokeGetMaxZoom(f7 * f3), 0.0F, 0.0F);
         }
      } else if (Freelook.HAsBoolean() && class_1297 != null) {
         float f4 = Freelook.DAsFloat();
         float f = Freelook.LAsFloat();
         float f1 = Freelook.iAsFloat();
         float f2 = ((class_4184)(Object)this).method_55437();
         class_243 class_243x = class_1297.method_30950(f2);
         double d0 = class_243x.field_1351 + class_1297.method_5751();
         this.method_19325(f4, f);
         this.method_19327(class_243x.field_1352, d0, class_243x.field_1350);
         this.method_19324(-f1, 0.0F, 0.0F);
      }
   }

   @Inject(
      method = {"method_19321(Lnet/minecraft/class_1937;Lnet/minecraft/class_1297;ZZF)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void n(CallbackInfo arg1) {
      Module3DUI.xAsVoid();
   }

   @Inject(
      method = {"method_19321(Lnet/minecraft/class_1937;Lnet/minecraft/class_1297;ZZF)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void M(CallbackInfo arg1) {
      Module3DUI module3dui = Module3DUI.VAsModule3DUI();
      if (module3dui != null) {
         class_4184 class_4184 = (class_4184)(Object)this;
         float f = class_4184.method_55437();
         Module3DUI.Type_u module3dui$type_u = module3dui.GAsModule3DUI_Type_u(
            class_4184.method_71156(),
            class_4184.method_19330(),
            class_4184.method_19329(),
            class_4184.method_19331(),
            f,
            class_3532.method_16439(f, this.field_18722, this.field_18721)
         );
         if (module3dui$type_u != null) {
            this.method_19325(module3dui$type_u.yaw(), module3dui$type_u.pitch());
            this.method_19327(module3dui$type_u.x(), module3dui$type_u.y(), module3dui$type_u.z());
         }
      }
   }

   @Inject(
      method = {"method_19318(F)F"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void q(float arg1, CallbackInfoReturnable<Float> arg2) {
      if (Removals.xAsBoolean("clip")) {
         arg2.setReturnValue(arg1);
      }
   }
}
