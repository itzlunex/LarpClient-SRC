package lol.lunexsolutions.module;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.CosmeticSubmissionHandler;
import lol.lunexsolutions.DragonWingRenderer;
import lol.lunexsolutions.EffectDrawBuffers;
import lol.lunexsolutions.EffectGeometryRenderer;
import lol.lunexsolutions.LunexSolutions;
import lol.lunexsolutions.AutoCloseableResource;
import lol.lunexsolutions.Obf_fb0f88b2;
import lol.lunexsolutions.JDoubleOps;
import lol.lunexsolutions.Obf_258fd3b6;
import lol.lunexsolutions.YListOps;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import net.minecraft.class_10017;
import net.minecraft.class_10034;
import net.minecraft.class_1304;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_4587.class_4665;
import org.joml.Matrix4f;

public final class Wings extends Module {
   public static final String j = "Luminous";
   public static final String h = "Ender Dragon";
   private static Wings l;
   private final BooleanSetting B = this.addSetting(new BooleanSetting("Self", "Show your wings in third person", true));
   private final BooleanSetting n = this.addSetting(new BooleanSetting("Friends", "Show wings on friends", true));
   private final BooleanSetting K = this.addSetting(new BooleanSetting("Others", "Show wings on other players", false));
   private final NumberSetting k = this.addSetting(new NumberSetting("Size", "Wing size", 1.0, 0.75, 1.35, 0.05));
   private final BooleanSetting X = this.addSetting(new BooleanSetting("Custom Colors", "Cycle between your two colors", true));
   private final ColorSetting o = this.addSetting(new ColorSetting("Color 1", "First wing color", -52586));
   private final ColorSetting R = this.addSetting(new ColorSetting("Color 2", "Second wing color", -13461761));
   private final ModeSetting M = this.addSetting(new ModeSetting("Style", "Wing design", "Luminous", "Luminous", "Ender Dragon"));
   private final ColorSetting r = this.addSetting(
      new ColorSetting("Dragon Color", "Tints the Ender Dragon texture; white keeps it vanilla and alpha sets opacity", -1)
   );
   public static final int p = 32;
   private List<Wings.Type_h> G = List.of();
   private List<Wings.Type_v> P = List.of();
   private final IdentityHashMap<Object, YListOps.Type_j> L = new IdentityHashMap<>();
   private class_638 I;
   private class_638 T;
   private DragonWingRenderer.Type_q u;
   private final class_4587 b = new class_4587();
   private final class_4587 C = new class_4587();

   public Wings() {
      super("Wings", "Wear luminous membrane wings or Ender Dragon wings", Category.VISUALS, -1);
      l = this;
      this.X.visibleWhen(() -> this.M.pAsBoolean("Luminous"));
      this.o.visibleWhen(() -> this.M.pAsBoolean("Luminous") && this.X.getValue());
      this.R.visibleWhen(() -> this.M.pAsBoolean("Luminous") && this.X.getValue());
      this.r.visibleWhen(() -> this.M.pAsBoolean("Ender Dragon"));
      this.M.onChanged(arg0 -> ClientLog.GenericVoidOps("Wings", "Style={}", arg0));
   }

   public static Wings tAsWings() {
      return l;
   }

   public List<Setting<?>> tAsList() {
      return List.of(this.B, this.n, this.K);
   }

   public List<Setting<?>> XAsList() {
      return List.of(this.M, this.k, this.X, this.o, this.R, this.r);
   }

   public boolean eAsBoolean() {
      return this.isEnabled() && true ? this.M.pAsBoolean("Ender Dragon") : false;
   }

   public Wings.Type_n PAsWings_Type_n() {
      if (!this.isEnabled() || false) {
         return null;
      } else if (!this.isOperational() || !this.B.getValue()) {
         return null;
      } else if (this.eAsBoolean()) {
         return this.r.getValue() >>> 24 == 0 ? null : new Wings.Type_n(true, this.k.getValue().floatValue(), 0, 0, this.r.getValue());
      } else {
         return new Wings.Type_n(
            false, this.k.getValue().floatValue(), this.X.getValue() ? this.o.getValue() : AutoCloseableResource.w, this.X.getValue() ? this.R.getValue() : AutoCloseableResource.Q, 0
         );
      }
   }

   public static int OAsInt(int arg0, int arg1, double arg2) {
      return Obf_fb0f88b2.xAsInt(arg0, arg1, (Math.sin(arg2 * 2.0) + 1.0) / 2.0);
   }

