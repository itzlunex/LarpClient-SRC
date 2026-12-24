package lol.lunexsolutions;

import java.nio.ByteBuffer;

public final class dm extends SkyShaderEffect {
   public dm() {
      super("israel_flag");
   }

   @Override
   protected void write(bl arg1, ByteBuffer arg2) {
      YAsVoid(arg2, (float)this.T, arg1.U.tAsFloat(), arg1.U.RAsBoolean() ? 1.0F : 0.0F, 0.0F);
   }
}
