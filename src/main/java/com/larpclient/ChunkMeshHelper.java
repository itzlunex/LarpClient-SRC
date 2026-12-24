package com.larpclient;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.TextureFormat;
import java.nio.ByteBuffer;
import net.minecraft.class_10868;
import net.minecraft.class_6367;
import org.lwjgl.opengl.GL11;

public final class ChunkMeshHelper extends class_6367 {
   public ChunkMeshHelper(String arg1, int arg2, int arg3, boolean arg4) {
      super(arg1, arg2, arg3, arg4);
   }

   public void method_1231(int arg1, int arg2) {
      super.method_1231(arg1, arg2);
      this.method_71639().close();
      this.method_30277().close();
      this.field_60567 = null;
      this.field_1475 = null;
      int i = GL11.glGenTextures();
      int j = GL11.glGetInteger(32873);

      try {
         GL11.glBindTexture(3553, i);
         GL11.glTexParameteri(3553, 33084, 0);
         GL11.glTexParameteri(3553, 33085, 0);
         GL11.glTexImage2D(3553, 0, 34842, arg1, arg2, 0, 6408, 5126, (ByteBuffer)null);
         if (GL11.glGetTexLevelParameteri(3553, 0, 4099) != 34842) {
            throw new IllegalStateException("RGBA16F mask allocation did not retain floating storage");
         }

         this.field_1475 = new ChunkMeshHelper.Type_e(this.field_56738, arg1, arg2, i);
         this.field_60567 = RenderSystem.getDevice().createTextureView(this.field_1475);
      } catch (RuntimeException runtimeexception) {
         if (this.field_1475 == null) {
            GL11.glDeleteTextures(i);
         }

         this.method_1238();
         throw runtimeexception;
      } finally {
         GL11.glBindTexture(3553, j);
      }
   }

   private static final class Type_e extends class_10868 {
      Type_e(String arg1, int arg2, int arg3, int arg4) {
         super(14, arg1, TextureFormat.RGBA8, arg2, arg3, 1, 1, arg4);
      }
   }
}
