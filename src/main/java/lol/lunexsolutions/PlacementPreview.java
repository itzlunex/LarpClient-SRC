package lol.lunexsolutions;

import lol.lunexsolutions.module.BooleanSetting;
import lol.lunexsolutions.module.ColorSetting;
import lol.lunexsolutions.module.ModeSetting;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.NumberSetting;
import lol.lunexsolutions.module.Setting;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldExtractionContext;
import net.minecraft.class_11658;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_259;
import net.minecraft.class_310;

public final class PlacementPreview {
   private static final Dz j = Dz.build(class_259.method_1077());
   private final Module x;
   private final BooleanSetting z = new BooleanSetting("Highlight", "Show the next placement with a soft block outline", true);
   private final ModeSetting S = new ModeSetting("Highlight Color Mode", "Follow your theme or choose a custom color", "Theme", "Theme", "Custom");
   private final ColorSetting f;
   private final NumberSetting C;
   private final NumberSetting E;
   private final BooleanSetting Z;
   private final NumberSetting g;
   private final NumberSetting d;
   private final NumberSetting s;
   private final NumberSetting b;
   private final List<Setting<?>> I;
   private final BlockPosListUtils B;
   private final RenderStateDataKey<PlacementPreview.Type_f> A;
   private class_2338 l;
   private Object a;
   private Object O;
   private Object r;
   private Object H;
   private int L;
   private int w;
   private class_243 M;

   public PlacementPreview(Module arg1, Consumer<Setting<?>> arg2) {
      this(arg1, arg2, -1.0, -1.0);
   }

   public PlacementPreview(Module arg1, Consumer<Setting<?>> arg2, double arg3, double arg5) {
      this.f = new ColorSetting("Highlight Color", "Custom placement highlight color", AutoCloseableResource.w);
      this.C = hAsNumberSetting("Highlight Opacity", "Outline visibility", 0.85, 0.1, 1.0, 0.05);
      this.E = new NumberSetting("Highlight Thickness", "Outline width in blocks", 0.015, 0.005, 0.04, 0.005) {
         @Override
         public String getValueAsString() {
            return String.format(Locale.ROOT, "%.3f", this.getValue());
         }
      };
      this.Z = new BooleanSetting("Highlight Fill", "Subtle tint inside the placement box", true);
      this.g = hAsNumberSetting("Highlight Fill Opacity", "Keep the scene visible through the fill", 0.08, 0.01, 0.3, 0.01);
      this.d = hAsNumberSetting("Highlight Glow", "Soft edge halo and shared quality-controlled bloom", 0.65, 0.0, 1.5, 0.05);
      this.B = new BlockPosListUtils();
      this.w = -1;
      this.x = arg1;
      this.s = arg3 < 0.0 ? null : kAsNumberSetting("Highlight Hold", "Seconds to retain the previous placement box", arg3, 0.0, 3.0);
      this.b = arg5 < 0.0 ? null : kAsNumberSetting("Highlight Fade", "Seconds for the previous box to fade out", arg5, 0.1, 2.0);
      ArrayList arraylist = new ArrayList<>(List.of(this.z, this.S, this.f, this.C, this.E, this.Z, this.g, this.d));
      if (this.s != null) {
         arraylist.add(this.s);
         arraylist.add(this.b);
      }

      this.I = List.copyOf(arraylist);
      this.A = RenderStateDataKey.create(() -> arg1.getName() + " placement highlight");
      this.I.forEach(arg2);

      for (Setting setting : this.I) {
         if (setting != this.z) {
            setting.visibleWhen(this.z::getValue);
         }
      }

      this.f.visibleWhen(() -> this.z.getValue() && this.S.pAsBoolean("Custom"));
      this.g.visibleWhen(() -> this.z.getValue() && this.Z.getValue());
      this.z.onChanged(var1x -> this.rAsVoid());
   }

   public boolean dAsBoolean() {
      return this.z.getValue();
   }

   public String tAsString() {
      return this.x.getName() + " highlight";
   }

   public List<Setting<?>> BAsList() {
      return this.I;
   }

