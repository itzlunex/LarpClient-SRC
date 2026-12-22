package lol.lunexsolutions.obf.q240a4660874b1b31.qd011e4617e5613bc.qc26c7a5698583805;

import lol.lunexsolutions.SodiumTerrainMaterialBridge;
import lol.lunexsolutions.TerrainMaterialClassifier;
import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(
   targets = {"net/caffeinemc/mods/sodium/client/render/chunk/compile/pipeline/BlockRenderer"},
   remap = false
)
public abstract class BlockRendererMixin {
   @Unique
   private class_1922 h;

   @Inject(
      method = {"prepare"},
      AtEStateHelper = {@At("HEAD")},
      require = 0,
      remap = false
   )
   private void T(@Coerce Object arg1, @Coerce Object arg2, @Coerce Object arg3, CallbackInfo arg4) {
      this.h = arg2 instanceof class_1922 class_1922 ? class_1922 : null;
   }

   @Inject(
      method = {"release"},
      AtEStateHelper = {@At("HEAD")},
      require = 0,
      remap = false
   )
   private void M(CallbackInfo arg1) {
      this.h = null;
      TerrainMaterialClassifier.aAsVoid();
   }

   @Inject(
      method = {"renderModel"},
      AtEStateHelper = {@At("HEAD")},
      require = 0,
      remap = false
   )
   private void P(@Coerce Object arg1, class_2680 arg2, class_2338 arg3, class_2338 arg4, CallbackInfo arg5) {
      TerrainMaterialClassifier.NAsVoid(arg2, arg4, this.h, arg3);
   }

   @Inject(
      method = {"renderModel"},
      AtEStateHelper = {@At("RETURN")},
      require = 0,
      remap = false
   )
   private void y(@Coerce Object arg1, class_2680 arg2, class_2338 arg3, class_2338 arg4, CallbackInfo arg5) {
      TerrainMaterialClassifier.aAsVoid();
   }

   @Inject(
      method = {"bufferQuad"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/caffeinemc/mods/sodium/client/render/chunk/vertex/builder/ChunkMeshBufferBuilder;push([Lnet/caffeinemc/mods/sodium/client/render/chunk/vertex/format/ChunkVertexEncoder$Vertex;I)V"
      )},
      require = 0,
      remap = false
   )
   private void v(@Coerce Object arg1, float[] arg2, @Coerce Object arg3, CallbackInfo arg4) {
      SodiumTerrainMaterialBridge.uAsVoid(this);
   }
}
