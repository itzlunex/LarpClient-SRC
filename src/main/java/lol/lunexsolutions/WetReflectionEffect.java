package lol.lunexsolutions;

import lol.lunexsolutions.module.Module;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.nio.ByteBuffer;
import java.util.IdentityHashMap;
import java.util.OptionalInt;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldTerrainRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.AfterEntities;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.BeforeTranslucent;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.EndMain;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.StartMain;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_10789;
import net.minecraft.class_10799;
import net.minecraft.class_10859;
import net.minecraft.class_11658;
import net.minecraft.class_12075;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_5636;
import net.minecraft.class_634;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;

public final class WetReflectionEffect {
   private static final IdentityHashMap<RenderPipeline, RenderPipeline> c = new IdentityHashMap<>();
   private static final IdentityHashMap<RenderPipeline, RenderPipeline> L = new IdentityHashMap<>();
   private static final RenderPipeline k = ZAsRenderPipeline("wet_reflection");
   private static final RenderPipeline N = ZAsRenderPipeline("underwater");
   public static final int T = 1088;
   private static final WetReflectionEffect.Type_r w = new WetReflectionEffect.Type_r();
   private static GpuBuffer J;
   private static boolean p;
   private static boolean D;
   private static boolean t;
   private static boolean n;
   private static boolean r;
   private static boolean y;
   private static int H = -1;
   private static Object U;
   private static class_11658 Z;
   private static double O;
   private static double o;
   private static boolean V;

