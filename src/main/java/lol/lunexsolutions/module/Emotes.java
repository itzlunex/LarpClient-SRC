package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.EmoteCatalog;
import lol.lunexsolutions.EmoteWheelScreen;
import lol.lunexsolutions.EmotecraftJsonReader;
import lol.lunexsolutions.KeybindNames;
import lol.lunexsolutions.du;
import lol.lunexsolutions.o6;
import lol.lunexsolutions.p5;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import net.minecraft.class_10055;
import net.minecraft.class_10185;
import net.minecraft.class_11890;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_408;
import net.minecraft.class_437;
import net.minecraft.class_5498;
import net.minecraft.class_746;
import net.minecraft.class_1140.class_11518;

public final class Emotes extends Module {
   private static final int G = 3;
   private static final int c = 4;
   private static Emotes T;
   public final KeybindSetting F = this.addSetting(new KeybindSetting("Wheel Key", "Hold to open the emote wheel, release over an emote to play it", 66));
   private final ModeSetting[] g = new ModeSetting[]{
      this.addSetting(new ModeSetting("Slot 1", "Top emote on the wheel", "Take the L", EmoteCatalog.wAsStringArray())),
      this.addSetting(new ModeSetting("Slot 2", "Right emote on the wheel", "Floss", EmoteCatalog.wAsStringArray())),
      this.addSetting(new ModeSetting("Slot 3", "Bottom emote on the wheel", "Maybach Bounce", EmoteCatalog.wAsStringArray())),
      this.addSetting(new ModeSetting("Slot 4", "Left emote on the wheel", "Money Spread", EmoteCatalog.wAsStringArray()))
   };
   public final BooleanSetting k = this.addSetting(new BooleanSetting("Third Person", "Switch to third person while an emote plays, then switch back", true));
   public final NumberSetting x = this.addSetting(
      new NumberSetting(
         "Music Volume",
         "Loudness of your emote songs from the emote music resource pack; 0% is silent. Players and Master sliders also apply",
         0.3,
         0.0,
         1.0,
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
   private EmotecraftJsonReader I;
   private EmoteCatalog.Type_a q;
   private String K = "";
   private int Q;
   private int U;
   private boolean s;
   private boolean n;
   private boolean f;
   private class_5498 N = class_5498.field_26664;
   private class_5498 L = class_5498.field_26665;
   private final float[] w;
   private float y;
   private int O;
   private Object z;
   private Object v;
   private du m;
   public static boolean B;
   private static final String[] a = new String[]{"none", "none", "Emotes", "Playing {} from slot {} (camera switch={}, prop={})"};

   public Emotes() {
      super("Emotes", "Hold a key to pick an emote from a wheel, like Fortnite", Category.RENDER, -1);
      this.w = new float[EmotecraftJsonReader.O];
      T = this;
   }

   public static Emotes gAsEmotes() {
      return T;
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(lol.lunexsolutions.module.k.RENDER_ONLY);
   }

   public List<String> TAsList() {
      return Arrays.stream(this.g).map(Setting::getValue).toList();
   }

   public int hAsInt() {
      return this.F.getValue();
   }

   public boolean qAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(381) == 2007819457 ? this.I != null && !this.s : false;
   }

   public String TAsString() {
      return this.qAsBoolean() ? this.K : "";
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(382) != 1983844277) {
         throw new AuthorizationChangedException();
      } else {
         this.n = this.QAsBoolean();
         ClientLog.XAsVoid("Emotes", "Ready; wheel key={}, slots={}", this.F.getValue(), this.TAsList());
      }
   }

