package lol.lunexsolutions;

import lol.lunexsolutions.module.SkyShader;
import java.nio.ByteBuffer;
import net.minecraft.class_310;
import net.minecraft.class_4184;

public final class SkyShaderEfectDt extends SkyShaderEffect {
   private final SkyShader U;

   public SkyShaderEfectDt(String arg1, SkyShader arg2) {
      super("lunex/" + arg1);
      this.U = arg2;
   }

   @Override
   protected void advance(Component_BL arg1) {
      this.i = this.i + arg1.a * this.U.TAsFloat();
   }

   @Override
   protected void write(Component_BL arg1, ByteBuffer arg2) {
      class_4184 class_4184 = class_310.method_1551().field_1773.method_19418();
      Obf_5819aee9(arg2, (float)this.i, arg1.L.field_1482, arg1.L.field_1481, 0.0F);
      int i = this.U.ZAsInt();
      Obf_5819aee9(arg2, (i >> 16 & 0xFF) / 255.0F, (i >> 8 & 0xFF) / 255.0F, (i & 0xFF) / 255.0F, this.U.jAsFloat());
      Obf_5819aee9(arg2, 1.0F, this.U.NAsFloat(), this.U.FAsFloat(), this.U.BAsFloat());
      Obf_5819aee9(arg2, (float)Math.toRadians(class_4184.method_19330()), (float)Math.toRadians(class_4184.method_19329()), XVoidOps.pAsFloat(), 0.0F);
   }
}
