package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.StretchedRes;
import net.minecraft.class_757;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin({class_757.class})
public class GameRendererGetBasicProjectionMatrixMixin {
   @ModifyArg(
      method = {"method_22973(F)Lorg/joml/Matrix4f;"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lorg/joml/Matrix4f;perspective(FFFF)Lorg/joml/Matrix4f;"
      )},
      index = 1
   )
   private float B(float arg1) {
      return arg1 / StretchedRes.hAsFloat();
   }
}
