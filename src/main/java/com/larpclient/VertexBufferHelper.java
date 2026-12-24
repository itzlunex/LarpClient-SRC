package com.larpclient;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.class_5595;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.function.Supplier;
import net.minecraft.class_287;
import net.minecraft.class_4588;
import net.minecraft.class_8251;
import net.minecraft.class_9799;
import net.minecraft.class_9801;

public final class VertexBufferHelper implements AutoCloseable {
   private final Supplier<String> f;
   private final int n;
   private final ArrayList<VertexBufferHelper.Type_v> m = new ArrayList<>();
   private int v;

   public VertexBufferHelper(Supplier<String> arg1, int arg2) {
      this.f = arg1;
      this.n = arg2;
   }

   public VertexBufferHelper.Type_v LAsBk_Type_v(VertexFormat arg1, class_5596 arg2, class_8251 arg3) {
      if (this.v == this.m.size()) {
         this.m.add(new VertexBufferHelper.Type_v(Math.min(this.n, 65536)));
      }

      VertexBufferHelper.Type_v bk$type_v = this.m.get(this.v++);
      bk$type_v.j = new class_287(bk$type_v.e, arg2, arg1);
      bk$type_v.F = arg3;
      bk$type_v.O = null;
      return bk$type_v;
   }

   public class_4588 dAsVertexConsumer(VertexBufferHelper.Type_v arg1) {
      return arg1.j;
   }

   public void OAsVoid() {
      GpuDevice gpudevice = RenderSystem.getDevice();
      CommandEncoder commandencoder = gpudevice.createCommandEncoder();

      for (int i = 0; i < this.v; i++) {
         VertexBufferHelper.Type_v bk$type_v = this.m.get(i);
         class_9801 class_9801 = bk$type_v.j.method_60794();
         bk$type_v.j = null;
         if (class_9801 != null) {
            class_9801 class_9801x = class_9801;

            try {
               if (bk$type_v.F != null && class_9801.method_60822().comp_752() == class_5596.field_27382) {
                  class_9801.method_60819(bk$type_v.e, bk$type_v.F);
               }

               ByteBuffer bytebuffer = class_9801.method_60818();
               if (bk$type_v.E == null || bk$type_v.E.size() < bytebuffer.remaining()) {
                  if (bk$type_v.E != null) {
                     bk$type_v.E.close();
                  }

                  bk$type_v.E = gpudevice.createBuffer(this.f, 40, bytebuffer.remaining());
               }

               commandencoder.writeToBuffer(bk$type_v.E.slice(0L, bytebuffer.remaining()), bytebuffer);
               ByteBuffer bytebuffer1 = class_9801.method_60821();
               GpuBuffer gpubuffer;
               class_5595 class_5595;
               if (bytebuffer1 == null) {
                  class_5590 class_5590 = RenderSystem.getSequentialBuffer(class_9801.method_60822().comp_752());
                  gpubuffer = class_5590.method_68274(class_9801.method_60822().comp_751());
                  class_5595 = class_5590.method_31924();
               } else {
                  if (bk$type_v.Q == null || bk$type_v.Q.size() < bytebuffer1.remaining()) {
                     if (bk$type_v.Q != null) {
                        bk$type_v.Q.close();
                     }

                     bk$type_v.Q = gpudevice.createBuffer(this.f, 72, bytebuffer1.remaining());
                  }

                  commandencoder.writeToBuffer(bk$type_v.Q.slice(0L, bytebuffer1.remaining()), bytebuffer1);
                  gpubuffer = bk$type_v.Q;
                  class_5595 = class_9801.method_60822().comp_753();
               }

               bk$type_v.O = new VertexBufferHelper.Type_c(bk$type_v.E, gpubuffer, class_5595, class_9801.method_60822().comp_751(), 0, 0);
            } catch (Throwable throwable1) {
               if (class_9801 != null) {
                  try {
                     class_9801x.close();
                  } catch (Throwable throwable) {
                     throwable1.addSuppressed(throwable);
                  }
               }

               throw throwable1;
            }

            if (class_9801 != null) {
               class_9801.close();
            }
         }
      }
   }

   public VertexBufferHelper.Type_c UAsBk_Type_c(VertexBufferHelper.Type_v arg1) {
      return arg1.O;
   }

   public void bAsVoid() {
      for (int i = 0; i < this.v; i++) {
         VertexBufferHelper.Type_v bk$type_v = this.m.get(i);
         bk$type_v.e.method_60809();
         bk$type_v.j = null;
         bk$type_v.O = null;
      }

      this.v = 0;
   }

   public void vAsVoid() {
      this.bAsVoid();
   }

   @Override
   public void close() {
      for (VertexBufferHelper.Type_v bk$type_v : this.m) {
         bk$type_v.e.close();
         if (bk$type_v.E != null) {
            bk$type_v.E.close();
         }

         if (bk$type_v.Q != null) {
            bk$type_v.Q.close();
         }
      }

      this.m.clear();
      this.v = 0;
   }

   public record Type_c(GpuBuffer vertexBuffer, GpuBuffer indexBuffer, class_5595 indexType, int indexCount, int firstIndex, int baseVertex) {
   }

   public static final class Type_v {
      final class_9799 e;
      class_287 j;
      class_8251 F;
      GpuBuffer E;
      GpuBuffer Q;
      VertexBufferHelper.Type_c O;

      Type_v(int arg1) {
         this.e = new class_9799(arg1);
      }
   }
}
