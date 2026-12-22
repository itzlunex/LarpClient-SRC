package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.ContainerScale;
import lol.lunexsolutions.Aq;
import lol.lunexsolutions.PetTrailRenderer;
import lol.lunexsolutions.TypeSxt;
import lol.lunexsolutions.module.GUIAnimation;
import net.minecraft.class_11909;
import net.minecraft.class_310;
import net.minecraft.class_312;
import net.minecraft.class_437;
import net.minecraft.class_465;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin({class_312.class})
public abstract class MouseMixin {
   @Unique
   private static float p() {
      class_437 class_437 = class_310.method_1551().field_1755;
      return class_437 instanceof class_465 && class_437 instanceof ContainerScale ContainerScale ? ContainerScale.containerScale() : 1.0F;
   }

   @Unique
   private static double[] L(double arg0, double arg2) {
      class_437 class_437 = class_310.method_1551().field_1755;
      if (class_437 == null) {
         return new double[]{arg0, arg2};
      } else {
         TypeSxt.Type_s TypeSxt$type_s = TypeSxt.JAsXt_Type_s(class_437);
         if (TypeSxt$type_s != null) {
            double[] adouble = TypeSxt$type_s.inverse(arg0, arg2);
            arg0 = adouble[0];
            arg2 = adouble[1];
         }

         Aq.Type_x Aq$type_x = f.bAsAq_Type_x(class_437);
         arg0 = Aq$type_x.localX(arg0, class_437.field_22789 / 2.0);
         arg2 = Aq$type_x.localY(arg2, class_437.field_22790 / 2.0);
         GUIAnimation guianimation = GUIAnimation.kAsGUIAnimation();
         return guianimation == null
            ? new double[]{arg0, arg2}
            : new double[]{guianimation.uAsDouble(arg0, class_437.field_22789 / 2.0, p()), guianimation.uAsDouble(arg2, class_437.field_22790 / 2.0, p())};
      }
   }

   @Unique
   private static class_11909 M(class_11909 arg0) {
      double[] adouble = L(arg0.comp_4798(), arg0.comp_4799());
      return new class_11909(adouble[0], adouble[1], arg0.comp_4800());
   }

   @ModifyArgs(
      method = {"method_1601(JLnet/minecraft/class_11910;I)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_437;method_25402(Lnet/minecraft/class_11909;Z)Z"
      )}
   )
   private void P(Args arg1) {
      arg1.set(0, M((class_11909)arg1.get(0)));
   }

   @ModifyArgs(
      method = {"method_1601(JLnet/minecraft/class_11910;I)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_437;method_25406(Lnet/minecraft/class_11909;)Z"
      )}
   )
   private void U(Args arg1) {
      arg1.set(0, M((class_11909)arg1.get(0)));
   }

   @ModifyArgs(
      method = {"method_55793()V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_437;method_25403(Lnet/minecraft/class_11909;DD)Z"
      )}
   )
   private void V(Args arg1) {
      class_11909 class_11909 = (class_11909)arg1.get(0);
      double d0 = (Double)arg1.get(1);
      double PDoubleOps = (Double)arg1.get(2);
      double[] adouble = L(class_11909.comp_4798() - d0, class_11909.comp_4799() - PDoubleOps);
      double[] adouble1 = L(class_11909.comp_4798(), class_11909.comp_4799());
      arg1.set(0, M(class_11909));
      arg1.set(1, adouble1[0] - adouble[0]);
      arg1.set(2, adouble1[1] - adouble[1]);
   }

   @ModifyArgs(
      method = {"method_55793()V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_437;method_16014(DD)V"
      )}
   )
   private void D(Args arg1) {
      double[] adouble = L((Double)arg1.get(0), (Double)arg1.get(1));
      arg1.set(0, adouble[0]);
      arg1.set(1, adouble[1]);
   }

   @ModifyArgs(
      method = {"method_1598(JDD)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_437;method_25401(DDDD)Z"
      )}
   )
   private void m(Args arg1) {
      double[] adouble = L((Double)arg1.get(0), (Double)arg1.get(1));
      arg1.set(0, adouble[0]);
      arg1.set(1, adouble[1]);
   }
}
