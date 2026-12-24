package lol.lunexsolutions;

import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.module.AmbientParticles;
import lol.lunexsolutions.module.AttackRaycast;
import lol.lunexsolutions.module.BlockOverlay;
import lol.lunexsolutions.module.Chams;
import lol.lunexsolutions.module.ChinaHat;
import lol.lunexsolutions.module.DamageMarkers;
import lol.lunexsolutions.module.HitFX;
import lol.lunexsolutions.module.JumpFX;
import lol.lunexsolutions.module.KillFX;
import lol.lunexsolutions.module.LineGlyphs;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.PearlParticles;
import lol.lunexsolutions.module.PlayerModel;
import lol.lunexsolutions.module.SelfVisuals;
import lol.lunexsolutions.module.SkyShader;
import lol.lunexsolutions.module.TargetAura;
import lol.lunexsolutions.module.Wings;
import lol.lunexsolutions.module.WorldLyrics;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.StartTick;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldExtractionContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.AfterBlockOutlineExtraction;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.BeforeBlockOutline;
import net.minecraft.class_10017;
import net.minecraft.class_11658;
import net.minecraft.class_12074;
import net.minecraft.class_12075;
import net.minecraft.class_1309;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_638;

public final class SharedRenderEffects {
   public static final ParticleEmitterEngine B = new ParticleEmitterEngine();
   public static final RibbonTrailEngine p = new RibbonTrailEngine();
   public static final BodyTrailEngine Z = new BodyTrailEngine();
   public static final ok H = new ok();
   private static List<PlacementPreview> x = List.of();
   private static EffectDrawBuffers L;
   private static class_638 f;
   private static boolean q;
   private static int A = -1;
   private static class_1309 Q;
   private static double d;
   private static class_11658 k;
   private static float V;
   private static class_10017 G;
   private static CosmeticSubmissionHandler.Type_n n;
   private static double v;
   private static double o;
   private static int K;
   private static boolean l;
   private static boolean X;
   private static Boolean s;
   private static final Set<String> R = new HashSet<>();
   private static int N = -1;

   static void EAsVoid(String arg0, Runnable arg1) {
      if (N != BloomQuality.J) {
         R.clear();
         N = BloomQuality.J;
      }

      if (!R.contains(arg0)) {
         try {
            arg1.run();
         } catch (RuntimeException runtimeexception) {
            R.add(arg0);
            RenderPerformanceStats.pAsVoid(arg0);
            if (arg0.equals("Chams")) {
               Chams chams = Chams.mAsChams();
               if (chams != null) {
                  chams.jAsVoid();
               }
            }

            if (arg0.equals("CrystalChams")) {
               CrystalChams crystalchams = CrystalChams.hAsCrystalChams();
               if (crystalchams != null) {
                  crystalchams.nAsVoid();
               }
            }

            if (arg0.equals("Pets")) {
               Pets pets = Pets.VAsPets();
               if (pets != null) {
                  pets.DAsVoid();
               }
            }

            if (arg0.equals("CryptoPets")) {
               CryptoPets cryptopets = CryptoPets.IAsCryptoPets();
               if (cryptopets != null) {
                  cryptopets.sAsVoid();
               }
            }

            if (arg0.equals("EmoteProps")) {
               EmotePropRenderer.lAsVoid();
            }

            if (arg0.equals("PlayerModel")) {
               PlayerModel playermodel = PlayerModel.hAsPlayerModel();
               if (playermodel != null) {
                  playermodel.SAsVoid();
               }
            }

            if (arg0.equals("SnowGround")) {
               SnowGround snowground = SnowGround.vAsSnowGround();
               if (snowground != null) {
                  snowground.MAsVoid();
               }
            }

            if (arg0.equals("KillFX")) {
               KillFX killfx = KillFX.aAsKillFX();
               if (killfx != null) {
                  killfx.lAsVoid();
               }
            }

            if (L != null) {
               L.FAsVoid();
            }

            ClientLog.lAsVoid("Render", "Cosmetic stage=" + arg0 + "; isolated until resource reload", runtimeexception);
         }
      }
   }

   static boolean OAsBoolean(String arg0) {
      return !ZAsBoolean(arg0);
   }

   public static boolean ZAsBoolean(String arg0) {
      return N != BloomQuality.J || !R.contains(arg0);
   }

   private static void bAsVoid(String arg0, EffectGeometryRenderer arg1, Runnable arg2) {
      EAsVoid(arg0, () -> {
         try {
            arg2.run();
         } finally {
            arg1.QAsVoid(false);
            arg1.blend(x4.Type_g.ALPHA);
         }
      });
   }

