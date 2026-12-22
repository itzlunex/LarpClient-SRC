package lol.lunexsolutions;

import lol.lunexsolutions.module.CustomSky;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.lwjgl.system.MemoryStack;

public abstract class SkyShaderEffect implements AutoCloseableRender {
   private final RenderPipeline t;
   private boolean Q;
   protected double i;
   protected double T;

   protected SkyShaderEffect(String arg1, String... arg2) {
      this.t = SkyPalette.QAsRenderPipeline(arg1, arg2);
   }

   public final RenderPipeline LAsRenderPipeline() {
      return this.t;
   }

   @Override
   public final void render(Component_BL arg1) throws IOException {
      if (!this.Q) {
         WorldLabelLayout.DAsVoid(this.t);
         this.load(arg1);
         this.Q = true;
         ClientLog.GenericVoidOps("Sky", "Shader compiled and resources ready: {}", this.t.getFragmentShader());
      }

      this.advance(arg1);
      MemoryStack memorystack = MemoryStack.stackPush();

      try {
         ByteBuffer bytebuffer = memorystack.calloc(160);
         this.write(arg1, bytebuffer);
         bytebuffer.position(0).limit(160);
         arg1.I.dAsVoid(arg1, this, bytebuffer);
      } catch (Throwable throwable1) {
         if (memorystack != null) {
            try {
               memorystack.close();
            } catch (Throwable throwable) {
               throwable1.addSuppressed(throwable);
            }
         }

         throw throwable1;
      }

      if (memorystack != null) {
         memorystack.close();
      }
   }

   protected void advance(Component_BL arg1) {
      this.i = this.i + arg1.a * arg1.U.FAsFloat();
      this.T = (this.T + arg1.a * Math.toRadians(arg1.U.DAsFloat())) % 6.283185307179586;
   }

   protected void load(Component_BL arg1) throws IOException {
   }

   public void bindTextures(RenderPass arg1) {
   }

   protected abstract void write(Component_BL arg1, ByteBuffer arg2);

   protected void AAsVoid(Component_BL arg1, ByteBuffer arg2) {
      this.NAsVoid(arg1, arg2, 1.0F, 1.0F);
   }

   protected void NAsVoid(Component_BL arg1, ByteBuffer arg2, float arg3, float arg4) {
      CustomSky customsky = arg1.U;
      fAsVoid(arg2, customsky.YAsNv().zenith());
      fAsVoid(arg2, customsky.YAsNv().horizon());
      Obf_5819aee9(arg2, (float)this.i, (float)this.T, customsky.tAsFloat(), customsky.RAsBoolean() ? 1.0F : 0.0F);
      Obf_5819aee9(arg2, customsky.KAsFloat() * arg3, customsky.eAsFloat() * arg4, 0.0F, customsky.AAsFloat());
      fAsVoid(arg2, customsky.aAsInt());
      fAsVoid(arg2, customsky.qAsInt());
   }

   protected static void Obf_5819aee9(ByteBuffer arg0, float arg1, float arg2, float arg3, float arg4) {
      arg0.putFloat(arg1).putFloat(arg2).putFloat(arg3).putFloat(arg4);
   }

   protected static void fAsVoid(ByteBuffer arg0, int arg1) {
      Obf_5819aee9(arg0, (arg1 >> 16 & 0xFF) / 255.0F, (arg1 >> 8 & 0xFF) / 255.0F, (arg1 & 0xFF) / 255.0F, 1.0F);
   }

   @Override
   public final void reload() {
      this.close();
   }

   @Override
   public void close() {
      this.Q = false;
   }
}
