package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.DisplayAliasManager;
import lol.lunexsolutions.LunexSolutions;
import lol.lunexsolutions.module.Nametags;
import net.minecraft.class_10017;
import net.minecraft.class_10055;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_897;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_897.class})
public class EntityRendererMixin {
   @Inject(
      method = {"method_62354(Lnet/minecraft/class_1297;Lnet/minecraft/class_10017;F)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void O(class_1297 arg1, class_10017 arg2, float arg3, CallbackInfo arg4) {
      if (arg1 instanceof class_1657 && arg2.field_53337 != null) {
         arg2.field_53337 = DisplayAliasManager.pAsText(arg1.method_5667(), ((class_1657)arg1).method_7334().name(), arg2.field_53337);
      }

      LunexSolutions lunexsolutions = LunexSolutions.CAsLunexSolutions();
      if (lunexsolutions != null) {
         Nametags nametags = lunexsolutions.mAsF().EAsModule(Nametags.class);
         if (nametags != null && nametags.CAsBoolean(arg1)) {
            arg2.field_53337 = null;
            if (arg2 instanceof class_10055 class_10055) {
               class_10055.field_53525 = null;
            }
         }
      }
   }
}
