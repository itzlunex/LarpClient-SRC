package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.Backtrack;
import net.minecraft.class_148;
import net.minecraft.class_2547;
import net.minecraft.class_2596;
import net.minecraft.class_2600;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({class_634.class})
public abstract class ClientPlayNetworkHandlerMixin {
   @Redirect(
      method = {"method_48294(Lnet/minecraft/class_8042;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2596;method_65081(Lnet/minecraft/class_2547;)V"
      )}
   )
   private <T extends class_2547> void I(class_2596<T> arg1, T arg2) {
      Runnable runnable = () -> {
         if (arg2.method_52413(arg1)) {
            try {
               arg1.method_65081(arg2);
            } catch (Exception exception) {
               if (exception instanceof class_148 class_148 && class_148.getCause() instanceof OutOfMemoryError) {
                  throw class_2600.method_59854(exception, arg1, arg2);
               }

               arg2.method_59807(arg1, exception);
            }
         }
      };
      if (Backtrack.WAsBoolean() || !Backtrack.MAsBoolean(arg1, arg2, runnable)) {
         arg1.method_65081(arg2);
      }
   }
}
