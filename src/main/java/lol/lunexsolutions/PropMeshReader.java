package lol.lunexsolutions;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

public final class PropMeshReader {
   public static final int o = 1280331057;
   public static final int T = 262144;
   public static final int s = 16384;
   public static final int B = 16384;
   private static final int t = 4;
   private static final int K = 8;
   private static final int k = 32;
   private static final float x = 8.0F;
   private static final float C = (float)Math.cos(Math.toRadians(40.0));
   private static final float[] u = HAsFloatArray(0.35F, 0.85F, -0.4F);

   public static PropMeshReader.Type_a dAsNj_Type_a(InputStream arg0) throws IOException {
      if (arg0 == null) {
         throw new IOException("Prop mesh missing");
      } else {
         byte[] abyte = arg0.readNBytes(262145);
         if (abyte.length <= 262144 && abyte.length >= 8) {
            DataInputStream datainputstream = new DataInputStream(new ByteArrayInputStream(abyte, 0, 8));
            if (datainputstream.readInt() != 1280331057) {
               throw new IOException("Invalid prop mesh header");
            } else {
               int i = datainputstream.readInt();
               if (i >= 1 && i <= 1048576) {
                  byte[] abyte1 = new byte[i];
                  Inflater inflater = new Inflater();

                  try {
                     inflater.setInput(abyte, 8, abyte.length - 8);
                     int j = 0;

                     while (j < i && !inflater.finished()) {
                        int k = inflater.inflate(abyte1, j, i - j);
                        if (k == 0 && (inflater.needsInput() || inflater.needsDictionary())) {
                           break;
                        }

                        j += k;
                     }

                     if (j != i || !inflater.finished() || inflater.getRemaining() != 0) {
                        throw new IOException("Prop mesh payload is truncated or has trailing data");
                     }
                  } catch (DataFormatException dataformatexception) {
                     throw new IOException("Prop mesh payload is corrupt", dataformatexception);
                  } finally {
                     inflater.end();
                  }

                  DataInputStream datainputstream1 = new DataInputStream(new ByteArrayInputStream(abyte1));
                  int l1 = datainputstream1.readUnsignedByte();
                  if (l1 >= 1 && l1 <= 32) {
                     PropMeshReader.Type_n[] apropmeshreader$type_n = new PropMeshReader.Type_n[l1];

                     for (int l = 0; l < l1; l++) {
                        int i1 = datainputstream1.readUnsignedByte();
                        if (i1 > 3 || datainputstream1.readUnsignedByte() != 0) {
                           throw new IOException("Invalid prop material");
                        }

                        apropmeshreader$type_n[l] = new PropMeshReader.Type_n(
                           i1,
                           MAsFloat(datainputstream1.readFloat()),
                           MAsFloat(datainputstream1.readFloat()),
                           MAsFloat(datainputstream1.readFloat()),
                           MAsFloat(datainputstream1.readFloat())
                        );
                     }

                     int i2 = datainputstream1.readUnsignedByte();
                     if (i2 >= 1 && i2 <= 4) {
                        ArrayList arraylist = new ArrayList();
                        int j1 = 0;

                        for (int k1 = 0; k1 < i2; k1++) {
                           PropMeshReader.Type_h propmeshreader$type_h = MAsNj_Type_h(datainputstream1, apropmeshreader$type_n);
                           j1 += propmeshreader$type_h.triangles();
                           if (j1 > 16384) {
                              throw new IOException("Prop mesh exceeds its triangle budget");
                           }

                           arraylist.add(propmeshreader$type_h);
                        }

                        if (datainputstream1.read() != -1) {
                           throw new IOException("Unexpected prop mesh trailer");
                        } else {
                           return new PropMeshReader.Type_a(List.copyOf(arraylist));
                        }
                     } else {
                        throw new IOException("Invalid prop part count");
                     }
                  } else {
                     throw new IOException("Invalid prop material count");
                  }
               } else {
                  throw new IOException("Invalid prop mesh payload size");
               }
            }
         } else {
            throw new IOException("Invalid prop mesh size");
         }
      }
   }

