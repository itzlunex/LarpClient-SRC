package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.Xa;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import net.minecraft.class_11231;
import net.minecraft.class_11243;
import net.minecraft.class_11767;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_11243.class})
public abstract class GlyphGuiElementRenderStateMixin {
   @Shadow
   @Final
   private class_11767 comp_4637;

   @Inject(
      method = {"comp_4056()Lnet/minecraft/class_11231;"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void c(CallbackInfoReturnable<class_11231> arg1) {
      GpuTextureView gputextureview = this.comp_4637.comp_4629();
      GpuTexture gputexture = gputextureview.texture();
      if (gputexture.getFormat() == TextureFormat.RED8 && Xa.XAsBoolean(gputexture)) {
         arg1.setReturnValue(class_11231.method_70902(gputextureview, RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR)));
      }
   }
}
