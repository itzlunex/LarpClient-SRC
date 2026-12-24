package com.larpclient.mixin;

import com.larpclient.MenuPopupLayout;
import com.larpclient.MenuPopupHost;
import net.minecraft.class_310;
import net.minecraft.class_339;
import net.minecraft.class_437;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin({class_339.class})
public abstract class ClickableWidgetMixin {
   @ModifyArgs(
      method = {"method_25394(Lnet/minecraft/class_332;IIF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_332;method_58135(II)Z"
      )}
   )
   private void G(Args arg1) {
      class_437 class_437 = class_310.method_1551().field_1755;
      if (class_437 instanceof MenuPopupHost f && f.lunexDrawingMenuPopup()) {
         MenuPopupLayout.Type_x aq$type_x = com.larpclient.MenuPopupHost.bAsAq_Type_x(class_437);
         arg1.set(0, (int)Math.round(aq$type_x.screenX(((Integer)arg1.get(0)).intValue(), class_437.field_22789 / 2.0)));
         arg1.set(1, (int)Math.round(aq$type_x.screenY(((Integer)arg1.get(1)).intValue(), class_437.field_22790 / 2.0)));
      }
   }
}