   public static void xAsVoid() {
      if (!p) {
         p = true;
         r = FabricLoader.getInstance().isModLoaded("sodium") || FabricLoader.getInstance().isModLoaded("iris");
         y = r && SodiumTerrainMaterialBridge.uAsBoolean();
         if (y) {
            ClientLog.GenericVoidOps(
               "TerrainMaterials",
               "Sodium {} detected; Wet Ground and Snow Ground draw through a variant of Sodium's chunk program, other terrain materials keep Sodium output",
               SodiumTerrainMaterialBridge.uAsString()
            );
         } else if (r) {
            ClientLog.oAsVoid(
               "TerrainMaterials", "Sodium/Iris detected; native terrain material hooks are unavailable, preserving renderer output and saved module choices"
            );
         }

         WorldRenderEvents.START_MAIN.register((StartMain)arg0 -> mAsVoid(arg0.worldState()));
         WorldRenderEvents.AFTER_ENTITIES.register((AfterEntities)arg0 -> PAsVoid());
         WorldRenderEvents.BEFORE_TRANSLUCENT.register((BeforeTranslucent)arg0 -> XVoidOps());
         WorldRenderEvents.END_MAIN.register((EndMain)arg0 -> {
            if (gAsBoolean()) {
               try {
                  DropletSurfaceRenderer.tAsVoid();
               } catch (RuntimeException runtimeexception) {
                  RAsVoid("volumetric-surface", runtimeexception);
               }
            }

            tAsVoid();
         });
         ClientTickEvents.END_CLIENT_TICK.register(VolumetricWaterEngine::WAsVoid);
         ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(arg0, arg1) -> jAsVoid());
         ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)arg0 -> jAsVoid());
      }
   }

   public static boolean NAsBoolean() {
      return D || r;
   }

   public static boolean gAsBoolean() {
      return t && !NAsBoolean();
   }

   public static boolean zAsBoolean() {
      return D || r && (!y || SodiumTerrainMaterialBridge.iAsBoolean() || SodiumTerrainMaterialBridge.qAsBoolean());
   }

   public static boolean fAsBoolean() {
      return zAsBoolean() || r && (SodiumTerrainMaterialBridge.jAsBoolean() || SodiumTerrainMaterialBridge.gAsBoolean());
   }

   static boolean RAsBoolean() {
      return !D && (!r || y && !SodiumTerrainMaterialBridge.qAsBoolean() && !SodiumTerrainMaterialBridge.jAsBoolean());
   }

   private static boolean DAsBoolean() {
      return t && !zAsBoolean();
   }

   private static boolean VAsBoolean() {
      return r ? !zAsBoolean() && (WAsBoolean(WetGround.KAsWetGround()) || WAsBoolean(SnowGround.vAsSnowGround())) : !D;
   }

   static boolean iAsBoolean() {
      return y && J != null && DAsBoolean() && (WAsBoolean(WetGround.KAsWetGround()) || WAsBoolean(SnowGround.vAsSnowGround()));
   }

   static int gAsInt() {
      return ((class_10859)J).field_57842;
   }

   private static boolean WAsBoolean(Module arg0) {
      return arg0 != null && arg0.isRuntimeActive();
   }

   private static boolean bAsBoolean() {
      return WAsBoolean(WavingFoliage.DAsWavingFoliage())
         || WAsBoolean(WetGround.KAsWetGround())
         || WAsBoolean(SnowGround.vAsSnowGround())
         || WAsBoolean(RealisticWater.tAsRealisticWater());
   }

   public static void gAsVoid() {
      ClientLog.XVoidOps("TerrainMaterials", "Native terrain material activated; generations follow shader reloads");
   }

   static void ItemStackHelper(int arg0) {
      if (!r) {
         ClientLog.GenericVoidOps("SnowGround", "Subdivided drift surfaces; cells per top={}, maximum relief={} blocks", arg0 >= 2 ? 9 : 4, 0.55F);
      } else if (y) {
         ClientLog.GenericVoidOps(
            "SnowGround",
            "Sodium {} chunk meshes carry snow tags; drift relief follows block corners without subdivision, maximum relief={} blocks",
            SodiumTerrainMaterialBridge.uAsString(),
            0.55F
         );
      } else {
         ClientLog.oAsVoid("SnowGround", "Sodium/Iris without a supported terrain hook; snow terrain keeps renderer output, snowfall still draws");
      }
   }

   public static void Obf_863015af() {
      TerrainMaterialClassifier.hAsVoid();
      class_310 class_310 = net.minecraft.class_310.method_1551();
      int i = !WAsBoolean(WavingFoliage.DAsWavingFoliage()) && !WAsBoolean(RealisticWater.tAsRealisticWater()) && !WAsBoolean(SnowGround.vAsSnowGround())
         ? 0
         : 1;
      if (class_310 != null && (i != 0 || V)) {
         V = i != 0;
         class_310.execute(() -> {
            if (class_310.field_1687 != null) {
               class_310.field_1769.method_3279();
            }
         });
      }
   }

   public static void PlayerActionHandler() {
      if (!bAsBoolean()) {
         QAsVoid();
      }
   }

   private static void mAsVoid(class_11658 arg0) {
      Z = arg0;
      n = false;
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (U != class_310.field_1687) {
         QAsVoid();
         U = class_310.field_1687;
         O = JDoubleOps.RDoubleOps();
         o = 0.0;
         TerrainMaterialClassifier.hAsVoid();
      }

      if (H != BloomQuality.J) {
         QAsVoid();
         D = false;
         H = BloomQuality.J;
         c.clear();
         JumpFX.clear();
         SodiumTerrainMaterialBridge.hAsVoid();
         Obf_863015af();
      }

      if (bAsBoolean() && VAsBoolean() && arg0.field_63082.field_63078 != null && XVoidOps.QAsBoolean()) {
         long i = Obf_258fd3b6.RAsLong();

         try {
            if (J == null) {
               J = RenderSystem.getDevice().createBuffer(() -> "lunex terrain material parameters", 136, 1088L);
               if (y) {
                  WorldLabelLayout.DAsVoid(k);
                  ClientLog.GenericVoidOps("TerrainMaterials", "Sodium Wet Ground and Snow Ground material parameters and wet reflection shader ready");
               } else {
                  kAsRenderPipeline(class_10799.field_64225);
                  kAsRenderPipeline(class_10799.field_64227);
                  kAsRenderPipeline(class_10799.field_56895);
                  tAsRenderPipeline(class_10799.field_64225);
                  tAsRenderPipeline(class_10799.field_64227);
                  tAsRenderPipeline(class_10799.field_56895);
                  WorldLabelLayout.DAsVoid(k);
                  WorldLabelLayout.DAsVoid(N);
                  ClientLog.GenericVoidOps("TerrainMaterials", "Terrain, water, foliage, wet reflection, snow and underwater shaders ready");
               }
            }

            jAsVoid(arg0);
            if (y) {
               SodiumTerrainMaterialBridge.EAsVoid(TerrainMaterialClassifier.gAsBoolean());
            }

            t = true;
         } catch (RuntimeException runtimeexception) {
            RAsVoid(y ? "sodium-prepare" : "prepare", runtimeexception);
         } finally {
            Obf_258fd3b6.aAsVoid("TerrainMaterials", i);
         }
      }
   }

   public static RenderPipeline tAsRenderPipeline(RenderPipeline arg0) {
      if (r) {
         return arg0;
      } else if (!D && bAsBoolean() && (arg0 != class_10799.field_56895 || WAsBoolean(RealisticWater.tAsRealisticWater()))) {
         return arg0 != class_10799.field_64225 && arg0 != class_10799.field_64227 && arg0 != class_10799.field_56895
            ? arg0
            : c.computeIfAbsent(
               arg0,
               var0x -> {
                  int i = var0x == class_10799.field_56895 ? 1 : 0;
                  Builder builder = WorldLabelLayout.GAsRenderPipeline_Builder(var0x)
                     .withLocation(WAsIdentifier("pipeline/temple/" + var0x.getLocation().method_12832()))
                     .withVertexShader(WAsIdentifier("temple/terrain"))
                     .withFragmentShader(WAsIdentifier("temple/terrain"))
                     .withUniform("LunexMaterial", class_10789.field_60031);
                  if (i != 0) {
                     builder.withSampler("SceneColor").withSampler("SceneDepth");
                  }

                  if (i != 0) {
                     builder.withShaderDefine("LUNEX_WATER");
                  }

                  RenderPipeline renderpipeline = builder.build();
                  WorldLabelLayout.DAsVoid(renderpipeline);
                  return renderpipeline;
               }
            );
      } else {
         return JumpFX.getOrDefault(arg0, arg0);
      }
   }

   private static RenderPipeline kAsRenderPipeline(RenderPipeline arg0) {
      return JumpFX.computeIfAbsent(
         arg0,
         var0x -> {
            Builder builder = WorldLabelLayout.GAsRenderPipeline_Builder(var0x)
               .withLocation(WAsIdentifier("pipeline/temple/decode/" + var0x.getLocation().method_12832()))
               .withVertexShader(WAsIdentifier("temple/terrain_decode"));
            RenderPipeline renderpipeline = builder.build();
            WorldLabelLayout.DAsVoid(renderpipeline);
            return renderpipeline;
         }
      );
   }

   public static void EAsVoid(RenderPass arg0, RenderPipeline arg1) {
      if (J != null && !D && c.containsValue(arg1)) {
         arg0.setUniform("LunexMaterial", PetMaterialCache.slice());
         if (arg1.getShaderDefines().comp_3104().contains("LUNEX_WATER") && w.Y != null) {
            arg0.bindTexture("SceneColor", w.Y, RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
            arg0.bindTexture("SceneDepth", w.s, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
         }
      }
   }

   private static void jAsVoid(class_11658 arg0) {
      WavingFoliage wavingfoliage = WavingFoliage.DAsWavingFoliage();
      RealisticWater realisticwater = RealisticWater.tAsRealisticWater();
      WetGround wetground = WetGround.KAsWetGround();
      SnowGround snowground = SnowGround.vAsSnowGround();
      boolean flag = WAsBoolean(snowground);
      boolean flag1 = WAsBoolean(wavingfoliage);
      boolean flag2 = WAsBoolean(realisticwater);
      boolean flag3 = WAsBoolean(wetground);
      double d0 = JDoubleOps.RDoubleOps();
      o = o + Math.clamp(d0 - O, 0.0, 0.1) * (flag1 ? wavingfoliage.m.getValue() : 1.0);
      O = d0;
      float f = Math.clamp(arg0.field_63085.field_63103, 0.0F, 1.0F);
      float f1 = flag3 ? wetground.d.getValue().floatValue() / 100.0F : 0.0F;
      float f2 = flag3 ? wetground.E.getValue().floatValue() / 100.0F : 0.0F;
      float f3 = flag3 ? wetground.t.getValue().floatValue() / 100.0F : 0.0F;
      if (flag3 && wetground.r.getValue()) {
         f1 = Math.min(1.0F, f1 + f * 0.35F);
         f2 = Math.min(1.0F, f2 + f * 0.25F);
         f3 = Math.min(1.0F, f3 + f * 0.25F);
      }

      class_12075 class_12075 = arg0.field_63082;
      Matrix4f matrix4f = new Matrix4f(XVoidOps.CAsMatrix4fc()).mul(XVoidOps.VAsMatrix4fc());
      Matrix4f matrix4f1 = new Matrix4f(matrix4f).invert();
      float f4 = arg0.field_63087.field_63091;
      float f5 = -((float)Math.sin(f4));
      float f6 = (float)Math.cos(f4);
      float f7 = Math.clamp(f6 * 1.8F + 0.15F, 0.0F, 1.0F) * (1.0F - f * 0.9F);
      int i = arg0.field_63087.field_63097;
      MemoryStack memorystack = MemoryStack.stackPush();

      try {
         ByteBuffer bytebuffer = memorystack.malloc(1088);
         yAsVoid(
            bytebuffer,
            (float)o,
            flag1 ? wavingfoliage.Z.getValue().floatValue() : 0.0F,
            flag1 ? wavingfoliage.M.getValue().floatValue() / 100.0F : 0.0F,
            (float)d0
         );
         yAsVoid(
            bytebuffer,
            flag2 ? realisticwater.C.getValue().floatValue() / 100.0F : 0.0F,
            flag2 ? realisticwater.T.getValue().floatValue() / 100.0F : 0.0F,
            flag2 && realisticwater.I.getValue() ? 1.0F : 0.0F,
            flag2 ? 1.0F : 0.0F
         );
         yAsVoid(
            bytebuffer,
            flag2 && realisticwater.K.getValue() ? 1.0F : 0.0F,
            flag2 && realisticwater.h.getValue() ? 1.0F : 0.0F,
            flag2 && realisticwater.P.getValue() ? 1.0F : 0.0F,
            0.0F
         );
         yAsVoid(bytebuffer, f1, f2, flag3 && wetground.X.getValue() ? 1.0F + f : 0.0F, flag3 && wetground.i.pAsBoolean("Flooded") ? 1.0F : 0.0F);
         yAsVoid(
            bytebuffer,
            flag3 ? 1.0F : 0.0F,
            flag3 && wetground.m.getValue() ? 1.0F : 0.0F,
            n ? 1.0F : 0.0F,
            XVoidOps.bAsCameraSubmersionType() == class_5636.field_27886 ? 1.0F : 0.0F
         );
         yAsVoid(bytebuffer, f5, f6, 0.0F, f7);
         yAsVoid(bytebuffer, (i >> 16 & 0xFF) / 255.0F, (i >> 8 & 0xFF) / 255.0F, (i & 0xFF) / 255.0F, f);
         yAsVoid(
            bytebuffer,
            (float)(class_12075.field_63078.field_1352 % 8192.0),
            (float)class_12075.field_63078.field_1351,
            (float)(class_12075.field_63078.field_1350 % 8192.0),
            f3
         );
         yAsVoid(
            bytebuffer,
            flag ? snowground.I.getValue().floatValue() / 100.0F : 0.0F,
            flag ? snowground.j.getValue().floatValue() / 100.0F : 0.0F,
            flag ? snowground.G.getValue().floatValue() / 100.0F : 0.0F,
            flag ? snowground.pAsInt() : 0.0F
         );
         matrix4f.get(bytebuffer);
         bytebuffer.position(bytebuffer.position() + 64);
         matrix4f1.get(bytebuffer);
         bytebuffer.position(bytebuffer.position() + 64);
         if (snowground != null) {
            snowground.DAsVoid(bytebuffer, class_12075.field_63078, d0, flag);
         } else {
            for (int j = 0; j < 100; j++) {
               bytebuffer.putLong(0L);
            }
         }

         yAsVoid(
            bytebuffer, (float)class_12075.field_63078.field_1352, (float)class_12075.field_63078.field_1351, (float)class_12075.field_63078.field_1350, 0.0F
         );
         bytebuffer.flip();
         RenderSystem.getDevice().createCommandEncoder().writeToBuffer(PetMaterialCache.slice(), bytebuffer);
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

   private static void XVoidOps() {
      if (gAsBoolean() && WAsBoolean(RealisticWater.tAsRealisticWater())) {
         try {
            StartupPresentation.PlayerActionHandler(class_310.method_1551().method_1522());
            n = true;
            jAsVoid(Z);
         } catch (RuntimeException runtimeexception) {
            RAsVoid("capture-water-scene", runtimeexception);
         }
      }
   }

   private static void PAsVoid() {
      WetGround wetground = WetGround.KAsWetGround();
      if (DAsBoolean() && WAsBoolean(wetground) && wetground.m.getValue()) {
         try {
            class_276 class_276 = class_310.method_1551().method_1522();
            StartupPresentation.PlayerActionHandler(class_276);
            n = true;
            jAsVoid(Z);
            lAsVoid(k, class_276);
         } catch (RuntimeException runtimeexception) {
            RAsVoid("wet-reflection", runtimeexception);
         }
      }
   }

   private static void tAsVoid() {
      RealisticWater realisticwater = RealisticWater.tAsRealisticWater();
      if (gAsBoolean() && WAsBoolean(realisticwater) && realisticwater.P.getValue() && XVoidOps.bAsCameraSubmersionType() == class_5636.field_27886) {
         try {
            class_276 class_276 = class_310.method_1551().method_1522();
            StartupPresentation.PlayerActionHandler(class_276);
            n = true;
            jAsVoid(Z);
            lAsVoid(N, class_276);
         } catch (RuntimeException runtimeexception) {
            RAsVoid("underwater", runtimeexception);
         }
      }
   }

   private static void lAsVoid(RenderPipeline arg0, class_276 arg1) {
      CommandEncoder commandencoder = RenderSystem.getDevice().createCommandEncoder();
      RenderPass renderpass = commandencoder.createRenderPass(() -> "lunex " + arg0.getLocation(), arg1.method_71639(), OptionalInt.empty());

      try {
         renderpass.setPipeline(arg0);
         renderpass.setUniform("LunexMaterial", PetMaterialCache.slice());
         renderpass.bindTexture("SceneColor", w.Y, RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
         renderpass.bindTexture("SceneDepth", w.s, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
         renderpass.draw(0, 3);
      } catch (Throwable throwable1) {
         if (renderpass != null) {
            try {
               renderpass.close();
            } catch (Throwable throwable) {
               throwable1.addSuppressed(throwable);
            }
         }

         throw throwable1;
      }

      if (renderpass != null) {
         renderpass.close();
      }
   }

   static GpuBuffer MAsGpuBuffer() {
      return J;
   }

   static GpuTextureView SAsGpuTextureView() {
      return w.Y;
   }

   static GpuTextureView RAsGpuTextureView() {
      return w.s;
   }

   static class_11658 iAsWorldRenderState() {
      return Z;
   }

   static void ItemStackHelper() {
      StartupPresentation.PlayerActionHandler(class_310.method_1551().method_1522());
      n = true;
      jAsVoid(Z);
   }

   private static RenderPipeline ZAsRenderPipeline(String arg0) {
      return RenderPipeline.builder(new Snippet[0])
         .withLocation(WAsIdentifier("pipeline/temple/" + arg0))
         .withVertexShader(WAsIdentifier("post/fullscreen"))
         .withFragmentShader(WAsIdentifier("temple/" + arg0))
         .withUniform("LunexMaterial", class_10789.field_60031)
         .withSampler("SceneColor")
         .withSampler("SceneDepth")
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .build();
   }

   private static void yAsVoid(ByteBuffer arg0, float arg1, float arg2, float arg3, float arg4) {
      arg0.putFloat(arg1).putFloat(arg2).putFloat(arg3).putFloat(arg4);
   }

   private static class_2960 WAsIdentifier(String arg0) {
      return class_2960.method_60655("lunexsolutions", arg0);
   }

   private static void RAsVoid(String arg0, RuntimeException arg1) {
      D = true;
      QAsVoid();
      Obf_863015af();
      ClientLog.lAsVoid("TerrainMaterials", "stage=" + arg0 + "; restored vanilla terrain; retry after resource reload", arg1);
   }

   public static void QAsVoid() {
      n = false;
      t = false;
      if (J != null) {
         PetMaterialCache.close();
         J = null;
      }

      StartupPresentation.Obf_5819aee9();
      DropletSurfaceRenderer.EAsVoid();
   }

   public static void jAsVoid() {
      VolumetricWaterEngine.Obf_5819aee9();
      QAsVoid();
      Z = null;
      U = null;
      o = 0.0;
      O = JDoubleOps.RDoubleOps();
   }

   private WetReflectionEffect() {
   }

   private static final class Type_r {
      private GpuTexture O;
      private GpuTexture N;
      private GpuTextureView Y;
      private GpuTextureView s;

      private void PlayerActionHandler(class_276 arg1) {
         if (arg1.method_30278() == null) {
            throw new IllegalStateException("Terrain target has no depth texture");
         } else {
            if (this.O == null
               || this.O.getWidth(0) != arg1.field_1482
               || this.O.getHeight(0) != arg1.field_1481
               || this.O.getFormat() != arg1.method_30277().getFormat()
               || this.N.getFormat() != arg1.method_30278().getFormat()) {
               this.Obf_5819aee9();
               GpuDevice gpudevice = RenderSystem.getDevice();
               byte AuraEffectDispatcher = 5;
               this.O = gpudevice.createTexture("lunex material scene", AuraEffectDispatcher, arg1.method_30277().getFormat(), arg1.field_1482, arg1.field_1481, 1, 1);
               this.N = gpudevice.createTexture("lunex material depth", AuraEffectDispatcher, arg1.method_30278().getFormat(), arg1.field_1482, arg1.field_1481, 1, 1);
               this.Y = gpudevice.createTextureView(this.O);
               this.s = gpudevice.createTextureView(this.N);
            }

            CommandEncoder commandencoder = RenderSystem.getDevice().createCommandEncoder();
            commandencoder.copyTextureToTexture(arg1.method_30277(), this.O, 0, 0, 0, 0, 0, arg1.field_1482, arg1.field_1481);
            commandencoder.copyTextureToTexture(arg1.method_30278(), this.N, 0, 0, 0, 0, 0, arg1.field_1482, arg1.field_1481);
         }
      }

      private void Obf_5819aee9() {
         if (this.Y != null) {
            this.Y.close();
            this.Y = null;
         }

         if (this.s != null) {
            this.s.close();
            this.s = null;
         }

         if (this.O != null) {
            this.O.close();
            this.O = null;
         }

         if (this.N != null) {
            this.N.close();
            this.N = null;
         }
      }
   }
}
