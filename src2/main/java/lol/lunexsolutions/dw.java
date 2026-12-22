package lol.lunexsolutions;

import java.nio.ByteBuffer;

public final class dw extends SkyShaderEffect {
   public dw() {
      super("caustics");
   }

   @Override
   protected void write(bl arg1, ByteBuffer arg2) {
      this.AAsVoid(arg1, arg2);
      YAsVoid(arg2, arg1.U.EAsFloat(), arg1.U.zAsFloat(), arg1.U.SAsFloat(), 0.0F);
   }
}
