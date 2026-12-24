package com.larpclient.mixin;

import com.larpclient.WeaponRenderHelper;
import com.larpclient.module.AimAssist;
import net.minecraft.class_310;
import net.minecraft.class_312;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin({class_312.class})
public abstract class MouseUpdateMouseMixin2 {
   @ModifyArgs(
      method = {"method_1606(D)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_5872(DD)V"
      )},
      order = 1100,
      require = 1,
      allow = 1
   )
   private void q(Args arg1, double arg2) {
      WeaponRenderHelper.Type_h w7$type_h = AimAssist.OAsW7_Type_h(class_310.method_1551().field_1724, (Double)arg1.get(0), (Double)arg1.get(1), arg2);
      arg1.set(0, (Double)arg1.get(0) + w7$type_h.yaw());
      arg1.set(1, (Double)arg1.get(1) + w7$type_h.pitch());
   }
}