   private static void CAsVoid(WorldExtractionContext arg0) {
      if (RecoveredRuntimeOperations.m2(562) == 998915942) {
         w3.bAsVoid(arg0.frustum());
         k = arg0.worldState();
         X = false;

         for (PlacementPreview placementpreview : x) {
            EAsVoid(placementpreview.tAsString(), () -> placementpreview.AAsVoid(arg0));
         }

         V = arg0.tickCounter().method_60637(false);
         class_12075 class_12075 = k.field_63082;
         EntityMaterialRenderer.jAsVoid(class_12075);
         RenderPerformanceStats.qAsVoid(V, class_12075);
         PlayerModel playermodel = PlayerModel.hAsPlayerModel();
         if (playermodel != null) {
            EAsVoid("PlayerModel", () -> playermodel.qAsVoid(V, class_12075.field_63078));
         }

         JumpFX jumpfx = JumpFX.JAsJumpFX();
         if (jumpfx != null) {
            EAsVoid("JumpFX", jumpfx::QAsVoid);
         }

         KillFX killfx = KillFX.aAsKillFX();
         if (killfx != null) {
            EAsVoid("KillFX", () -> killfx.pAsVoid(class_12075));
         }

         CrystalChams crystalchams = CrystalChams.hAsCrystalChams();
         if (crystalchams != null) {
            EAsVoid("CrystalChams", () -> crystalchams.hAsVoid(V));
         }

         Pets pets = Pets.VAsPets();
         if (pets != null) {
            EAsVoid("Pets", () -> pets.pAsVoid(V, class_12075));
         }

         CryptoPets cryptopets = CryptoPets.IAsCryptoPets();
         if (cryptopets != null) {
            EAsVoid("CryptoPets", () -> cryptopets.WAsVoid(V, class_12075));
         }

         EAsVoid("EmoteProps", () -> EmotePropRenderer.iAsVoid(V));
         SnowGround snowground = SnowGround.vAsSnowGround();
         if (snowground != null) {
            EAsVoid("SnowGround", () -> snowground.EAsVoid(V, class_12075));
         }

         EAsVoid("Trails", () -> p.TAsVoid(class_12075.field_63078, V));
         EAsVoid("Body Trails", () -> Z.ZAsVoid(class_12075.field_63078, V));
         EAsVoid("GhostEcho", () -> H.KAsVoid(class_12075.field_63078));
         EAsVoid("Comets", () -> ai.AAsVoid(V));
         EAsVoid("HitZone", AttackRaycast::ZAsVoid);
         TargetAura targetaura = TargetAura.mAsTargetAura();
         if (targetaura != null) {
            EAsVoid("TargetAura", () -> targetaura.LAsVoid(V));
         }

         EAsVoid("Particles", () -> B.fAsVoid(class_12075.field_63078, V, arg0.frustum()));
         AmbientParticles ambientparticles = AmbientParticles.CAsAmbientParticles();
         if (ambientparticles != null && ambientparticles.isOperational()) {
            EAsVoid("Ambient Particles", () -> ambientparticles.OAsB9().BAsVoid(class_12075.field_63078, V, arg0.frustum()));
         }

         Chams chams = Chams.mAsChams();
         if (chams != null) {
            EAsVoid("Chams", () -> chams.WAsVoid(V));
         }

         ChinaHat chinahat = ChinaHat.uAsChinaHat();
         if (chinahat != null) {
            EAsVoid("ChinaHat", () -> chinahat.OAsVoid(V));
         }

         Wings wings = Wings.tAsWings();
         if (wings != null) {
            EAsVoid("Wings", () -> wings.JAsVoid(V));
         }

         DamageMarkers damagemarkers = DamageMarkers.DAsDamageMarkers();
         if (damagemarkers != null) {
            EAsVoid("DamageMarkers", () -> damagemarkers.vAsVoid(class_12075));
         }

         WorldLyrics worldlyrics = WorldLyrics.TAsWorldLyrics();
         if (worldlyrics != null) {
            EAsVoid("WorldLyrics", () -> worldlyrics.gAsVoid(class_12075));
         }

         G = null;
         SelfVisuals selfvisuals = SelfVisuals.zAsSelfVisuals();
         n = null;
         l = false;
         o = 0.0;
         if (selfvisuals != null && selfvisuals.tAsBoolean() && selfvisuals.MAsBoolean()) {
            EAsVoid("SelfVisuals", () -> {
               G = CosmeticSubmissionHandler.oAsEntityRenderState(class_310.method_1551().field_1724, V);
               n = !selfvisuals.VAsBoolean() ? null : (selfvisuals.rAsO0_Type_n() == null ? CosmeticSubmissionHandler.Type_n.TINT : selfvisuals.rAsO0_Type_n());
               v = selfvisuals.hAsDouble();
               K = bd.w;
               o = selfvisuals.YAsBoolean() && selfvisuals.i.getValue() ? selfvisuals.W.getValue() : 0.0;
               l = selfvisuals.VAsBoolean() && selfvisuals.I.getValue() && (!selfvisuals.YAsBoolean() || x9.K != BloomQuality.Type_w.Off);
            });
         }
      }
   }

