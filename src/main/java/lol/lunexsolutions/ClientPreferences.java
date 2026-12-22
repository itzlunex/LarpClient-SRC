package lol.lunexsolutions;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.stream.Stream;

public final class ClientPreferences {
   public NEBULA Jf = NEBULA.NEBULA;
   public boolean Z = true;
   public boolean S = true;
   public String J = "";
   public String c = "";
   public boolean u = true;
   public WorldTimePreset.Type_d f = WorldTimePreset.Type_d.SUMMER;
   public WorldTimePreset.Type_b L = WorldTimePreset.Type_b.HIGH;
   public double t = 0.33;
   public boolean N = true;
   public boolean l = true;
   public boolean M;
   public boolean b;
   public String A = "Fade";
   public static final List<String> Y = List.of("Reverse", "Shatter", "Crumble", "Slice", "Implode", "CRT");
   public String V = "Reverse";
   public int n = 280;
   public double G = 0.67;
   public static final double q = 0.5;
   public static final double m = 2.0;
   public double JD = 1.0;
   public static final List<String> Q = List.of("Aurora", "Nebula", "Waves", "Gradient", "Dim", "None");
   public String D = "None";
   public static final double W = 0.9;
   public double JE = 0.42;
   public static final int x = 4;
   public int o = 2;
   public static final List<String> P = List.of("Window", "Everywhere");
   public String s = "Window";
   public static final List<String> K = List.of("Filled", "Outline", "Flat");
   public static final List<String> h = List.of("Glow", "Tint", "Text", "None");
   public static final List<String> C = List.of("Pill", "Square", "Minimal");
   public static final List<String> F = List.of("Pill", "Minimal", "Classic");
   public static final double w = 2.0;
   public String r = "Filled";
   public String T = "Glow";
   public String d = "Pill";
   public String R = "Pill";
   public double X = 1.0;
   public boolean B = true;
   public boolean z = true;
   public boolean I = true;
   private static final int U = 2;
   public boolean O = true;
   public BloomQuality.Type_w a = BloomQuality.Type_w.Medium;
   public String i = "World";
   public AppearanceRestoreJournal v = new AppearanceRestoreJournal();
   public ActiveProfileJournal E = new ActiveProfileJournal();
   public SettingShortcuts k = new SettingShortcuts();
   public PanelLayoutCodec y = new PanelLayoutCodec();
   private final Set<String> e = new LinkedHashSet<>();
   private final Set<String> p = new LinkedHashSet<>();
   private final Set<String> JL = new LinkedHashSet<>();
   public boolean H;
   private final Map<String, Long> g = new LinkedHashMap<>();
   public static int j;
   private static final String[] TextStyleHelper = new String[]{
      "clickGuiAnimation",
      "preset",
      "updateSeenReceipt",
      "skySource",
      "legacyClickGui",
      "background",
      "effectsQuality",
      "clickGuiSliderStyle",
      "clickGuiOpacity",
      "israelMode",
      "moduleFavoritesOpen",
      "cinematicMenu",
      "menuQuality",
      "recent",
      "menuSeason",
      "settingBinds",
      "clickGuiLight",
      "clickGuiDuration",
      "clickGuiEnabledStyle",
      "clickGuiHoverLift",
      "moduleFavorites",
      "clickGuiCloseAnimation",
      "clickGuiRounding",
      "clickGuiBlurArea",
      "softParticles",
      "clickGuiBackdrop",
      "updateAutoCheck",
      "motion",
      "clickGuiCardStyle",
      "clickGuiGradient",
      "customMenu",
      "hudLocks",
      "clickGuiSwitchStyle",
      "clickGuiBlur",
      "menuTime",
      "clickGuiDim",
      "clickGuiScale",
      "clickGuiBackdropRevision",
      "clickGuiRipple",
      "discordPresence",
      "clickGuiAccentGlow",
      "updateSkippedRelease",
      "favorites"
   };

