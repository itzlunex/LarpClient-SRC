package lol.lunexsolutions.obf.q240a4660874b1b31.qd011e4617e5613bc.qc26c7a5698583805;

import lol.lunexsolutions.SnowSubdivision;
import lol.lunexsolutions.TerrainMaterialClassifier;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.List;
import net.minecraft.class_10889;
import net.minecraft.class_1920;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_776;
import net.minecraft.class_9810;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_9810.class})
public abstract class SectionBuilderMixin {
   @WrapOperation(
      method = {"method_60904(Lnet/minecraft/class_4076;Lnet/minecraft/class_853;Lnet/minecraft/class_8251;Lnet/minecraft/class_750;)Lnet/minecraft/class_9810$class_9811;"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_776;method_3355(Lnet/minecraft/class_2680;Lnet/minecraft/class_2338;Lnet/minecraft/class_1920;Lnet/minecraft/class_4587;Lnet/minecraft/class_4588;ZLjava/util/List;)V"
      )}
   )
   private void y(
      class_776 arg1,
      class_2680 arg2,
      class_2338 arg3,
      class_1920 arg4,
      class_4587 arg5,
      class_4588 arg6,
      boolean arg7,
      List<class_10889> arg8,
      Operation<Void> arg9
   ) {
      TerrainMaterialClassifier.QAsVoid(arg2, arg3.method_10263() & 15, arg3.method_10264() & 15, arg3.method_10260() & 15, arg4, arg3);

      try {
         arg9.call(new Object[]{arg1, arg2, arg3, arg4, arg5, SnowSubdivision.zAsVertexConsumer(arg6), arg7, arg8});
      } finally {
         TerrainMaterialClassifier.zAsVoid();
      }
   }
}
