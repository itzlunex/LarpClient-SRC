package lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25;

import lol.lunexsolutions.FakeSpawnerController;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({class_2818.class})
public abstract class WorldChunkMixin {
   @Shadow
   @Final
   private class_1937 field_12858;

   @Redirect(
      method = {"method_12208(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;", "method_12204(Lnet/minecraft/class_2338;Lnet/minecraft/class_2487;)Lnet/minecraft/class_2586;", "method_12007(Lnet/minecraft/class_2586;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2818;method_8320(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;"
      )}
   )
   private class_2680 w(class_2818 arg1, class_2338 arg2) {
      if (this.field_12858 instanceof class_638 && FakeSpawnerController.ZAsMa().vAsBoolean(arg2)) {
         int i = arg1.method_31602(arg2.method_10264());
         return i >= 0 && i < arg1.method_12006().length
            ? arg1.method_38259(i).method_12254(arg2.method_10263() & 15, arg2.method_10264() & 15, arg2.method_10260() & 15)
            : class_2246.field_10124.method_9564();
      } else {
         return arg1.method_8320(arg2);
      }
   }
}
