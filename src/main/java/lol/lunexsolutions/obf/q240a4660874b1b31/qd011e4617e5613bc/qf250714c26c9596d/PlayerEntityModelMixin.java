package lol.lunexsolutions.obf.q240a4660874b1b31.qd011e4617e5613bc.qf250714c26c9596d;

import lol.lunexsolutions.PlayerJointTransforms;
import lol.lunexsolutions.WalkStyle;
import lol.lunexsolutions.RestoreWalkRig;
import net.minecraft.class_10055;
import net.minecraft.class_1306;
import net.minecraft.class_4587;
import net.minecraft.class_591;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_591.class})
public abstract class PlayerEntityModelMixin implements RestoreWalkRig {
   @Unique
   private PlayerJointTransforms l;

   @Unique
   @Override
   public void restoreWalkRig() {
      if (this.l != null) {
         this.l.TextStyleHelper();
      }
   }

   @Unique
   @Override
   public void applyJoints(float[] arg1, class_10055 arg2) {
      if (this.l == null) {
         this.l = new PlayerJointTransforms((class_591)(Object)this);
      }

      this.l.fAsVoid(arg1, arg2);
   }

   @Inject(
      method = {"method_62110(Lnet/minecraft/class_10055;)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void o(class_10055 arg1, CallbackInfo arg2) {
      if (this.l != null) {
         this.l.TextStyleHelper();
      }
   }

   @Inject(
      method = {"method_72859(Lnet/minecraft/class_10055;Lnet/minecraft/class_1306;Lnet/minecraft/class_4587;)V"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void y(class_10055 arg1, class_1306 arg2, class_4587 arg3, CallbackInfo arg4) {
      if (this.l != null) {
         this.l.dAsVoid(arg2, arg3);
      }
   }

   @Inject(
      method = {"method_62110(Lnet/minecraft/class_10055;)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void W(class_10055 arg1, CallbackInfo arg2) {
      WalkStyle walkstyle = WalkStyle.xAsWalkStyle();
      if (walkstyle != null) {
         class_591 class_591 = (class_591)(Object)this;
         float[] afloat = walkstyle.yAsFloatArray(class_591, arg1);
         if (afloat != null) {
            if (this.l == null) {
               this.l = new PlayerJointTransforms(class_591);
            }

            this.l.fAsVoid(afloat, arg1);
         }
      }
   }
}
