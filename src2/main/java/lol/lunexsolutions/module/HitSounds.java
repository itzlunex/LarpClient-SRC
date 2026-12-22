package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.db;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1109;
import net.minecraft.class_1111;
import net.minecraft.class_1113;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3419;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_1113.class_1114;
import net.minecraft.class_1140.class_11518;

public final class HitSounds extends Module {
   private static HitSounds k;
   public static final String[] N = new String[]{
      "Attack Crit",
      "Attack Strong",
      "Attack Weak",
      "Attack Sweep",
      "Attack Knockback",
      "Orb Pickup",
      "Level Up",
      "Totem Use",
      "Anvil Land",
      "Bell",
      "Anime",
      "Blade Ball",
      "Chink",
      "Click",
      "Copper Bell",
      "Crystal",
      "Glass 1",
      "Glass 2",
      "Metal Bat",
      "Neverlose",
      "Punch",
      "Slice",
      "Tap",
      "Water",
      "Rust Headshot"
   };
   private static final String X = "Impact";
   private final ModeSetting R = this.addSetting(SAsModeSetting("Sound", "Choose the hit sound", "Attack Crit", CAsStringArray(false)));
   private final NumberSetting I = this.addSetting(
      new NumberSetting(
         "Volume",
         "Custom hit sound loudness; 0% is silent, 100% is original volume, 200% boosts playback. Players and Master sliders also apply",
         1.0,
         0.0,
         2.0,
         0.05
      ) {
         @Override
         public String getEditValueAsString() {
            return Long.toString(Math.round(this.getValue() * 100.0));
         }

         @Override
         public String getValueAsString() {
            return this.getEditValueAsString() + "%";
         }

         @Override
         public void setFromEditString(String arg1) {
            this.setClampedValue(Double.parseDouble(arg1.trim().replace("%", "")) / 100.0);
         }
      }
   );
   private final NumberSetting A = this.addSetting(
      new NumberSetting("Pitch", "1 is the original sound; lower is deeper and higher is brighter", 1.0, 0.5, 2.0, 0.05)
   );
   private final BooleanSetting g = this.addSetting(new BooleanSetting("Mob Sounds", "Also play hit sounds for mobs and other non-player entities", true));
   private final BooleanSetting K = this.addSetting(
      new BooleanSetting("Mute normal hit sounds", "Mute vanilla attack impacts, critical hits and sweeps locally; other sounds stay audible", true)
   );
   private static final Set<class_2960> z = Set.of(
      class_2960.method_60656("entity.player.attack.strong"),
      class_2960.method_60656("entity.player.attack.weak"),
      class_2960.method_60656("entity.player.attack.crit"),
      class_2960.method_60656("entity.player.attack.sweep"),
      class_2960.method_60656("entity.player.attack.knockback"),
      class_2960.method_60656("entity.player.attack.nodamage")
   );
   private final NumberSetting j = this.addSetting(new NumberSetting("Pitch Random", "Random pitch variation around the chosen pitch", 0.0, 0.0, 1.0, 0.05));
   private final BooleanSetting d = this.addSetting(new BooleanSetting("Only Players", "Play feedback only for player targets", false));
   private final BooleanSetting Y = this.addSetting(new BooleanSetting("Only Crit", "Play feedback only for critical attacks", false));
   private final BooleanSetting m = this.addSetting(new BooleanSetting("Random Sound", "Choose a random sound on each hit", false));
   private final ModeSetting u = this.addSetting(SAsModeSetting("Second Sound", "Layer an additional hit sound", "None", CAsStringArray(true)));
   private class_1109 t;
   private long r;
   private class_1109 P;
   private class_638 B;
   private class_746 S;
   private int Q = -2147483648;
   private boolean b;
   private boolean F;

   private static String[] CAsStringArray(boolean arg0) {
      ArrayList<String> arraylist = new ArrayList<>(List.of(N));
      if (arg0) {
         arraylist.addFirst("None");
      } else {
         arraylist.addAll(List.of("Glass", "Round Hit", "Crisp Tick"));
      }

      return arraylist.toArray(String[]::new);
   }