   public void mAsVoid(class_2338 arg1) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      this.l = this.z.getValue() && arg1 != null ? arg1.method_10062() : null;
      this.a = class_310.field_1687;
      this.O = class_310.field_1724;
      this.L = class_310.field_1724 == null ? 0 : class_310.field_1724.field_6012;
   }

   public void rAsVoid() {
      this.l = null;
      this.a = this.O = this.r = this.H = null;
      this.M = null;
      this.B.gAsVoid();
   }

   public void TextStyleHelper() {
      this.rAsVoid();
      ClientLog.GenericVoidOps(
         this.x.getName(),
         "Placement highlight {}; theme/custom color, world-fixed fades, shared depth-tested glow",
         this.z.getValue() ? "enabled" : "disabled"
      );
   }

   public void AAsVoid(WorldExtractionContext arg1) {
      class_11658 class_11658 = arg1.worldState();
      class_11658.setData(this.A, null);
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (this.x.isRuntimeActive()
         && this.z.getValue()
         && class_310.field_1724 != null
         && class_310.field_1724.method_5805()
         && class_310.field_1755 == null
         && !class_310.field_1690.field_1842
         && class_310.method_1569()) {
         class_243 class_243 = arg1.camera().method_71156();
         int i = this.M != null && this.M.method_1022(class_243) > 8.0 ? 1 : 0;
         if (this.r != arg1.world() || this.H != class_310.field_1724 || this.w != BloomQuality.J || i != 0) {
            this.B.gAsVoid();
            if (i != 0) {
               this.l = null;
            }

            this.r = arg1.world();
            this.H = class_310.field_1724;
            this.w = BloomQuality.J;
         }

         this.M = class_243;
         class_2338 class_2338 = BlockPlacementController.rAsBoolean(
               this.a, class_310.field_1687, this.O, class_310.field_1724, this.L, class_310.field_1724.field_6012
            )
            ? this.l
            : null;
         List list = this.B.ZAsList(class_2338, JDoubleOps.RDoubleOps(), this.s == null ? 0.06 : this.s.getValue(), this.b == null ? 0.18 : this.b.getValue());
         if (!list.isEmpty()) {
            class_11658.setData(
               this.A,
               new PlacementPreview.Type_f(
                  list,
                  this.S.pAsBoolean("Theme") ? AutoCloseableResource.w : this.f.getValue(),
                  this.C.getValue(),
                  this.E.getValue(),
                  this.Z.getValue() ? this.g.getValue() : 0.0,
                  this.d.getValue()
               )
            );
         }
      } else {
         this.rAsVoid();
      }
   }

   private PlacementPreview.Type_f aAsA3_Type_f(class_11658 arg1) {
      return (PlacementPreview.Type_f)arg1.getData(this.A);
   }

   public boolean EAsBoolean(class_11658 arg1) {
      PlacementPreview.Type_f placementpreview$type_f = this.aAsA3_Type_f(arg1);
      return this.x.isRuntimeActive() && this.z.getValue() && placementpreview$type_f != null && placementpreview$type_f.glow > 0.0;
   }

   public void gAsVoid(EffectGeometryRenderer arg1, boolean arg2, class_11658 arg3) {
      PlacementPreview.Type_f placementpreview$type_f = this.aAsA3_Type_f(arg3);
      if (this.x.isRuntimeActive() && this.z.getValue() && placementpreview$type_f != null && (!arg2 || !(placementpreview$type_f.glow <= 0.0))) {
         long i = Obf_258fd3b6.RAsLong();

         for (BlockPosListUtils.Type_s BlockPosListUtils$type_s : placementpreview$type_f.boxes) {
            BoxAxisProject.lAsVoid(
               arg1,
               arg2,
               j,
               new class_238(BlockPosListUtils$type_s.pos()).method_1014(0.002),
               BlockPosListUtils$type_s.alpha(),
               placementpreview$type_f.color,
               placementpreview$type_f.opacity,
               placementpreview$type_f.width,
               placementpreview$type_f.fillOpacity,
               placementpreview$type_f.glow
            );
         }

         Obf_258fd3b6.aAsVoid(this.x.getName() + (arg2 ? " highlight glow" : " highlight base"), i);
      }
   }

   private static NumberSetting kAsNumberSetting(String arg0, String arg1, double arg2, double arg4, double arg6) {
      return new NumberSetting(arg0, arg1, arg2, arg4, arg6, 0.05) {
         @Override
         public String getValueAsString() {
            return this.getEditValueAsString() + " s";
         }
      };
   }

   private static NumberSetting hAsNumberSetting(String arg0, String arg1, double arg2, double arg4, double arg6, double arg8) {
      return new NumberSetting(arg0, arg1, arg2, arg4, arg6, arg8) {
         @Override
         public String getValueAsString() {
            return this.getEditValueAsString() + "%";
         }

         @Override
         public String getEditValueAsString() {
            return Long.toString(Math.round(this.getValue() * 100.0));
         }

         @Override
         public void setFromEditString(String arg1) {
            this.setClampedValue(Double.parseDouble(arg1) / 100.0);
         }
      };
   }

   public interface Type_e {
      PlacementPreview placementHighlight();
   }

   private record Type_f(List<BlockPosListUtils.Type_s> boxes, int color, double opacity, double width, double fillOpacity, double glow) {
   }
}
