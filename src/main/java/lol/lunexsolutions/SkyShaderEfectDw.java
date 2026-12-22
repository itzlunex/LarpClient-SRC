package lol.lunexsolutions;

import java.nio.ByteBuffer;

public final class SkyShaderEfectDw extends SkyShaderEffect {
   public SkyShaderEfectDw() {
      super("caustics");
   }

   @Override
   protected void write(Component_BL arg1, ByteBuffer arg2) {
      this.AAsVoid(arg1, arg2);
      Obf_5819aee9(arg2, arg1.U.EAsFloat(), arg1.U.zAsFloat(), arg1.U.SAsFloat(), 0.0F);
   }
}
