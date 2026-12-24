package com.larpclient;

import com.larpclient.module.SkyShader;
import java.nio.ByteBuffer;
import net.minecraft.class_310;
import net.minecraft.class_4184;

public final class HotbarHelper extends SkyShaderEffect {
   private final SkyShader U;

   public HotbarHelper(String arg1, SkyShader arg2) {
      super("larp/" + arg1);
      this.U = arg2;
   }

   @Override
   protected void advance(EntityBoxRenderer arg1) {
      this.i = this.i + arg1.a * this.U.TAsFloat();
   }

   @Override
   protected void write(EntityBoxRenderer arg1, ByteBuffer arg2) {
      class_4184 class_4184 = class_310.method_1551().field_1773.method_19418();
      YAsVoid(arg2, (float)this.i, arg1.L.field_1482, arg1.L.field_1481, 0.0F);
      int i = this.U.ZAsInt();
      YAsVoid(arg2, (i >> 16 & 0xFF) / 255.0F, (i >> 8 & 0xFF) / 255.0F, (i & 0xFF) / 255.0F, this.U.jAsFloat());
      YAsVoid(arg2, 1.0F, this.U.NAsFloat(), this.U.FAsFloat(), this.U.BAsFloat());
      YAsVoid(arg2, (float)Math.toRadians(class_4184.method_19330()), (float)Math.toRadians(class_4184.method_19329()), RenderContext.pAsFloat(), 0.0F);
   }
}
