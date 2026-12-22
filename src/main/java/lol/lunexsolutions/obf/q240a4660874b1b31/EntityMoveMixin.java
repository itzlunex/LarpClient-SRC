package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.AirStuck;
import lol.lunexsolutions.module.ElytraMotion;
import net.minecraft.class_1297;
import net.minecraft.class_1313;
import net.minecraft.class_243;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1297.class})
public class EntityMoveMixin {
   @Inject(
      method = {"method_5784(Lnet/minecraft/class_1313;Lnet/minecraft/class_243;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void L(class_1313 arg1, class_243 arg2, CallbackInfo arg3) {
      if (((Object)this) == class_310.method_1551().field_1724) {
         AirStuck airstuck = AirStuck.zAsAirStuck();
         ElytraMotion elytramotion = ElytraMotion.vAsElytraMotion();
         if (airstuck != null && airstuck.wAsBoolean() || elytramotion != null && elytramotion.ZAsBoolean()) {
            ((class_1297)(Object)this).method_18799(class_243.field_1353);
            arg3.cancel();
         }
      }
   }
}