   public static boolean RAsBoolean() {
      return !q;
   }

   public static boolean BAsBoolean(class_10017 arg0) {
      return RecoveredRuntimeOperations.m2(563) != 1096515932 ? false : G != null && n != null && k != null && k.field_61735.contains(arg0);
   }

   public static void sAsVoid() {
      RenderPerformanceStats.BAsVoid(LunexSolutions.CAsLunexSolutions().mAsF().NAsList());
      x = LunexSolutions.CAsLunexSolutions()
         .mAsF()
         .NAsList()
         .stream()
         .filter(arg0 -> arg0 instanceof PlacementPreview.Type_e)
         .map(arg0 -> ((PlacementPreview.Type_e)arg0).placementHighlight())
         .toList();
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)arg0 -> {
         JumpFX jumpfx = JumpFX.JAsJumpFX();
         if (jumpfx != null && !arg0.method_1493()) {
            jumpfx.FAsVoid();
         }

         if (!arg0.method_1493()) {
            RenderPerformanceStats.PAsVoid(arg0);
         }
      });
      ClientTickEvents.START_CLIENT_TICK.register((StartTick)arg0 -> {
         FlameParticles.bAsVoid();
         if (arg0.field_1687 != f) {
            RenderPerformanceStats.nAsVoid();
            EAsVoid("Scene resource cleanup", SceneRenderResources::BAsVoid);
            EAsVoid("Refraction cleanup", RefractionPostEffect::EAsVoid);
            HandEffectRenderer.KAsVoid();
            b8.lAsVoid();
            FlameParticles.UAsVoid();
            CrystalChams crystalchams = CrystalChams.hAsCrystalChams();
            if (crystalchams != null) {
               crystalchams.nAsVoid();
            }

            Pets pets = Pets.VAsPets();
            if (pets != null) {
               pets.DAsVoid();
            }

            CryptoPets cryptopets = CryptoPets.IAsCryptoPets();
            if (cryptopets != null) {
               cryptopets.sAsVoid();
            }

            DamageMarkers damagemarkers = DamageMarkers.DAsDamageMarkers();
            if (damagemarkers != null) {
               damagemarkers.gAsVoid();
            }

            WorldLyrics worldlyrics = WorldLyrics.TAsWorldLyrics();
            if (worldlyrics != null) {
               worldlyrics.WAsVoid();
            }

            KillFX killfx = KillFX.aAsKillFX();
            if (killfx != null) {
               killfx.lAsVoid();
            }

            x.forEach(PlacementPreview::rAsVoid);
            f = arg0.field_1687;
            k = null;
            G = null;
            B.JAsVoid();
            p.FAsVoid();
            Z.WAsVoid();
            H.rAsVoid();
            ai.uAsVoid();
            AmbientParticles ambientparticles = AmbientParticles.CAsAmbientParticles();
            if (ambientparticles != null) {
               ambientparticles.pAsVoid();
            }

            JumpFX jumpfx = JumpFX.JAsJumpFX();
            if (jumpfx != null) {
               jumpfx.SAsVoid();
            }

            BlockOverlay blockoverlay = BlockOverlay.jAsBlockOverlay();
            if (blockoverlay != null) {
               blockoverlay.pAsVoid();
            }

            WorldColorPostEffect.fAsVoid();
            MotionBlurEffect.QAsVoid();
            EntityHaloEffect.aAsVoid();
            LightmapTintEffect.jAsVoid();
            SoftParticlePipeline.yAsVoid();
            CosmeticSubmissionHandler.XAsVoid();
            Chams chams = Chams.mAsChams();
            if (chams != null) {
               chams.jAsVoid();
            }

            PlayerModel playermodel = PlayerModel.hAsPlayerModel();
            if (playermodel != null) {
               playermodel.LAsVoid();
            }

            Q = null;
            HudRenderer.UAsVoid();
            HudRenderer.QAsVoid();
            ClientLog.XAsVoid("Render", "World changed; transient effects cleared");
         }

         if (!arg0.method_1493()) {
            mb.JAsVoid();
            H.xAsVoid();
            B.eAsVoid(1.0, (var1x, var2x) -> lq.AAsLq_Type_l(arg0.field_1687, var1x, var2x));
            p.DAsVoid();
            Z.bAsVoid();
            KillFX killfx1 = KillFX.aAsKillFX();
            if (killfx1 != null) {
               EAsVoid("KillFX", () -> killfx1.kAsVoid());
            }
         }
      });
      WorldRenderEvents.AFTER_BLOCK_OUTLINE_EXTRACTION.register((AfterBlockOutlineExtraction)(arg0, arg1) -> {
         BlockOverlay blockoverlay = BlockOverlay.jAsBlockOverlay();
         if (blockoverlay != null) {
            blockoverlay.EAsVoid(arg0, arg1);
         }
      });
      WorldRenderEvents.BEFORE_BLOCK_OUTLINE.register((BeforeBlockOutline)(arg0, arg1) -> {
         BlockOverlay blockoverlay = BlockOverlay.jAsBlockOverlay();
         return blockoverlay == null || !blockoverlay.BAsBoolean(arg1.comp_4932(), arg0.worldState());
      });
      WorldRenderEvents.END_EXTRACTION.register(SharedRenderEffects::CAsVoid);
      WorldRenderEvents.BEFORE_TRANSLUCENT.register(SharedRenderEffects::HAsVoid);
      WorldRenderEvents.END_MAIN.register(SharedRenderEffects::dAsVoid);
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)arg0 -> {
         RenderPerformanceStats.nAsVoid();
         EAsVoid("Scene resource cleanup", SceneRenderResources::BAsVoid);
         EAsVoid("Refraction cleanup", RefractionPostEffect::EAsVoid);
         HandEffectRenderer.KAsVoid();
         FlameParticles.UAsVoid();
         DamageMarkers damagemarkers = DamageMarkers.DAsDamageMarkers();
         if (damagemarkers != null) {
            damagemarkers.gAsVoid();
         }

         WorldLyrics worldlyrics = WorldLyrics.TAsWorldLyrics();
         if (worldlyrics != null) {
            worldlyrics.wAsVoid();
         }

         KillFX killfx = KillFX.aAsKillFX();
         if (killfx != null) {
            killfx.lAsVoid();
         }

         x.forEach(PlacementPreview::rAsVoid);
         BloomQuality.rAsVoid();
         SoftParticlePipeline.yAsVoid();
         EntityHaloEffect.aAsVoid();
         LightmapTintEffect.jAsVoid();
         Chams chams = Chams.mAsChams();
         if (chams != null) {
            chams.jAsVoid();
         }

         H.rAsVoid();
         ai.uAsVoid();
         AmbientParticles ambientparticles = AmbientParticles.CAsAmbientParticles();
         if (ambientparticles != null) {
            ambientparticles.pAsVoid();
         }

         JumpFX jumpfx = JumpFX.JAsJumpFX();
         if (jumpfx != null) {
            jumpfx.SAsVoid();
         }

         BlockOverlay blockoverlay = BlockOverlay.jAsBlockOverlay();
         if (blockoverlay != null) {
            blockoverlay.pAsVoid();
         }

         LineGlyphs lineglyphs = LineGlyphs.LAsLineGlyphs();
         if (lineglyphs != null) {
            lineglyphs.LAsVoid();
         }

         PearlParticles pearlparticles = PearlParticles.iAsPearlParticles();
         if (pearlparticles != null) {
            pearlparticles.XAsVoid();
         }

         SkyShader skyshader = SkyShader.EAsSkyShader();
         if (skyshader != null) {
            skyshader.YAsVoid();
         }

         SnowGround snowground = SnowGround.vAsSnowGround();
         if (snowground != null) {
            snowground.wAsVoid();
         }

         MenuNebulaRenderer.yAsVoid();
         GuiAuroraRenderer.gAsVoid();
         ClickGuiTextRenderer.uAsVoid();
         ColoredGeometryPipeline.IAsVoid();
         if (L != null) {
            L.close();
         }
      });
      ClientLog.GAsVoid("Render", "Shared effects initialized; depth-tested ribbons, particle pool, bloom and blur");
   }

   public static void dAsVoid(class_1309 arg0) {
      if (RecoveredRuntimeOperations.m2(564) == 1755069979) {
         UAsVoid(arg0);
         HitFX hitfx = HitFX.tAsHitFX();
         if (hitfx != null && hitfx.isOperational()) {
            hitfx.dAsVoid(arg0);
         }
      }
   }

   public static void UAsVoid(class_1309 arg0) {
      Q = arg0;
      d = mb.dAsDouble();
   }

   public static class_1309 HAsLivingEntity() {
      return Q != null && Q.method_5805() && Q.method_73183() == class_310.method_1551().field_1687 && mb.dAsDouble() - d < 3.0 ? Q : null;
   }

   private static void vAsVoid() {
      SceneRenderResources.gAsVoid();
      RefractionPostEffect.HAsVoid();
      if (A != BloomQuality.J) {
         A = BloomQuality.J;
         WorldLabelLayout.DAsVoid(WorldLabelLayout.g);
         EffectGeometryRenderer.YAsVoid();
      }
   }

   private static void HAsVoid(WorldRenderContext arg0) {
      if (A != BloomQuality.J) {
         q = false;
      }

      if (!q && arg0.matrices() != null && arg0.worldState() == k && class_310.method_1551().field_1687 != null) {
         if (L == null) {
            L = new EffectDrawBuffers();
         }

         GpuTextureView gputextureview = RenderSystem.outputColorTextureOverride;
         GpuTextureView gputextureview1 = RenderSystem.outputDepthTextureOverride;
         String s = "shader initialization before translucent terrain";

         try {
            vAsVoid();
            X = true;
            class_10017 class_10017 = G;
            s = "SelfVisuals outline mask / player material before translucent terrain";
            WAsVoid(arg0, class_10017);
            s = "Comets before translucent terrain";
            EffectGeometryRenderer effectgeometryrenderer = new EffectGeometryRenderer(arg0.matrices(), L, arg0.worldState().field_63082);
            bAsVoid("Comets", effectgeometryrenderer, () -> {
               ai.iAsVoid(effectgeometryrenderer, false);
               L.CAsVoid();
            });
            SceneRenderResources.cAsVoid();
            SceneRenderResources.YAsVoid();
            if (class_10017 != null && l || ai.zAsBoolean()) {
               SceneRenderResources.xAsVoid();
            }
         } catch (RuntimeException runtimeexception) {
            q = true;
            ClientLog.lAsVoid("Render", "VisualRuntime stage=" + s + "; output attachments restored; retry on resource reload", runtimeexception);
         } finally {
            RenderSystem.outputColorTextureOverride = gputextureview;
            RenderSystem.outputDepthTextureOverride = gputextureview1;
         }
      }
   }

   private static void WAsVoid(WorldRenderContext arg0, class_10017 arg1) {
      if (arg1 != null && !Boolean.valueOf(X).equals(s)) {
         s = X;
         if (X) {
            ClientLog.GAsVoid("SelfVisuals", "Drawing before translucent terrain; glass, water and ice blend over the player");
         } else {
            ClientLog.oAsVoid("SelfVisuals", "Hook before translucent terrain did not run; drawing at END_MAIN, where glass hides the player");
         }
      }

      EAsVoid("SelfVisuals outline", () -> EntityHaloEffect.tAsVoid(arg0.matrices(), arg1));
      if (arg1 != null && n == CosmeticSubmissionHandler.Type_n.GLASS && o > 0.0 && EntityMaterialRenderer.YAsBoolean()) {
         EAsVoid("Liquid Glass refraction", () -> RefractionPostEffect.HAsBoolean("Liquid Glass", () -> {
            try {
               CosmeticSubmissionHandler.xAsVoid(arg1, arg0.matrices(), L, CosmeticSubmissionHandler.Type_n.GLASS_MASK, -1, v, true, false);
               L.CAsVoid();
            } finally {
               L.FAsVoid();
            }
         }, o));
      }

      if (arg1 != null && n != null && (n != CosmeticSubmissionHandler.Type_n.GLASS || EntityMaterialRenderer.YAsBoolean())) {
         EAsVoid("SelfVisuals", () -> {
            long i = op.RAsLong();
            CosmeticSubmissionHandler.AAsVoid(arg1, arg0.matrices(), L, n, K, v, true);
            L.CAsVoid();
            SceneRenderResources.cAsVoid();
            SceneRenderResources.YAsVoid();
            op.aAsVoid("SelfVisuals body material", i);
         });
      }
   }

   private static void dAsVoid(WorldRenderContext arg0) {
      if (RecoveredRuntimeOperations.m2(565) == 1696243124) {
         if (A != BloomQuality.J) {
            q = false;
         }

         if (!q && arg0.matrices() != null && arg0.worldState() == k) {
            class_310 class_310 = net.minecraft.class_310.method_1551();
            if (class_310.field_1687 != null) {
               if (L == null) {
                  L = new EffectDrawBuffers();
               }

               GpuTextureView gputextureview = RenderSystem.outputColorTextureOverride;
               GpuTextureView gputextureview1 = RenderSystem.outputDepthTextureOverride;
               String s = "shader initialization";

               try {
                  if (X) {
                     SceneRenderResources.cAsVoid();
                     SceneRenderResources.YAsVoid();
                  } else {
                     vAsVoid();
                  }

                  float f = V;
                  EffectGeometryRenderer effectgeometryrenderer = new EffectGeometryRenderer(arg0.matrices(), L, arg0.worldState().field_63082);
                  s = "Wings Ender Dragon opaque pass";
                  Wings wings = Wings.tAsWings();
                  if (wings != null && wings.isOperational() && wings.eAsBoolean()) {
                     EAsVoid("Wings", () -> {
                        if (wings.sAsBoolean(arg0.matrices(), L)) {
                           L.CAsVoid();
                           SceneRenderResources.cAsVoid();
                           SceneRenderResources.YAsVoid();
                        }
                     });
                  }

                  AmbientParticles ambientparticles = AmbientParticles.CAsAmbientParticles();
                  int i = ambientparticles != null && ambientparticles.isOperational() && !R.contains("Ambient Particles") ? 1 : 0;
                  SoftParticlePipeline.TAsVoid(
                     !R.contains("Particles") && B.oAsBoolean() || i != 0 && ambientparticles.OAsB9().vAsBoolean() || RenderPerformanceStats.AAsBoolean()
                  );
                  s = "Particles/Trails/Body Trails/TargetAura/GhostEcho/Comets/HitZone/BlockOverlay base geometry";
                  oAsVoid(arg0, effectgeometryrenderer, f, false);
                  PlayerModel playermodel = PlayerModel.hAsPlayerModel();
                  if (playermodel != null) {
                     EAsVoid("PlayerModel", () -> playermodel.MAsVoid(arg0.matrices(), L));
                  }

                  L.CAsVoid();
                  SceneRenderResources.cAsVoid();
                  SceneRenderResources.YAsVoid();
                  s = "Chams nearest-surface gradient silhouette";
                  Chams chams = Chams.mAsChams();
                  if (chams != null) {
                     EAsVoid("Chams", () -> chams.FAsVoid(arg0.matrices(), L, f));
                  }

                  class_10017 class_10017 = G;
                  s = "SelfVisuals outline mask / player material";
                  if (!X) {
                     WAsVoid(arg0, class_10017);
                  }

                  TargetAura targetaura = TargetAura.mAsTargetAura();
                  DamageMarkers damagemarkers = DamageMarkers.DAsDamageMarkers();
                  if (damagemarkers != null) {
                     EAsVoid("DamageMarkers", () -> damagemarkers.HAsVoid(arg0.matrices(), arg0.worldState().field_63082));
                  }

                  WorldLyrics worldlyrics = WorldLyrics.TAsWorldLyrics();
                  if (worldlyrics != null) {
                     EAsVoid("WorldLyrics", () -> worldlyrics.pAsVoid(arg0.matrices(), arg0.worldState().field_63082, false));
                  }

                  JumpFX jumpfx = JumpFX.JAsJumpFX();
                  BlockOverlay blockoverlay = BlockOverlay.jAsBlockOverlay();
                  KillFX killfx = KillFX.aAsKillFX();
                  s = "ChinaHat after player materials";
                  ChinaHat chinahat = ChinaHat.uAsChinaHat();
                  if (chinahat != null) {
                     EAsVoid("ChinaHat", () -> {
                        chinahat.LAsVoid(effectgeometryrenderer, f);
                        L.CAsVoid();
                     });
                  }

                  s = "Wings after player materials";
                  if (wings != null && wings.isOperational() && !wings.eAsBoolean()) {
                     bAsVoid("Wings", effectgeometryrenderer, () -> wings.dAsVoid(effectgeometryrenderer, L));
                  }

                  class_276 class_276 = RenderPerformanceStats.ZAsBoolean()
                        || LAsBoolean(mb.RAsDouble())
                        || !R.contains("Particles") && B.yAsBoolean()
                        || i != 0 && ambientparticles.OAsB9().qAsBoolean()
                        || !R.contains("Trails") && p.lAsBoolean()
                        || !R.contains("Body Trails") && Z.QAsBoolean()
                        || !R.contains("BlockOverlay") && blockoverlay != null && blockoverlay.QAsBoolean(arg0.worldState())
                        || x.stream().anyMatch(var1x -> !R.contains(var1x.tAsString()) && var1x.EAsBoolean(arg0.worldState()))
                        || !R.contains("Comets") && ai.zAsBoolean()
                        || !R.contains("JumpFX") && jumpfx != null && jumpfx.NAsBoolean()
                        || !R.contains("KillFX") && killfx != null && killfx.oAsBoolean()
                        || !R.contains("HitZone") && AttackRaycast.YAsBoolean()
                        || !R.contains("GhostEcho") && H.sAsBoolean()
                        || !R.contains("TargetAura") && targetaura != null && targetaura.VAsBoolean()
                        || !R.contains("SelfVisuals") && class_10017 != null && l && ZAsBoolean("SelfVisuals bloom")
                        || !R.contains("Wings") && wings != null && wings.kAsBoolean()
                        || !R.contains("ChinaHat") && chinahat != null && chinahat.jAsBoolean()
                        || !R.contains("WorldLyrics") && worldlyrics != null && worldlyrics.jAsBoolean()
                     ? BloomQuality.rAsFramebuffer()
                     : null;
                  s = "explicit bloom mask / composite";
                  if (class_276 != null) {
                     RenderSystem.outputColorTextureOverride = class_276.method_71639();
                     RenderSystem.outputDepthTextureOverride = class_276.method_71640();
                     oAsVoid(arg0, effectgeometryrenderer, f, true);
                     if (worldlyrics != null && worldlyrics.jAsBoolean()) {
                        EAsVoid("WorldLyrics", () -> worldlyrics.pAsVoid(arg0.matrices(), arg0.worldState().field_63082, true));
                     }

                     if (wings != null && wings.kAsBoolean()) {
                        bAsVoid("Wings", effectgeometryrenderer, () -> wings.GAsVoid(effectgeometryrenderer, L));
                     }

                     if (chinahat != null && !R.contains("ChinaHat") && chinahat.jAsBoolean()) {
                        EAsVoid("ChinaHat", () -> chinahat.QAsVoid(effectgeometryrenderer, L));
                     }

                     GpuTextureView gputextureview2 = X ? SceneRenderResources.oAsGpuTextureView() : null;
                     if (gputextureview2 != null) {
                        RenderSystem.outputDepthTextureOverride = gputextureview2;
                     }

                     if (X) {
                        bAsVoid("Comets", effectgeometryrenderer, () -> {
                           ai.iAsVoid(effectgeometryrenderer, true);
                           L.CAsVoid();
                        });
                     }

                     if (class_10017 != null && l) {
                        EAsVoid(
                           "SelfVisuals bloom",
                           () -> {
                              CosmeticSubmissionHandler.xAsVoid(
                                 class_10017,
                                 arg0.matrices(),
                                 L,
                                 n == CosmeticSubmissionHandler.Type_n.GLASS ? CosmeticSubmissionHandler.Type_n.GLASS_GLOW : n,
                                 K,
                                 n == CosmeticSubmissionHandler.Type_n.GLASS ? v * 0.25 : 0.25,
                                 true,
                                 false
                              );
                              L.CAsVoid();
                           }
                        );
                     }

                     RenderSystem.outputColorTextureOverride = gputextureview;
                     RenderSystem.outputDepthTextureOverride = gputextureview1;
                     BloomQuality.QAsVoid();
                  }
               } catch (RuntimeException runtimeexception) {
                  q = true;
                  ClientLog.lAsVoid("Render", "VisualRuntime stage=" + s + "; output attachments restored; retry on resource reload", runtimeexception);
               } finally {
                  RenderSystem.outputColorTextureOverride = gputextureview;
                  RenderSystem.outputDepthTextureOverride = gputextureview1;
                  DamageMarkers damagemarkers1 = DamageMarkers.DAsDamageMarkers();
                  if (damagemarkers1 != null) {
                     damagemarkers1.MAsVoid();
                  }

                  WorldLyrics worldlyrics1 = WorldLyrics.TAsWorldLyrics();
                  if (worldlyrics1 != null) {
                     worldlyrics1.OAsVoid();
                  }

                  if (L != null) {
                     L.hAsVoid();
                  }

                  EAsVoid("Refraction cleanup", RefractionPostEffect::aAsVoid);
                  EAsVoid("Scene resource cleanup", SceneRenderResources::UAsVoid);
               }
            }
         }
      }
   }

   public static void HAsVoid(class_332 arg0) {
      if (RecoveredRuntimeOperations.m2(566) == 1812701044 && RAsBoolean()) {
         Pets pets = Pets.VAsPets();
         if (pets != null) {
            EAsVoid("Pets", () -> pets.XAsVoid(arg0));
         }
      }
   }

   private static boolean LAsBoolean(double arg0) {
      LineGlyphs lineglyphs = LineGlyphs.LAsLineGlyphs();
      PearlParticles pearlparticles = PearlParticles.iAsPearlParticles();
      CrystalChams crystalchams = CrystalChams.hAsCrystalChams();
      Pets pets = Pets.VAsPets();
      CryptoPets cryptopets = CryptoPets.IAsCryptoPets();
      return !R.contains("Pets") && pets != null && pets.TAsBoolean()
         || !R.contains("CryptoPets") && cryptopets != null && cryptopets.tAsBoolean()
         || !R.contains("CrystalChams") && crystalchams != null && crystalchams.nAsBoolean()
         || !R.contains("LineGlyphs") && lineglyphs != null && lineglyphs.xAsBoolean(arg0)
         || !R.contains("PearlParticles") && pearlparticles != null && pearlparticles.LAsBoolean(arg0);
   }

   private static void oAsVoid(WorldRenderContext arg0, EffectGeometryRenderer arg1, float arg2, boolean arg3) {
      EffectDrawBuffers effectdrawbuffers = L;
      RenderPerformanceStats.fAsVoid(arg1, arg3);

      for (PlacementPreview placementpreview : x) {
         bAsVoid(placementpreview.tAsString(), arg1, () -> placementpreview.gAsVoid(arg1, arg3, arg0.worldState()));
      }

      SnowGround snowground = SnowGround.vAsSnowGround();
      if (!arg3 && snowground != null) {
         bAsVoid("SnowGround", arg1, () -> snowground.NAsVoid(arg1));
      }

      CrystalChams crystalchams = CrystalChams.hAsCrystalChams();
      if (crystalchams != null) {
         bAsVoid("CrystalChams", arg1, () -> crystalchams.TAsVoid(arg1, arg3));
      }

      Pets pets = Pets.VAsPets();
      if (pets != null) {
         bAsVoid("Pets", arg1, () -> pets.JAsVoid(arg1, arg3));
      }

      CryptoPets cryptopets = CryptoPets.IAsCryptoPets();
      if (cryptopets != null) {
         bAsVoid("CryptoPets", arg1, () -> cryptopets.rAsVoid(arg1, arg3));
      }

      bAsVoid("EmoteProps", arg1, () -> EmotePropRenderer.AAsVoid(arg1, arg3));
      bAsVoid("Particles", arg1, () -> B.MAsVoid(arg1, arg0.worldState().field_63082.field_63078, arg2, arg3));
      bAsVoid("Trails", arg1, () -> p.RAsVoid(arg1, arg2, arg3));
      bAsVoid("Body Trails", arg1, () -> Z.EAsVoid(arg1, arg3));
      if (!X) {
         bAsVoid("Comets", arg1, () -> ai.iAsVoid(arg1, arg3));
      }

      AmbientParticles ambientparticles = AmbientParticles.CAsAmbientParticles();
      if (ambientparticles != null && ambientparticles.isOperational()) {
         bAsVoid("Ambient Particles", arg1, () -> ambientparticles.OAsB9().AAsVoid(arg1, arg0.worldState().field_63082.field_63078, arg2, arg3));
      }

      JumpFX jumpfx = JumpFX.JAsJumpFX();
      if (jumpfx != null) {
         bAsVoid("JumpFX", arg1, () -> jumpfx.EAsVoid(arg1, arg3));
      }

      KillFX killfx = KillFX.aAsKillFX();
      if (killfx != null) {
         bAsVoid("KillFX", arg1, () -> killfx.CAsVoid(arg1, arg0.matrices(), effectdrawbuffers, arg3));
      }

      BlockOverlay blockoverlay = BlockOverlay.jAsBlockOverlay();
      if (blockoverlay != null) {
         bAsVoid("BlockOverlay", arg1, () -> blockoverlay.zAsVoid(arg1, arg3, arg0.worldState()));
      }

      bAsVoid("HitZone", arg1, () -> AttackRaycast.yAsVoid(arg1, arg3));
      TargetAura targetaura = TargetAura.mAsTargetAura();
      if (targetaura != null) {
         bAsVoid("TargetAura", arg1, () -> targetaura.XAsVoid(arg1, arg2, arg3));
      }

      bAsVoid("GhostEcho", arg1, () -> H.BAsVoid(arg0.matrices(), effectdrawbuffers, arg3));
      LineGlyphs lineglyphs = LineGlyphs.LAsLineGlyphs();
      if (lineglyphs != null) {
         EAsVoid("LineGlyphs", () -> lineglyphs.CAsVoid(arg0.matrices(), effectdrawbuffers, arg0.worldState().field_63082, mb.RAsDouble(), arg3));
      }

      PearlParticles pearlparticles = PearlParticles.iAsPearlParticles();
      if (pearlparticles != null) {
         EAsVoid("PearlParticles", () -> pearlparticles.aAsVoid(arg0.matrices(), effectdrawbuffers, arg0.worldState().field_63082, mb.RAsDouble(), arg3));
      }

      EAsVoid("Shared geometry", effectdrawbuffers::CAsVoid);
   }
}
