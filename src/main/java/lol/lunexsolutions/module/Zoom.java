package lol.lunexsolutions.module;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.KeybindNames;
import lol.lunexsolutions.LunexSolutions;
import lol.lunexsolutions.Obf_5819aee9;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.class_310;

public final class Zoom extends Module {
   private static Zoom i;
   public final KeybindSetting I = this.addSetting(new KeybindSetting("Zoom Key", "Key used while this module is enabled", 67));
   public final ModeSetting l = this.addSetting(new ModeSetting("Activation", "Hold the zoom key or press it to toggle the zoom", "Hold", "Hold", "Toggle"));
   public final NumberSetting e = this.addSetting(new NumberSetting("Magnification", "Optical magnification before scroll adjustment", 4.0, 1.25, 16.0, 0.25));
   public final BooleanSetting a = this.addSetting(new BooleanSetting("Scroll Zoom", "Adjust magnification with the mouse wheel while zoomed", true));
   public final BooleanSetting s = this.addSetting(new BooleanSetting("Remember Magnification", "Keep the last wheel adjustment for the next zoom", false));
   public final BooleanSetting g = this.addSetting(new BooleanSetting("Reduce Sensitivity", "Scale mouse motion with optical magnification", true));
   public final BooleanSetting t = this.addSetting(new BooleanSetting("Smooth Transition", "Ease into and out of zoom without delaying input", true));
   public final NumberSetting L = this.addSetting(
      new NumberSetting("Transition Time", "Seconds to reach approximately 99 percent of a new zoom", 0.15, 0.0, 0.5, 0.01)
   );
   private final Obf_5819aee9 m = new Obf_5819aee9();
   private Object Y;
   private Object U;
   private boolean d;

   public Zoom() {
      super("Zoom", "Hold a key to zoom smoothly, with wheel adjustment and precise mouse control", Category.RENDER, -1);
      i = this;
      this.L.visibleWhen(this.t::getValue);
      this.s.visibleWhen(this.a::getValue);
      this.I.onChanged(arg1 -> this.kAsVoid());
      this.l.onChanged(arg1 -> this.kAsVoid());
      this.e.onChanged(arg1 -> this.kAsVoid());
   }

   public static Zoom JAsZoom() {
      return i;
   }

   public List<Setting<?>> jAsList() {
      return List.of(this.I, this.l, this.a, this.s);
   }

   public List<Setting<?>> FAsList() {
      return List.of(this.e, this.g, this.t, this.L);
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.RENDER_ONLY);
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.kAsVoid();
         ClientLog.XVoidOps("Zoom", "Ready; activation={}, key={}", this.l.getValue(), this.I.getValue());
      }
   }

   @Override
   public void onDisable() {
      this.kAsVoid();
   }

   @Override
   public void onTick() {
      if (true) {
         this.RenderKStage();
      }
   }

   private void kAsVoid() {
      this.m.Obf_5819aee9(true);
      this.Y = this.U = null;
      this.d = false;
   }

   private boolean oAsBoolean() {
      class_310 class_310 = getMc();
      return this.isRuntimeActive()
         && class_310 != null
         && class_310.field_1724 != null
         && class_310.field_1687 != null
         && class_310.field_1724.method_5805()
         && !class_310.field_1724.method_6113()
         && !class_310.field_1724.method_31550()
         && class_310.field_1755 == null
         && class_310.method_18506() == null
         && class_310.method_1569();
   }

   private void RenderKStage() {
      class_310 class_310 = getMc();
      if (!this.oAsBoolean()) {
         this.kAsVoid();
      } else {
         if (this.Y != class_310.field_1724 || this.U != class_310.field_1687) {
            this.m.Obf_5819aee9(true);
            this.Y = class_310.field_1724;
            this.U = class_310.field_1687;
         }

         boolean flag = KeybindNames.sAsBoolean(class_310.method_22683().method_4490(), this.I.getValue());
         this.m.LAsVoid(true, flag, this.l.pAsBoolean("Hold"), this.e.getValue(), this.s.getValue());
         if (this.d != this.m.uAsBoolean()) {
            this.d = this.m.uAsBoolean();
            ClientLog.XVoidOps("Zoom", "{}; magnification={}", this.d ? "Engaged" : "Released", this.m.UAsDouble());
         }

         boolean flag1 = this.t.getValue();
         LunexSolutions lunexsolutions = LunexSolutions.CAsLunexSolutions();
         if (lunexsolutions != null && lunexsolutions.fAsBo() != null) {
            flag1 &= lunexsolutions.fAsBo().yAsN7().Z;
         }

         this.m.BowChargeMath(System.nanoTime(), this.L.getValue(), flag1);
      }
   }

   public static float lAsFloat(float arg0, boolean arg1) {
      if (i != null && i.isEnabled() && true) {
         Zoom zoom = i;
         if (zoom != null && !arg1) {
            zoom.RenderKStage();
            return Obf_5819aee9.AAsFloat(arg0, zoom.m.SAsDouble());
         } else {
            return arg0;
         }
      } else {
         return arg0;
      }
   }

   public static double EAsDouble() {
      if (i != null && i.isEnabled() && true) {
         Zoom zoom = i;
         if (zoom == null) {
            return 1.0;
         } else {
            zoom.RenderKStage();
            return zoom.g.getValue() ? zoom.m.SAsDouble() : 1.0;
         }
      } else {
         return 1.0;
      }
   }

   public static boolean hAsBoolean(double arg0) {
      if (i != null && i.isEnabled() && true) {
         Zoom zoom = i;
         if (zoom == null) {
            return false;
         } else {
            zoom.RenderKStage();
            return zoom.a.getValue() && zoom.m.OAsBoolean(arg0);
         }
      } else {
         return false;
      }
   }

   @Override
   public String getStatus() {
      if (!this.isRuntimeActive()) {
         return "Idle";
      } else {
         return this.m.uAsBoolean() ? String.format(Locale.ROOT, "%.2fx", this.m.UAsDouble()) : "Waiting for zoom key";
      }
   }
}
