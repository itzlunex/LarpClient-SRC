package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.LunexsetGrounded;
import lol.lunexsolutions.Xo;
import lol.lunexsolutions.module.ItemPhysic;
import net.minecraft.class_10039;
import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_1542;
import net.minecraft.class_238;
import net.minecraft.class_4587;
import net.minecraft.class_7833;
import net.minecraft.class_916;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_916.class})
public abstract class ItemEntityRendererMixin {
   @Inject(
      method = {"method_62470(Lnet/minecraft/class_1542;Lnet/minecraft/class_10039;F)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void I(class_1542 arg1, class_10039 arg2, float arg3, CallbackInfo arg4) {
      ((LunexsetGrounded)arg2).lunex$setGrounded(arg1.method_24828());
      ((LunexsetGrounded)arg2).lunex$setFloating(!arg1.method_24828() && arg1.method_5799());
   }

   @Inject(
      method = {"method_3996(Lnet/minecraft/class_10039;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_916;method_72986(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_10428;Lnet/minecraft/class_5819;Lnet/minecraft/class_238;)V"
      )}
   )
   private void A(class_10039 arg1, class_4587 arg2, class_11659 arg3, class_12075 arg4, CallbackInfo arg5) {
      ItemPhysic itemphysic = ItemPhysic.lAsItemPhysic();
      if (itemphysic != null && itemphysic.isRuntimeActive()) {
         class_238 class_238 = arg1.field_55310.method_72173();
         float f = (float)Math.sin(arg1.field_53328 / 10.0F + arg1.field_53435) * 0.1F + 0.1F;
         float f1 = -((float)class_238.field_1322) + 0.0625F;
         float f2 = class_1542.method_27314(arg1.field_53328, arg1.field_53435);
         arg2.method_22907(class_7833.field_40716.rotation(-f2));
         arg2.method_46416(0.0F, -f - f1, 0.0F);
         LunexsetGrounded LunexsetGrounded = (LunexsetGrounded)arg1;
         Xo.Type_r Xo$type_r = ItemEntityRendererMixin.tAsXo_Type_r(
            LunexsetGrounded.lunex$isGrounded(),
            LunexsetGrounded.lunex$isFloating(),
            itemphysic.wAsBoolean(),
            arg1.field_53328,
            arg1.field_53435,
            class_238.field_1322,
            class_238.field_1321,
            class_238.field_1324
         );
         arg2.method_22904(0.0, Xo$type_r.height(), 0.0);
         if (Xo$type_r.billboard()) {
            arg2.method_22907(arg4.field_63081);
            arg2.method_22905(1.1F, 1.1F, 1.0F);
         } else {
            arg2.method_22907(class_7833.field_40716.rotation((float)Xo$type_r.yaw()));
            arg2.method_22907(class_7833.field_40714.rotation((float)Xo$type_r.pitch()));
            arg2.method_22907(class_7833.field_40718.rotation((float)Xo$type_r.roll()));
         }
      }
   }

   @Mixin({class_10039.class})
   public abstract static class qe256507c28a034f1 implements LunexsetGrounded {
      @Unique
      private boolean b;
      @Unique
      private boolean l;

      @Override
      public void lunex$setGrounded(boolean arg1) {
         this.b = arg1;
      }

      @Override
      public boolean lunex$isGrounded() {
         return this.b;
      }

      @Override
      public void lunex$setFloating(boolean arg1) {
         this.l = arg1;
      }

      @Override
      public boolean lunex$isFloating() {
         return this.l;
      }
   }
}
