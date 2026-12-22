package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.AuraCombatState;
import lol.lunexsolutions.module.Freecam;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4604;
import net.minecraft.class_761;
import net.minecraft.class_898;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({class_761.class})
public abstract class WorldRendererFillEntityRenderStatesMixin {
   @Unique
   private boolean H;

   @WrapOperation(
      method = {"method_72917(Lnet/minecraft/class_4184;Lnet/minecraft/class_4604;Lnet/minecraft/class_9779;Lnet/minecraft/class_11658;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_898;method_3950(Lnet/minecraft/class_1297;Lnet/minecraft/class_4604;DDD)Z"
      )}
   )
   private boolean t(class_898 arg1, class_1297 arg2, class_4604 arg3, double arg4, double arg6, double arg8, Operation<Boolean> arg10) {
      return (!AuraCombatState.oAsBoolean() || Freecam.bAsBoolean() || arg2 != class_310.method_1551().field_1724)
         && (Boolean)arg10.call(new Object[]{arg1, arg2, arg3, arg4, arg6, arg8});
   }

   @Redirect(
      method = {"method_72917(Lnet/minecraft/class_4184;Lnet/minecraft/class_4604;Lnet/minecraft/class_9779;Lnet/minecraft/class_11658;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_761;method_40050(Lnet/minecraft/class_2338;)Z"
      )}
   )
   private boolean c(class_761 arg1, class_2338 arg2) {
      return AuraCombatState.oAsBoolean() || arg1.method_40050(arg2);
   }

   @WrapOperation(
      method = {"method_22710(Lnet/minecraft/class_9922;Lnet/minecraft/class_9779;ZLnet/minecraft/class_4184;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_761;method_74752(Lnet/minecraft/class_4184;Lnet/minecraft/class_4604;Z)V"
      )}
   )
   private void r(class_761 arg1, class_4184 arg2, class_4604 arg3, boolean arg4, Operation<Void> arg5) {
      boolean flag = AuraCombatState.oAsBoolean();
      if (flag != this.H) {
         arg1.method_3292();
      }

      this.H = flag;
      if (!flag) {
         arg5.call(new Object[]{arg1, arg2, arg3, arg4});
      } else {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         boolean flag1 = class_310.field_1730;

         try {
            class_310.field_1730 = false;
            arg5.call(new Object[]{arg1, arg2, arg3, arg4});
         } finally {
            class_310.field_1730 = flag1;
         }
      }
   }
}
