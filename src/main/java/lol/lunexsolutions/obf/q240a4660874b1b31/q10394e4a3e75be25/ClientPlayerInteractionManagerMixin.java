package lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25;

import lol.lunexsolutions.AuctionConfirmScreen;
import lol.lunexsolutions.FakeSpawnerController;
import lol.lunexsolutions.FakeSpawnerTransaction;
import lol.lunexsolutions.Sha256Digest;
import lol.lunexsolutions.SpawnerLootScreen;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1713;
import net.minecraft.class_1750;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_636.class})
public abstract class ClientPlayerInteractionManagerMixin {
   @Unique
   private int m;

   @Inject(
      method = {"method_2909(Lnet/minecraft/class_1799;I)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void x(class_1799 arg1, int arg2, CallbackInfo arg3) {
      if (Sha256Digest.oAsBoolean(arg1)) {
         arg3.cancel();
      }
   }

   @Inject(
      method = {"method_2915(Lnet/minecraft/class_1799;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void P(class_1799 arg1, CallbackInfo arg2) {
      if (Sha256Digest.oAsBoolean(arg1)) {
         arg2.cancel();
      }
   }

   @Inject(
      method = {"method_2919(Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void C(class_1657 arg1, class_1268 arg2, CallbackInfoReturnable<class_1269> arg3) {
      if (arg1 == class_310.method_1551().field_1724) {
         FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
         if (fakespawnercontroller.vAsBoolean(arg2 == class_1268.field_5808 ? arg1.method_31548().method_67532() : 40) || FakeSpawnerTransaction.aAsBoolean()) {
            arg3.setReturnValue(class_1269.field_5811);
         }
      }
   }

   @WrapMethod(
      method = {"method_2906(IIILnet/minecraft/class_1713;Lnet/minecraft/class_1657;)V"}
   )
   private void G(int arg1, int arg2, int arg3, class_1713 arg4, class_1657 arg5, Operation<Void> arg6) {
      if (arg1 >= 0 && arg5 == class_310.method_1551().field_1724) {
         if (FakeSpawnerController.ZAsMa().AAsBoolean(arg1, arg2, arg3, arg4)) {
            FakeSpawnerController.ZAsMa().ChunkRegionHelper(() -> arg6.call(new Object[]{arg1, arg2, arg3, arg4, arg5}));
         }
      } else {
         arg6.call(new Object[]{arg1, arg2, arg3, arg4, arg5});
      }
   }

   @Inject(
      method = {"method_2896(Lnet/minecraft/class_746;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_1269;"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void R(class_746 arg1, class_1268 arg2, class_3965 arg3, CallbackInfoReturnable<class_1269> arg4) {
      this.m = arg1.method_5998(arg2).method_7947();
   }

   @Inject(
      method = {"method_2910(Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void R(class_2338 arg1, class_2350 arg2, CallbackInfoReturnable<Boolean> arg3) {
      FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
      if (!fakespawnercontroller.KAsBoolean(arg1) && (!fakespawnercontroller.vAsBoolean(arg1) || !fakespawnercontroller.lAsBoolean(arg1))) {
         if (fakespawnercontroller.XAsBoolean() && fakespawnercontroller.sAsBoolean(arg1)) {
            arg3.setReturnValue(true);
         }
      } else {
         arg3.setReturnValue(true);
      }
   }

   @Inject(
      method = {"method_2902(Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void E(class_2338 arg1, class_2350 arg2, CallbackInfoReturnable<Boolean> arg3) {
      FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
      boolean flag = fakespawnercontroller.vAsBoolean(arg1);
      if (!fakespawnercontroller.KAsBoolean(arg1) && (!flag || !fakespawnercontroller.lAsBoolean(arg1))) {
         if (fakespawnercontroller.XAsBoolean() && fakespawnercontroller.KAsBoolean(arg1, arg2)) {
            if (flag && !fakespawnercontroller.vAsBoolean(arg1)) {
               class_310.method_1551().field_1769.method_18145(arg1.method_10263() >> 4, arg1.method_10264() >> 4, arg1.method_10260() >> 4);
            }

            arg3.setReturnValue(true);
         }
      } else {
         arg3.setReturnValue(true);
      }
   }

   @Inject(
      method = {"method_2896(Lnet/minecraft/class_746;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_1269;"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void o(class_746 arg1, class_1268 arg2, class_3965 arg3, CallbackInfoReturnable<class_1269> arg4) {
      FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
      if (fakespawnercontroller.XAsBoolean() && arg1 != null && arg3 != null) {
         if (FakeSpawnerTransaction.aAsBoolean() || fakespawnercontroller.vAsBoolean(arg2 == class_1268.field_5808 ? arg1.method_31548().method_67532() : 40)) {
            arg4.setReturnValue(class_1269.field_5811);
            return;
         }

         class_2338 class_2338 = arg3.method_17777().method_10062();
         int i = arg2 == class_1268.field_5808 ? arg1.method_31548().method_67532() : 40;
         if (fakespawnercontroller.vAsBoolean(class_2338)) {
            if (fakespawnercontroller.lAsBoolean(class_2338)) {
               arg4.setReturnValue(class_1269.field_5812);
               return;
            }

            if (!fakespawnercontroller.lAsBoolean(
               class_2338, arg1.method_5998(arg2), i, arg1.method_5715() || class_310.method_1551().field_1690.field_1832.method_1434()
            )) {
               class_310.method_1551().execute(() -> fakespawnercontroller.lAsVoid(class_2338));
            } else if (arg1.method_5715() || class_310.method_1551().field_1690.field_1832.method_1434()) {
               fakespawnercontroller.mAsVoid(class_2338.method_10093(arg3.method_17780()));
            }

            arg4.setReturnValue(class_1269.field_5812);
            return;
         }

         if (!fakespawnercontroller.DAsBoolean(arg1.method_5998(arg2)) && fakespawnercontroller.LAsNa(arg1.method_5998(arg2).method_7909()) != null) {
            class_1750 class_1750 = new class_1750(arg1, arg2, arg1.method_5998(arg2), arg3);
            if (class_1750.method_7716()) {
               fakespawnercontroller.eAsVoid(class_1750.method_8037().method_10062());
            }

            return;
         }

         if (fakespawnercontroller.DAsBoolean(arg1.method_5998(arg2))) {
            class_1750 class_1750 = new class_1750(arg1, arg2, arg1.method_5998(arg2), arg3);
            if (class_1750.method_7716()) {
               fakespawnercontroller.gAsVoid(
                  class_1750.method_8037().method_10062(),
                  arg1.method_5998(arg2),
                  i,
                  arg1.method_5715() || class_310.method_1551().field_1690.field_1832.method_1434()
               );
            }

            return;
         }
      }
   }

   @Inject(
      method = {"method_2896(Lnet/minecraft/class_746;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_1269;"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void B(class_746 arg1, class_1268 arg2, class_3965 arg3, CallbackInfoReturnable<class_1269> arg4) {
      FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
      if (((class_1269)arg4.getReturnValue()).method_23665()) {
         fakespawnercontroller.WAsVoid();
      }

      boolean flag = fakespawnercontroller.DAsBoolean(arg1.method_5998(arg2));
      if (flag
         && ((class_1269)arg4.getReturnValue()).method_23665()
         && this.m > 1
         && arg1.method_5998(arg2).method_7947() == this.m - 1
         && fakespawnercontroller.DAsBoolean(arg1.method_5998(arg2))) {
         fakespawnercontroller.WAsVoid(arg2);
      }
   }

   @Inject(
      method = {"method_2899(Lnet/minecraft/class_2338;)Z"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void G(class_2338 arg1, CallbackInfoReturnable<Boolean> arg2) {
      FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
      if (fakespawnercontroller.XAsBoolean() && (Boolean)arg2.getReturnValue()) {
         fakespawnercontroller.hAsVoid(arg1);
      }
   }

   @WrapOperation(
      method = {"method_2910(Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z", "method_2902(Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_638;method_8320(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;"
      )}
   )
   private class_2680 L(class_638 arg1, class_2338 arg2, Operation<class_2680> arg3) {
      return FakeSpawnerController.ZAsMa().ZAsBlockState(arg1, arg2, (class_2680)arg3.call(new Object[]{arg1, arg2}));
   }

   @WrapOperation(
      method = {"method_2899(Lnet/minecraft/class_2338;)Z"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1937;method_8320(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;"
      )}
   )
   private class_2680 R(class_1937 arg1, class_2338 arg2, Operation<class_2680> arg3) {
      return FakeSpawnerController.ZAsMa().ZAsBlockState(arg1, arg2, (class_2680)arg3.call(new Object[]{arg1, arg2}));
   }

   @Inject(
      method = {"method_2906(IIILnet/minecraft/class_1713;Lnet/minecraft/class_1657;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void j(int arg1, int arg2, int arg3, class_1713 arg4, class_1657 arg5, CallbackInfo arg6) {
      if (class_310.method_1551().field_1755 instanceof SpawnerLootScreen || class_310.method_1551().field_1755 instanceof AuctionConfirmScreen) {
         arg6.cancel();
      } else if (arg1 < 0 && arg5 != null) {
         arg5.field_7512.method_7593(arg2, arg3, arg4, arg5);
         arg6.cancel();
      }
   }
}
