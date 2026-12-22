package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.ActivationScreen;
import lol.lunexsolutions.ClientTitleScreen;
import lol.lunexsolutions.LunexSolutions;
import lol.lunexsolutions.ModuleSearchPanel;
import lol.lunexsolutions.SessionManager;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_442;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_442.class})
public abstract class TitleScreenMixin extends class_437 {
   protected TitleScreenMixin(class_2561 arg1) {
      super(arg1);
   }

   @Inject(
      method = {"method_25426()V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void y(CallbackInfo arg1) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      LunexSolutions.F = true;
      if (SessionManager.HAsBoolean() && !ClientTitleScreen.QAsBoolean()) {
         this.method_37063(
            class_4185.method_46430(class_2561.method_43470("lunex client"), var2xx -> class_310.method_1507(ModuleSearchPanel.MAsScreen(this)))
               .method_46434(4, 4, 90, 20)
               .method_46431()
         );
      } else {
         class_310.execute(() -> {
            if (class_310.field_1755 instanceof class_442) {
               if (!SessionManager.HAsBoolean()) {
                  class_310.method_1507(new ActivationScreen());
               } else if (ClientTitleScreen.QAsBoolean()) {
                  class_310.method_1507(new ClientTitleScreen());
               }
            }
         });
      }
   }
}
