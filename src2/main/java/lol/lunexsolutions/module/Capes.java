package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.CapeCatalog;
import lol.lunexsolutions.CapeTextureCache;
import lol.lunexsolutions.ClientLog;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_10799;
import net.minecraft.class_332;
import net.minecraft.class_8685;
import net.minecraft.class_12079.class_12081;

public final class Capes extends Module {
   private static Capes Q;
   private final ModeSetting g = this.addSetting(
      new ModeSetting("Cape", "Official cape to wear. Only your client shows it", "MineCon 2011", CapeCatalog.AAsStringArray()) {
         @Override
         public boolean isSearchable() {
            return true;
         }

         @Override
         public String getModeLabel(String arg1) {
            return CapeCatalog.FAsString(arg1);
         }

         @Override
         public int drawModeIcon(class_332 arg1, String arg2, int arg3, int arg4) {
            CapeCatalog.Type_r capecatalog$type_r = CapeCatalog.TAsA__Type_r(arg2);
            if (capecatalog$type_r == null) {
               return 0;
            } else {
               class_12081 class_12081 = CapeTextureCache.KAsAssetInfo_TextureAsset(capecatalog$type_r);
               if (class_12081 != null) {
                  arg1.method_25302(class_10799.field_56883, class_12081.comp_3627(), arg3 + 4, arg4, 1.0F, 1.0F, 10, 16, 10, 16, 64, 32);
               } else {
                  arg1.method_25294(arg3 + 4, arg4, arg3 + 14, arg4 + 16, 822083583);
               }

               return 18;
            }
         }
      }
   );
   private volatile class_12081 R;
   private long i;
   private long f;
   private volatile String s = "Choose a cape";

   public Capes() {
      super("Capes", "Wear any official cape, like a MineCon cape. Only you see it", Category.VISUALS, -1);
      Q = this;
      this.g.onChanged(arg1 -> {
         if (this.isRuntimeActive()) {
            this.bAsVoid();
         }
      });
   }

   public static Capes gAsCapes() {
      return Q;
   }

   @Override
   public String getStatus() {
      return this.s;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(328) != 737792276) {
         throw new AuthorizationChangedException();
      } else {
         this.bAsVoid();
      }
   }

   @Override
   public void onTick() {
      long i;
      long j;
      if (RecoveredRuntimeOperations.m2(329) == 787735526
         && RecoveredRuntimeOperations.m4((i = this.f - 0L) == 0L ? 0 : (i < 0L ? -1 : 1), 0, 1357293425) == 0
         && RecoveredRuntimeOperations.m4((j = System.nanoTime() - this.f) == 0L ? 0 : (j < 0L ? -1 : 1), 0, 1126117693) == 0) {
         this.bAsVoid();
      }
   }

   @Override
   public void onDisable() {
      this.i++;
      this.R = null;
      this.f = 0L;
      this.s = "Original cape restored";
      ClientLog.GAsVoid("Capes", "Disabled; original cape restored");
   }

   private void bAsVoid() {
      this.f = 0L;
      long i = ++this.i;
      CapeCatalog.Type_r capecatalog$type_r = CapeCatalog.TAsA__Type_r(this.g.getValue());
      if (capecatalog$type_r == null) {
         this.R = null;
         this.s = "Choose a cape";
      } else {
         CompletableFuture completablefuture = CapeTextureCache.xAsCompletableFuture(capecatalog$type_r);
         if (completablefuture.isDone() && !completablefuture.isCompletedExceptionally()) {
            this.R = (class_12081)completablefuture.join();
            this.s = capecatalog$type_r.label();
         } else {
            this.s = "Loading " + capecatalog$type_r.label() + "...";
            completablefuture.whenCompleteAsync((var4x, arg5) -> {
               if (i == this.i && this.isRuntimeActive()) {
                  if (arg5 != null) {
                     this.s = "Could not load " + capecatalog$type_r.label() + ". Retrying in 30 seconds";
                     this.f = System.nanoTime() + 30000000000L;
                  } else {
                     this.R = (class_12081)var4x;
                     this.s = capecatalog$type_r.label();
                     ClientLog.GAsVoid("Capes", "Wearing {}", capecatalog$type_r.label());
                  }
               }
            }, getMc());
         }
      }
   }

   public class_8685 VAsSkinTextures(class_8685 arg1) {
      if (!this.isEnabled() || RecoveredRuntimeOperations.m2(330) != 410956704) {
         return arg1;
      } else if (arg1 != null && this.isOperational()) {
         CapeCatalog.Type_r capecatalog$type_r = CapeCatalog.TAsA__Type_r(this.g.getValue());
         class_12081 class_12081 = capecatalog$type_r == null ? null : CapeTextureCache.KAsAssetInfo_TextureAsset(capecatalog$type_r);
         return class_12081 == null ? arg1 : new class_8685(arg1.comp_1626(), class_12081, null, arg1.comp_1629(), arg1.comp_1630());
      } else {
         return arg1;
      }
   }

   public class_8685 LAsSkinTextures(UUID arg1, class_8685 arg2) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(331) == 980797912) {
         class_12081 class_12081 = this.R;
         return class_12081 != null && arg2 != null && this.isRuntimeActive() && mc.field_1724 != null && arg1.equals(mc.field_1724.method_5667())
            ? new class_8685(arg2.comp_1626(), class_12081, null, arg2.comp_1629(), arg2.comp_1630())
            : arg2;
      } else {
         return arg2;
      }
   }
}
