package lol.lunexsolutions;

import lol.lunexsolutions.module.CustomSky;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.io.IOException;
import java.nio.ByteBuffer;
import net.minecraft.class_1049;
import net.minecraft.class_2960;
import net.minecraft.class_310;

public final class NebulaSkyRenderer extends SkyShaderEffect {
   private static final class_2960 I = class_2960.method_60655("lunexsolutions", "textures/sky/nebula/nebula_clouds.png");
   private class_1049 b;

   public NebulaSkyRenderer() {
      super("nebula", "NebulaClouds");
   }

   @Override
   protected void load(Component_BL arg1) throws IOException {
      this.b = new class_1049(I);
      this.b.method_65857(this.b.method_65809(class_310.method_1551().method_1478()));
   }

   @Override
   protected void advance(Component_BL arg1) {
      this.i = this.i + arg1.a * arg1.U.vAsFloat();
      this.T = (this.T + arg1.a * Math.toRadians(arg1.U.YAsFloat())) % 6.283185307179586;
   }

   @Override
   protected void write(Component_BL arg1, ByteBuffer arg2) {
      CustomSky customsky = arg1.U;
      ThemePreset themepreset = customsky.YAsNv();
      fAsVoid(arg2, themepreset.zenith());
      fAsVoid(arg2, themepreset.horizon());
      Obf_5819aee9(arg2, customsky.fAsFloat(), 0.0F, customsky.KAsFloat(), 0.0F);
      Obf_5819aee9(arg2, customsky.VAsFloat(), customsky.ZAsFloat(), customsky.kAsFloat(), customsky.eAsFloat());
      Obf_5819aee9(arg2, (float)this.i, (float)this.T, 0.0F, 0.0F);
      Obf_5819aee9(arg2, customsky.XAsBoolean() ? 1.0F : 0.0F, customsky.yAsFloat(), customsky.xAsFloat(), 0.0F);
      fAsVoid(arg2, customsky.OAsInt());
   }

   @Override
   public void bindTextures(RenderPass arg1) {
      arg1.bindTexture("NebulaClouds", this.b.method_71659(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
   }

   @Override
   public void close() {
      super.close();
      if (this.b != null) {
         this.b.close();
         this.b = null;
      }
   }
}