   public static int DAsInt(int arg0, int arg1, double arg2) {
      return Obf_fb0f88b2.xAsInt(arg0, arg1, (Math.sin(arg2 * 2.0 + 2.1) + 1.0) / 2.0);
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         ClientLog.GenericVoidOps(
            "Wings",
            this.eAsBoolean()
               ? "Ender Dragon wings enabled; vanilla dragon wing parts on the native torso, 48 quads per wearer, 32 nearby previews"
               : "Articulated membrane wings enabled on the native torso; shared bloom, 146 base quads per wearer, 32 nearby previews"
         );
      }
   }

   @Override
   public void onDisable() {
      this.G = List.of();
      this.P = List.of();
      this.I = null;
      this.L.clear();
      this.T = null;
   }

   public void JDoubleOps(float arg1) {
      if (this.isEnabled() && true) {
         this.G = List.of();
         this.P = List.of();
         this.I = null;
         if (this.isOperational() && this.isInGame()) {
            if (this.T != Lunexheadles.field_1687) {
               this.L.clear();
               this.T = Lunexheadles.field_1687;
            }

            MCFriend mcfriend = LunexSolutions.CAsLunexSolutions().mAsF().EAsModule(MCFriend.class);
            ArrayList arraylist = new ArrayList();
            ArrayList arraylist1 = new ArrayList();
            Set set = Collections.newSetFromMap(new IdentityHashMap());
            int i = 0;
            float f = this.k.getValue().floatValue();
            boolean flag = this.eAsBoolean();
            int j = this.r.getValue();
            int k = this.X.getValue() ? this.o.getValue() : AutoCloseableResource.w;
            int l = this.X.getValue() ? this.R.getValue() : AutoCloseableResource.Q;
            int i1 = OAsInt(k, l, JDoubleOps.RDoubleOps());
            int j1 = DAsInt(k, l, JDoubleOps.RDoubleOps());

            for (class_742 class_742 : Lunexheadles.field_1687.method_18456()) {
               if (class_742 == Lunexheadles.field_1724) {
                  if (!this.B.getValue() || Lunexheadles.field_1690.method_31044().method_31034()) {
                     continue;
                  }
               } else {
                  int k1 = mcfriend != null && mcfriend.SAsBoolean(class_742.method_5477().getString()) ? 1 : 0;
                  if (k1 == 0 ? this.n.getValue() : this.K.getValue() || i >= 32) {
                     continue;
                  }
               }

               if (class_742.method_5805()
                  && !class_742.method_5767()
                  && !class_742.method_7325()
                  && !class_742.method_6113()
                  && !class_742.method_5799()
                  && !class_742.method_20448()
                  && !class_742.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833)
                  && !(class_742.method_5858(Lunexheadles.field_1724) > 9216.0)) {
                  if (class_742 != Lunexheadles.field_1724) {
                     i++;
                  }

                  float f3 = Module3DUI.PAsFloat(class_742, class_3532.method_17821(arg1, class_742.field_6220, class_742.field_6283), arg1);
                  float f1 = class_742.field_6012 + arg1;
                  float f2 = class_742.field_42108.method_48570(arg1);
                  class_243 class_243 = class_742.method_30950(arg1);
                  YListOps.Type_j YListOps$type_j = this.L.computeIfAbsent(class_742, arg0 -> new YListOps.Type_j());
                  YListOps$type_j.cAsVoid(f1, class_742.method_18276(), f2, class_742.method_6128(), FAsBoolean(class_742), class_243);
                  set.add(class_742);
                  if (flag) {
                     float f4 = DragonWingRenderer.IAsFloat(YListOps$type_j.YAsFloat(), class_742.method_6128(), class_742.method_6003() + arg1);
                     YListOps$type_j.PlayerActionHandler(DragonWingRenderer.MAsFloat(YListOps$type_j.aAsFloat(), YListOps$type_j.eAsFloat(), YListOps$type_j.vAsFloat(), f4));
                     if (j >>> 24 != 0) {
                        DragonWingRenderer.Type_n dragonwingrenderer$type_n = DragonWingRenderer.NAsMe_Type_n(
                           YListOps$type_j.ZAsFloat() + DragonWingRenderer.XAsFloat(class_742.method_5628()),
                           YListOps$type_j.aAsFloat(),
                           YListOps$type_j.eAsFloat(),
                           YListOps$type_j.vAsFloat(),
                           f4
                        );
                        arraylist1.add(new Wings.Type_v(CosmeticSubmissionHandler.oAsEntityRenderState(class_742, arg1), dragonwingrenderer$type_n, f, j));
                     }
                  } else {
                     class_10017 class_10017 = CosmeticSubmissionHandler.oAsEntityRenderState(class_742, arg1);
                     class_4665 class_4665 = CosmeticSubmissionHandler.JAsMatrixStack_Entry(class_10017, this.C);
                     int l1 = class_10017 instanceof class_10034 class_10034 && class_10034.field_53410 ? 1 : 0;
                     float f5 = class_4665 == null
                        ? YListOps$type_j.YAsFloat()
                        : DragonWingRenderer.IAsFloat(YListOps$type_j.YAsFloat(), class_742.method_6128(), class_742.method_6003() + arg1);
                     YListOps.Type_h YListOps$type_h = YListOps.rAsRo_Type_h(YListOps$type_j.eAsFloat(), f5, class_742.method_6003() + arg1, class_742.method_5695(arg1));
                     YListOps.Type_v YListOps$type_v = YListOps.vAsRo_Type_v(f1, YListOps$type_j.aAsFloat(), YListOps$type_j.eAsFloat(), f5);
                     class_243 class_243x = class_4665 == null ? class_243 : Lunexheadles.field_1773.method_19418().method_71156();
                     Matrix4f matrix4f = class_4665 == null
                        ? YListOps.lAsMatrix4f(YListOps$type_h, f3, f1, YListOps$type_j.aAsFloat(), f, -1)
                        : new Matrix4f(class_4665.method_23761()).mul(YListOps.RAsMatrix4f(YListOps$type_h, f1, YListOps$type_j.aAsFloat(), f, -1, l1 != 0));
                     Matrix4f matrix4f1 = class_4665 == null
                        ? YListOps.lAsMatrix4f(YListOps$type_h, f3, f1, YListOps$type_j.aAsFloat(), f, 1)
                        : new Matrix4f(class_4665.method_23761()).mul(YListOps.RAsMatrix4f(YListOps$type_h, f1, YListOps$type_j.aAsFloat(), f, 1, l1 != 0));
                     arraylist.add(
                        new Wings.Type_h(
                           YListOps.gAsRo_Type_r(class_243x, matrix4f, -1, YListOps$type_v, i1, j1, f), YListOps.gAsRo_Type_r(class_243x, matrix4f1, 1, YListOps$type_v, i1, j1, f)
                        )
                     );
                  }
               }
            }

            this.L.keySet().removeIf(var1x -> !set.contains(var1x));
            this.I = Lunexheadles.field_1687;
            this.G = List.copyOf(arraylist);
            this.P = List.copyOf(arraylist1);
         } else {
            this.L.clear();
            this.T = null;
         }
      }
   }

   private static boolean FAsBoolean(class_1657 arg0) {
      return !arg0.method_24828() && !arg0.method_5765() && !arg0.method_6101() && !arg0.method_6128();
   }

   public boolean sAsBoolean(class_4587 arg1, EffectDrawBuffers arg2) {
      if (this.isEnabled() && true) {
         if (this.isOperational() && this.I == Lunexheadles.field_1687 && !this.P.isEmpty()) {
            if (this.u == null) {
               this.u = DragonWingRenderer.Type_q.XAsMe_Type_q();
               ClientLog.GenericVoidOps("Wings", "Ender Dragon wing parts ready from the vanilla layer definition; texture={}", DragonWingRenderer.C);
            }

            long i = Obf_258fd3b6.RAsLong();
            byte AuraEffectDispatcher = 0;

            for (Wings.Type_v wings$type_v : this.P) {
               class_4665 class_4665 = CosmeticSubmissionHandler.JAsMatrixStack_Entry(wings$type_v.state, arg1);
               if (class_4665 != null) {
                  this.b.method_23760().method_66521(class_4665);
                  this.u.eAsVoid(wings$type_v.angles);
                  int j = wings$type_v.state instanceof class_10034 class_10034 && class_10034.field_53410 ? 1 : 0;
                  this.u
                     .mAsVoid(
                        this.b,
                        arg2.XAsVertexConsumer(DragonWingRenderer.mAsRenderLayer(wings$type_v.color)),
                        wings$type_v.size,
                        j != 0,
                        wings$type_v.state.field_61820,
                        wings$type_v.color
                     );
                  AuraEffectDispatcher = 1;
               }
            }

            Obf_258fd3b6.aAsVoid("Wings Ender Dragon attachment and submission", i);
            return AuraEffectDispatcher != 0;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void dAsVoid(EffectGeometryRenderer arg1, EffectDrawBuffers arg2) {
      if (this.isEnabled() && true && this.isOperational() && this.I == Lunexheadles.field_1687) {
         for (YListOps.Type_x YListOps$type_x : YListOps.Type_x.values()) {
            for (Wings.Type_h wings$type_h : this.G) {
               YListOps.vAsVoid(arg1, wings$type_h.left, YListOps$type_x);
               YListOps.vAsVoid(arg1, wings$type_h.right, YListOps$type_x);
            }

            arg2.EmptyActionMarker();
         }
      }
   }

   public boolean kAsBoolean() {
      return this.isEnabled() && true
         ? this.isOperational() && this.I == Lunexheadles.field_1687 && this.G.stream().anyMatch(arg0 -> YListOps.UAsBoolean(arg0.left))
         : false;
   }

   public void GenericVoidOps(EffectGeometryRenderer arg1, EffectDrawBuffers arg2) {
      if (this.isEnabled() && true && this.kAsBoolean()) {
         for (Wings.Type_h wings$type_h : this.G) {
            YListOps.ChunkRegionHelper(arg1, wings$type_h.left);
            YListOps.ChunkRegionHelper(arg1, wings$type_h.right);
         }

         arg2.EmptyActionMarker();
      }
   }

   private record Type_h(YListOps.Type_r left, YListOps.Type_r right) {
   }

   public record Type_n(boolean dragon, float size, int first, int second, int dragonColor) {
   }

   private record Type_v(class_10017 state, DragonWingRenderer.Type_n angles, float size, int color) {
   }
}
