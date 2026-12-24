package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.ClientTitleScreen;
import lol.lunexsolutions.GuiTextureDrawing;
import lol.lunexsolutions.bd;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_350;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_350.class})
public abstract class EntryListWidgetMixin {
   @Inject(
      method = {"method_57715(Lnet/minecraft/class_332;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void f(class_332 arg1, CallbackInfo arg2) {
      if (class_310.method_1551().field_1687 == null && ClientTitleScreen.QAsBoolean()) {
         class_350 class_350 = (class_350)(Object)this;
         GuiTextureDrawing.CAsVoid(arg1, class_350.method_46426(), class_350.method_46427(), class_350.method_25368(), class_350.method_25364(), bd.X);
         arg2.cancel();
      }
   }

   @Inject(
      method = {"method_57713(Lnet/minecraft/class_332;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void X(class_332 arg1, CallbackInfo arg2) {
      if (class_310.method_1551().field_1687 == null && ClientTitleScreen.QAsBoolean()) {
         class_350 class_350 = (class_350)(Object)this;
         int i = bd.A;
         GuiTextureDrawing.CAsVoid(arg1, class_350.method_46426(), class_350.method_46427() - 1, class_350.method_25368(), 1, i);
         GuiTextureDrawing.CAsVoid(arg1, class_350.method_46426(), class_350.method_55443(), class_350.method_25368(), 1, i);
         arg2.cancel();
      }
   }
}
