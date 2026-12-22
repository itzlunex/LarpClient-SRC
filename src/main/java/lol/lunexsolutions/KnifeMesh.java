package lol.lunexsolutions;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.IntBinaryOperator;
import net.minecraft.class_4587;
import org.joml.Quaternionf;

public record KnifeMesh(List<KnifeMesh.Type_m> parts, float scale, KnifeMesh.Type_t root, KnifeMesh.Type_t arm, KnifeMesh.Type_t armFit) {
   private static final int MAGIC = 1263422769;
   private static final int MAX_METADATA = 1048576;

   public static int vertexIndex(int arg0, int arg1) {
      return arg0 < 0 && arg1 != 0 ? 4 - arg1 : arg1;
   }

   private static void apply(class_4587 arg0, float[][] arg1, float[] arg2, int arg3, float arg4, int arg5) {
      float f = Math.clamp(arg4, 0.0F, 1.0F) * (arg1.length - 1);
      int i = Math.min((int)f, Math.max(0, arg1.length - 2));
      float f1 = f - i;
      float[] afloat = arg1[i];
      float[] afloat1 = arg1[Math.min(i + 1, arg1.length - 1)];
      Quaternionf quaternionf = new Quaternionf(afloat[3], afloat[4], afloat[5], afloat[6])
         .slerp(new Quaternionf(afloat1[3], afloat1[4], afloat1[5], afloat1[6]), f1);
      if (arg3 == 2) {
         float f2 = Math.min(f, arg1.length - 1 - f);
         if (f2 < 1.0F) {
            float f3 = Math.clamp(f2, 0.0F, 1.0F);
            float[] afloat2 = f < 1.0F ? arg1[0] : arg1[arg1.length - 1];
            float f4 = 1.0F - f3 * f3 * (3.0F - 2.0F * f3);
            Quaternionf quaternionf1 = new Quaternionf(afloat2[3], afloat2[4], afloat2[5], afloat2[6])
               .invert()
               .mul(new Quaternionf(arg2[3], arg2[4], arg2[5], arg2[6]));
            quaternionf.mul(new Quaternionf().slerp(quaternionf1, f4));
            arg0.method_46416(
               arg5 * (afloat[0] + (afloat1[0] - afloat[0]) * f1 + (arg2[0] - afloat2[0]) * f4),
               afloat[1] + (afloat1[1] - afloat[1]) * f1 + (arg2[1] - afloat2[1]) * f4,
               afloat[2] + (afloat1[2] - afloat[2]) * f1 + (arg2[2] - afloat2[2]) * f4
            );
         } else {
            arg0.method_46416(
               arg5 * (afloat[0] + (afloat1[0] - afloat[0]) * f1), afloat[1] + (afloat1[1] - afloat[1]) * f1, afloat[2] + (afloat1[2] - afloat[2]) * f1
            );
         }

         arg0.method_22907(new Quaternionf(quaternionf.x, arg5 * quaternionf.y, arg5 * quaternionf.z, quaternionf.w));
      } else {
         float f5 = arg3 == 0 ? 1.0F : Math.clamp((1.0F - arg4) / 0.08F, 0.0F, 1.0F);
         if (arg3 == 2 || arg3 == 3) {
            f5 *= Math.clamp(arg4 / 0.06F, 0.0F, 1.0F);
         }

         f5 = f5 * f5 * (3.0F - 2.0F * f5);
         Quaternionf quaternionf2 = new Quaternionf(arg2[3], arg2[4], arg2[5], arg2[6]).slerp(quaternionf, f5);
         arg0.method_46416(
            arg5 * (arg2[0] + (afloat[0] + (afloat1[0] - afloat[0]) * f1 - arg2[0]) * f5),
            arg2[1] + (afloat[1] + (afloat1[1] - afloat[1]) * f1 - arg2[1]) * f5,
            arg2[2] + (afloat[2] + (afloat1[2] - afloat[2]) * f1 - arg2[2]) * f5
         );
         arg0.method_22907(new Quaternionf(quaternionf2.x, arg5 * quaternionf2.y, arg5 * quaternionf2.z, quaternionf2.w));
      }
   }

   private static KnifeMesh.Type_t motion(JsonObject arg0) throws IOException {
      return new KnifeMesh.Type_t(track(arg0, "idle"), track(arg0, "equip"), track(arg0, "inspect"), track(arg0, "attack"));
   }

