package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.BloomQuality;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.SkyShaderPreset;
import lol.lunexsolutions.bd;
import lol.lunexsolutions.bl;
import lol.lunexsolutions.dt;
import lol.lunexsolutions.mb;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_276;
import net.minecraft.class_5636;
import net.minecraft.class_2874.class_12326;

public final class SkyShader extends Module {
   private static SkyShader K;
   private final ModeSetting f = this.addSetting(
      new ModeSetting(
         "Mode",
         "Larp sky shader",
         "Core Caustic",
         "Water",
         "Caustic",
         "Nebula",
         "Aurora",
         "Starfall",
         "BlackHole",
         "Plasma",
         "Voronoi",
         "Core Caustic",
         "Core Nebula",
         "Sunset",
         "Thunderstorm"
      )
   );
   private final NumberSetting L = this.iAsNumberSetting("Speed", "Animation speed", 1.2, 0.1, 5.0, 0.1);
   private final NumberSetting R = this.iAsNumberSetting("Scale", "Pattern scale", 5.0, 1.0, 20.0, 0.5);
   private final NumberSetting m = this.iAsNumberSetting("Intensity", "Pattern intensity", 0.01, 0.001, 0.05, 0.001);
   private final NumberSetting O = this.iAsNumberSetting("Alpha", "Sky opacity", 1.0, 0.3, 1.0, 0.05);
   private final BooleanSetting G = this.addSetting(new BooleanSetting("Theme Color", "Use the client accent", true));
   private final ColorSetting D = this.addSetting(new ColorSetting("Custom Color", "Sky tint", -1));
   private final NumberSetting l = this.iAsNumberSetting("Lightning Rate", "How often lightning strikes", 1.0, 0.25, 3.0, 0.05);
   private final bl I = new bl();
   private final HashMap<String, dt> Y = new HashMap<>();
   private final HashSet<String> w = new HashSet<>();
   private int F = -1;
   private Object M;
   private double a = 0.0 / 0.0;
   private String i;
   private boolean q;
   private boolean P;
   private String r;
   private String v;
   private int T;
   private float C;
   private int A;

   public SkyShader() {
      super("Sky Shader", "Show animated sky effects", Category.VISUALS, -1);
      K = this;
      this.D.visibleWhen(() -> !this.G.getValue());
      this.R.visibleWhen(() -> !this.rAsBoolean() && !this.f.pAsBoolean("BlackHole"));
      this.m.visibleWhen(() -> !this.rAsBoolean());
      this.O.visibleWhen(() -> !this.rAsBoolean());
      this.l.visibleWhen(() -> this.f.pAsBoolean("Thunderstorm"));
   }

   private NumberSetting iAsNumberSetting(String arg1, String arg2, double arg3, double arg5, double arg7, double arg9) {
      return this.addSetting(new NumberSetting(arg1, arg2, arg3, arg5, arg7, arg9));
   }

   public static SkyShader EAsSkyShader() {
      return K;
   }

   public ModeSetting kAsModeSetting() {
      return this.f;
   }

   public List<Setting<?>> tAsList() {
      return List.of(this.G, this.D, this.m, this.O);
   }

   public List<Setting<?>> lAsList() {
      return List.of(this.L, this.R, this.l);
   }

   private boolean rAsBoolean() {
      return this.f.pAsBoolean("Core Caustic") || this.f.pAsBoolean("Core Nebula") || this.f.pAsBoolean("Sunset") || this.f.pAsBoolean("Thunderstorm");
   }

   public int ZAsInt() {
      return this.G.getValue() ? bd.w : this.D.getValue();
   }

   public float TAsFloat() {
      return this.L.getValue().floatValue();
   }

   public float NAsFloat() {
      return this.R.getValue().floatValue();
   }

   public float FAsFloat() {
      return this.m.getValue().floatValue();
   }

   public float BAsFloat() {
      return this.l.getValue().floatValue();
   }

   public float jAsFloat() {
      return this.rAsBoolean() ? 1.0F : this.O.getValue().floatValue();
   }

