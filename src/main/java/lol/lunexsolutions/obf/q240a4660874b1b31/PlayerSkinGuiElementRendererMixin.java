package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.AccountCosmeticsRenderer;
import net.minecraft.class_11238;
import net.minecraft.class_11239;
import net.minecraft.class_11255;
import net.minecraft.class_4587;
import net.minecraft.class_4597.class_4598;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_11238.class})
public abstract class PlayerSkinGuiElementRendererMixin extends class_11239<class_11255> {
   private static final String Q = "renderToTexture(Lnet/minecraft/client/gui/render/state/pip/GuiSkinRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;)V";
   @Unique
   private final Matrix4f O = new Matrix4f();

   protected PlayerSkinGuiElementRendererMixin(class_4598 arg1) {
      super(arg1);
   }

   @Inject(
      method = {"method_70912(Lnet/minecraft/class_11255;Lnet/minecraft/class_4587;)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void H(class_11255 arg1, class_4587 arg2, CallbackInfo arg3) {
      this.O.set(arg2.method_23760().method_23761());
   }

   @Inject(
      method = {"method_70912(Lnet/minecraft/class_11255;Lnet/minecraft/class_4587;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4597$class_4598;method_22993()V",
         shift = Shift.AFTER
      )}
   )
   private void A(class_11255 arg1, class_4587 arg2, CallbackInfo arg3) {
      AccountCosmeticsRenderer.Obf_863015af(arg1, this.O, arg2, super.field_59933);
   }
}
