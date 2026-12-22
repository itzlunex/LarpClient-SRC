package lol.lunexsolutions;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import java.util.Map.Entry;

public final class EmotecraftJsonReader {
   public static final int r = 0;
   public static final int D = 1;
   public static final int q = 2;
   public static final int t = 3;
   public static final int z = 4;
   public static final int L = 5;
   public static final int P = 6;
   public static final int Y = 7;
   public static final int S = 8;
   public static final int C = 9;
   public static final int j = 10;
   public static final int O = EmotecraftJsonReader.Type_r.values().length * 10;
   private static final String[] T = new String[]{"x", "y", "z", "pitch", "yaw", "roll", "bend", "scale", "spread", "hold"};
   private static final float[][] x = new float[][]{
      {0.0F, 0.0F, 0.0F},
      {0.0F, 0.0F, 0.0F},
      {-5.0F, 2.0F, 0.0F},
      {5.0F, 2.0F, 0.0F},
      {-1.9F, 12.0F, 0.1F},
      {1.9F, 12.0F, 0.1F},
      {0.0F, 0.0F, 0.0F},
      {0.0F, 0.0F, 0.0F}
   };
   public final String d;
   public final String Q;
   public final int M;
   public final int y;
   public final int g;
   public final int i;
   public final boolean e;
   private final boolean s;
   private final EmotecraftJsonReader.Type_c[] I = new EmotecraftJsonReader.Type_c[O];
   private final Set<String> K = new TreeSet<>();

   private EmotecraftJsonReader(String arg1, String arg2, int arg3, int arg4, int arg5, boolean arg6, int arg7, boolean arg8) {
      this.d = arg1;
      this.Q = arg2;
      this.M = arg3;
      this.y = arg4;
      this.g = arg5;
      this.e = arg6;
      this.i = arg7;
      this.s = arg8;
   }