   public int FAsInt() {
      String s = this.f.getValue();
      int i = this.ZAsInt();
      float f = this.FAsFloat();
      if (!s.equals(this.v) || i != this.T || f != this.C) {
         this.v = s;
         this.T = i;
         this.C = f;
         this.A = SkyShaderPreset.gAsInt(s, i, f);
      }

      return this.A;
   }

   public boolean CAsBoolean() {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(45) == 1426505984) {
         CustomSky customsky = CustomSky.NAsCustomSky();
         return this.isRuntimeActive()
            && this.isInGame()
            && (customsky == null || !customsky.isOperational())
            && getMc().field_1687.method_8597().comp_5220() == class_12326.field_64386
            && getMc().field_1773.method_19418().method_19334() == class_5636.field_27888
            && (this.F != BloomQuality.J || !this.w.contains(this.f.getValue()));
      } else {
         return false;
      }
   }

   public void tAsVoid() {
      this.P = false;
   }

   public boolean aAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(46) == 1084591713 ? this.P && this.CAsBoolean() && this.f.getValue().equals(this.r) : false;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(47) != 520311325) {
         throw new AuthorizationChangedException();
      } else {
         this.YAsVoid();
         ClientLog.GAsVoid("SkyShader", "Enabled; mode={}; CustomSky takes precedence when enabled", this.f.getValue());
      }
   }

   @Override
   public void onDisable() {
      this.YAsVoid();
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(48) == 1020552038) {
         if (this.M != getMc().field_1687) {
            this.YAsVoid();
            this.M = getMc().field_1687;
         }

         CustomSky customsky = CustomSky.NAsCustomSky();
         int i = customsky != null && customsky.isOperational() ? 1 : 0;
         if (RecoveredRuntimeOperations.m4(i, 0, 1489395635) == 0 && RecoveredRuntimeOperations.m4(this.q, 0, 1384476203) == 0) {
            ClientLog.GAsVoid("SkyShader", "CustomSky is enabled; Larp sky is suspended without changing either preference");
         }

         this.q = i != 0;
         if (RecoveredRuntimeOperations.m4(i, 0, 855606668) == 0) {
            this.eAsVoid();
            this.a = 0.0 / 0.0;
         }
      }
   }

   public boolean ZAsBoolean(class_276 arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(49) == 215184430) {
         this.P = false;
         if (!this.CAsBoolean()) {
            return false;
         } else {
            String s = this.f.getValue();

            boolean arg13;
            try {
               if (this.F != BloomQuality.J) {
                  this.YAsVoid();
                  this.F = BloomQuality.J;
                  this.M = getMc().field_1687;
               }

               if (!s.equals(this.i)) {
                  this.a = 0.0 / 0.0;
                  this.i = s;
                  ClientLog.GAsVoid(
                     "SkyShader", "Rendering Larp shader {}; full-screen coverage, vanilla celestial/dark-disc/cloud suppression after success", s
                  );
               }
               String s1 = switch (s) {
                  case "Core Caustic" -> "core_caustic";
                  case "Core Nebula" -> "core_nebula";
                  default -> s.toLowerCase(Locale.ROOT);
               };
               dt dt = this.Y.computeIfAbsent(s, var2x -> new dt(s1, this));
               double d0 = mb.RAsDouble();
               this.I.a = Double.isNaN(this.a) ? 0.0 : Math.clamp(d0 - this.a, 0.0, 0.1);
               this.a = d0;
               this.I.L = arg1;
               dt.render(this.I);
               this.P = true;
               this.r = s;
               return true;
            } catch (IOException | RuntimeException runtimeexception) {
               this.w.add(s);
               this.eAsVoid();
               ClientLog.lAsVoid("SkyShader", s + " failed; vanilla sky until resource reload or disable/enable", runtimeexception);
               arg13 = false;
            } finally {
               this.I.L = null;
            }

            return arg13;
         }
      } else {
         return false;
      }
   }

   private void eAsVoid() {
      for (dt dt : this.Y.values()) {
         dt.close();
      }

      this.I.I.close();
   }

   public void YAsVoid() {
      this.P = false;
      this.r = null;
      this.eAsVoid();
      this.Y.clear();
      this.w.clear();
      this.F = -1;
      this.M = null;
      this.i = null;
      this.a = 0.0 / 0.0;
      this.q = false;
   }
}
