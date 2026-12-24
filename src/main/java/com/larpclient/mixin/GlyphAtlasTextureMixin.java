package com.larpclient.mixin;

import com.larpclient.ClientLog;
import com.larpclient.AlphaColorHelper;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.util.function.Supplier;
import net.minecraft.class_1044;
import net.minecraft.class_380;
import net.minecraft.class_8538;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_380.class})
public abstract class GlyphAtlasTextureMixin extends class_1044 {
   @Inject(
      method = {"<init>"},
      at = {@At("RETURN")}
   )
   private void B(Supplier<String> arg1, class_8538 arg2, boolean arg3, CallbackInfo arg4) {
      String s = arg1.get();
      if (AlphaColorHelper.AAsBoolean(this.field_56974, s, arg3)) {
         this.field_63613 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
         ClientLog.XAsVoid("Font", "Linear UI glyph sampling selected for {}", s);
      }
   }
}