   private static PropMeshReader.Type_h MAsNj_Type_h(DataInputStream arg0, PropMeshReader.Type_n[] arg1) throws IOException {
      int i = arg0.readUnsignedByte();
      if (i > 1) {
         throw new IOException("Invalid prop part flags");
      } else {
         int j = i == 1 ? 1 : 0;
         float[] afloat = new float[3];
         float[] afloat1 = new float[3];

         for (int k = 0; k < 3; k++) {
            afloat[k] = bAsFloat(arg0.readFloat());
         }

         for (int i3 = 0; i3 < 3; i3++) {
            afloat1[i3] = bAsFloat(arg0.readFloat()) - afloat[i3];
            if (afloat1[i3] < 0.0F) {
               throw new IOException("Invalid prop part bounds");
            }
         }

         if (j != 0 && afloat[0] != 0.0F) {
            throw new IOException("A mirrored prop part must start AtEStateHelper x = 0");
         } else {
            int j3 = arg0.readUnsignedShort();
            if (j3 >= 3 && j3 <= 16384) {
               int[][] aint = new int[3][j3];

               for (int l = 0; l < 3; l++) {
                  int i1 = 0;

                  for (int j1 = 0; j1 < j3; j1++) {
                     aint[l][j1] = i1 = i1 + arg0.readShort() & 65535;
                  }
               }

               float[] afloat2 = new float[j3 * 3];

               for (int k3 = 0; k3 < j3; k3++) {
                  for (int i4 = 0; i4 < 3; i4++) {
                     afloat2[k3 * 3 + i4] = afloat[i4] + aint[i4][k3] / 65535.0F * afloat1[i4];
                  }
               }

               int l3 = arg0.readUnsignedShort();
               if (l3 >= 1 && l3 <= 16384) {
                  int[] aint1 = new int[l3 * 3];
                  int k1 = 0;

                  for (int l1 = 0; l1 < l3; l1++) {
                     int i2 = k1 + arg0.readShort();
                     int j2 = i2 + arg0.readShort();
                     int k2 = i2 + arg0.readShort();

                     for (int l2 : new int[]{i2, j2, k2}) {
                        if (l2 < 0 || l2 >= j3) {
                           throw new IOException("Prop triangle index out of range");
                        }
                     }

                     aint1[l1 * 3] = i2;
                     aint1[l1 * 3 + 1] = j2;
                     aint1[l1 * 3 + 2] = k2;
                     k1 = i2;
                  }

                  int[] aint2 = new int[l3];

                  for (int j4 = 0; j4 < l3; j4++) {
                     aint2[j4] = arg0.readUnsignedByte();
                     if (aint2[j4] >= arg1.length) {
                        throw new IOException("Prop triangle material out of range");
                     }
                  }

                  int k4 = arg0.readUnsignedByte();
                  if (k4 >= 1 && k4 <= 8) {
                     float[][] afloat3 = new float[k4][4];

                     for (int l4 = 0; l4 < k4; l4++) {
                        for (int i5 = 0; i5 < 3; i5++) {
                           afloat3[l4][i5] = bAsFloat(arg0.readFloat());
                        }

                        int j5 = arg0.readUnsignedByte();
                        if (j5 > 1) {
                           throw new IOException("Invalid prop instance flags");
                        }

                        afloat3[l4][3] = j5;
                     }

                     return BAsNj_Type_h(afloat2, aint1, aint2, arg1, j != 0, afloat3);
                  } else {
                     throw new IOException("Invalid prop instance count");
                  }
               } else {
                  throw new IOException("Invalid prop triangle count");
               }
            } else {
               throw new IOException("Invalid prop vertex count");
            }
         }
      }
   }

   private static PropMeshReader.Type_h BAsNj_Type_h(float[] arg0, int[] arg1, int[] arg2, PropMeshReader.Type_n[] arg3, boolean arg4, float[][] arg5) throws IOException {
      int i = arg0.length / 3;
      int j = arg2.length;
      int k = arg4 ? 2 : 1;
      int l = arg5.length * k * j * 3;
      float[] afloat = new float[l * 5];
      int[] aint = new int[l];
      int i1 = 0;

      for (int j1 = 0; j1 < arg5.length; j1++) {
         for (int k1 = 0; k1 < k; k1++) {
            int l1 = k1 == 1 != (arg5[j1][3] == 1.0F) ? 1 : 0;
            float f = l1 != 0 ? -1.0F : 1.0F;

            for (int i2 = 0; i2 < j; i2++) {
               PropMeshReader.Type_n propmeshreader$type_n = arg3[arg2[i2]];

               for (int j2 = 0; j2 < 3; j2++) {
                  int k2 = arg1[i2 * 3 + (l1 != 0 ? (3 - j2) % 3 : j2)];
                  float f1 = arg0[k2 * 3];
                  float f2 = arg0[k2 * 3 + 1];
                  float f3 = arg0[k2 * 3 + 2];
                  int l2 = i1 * 5;
                  afloat[l2] = f1 * f + arg5[j1][0];
                  afloat[l2 + 1] = f2 + arg5[j1][1];
                  afloat[l2 + 2] = f3 + arg5[j1][2];

                  float f4 = switch (propmeshreader$type_n.kind) {
                     case 1 -> f3;
                     case 2 -> f3;
                     case 3 -> f1;
                     default -> 0.0F;
                  };

                  float f5 = switch (propmeshreader$type_n.kind) {
                     case 1 -> f2;
                     case 2 -> f1;
                     case 3 -> f2;
                     default -> 0.0F;
                  };
                  float f6 = propmeshreader$type_n.a * f4 + propmeshreader$type_n.b;
                  float f7 = propmeshreader$type_n.c * f5 + propmeshreader$type_n.d;
                  if (!(f6 >= -1.0E-4F) || !(f6 <= 1.0001F) || !(f7 >= -1.0E-4F) || !(f7 <= 1.0001F)) {
                     throw new IOException("Prop texture coordinate outside the atlas");
                  }

                  afloat[l2 + 3] = Math.clamp(f6, 0.0F, 1.0F);
                  afloat[l2 + 4] = Math.clamp(f7, 0.0F, 1.0F);
                  int i3 = k1 == 1 && f1 == 0.0F ? 1 : 0;
                  aint[i1] = (j1 * k + (i3 != 0 ? 0 : k1)) * i + k2;
                  i1++;
               }
            }
         }
      }

      return new PropMeshReader.Type_h(afloat, ZAsIntArray(afloat, aint));
   }

