package lol.lunexsolutions.obf.q240a4660874b1b31;

import net.minecraft.class_1011;
import net.minecraft.class_10538;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_10538.class})
public interface PlayerSkinTextureDownloaderInvoker {
   @Invoker("method_65863")
   static class_1011 lunexProcessSkin(class_1011 arg0, String arg1) {
      throw new AssertionError("Mixin invoker");
   }
}
