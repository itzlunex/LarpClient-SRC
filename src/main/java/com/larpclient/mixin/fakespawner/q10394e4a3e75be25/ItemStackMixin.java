package com.larpclient.mixin.fakespawner;

import com.larpclient.AuctionMenuText;
import com.larpclient.FakeSpawnerController;
import com.larpclient.Sha256Digest;
import com.larpclient.SpawnerEntityCatalog;
import com.larpclient.JointAnimationHelper;
import com.larpclient.FakeSpawnerItemAccess;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1836;
import net.minecraft.class_2561;
import net.minecraft.class_9334;
import net.minecraft.class_1792.class_9635;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1799.class})
public abstract class ItemStackMixin implements Sha256Digest.Type_c, FakeSpawnerItemAccess.Type_l {
   @Unique
   private boolean R;
   @Unique
   private boolean y;
   @Unique
   private boolean E;

   @Override
   public boolean fakeSpawner$isPreview() {
      return this.E;
   }

   @Override
   public void fakeSpawner$setPreview(boolean arg1) {
      this.E = arg1;
   }

   @Override
   public boolean fakeElytra$isRealPurchase() {
      return this.R;
   }

   @Override
   public void fakeElytra$setRealPurchase(boolean arg1) {
      this.R = arg1;
   }

   @Override
   public boolean fakeSpawner$isWithdrawnBone() {
      return this.y;
   }

   @Override
   public void fakeSpawner$setWithdrawnBone(boolean arg1) {
      this.y = arg1;
   }

   @Inject(
      method = {"method_7972()Lnet/minecraft/class_1799;", "method_46651(I)Lnet/minecraft/class_1799;", "method_7971(I)Lnet/minecraft/class_1799;"},
      at = {@At("RETURN")}
   )
   private void D(CallbackInfoReturnable<class_1799> arg1) {
      Sha256Digest.RAsVoid((class_1799)arg1.getReturnValue(), this.R);
      FakeSpawnerItemAccess.HAsVoid((class_1799)arg1.getReturnValue(), this.y);
      if (this.E) {
         Sha256Digest.fAsItemStack((class_1799)arg1.getReturnValue());
      }
   }

   @Inject(
      method = {"method_7964()Lnet/minecraft/class_2561;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void J(CallbackInfoReturnable<class_2561> arg1) {
      FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
      class_1799 class_1799 = (class_1799)(Object)this;
      if (fakespawnercontroller.DAsBoolean(class_1799)) {
         arg1.setReturnValue(fakespawnercontroller.RAsText(class_1799));
      }
   }

   @Inject(
      method = {"method_7958()Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void C(CallbackInfoReturnable<Boolean> arg1) {
      FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
      if (fakespawnercontroller.DAsBoolean((class_1799)(Object)this)) {
         arg1.setReturnValue(fakespawnercontroller.qAsBoolean());
      }
   }

   @Inject(
      method = {"method_7950(Lnet/minecraft/class_1792$class_9635;Lnet/minecraft/class_1657;Lnet/minecraft/class_1836;)Ljava/util/List;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void a(class_9635 arg1, class_1657 arg2, class_1836 arg3, CallbackInfoReturnable<List<class_2561>> arg4) {
      class_1799 class_1799 = (class_1799)(Object)this;
      FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
      if (fakespawnercontroller.DAsBoolean(class_1799)) {
         ArrayList arraylist = new ArrayList();
         arraylist.add(fakespawnercontroller.RAsText(class_1799));
         arraylist.addAll(fakespawnercontroller.SAsList(class_1799, !JointAnimationHelper.NAsBoolean(), arg3 != null && arg3.method_8035()));
         arg4.setReturnValue(arraylist);
      } else if (fakespawnercontroller.lAsBoolean(class_1799)) {
         arg4.setReturnValue(fakespawnercontroller.BAsList(class_1799, false));
      }
   }

   @Inject(
      method = {"method_7950(Lnet/minecraft/class_1792$class_9635;Lnet/minecraft/class_1657;Lnet/minecraft/class_1836;)Ljava/util/List;"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void u(class_9635 arg1, class_1657 arg2, class_1836 arg3, CallbackInfoReturnable<List<class_2561>> arg4) {
      class_1799 class_1799 = (class_1799)(Object)this;
      FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
      if (fakespawnercontroller.XAsBoolean() && !AuctionMenuText.nAsBoolean(class_1799) && !JointAnimationHelper.NAsBoolean()) {
         long i = AuctionMenuText.WAsBoolean(class_1799)
            ? AuctionMenuText.yAsLong()
            : (
               !SpawnerEntityCatalog.oAsBoolean(class_1799.method_7909()) && !class_1799.method_57826(class_9334.field_49622)
                  ? 0L
                  : fakespawnercontroller.QAsLong(class_1799)
            );
         if (i > 0L) {
            ArrayList arraylist = new ArrayList((Collection)arg4.getReturnValue());
            arraylist.removeIf(arg0 -> {
               String s = ((class_2561)arg0).getString().trim().toLowerCase(Locale.ROOT);
               return s.startsWith("worth:") || s.startsWith("~$") || s.contains("$");
            });
            arraylist.add(Math.min(1, arraylist.size()), fakespawnercontroller.OAsText(i));
            arg4.setReturnValue(arraylist);
         }
      }
   }
}
