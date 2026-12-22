package lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25;

import lol.lunexsolutions.ChatMessages;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.FakeSpawnerController;
import lol.lunexsolutions.VisualInventory;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_481;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({class_481.class})
public abstract class CreativeInventoryScreenMixin {
   @Shadow
   private class_1735 field_2889;

   @WrapMethod(
      method = {"method_2383(Lnet/minecraft/class_1735;IILnet/minecraft/class_1713;)V"}
   )
   private void M(class_1735 arg1, int arg2, int arg3, class_1713 arg4, Operation<Void> arg5) {
      FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
      if (!VisualInventory.jAsBoolean()) {
         arg5.call(new Object[]{arg1, arg2, arg3, arg4});
      } else if (!VisualInventory.DAsBoolean()) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         class_1735 class_1735 = VisualInventory.UAsSlot(arg1);
         if (class_1735 != null && !(class_1735 instanceof VisualInventory.Type_m) && class_1735.field_7871 == class_310.field_1724.method_31548()) {
            for (class_1735 class_1735x : class_310.field_1724.field_7498.field_7761) {
               if (class_1735x.field_7871 == class_1735.field_7871 && class_1735x.method_34266() == class_1735.method_34266()) {
                  class_1735 = class_1735x;
                  break;
               }
            }
         }

         boolean flag = false;
         int i = arg4 == class_1713.field_7791 && class_1735 instanceof VisualInventory.Type_m && arg3 >= 0 && arg3 < 9 ? VisualInventory.rAsInt(arg3) : arg3;
         if (arg1 == this.field_2889 && arg4 == class_1713.field_7794) {
            for (class_1735 class_1735xx : class_310.field_1724.field_7498.field_7761) {
               if (!fakespawnercontroller.eAsBoolean(class_310.field_1724.field_7498, class_1735xx.field_7874, arg3, arg4)) {
                  flag = true;
                  break;
               }
            }
         }

         if (arg4 != class_1713.field_7790 || !fakespawnercontroller.jAsBoolean(class_310.field_1724.field_7498, class_1735, arg3)) {
            if (!flag
               && !VisualInventory.YAsBoolean(class_1735)
               && (
                  class_1735 == null
                     || class_1735.field_7871 != class_310.field_1724.method_31548()
                     || fakespawnercontroller.eAsBoolean(class_310.field_1724.field_7498, class_1735.field_7874, i, arg4)
               )
               && (arg4 != class_1713.field_7793 || !fakespawnercontroller.hAsBoolean(class_310.field_1724.field_7498.method_34255()))) {
               if (arg4 == class_1713.field_7791 && arg3 >= 0 && arg3 < 9 && class_1735 instanceof VisualInventory.Type_m) {
                  VisualInventory.PlayerActionHandler(class_310.field_1724.field_7498, class_1735, arg3);
               } else {
                  VisualInventory.ZAsVoid(class_1735);
                  fakespawnercontroller.ChunkRegionHelper(() -> arg5.call(new Object[]{arg1, arg2, arg3, arg4}));
               }
            } else {
               ClientLog.XVoidOps(
                  "FakeSpawner",
                  "Creative input blocked type={} nativeSlot={} physical={} clearReserved={}",
                  arg4,
                  class_1735 == null ? -1 : class_1735.field_7874,
                  class_1735 == null ? -1 : class_1735.method_34266(),
                  flag
               );
               ChatMessages.RAsVoid(class_2561.method_43470("This slot is reserved or awaiting real items. Move an available stack instead."), true);
            }
         }
      }
   }
}
