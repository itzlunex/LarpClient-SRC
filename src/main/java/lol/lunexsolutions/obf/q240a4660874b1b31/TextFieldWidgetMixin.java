package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.DoubleRollingState;
import lol.lunexsolutions.module.GUIAnimation;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_2583;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_408;
import net.minecraft.class_5481;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_342.class})
public abstract class TextFieldWidgetMixin {
   @Shadow
   private String field_2092;
   @Shadow
   private int field_60435;
   @Unique
   private final DoubleRollingState j = new DoubleRollingState();
   @Unique
   private int L;

   @Shadow
   public abstract int method_1859();

   @Inject(
      method = {"method_48579(Lnet/minecraft/class_332;IIF)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void m(class_332 arg1, int arg2, int arg3, float arg4, CallbackInfo arg5) {
      GUIAnimation guianimation = GUIAnimation.kAsGUIAnimation();
      this.j
         .zAsVoid(
            this.field_2092, System.nanoTime(), guianimation != null && guianimation.HAsBoolean() && class_310.method_1551().field_1755 instanceof class_408
         );
   }

   @WrapOperation(
      method = {"method_48579(Lnet/minecraft/class_332;IIF)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_342;method_73211(Ljava/lang/String;I)Lnet/minecraft/class_5481;"
      )}
   )
   private class_5481 W(class_342 arg1, String arg2, int arg3, Operation<class_5481> arg4) {
      this.L = arg3;
      return (class_5481)arg4.call(new Object[]{arg1, arg2, arg3});
   }

   @WrapOperation(
      method = {"method_48579(Lnet/minecraft/class_332;IIF)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_332;method_51430(Lnet/minecraft/class_327;Lnet/minecraft/class_5481;IIIZ)V"
      )}
   )
   private void I(class_332 arg1, class_327 arg2, class_5481 arg3, int arg4, int arg5, int arg6, boolean arg7, Operation<Void> arg8) {
      if (!this.j.BAsBoolean()) {
         arg8.call(new Object[]{arg1, arg2, arg3, arg4, arg5, arg6, arg7});
      } else {
         float[] afloat = new float[]{0.0F};
         DoubleRollingState.Type_x DoubleRollingState$type_x = new DoubleRollingState.Type_x(this.L);
         class_342 class_342 = (class_342)(Object)this;
         arg1.method_44379(
            this.field_60435, class_342.method_46427(), this.field_60435 + this.method_1859(), class_342.method_46427() + class_342.method_25364()
         );

         try {
            arg3.accept((var10xx, var11x, arg12) -> {
               int i = DoubleRollingState$type_x.sAsInt(arg12);
               class_5481 class_5481 = net.minecraft.class_5481.method_30741(arg12, var11x);
               arg1.method_51448().pushMatrix();
               arg1.method_51448().translate(afloat[0], (float)this.j.WAsDouble(i));

               try {
                  arg8.call(new Object[]{arg1, arg2, class_5481, arg4, arg5, this.j.gAsInt(arg6, i), arg7});
               } finally {
                  arg1.method_51448().popMatrix();
               }

               afloat[0] += arg2.method_27527().method_30875(class_5481);
               return true;
            });
         } finally {
            arg1.method_44380();
         }
      }
   }
}