   public static EmotecraftJsonReader nAsNh(Reader arg0, EmotecraftJsonReader.Type_a arg1) {
      JsonObject jsonobject = JsonParser.parseReader(arg0).getAsJsonObject();
      if (!jsonobject.has("emote")) {
         throw new IllegalArgumentException("Only Emotecraft JSON emotes are supported");
      } else {
         int i = jsonobject.has("version") ? jsonobject.get("version").getAsInt() : 1;
         if (i > 3) {
            throw new IllegalArgumentException("Unsupported emote version " + i);
         } else {
            JsonObject jsonobject1 = jsonobject.getAsJsonObject("emote");
            int j = jsonobject1.has("beginTick") ? jsonobject1.get("beginTick").getAsInt() : 0;
            int k = jsonobject1.get("endTick").getAsInt();
            if (k <= 0) {
               throw new IllegalArgumentException("endTick must be positive");
            } else {
               int l = jsonobject1.has("isLoop") && jsonobject1.has("returnTick") && jsonobject1.get("isLoop").getAsBoolean() ? 1 : 0;
               int i1 = l != 0 ? jsonobject1.get("returnTick").getAsInt() : 0;
               int j1 = jsonobject1.has("stopTick") ? jsonobject1.get("stopTick").getAsInt() : k;
               if (arg1 != null) {
                  l = 1;
                  i1 = arg1.returnTick();
                  k = arg1.endTick();
                  j1 = k + 1;
               }

               if (l == 0 || i1 >= 0 && i1 <= k) {
                  int k1 = jsonobject1.has("degrees") && !jsonobject1.get("degrees").getAsBoolean() ? 0 : 1;
                  int l1 = jsonobject1.has("easeBeforeKeyframe") && jsonobject1.get("easeBeforeKeyframe").getAsBoolean() ? 1 : 0;
                  EmotecraftJsonReader emotecraftjsonreader = new EmotecraftJsonReader(
                     iAsString(jsonobject, "name"), iAsString(jsonobject, "author"), j, k, j1, l != 0, i1, l1 != 0
                  );

                  for (JsonElement jsonelement : jsonobject1.getAsJsonArray("moves")) {
                     JsonObject jsonobject2 = jsonelement.getAsJsonObject();
                     int i2 = jsonobject2.get("tick").getAsInt();
                     EmotecraftJsonReader.Type_j emotecraftjsonreader$type_j = EmotecraftJsonReader.Type_j.QAsNh_Type_j(
                        jsonobject2.has("easing") ? jsonobject2.get("easing").getAsString() : "linear"
                     );
                     if (emotecraftjsonreader$type_j == null) {
                        emotecraftjsonreader.K.add("easing " + jsonobject2.get("easing").getAsString());
                        emotecraftjsonreader$type_j = EmotecraftJsonReader.Type_j.LINEAR;
                     }

                     int j2 = jsonobject2.has("turn") ? jsonobject2.get("turn").getAsInt() : 0;

                     for (Entry entry : jsonobject2.entrySet()) {
                        if (((JsonElement)entry.getValue()).isJsonObject()) {
                           EmotecraftJsonReader.Type_r emotecraftjsonreader$type_r = PAsNh_Type_r((String)entry.getKey(), i);
                           if (emotecraftjsonreader$type_r == null) {
                              emotecraftjsonreader.K.add((String)entry.getKey());
                           } else {
                              for (Entry entry1 : ((JsonElement)entry.getValue()).getAsJsonObject().entrySet()) {
                                 int k2 = Arrays.asList(T).indexOf(entry1.getKey());
                                 if (k2 >= 0
                                    && (k2 != 6 || DAsBoolean(emotecraftjsonreader$type_r))
                                    && (k2 < 7 || emotecraftjsonreader$type_r == EmotecraftJsonReader.Type_r.PROP)) {
                                    float f = ((JsonElement)entry1.getValue()).getAsFloat();
                                    if (Float.isNaN(f)) {
                                       throw new IllegalArgumentException("Keyframe value is NaN");
                                    }

                                    int l2 = (k2 < 3 || k2 > 6) && k2 != 8 ? 0 : 1;
                                    if (l2 != 0 && k1 != 0) {
                                       f *= 0.017453292F;
                                    }

                                    float f1 = l2 != 0 && j2 != 0 ? f + (float)(6.283185307179586 * j2) : f;
                                    emotecraftjsonreader.vAsNh_Type_c(emotecraftjsonreader$type_r, k2).aAsVoid(i2, f, f1, emotecraftjsonreader$type_j);
                                 } else {
                                    emotecraftjsonreader.K.add((String)entry.getKey() + "." + (String)entry1.getKey());
                                 }
                              }
                           }
                        }
                     }
                  }

                  return emotecraftjsonreader;
               } else {
                  throw new IllegalArgumentException("returnTick must be within 0..endTick");
               }
            }
         }
      }
   }

   private static String iAsString(JsonObject arg0, String arg1) {
      return arg0.has(arg1) && arg0.get(arg1).isJsonPrimitive() ? arg0.get(arg1).getAsString() : "";
   }

   private static EmotecraftJsonReader.Type_r PAsNh_Type_r(String arg0, int arg1) {
      return switch (arg0) {
         case "head" -> EmotecraftJsonReader.Type_r.HEAD;
         case "torso" -> arg1 < 3 ? EmotecraftJsonReader.Type_r.BODY : EmotecraftJsonReader.Type_r.TORSO;
         case "body" -> EmotecraftJsonReader.Type_r.BODY;
         case "rightArm" -> EmotecraftJsonReader.Type_r.RIGHT_ARM;
         case "leftArm" -> EmotecraftJsonReader.Type_r.LEFT_ARM;
         case "rightLeg" -> EmotecraftJsonReader.Type_r.RIGHT_LEG;
         case "leftLeg" -> EmotecraftJsonReader.Type_r.LEFT_LEG;
         case "prop" -> EmotecraftJsonReader.Type_r.PROP;
         default -> null;
      };
   }

