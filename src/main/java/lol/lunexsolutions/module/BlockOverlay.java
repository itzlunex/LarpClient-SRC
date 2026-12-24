package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.BloomQuality;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.EffectGeometryRenderer;
import lol.lunexsolutions.SharedRenderEffects;
import lol.lunexsolutions.bd;
import lol.lunexsolutions.dz;
import lol.lunexsolutions.mb;
import lol.lunexsolutions.op;
import lol.lunexsolutions.rh;
import lol.lunexsolutions.xz;
import java.util.List;
import java.util.Locale;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldExtractionContext;
import net.minecraft.class_11658;
import net.minecraft.class_12074;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_310;
import net.minecraft.class_239.class_240;

public final class BlockOverlay extends Module {
   private static BlockOverlay m;
   private final NumberSetting b = this.addSetting(
      new NumberSetting("Transition", "Time to glide to another block, in milliseconds; 0 is instant", 240.0, 0.0, 300.0, 10.0)
   );
   private final ModeSetting O = this.addSetting(new ModeSetting("Color Mode", "Use your interface accent or a custom color", "Theme", "Theme", "Custom"));
   private final ColorSetting w = this.addSetting(new ColorSetting("Color", "Custom highlight color", -1381654));
   private final NumberSetting M = this.addSetting(vAsNumberSetting("Outline Opacity", "Outline visibility", 0.85, 0.1, 1.0, 0.05));
   private final NumberSetting f = this.addSetting(new NumberSetting("Outline Thickness", "Stroke width in blocks", 0.015, 0.005, 0.05, 0.005) {
      @Override
      public String getValueAsString() {
         return String.format(Locale.ROOT, "%.3f", this.getValue());
      }
   });
   private final BooleanSetting q = this.addSetting(new BooleanSetting("Fill", "Subtle tint over the selected shape", true));
   private final NumberSetting H = this.addSetting(vAsNumberSetting("Fill Opacity", "Keep the block texture visible", 0.15, 0.01, 0.3, 0.01));
   private final NumberSetting A = this.addSetting(vAsNumberSetting("Glow", "Soft edge halo and shared quality-controlled bloom", 1.5, 0.0, 1.5, 0.05));
   private final xz u = new xz();
   private Object E;
   private Object g;
   private class_243 d;
   private class_265 V;
   private dz D;
   private class_2338 K;
   private int v = -1;
   private boolean y;
   private boolean e;
   private static final RenderStateDataKey<BlockOverlay.Type_d> c = RenderStateDataKey.create(() -> "Larp block overlay");

   public BlockOverlay() {
      super("Block Overlay", "Highlight the block you aim at", Category.VISUALS, -1);
      m = this;
      this.w.visibleWhen(() -> this.O.pAsBoolean("Custom"));
      this.H.visibleWhen(this.q::getValue);
   }

   private static NumberSetting vAsNumberSetting(String arg0, String arg1, double arg2, double arg4, double arg6, double arg8) {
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

   public static BlockOverlay jAsBlockOverlay() {
      return m;
   }

   public List<Setting<?>> MAsList() {
      return List.of(this.O, this.w, this.M, this.f, this.q, this.H, this.A);
   }

   public List<Setting<?>> vAsList() {
      return List.of(this.b);
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(349) != 1337270666) {
         throw new AuthorizationChangedException();
      } else {
         this.pAsVoid();
         ClientLog.GAsVoid("BlockOverlay", "Selection overlay enabled; cached native shapes, interruptible {} ms transition, shared glow", this.b.getValue());
      }
   }

   @Override
   public void onDisable() {
      this.pAsVoid();
   }

   public void pAsVoid() {
      this.u.kAsVoid();
      this.D = null;
      this.V = null;
      this.K = null;
      this.E = this.g = null;
      this.d = null;
      this.y = this.e = false;
   }