   public AutoCloseableResource.Type_p pAsBd_Type_p() {
      return new AutoCloseableResource.Type_p(this.r, this.T, this.d, this.R, this.X, this.B, this.z, this.I);
   }

   public boolean VAsBoolean(String arg1) {
      return this.JL.contains(arg1);
   }

   public void dAsVoid(String arg1, boolean arg2) {
      if (arg1 != null && arg1.matches("[a-z][a-z0-9_-]{0,63}")) {
         if (arg2 && this.JL.size() < 128) {
            this.JL.add(arg1);
         } else if (!arg2) {
            this.JL.remove(arg1);
         }
      } else {
         throw new IllegalArgumentException("Invalid HUD identifier");
      }
   }

   public boolean yAsBoolean(String arg1) {
      return this.p.contains(arg1) || "CustomSky".equals(arg1) && this.p.contains("Sky Shader");
   }

   public void sAsVoid(String arg1, boolean arg2) {
      if (arg1 != null && arg1.matches("[A-Za-z0-9 _-]{1,128}") && !arg1.isBlank()) {
         if (arg2) {
            if (this.p.size() >= 1000 && !this.p.contains(arg1)) {
               return;
            }

            this.p.add(arg1);
         } else {
            this.p.remove(arg1);
            if (arg1.equals("CustomSky")) {
               this.p.remove("Sky Shader");
            }
         }
      } else {
         throw new IllegalArgumentException("Invalid module identifier");
      }
   }

   public boolean cAsBoolean(String arg1) {
      return this.e.contains(arg1);
   }

   public void kAsVoid(String arg1, boolean arg2) {
      ProfileCodec.IAsString(arg1);
      if (arg2) {
         this.e.add(arg1);
      } else {
         this.e.remove(arg1);
      }
   }

   public long iAsLong(String arg1) {
      return this.g.getOrDefault(arg1, 0L);
   }

   public void oAsVoid(String arg1, long arg2) {
      ProfileCodec.IAsString(arg1);
      if (arg2 > 0L) {
         this.g.put(arg1, arg2);
      }
   }

   public void oAsVoid(String arg1) {
      this.e.remove(arg1);
      this.g.remove(arg1);
   }

   public void QuaternionDoubleMath(String arg1, String arg2) {
      ProfileCodec.IAsString(arg2);
      this.v.HAsVoid(arg1, arg2);
      this.E.JDoubleOps(arg1, arg2);
      if (this.e.remove(arg1)) {
         this.e.add(arg2);
      }

      Long olong = this.g.remove(arg1);
      if (olong != null) {
         this.g.put(arg2, olong);
      }
   }

   public List<String> EAsList(List<String> arg1, String arg2, String arg3) {
      Stream<String> stream = arg1.stream().filter(var1x -> var1x.toLowerCase(Locale.ROOT).contains(arg2.toLowerCase(Locale.ROOT)));
      if (arg3.equals("Favorites")) {
         stream = stream.filter(this::cAsBoolean);
      }

      if (arg3.equals("Recent")) {
         stream = stream.filter(var1x -> this.iAsLong(var1x) > 0L)
            .sorted(Comparator.comparingLong(this::iAsLong).reversed().thenComparing(Comparator.naturalOrder()));
      }

      return stream.toList();
   }

