package lol.lunexsolutions;

import lol.lunexsolutions.module.Halloween;
import java.nio.ByteBuffer;
import net.minecraft.class_310;
import net.minecraft.class_4184;

public final class dy extends SkyShaderEffect {
   private static int o = -15260879;

   public dy() {
      super("larp/after_dark");
   }

   public static void EAsVoid(int arg0) {
      o = arg0;
   }

   @Override
   protected void advance(bl arg1) {
      this.i = this.i + arg1.a;
   }

   @Override
   protected void write(bl arg1, ByteBuffer arg2) {
      class_4184 class_4184 = class_310.method_1551().field_1773.method_19418();
      CinematicQuality cinematicquality = Halloween.HAsHalloween().fAsM7();
      YAsVoid(arg2, (float)this.i, arg1.L.field_1482, arg1.L.field_1481, 0.0F);
      fAsVoid(arg2, o);
      YAsVoid(arg2, (float)cinematicquality.n, (float)cinematicquality.s, cinematicquality.EAsInt() > 12 ? 4.0F : 3.0F, 0.0F);
      YAsVoid(arg2, (float)Math.toRadians(class_4184.method_19330()), (float)Math.toRadians(class_4184.method_19329()), w3.pAsFloat(), 0.0F);
   }
}
