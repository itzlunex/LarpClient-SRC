package lol.lunexsolutions;

import java.nio.ByteBuffer;

public final class SkyShaderEfectDm extends SkyShaderEffect {
   public SkyShaderEfectDm() {
      super("israel_flag");
   }

   @Override
   protected void write(Component_BL arg1, ByteBuffer arg2) {
      Obf_5819aee9(arg2, (float)this.T, arg1.U.tAsFloat(), arg1.U.RAsBoolean() ? 1.0F : 0.0F, 0.0F);
   }
}