   public JsonObject tAsJsonObject() {
      JsonObject jsonobject = new JsonObject();
      String[] astring = TextStyleHelper;
      jsonobject.addProperty(astring[5], this.Jf.x);
      jsonobject.addProperty(astring[27], this.Z);
      jsonobject.addProperty(astring[26], this.S);
      jsonobject.addProperty(astring[41], this.J);
      jsonobject.addProperty(astring[2], this.c);
      jsonobject.addProperty(astring[14], this.f.name());
      jsonobject.addProperty(astring[12], this.L.name());
      jsonobject.addProperty(astring[34], this.t);
      jsonobject.addProperty(astring[11], this.N);
      jsonobject.addProperty(astring[30], this.l);
      jsonobject.addProperty(astring[39], this.u);
      jsonobject.addProperty(astring[24], this.O);
      jsonobject.addProperty(astring[6], this.a.name());
      jsonobject.addProperty(astring[3], this.i);
      jsonobject.addProperty(astring[16], this.M);
      jsonobject.addProperty(astring[29], this.b);
      jsonobject.addProperty(astring[0], this.A);
      jsonobject.addProperty(astring[21], this.V);
      int i = j;
      jsonobject.addProperty(astring[17], this.n);
      jsonobject.addProperty(astring[8], this.G);
      jsonobject.addProperty(astring[36], this.JD);
      jsonobject.addProperty(astring[25], this.D);
      jsonobject.addProperty(astring[37], 2);
      jsonobject.addProperty(astring[35], this.JE);
      jsonobject.addProperty(astring[33], this.o);
      jsonobject.addProperty(astring[23], this.s);
      jsonobject.addProperty(astring[28], this.r);
      jsonobject.addProperty(astring[18], this.T);
      jsonobject.addProperty(astring[32], this.d);
      jsonobject.addProperty(astring[7], this.R);
      jsonobject.addProperty(astring[22], this.X);
      jsonobject.addProperty(astring[40], this.B);
      jsonobject.addProperty(astring[38], this.z);
      jsonobject.addProperty(astring[19], this.I);
      JsonArray jsonarray = new JsonArray();
      this.e.forEach(jsonarray::add);
      jsonobject.add(astring[42], jsonarray);
      JsonObject jsonobject1 = new JsonObject();
      this.g.forEach(jsonobject1::addProperty);
      jsonobject.add(astring[13], jsonobject1);
      JsonArray jsonarray1 = new JsonArray();
      this.p.forEach(jsonarray1::add);
      jsonobject.add(astring[20], jsonarray1);
      jsonobject.addProperty(astring[10], this.H);
      JsonArray jsonarray2 = new JsonArray();
      this.JL.forEach(jsonarray2::add);
      jsonobject.add(astring[31], jsonarray2);
      jsonobject.add(astring[9], this.v.kAsJsonObject());
      jsonobject.add(astring[1], this.E.XAsJsonObject());
      jsonobject.add(astring[15], this.k.uAsJsonObject());
      jsonobject.add(astring[4], this.y.UAsJsonObject());
      if (i != 0) {
         int j = ProfileManager.sm;
         ProfileManager.sm = ++j;
      }

      return jsonobject;
   }

