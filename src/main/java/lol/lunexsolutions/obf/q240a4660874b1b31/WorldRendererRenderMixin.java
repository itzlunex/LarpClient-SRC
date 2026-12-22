package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.XVoidOps;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.class_4184;
import net.minecraft.class_761;
import net.minecraft.class_9779;
import net.minecraft.class_9922;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_761.class})
public class WorldRendererRenderMixin {
   @Unique
   private static boolean C;

   @Inject(
      method = {"method_22710(Lnet/minecraft/class_9922;Lnet/minecraft/class_9779;ZLnet/minecraft/class_4184;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void A(
      class_9922 arg1,
      class_9779 arg2,
      boolean arg3,
      class_4184 arg4,
      Matrix4f arg5,
      Matrix4f arg6,
      Matrix4f arg7,
      GpuBufferSlice arg8,
      Vector4f arg9,
      boolean arg10,
      CallbackInfo arg11
   ) {
      XVoidOps.wAsVoid(arg4, arg5, arg6, arg9);
      if (!C) {
         C = true;
         ClientLog.XVoidOps("Render", "1.21.11 native world matrices and fog captured");
      }
   }
}
