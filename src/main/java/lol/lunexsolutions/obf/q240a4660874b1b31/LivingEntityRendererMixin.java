package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.module.Aura;
import lol.lunexsolutions.module.Chams;
import lol.lunexsolutions.module.ESP;
import lol.lunexsolutions.module.Mace;
import lol.lunexsolutions.module.Module3DUI;
import lol.lunexsolutions.module.SpinBot;
import net.minecraft.class_10042;
import net.minecraft.class_1309;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_583;
import net.minecraft.class_922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_922.class})
public class LivingEntityRendererMixin<T extends class_1309, S extends class_10042, M extends class_583<? super S>> {
   @Inject(
      method = {"method_62355(Lnet/minecraft/class_1309;Lnet/minecraft/class_10042;F)V"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void B(T arg1, S arg2, float arg3, CallbackInfo arg4) {
      try {
         Chams chams = Chams.mAsChams();
         int i = chams == null ? 0 : chams.uAsInt(arg1);
         if (i == 0) {
            i = ESP.IntegerHelper(arg1);
         }

         if (i != 0) {
            arg2.field_61821 = i;
         }

         Aura aura = Aura.fAsAura();
         Mace mace = Mace.yAsMace();
         if ((aura != null || mace != null) && arg1 == class_310.method_1551().field_1724) {
            float f = arg2.field_53446 + arg2.field_53447;
            if (mace != null && mace.rAsBoolean()) {
               arg2.field_53446 = mace.UAsFloat(arg2.field_53446, f);
            } else if (aura != null) {
               arg2.field_53446 = aura.BAsFloat(arg2.field_53446, f);
            }

            arg2.field_53447 = class_3532.method_15393(f - arg2.field_53446);
         }

         SpinBot spinbot = SpinBot.GAsSpinBot();
         if (spinbot != null && arg1 == class_310.method_1551().field_1724) {
            arg2.field_53446 = spinbot.gAsFloat(arg2.field_53446, arg3);
            arg2.field_53447 = spinbot.gAsFloat(arg2.field_53447);
         }

         Module3DUI.nAsVoid(arg1, arg2, arg3);
      } catch (Exception exception) {
         ClientLog.hAsVoid("Render", "LivingEntityRendererMixin callback failed", exception);
      }
   }
}