   public KnifeMesh shaded(int arg1, int arg2, IntBinaryOperator arg3) {
      ArrayList arraylist = new ArrayList(this.parts.size());

      for (KnifeMesh.Type_m knifemesh$type_m : this.parts) {
         if (!knifemesh$type_m.tint()) {
            arraylist.add(knifemesh$type_m);
         } else {
            float[] afloat = knifemesh$type_m.vertices();
            float[] afloat1 = new float[afloat.length / 8];

            for (int i = 0; i < afloat1.length; i++) {
               int j = i * 8;
               int k = arg3.applyAsInt(
                  Math.clamp((long)((int)(afloat[j + 3] * arg1)), 0, arg1 - 1), Math.clamp((long)((int)(afloat[j + 4] * arg2)), 0, arg2 - 1)
               );
               afloat1[i] = 0.2126F * (k >>> 16 & 0xFF) + 0.7152F * (k >>> 8 & 0xFF) + 0.0722F * (k & 0xFF);
            }

            float[] afloat2 = (float[])afloat1.clone();
            Arrays.sort(afloat2);
            float f2 = Math.max(1.0F, afloat2[(int)((afloat2.length - 1) * 0.95)]);
            int[] aint = new int[afloat1.length];

            for (int l = 0; l < aint.length; l++) {
               float f = Math.abs(afloat[l * 8 + 7]);
               float f1 = (0.58F + 0.42F * f * f * f) * (0.84F + 0.16F * Math.clamp(afloat1[l] / f2, 0.0F, 1.0F));
               int i1 = Math.clamp((long)Math.round(255.0F * f1), 0, 255);
               aint[l] = 0xFF000000 | i1 << 16 | i1 << 8 | i1;
            }

            arraylist.add(
               new KnifeMesh.Type_m(
                  knifemesh$type_m.name(),
                  knifemesh$type_m.x(),
                  knifemesh$type_m.y(),
                  knifemesh$type_m.z(),
                  afloat,
                  knifemesh$type_m.finishUv(),
                  aint,
                  true,
                  knifemesh$type_m.equip(),
                  knifemesh$type_m.inspect(),
                  knifemesh$type_m.attack()
               )
            );
         }
      }

      return new KnifeMesh(List.copyOf(arraylist), this.scale, this.root, this.arm, this.armFit);
   }

   private static float[] finishUv(float[] arg0) {
      float f = 1.0F / 0.0F;
      float f1 = -1.0F / 0.0F;
      float f2 = 1.0F / 0.0F;
      float f3 = -1.0F / 0.0F;

      for (int i = 0; i < arg0.length; i += 8) {
         f = Math.min(f, arg0[i]);
         f1 = Math.max(f1, arg0[i]);
         f2 = Math.min(f2, arg0[i + 1]);
         f3 = Math.max(f3, arg0[i + 1]);
      }

      float f4 = Math.max(1.0E-4F, Math.max(f1 - f, f3 - f2));
      float[] afloat = new float[arg0.length / 4];

      for (int j = 0; j < arg0.length; j += 8) {
         afloat[j / 4] = (arg0[j] - f) / f4;
         afloat[j / 4 + 1] = (arg0[j + 1] - f2) / f4;
      }

      return afloat;
   }

   private static float[][] track(JsonObject arg0, String arg1) throws IOException {
      JsonArray jsonarray = arg0.getAsJsonArray(arg1);
      if (jsonarray.size() >= (arg1.equals("idle") ? 1 : 2) && jsonarray.size() <= 600) {
         float[][] afloat = new float[jsonarray.size()][7];

         for (int i = 0; i < afloat.length; i++) {
            JsonArray jsonarray1 = jsonarray.get(i).getAsJsonArray();
            if (jsonarray1.size() != 7) {
               throw new IOException("Invalid transform");
            }

            for (int j = 0; j < 7; j++) {
               afloat[i][j] = jsonarray1.get(j).getAsFloat();
               if (!Float.isFinite(afloat[i][j]) || Math.abs(afloat[i][j]) > 4.0F) {
                  throw new IOException("Invalid transform value");
               }
            }

            float[] afloat1 = afloat[i];
            if (Math.abs(afloat1[3] * afloat1[3] + afloat1[4] * afloat1[4] + afloat1[5] * afloat1[5] + afloat1[6] * afloat1[6] - 1.0F) > 0.001) {
               throw new IOException("Invalid rotation");
            }
         }

         return afloat;
      } else {
         throw new IOException("Invalid track length");
      }
   }

