package com.larpclient.mixin.sodium;

import com.larpclient.TerrainMaterialClassifier;
import net.minecraft.class_287;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin({class_287.class})
public abstract class BufferBuilderMixin {
   @ModifyVariable(
      method = {"method_23919(FFFIFFIIFFF)V"},
      at = {@At("HEAD")},
      argsOnly = true,
      ordinal = 0
   )
   private int f(int arg1, float arg2, float arg3, float arg4) {
      return TerrainMaterialClassifier.OAsInt(arg1, arg2, arg3, arg4);
   }
}