   public static boolean DAsBoolean(EmotecraftJsonReader.Type_r arg0) {
      return arg0 == EmotecraftJsonReader.Type_r.RIGHT_ARM
         || arg0 == EmotecraftJsonReader.Type_r.LEFT_ARM
         || arg0 == EmotecraftJsonReader.Type_r.RIGHT_LEG
         || arg0 == EmotecraftJsonReader.Type_r.LEFT_LEG;
   }

   private EmotecraftJsonReader.Type_c vAsNh_Type_c(EmotecraftJsonReader.Type_r arg1, int arg2) {
      int i = arg1.ordinal() * 10 + arg2;
      if (this.I[i] == null) {
         this.I[i] = new EmotecraftJsonReader.Type_c(arg2 < 3 ? x[arg1.ordinal()][arg2] : (arg2 == 7 ? 1.0F : 0.0F));
      }

      return this.I[i];
   }

   public Set<String> EAsSet() {
      return Set.copyOf(this.K);
   }

   public boolean OAsBoolean(EmotecraftJsonReader.Type_r arg1, int arg2) {
      return this.I[arg1.ordinal() * 10 + arg2] != null;
   }

   public int UAsInt(int arg1) {
      return this.e && arg1 > this.y ? this.i + (arg1 - this.y - 1) % (this.y - this.i + 1) : arg1;
   }

   public boolean GAsBoolean(int arg1) {
      return this.e && arg1 > this.y;
   }

   public float bAsFloat(int arg1, float arg2) {
      return !this.e ? 0.0F : (this.UAsInt(arg1) + arg2 - this.i) / (this.y - this.i + 1);
   }

   public boolean XAsBoolean(int arg1) {
      return !this.e && arg1 >= this.g;
   }

   public void aAsVoid(int arg1, float arg2, float[] arg3) {
      int i = this.UAsInt(arg1);
      boolean flag = this.GAsBoolean(arg1);

      for (int j = 0; j < O; j++) {
         arg3[j] = this.I[j] == null ? 0.0F / 0.0F : this.YAsFloat(this.I[j], i, arg2, flag);
      }
   }

   private float YAsFloat(EmotecraftJsonReader.Type_c arg1, int arg2, float arg3, boolean arg4) {
      List list = arg1.K;
      int i = this.y - this.i + 1;
      EmotecraftJsonReader.Type_g emotecraftjsonreader$type_g = null;
      EmotecraftJsonReader.Type_g emotecraftjsonreader$type_g1 = null;
      int j = 0;
      int k = 0;

      for (int l = list.size() - 1; l >= 0; l--) {
         EmotecraftJsonReader.Type_g emotecraftjsonreader$type_g2 = (EmotecraftJsonReader.Type_g)list.get(l);
         if (emotecraftjsonreader$type_g2.tick <= arg2
            && (!this.e || emotecraftjsonreader$type_g2.tick <= this.y)
            && (!arg4 || emotecraftjsonreader$type_g2.tick >= this.i)) {
            emotecraftjsonreader$type_g = emotecraftjsonreader$type_g2;
            j = emotecraftjsonreader$type_g2.tick;
            break;
         }
      }

      for (Object _o : list) {
         EmotecraftJsonReader.Type_g emotecraftjsonreader$type_g3 = (EmotecraftJsonReader.Type_g)_o;
         if (emotecraftjsonreader$type_g3.tick > arg2 && (!this.e || emotecraftjsonreader$type_g3.tick <= this.y)) {
            emotecraftjsonreader$type_g1 = emotecraftjsonreader$type_g3;
            k = emotecraftjsonreader$type_g3.tick;
            break;
         }
      }

      if (this.e && emotecraftjsonreader$type_g == null && arg4) {
         emotecraftjsonreader$type_g = this.xAsNh_Type_g(list);
         if (emotecraftjsonreader$type_g != null) {
            j = emotecraftjsonreader$type_g.tick - i;
         }
      }

      if (this.e && emotecraftjsonreader$type_g1 == null) {
         emotecraftjsonreader$type_g1 = this.FAsNh_Type_g(list);
         if (emotecraftjsonreader$type_g1 != null) {
            k = emotecraftjsonreader$type_g1.tick + i;
         }
      }

      if (emotecraftjsonreader$type_g == null) {
         emotecraftjsonreader$type_g = new EmotecraftJsonReader.Type_g(this.M, arg1.a, arg1.a, EmotecraftJsonReader.Type_j.LINEAR);
         j = this.M;
      }

      if (emotecraftjsonreader$type_g1 == null) {
         return emotecraftjsonreader$type_g.depart;
      } else if (k <= j) {
         return emotecraftjsonreader$type_g.depart;
      } else {
         float f = Math.clamp((arg2 + arg3 - j) / (k - j), 0.0F, 1.0F);
         float f1 = (this.s ? emotecraftjsonreader$type_g1.ease : emotecraftjsonreader$type_g.ease).PAsFloat(f);
         return emotecraftjsonreader$type_g.depart + (emotecraftjsonreader$type_g1.arrive - emotecraftjsonreader$type_g.depart) * f1;
      }
   }

