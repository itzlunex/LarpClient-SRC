package lol.lunexsolutions;

import com.mojang.authlib.GameProfile;
import java.util.function.Supplier;
import net.minecraft.class_1068;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_7532;
import net.minecraft.class_8685;

public final class AccountSkinPreview {
   private static final long c = 10000000000L;
   private Supplier<class_8685> h;
   private GameProfile T;
   private int U = -1;
   private class_8685 G;
   private long l = -1L;

   public class_8685 FAsSkinTextures() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      int i = BloomQuality.J;
      GameProfile gameprofile = class_310.method_53462();
      if (this.h == null || !gameprofile.equals(this.T) || this.U != i) {
         if (this.T != null && !this.T.id().equals(gameprofile.id())) {
            this.G = class_1068.method_52854(gameprofile);
            this.l = System.nanoTime();
            ClientLog.GenericVoidOps("Accounts", "Game account changed; menu skin lookup restarted, native fallback shown until the texture loads");
         }

         this.T = gameprofile;
         this.U = i;
         this.h = class_310.method_1582().method_73544(this.T, false);
      }

      class_8685 class_8685 = this.h.get();
      if (this.l >= 0L) {
         this.pAsVoid(class_8685);
      }

      return class_8685;
   }

   private void pAsVoid(class_8685 arg1) {
      long i = System.nanoTime() - this.l;
      if (!arg1.equals(this.G)) {
         ClientLog.GenericVoidOps("Accounts", "Switched account skin ready after {} Ms", i / 1000000L);
         this.l = -1L;
      } else if (i > 10000000000L) {
         ClientLog.oAsVoid(
            "Accounts", "Switched account still shows the default skin after {} s; it has no custom skin or the skin service is unavailable", i / 1000000000L
         );
         this.l = -1L;
      }
   }

   public void fAsVoid(class_332 arg1, int arg2, int arg3, int arg4) {
      class_7532.method_44443(arg1, this.FAsSkinTextures(), arg2, arg3, arg4, AutoCloseableQg.iAsInt(-1));
   }
}
