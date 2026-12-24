package com.larpclient.module;

import com.larpclient.BloomQuality;
import com.larpclient.ClientLog;
import com.larpclient.CosmeticSubmissionHandler;
import com.larpclient.EffectDrawBuffers;
import com.larpclient.EffectGeometryRenderer;
import com.larpclient.HalloweenShockwaveGeometry;
import com.larpclient.PumpkinRenderer;
import com.larpclient.SahurPetRenderer;
import com.larpclient.SharedRenderEffects;
import com.larpclient.CameraProjectionHelper;
import com.larpclient.KillEffectStyle;
import com.larpclient.WorldRenderStateHelper;
import com.larpclient.ShaderOverlayStyle;
import com.larpclient.BipedWalkPose;
import com.larpclient.FontMetricsHelper;
import com.larpclient.ShaderUniformHelper;
import com.larpclient.HighResClock;
import com.larpclient.RenderProfiler;
import com.larpclient.RenderPassHelper;
import com.larpclient.RenderContext;
import com.larpclient.WorldMatrixHelper;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.minecraft.class_10017;
import net.minecraft.class_10042;
import net.minecraft.class_10055;
import net.minecraft.class_12075;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2663;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_4587;
import net.minecraft.class_742;
import net.minecraft.class_7920;
import net.minecraft.class_8143;
import org.joml.Vector3f;

public final class KillFX extends Module {
   public static final int D = 4;
   private static KillFX x;
   private final ModeSetting W = this.addSetting(
      new ModeSetting(
         "Style",
         "Choose a finisher or vary each kill",
         "Random",
         "Random",
         "Execution",
         "Singularity",
         "Soul Pyre",
         "Star of David",
         "Tung Tung",
         "Tung Tung Floss"
      )
   );
   private final ModeSetting F = this.addSetting(
      new ModeSetting("Colors", "Authored palettes, your theme or custom colors", "Style", "Style", "Theme", "Custom")
   );
   private final ColorSetting V = this.addSetting(new ColorSetting("Primary Color", "Main energy color", -10101505));
   private final ColorSetting q = this.addSetting(new ColorSetting("Secondary Color", "Trail and impact color", -32547));
   private final BooleanSetting Z = this.addSetting(new BooleanSetting("Bloom", "Use the shared world bloom pass", true));
   private final BooleanSetting O = this.addSetting(new BooleanSetting("Sound", "Local windup and finishing cues", true));
   private final NumberSetting Q = this.addSetting(new NumberSetting("Volume", "Local sound volume", 0.55, 0.0, 1.0, 0.05));
   private final NumberSetting v = this.addSetting(new NumberSetting("Render Distance", "Maximum distance in blocks", 48.0, 8.0, 64.0, 4.0));
   private final WorldMatrixHelper B = new WorldMatrixHelper();
   private final RenderPassHelper z = new RenderPassHelper();
   private final ArrayList<KillFX.Type_g> L = new ArrayList<>();
   private List<KillFX.Type_e> g = List.of();
   private Object t;
   private Object k;
   private int e = -1;
   private int J = -1;
   private long N;
   private class_243 h;
   private static final RenderStateDataKey<KillFX.Type_a> X = RenderStateDataKey.create(() -> "Larp KillFX confirmed victim");

   public KillFX() {
      super("KillFX", "Play cinematic finishers when a player you damaged dies", Category.VISUALS, -1);
      x = this;
      this.V.visibleWhen(() -> this.F.pAsBoolean("Custom"));
      this.q.visibleWhen(() -> this.F.pAsBoolean("Custom"));
      this.Q.visibleWhen(() -> this.O.getValue());
      this.W.onChanged(arg1 -> {
         this.lAsVoid();
         ClientLog.GAsVoid("KillFX", "Style changed: {}; active finishers cleared", arg1);
      });
   }

   public static KillFX aAsKillFX() {
      return x;
   }

   public List<Setting<?>> lAsList() {
      return List.of(this.W, this.F, this.V, this.q);
   }

   public Setting<?> gAsSetting() {
      return this.W;
   }

   public List<Setting<?>> XAsList() {
      return List.of(this.Z, this.O, this.Q);
   }

   public List<Setting<?>> cAsList() {
      return List.of(this.v);
   }