   private EmotecraftJsonReader.Type_g FAsNh_Type_g(List<EmotecraftJsonReader.Type_g> arg1) {
      for (EmotecraftJsonReader.Type_g emotecraftjsonreader$type_g : arg1) {
         if (emotecraftjsonreader$type_g.tick >= this.i && emotecraftjsonreader$type_g.tick <= this.y) {
            return emotecraftjsonreader$type_g;
         }
      }

      return null;
   }

   private EmotecraftJsonReader.Type_g xAsNh_Type_g(List<EmotecraftJsonReader.Type_g> arg1) {
      for (int i = arg1.size() - 1; i >= 0; i--) {
         EmotecraftJsonReader.Type_g emotecraftjsonreader$type_g = arg1.get(i);
         if (emotecraftjsonreader$type_g.tick >= this.i && emotecraftjsonreader$type_g.tick <= this.y) {
            return emotecraftjsonreader$type_g;
         }
      }

      return null;
   }

   public record Type_a(int returnTick, int endTick) {
   }

   private static final class Type_c {
      final float a;
      final List<EmotecraftJsonReader.Type_g> K = new ArrayList<>();

      Type_c(float arg1) {
         this.a = arg1;
      }

      void aAsVoid(int arg1, float arg2, float arg3, EmotecraftJsonReader.Type_j arg4) {
         int i = 0;

         while (i < this.K.size() && this.K.get(i).tick < arg1) {
            i++;
         }

         if (i < this.K.size() && this.K.get(i).tick == arg1) {
            this.K.set(i, new EmotecraftJsonReader.Type_g(arg1, this.K.get(i).arrive, arg3, arg4));
         } else {
            this.K.add(i, new EmotecraftJsonReader.Type_g(arg1, arg2, arg3, arg4));
         }
      }
   }

   private record Type_g(int tick, float arrive, float depart, EmotecraftJsonReader.Type_j ease) {
   }

   public static enum Type_j {
      LINEAR,
      CONSTANT,
      EASEINSINE,
      EASEOUTSINE,
      EASEINOUTSINE,
      EASEINQUAD,
      EASEOUTQUAD,
      EASEINOUTQUAD,
      EASEINCUBIC,
      EASEOUTCUBIC,
      EASEINOUTCUBIC,
      EASEINQUART,
      EASEOUTQUART,
      EASEINOUTQUART,
      EASEINQUINT,
      EASEOUTQUINT,
      EASEINOUTQUINT,
      EASEINEXPO,
      EASEOUTEXPO,
      EASEINOUTEXPO,
      EASEINCIRC,
      EASEOUTCIRC,
      EASEINOUTCIRC,
      EASEINBACK,
      EASEOUTBACK,
      EASEINOUTBACK,
      EASEINELASTIC,
      EASEOUTELASTIC,
      EASEINOUTELASTIC,
      EASEINBOUNCE,
      EASEOUTBOUNCE,
      EASEINOUTBOUNCE;