   public static KnifeMesh read(InputStream arg0) throws IOException {
      if (arg0 == null) {
         throw new IOException("Missing knife mesh");
      } else {
         try (DataInputStream datainputstream = new DataInputStream(new BufferedInputStream(arg0))) {
            if (datainputstream.readInt() != 1263422769) {
               throw new IOException("Invalid knife mesh header");
            } else {
               int i = datainputstream.readInt();
               if (i < 2 || i > 1048576) {
                  throw new IOException("Invalid knife metadata length");
               } else {
                  byte[] abyte = datainputstream.readNBytes(i);
                  if (abyte.length != i) {
                     throw new EOFException("Truncated knife metadata");
                  } else {
                     JsonObject jsonobject = JsonParser.parseString(new String(abyte, StandardCharsets.UTF_8)).getAsJsonObject();
                     int j = jsonobject.get("version").getAsInt();
                     if (j != 3 && j != 4) {
                        throw new IOException("Unsupported mesh version");
                     } else {
                        ArrayList arraylist = new ArrayList();
                        HashSet hashset = new HashSet();

                        for (JsonElement jsonelement : jsonobject.getAsJsonArray("parts")) {
                           JsonObject jsonobject1 = jsonelement.getAsJsonObject();
                           String s = jsonobject1.get("name").getAsString();
                           if ((j == 4 ? Set.of("body", "case") : Set.of("body", "safe", "blade", "bite", "latch")).contains(s) && hashset.add(s)) {
                              JsonArray jsonarray = jsonobject1.getAsJsonArray("pivot");
                              if (jsonarray.size() != 3) {
                                 throw new IOException("Invalid pivot");
                              }

                              int k = jsonobject1.get("vertices").getAsInt();
                              if (k > 0 && k % 32 == 0 && k <= 2000000) {
                                 float[] afloat = new float[k];

                                 for (int l = 0; l < afloat.length; l++) {
                                    afloat[l] = datainputstream.readFloat();
                                    if (!Float.isFinite(afloat[l]) || Math.abs(afloat[l]) > 4.0F) {
                                       throw new IOException("Invalid vertex");
                                    }
                                 }

                                 float f3 = jsonarray.get(0).getAsFloat();
                                 float f1 = jsonarray.get(1).getAsFloat();
                                 float f2 = jsonarray.get(2).getAsFloat();
                                 if (Float.isFinite(f3 + f1 + f2) && !(Math.max(Math.abs(f3), Math.max(Math.abs(f1), Math.abs(f2))) > 2.0F)) {
                                    arraylist.add(
                                       new KnifeMesh.Type_m(
                                          s,
                                          f3,
                                          f1,
                                          f2,
                                          afloat,
                                          finishUv(afloat),
                                          white(afloat.length / 8),
                                          jsonobject1.get("tint").getAsBoolean(),
                                          track(jsonobject1, "equip"),
                                          track(jsonobject1, "inspect"),
                                          track(jsonobject1, "attack")
                                       )
                                    );
                                    continue;
                                 }

                                 throw new IOException("Invalid pivot coordinate");
                              }

                              throw new IOException("Invalid quad count");
                           }

                           throw new IOException("Invalid or duplicate knife part: " + s);
                        }

                        if (datainputstream.read() != -1) {
                           throw new IOException("Unexpected knife mesh trailer");
                        } else if (j == 4
                           ? hashset.equals(Set.of("body", "case")) || hashset.equals(Set.of("body"))
                           : hashset.equals(Set.of("body", "blade")) || hashset.equals(Set.of("safe", "blade", "bite", "latch"))) {
                           float f = jsonobject.get("scale").getAsFloat();
                           if (Float.isFinite(f) && !(f < 0.1F) && !(f > 2.0F)) {
                              return new KnifeMesh(
                                 List.copyOf(arraylist),
                                 f,
                                 motion(jsonobject.getAsJsonObject("root")),
                                 motion(jsonobject.getAsJsonObject("arm")),
                                 jsonobject.has("arm_fit") ? fit(jsonobject.getAsJsonObject("arm_fit")) : null
                              );
                           } else {
                              throw new IOException("Invalid source scale");
                           }
                        } else {
                           throw new IOException("Incomplete knife assembly");
                        }
                     }
                  }
               }
            }
         } catch (IllegalArgumentException | IllegalStateException | UnsupportedOperationException | NullPointerException | JsonParseException jsonparseexception) {
            throw new IOException("Malformed knife mesh", jsonparseexception);
         }
      }
   }