   private static int[] ZAsIntArray(float[] arg0, int[] arg1) {
      int i = arg1.length / 3;
      float[] afloat = new float[i * 3];
      HashMap<Integer, ArrayList<Integer>> hashmap = new HashMap<>();

      for (int j = 0; j < i; j++) {
         int k = j * 15;
         int l = k + 5;
         int i1 = k + 10;
         float f = arg0[l] - arg0[k];
         float f1 = arg0[l + 1] - arg0[k + 1];
         float f2 = arg0[l + 2] - arg0[k + 2];
         float f3 = arg0[i1] - arg0[k];
         float f4 = arg0[i1 + 1] - arg0[k + 1];
         float f5 = arg0[i1 + 2] - arg0[k + 2];
         afloat[j * 3] = f1 * f5 - f2 * f4;
         afloat[j * 3 + 1] = f2 * f3 - f * f5;
         afloat[j * 3 + 2] = f * f4 - f1 * f3;

         for (int j1 = 0; j1 < 3; j1++) {
            hashmap.computeIfAbsent(arg1[j * 3 + j1], var0x -> new ArrayList<>()).add(j);
         }
      }

      int[] aint = new int[arg1.length];

      for (int k1 = 0; k1 < i; k1++) {
         float[] afloat1 = HAsFloatArray(afloat[k1 * 3], afloat[k1 * 3 + 1], afloat[k1 * 3 + 2]);

         for (int l1 = 0; l1 < 3; l1++) {
            float f6 = 0.0F;
            float f7 = 0.0F;
            float f8 = 0.0F;

            for (int i2 : hashmap.get(arg1[k1 * 3 + l1])) {
               float[] afloat3 = HAsFloatArray(afloat[i2 * 3], afloat[i2 * 3 + 1], afloat[i2 * 3 + 2]);
               if (!(afloat3[0] * afloat1[0] + afloat3[1] * afloat1[1] + afloat3[2] * afloat1[2] < C)) {
                  f6 += afloat[i2 * 3];
                  f7 += afloat[i2 * 3 + 1];
                  f8 += afloat[i2 * 3 + 2];
               }
            }

            float[] afloat2 = HAsFloatArray(f6, f7, f8);
            float f9 = 0.5F + 0.38F * Math.max(0.0F, afloat2[0] * u[0] + afloat2[1] * u[1] + afloat2[2] * u[2]) + 0.12F * (0.5F + 0.5F * afloat2[1]);
            int j2 = Math.round(255.0F * Math.min(1.0F, f9));
            aint[k1 * 3 + l1] = 0xFF000000 | j2 << 16 | j2 << 8 | j2;
         }
      }

      return aint;
   }

   private static float[] HAsFloatArray(float arg0, float arg1, float arg2) {
      float f = (float)Math.sqrt(arg0 * arg0 + arg1 * arg1 + arg2 * arg2);
      return f < 1.0E-12F ? new float[]{0.0F, 1.0F, 0.0F} : new float[]{arg0 / f, arg1 / f, arg2 / f};
   }

   private static float MAsFloat(float arg0) throws IOException {
      if (!Float.isFinite(arg0)) {
         throw new IOException("Prop mesh value is not finite");
      } else {
         return arg0;
      }
   }

   private static float bAsFloat(float arg0) throws IOException {
      if (Float.isFinite(arg0) && !(Math.abs(arg0) > 8.0F)) {
         return arg0;
      } else {
         throw new IOException("Prop mesh coordinate out of range");
      }
   }

   private PropMeshReader() {
   }

   public record Type_a(List<PropMeshReader.Type_h> parts) {
      public int triangles() {
         return this.parts.stream().mapToInt(PropMeshReader.Type_h::triangles).sum();
      }
   }

   public record Type_h(float[] vertices, int[] colors) {
      public int triangles() {
         return this.colors.length / 3;
      }
   }

   private record Type_n(int kind, float a, float b, float c, float d) {
   }
}
