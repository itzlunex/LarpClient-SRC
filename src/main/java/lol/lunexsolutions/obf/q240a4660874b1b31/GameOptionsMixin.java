package lol.lunexsolutions.obf.q240a4660874b1b31;

import net.minecraft.class_315;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin({class_315.class})
public abstract class GameOptionsMixin {
   @ModifyArg(
      method = {"<init>"},
      slice = {@Slice(
         from = @At(
            value = "CONSTANT",
            args = {"stringValue=options.guiScale"}
         ),
         to = @At(
            value = "FIELD",
            target = "Lnet/minecraft/class_315;field_1868:Lnet/minecraft/class_7172;"
         )
      )},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_7172;<init>(Ljava/lang/String;Lnet/minecraft/class_7172$class_7277;Lnet/minecraft/class_7172$class_7303;Lnet/minecraft/class_7172$class_7178;Ljava/lang/Object;Ljava/util/function/Consumer;)V"
      )},
      index = 4,
      require = 1,
      allow = 1
   )
   private Object U(Object arg1) {
      return 2;
   }
}