   public KnifeMesh sharing(KnifeMesh arg1, String arg2) throws IOException {
      if (arg1 == null) {
         throw new IOException("Missing owner of shared knife part " + arg2);
      } else {
         KnifeMesh.Type_m knifemesh$type_m = arg1.parts()
            .stream()
            .filter(var1x -> var1x.name().equals(arg2))
            .findFirst()
            .orElseThrow(() -> new IOException("Missing shared knife part " + arg2));
         if (this.parts.stream().anyMatch(var1x -> var1x.name().equals(arg2))) {
            throw new IOException("Duplicate shared knife part " + arg2);
         } else {
            ArrayList arraylist = new ArrayList<>(this.parts);
            arraylist.add(knifemesh$type_m);
            return new KnifeMesh(List.copyOf(arraylist), this.scale, this.root, this.arm, this.armFit);
         }
      }
   }

   private static int[] white(int arg0) {
      int[] aint = new int[arg0];
      Arrays.fill(aint, -1);
      return aint;
   }

   private static KnifeMesh.Type_t fit(JsonObject arg0) throws IOException {
      KnifeMesh.Type_t knifemesh$type_t = motion(arg0);

      for (float[][] afloat : new float[][][]{knifemesh$type_t.idle(), knifemesh$type_t.equip(), knifemesh$type_t.inspect(), knifemesh$type_t.attack()}) {
         for (float[] afloat1 : afloat) {
            if (afloat1[0] * afloat1[0] + afloat1[1] * afloat1[1] + afloat1[2] * afloat1[2] > 0.0484F
               || afloat1[3] != 0.0F
               || afloat1[4] != 0.0F
               || afloat1[5] != 0.0F
               || afloat1[6] != 1.0F) {
               throw new IOException("Invalid native arm clearance offset");
            }
         }
      }

      return knifemesh$type_t;
   }

   public record Type_m(
      String name,
      float x,
      float y,
      float z,
      float[] vertices,
      float[] finishUv,
      int[] finishColor,
      boolean tint,
      float[][] equip,
      float[][] inspect,
      float[][] attack
   ) {
      public void transform(class_4587 arg1, int arg2, float arg3, int arg4) {
         if (arg2 != 0) {
            float[][] afloat = switch (arg2) {
               case 1 -> this.equip;
               case 2 -> this.inspect;
               default -> this.attack;
            };
            KnifeMesh.apply(arg1, afloat, new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F}, arg2, arg3, arg4);
         }
      }
   }

   public record Type_t(float[][] idle, float[][] equip, float[][] inspect, float[][] attack) {
      public void transform(class_4587 arg1, int arg2, float arg3, int arg4) {
         float[][] afloat = switch (arg2) {
            case 1 -> this.equip;
            case 2 -> this.inspect;
            case 3 -> this.attack;
            default -> this.idle;
         };
         KnifeMesh.apply(arg1, afloat, this.idle[0], arg2, arg3, arg4);
      }

      public void translate(class_4587 arg1, int arg2, float arg3, int arg4) {
         float[][] afloat = switch (arg2) {
            case 1 -> this.equip;
            case 2 -> this.inspect;
            case 3 -> this.attack;
            default -> this.idle;
         };
         float f = Math.clamp(arg3, 0.0F, 1.0F) * (afloat.length - 1);
         int i = (int)f;
         float f1 = f - i;
         float[] afloat1 = afloat[i];
         float[] afloat2 = afloat[Math.min(i + 1, afloat.length - 1)];
         arg1.method_46416(
            arg4 * (afloat1[0] + (afloat2[0] - afloat1[0]) * f1), afloat1[1] + (afloat2[1] - afloat1[1]) * f1, afloat1[2] + (afloat2[2] - afloat1[2]) * f1
         );
      }
   }
}
