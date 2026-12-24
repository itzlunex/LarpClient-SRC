package com.larpclient.mixin;

import com.larpclient.module.FastUse;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin({class_310.class})
public class MinecraftClientDoItemUseMixin {
   @ModifyConstant(
      method = {"method_1583()V"},
      constant = {@Constant(
         intValue = 4
      )},
      require = 1,
      allow = 1
   )
   private int R(int arg1) {
      return FastUse.HAsInt(arg1);
   }
}