      static EmotecraftJsonReader.Type_j QAsNh_Type_j(String arg0) {
         String s = arg0.toUpperCase(Locale.ROOT).replace("_", "");
         if (s.equals("STEP")) {
            return CONSTANT;
         } else {
            for (EmotecraftJsonReader.Type_j emotecraftjsonreader$type_j : values()) {
               if (emotecraftjsonreader$type_j.name().equals(s)) {
                  return emotecraftjsonreader$type_j;
               }
            }

            return null;
         }
      }

      public float PAsFloat(float arg1) {
         double d0 = arg1;
         double PDoubleOps = 1.70158;
         double d2 = PDoubleOps * 1.525;
         double d3 = PDoubleOps + 1.0;
         double VoidPredicate3 = 2.0943951023931953;
         double Obf_37bd83b7 = 1.3962634015954636;

         return switch (this) {
            case LINEAR -> (float)d0;
            case CONSTANT -> 0.0F;
            case EASEINSINE -> (float)(1.0 - Math.cos(d0 * 3.141592653589793 / 2.0));
            case EASEOUTSINE -> (float)Math.sin(d0 * 3.141592653589793 / 2.0);
            case EASEINOUTSINE -> (float)(-(Math.cos(3.141592653589793 * d0) - 1.0) / 2.0);
            case EASEINQUAD -> (float)(d0 * d0);
            case EASEOUTQUAD -> (float)(1.0 - (1.0 - d0) * (1.0 - d0));
            case EASEINOUTQUAD -> d0 < 0.5 ? (float)(2.0 * d0 * d0) : (float)(1.0 - Math.pow(-2.0 * d0 + 2.0, 2.0) / 2.0);
            case EASEINCUBIC -> (float)(d0 * d0 * d0);
            case EASEOUTCUBIC -> (float)(1.0 - Math.pow(1.0 - d0, 3.0));
            case EASEINOUTCUBIC -> d0 < 0.5 ? (float)(4.0 * d0 * d0 * d0) : (float)(1.0 - Math.pow(-2.0 * d0 + 2.0, 3.0) / 2.0);
            case EASEINQUART -> (float)Math.pow(d0, 4.0);
            case EASEOUTQUART -> (float)(1.0 - Math.pow(1.0 - d0, 4.0));
            case EASEINOUTQUART -> d0 < 0.5 ? (float)(8.0 * Math.pow(d0, 4.0)) : (float)(1.0 - Math.pow(-2.0 * d0 + 2.0, 4.0) / 2.0);
            case EASEINQUINT -> (float)Math.pow(d0, 5.0);
            case EASEOUTQUINT -> (float)(1.0 - Math.pow(1.0 - d0, 5.0));
            case EASEINOUTQUINT -> d0 < 0.5 ? (float)(16.0 * Math.pow(d0, 5.0)) : (float)(1.0 - Math.pow(-2.0 * d0 + 2.0, 5.0) / 2.0);
            case EASEINEXPO -> d0 == 0.0 ? 0.0F : (float)Math.pow(2.0, 10.0 * d0 - 10.0);
            case EASEOUTEXPO -> d0 == 1.0 ? 1.0F : (float)(1.0 - Math.pow(2.0, -10.0 * d0));
            case EASEINOUTEXPO -> d0 == 0.0 || d0 == 1.0
               ? (float)d0
               : (d0 < 0.5 ? (float)(Math.pow(2.0, 20.0 * d0 - 10.0) / 2.0) : (float)((2.0 - Math.pow(2.0, -20.0 * d0 + 10.0)) / 2.0));
            case EASEINCIRC -> (float)(1.0 - Math.sqrt(1.0 - d0 * d0));
            case EASEOUTCIRC -> (float)Math.sqrt(1.0 - Math.pow(d0 - 1.0, 2.0));
            case EASEINOUTCIRC -> d0 < 0.5
               ? (float)((1.0 - Math.sqrt(1.0 - Math.pow(2.0 * d0, 2.0))) / 2.0)
               : (float)((Math.sqrt(1.0 - Math.pow(-2.0 * d0 + 2.0, 2.0)) + 1.0) / 2.0);
            case EASEINBACK -> (float)(d3 * d0 * d0 * d0 - PDoubleOps * d0 * d0);
            case EASEOUTBACK -> (float)(1.0 + d3 * Math.pow(d0 - 1.0, 3.0) + PDoubleOps * Math.pow(d0 - 1.0, 2.0));
            case EASEINOUTBACK -> d0 < 0.5
               ? (float)(Math.pow(2.0 * d0, 2.0) * ((d2 + 1.0) * 2.0 * d0 - d2) / 2.0)
               : (float)((Math.pow(2.0 * d0 - 2.0, 2.0) * ((d2 + 1.0) * (d0 * 2.0 - 2.0) + d2) + 2.0) / 2.0);
            case EASEINELASTIC -> d0 != 0.0 && d0 != 1.0 ? (float)(-Math.pow(2.0, 10.0 * d0 - 10.0) * Math.sin((d0 * 10.0 - 10.75) * VoidPredicate3)) : (float)d0;
            case EASEOUTELASTIC -> d0 != 0.0 && d0 != 1.0 ? (float)(Math.pow(2.0, -10.0 * d0) * Math.sin((d0 * 10.0 - 0.75) * VoidPredicate3) + 1.0) : (float)d0;
            case EASEINOUTELASTIC -> d0 == 0.0 || d0 == 1.0
               ? (float)d0
               : (
                  d0 < 0.5
                     ? (float)(-(Math.pow(2.0, 20.0 * d0 - 10.0) * Math.sin((20.0 * d0 - 11.125) * Obf_37bd83b7)) / 2.0)
                     : (float)(Math.pow(2.0, -20.0 * d0 + 10.0) * Math.sin((20.0 * d0 - 11.125) * Obf_37bd83b7) / 2.0 + 1.0)
               );
            case EASEINBOUNCE -> (float)(1.0 - fAsDouble(1.0 - d0));
            case EASEOUTBOUNCE -> (float)fAsDouble(d0);
            case EASEINOUTBOUNCE -> d0 < 0.5 ? (float)((1.0 - fAsDouble(1.0 - 2.0 * d0)) / 2.0) : (float)((1.0 + fAsDouble(2.0 * d0 - 1.0)) / 2.0);
         };
      }

      private static double fAsDouble(double arg0) {
         double d0 = 7.5625;
         double PDoubleOps = 2.75;
         if (arg0 < 1.0 / PDoubleOps) {
            return d0 * arg0 * arg0;
         } else if (arg0 < 2.0 / PDoubleOps) {
            double VoidPredicate3;
            return d0 * (VoidPredicate3 = arg0 - 1.5 / PDoubleOps) * VoidPredicate3 + 0.75;
         } else {
            double d2;
            double d3;
            return arg0 < 2.5 / PDoubleOps ? d0 * (d2 = arg0 - 2.25 / PDoubleOps) * d2 + 0.9375 : d0 * (d3 = arg0 - 2.625 / PDoubleOps) * d3 + 0.984375;
         }
      }
   }

   public static enum Type_r {
      HEAD,
      TORSO,
      RIGHT_ARM,
      LEFT_ARM,
      RIGHT_LEG,
      LEFT_LEG,
      BODY,
      PROP;
   }
}
