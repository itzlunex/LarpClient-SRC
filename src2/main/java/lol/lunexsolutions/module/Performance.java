package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.BloomQuality;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.LunexSolutions;
import lol.lunexsolutions.ProfileManager;
import lol.lunexsolutions.SoftParticlePipeline;
import lol.lunexsolutions.x9;
import java.util.List;
import net.minecraft.class_6597;

public final class Performance extends Module {
   private static Performance L;
   public final ModeSetting q = this.addSetting(
      new ModeSetting(
         "Chunk Updates",
         "Balanced threads terrain updates but keeps player edits immediate; Threaded may delay visible block updates",
         "Balanced",
         "Balanced",
         "Threaded",
         "Unchanged"
      )
   );
   public final BooleanSetting w = this.addSetting(
      new BooleanSetting("Streaming FPS Limit", "Cap gameplay FPS to leave GPU headroom for recording; never raises Minecraft's existing limit", false)
   );
   public final NumberSetting X = this.addSetting(
      new NumberSetting("Streaming FPS", "Gameplay frame limit while recording or streaming", 120.0, 30.0, 240.0, 1.0)
   );

   public Performance() {
      super(
         "Performance",
         "Render quality for client effects always applies. Turn the module on for smoother chunk updates and an optional recording FPS cap",
         Category.PLAYER,
         -1
      );
      L = this;
      this.X.visibleWhen(this.w::getValue);
      this.q.onChanged(arg1 -> this.rAsVoid());
      this.w.onChanged(arg1 -> this.rAsVoid());
      this.X.onChanged(arg1 -> this.rAsVoid());
   }

   public List<Setting<?>> RAsList() {
      return List.of(this.q, this.w, this.X);
   }

   public List<Setting<?>> CAsList() {
      ModeSetting modesetting = new ModeSetting(
         "Bloom", "Glow quality for effects that request bloom", BloomQuality.U.name(), "Off", "Low", "Medium", "High", "Ultra"
      );
      modesetting.onChanged(arg0 -> BloomQuality.U = BloomQuality.Type_w.valueOf(arg0));
      ModeSetting modesetting1 = new ModeSetting(
         "Blur", "Blur quality behind the ClickGUI window and HUD panels", BloomQuality.v.name(), "Off", "Low", "Medium", "High", "Ultra"
      );
      modesetting1.onChanged(arg0 -> BloomQuality.v = BloomQuality.Type_w.valueOf(arg0));
      BloomQuality.Type_w bloomquality$type_w = x9.K;
      ModeSetting modesetting2 = new ModeSetting(
         "Effects",
         "Particle detail, glow and refraction for trails, weather and After Dark",
         bloomquality$type_w == BloomQuality.Type_w.Medium ? "Balanced" : bloomquality$type_w.name(),
         "Off",
         "Low",
         "Balanced",
         "High",
         "Ultra"
      );
      modesetting2.onChanged(var1x -> {
         ProfileManager profilemanager = LunexSolutions.CAsLunexSolutions().fAsBo();
         BloomQuality.Type_w bloomquality$type_w1 = var1x.equals("Balanced") ? BloomQuality.Type_w.Medium : BloomQuality.Type_w.valueOf(var1x);
         if (!profilemanager.OAsBoolean(bloomquality$type_w1)) {
            BloomQuality.Type_w bloomquality$type_w2 = profilemanager.yAsN7().a;
            modesetting2.setValue(bloomquality$type_w2 == BloomQuality.Type_w.Medium ? "Balanced" : bloomquality$type_w2.name());
         }
      });
      BooleanSetting booleansetting = new BooleanSetting("Soft particles", "Fade glow and smoke where they meet solid surfaces", SoftParticlePipeline.S);
      booleansetting.onChanged(var1x -> {
         ProfileManager profilemanager = LunexSolutions.CAsLunexSolutions().fAsBo();
         if (!profilemanager.fAsBoolean(var1x)) {
            booleansetting.setValue(profilemanager.yAsN7().O);
         }
      });
      return List.of(modesetting, modesetting1, modesetting2, booleansetting);
   }

   public static class_6597 tAsChunkBuilderMode(class_6597 arg0) {
      if (L != null && L.isEnabled() && RecoveredRuntimeOperations.m2(412) == 405386002) {
         Performance performance = L;
         if (performance == null || !performance.isRuntimeActive()) {
            return arg0;
         } else if (performance.q.pAsBoolean("Threaded")) {
            return class_6597.field_34788;
         } else {
            return performance.q.pAsBoolean("Balanced") && arg0 == class_6597.field_34790 ? class_6597.field_34789 : arg0;
         }
      } else {
         return arg0;
      }
   }

   public static int QAsInt(int arg0) {
      if (L != null && L.isEnabled() && RecoveredRuntimeOperations.m2(413) == 669210412) {
         Performance performance = L;
         return performance != null && performance.isRuntimeActive() && performance.w.getValue() ? Math.min(arg0, performance.X.getValue().intValue()) : arg0;
      } else {
         return arg0;
      }
   }

   private void rAsVoid() {
      if (this.isRuntimeActive()) {
         this.tAsVoid();
      }
   }

   private void tAsVoid() {
      ClientLog.GAsVoid("Performance", "Chunk updates={}; recording FPS limit={}", this.q.getValue(), this.w.getValue() ? this.X.getValue().intValue() : "off");
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(414) != 1639417896) {
         throw new AuthorizationChangedException();
      } else {
         this.tAsVoid();
      }
   }

   @Override
   public void onDisable() {
      ClientLog.GAsVoid("Performance", "Native render policy released; video preferences retained");
   }
}