   private static ModeSetting SAsModeSetting(String arg0, String arg1, String arg2, String[] arg3) {
      return new ModeSetting(arg0, arg1, arg2, arg3) {
         @Override
         public boolean acceptsValue(String arg1) {
            return "Impact".equals(arg1) || super.acceptsValue(arg1);
         }

         @Override
         public void setValue(String arg1) {
            super.setValue("Impact".equals(arg1) ? "Rust Headshot" : arg1);
         }
      };
   }

   public HitSounds() {
      super("Hit Sounds", "Play custom sounds when you hit targets", Category.VISUALS, -1);
      k = this;
      this.g.visibleWhen(() -> !this.d.getValue());
      this.R.visibleWhen(() -> !this.m.getValue());
      this.K.onChanged(arg0 -> ClientLog.GAsVoid("HitSounds", "Vanilla attack sounds muted: {}", arg0));
      this.R.onChanged(arg0 -> ClientLog.GAsVoid("HitSounds", "Sound selected: {}", arg0));
   }

   public static HitSounds hAsHitSounds() {
      return k;
   }

   public List<Setting<?>> fAsList() {
      return List.of(this.I, this.R, this.A, this.j, this.m, this.u);
   }

   public List<Setting<?>> GAsList() {
      return List.of(this.d, this.Y, this.K, this.g);
   }

   public boolean bAsBoolean(class_1113 arg1) {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(277) == 526843966
         ? this.isRuntimeActive()
            && this.K.getValue()
            && arg1 != null
            && arg1 != this.P
            && arg1 != this.t
            && (this.F || System.nanoTime() <= this.r)
            && z.contains(arg1.method_4775())
         : false;
   }

   public class_2960 dAsIdentifier() {
      return MAsIdentifier(this.R.getValue());
   }

   public static class_2960 MAsIdentifier(String arg0) {
      String s = switch (arg0) {
         case "Attack Crit" -> "entity.player.attack.crit";
         case "Attack Strong" -> "entity.player.attack.strong";
         case "Attack Weak" -> "entity.player.attack.weak";
         case "Attack Sweep" -> "entity.player.attack.sweep";
         case "Attack Knockback" -> "entity.player.attack.knockback";
         case "Orb Pickup" -> "entity.experience_orb.pickup";
         case "Level Up" -> "entity.player.levelup";
         case "Totem Use" -> "item.totem.use";
         case "Anvil Land" -> "block.anvil.land";
         case "Bell" -> "block.bell.use";
         default -> null;
      };
      if (s != null) {
         return class_2960.method_60656(s);
      } else {
         String s1 = switch (arg0) {
            case "Glass" -> "glass";
            case "Round Hit" -> "round_hit";
            case "Crisp Tick" -> "crisp_tick";
            case "Rust Headshot" -> "impact";
            default -> "clarity_" + arg0.toLowerCase(Locale.ROOT).replace(" ", "");
         };
         return class_2960.method_60655("lunexsolutions", "hit." + s1);
      }
   }

   public class_1109 dAsPositionedSoundInstance() {
      return this.hAsPositionedSoundInstance(this.R.getValue());
   }

   private class_1109 hAsPositionedSoundInstance(String arg1) {
      float f = (float)Math.clamp(this.A.getValue() + ThreadLocalRandom.current().nextDouble(-1.0, 1.0) * this.j.getValue(), 0.5, 2.0);
      return new class_1109(
         MAsIdentifier(arg1),
         class_3419.field_15248,
         this.I.getValue().floatValue(),
         f,
         class_1113.method_43221(),
         false,
         0,
         class_1114.field_5478,
         0.0,
         0.0,
         0.0,
         true
      );
   }