   public static ClientPreferences LAsN7(JsonObject arg0) {
      ClientPreferences clientpreferences = new ClientPreferences();

      try {
         if (arg0.has("updateAutoCheck")) {
            clientpreferences.S = ProfileCodec.SAsBoolean(arg0.get("updateAutoCheck"));
         }
      } catch (RuntimeException runtimeexception39) {
      }

      try {
         String s = ProfileCodec.MAsString(arg0, "updateSkippedRelease", 128);
         if (s.isEmpty() || s.matches("[A-Za-z0-9][A-Za-z0-9._-]{0,127}")) {
            clientpreferences.J = s;
         }
      } catch (RuntimeException runtimeexception46) {
      }

      try {
         String s1 = ProfileCodec.MAsString(arg0, "updateSeenReceipt", 257);
         if (s1.isEmpty() || s1.matches("[A-Za-z0-9][A-Za-z0-9._-]{0,127}:[A-Za-z0-9][A-Za-z0-9._-]{0,127}")) {
            clientpreferences.c = s1;
         }
      } catch (RuntimeException runtimeexception45) {
      }

      try {
         if (arg0.has("discordPresence")) {
            clientpreferences.u = ProfileCodec.SAsBoolean(arg0.get("discordPresence"));
         }
      } catch (RuntimeException runtimeexception38) {
      }

      try {
         String s2 = ProfileCodec.MAsString(arg0, "skySource", 16);
         if (Set.of("World", "Shader").contains(s2)) {
            clientpreferences.i = s2;
         }
      } catch (RuntimeException runtimeexception37) {
      }

      try {
         clientpreferences.f = WorldTimePreset.Type_d.valueOf(ProfileCodec.MAsString(arg0, "menuSeason", 16));
      } catch (RuntimeException runtimeexception36) {
      }

      try {
         clientpreferences.L = WorldTimePreset.Type_b.valueOf(ProfileCodec.MAsString(arg0, "menuQuality", 16));
      } catch (RuntimeException runtimeexception35) {
      }

      try {
         ProfileCodec.Obf_5819aee9(arg0.get("menuTime"), 0.0, 1.0, false);
         clientpreferences.t = arg0.get("menuTime").getAsDouble();
      } catch (RuntimeException runtimeexception34) {
      }

      try {
         if (arg0.has("cinematicMenu")) {
            clientpreferences.N = ProfileCodec.SAsBoolean(arg0.get("cinematicMenu"));
         }
      } catch (RuntimeException runtimeexception33) {
      }

      try {
         if (arg0.has("customMenu")) {
            clientpreferences.l = ProfileCodec.SAsBoolean(arg0.get("customMenu"));
         }
      } catch (RuntimeException runtimeexception32) {
      }

      try {
         if (arg0.has("clickGuiGradient")) {
            clientpreferences.b = ProfileCodec.SAsBoolean(arg0.get("clickGuiGradient"));
         }
      } catch (RuntimeException runtimeexception31) {
      }

      try {
         if (arg0.has("clickGuiLight")) {
            clientpreferences.M = ProfileCodec.SAsBoolean(arg0.get("clickGuiLight"));
         }
      } catch (RuntimeException runtimeexception30) {
      }

      try {
         String s3 = ProfileCodec.MAsString(arg0, "clickGuiAnimation", 16);
         if (Xb.L.contains(s3)) {
            clientpreferences.A = s3;
         }
      } catch (RuntimeException runtimeexception29) {
      }

      try {
         String s4 = ProfileCodec.MAsString(arg0, "clickGuiCloseAnimation", 16);
         if (Y.contains(s4)) {
            clientpreferences.V = s4;
         }
      } catch (RuntimeException runtimeexception28) {
      }

      try {
         ProfileCodec.Obf_5819aee9(arg0.get("clickGuiDuration"), 100.0, 1000.0, true);
         clientpreferences.n = arg0.get("clickGuiDuration").getAsInt();
      } catch (RuntimeException runtimeexception27) {
      }

      try {
         ProfileCodec.Obf_5819aee9(arg0.get("clickGuiOpacity"), 0.0, 1.0, false);
         clientpreferences.G = arg0.get("clickGuiOpacity").getAsDouble();
      } catch (RuntimeException runtimeexception26) {
      }

      try {
         if (arg0.has("clickGuiScale")) {
            ProfileCodec.Obf_5819aee9(arg0.get("clickGuiScale"), 0.5, 2.0, false);
            clientpreferences.JD = arg0.get("clickGuiScale").getAsDouble();
         }
      } catch (RuntimeException runtimeexception25) {
      }

      try {
         String s5 = ProfileCodec.MAsString(arg0, "clickGuiBackdrop", 16);
         byte AuraEffectDispatcher = 0;

         try {
            AuraEffectDispatcher = (byte)(arg0.get("clickGuiBackdropRevision").getAsInt() >= 2 ? 1 : 0);
         } catch (RuntimeException runtimeexception24) {
         }

         if (s5.equals("Aurora") && AuraEffectDispatcher == 0) {
            ClientLog.XVoidOps("GUI", "Moved the former default Aurora backdrop to None");
         } else if (Q.contains(s5)) {
            clientpreferences.D = s5;
         }
      } catch (RuntimeException runtimeexception44) {
      }

      try {
         if (arg0.has("clickGuiDim")) {
            ProfileCodec.Obf_5819aee9(arg0.get("clickGuiDim"), 0.0, 0.9, false);
            clientpreferences.JE = arg0.get("clickGuiDim").getAsDouble();
         }
      } catch (RuntimeException runtimeexception23) {
      }

      try {
         if (arg0.has("clickGuiBlur")) {
            ProfileCodec.Obf_5819aee9(arg0.get("clickGuiBlur"), 0.0, 4.0, true);
            clientpreferences.o = arg0.get("clickGuiBlur").getAsInt();
         }
      } catch (RuntimeException runtimeexception22) {
      }

      try {
         String s6 = ProfileCodec.MAsString(arg0, "clickGuiBlurArea", 16);
         if (P.contains(s6)) {
            clientpreferences.s = s6;
         }
      } catch (RuntimeException runtimeexception21) {
      }

      try {
         String s7 = ProfileCodec.MAsString(arg0, "clickGuiCardStyle", 16);
         if (K.contains(s7)) {
            clientpreferences.r = s7;
         }
      } catch (RuntimeException runtimeexception20) {
      }

      try {
         String s8 = ProfileCodec.MAsString(arg0, "clickGuiEnabledStyle", 16);
         if (h.contains(s8)) {
            clientpreferences.T = s8;
         }
      } catch (RuntimeException runtimeexception19) {
      }

      try {
         String s9 = ProfileCodec.MAsString(arg0, "clickGuiSwitchStyle", 16);
         if (C.contains(s9)) {
            clientpreferences.d = s9;
         }
      } catch (RuntimeException runtimeexception18) {
      }

      try {
         String s10 = ProfileCodec.MAsString(arg0, "clickGuiSliderStyle", 16);
         if (F.contains(s10)) {
            clientpreferences.R = s10;
         }
      } catch (RuntimeException runtimeexception17) {
      }

      try {
         if (arg0.has("clickGuiRounding")) {
            ProfileCodec.Obf_5819aee9(arg0.get("clickGuiRounding"), 0.0, 2.0, false);
            clientpreferences.X = arg0.get("clickGuiRounding").getAsDouble();
         }
      } catch (RuntimeException runtimeexception16) {
      }

      try {
         if (arg0.has("clickGuiAccentGlow")) {
            clientpreferences.B = ProfileCodec.SAsBoolean(arg0.get("clickGuiAccentGlow"));
         }
      } catch (RuntimeException runtimeexception15) {
      }

      try {
         if (arg0.has("clickGuiRipple")) {
            clientpreferences.z = ProfileCodec.SAsBoolean(arg0.get("clickGuiRipple"));
         }
      } catch (RuntimeException runtimeexception14) {
      }

      try {
         if (arg0.has("clickGuiHoverLift")) {
            clientpreferences.I = ProfileCodec.SAsBoolean(arg0.get("clickGuiHoverLift"));
         }
      } catch (RuntimeException runtimeexception13) {
      }

      try {
         clientpreferences.Jf = NEBULA.AAsB4(ProfileCodec.MAsString(arg0, "background", 32));
      } catch (RuntimeException runtimeexception12) {
      }

      try {
         if (arg0.has("softParticles")) {
            clientpreferences.O = ProfileCodec.SAsBoolean(arg0.get("softParticles"));
         }
      } catch (RuntimeException runtimeexception11) {
      }

      try {
         clientpreferences.a = BloomQuality.Type_w.valueOf(ProfileCodec.MAsString(arg0, "effectsQuality", 16));
      } catch (RuntimeException runtimeexception10) {
      }

      try {
         clientpreferences.Z = ProfileCodec.SAsBoolean(arg0.get("motion"));
      } catch (RuntimeException runtimeexception9) {
      }

      try {
         JsonArray jsonarray = arg0.getAsJsonArray("favorites");
         if (jsonarray.size() <= 1000) {
            for (JsonElement jsonelement : jsonarray) {
               try {
                  clientpreferences.kAsVoid(ProfileCodec.IAsString(jsonelement.getAsString()), true);
               } catch (RuntimeException runtimeexception8) {
               }
            }
         }
      } catch (RuntimeException runtimeexception43) {
      }

      try {
         JsonObject jsonobject = arg0.getAsJsonObject("recent");
         if (jsonobject.size() <= 1000) {
            for (Entry entry : jsonobject.entrySet()) {
               try {
                  ProfileCodec.Obf_5819aee9((JsonElement)entry.getValue(), 1.0, 9.223372036854776E18, true);
                  clientpreferences.oAsVoid((String)entry.getKey(), ((JsonElement)entry.getValue()).getAsLong());
               } catch (RuntimeException runtimeexception7) {
               }
            }
         }
      } catch (RuntimeException runtimeexception42) {
      }

      try {
         clientpreferences.H = ProfileCodec.SAsBoolean(arg0.get("moduleFavoritesOpen"));
      } catch (RuntimeException runtimeexception6) {
      }

      try {
         JsonArray jsonarray1 = arg0.getAsJsonArray("hudLocks");
         if (jsonarray1.size() <= 128) {
            for (JsonElement jsonelement1 : jsonarray1) {
               try {
                  if (jsonelement1.isJsonPrimitive() && jsonelement1.getAsJsonPrimitive().isString()) {
                     clientpreferences.dAsVoid(jsonelement1.getAsString(), true);
                  }
               } catch (RuntimeException runtimeexception5) {
               }
            }
         }
      } catch (RuntimeException runtimeexception41) {
      }

      try {
         JsonArray jsonarray2 = arg0.getAsJsonArray("moduleFavorites");
         if (jsonarray2.size() <= 1000) {
            for (JsonElement jsonelement2 : jsonarray2) {
               try {
                  if (jsonelement2.isJsonPrimitive() && jsonelement2.getAsJsonPrimitive().isString()) {
                     clientpreferences.sAsVoid(jsonelement2.getAsString(), true);
                  }
               } catch (RuntimeException runtimeexception4) {
               }
            }
         }
      } catch (RuntimeException runtimeexception40) {
      }

      try {
         if (arg0.has("settingBinds")) {
            clientpreferences.k = SettingShortcuts.aAsXn(arg0.get("settingBinds"));
         }
      } catch (RuntimeException runtimeexception3) {
         ClientLog.oAsVoid("Input", "Invalid setting shortcuts ignored: {}", runtimeexception3.toString());
      }

      try {
         if (arg0.has("legacyClickGui")) {
            clientpreferences.y = PanelLayoutCodec.OAsD2(arg0.getAsJsonObject("legacyClickGui"));
         }
      } catch (RuntimeException runtimeexception2) {
         ClientLog.oAsVoid("GUI", "Invalid legacy ClickGUI preference ignored: {}", runtimeexception2.toString());
      }

      try {
         if (arg0.has("israelMode")) {
            clientpreferences.v = AppearanceRestoreJournal.sAsX5(arg0.getAsJsonObject("israelMode"));
         }
      } catch (RuntimeException runtimeexception1) {
         ClientLog.oAsVoid("Israel mode", "Invalid local preference ignored: {}", runtimeexception1.toString());
      }

      String s11 = arg0.has("preset") ? "preset" : "moonMode";

      try {
         if (arg0.has(s11)) {
            clientpreferences.E = ActiveProfileJournal.FAsAs(arg0.getAsJsonObject(s11));
            if (!arg0.has("preset")) {
               ClientLog.XVoidOps("lunex Preset", "Loaded legacy cosmetic preset journal; next preference save uses preset");
            }
         }
      } catch (RuntimeException runtimeexception) {
         ClientLog.oAsVoid("lunex Preset", "Invalid local preference ignored: {}", runtimeexception.toString());
      }

      return clientpreferences;
   }
}