   public void EAsVoid(WorldExtractionContext arg1, class_239 arg2) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(350) == 404510236) {
         class_11658 class_11658 = arg1.worldState();
         /* setData disabled */
         if (!this.isRuntimeActive()) {
            this.pAsVoid();
         } else {
            class_310 class_310 = getMc();
            if (class_310.field_1755 == null
               && !class_310.field_1690.field_1842
               && class_310.method_1569()
               && class_310.field_1724 != null
               && class_310.field_1724.method_5805()) {
               class_243 class_243 = arg1.camera().method_71156();
               if (this.E != arg1.world()
                  || this.g != class_310.field_1724
                  || this.v != BloomQuality.J
                  || this.d != null && this.d.method_1022(class_243) > 8.0) {
                  this.pAsVoid();
                  this.E = arg1.world();
                  this.g = class_310.field_1724;
                  this.v = BloomQuality.J;
               }

               this.d = class_243;
               if (!this.y) {
                  try {
                     class_12074 class_12074 = arg1.worldState().field_63083;
                     class_238 class_238 = null;
                     this.K = null;
                     if (class_12074 != null && arg2 != null && arg2.method_17783() == class_240.field_1332) {
                        class_265 class_265 = class_12074.comp_4935();
                        this.D = this.SAsDz(class_265);
                        if (this.D != null) {
                           this.K = class_12074.comp_4932();
                           class_238 = this.D.bounds().method_996(this.K);
                        } else if (!this.e) {
                           this.e = true;
                           ClientLog.GAsVoid("BlockOverlay", "Empty or complex selection shape; keeping native outline (limits: {} edges, {} boxes)", 128, 32);
                        }
                     }

                     xz.Type_n xz$type_n = this.u.wAsXz_Type_n(class_238, mb.RAsDouble(), this.b.getValue() / 1000.0);
                     BlockOverlay.Type_d blockoverlay$type_d = this.D != null && xz$type_n.bounds() != null
                        ? new BlockOverlay.Type_d(
                           this.K,
                           this.D,
                           xz$type_n.bounds().method_1014(0.002),
                           xz$type_n.alpha(),
                           this.O.pAsBoolean("Theme") ? bd.w : this.w.getValue(),
                           this.M.getValue(),
                           this.f.getValue(),
                           this.q.getValue() ? this.H.getValue() : 0.0,
                           this.A.getValue()
                        )
                        : null;
                     /* setData disabled */
                  } catch (RuntimeException runtimeexception) {
                     this.y = true;
                     this.K = null;
                     ClientLog.lAsVoid("BlockOverlay", "Selection extraction failed; native outline retained, retry on resource reload", runtimeexception);
                  }
               }
            } else {
               this.pAsVoid();
            }
         }
      }
   }

   private dz SAsDz(class_265 arg1) {
      if (arg1 != this.V) {
         this.D = dz.build(arg1);
         this.V = arg1;
      }

      return this.D;
   }

   private static BlockOverlay.Type_d VAsBlockOverlay_Type_d(class_11658 arg0) {
      return ((BlockOverlay.Type_d)null);
   }

   public boolean BAsBoolean(class_2338 arg1, class_11658 arg2) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(351) == 1500967405) {
         BlockOverlay.Type_d blockoverlay$type_d = VAsBlockOverlay_Type_d(arg2);
         return this.isRuntimeActive()
            && !this.y
            && SharedRenderEffects.RAsBoolean()
            && blockoverlay$type_d != null
            && arg1.equals(blockoverlay$type_d.selected);
      } else {
         return false;
      }
   }

   public boolean QAsBoolean(class_11658 arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(352) == 1779055486) {
         BlockOverlay.Type_d blockoverlay$type_d = VAsBlockOverlay_Type_d(arg1);
         return this.isRuntimeActive() && blockoverlay$type_d != null && blockoverlay$type_d.alpha > 0.001 && blockoverlay$type_d.glow > 0.0;
      } else {
         return false;
      }
   }

   public void zAsVoid(EffectGeometryRenderer arg1, boolean arg2, class_11658 arg3) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(353) == 515795725) {
         BlockOverlay.Type_d blockoverlay$type_d = VAsBlockOverlay_Type_d(arg3);
         if (this.isRuntimeActive() && blockoverlay$type_d != null && !(blockoverlay$type_d.alpha < 0.001) && (!arg2 || !(blockoverlay$type_d.glow <= 0.0))) {
            long i = op.RAsLong();
            rh.lAsVoid(
               arg1,
               arg2,
               blockoverlay$type_d.geometry,
               blockoverlay$type_d.bounds,
               blockoverlay$type_d.alpha,
               blockoverlay$type_d.color,
               blockoverlay$type_d.opacity,
               blockoverlay$type_d.width,
               blockoverlay$type_d.fillOpacity,
               blockoverlay$type_d.glow
            );
            op.aAsVoid(arg2 ? "BlockOverlay glow" : "BlockOverlay base", i);
         }
      }
   }

   private record Type_d(
      class_2338 selected, dz geometry, class_238 bounds, double alpha, int color, double opacity, double width, double fillOpacity, double glow
   ) {
   }
}
