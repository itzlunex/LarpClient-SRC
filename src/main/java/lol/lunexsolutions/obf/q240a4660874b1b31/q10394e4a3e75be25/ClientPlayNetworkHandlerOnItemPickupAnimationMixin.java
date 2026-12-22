package lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25;

import lol.lunexsolutions.DonutAuctionApi;
import lol.lunexsolutions.FakeSpawnerController;
import lol.lunexsolutions.FakeSpawnerTransaction;
import lol.lunexsolutions.RealStackExemptions;
import lol.lunexsolutions.Sha256Digest;
import lol.lunexsolutions.ShopPurchaseController;
import lol.lunexsolutions.PetLightSampler;
import lol.lunexsolutions.ItemEntityPickup;
import lol.lunexsolutions.W0;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_1542;
import net.minecraft.class_1799;
import net.minecraft.class_2765;
import net.minecraft.class_2767;
import net.minecraft.class_2775;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import net.minecraft.class_3944;
import net.minecraft.class_5894;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_7439;
import net.minecraft.class_746;
import net.minecraft.class_7827;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class ClientPlayNetworkHandlerOnItemPickupAnimationMixin {
   @Unique
   private final Map<Integer, class_1799> Y = new HashMap<>();

   @WrapOperation(
      method = {"method_11150(Lnet/minecraft/class_2775;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_638;method_8486(DDDLnet/minecraft/class_3414;Lnet/minecraft/class_3419;FFZ)V"
      )}
   )
   private void t(
      class_638 arg1,
      double arg2,
      double arg4,
      double arg6,
      class_3414 arg8,
      class_3419 arg9,
      float arg10,
      float arg11,
      boolean arg12,
      Operation<Void> arg13,
      class_2775 arg14
   ) {
      class_746 class_746 = class_310.method_1551().field_1724;
      boolean flag = class_746 != null
         && arg14.method_11912() == class_746.method_5628()
         && arg1.method_8469(arg14.method_11915()) instanceof class_1542 class_1542
         && FakeSpawnerController.ZAsMa().FAsBoolean(class_1542);
      if (!flag) {
         arg13.call(new Object[]{arg1, arg2, arg4, arg6, arg8, arg9, arg10, arg11, arg12});
      }
   }

   @Inject(
      method = {"method_11150(Lnet/minecraft/class_2775;)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void M(class_2775 arg1, CallbackInfo arg2) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310.method_18854()
         && class_310.field_1724 != null
         && class_310.field_1687 != null
         && arg1.method_11912() == class_310.field_1724.method_5628()
         && class_310.field_1687.method_8469(arg1.method_11915()) instanceof class_1542 class_1542) {
         ItemEntityPickup.tAsVoid(class_1542);
         if (Sha256Digest.RAsBoolean(class_1542.method_6983())) {
            RealStackExemptions.TextStyleHelper(class_1542.method_6983(), arg1.method_11913());
         }
      }
   }

   @Inject(
      method = {"method_11153(Lnet/minecraft/class_2649;)V", "method_11109(Lnet/minecraft/class_2653;)V", "method_61188(Lnet/minecraft/class_9835;)V", "method_61187(Lnet/minecraft/class_9834;)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void C(CallbackInfo arg1) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310.method_18854()) {
         this.Y.clear();
         if (class_310.field_1724 != null) {
            for (int i = 0; i < class_310.field_1724.method_31548().method_5439(); i++) {
               class_1799 class_1799 = class_310.field_1724.method_31548().method_5438(i);
               if (W0.dAsBoolean(class_1799)) {
                  this.Y.put(i, class_1799.method_7972());
               }
            }

            class_1799 class_1799 = class_310.field_1724.field_7512.method_34255();
            if (W0.dAsBoolean(class_1799)) {
               this.Y.put(-1, class_1799.method_7972());
            }
         }
      }
   }

   @Unique
   private void w() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310.method_18854() && class_310.field_1724 != null) {
         for (Entry<Integer, class_1799> entry : this.Y.entrySet()) {
            class_1799 class_1799 = entry.getKey() == -1
               ? class_310.field_1724.field_7512.method_34255()
               : class_310.field_1724.method_31548().method_5438(entry.getKey());
            if (class_1799.method_31577(class_1799, entry.getValue()) && class_1799.method_7947() <= entry.getValue().method_7947()) {
               W0.HAsVoid(class_1799, true);
            }
         }

         this.Y.clear();
      }
   }

   @Inject(
      method = {"method_11153(Lnet/minecraft/class_2649;)V", "method_11109(Lnet/minecraft/class_2653;)V", "method_61188(Lnet/minecraft/class_9835;)V", "method_61187(Lnet/minecraft/class_9834;)V"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void c(CallbackInfo arg1) {
      this.w();
      FakeSpawnerController.ZAsMa().gAsVoid();
      FakeSpawnerTransaction.cAsVoid();
      FakeSpawnerController.ZAsMa().PAsVoid();
      ShopPurchaseController.Obf_5819aee9();
      RealStackExemptions.yAsVoid();
   }

   @Inject(
      method = {"method_43596(Lnet/minecraft/class_7439;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void z(class_7439 arg1, CallbackInfo arg2) {
      if (FakeSpawnerController.ZAsMa().XAsBoolean()) {
         DonutAuctionApi.ZAsA6().IAsVoid(arg1.comp_763());
      }

      if (ShopPurchaseController.pAsBoolean(arg1.comp_763(), arg1.comp_906()) || o.KAsBoolean(arg1.comp_763(), arg1.comp_906())) {
         arg2.cancel();
      }
   }

   @Inject(
      method = {"method_45724(Lnet/minecraft/class_7827;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void Q(class_7827 arg1, CallbackInfo arg2) {
      if (FakeSpawnerController.ZAsMa().XAsBoolean()) {
         DonutAuctionApi.ZAsA6().IAsVoid(arg1.comp_1097());
      }

      if (ShopPurchaseController.pAsBoolean(arg1.comp_1097(), false) || o.KAsBoolean(arg1.comp_1097(), false)) {
         arg2.cancel();
      }
   }

   @Inject(
      method = {"method_34076(Lnet/minecraft/class_5894;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void O(class_5894 arg1, CallbackInfo arg2) {
      if (ShopPurchaseController.pAsBoolean(arg1.comp_2279(), true) || o.KAsBoolean(arg1.comp_2279(), true)) {
         arg2.cancel();
      }
   }

   @Inject(
      method = {"method_17587(Lnet/minecraft/class_3944;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void Z(class_3944 arg1, CallbackInfo arg2) {
      if (ShopPurchaseController.TAsBoolean(arg1)) {
         arg2.cancel();
      }
   }

   @Inject(
      method = {"method_11146(Lnet/minecraft/class_2767;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void J(class_2767 arg1, CallbackInfo arg2) {
      class_746 class_746 = class_310.method_1551().field_1724;
      if (ShopPurchaseController.DAsBoolean()
         && class_746 != null
         && class_746.method_5649(arg1.method_11890(), arg1.method_11889(), arg1.method_11893()) <= 16.0) {
         arg2.cancel();
      }
   }

   @Inject(
      method = {"method_11125(Lnet/minecraft/class_2765;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void g(class_2765 arg1, CallbackInfo arg2) {
      class_746 class_746 = class_310.method_1551().field_1724;
      if (ShopPurchaseController.DAsBoolean() && class_746 != null && arg1.method_11883() == class_746.method_5628()) {
         arg2.cancel();
      }
   }
}
