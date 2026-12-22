package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.SharedRenderEffects;
import lol.lunexsolutions.module.ClickPulse;
import lol.lunexsolutions.module.DamageMarkers;
import lol.lunexsolutions.module.HitSounds;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_636.class})
public class ClientPlayerInteractionManagerAttackEntityMixin4 {
   @Inject(
      method = {"method_2918(Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void z(class_1657 arg1, class_1297 arg2, CallbackInfo arg3) {
      DamageMarkers damagemarkers = DamageMarkers.DAsDamageMarkers();
      if (damagemarkers != null && arg1 == class_310.method_1551().field_1724) {
         damagemarkers.TextStyleHelper(arg2);
      }

      HitSounds hitsounds = HitSounds.hAsHitSounds();
      if (hitsounds != null && arg1 == class_310.method_1551().field_1724) {
         hitsounds.IAsVoid(arg2);
      }

      ClickPulse clickpulse = ClickPulse.zAsClickPulse();
      if (clickpulse != null && arg1 == class_310.method_1551().field_1724) {
         clickpulse.hAsVoid(arg2);
      }
   }

   @Inject(
      method = {"method_2918(Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void e(class_1657 arg1, class_1297 arg2, CallbackInfo arg3) {
      if (arg2 instanceof class_1309 class_1309) {
         SharedRenderEffects.dAsVoid(class_1309);
      }
   }
}