   public String FAsString() {
      String s = this.W.getValue();

      return switch (s) {
         case "Execution" -> "Lifts the victim into a double helix, slices the body and drops the skinned pieces onto terrain.";
         case "Singularity" -> "Twists the body into a collapsing star vortex, then releases a sharp ring of light.";
         case "Soul Pyre" -> "Burns the skin away in glowing fragments while spiralling soul embers rise from the body.";
         case "Star of David" -> "Lifts the body and turns its six skinned parts into two interlocking triangles facing your view.";
         case "Tung Tung" -> "Summons a towering Tung Tung Sahur, who raises his wooden bat and slams the victim to the ground.";
         case "Tung Tung Floss" -> "Sahur crouches, jumps onto the fallen player and dances the Floss with swinging arms and counter-swaying hips.";
         default -> "Varies between all finishers without repeating the last animation.";
      };
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.lAsVoid();
         ClientLog.GAsVoid("KillFX", "Enabled: {}; server death events only, four detached finishers maximum", this.W.getValue());
      }
   }

   @Override
   public void onDisable() {
      this.lAsVoid();
   }

   public void lAsVoid() {
      this.B.vAsVoid();
      this.L.clear();
      this.g = List.of();
      this.z.SAsVoid();
      this.t = this.k = null;
      this.h = null;
      this.e = -1;
   }

   private boolean XAsBoolean() {
      class_310 class_310 = getMc();
      if (this.TAsBoolean() && class_310.field_1687 != null && class_310.field_1724 != null) {
         if (this.t != class_310.field_1687
            || this.k != class_310.field_1724
            || this.e != BloomQuality.J
            || this.h != null && this.h.method_1025(class_310.field_1724.method_73189()) > 256.0) {
            this.lAsVoid();
            this.t = class_310.field_1687;
            this.k = class_310.field_1724;
            this.e = BloomQuality.J;
         }

         this.h = class_310.field_1724.method_73189();
         return true;
      } else {
         this.lAsVoid();
         return false;
      }
   }

   public void aAsVoid(class_8143 arg1) {
      if (this.isEnabled() && true && this.XAsBoolean()) {
         class_310 class_310 = getMc();
         class_1297 class_1297 = class_310.field_1687.method_8469(arg1.comp_1267());
         if (class_1297 instanceof class_1657 && class_1297 != class_310.field_1724) {
            this.B.SAsVoid(class_1297, arg1.comp_1269() == class_310.field_1724.method_5628(), HighResClock.dAsDouble());
         }
      }
   }

   public void lAsVoid(class_2663 arg1) {
      if (this.isEnabled() && true && this.XAsBoolean()) {
         class_310 class_310 = getMc();
         if (arg1.method_11469(class_310.field_1687) instanceof class_742 class_742 && class_742 != class_310.field_1724) {
            if (arg1.method_11470() == 35) {
               this.B.UAsVoid(class_742);
               this.L.removeIf(var1x -> var1x.E == class_742);
               this.g = this.g.stream().filter(var1x -> var1x.owner.E != class_742).toList();
            } else if (arg1.method_11470() == 3
               && this.B.VAsBoolean(class_742, HighResClock.dAsDouble())
               && !(class_742.method_73189().method_1025(class_310.field_1724.method_73189()) > this.v.getValue() * this.v.getValue())) {
               KillEffectStyle.Type_f az$type_f = Halloween.RAsBoolean() ? KillEffectStyle.Type_f.SOUL_PYRE : this.QAsAz_Type_f();
               int i = az$type_f == KillEffectStyle.Type_f.SOUL_PYRE ? -19633 : (az$type_f == KillEffectStyle.Type_f.SINGULARITY ? -5144321 : -10101505);
               int j = az$type_f == KillEffectStyle.Type_f.SOUL_PYRE ? -8915729 : (az$type_f == KillEffectStyle.Type_f.SINGULARITY ? -8328705 : -32547);
               if (az$type_f == KillEffectStyle.Type_f.STAR_OF_DAVID) {
                  i = -8474625;
                  j = -1444097;
               }

               if (az$type_f == KillEffectStyle.Type_f.TUNG_TUNG || az$type_f == KillEffectStyle.Type_f.TUNG_TUNG_FLOSS) {
                  i = -18594;
                  j = -5188;
               }

               if (this.F.pAsBoolean("Custom")) {
                  i = this.V.getValue();
                  j = this.q.getValue();
               } else if (this.F.pAsBoolean("Theme")) {
                  i = ShaderOverlayStyle.w;
                  j = ShaderOverlayStyle.Q;
               }

               long k = class_742.method_5667().getMostSignificantBits() ^ class_742.method_5667().getLeastSignificantBits() ^ ++this.N;
               double d0 = Halloween.RAsBoolean()
                  ? Math.atan2(class_310.field_1724.method_23317() - class_742.method_23317(), class_310.field_1724.method_23321() - class_742.method_23321())
                  : Math.toRadians(class_742.field_6283);
               KillEffectStyle az = new KillEffectStyle(az$type_f, class_742.method_73189(), d0, HighResClock.dAsDouble(), k, class_742.method_52814().comp_1629() == class_7920.field_41122);
               if (this.L.size() >= 4) {
                  this.L.removeFirst();
               }

               KillFX.Type_g killfx$type_g = new KillFX.Type_g(class_742, az, i, j, this.Z.getValue(), this.O.getValue(), this.Q.getValue());
               killfx$type_g.o = Halloween.RAsBoolean();
               this.L.add(killfx$type_g);
               if (!killfx$type_g.o) {
                  this.EAsVoid(
                     killfx$type_g,
                     az$type_f == com.larpclient.KillEffectStyle.Type_f.SOUL_PYRE
                        ? class_3417.field_15013
                        : (
                           az$type_f == com.larpclient.KillEffectStyle.Type_f.TUNG_TUNG_FLOSS
                              ? class_3417.field_14706
                              : (az$type_f == com.larpclient.KillEffectStyle.Type_f.TUNG_TUNG ? class_3417.field_14649 : class_3417.field_43154)
                        ),
                     0.8F
                  );
               }

               ClientLog.XAsVoid(
                  "KillFX",
                  "Confirmed player death: id={}, style={}, source=recent observed server damage",
                  class_742.method_5628(),
                  killfx$type_g.o ? "Soul Harvest" : az$type_f
               );
            }
         }
      }
   }

   private KillEffectStyle.Type_f QAsAz_Type_f() {
      if (!this.W.pAsBoolean("Random")) {
         String s = this.W.getValue();

         return switch (s) {
            case "Execution" -> KillEffectStyle.Type_f.EXECUTION;
            case "Singularity" -> KillEffectStyle.Type_f.SINGULARITY;
            case "Star of David" -> KillEffectStyle.Type_f.STAR_OF_DAVID;
            case "Tung Tung" -> KillEffectStyle.Type_f.TUNG_TUNG;
            case "Tung Tung Floss" -> KillEffectStyle.Type_f.TUNG_TUNG_FLOSS;
            default -> KillEffectStyle.Type_f.SOUL_PYRE;
         };
      } else {
         int i = KillEffectStyle.Type_f.values().length;
         int j = Math.floorMod(this.N * 31L + Double.doubleToLongBits(HighResClock.dAsDouble()), i);
         if (j == this.J) {
            j = (j + 1) % i;
         }

         this.J = j;
         return KillEffectStyle.Type_f.values()[j];
      }
   }

   public void kAsVoid() {
      if (this.isEnabled() && true && this.XAsBoolean()) {
         class_310 class_310 = getMc();
         double d0 = HighResClock.dAsDouble();
         this.B
            .JAsVoid(d0, var1xx -> var1xx instanceof class_1297 class_1297 && !class_1297.method_31481() && class_1297.method_73183() == class_310.field_1687);
         this.L
            .removeIf(
               arg3 -> (arg3.o ? d0 - arg3.a.U >= 2.2 : arg3.a.uAsBoolean(d0))
                  || arg3.o && !Halloween.RAsBoolean()
                  || !arg3.o && !this.isRuntimeActive()
                  || arg3.v && !arg3.E.method_31481() && arg3.E.method_5805()
            );

         for (KillFX.Type_g killfx$type_g : this.L) {
            killfx$type_g.v = killfx$type_g.v | !killfx$type_g.E.method_5805();
            if (killfx$type_g.o) {
               if (!killfx$type_g.Z && d0 - killfx$type_g.a.U >= 0.78) {
                  killfx$type_g.Z = true;
                  ClientLog.XAsVoid("Halloween", "Pumpkin smash impact: victim={}, age={}s", killfx$type_g.E.method_5628(), d0 - killfx$type_g.a.U);
               }
            } else {
               killfx$type_g.a.bAsVoid(d0, (var1xx, var2x) -> ShaderUniformHelper.AAsLq_Type_l(class_310.field_1687, var1xx, var2x));
               double d1 = killfx$type_g.a.C == KillEffectStyle.Type_f.EXECUTION
                  ? 0.85
                  : (
                     killfx$type_g.a.C == KillEffectStyle.Type_f.SINGULARITY
                        ? 1.9
                        : (
                           killfx$type_g.a.C == KillEffectStyle.Type_f.TUNG_TUNG_FLOSS
                              ? 1.62
                              : (killfx$type_g.a.C == KillEffectStyle.Type_f.TUNG_TUNG ? 1.56 : (killfx$type_g.a.C == KillEffectStyle.Type_f.STAR_OF_DAVID ? 1.85 : 1.25))
                        )
                  );
               if (!killfx$type_g.Z && d0 - killfx$type_g.a.U >= d1) {
                  killfx$type_g.Z = true;
                  this.EAsVoid(
                     killfx$type_g,
                     killfx$type_g.a.C == KillEffectStyle.Type_f.EXECUTION
                        ? (class_3414)class_3417.field_14896.comp_349()
                        : (
                           killfx$type_g.a.C == KillEffectStyle.Type_f.SINGULARITY
                              ? (class_3414)class_3417.field_23117.comp_349()
                              : (
                                 killfx$type_g.a.C == KillEffectStyle.Type_f.TUNG_TUNG_FLOSS
                                    ? class_3417.field_14794
                                    : (
                                       killfx$type_g.a.C == KillEffectStyle.Type_f.TUNG_TUNG
                                          ? class_3417.field_14833
                                          : (killfx$type_g.a.C == KillEffectStyle.Type_f.STAR_OF_DAVID ? class_3417.field_43154 : class_3417.field_19344)
                                    )
                              )
                        ),
                     1.25F
                  );
               }
            }
         }
      }
   }

   private void EAsVoid(KillFX.Type_g arg1, class_3414 arg2, float arg3) {
      if (arg1.C && !(arg1.u <= 0.0) && getMc().field_1687 != null) {
         class_243 class_243 = arg1.a.X;
         float f = (float)arg1.u;
         getMc().field_1687.method_8486(class_243.field_1352, class_243.field_1351, class_243.field_1350, arg2, class_3419.field_15248, f, arg3, false);
      }
   }

   public void pAsVoid(class_12075 arg1) {
      if (this.isEnabled() && true) {
         class_243 class_243 = arg1.field_63078;
         this.g = List.of();
         if (this.XAsBoolean() && !this.L.isEmpty()) {
            Vector3f vector3f = arg1.field_63081.transform(new Vector3f(1.0F, 0.0F, 0.0F));
            Vector3f vector3f1 = arg1.field_63081.transform(new Vector3f(0.0F, 1.0F, 0.0F));
            class_243 class_243x = new class_243(vector3f.x, vector3f.y, vector3f.z);
            class_243 class_243xx = new class_243(vector3f1.x, vector3f1.y, vector3f1.z);
            this.z.sAsVoid();
            ArrayList arraylist = new ArrayList();

            for (KillFX.Type_g killfx$type_g : this.L) {
               if (!(killfx$type_g.a.X.method_1025(class_243) > this.v.getValue() * this.v.getValue())) {
                  if (killfx$type_g.o) {
                     if (Halloween.RAsBoolean()) {
                        double d1 = HighResClock.RAsDouble() - killfx$type_g.a.U;
                        class_243 class_243xxx = killfx$type_g.a.X;
                        if (RenderContext.BAsFrustum() == null
                           || RenderContext.BAsFrustum()
                              .method_23093(
                                 new class_238(
                                    class_243xxx.field_1352 - 3.5,
                                    class_243xxx.field_1351,
                                    class_243xxx.field_1350 - 3.5,
                                    class_243xxx.field_1352 + 3.5,
                                    class_243xxx.field_1351 + 5.6,
                                    class_243xxx.field_1350 + 3.5
                                 )
                              )) {
                           PumpkinRenderer.GAsVoid();
                           if (killfx$type_g.T == null) {
                              if (CosmeticSubmissionHandler.oAsEntityRenderState(killfx$type_g.E, 1.0F) instanceof class_10055 class_10055) {
                                 killfx$type_g.T = class_10055;
                              } else {
                                 ClientLog.hAsVoid("Halloween", "Victim skin unavailable; keeping native corpse while the intact pumpkin and wave render", null);
                              }
                           }

                           KillEffectStyle.Type_x[] aaz$type_x1 = killfx$type_g.T == null ? null : HalloweenShockwaveGeometry.wAsAz_xArray(killfx$type_g.a, d1);
                           arraylist.add(
                              new KillFX.Type_e(
                                 killfx$type_g,
                                 killfx$type_g.T,
                                 aaz$type_x1,
                                 d1,
                                 class_243,
                                 null,
                                 null,
                                 null,
                                 HalloweenShockwaveGeometry.uAsWn_Type_k(class_243xxx, killfx$type_g.a.M, d1, Halloween.HAsHalloween().fAsM7()),
                                 this.e
                              )
                           );
                        }
                     }
                  } else {
                     if (killfx$type_g.T == null) {
                        if (!(CosmeticSubmissionHandler.oAsEntityRenderState(killfx$type_g.E, 1.0F) instanceof class_10055 class_10055)) {
                           ClientLog.hAsVoid("KillFX", "Native avatar snapshot unavailable; leaving original corpse visible", null);
                           continue;
                        }

                        killfx$type_g.T = class_10055;
                     }

                     double d0 = Math.max(0.0, HighResClock.RAsDouble() - killfx$type_g.a.U);
                     CameraProjectionHelper.Type_z aa$type_z = killfx$type_g.a.C == KillEffectStyle.Type_f.STAR_OF_DAVID
                        ? CameraProjectionHelper.iAsAa_Type_z(CameraProjectionHelper.IAsVec3d(killfx$type_g.a, d0), class_243, class_243x, class_243xx)
                        : CameraProjectionHelper.a;
                     KillEffectStyle.Type_x[] aaz$type_x = new KillEffectStyle.Type_x[6];

                     for (int i = 0; i < aaz$type_x.length; i++) {
                        aaz$type_x[i] = killfx$type_g.a.JAsAz_Type_x(i, d0, HighResClock.LAsFloat(), aa$type_z);
                     }

                     FontMetricsHelper.Type_z dj$type_z = null;
                     BipedWalkPose.Type_g d$type_g = null;
                     if (killfx$type_g.a.C == KillEffectStyle.Type_f.TUNG_TUNG) {
                        SahurPetRenderer.OAsVoid();
                        if (killfx$type_g.d == null) {
                           killfx$type_g.d = new FontMetricsHelper(SahurPetRenderer.TAsAo_Type_u());
                           ClientLog.XAsVoid("KillFX", "Tung Tung ready: shared Sahur mesh, height={} blocks, articulated bat strike at {}s", 3.6, 1.56);
                        }

                        dj$type_z = killfx$type_g.d.oAsDj_Type_z(killfx$type_g.a, d0, class_243);
                     }

                     if (killfx$type_g.a.C == KillEffectStyle.Type_f.TUNG_TUNG_FLOSS) {
                        SahurPetRenderer.OAsVoid();
                        if (killfx$type_g.c == null) {
                           killfx$type_g.c = new BipedWalkPose(SahurPetRenderer.TAsAo_Type_u());
                           ClientLog.XAsVoid("KillFX", "Tung Tung Floss ready: articulated jump, landing at {}s, four Floss cycles, expiry={}s", 1.62, 7.5);
                        }

                        d$type_g = killfx$type_g.c.NAsD_Type_g(killfx$type_g.a, d0, class_243);
                     }

                     arraylist.add(new KillFX.Type_e(killfx$type_g, killfx$type_g.T, aaz$type_x, d0, class_243, aa$type_z, dj$type_z, d$type_g, null, this.e));
                  }
               }
            }

            this.g = List.copyOf(arraylist);
         }
      }
   }

   public void LAsVoid(class_1297 arg1, class_10017 arg2) {
      if (this.isEnabled() && true && this.TAsBoolean() && arg1.method_73183() == this.t) {
         for (KillFX.Type_g killfx$type_g : this.L) {
            if (killfx$type_g.E == arg1) {
               /* setData disabled */
               return;
            }
         }
      }
   }

   public boolean uAsBoolean(class_10017 arg1) {
      if (!this.isEnabled() || false) {
         return false;
      } else if (this.TAsBoolean() && SharedRenderEffects.RAsBoolean() && SharedRenderEffects.ZAsBoolean("KillFX") && !CosmeticSubmissionHandler.bAsBoolean()) {
         KillFX.Type_a killfx$type_a = ((KillFX.Type_a)null);
         if (killfx$type_a != null && killfx$type_a.world == getMc().field_1687 && killfx$type_a.generation == BloomQuality.J) {
            for (KillFX.Type_e killfx$type_e : this.g) {
               if (killfx$type_e.skin != null
                  && killfx$type_e.parts != null
                  && killfx$type_e.owner.E == killfx$type_a.victim
                  && this.L.contains(killfx$type_e.owner)
                  && killfx$type_e.generation == killfx$type_a.generation
                  && (killfx$type_e.age < 0.25 || arg1 instanceof class_10042 class_10042 && class_10042.field_53449 > 0.0F)) {
                  return true;
               }
            }

            return false;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean TAsBoolean() {
      return this.isRuntimeActive() || Halloween.RAsBoolean();
   }

   public boolean oAsBoolean() {
      return this.isEnabled() && true
         ? this.TAsBoolean()
            && this.g
               .stream()
               .anyMatch(arg0 -> arg0.soul != null ? arg0.soul.pumpkin() != null && Halloween.HAsHalloween().fAsM7().dAsBoolean() : arg0.owner.B)
         : false;
   }

   public void CAsVoid(EffectGeometryRenderer arg1, class_4587 arg2, EffectDrawBuffers arg3, boolean arg4) {
      if (this.isEnabled() && true && this.TAsBoolean()) {
         long i = RenderProfiler.RAsLong();

         try {
            for (KillFX.Type_e killfx$type_e : this.g) {
               if (killfx$type_e.soul != null) {
                  if (Halloween.RAsBoolean() && killfx$type_e.generation == BloomQuality.J && (!arg4 || Halloween.HAsHalloween().fAsM7().dAsBoolean())) {
                     if (!arg4 && killfx$type_e.skin != null && killfx$type_e.parts != null) {
                        this.z.MAsVoid(killfx$type_e.skin, killfx$type_e.owner.a, killfx$type_e.parts, killfx$type_e.camera, arg2, arg3, -1, false);
                     }

                     HalloweenShockwaveGeometry.NAsVoid(arg1, arg2, arg3, killfx$type_e.soul, killfx$type_e.camera, arg4);
                  }
               } else if (killfx$type_e.generation == BloomQuality.J && (!arg4 || killfx$type_e.owner.B)) {
                  this.z.MAsVoid(killfx$type_e.skin, killfx$type_e.owner.a, killfx$type_e.parts, killfx$type_e.camera, arg2, arg3, killfx$type_e.owner.J, arg4);
                  if (!arg4 && killfx$type_e.strike != null) {
                     SahurPetRenderer.QAsVoid(
                        arg2,
                        arg3,
                        killfx$type_e.strike.transform(),
                        killfx$type_e.strike.vertices(),
                        killfx$type_e.strike.colors(),
                        killfx$type_e.strike.opacity()
                     );
                  }

                  if (!arg4 && killfx$type_e.floss != null) {
                     SahurPetRenderer.QAsVoid(
                        arg2,
                        arg3,
                        killfx$type_e.floss.transform(),
                        killfx$type_e.floss.vertices(),
                        killfx$type_e.floss.colors(),
                        killfx$type_e.floss.opacity()
                     );
                  }

                  WorldRenderStateHelper.yAsVoid(
                     arg1,
                     killfx$type_e.owner.a,
                     killfx$type_e.parts,
                     killfx$type_e.age,
                     killfx$type_e.owner.J,
                     killfx$type_e.owner.I,
                     arg4,
                     killfx$type_e.starPlane,
                     killfx$type_e.strike,
                     killfx$type_e.floss
                  );
               }
            }
         } finally {
            RenderProfiler.aAsVoid("KillFX", i);
         }
      }
   }

   private record Type_a(Object victim, Object world, int generation) {
   }

   private record Type_e(
      KillFX.Type_g owner,
      class_10055 skin,
      KillEffectStyle.Type_x[] parts,
      double age,
      class_243 camera,
      CameraProjectionHelper.Type_z starPlane,
      FontMetricsHelper.Type_z strike,
      BipedWalkPose.Type_g floss,
      HalloweenShockwaveGeometry.Type_k soul,
      int generation
   ) {
   }

   private static final class Type_g {
      final class_742 E;
      final KillEffectStyle a;
      final int J;
      final int I;
      final boolean B;
      final boolean C;
      final double u;
      class_10055 T;
      FontMetricsHelper d;
      BipedWalkPose c;
      boolean Z;
      boolean v;
      boolean o;

      Type_g(class_742 arg1, KillEffectStyle arg2, int arg3, int arg4, boolean arg5, boolean arg6, double arg7) {
         this.E = arg1;
         this.a = arg2;
         this.J = arg3;
         this.I = arg4;
         this.B = arg5;
         this.C = arg6;
         this.u = arg7;
      }
   }
}
