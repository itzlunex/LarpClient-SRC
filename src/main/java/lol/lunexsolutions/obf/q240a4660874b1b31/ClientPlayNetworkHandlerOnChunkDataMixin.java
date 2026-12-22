package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.ChunkLightCapture;
import lol.lunexsolutions.module.MotionScanner;
import lol.lunexsolutions.module.PrimeChunkFinder;
import net.minecraft.class_2672;
import net.minecraft.class_2676;
import net.minecraft.class_634;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class ClientPlayNetworkHandlerOnChunkDataMixin {
   @Shadow
   private class_638 field_3699;

   @Inject(
      method = {"method_11128(Lnet/minecraft/class_2672;)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void h(class_2672 arg1, CallbackInfo arg2) {
      PrimeChunkFinder.mAsVoid(this.field_3699, arg1.method_11523(), arg1.method_11524(), arg1.method_38599(), true);
      ChunkLightCapture.RAsVoid(this.field_3699, arg1.method_11523(), arg1.method_11524(), arg1.method_38599());
      MotionScanner.oAsVoid(this.field_3699, arg1.method_11523(), arg1.method_11524(), arg1.method_38599());
   }

   @Inject(
      method = {"method_11143(Lnet/minecraft/class_2676;)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void Y(class_2676 arg1, CallbackInfo arg2) {
      PrimeChunkFinder.mAsVoid(this.field_3699, arg1.method_11558(), arg1.method_11554(), arg1.method_38600(), false);
      ChunkLightCapture.RAsVoid(this.field_3699, arg1.method_11558(), arg1.method_11554(), arg1.method_38600());
      MotionScanner.oAsVoid(this.field_3699, arg1.method_11558(), arg1.method_11554(), arg1.method_38600());
   }
}
