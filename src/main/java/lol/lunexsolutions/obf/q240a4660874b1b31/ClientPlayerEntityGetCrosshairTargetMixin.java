package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.AntiTrap;
import lol.lunexsolutions.module.IgnoreEntity;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import java.util.function.Predicate;
import net.minecraft.class_1297;
import net.minecraft.class_310;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_746.class})
public class ClientPlayerEntityGetCrosshairTargetMixin {
   @ModifyExpressionValue(
      method = {"method_76763(Lnet/minecraft/class_1297;DDF)Lnet/minecraft/class_239;"},
      AtEStateHelper = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/class_1301;field_52443:Ljava/util/function/Predicate;"
      )}
   )
   private static Predicate<class_1297> J(Predicate<class_1297> arg0) {
      return !class_310.method_1551().field_1690.field_1904.method_1434()
         ? arg0
         : arg0.and(var0x -> !AntiTrap.TAsBoolean(var0x) && !IgnoreEntity.yAsBoolean(var0x));
   }

   @ModifyExpressionValue(
      method = {"method_76762(FLnet/minecraft/class_1297;)Lnet/minecraft/class_239;"},
      AtEStateHelper = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/class_1301;field_52443:Ljava/util/function/Predicate;"
      )}
   )
   private Predicate<class_1297> C(Predicate<class_1297> arg1) {
      return J(arg1);
   }
}