   public void IAsVoid(class_1297 arg1) {
      if (this.isEnabled()
         && RecoveredRuntimeOperations.m2(278) == 264077273
         && this.isRuntimeActive()
         && this.isInGame()
         && arg1 != null
         && arg1 != this.getPlayer()
         && arg1.method_5805()
         && !arg1.method_31481()
         && (!this.d.getValue() && this.g.getValue() || arg1 instanceof class_1657)
         && (!this.Y.getValue() || db.sAsBoolean(this.getPlayer(), arg1))) {
         class_310 class_310 = getMc();
         this.wAsVoid();
         int i = class_310.field_1724.field_6012;
         if (this.Q != i) {
            this.Q = i;
            this.r = System.nanoTime() + 800000000L;
            if (this.I.getValue() <= 0.0) {
               this.kAsVoid("Muted by Hit Sounds Volume=0");
            } else {
               try {
                  this.QAsVoid(false);
               } catch (RuntimeException runtimeexception) {
                  ClientLog.lAsVoid("HitSounds", "Local sound playback failed; disabling Hit Sounds", runtimeexception);
                  this.setEnabled(false);
               }
            }
         }
      }
   }

   public void IAsVoid() {
      class_310 class_310 = getMc();
      if (class_310 != null) {
         try {
            this.wAsVoid();
            this.QAsVoid(true);
         } catch (RuntimeException runtimeexception) {
            ClientLog.lAsVoid("HitSounds", "Sound preview failed; reload resources and retry", runtimeexception);
         }
      }
   }

   public void NAsVoid() {
      if (this.F) {
         this.BAsVoid();
      }
   }

   private void QAsVoid(boolean arg1) {
      class_310 class_310 = getMc();
      if (this.P != null) {
         class_310.method_1483().method_4870(this.P);
      }

      if (this.t != null) {
         class_310.method_1483().method_4870(this.t);
      }

      String s = this.m.getValue() ? N[ThreadLocalRandom.current().nextInt(N.length)] : this.R.getValue();
      this.P = this.hAsPositionedSoundInstance(s);
      this.F = arg1;
      class_11518 class_11518 = class_310.method_1483().method_4873(this.P);
      this.t = this.u.pAsBoolean("None") ? null : this.hAsPositionedSoundInstance(this.u.getValue());
      if (this.t != null) {
         class_310.method_1483().method_4873(this.t);
      }

      class_1111 class_1111 = this.P.method_4776();
      String s1 = (arg1 ? "Preview" : "Attack received")
         + "; sound="
         + this.dAsIdentifier()
         + ", playback="
         + class_11518
         + ", moduleVolume="
         + this.I.getValue()
         + ", Players/Master gain="
         + class_310.field_1690.method_71978(class_3419.field_15248)
         + ", resolved sample="
         + (class_1111 == null ? "unresolved" : class_1111.method_4767())
         + ", resolved volume="
         + (class_1111 == null ? 0.0F : this.P.method_4781())
         + ", resolved pitch="
         + (class_1111 == null ? 0.0F : this.P.method_4782());
      if (arg1) {
         ClientLog.GAsVoid("HitSounds", s1);
      } else {
         this.kAsVoid(s1);
      }
   }

   private void kAsVoid(String arg1) {
      if (!this.b) {
         this.b = true;
         ClientLog.GAsVoid("HitSounds", arg1);
      }
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(279) != 1303520615) {
         throw new AuthorizationChangedException();
      } else {
         this.BAsVoid();
         this.b = false;
         ClientLog.GAsVoid(
            "HitSounds", "Local attack feedback enabled: sound={}, reference sample gain, paired local voices, Minecraft Players volume", this.R.getValue()
         );
      }
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(280) == 750547081) {
         this.wAsVoid();
      }
   }

   @Override
   public void onDisable() {
      this.BAsVoid();
   }

   private void wAsVoid() {
      class_310 class_310 = getMc();
      if (this.B != class_310.field_1687 || this.S != class_310.field_1724) {
         this.BAsVoid();
         this.B = class_310.field_1687;
         this.S = class_310.field_1724;
      }
   }

   private void BAsVoid() {
      class_310 class_310 = getMc();
      class_1109 class_1109 = this.P;
      if (this.t != null && class_310 != null) {
         class_310.method_1483().method_4870(this.t);
      }

      this.t = null;
      this.r = 0L;
      this.P = null;
      this.F = false;
      this.B = null;
      this.S = null;
      this.Q = -2147483648;
      if (class_1109 != null && class_310 != null) {
         class_310.method_1483().method_4870(class_1109);
      }
   }
}
