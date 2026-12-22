package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.Lunexheadles;
import lol.lunexsolutions.Mj;
import lol.lunexsolutions.LunexmarkSkinInfo;
import net.minecraft.class_10055;
import net.minecraft.class_591;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_591.class})
public abstract class PlayerEntityModelMixin implements LunexmarkSkinInfo {
   private static final String E = "setupAnim(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V";
   @Unique
   private boolean r;
   @Unique
   private boolean w;

   @Override
   public void lunex$markSkin() {
      this.r = true;
   }

   @Inject(
      method = {"method_62110(Lnet/minecraft/class_10055;)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void f(class_10055 arg1, CallbackInfo arg2) {
      if (this.w) {
         ((class_591)(Object)this).field_3398.field_3665 = true;
         this.w = false;
      }
   }

   @Inject(
      method = {"method_62110(Lnet/minecraft/class_10055;)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void h(class_10055 arg1, CallbackInfo arg2) {
      Lunexheadles Lunexheadles = (Lunexheadles)arg1;
      if (Mj.gAsBoolean((class_591)(Object)this, this.r, Lunexheadles.lunex$headless(), Lunexheadles.lunex$korblox())) {
         this.w = true;
      }
   }
}
