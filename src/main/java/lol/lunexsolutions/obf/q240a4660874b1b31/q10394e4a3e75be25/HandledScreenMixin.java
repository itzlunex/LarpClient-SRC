package lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25;

import lol.lunexsolutions.AuctionMenuText;
import lol.lunexsolutions.ChatMessages;
import lol.lunexsolutions.FakeSpawnerController;
import lol.lunexsolutions.VisualInventory;
import lol.lunexsolutions.PetLightSampler;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.Set;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_465;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_465.class})
public abstract class HandledScreenMixin {
   @Shadow
   protected class_1703 field_2797;
   @Shadow
   protected class_1735 field_2787;
   @Shadow
   @Final
   protected Set<class_1735> field_2793;

   @ModifyVariable(
      method = {"method_2385(Lnet/minecraft/class_332;Lnet/minecraft/class_1735;II)V"},
      AtEStateHelper = {@At("HEAD")},
      argsOnly = true
   )
   private class_1735 b(class_1735 arg1) {
      return VisualInventory.eAsSlot(this.field_2797, arg1);
   }

   @Inject(
      method = {"method_64240(DD)Lnet/minecraft/class_1735;"},
      AtEStateHelper = {@At("RETURN")},
      cancellable = true
   )
   private void p(double arg1, double arg3, CallbackInfoReturnable<class_1735> arg5) {
      if (arg5.getReturnValue() != null) {
         arg5.setReturnValue(VisualInventory.tAsSlot(this.field_2797, (class_1735)arg5.getReturnValue(), this.field_2793));
      }
   }

   @WrapOperation(
      method = {"method_2385(Lnet/minecraft/class_332;Lnet/minecraft/class_1735;II)V", "method_71083(Lnet/minecraft/class_332;II)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1799;method_46651(I)Lnet/minecraft/class_1799;"
      )}
   )
   private class_1799 N(class_1799 arg1, int arg2, Operation<class_1799> arg3) {
      return FakeSpawnerController.ZAsMa().MAsItemStack(arg1, (class_1799)arg3.call(new Object[]{arg1, arg2}));
   }

   @Inject(
      method = {"method_64508(Lnet/minecraft/class_332;II)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void i(class_332 arg1, int arg2, int arg3, CallbackInfo arg4) {
      if (this.field_2787 != null) {
         this.field_2787 = VisualInventory.eAsSlot(this.field_2797, this.field_2787);
      }
   }

   @Inject(
      method = {"method_2383(Lnet/minecraft/class_1735;IILnet/minecraft/class_1713;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void o(class_1735 arg1, int arg2, int arg3, class_1713 arg4, CallbackInfo arg5) {
      if (VisualInventory.DAsBoolean()) {
         arg5.cancel();
      } else if (arg4 == class_1713.field_7790 && FakeSpawnerController.ZAsMa().jAsBoolean(this.field_2797, arg1, arg3)) {
         arg5.cancel();
      } else if (VisualInventory.YAsBoolean(arg1)) {
         ChatMessages.RAsVoid(
            class_2561.method_43470("This slot is reserved or awaiting real items. Free a physical slot or finish the operation first."), true
         );
         arg5.cancel();
      } else if (arg4 == class_1713.field_7793 && FakeSpawnerController.ZAsMa().hAsBoolean(this.field_2797.method_34255())) {
         ChatMessages.RAsVoid(class_2561.method_43470("These backing stacks are reserved by placed spawners. Move visible stacks individually."), true);
         arg5.cancel();
      } else if (arg4 == class_1713.field_7791 && arg3 >= 0 && arg3 < 9 && VisualInventory.jAsBoolean()) {
         VisualInventory.PlayerActionHandler(this.field_2797, arg1, arg3);
         arg5.cancel();
      } else {
         if (arg4 == class_1713.field_7794) {
            FakeSpawnerController.ZAsMa().iAsVoid(arg1);
         }

         if (arg4 == class_1713.field_7791 && arg1 != null && arg1.method_7677().method_31574(class_1802.field_8606) && arg3 >= 0 && arg3 < 9) {
            FakeSpawnerController.ZAsMa().nAsVoid(VisualInventory.rAsInt(arg3));
         }

         FakeSpawnerController.ZAsMa().jAsVoid(this.field_2797, arg1);
         VisualInventory.ZAsVoid(arg1);
      }
   }

   @Inject(
      method = {"method_25432()V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void D(CallbackInfo arg1) {
      FakeSpawnerController.ZAsMa().wAsVoid(((class_437)(Object)this).method_25440(), this.field_2797);
   }

   @Inject(
      method = {"method_2383(Lnet/minecraft/class_1735;IILnet/minecraft/class_1713;)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void z(class_1735 arg1, int arg2, int arg3, class_1713 arg4, CallbackInfo arg5) {
      if (arg1 != null && arg4 == class_1713.field_7790 && AuctionMenuText.WAsBoolean(arg1.method_7677())) {
         long i = AuctionMenuText.yAsLong();
         if (i > 0L) {
            o.qAsVoid(i);
         }
      }
   }
}
