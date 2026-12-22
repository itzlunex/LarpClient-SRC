package lol.lunexsolutions.module;

import lol.lunexsolutions.BloomQuality;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.CosmeticSubmissionHandler;
import lol.lunexsolutions.EffectDrawBuffers;
import lol.lunexsolutions.EffectGeometryRenderer;
import lol.lunexsolutions.HalloweenShockwaveGeometry;
import lol.lunexsolutions.PumpkinRenderer;
import lol.lunexsolutions.SahurPetRenderer;
import lol.lunexsolutions.SharedRenderEffects;
import lol.lunexsolutions.MathUtils3d;
import lol.lunexsolutions.Az;
import lol.lunexsolutions.AuraEffectDispatcher;
import lol.lunexsolutions.AutoCloseableResource;
import lol.lunexsolutions.PetParticleEmitter;
import lol.lunexsolutions.Dj;
import lol.lunexsolutions.BlockRaycastHelper;
import lol.lunexsolutions.JDoubleOps;
import lol.lunexsolutions.Obf_258fd3b6;
import lol.lunexsolutions.RenderSelfStage;
import lol.lunexsolutions.XVoidOps;
import lol.lunexsolutions.SVoid5Ops;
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
   private final SVoid5Ops B = new SVoid5Ops();
   private final RenderSelfStage z = new RenderSelfStage();
   private final ArrayList<KillFX.Type_g> L = new ArrayList<>();
   private List<KillFX.Type_e> g = List.of();
   private Object t;
   private Object k;
   private int e = -1;
   private int J = -1;
   private long N;
   private class_243 h;
   private static final RenderStateDataKey<KillFX.Type_a> X = RenderStateDataKey.create(() -> "lunex KillFX confirmed victim");

   public KillFX() {
      super("KillFX", "Play cinematic finishers when a player you damaged dies", Category.VISUALS, -1);
      x = this;
      this.V.visibleWhen(() -> this.F.pAsBoolean("Custom"));
      this.q.visibleWhen(() -> this.F.pAsBoolean("Custom"));
      this.Q.visibleWhen(() -> this.O.getValue());
      this.W.onChanged(arg1 -> {
         this.lAsVoid();
         ClientLog.GenericVoidOps("KillFX", "Style changed: {}; active finishers cleared", arg1);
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
         ClientLog.GenericVoidOps("KillFX", "Enabled: {}; server death events only, four detached finishers maximum", this.W.getValue());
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
      this.z.TextStyleHelper();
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
            this.B.TextStyleHelper(class_1297, arg1.comp_1269() == class_310.field_1724.method_5628(), JDoubleOps.dAsDouble());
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
               && this.B.VAsBoolean(class_742, JDoubleOps.dAsDouble())
               && !(class_742.method_73189().method_1025(class_310.field_1724.method_73189()) > this.v.getValue() * this.v.getValue())) {
               Az.Type_f Az$type_f = Halloween.RAsBoolean() ? Az.Type_f.SOUL_PYRE : this.QAsAz_Type_f();
               int i = Az$type_f == Az.Type_f.SOUL_PYRE ? -19633 : (Az$type_f == Az.Type_f.SINGULARITY ? -5144321 : -10101505);
               int j = Az$type_f == Az.Type_f.SOUL_PYRE ? -8915729 : (Az$type_f == Az.Type_f.SINGULARITY ? -8328705 : -32547);
               if (Az$type_f == Az.Type_f.STAR_OF_DAVID) {
                  i = -8474625;
                  j = -1444097;
               }

               if (Az$type_f == Az.Type_f.TUNG_TUNG || Az$type_f == Az.Type_f.TUNG_TUNG_FLOSS) {
                  i = -18594;
                  j = -5188;
               }

               if (this.F.pAsBoolean("Custom")) {
                  i = this.V.getValue();
                  j = this.q.getValue();
               } else if (this.F.pAsBoolean("Theme")) {
                  i = AutoCloseableResource.w;
                  j = AutoCloseableResource.Q;
               }

               long k = class_742.method_5667().getMostSignificantBits() ^ class_742.method_5667().getLeastSignificantBits() ^ ++this.N;
               double d0 = Halloween.RAsBoolean()
                  ? Math.atan2(class_310.field_1724.method_23317() - class_742.method_23317(), class_310.field_1724.method_23321() - class_742.method_23321())
                  : Math.toRadians(class_742.field_6283);
               KillFX Az = new KillFX(Az$type_f, class_742.method_73189(), d0, JDoubleOps.dAsDouble(), k, class_742.method_52814().comp_1629() == class_7920.field_41122);
               if (this.L.size() >= 4) {
                  this.L.removeFirst();
               }

               KillFX.Type_g killfx$type_g = new KillFX.Type_g(class_742, Az, i, j, this.Z.getValue(), this.O.getValue(), this.Q.getValue());
               killfx$type_g.o = Halloween.RAsBoolean();
               this.L.add(killfx$type_g);
               if (!killfx$type_g.o) {
                  this.EAsVoid(
                     killfx$type_g,
                     Az$type_f == lol.lunexsolutions.Az.Type_f.SOUL_PYRE
                        ? class_3417.field_15013
                        : (
                           Az$type_f == lol.lunexsolutions.Az.Type_f.TUNG_TUNG_FLOSS
                              ? class_3417.field_14706
                              : (Az$type_f == lol.lunexsolutions.Az.Type_f.TUNG_TUNG ? class_3417.field_14649 : class_3417.field_43154)
                        ),
                     0.8F
                  );
               }

               ClientLog.XVoidOps(
                  "KillFX",
                  "Confirmed player death: id={}, style={}, source=recent observed server damage",
                  class_742.method_5628(),
                  killfx$type_g.o ? "Soul Harvest" : Az$type_f
               );
            }
         }
      }
   }

   private Az.Type_f QAsAz_Type_f() {
      if (!this.W.pAsBoolean("Random")) {
         String s = this.W.getValue();

         return switch (s) {
            case "Execution" -> Az.Type_f.EXECUTION;
            case "Singularity" -> Az.Type_f.SINGULARITY;
            case "Star of David" -> Az.Type_f.STAR_OF_DAVID;
            case "Tung Tung" -> Az.Type_f.TUNG_TUNG;
            case "Tung Tung Floss" -> Az.Type_f.TUNG_TUNG_FLOSS;
            default -> Az.Type_f.SOUL_PYRE;
         };
      } else {
         int i = Az.Type_f.values().length;
         int j = Math.floorMod(this.N * 31L + Double.doubleToLongBits(JDoubleOps.dAsDouble()), i);
         if (j == this.J) {
            j = (j + 1) % i;
         }

         this.J = j;
         return Az.Type_f.values()[j];
      }
   }

   public void kAsVoid() {
      if (this.isEnabled() && true && this.XAsBoolean()) {
         class_310 class_310 = getMc();
         double d0 = JDoubleOps.dAsDouble();
         this.B
            .JDoubleOps(d0, var1xx -> var1xx instanceof class_1297 class_1297 && !class_1297.method_31481() && class_1297.method_73183() == class_310.field_1687);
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
                  ClientLog.XVoidOps("Halloween", "Pumpkin smash impact: victim={}, age={}s", killfx$type_g.E.method_5628(), d0 - killfx$type_g.a.U);
               }
            } else {
               killfx$type_g.a.bAsVoid(d0, (var1xx, var2x) -> BlockRaycastHelper.AAsLq_Type_l(class_310.field_1687, var1xx, var2x));
               double PDoubleOps = killfx$type_g.a.C == Az.Type_f.EXECUTION
                  ? 0.85
                  : (
                     killfx$type_g.a.C == Az.Type_f.SINGULARITY
                        ? 1.9
                        : (
                           killfx$type_g.a.C == Az.Type_f.TUNG_TUNG_FLOSS
                              ? 1.62
                              : (killfx$type_g.a.C == Az.Type_f.TUNG_TUNG ? 1.56 : (killfx$type_g.a.C == Az.Type_f.STAR_OF_DAVID ? 1.85 : 1.25))
                        )
                  );
               if (!killfx$type_g.Z && d0 - killfx$type_g.a.U >= PDoubleOps) {
                  killfx$type_g.Z = true;
                  this.EAsVoid(
                     killfx$type_g,
                     killfx$type_g.a.C == Az.Type_f.EXECUTION
                        ? (class_3414)class_3417.field_14896.comp_349()
                        : (
                           killfx$type_g.a.C == Az.Type_f.SINGULARITY
                              ? (class_3414)class_3417.field_23117.comp_349()
                              : (
                                 killfx$type_g.a.C == Az.Type_f.TUNG_TUNG_FLOSS
                                    ? class_3417.field_14794
                                    : (
                                       killfx$type_g.a.C == Az.Type_f.TUNG_TUNG
                                          ? class_3417.field_14833
                                          : (killfx$type_g.a.C == Az.Type_f.STAR_OF_DAVID ? class_3417.field_43154 : class_3417.field_19344)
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
                        double PDoubleOps = JDoubleOps.RDoubleOps() - killfx$type_g.a.U;
                        class_243 class_243xxx = killfx$type_g.a.X;
                        if (XVoidOps.BAsFrustum() == null
                           || XVoidOps.BAsFrustum()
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
                           PumpkinRenderer.GenericVoidOps();
                           if (killfx$type_g.T == null) {
                              if (CosmeticSubmissionHandler.oAsEntityRenderState(killfx$type_g.E, 1.0F) instanceof class_10055 class_10055) {
                                 killfx$type_g.T = class_10055;
                              } else {
                                 ClientLog.hAsVoid("Halloween", "Victim skin unavailable; keeping native corpse while the intact pumpkin and wave render", null);
                              }
                           }

                           Az.Type_x[] aaz$type_x1 = killfx$type_g.T == null ? null : HalloweenShockwaveGeometry.wAsAz_xArray(killfx$type_g.a, PDoubleOps);
                           arraylist.add(
                              new KillFX.Type_e(
                                 killfx$type_g,
                                 killfx$type_g.T,
                                 aaz$type_x1,
                                 PDoubleOps,
                                 class_243,
                                 null,
                                 null,
                                 null,
                                 HalloweenShockwaveGeometry.uAsWn_Type_k(class_243xxx, killfx$type_g.a.M, PDoubleOps, Halloween.HAsHalloween().fAsM7()),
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

                     double d0 = Math.max(0.0, JDoubleOps.RDoubleOps() - killfx$type_g.a.U);
                     MathUtils3d.Type_z MathUtils3d$type_z = killfx$type_g.a.C == Az.Type_f.STAR_OF_DAVID
                        ? MathUtils3d.iAsAa_Type_z(MathUtils3d.IAsVec3d(killfx$type_g.a, d0), class_243, class_243x, class_243xx)
                        : MathUtils3d.a;
                     Az.Type_x[] aaz$type_x = new Az.Type_x[6];

                     for (int i = 0; i < aaz$type_x.length; i++) {
                        aaz$type_x[i] = killfx$type_g.a.JAsAz_Type_x(i, d0, JDoubleOps.LAsFloat(), MathUtils3d$type_z);
                     }

                     Az.Type_z Dj$type_z = null;
                     PetParticleEmitter.Type_g d$type_g = null;
                     if (killfx$type_g.a.C == Az.Type_f.TUNG_TUNG) {
                        SahurPetRenderer.PlayerActionHandler();
                        if (killfx$type_g.d == null) {
                           killfx$type_g.d = new KillFX(SahurPetRenderer.TAsAo_Type_u());
                           ClientLog.XVoidOps("KillFX", "Tung Tung ready: shared Sahur mesh, height={} blocks, articulated bat strike AtEStateHelper {}s", 3.6, 1.56);
                        }

                        Dj$type_z = killfx$type_g.d.oAsDj_Type_z(killfx$type_g.a, d0, class_243);
                     }

                     if (killfx$type_g.a.C == Az.Type_f.TUNG_TUNG_FLOSS) {
                        SahurPetRenderer.PlayerActionHandler();
                        if (killfx$type_g.c == null) {
                           killfx$type_g.c = new PetParticleEmitter(SahurPetRenderer.TAsAo_Type_u());
                           ClientLog.XVoidOps("KillFX", "Tung Tung Floss ready: articulated jump, landing AtEStateHelper {}s, four Floss cycles, expiry={}s", 1.62, 7.5);
                        }

                        d$type_g = killfx$type_g.c.NAsD_Type_g(killfx$type_g.a, d0, class_243);
                     }

                     arraylist.add(new KillFX.Type_e(killfx$type_g, killfx$type_g.T, aaz$type_x, d0, class_243, MathUtils3d$type_z, Dj$type_z, d$type_g, null, this.e));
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
               arg2.setData(X, new KillFX.Type_a(arg1, this.t, this.e));
               return;
            }
         }
      }
   }

   public boolean uAsBoolean(class_10017 arg1) {
      if (!this.isEnabled() || false) {
         return false;
      } else if (this.TAsBoolean() && SharedRenderEffects.RAsBoolean() && SharedRenderEffects.ZAsBoolean("KillFX") && !CosmeticSubmissionHandler.bAsBoolean()) {
         KillFX.Type_a killfx$type_a = (KillFX.Type_a)arg1.getData(X);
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

   public void EmptyActionMarker(EffectGeometryRenderer arg1, class_4587 arg2, EffectDrawBuffers arg3, boolean arg4) {
      if (this.isEnabled() && true && this.TAsBoolean()) {
         long i = Obf_258fd3b6.RAsLong();

         try {
            for (KillFX.Type_e killfx$type_e : this.g) {
               if (killfx$type_e.soul != null) {
                  if (Halloween.RAsBoolean() && killfx$type_e.generation == BloomQuality.J && (!arg4 || Halloween.HAsHalloween().fAsM7().dAsBoolean())) {
                     if (!arg4 && killfx$type_e.skin != null && killfx$type_e.parts != null) {
                        this.z.ChunkRegionHelper(killfx$type_e.skin, killfx$type_e.owner.a, killfx$type_e.parts, killfx$type_e.camera, arg2, arg3, -1, false);
                     }

                     HalloweenShockwaveGeometry.NAsVoid(arg1, arg2, arg3, killfx$type_e.soul, killfx$type_e.camera, arg4);
                  }
               } else if (killfx$type_e.generation == BloomQuality.J && (!arg4 || killfx$type_e.owner.B)) {
                  this.z.ChunkRegionHelper(killfx$type_e.skin, killfx$type_e.owner.a, killfx$type_e.parts, killfx$type_e.camera, arg2, arg3, killfx$type_e.owner.J, arg4);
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

                  AuraEffectDispatcher.yAsVoid(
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
            Obf_258fd3b6.aAsVoid("KillFX", i);
         }
      }
   }

   private record Type_a(Object victim, Object world, int generation) {
   }

   private record Type_e(
      KillFX.Type_g owner,
      class_10055 skin,
      Az.Type_x[] parts,
      double age,
      class_243 camera,
      MathUtils3d.Type_z starPlane,
      Az.Type_z strike,
      PetParticleEmitter.Type_g floss,
      HalloweenShockwaveGeometry.Type_k soul,
      int generation
   ) {
   }

   private static final class Type_g {
      final class_742 E;
      final KillFX a;
      final int J;
      final int I;
      final boolean B;
      final boolean C;
      final double u;
      class_10055 T;
      KillFX d;
      d c;
      boolean Z;
      boolean v;
      boolean o;

      Type_g(class_742 arg1, KillFX arg2, int arg3, int arg4, boolean arg5, boolean arg6, double arg7) {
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
