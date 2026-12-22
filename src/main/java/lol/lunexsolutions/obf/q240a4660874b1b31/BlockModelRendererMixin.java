package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.XRay;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.List;
import net.minecraft.class_10889;
import net.minecraft.class_1920;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_777;
import net.minecraft.class_778;
import net.minecraft.class_778.class_10931;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_778.class})
public abstract class BlockModelRendererMixin {
   private static final String T = "Lnet/minecraft/client/renderer/block/ModelBlockRenderer;renderModelFaceFlat(Lnet/minecraft/world/level/BlockAndTintGetter;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;IIZLcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;Ljava/util/List;Lnet/minecraft/client/renderer/block/ModelBlockRenderer$CommonRenderStorage;)V";

   @Inject(
      method = {"method_3361(Lnet/minecraft/class_1920;Ljava/util/List;Lnet/minecraft/class_2680;Lnet/minecraft/class_2338;Lnet/minecraft/class_4587;Lnet/minecraft/class_4588;ZI)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void B(
      class_1920 arg1, List<class_10889> arg2, class_2680 arg3, class_2338 arg4, class_4587 arg5, class_4588 arg6, boolean arg7, int arg8, CallbackInfo arg9
   ) {
      if (XRay.aAsBoolean() && XRay.ZAsBoolean(arg3.method_26204())) {
         ((class_778)(Object)this).method_3373(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8);
         arg9.cancel();
      }
   }

   @WrapOperation(
      method = {"method_3373(Lnet/minecraft/class_1920;Ljava/util/List;Lnet/minecraft/class_2680;Lnet/minecraft/class_2338;Lnet/minecraft/class_4587;Lnet/minecraft/class_4588;ZI)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_778;method_3370(Lnet/minecraft/class_1920;Lnet/minecraft/class_2680;Lnet/minecraft/class_2338;IIZLnet/minecraft/class_4587;Lnet/minecraft/class_4588;Ljava/util/List;Lnet/minecraft/class_778$class_10931;)V"
      )}
   )
   private void v(
      class_778 arg1,
      class_1920 arg2,
      class_2680 arg3,
      class_2338 arg4,
      int arg5,
      int arg6,
      boolean arg7,
      class_4587 arg8,
      class_4588 arg9,
      List<class_777> arg10,
      class_10931 arg11,
      Operation<Void> arg12
   ) {
      boolean flag = XRay.aAsBoolean() && XRay.ZAsBoolean(arg3.method_26204());
      arg12.call(new Object[]{arg1, arg2, arg3, arg4, flag ? 15728880 : arg5, arg6, arg7 && !flag, arg8, arg9, arg10, arg11});
   }
}
