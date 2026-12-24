package com.larpclient.mixin.render;

import com.larpclient.CrystalChams;
import net.minecraft.class_9946;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin({class_9946.class})
public class EndCrystalEntityModelMixin {
   @ModifyArg(
      method = {"method_62083(Lnet/minecraft/class_10014;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_7833;rotationDegrees(F)Lorg/joml/Quaternionf;"
      )}
   )
   private float W(float arg1) {
      CrystalChams crystalchams = CrystalChams.hAsCrystalChams();
      return arg1 * (crystalchams == null ? 1.0F : crystalchams.xAsFloat());
   }

   @ModifyArg(
      method = {"method_62083(Lnet/minecraft/class_10014;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/joml/Quaternionf;rotateY(F)Lorg/joml/Quaternionf;"
      )}
   )
   private float v(float arg1) {
      CrystalChams crystalchams = CrystalChams.hAsCrystalChams();
      return arg1 * (crystalchams == null ? 1.0F : crystalchams.xAsFloat());
   }
}