   @Override
   public void onDisable() {
      if (getMc().field_1755 instanceof EmoteWheelScreen emotewheelscreen) {
         emotewheelscreen.method_25419();
      }

      this.mAsVoid("module disabled");
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(383) == 850123582) {
         class_310 class_310 = getMc();
         byte b0 = (byte)(this.QAsBoolean() ? 1 : 0);
         if (RecoveredRuntimeOperations.m4(b0, 0, 1328784306) == 0
            && RecoveredRuntimeOperations.m4(this.n, 0, 2076083800) == 0
            && class_310.field_1755 == null
            && class_310.method_18506() == null
            && RecoveredRuntimeOperations.m4(class_310.method_1569(), 0, 801885840) == 0
            && class_310.field_1724 != null
            && RecoveredRuntimeOperations.m4(class_310.field_1724.method_5805(), 0, 1538979889) == 0) {
            class_310.method_1507(new EmoteWheelScreen(this));
            ClientLog.XAsVoid("Emotes", "Wheel opened");
         }

         this.n = b0 != 0;
         this.RAsVoid();
      }
   }

   private boolean QAsBoolean() {
      class_310 class_310 = getMc();
      return class_310.method_22683() != null && KeybindNames.sAsBoolean(class_310.method_22683().method_4490(), this.F.getValue());
   }

   public void IAsVoid(int arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(384) == 627304158 && arg1 >= 0 && arg1 < this.g.length && this.isRuntimeActive() && this.isInGame()
         )
       {
         EmoteCatalog.Type_a emotecatalog$type_a = EmoteCatalog.LAsA2_Type_a(this.g[arg1].getValue());
         if (emotecatalog$type_a != null) {
            EmotecraftJsonReader emotecraftjsonreader = EmoteCatalog.pAsNh(emotecatalog$type_a);
            if (emotecraftjsonreader != null) {
               class_310 class_310 = getMc();
               class_746 class_746 = class_310.field_1724;
               this.I = emotecraftjsonreader;
               this.q = emotecatalog$type_a;
               this.K = emotecatalog$type_a.label();
               this.Q = this.U = 0;
               this.s = false;
               this.z = class_746;
               this.v = class_310.field_1687;
               this.O = class_746.field_6235;
               this.y = class_746.method_36454();
               this.yAsVoid(emotecatalog$type_a);
               this.kAsVoid(emotecatalog$type_a);
               String[] astring = a;
               String s = astring[2];
               String s1 = astring[3];
               Object[] aobject = new Object[]{this.K, (arg1 | 1) + (arg1 & 1), null, null};
               Object object;
               if (this.f) {
                  object = this.L;
               } else {
                  astring = a;
                  object = astring[0];
               }

               aobject[2] = object;
               aobject[3] = emotecatalog$type_a.prop() == null ? a[1] : emotecatalog$type_a.prop();
               ClientLog.GAsVoid(s, s1, aobject);
            }
         }
      }
   }

   private void kAsVoid(EmoteCatalog.Type_a arg1) {
      class_315 class_315 = getMc().field_1690;
      class_5498 class_5498 = class_315.method_31044();
      class_5498 class_5498x = arg1.prop() != null ? class_5498.field_26666 : class_5498.field_26665;
      int i = this.f && class_5498 == this.L ? 1 : 0;
      int j = class_5498.method_31034() || i != 0 || arg1.prop() != null && class_5498 == class_5498.field_26665 ? 1 : 0;
      if (this.k.getValue() && p5.NAsP5_Type_u() == p5.Type_u.NONE && j != 0 && class_5498 != class_5498x) {
         if (i == 0) {
            this.N = class_5498;
         }

         class_315.method_31043(class_5498x);
         this.f = true;
         this.L = class_5498x;
      }
   }

   public void kAsVoid(String arg1) {
      if (this.I != null && !this.s) {
         this.s = true;
         this.U = 0;
         if (this.m != null) {
            this.m.fAsVoid();
         }

         this.NAsVoid();
         ClientLog.GAsVoid("Emotes", "Stopped {} after {} ticks: {}", this.K, this.Q, arg1);
      }
   }

   private void mAsVoid(String arg1) {
      if (this.I != null && !this.s) {
         ClientLog.GAsVoid("Emotes", "Stopped {} after {} ticks: {}", this.K, this.Q, arg1);
      }

      this.NAsVoid();
      this.iAsVoid();
      this.I = null;
      this.q = null;
      this.K = "";
      this.s = false;
      this.z = this.v = null;
   }

   private void yAsVoid(EmoteCatalog.Type_a arg1) {
      this.iAsVoid();
      if (!(this.x.getValue() <= 0.0)) {
         if (getMc().method_1483().method_4869(arg1.music()) == null) {
            ClientLog.XAsVoid("Emotes", "No music for {}: add {} with the emote music resource pack", arg1.label(), arg1.music());
         } else {
            du du = new du(arg1, this.x::getValue, 4);

            try {
               class_11518 class_11518 = getMc().method_1483().method_4873(du);
               this.m = du;
               ClientLog.XAsVoid("Emotes", "Music {} started at {}% volume: {}", arg1.music(), Math.round(this.x.getValue() * 100.0), class_11518);
            } catch (RuntimeException runtimeexception) {
               ClientLog.hAsVoid("Emotes", "Emote music failed to start; the dance plays silently, reload resources to retry", runtimeexception);
            }
         }
      }
   }

   private void iAsVoid() {
      if (this.m != null) {
         du du = this.m;
         this.m = null;

         try {
            getMc().method_1483().method_4870(du);
         } catch (RuntimeException runtimeexception) {
            ClientLog.hAsVoid("Emotes", "Emote music stop failed; it ends with the sound engine", runtimeexception);
         }
      }
   }

   private void NAsVoid() {
      class_315 class_315 = getMc().field_1690;
      if (this.f && class_315.method_31044() == this.L) {
         class_315.method_31043(this.N);
      }

      this.f = false;
   }

   private void RAsVoid() {
      if (this.I != null) {
         class_310 class_310 = getMc();
         class_746 class_746 = class_310.field_1724;
         if (class_746 == null || class_746 != this.z || class_310.field_1687 != this.v || !class_746.method_5805()) {
            this.mAsVoid("world or player changed");
         } else if (this.s) {
            if (++this.U >= 4) {
               this.mAsVoid("blend finished");
            }
         } else {
            this.Q++;
            String s = this.MAsString(class_746);
            if (s != null) {
               this.kAsVoid(s);
            } else if (this.I.XAsBoolean(this.Q)) {
               this.kAsVoid("emote finished");
            }
         }
      }
   }

   private String MAsString(class_746 arg1) {
      class_10185 class_10185 = arg1.field_3913.field_54155;
      if (class_10185.comp_3159() || class_10185.comp_3160() || class_10185.comp_3161() || class_10185.comp_3162()) {
         return "movement input";
      } else if (class_10185.comp_3163()) {
         return "jump";
      } else if (class_10185.comp_3164()) {
         return "sneak";
      } else {
         int i = arg1.field_6235;
         int j = i > this.O ? 1 : 0;
         this.O = i;
         if (j != 0) {
            return "took damage";
         } else if (!arg1.field_6252 && !arg1.method_6115()) {
            return !arg1.method_5765() && !arg1.method_6128() && !arg1.method_5681() && !arg1.method_6113() && !arg1.method_31549().field_7479
               ? null
               : "pose changed";
         } else {
            return "attack or item use";
         }
      }
   }

   public static void gAsVoid(class_11890 arg0, class_10055 arg1, float arg2) {
      if (T != null && T.isEnabled() && RecoveredRuntimeOperations.m2(385) == 596767639) {
         o6 o6 = (o6)arg1;
         Emotes emotes = T;
         if (emotes != null && emotes.I != null && emotes.isRuntimeActive() && arg0 == getMc().field_1724) {
            float f = emotes.ZAsFloat(arg2);
            o6.lunex$setEmoteWeight(f);
            if (!(f <= 0.0F)) {
               int i = emotes.Q;
               float f1 = emotes.s ? 0.0F : arg2;
               emotes.I.aAsVoid(i, f1, o6.lunex$emoteSample());
               o6.lunex$setEmoteProp(emotes.q.prop(), emotes.I.bAsFloat(i, f1));
               class_437 class_437 = getMc().field_1755;
               if (class_437 == null || class_437 instanceof class_408 || class_437 instanceof EmoteWheelScreen) {
                  arg1.field_53446 = emotes.y;
                  arg1.field_53447 = 0.0F;
                  arg1.field_53448 = 0.0F;
               }
            }
         } else {
            o6.lunex$setEmoteWeight(0.0F);
            o6.lunex$setEmoteProp(null, 0.0F);
         }
      }
   }

   private float ZAsFloat(float arg1) {
      float f = Math.min(1.0F, (this.Q + (this.s ? 0.0F : arg1)) / 3.0F);
      float f1 = this.s ? 1.0F - Math.min(1.0F, (this.U + arg1) / 4.0F) : 1.0F;
      float f2 = Math.min(f, f1);
      return f2 * f2 * (3.0F - 2.0F * f2);
   }

   public static Emotes.Type_d rAsEmotes_Type_d(float arg0) {
      Emotes emotes = T;
      if (emotes != null && emotes.I != null && emotes.q != null && emotes.q.prop() != null && !emotes.q.handProp() && emotes.isRuntimeActive()) {
         class_746 class_746 = getMc().field_1724;
         if (class_746 != null && class_746 == emotes.z) {
            emotes.I.aAsVoid(emotes.Q, emotes.s ? 0.0F : arg0, emotes.w);
            int i = EmotecraftJsonReader.Type_r.PROP.ordinal() * 10;
            float[] afloat = new float[7];

            for (int j = 0; j < 7; j++) {
               float f = emotes.w[i + (j == 6 ? 7 : j)];
               afloat[j] = Float.isNaN(f) ? (j == 6 ? 1 : 0) : f;
            }

            float f1 = emotes.s ? Math.min(1.0F, (emotes.U + arg0) / 4.0F) : 0.0F;
            float f2 = 1.0F - f1 * f1 * (3.0F - 2.0F * f1);
            return new Emotes.Type_d(
               emotes.q.prop(),
               class_746.method_30950(arg0),
               emotes.y,
               class_746.method_55693(),
               afloat,
               f2,
               emotes.Q + (emotes.s ? 0.0F : arg0),
               emotes.s ? emotes.U + arg0 : 0.0F,
               emotes.s
            );
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean LAsBoolean(class_10055 arg0) {
      return T != null && T.isEnabled() && RecoveredRuntimeOperations.m2(386) == 948492166 ? arg0 instanceof o6 o6 && o6.lunex$emoteWeight() > 0.0F : false;
   }

   @Override
   public String getStatus() {
      if (!this.isRuntimeActive()) {
         return "Idle";
      } else {
         int i = this.F.getValue();
         if (this.qAsBoolean()) {
            return this.K;
         } else {
            return i < 0 ? "Wheel key unbound" : "Hold " + KeybindNames.eAsString(i);
         }
      }
   }

   public record Type_d(String prop, class_243 feet, float facing, float avatarScale, float[] track, float fade, float age, float stopAge, boolean stopping) {
   }
}
