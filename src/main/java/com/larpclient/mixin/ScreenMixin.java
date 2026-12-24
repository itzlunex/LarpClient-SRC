package com.larpclient.mixin;

import com.larpclient.ClickGuiScreen;
import com.larpclient.ClientLog;
import com.larpclient.ClientPreferences;
import com.larpclient.ClientTitleScreen;
import com.larpclient.GuiTextureDrawing;
import com.larpclient.LarpClient;
import com.larpclient.MenuNebulaRenderer;
import com.larpclient.ShaderOverlayStyle;
import com.larpclient.MenuPopupHost;
import com.larpclient.ScissorRectHelper;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3928;
import net.minecraft.class_408;
import net.minecraft.class_437;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_437.class})
public abstract class ScreenMixin {
   @Unique
   private boolean A;

   @Redirect(
      method = {"method_47413(Lnet/minecraft/class_332;IIF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_437;method_25420(Lnet/minecraft/class_332;IIF)V"
      )}
   )
   private void B(class_437 arg1, class_332 arg2, int arg3, int arg4, float arg5) {
      boolean flag = arg1 instanceof class_3928;
      if ((class_310.method_1551().field_1687 == null || flag) && !(arg1 instanceof class_408) && e(arg1)) {
         if (flag && !this.A) {
            this.A = true;
            ClientLog.XAsVoid("Menu", "Terrain loading uses the shared custom menu background");
         }

         boolean flag1 = arg1 instanceof MenuPopupHost f && f.lunexDrawingMenuPopup();
         if (flag1) {
            arg2.method_51448().pushMatrix();
            arg2.method_51448().mul(MenuPopupHost.bAsAq_Type_x(arg1).matrix(arg1.field_22789 / 2.0, arg1.field_22790 / 2.0).invert());
         }

         try {
            ClientPreferences clientpreferences = LarpClient.CAsLarpClient().fAsBo().yAsN7();
            if (arg1 instanceof ScissorRectHelper xs) {
               MenuNebulaRenderer.eAsVoid(arg2, arg1.field_22789, arg1.field_22790, xs.atmosphere(), xs.dimAtmosphere(), clientpreferences.Z);
            } else {
               MenuNebulaRenderer.eAsVoid(arg2, arg1.field_22789, arg1.field_22790, clientpreferences.Jf, arg1.method_73150(), clientpreferences.Z);
            }

            class_310.method_1551().field_1705.method_72738();
         } finally {
            if (flag1) {
               arg2.method_51448().popMatrix();
            }
         }
      } else {
         arg1.method_25420(arg2, arg3, arg4, arg5);
      }
   }

   @Unique
   private static boolean e(class_437 arg0) {
      return ClientTitleScreen.QAsBoolean() ? true : arg0.getClass().getName().startsWith("com.larpclient.") && !(arg0 instanceof ClickGuiScreen);
   }

   @Inject(
      method = {"method_57737(Lnet/minecraft/class_332;Lnet/minecraft/class_2960;IIFFII)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void P(class_332 arg0, class_2960 arg1, int arg2, int arg3, float arg4, float arg5, int arg6, int arg7, CallbackInfo arg8) {
      if (class_310.method_1551().field_1687 == null && ClientTitleScreen.QAsBoolean()) {
         GuiTextureDrawing.CAsVoid(arg0, arg2, arg3, arg6, arg7, ShaderOverlayStyle.X);
         arg8.cancel();
      }
   }
}
