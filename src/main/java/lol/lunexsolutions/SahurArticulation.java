package lol.lunexsolutions;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.Map.Entry;

final class SahurArticulation {
   private static SahurMeshReader.Type_u T;
   private static SahurArticulation.Type_o x;
   private static SahurMeshReader.Type_u i;
   private static SahurArticulation.Type_b B;
   private static SahurMeshReader.Type_u D;
   private static SahurArticulation.Type_b o;

   private static SahurArticulation.Type_e kAsAu_Type_e(float[] arg0, int arg1) {
      int i = arg1 * 5;
      return new SahurArticulation.Type_e(Math.round(arg0[i] * 1000000.0F), Math.round(arg0[i + 1] * 1000000.0F), Math.round(arg0[i + 2] * 1000000.0F));
   }

   private static int NAsInt(SahurArticulation.Type_e arg0, SahurArticulation.Type_e arg1) {
      int i = Integer.compare(arg0.x, arg1.x);
      if (i == 0) {
         i = Integer.compare(arg0.y, arg1.y);
      }

      return i == 0 ? Integer.compare(arg0.z, arg1.z) : i;
   }

   private static boolean pAsBoolean(double arg0, double arg2, double arg4) {
      int i = arg0 < -0.014 && arg2 < -0.035 && arg4 > -0.113 - 0.65 * arg2 ? 1 : 0;
      int j = arg0 < -0.024 && arg2 > -0.092 && arg2 < 0.095 && arg4 > -0.094 && arg4 < -0.027 ? 1 : 0;
      return i != 0 || j != 0;
   }

   static SahurArticulation.Type_o rAsAu_Type_o(SahurMeshReader.Type_u arg0) {
      if (arg0 == T) {
         return x;
      } else {
         SahurArticulation.Type_b sahurarticulation$type_b = wAsAu_Type_b(arg0, false, false);
         boolean[] aboolean = new boolean[sahurarticulation$type_b.joints.length];

         for (int i = 0; i < aboolean.length; i++) {
            aboolean[i] = sahurarticulation$type_b.joints[i] == 1;
         }

         T = arg0;
         x = new SahurArticulation.Type_o(sahurarticulation$type_b.mesh, aboolean);
         return x;
      }
   }

   static SahurArticulation.Type_b mAsAu_Type_b(SahurMeshReader.Type_u arg0) {
      if (arg0 != i) {
         B = wAsAu_Type_b(arg0, true, false);
         i = arg0;
      }

      return B;
   }

   static SahurArticulation.Type_b eAsAu_Type_b(SahurMeshReader.Type_u arg0) {
      if (arg0 != D) {
         o = wAsAu_Type_b(arg0, true, true);
         D = arg0;
      }

      return o;
   }

   private static int fAsInt(double arg0, double arg2, double arg4, double arg6, boolean arg8) {
      if (arg0 < -0.014 && arg2 < -0.095 && arg4 > -0.05 + (-arg2 - 0.095) * 0.42) {
         return arg8 ? 1 : -1;
      } else if (arg2 < -0.104) {
         return arg0 < 0.026 ? 3 : 4;
      } else {
         if (arg2 > -0.104 && arg2 < 0.096 && arg6 < 0.095) {
            double[] adouble = new double[]{0.096, 0.035, -0.005, -0.045, -0.08, -0.104};
            double[] adouble1 = new double[]{-0.031, -0.038, -0.039, -0.036, -0.025, -0.014};
            double[] adouble2 = new double[]{0.09, 0.095, 0.095, 0.088, 0.074, 0.062};
            double[] adouble3 = new double[]{-0.067, -0.063, -0.052, -0.039, -0.035, -0.05};
            int i = 0;

            while (i < adouble.length - 2 && arg2 < adouble[i + 1]) {
               i++;
            }

            double d0 = Math.clamp((adouble[i] - arg2) / (adouble[i] - adouble[i + 1]), 0.0, 1.0);
            double PDoubleOps = adouble1[i] + (adouble1[i + 1] - adouble1[i]) * d0;
            double d2 = adouble2[i] + (adouble2[i + 1] - adouble2[i]) * d0;
            double d3 = adouble3[i] + (adouble3[i + 1] - adouble3[i]) * d0;
            double VoidPredicate3 = arg2 < -0.06 ? 0.016 : 0.01;
            if (Math.hypot(arg0 - PDoubleOps, arg4 - d3) < VoidPredicate3) {
               return 1;
            }

            if (Math.hypot(arg0 - d2, arg4 - d3) < VoidPredicate3) {
               return 2;
            }
         }

         return 0;
      }
   }

   private static SahurArticulation.Type_b wAsAu_Type_b(SahurMeshReader.Type_u arg0, boolean arg1, boolean arg2) {
      float[] afloat = arg0.vertices();
      int i = arg0.colors().length;
      int[] aint = new int[i / 3];
      HashMap<SahurArticulation.Type_f, ArrayList<SahurArticulation.Type_a>> hashmap = new HashMap<>();
      HashMap hashmap1 = new HashMap();

      for (int j = 0; j < aint.length; j++) {
         double d0 = 0.0;
         double PDoubleOps = 0.0;
         double d2 = 0.0;
         double d3 = 1.0;
         double VoidPredicate3 = -1.0;

         for (int k = 0; k < 3; k++) {
            int l = (j * 3 + k) * 5;
            d0 += afloat[l] / 3.0;
            PDoubleOps += afloat[l + 1] / 3.0;
            d2 += afloat[l + 2] / 3.0;
            d3 = Math.min(d3, (double)afloat[l + 1]);
            VoidPredicate3 = Math.max(VoidPredicate3, (double)afloat[l + 1]);
         }

         aint[j] = arg1 ? fAsInt(d0, PDoubleOps, d2, VoidPredicate3 - d3, arg2) : (pAsBoolean(d0, PDoubleOps, d2) ? 1 : 0);

         for (int l3 = 0; l3 < 3; l3++) {
            int k4 = j * 3 + l3;
            int i1 = j * 3 + (l3 + 1) % 3;
            SahurArticulation.Type_e sahurarticulation$type_e1 = kAsAu_Type_e(afloat, k4);
            SahurArticulation.Type_e sahurarticulation$type_e2 = kAsAu_Type_e(afloat, i1);
            hashmap1.putIfAbsent(sahurarticulation$type_e1, k4);
            hashmap1.putIfAbsent(sahurarticulation$type_e2, i1);
            if (!sahurarticulation$type_e1.equals(sahurarticulation$type_e2)) {
               SahurArticulation.Type_f sahurarticulation$type_f = NAsInt(sahurarticulation$type_e1, sahurarticulation$type_e2) < 0
                  ? new SahurArticulation.Type_f(sahurarticulation$type_e1, sahurarticulation$type_e2)
                  : new SahurArticulation.Type_f(sahurarticulation$type_e2, sahurarticulation$type_e1);
               hashmap.computeIfAbsent(sahurarticulation$type_f, var0x -> new ArrayList<>()).add(new SahurArticulation.Type_a(j, k4, i1));
            }
         }
      }

      ArrayList arraylist1 = new ArrayList();

      for (int j1 = 0; j1 < aint.length; j1++) {
         arraylist1.add(new HashSet());
      }

      for (ArrayList arraylist : hashmap.values()) {
         if (arraylist.size() == 2) {
            ((Set)arraylist1.get(((SahurArticulation.Type_a)arraylist.get(0)).face)).add(((SahurArticulation.Type_a)arraylist.get(1)).face);
            ((Set)arraylist1.get(((SahurArticulation.Type_a)arraylist.get(1)).face)).add(((SahurArticulation.Type_a)arraylist.get(0)).face);
         }
      }

      int[] aint1 = (int[])aint.clone();

      for (int k1 = 0; k1 < aint.length; k1++) {
         int l1 = ((Set<?>)arraylist1.get(k1)).size() == 3 ? 1 : 0;

         for (Object oJ2 : (Set<?>)arraylist1.get(k1)) {
            int j2 = (Integer)oJ2;
            l1 &= aint[k1] != aint[j2] ? 1 : 0;
         }

         if (l1 != 0 && (!arg1 || aint[k1] >= 0)) {
            int i2 = aint[(Integer)((Set<?>)arraylist1.get(k1)).iterator().next()];
            byte AuraEffectDispatcher = 1;

            for (Object oK2 : (Set<?>)arraylist1.get(k1)) {
               int k2 = (Integer)oK2;
               AuraEffectDispatcher = (byte)(AuraEffectDispatcher & (aint[k2] == i2 ? 1 : 0));
            }

            if (AuraEffectDispatcher != 0) {
               aint1[k1] = i2;
            }
         }
      }

      aint = aint1;
      ArrayList<SahurArticulation.Type_a> arraylist2 = new ArrayList<>();
      HashMap<SahurArticulation.Type_e, HashSet<SahurArticulation.Type_e>> hashmap2 = new HashMap<>();

      for (Entry<?, ?> entry : hashmap.entrySet()) {
         ArrayList<?> arraylist3 = (ArrayList<?>)entry.getValue();
         if (arraylist3.size() == 2 && aint[((SahurArticulation.Type_a)arraylist3.get(0)).face] != aint[((SahurArticulation.Type_a)arraylist3.get(1)).face]) {
            for (Object oTypeA : arraylist3) {
               SahurArticulation.Type_a sahurarticulation$type_a = (SahurArticulation.Type_a)oTypeA;
               if (aint[sahurarticulation$type_a.face] >= 0) {
                  arraylist2.add(sahurarticulation$type_a);
               }
            }

            SahurArticulation.Type_e sahurarticulation$type_e3 = ((SahurArticulation.Type_f)entry.getKey()).a;
            SahurArticulation.Type_e sahurarticulation$type_e5 = ((SahurArticulation.Type_f)entry.getKey()).b;
            hashmap2.computeIfAbsent(sahurarticulation$type_e3, var0x -> new HashSet<>()).add(sahurarticulation$type_e5);
            hashmap2.computeIfAbsent(sahurarticulation$type_e5, var0x -> new HashSet<>()).add(sahurarticulation$type_e3);
         }
      }

      if (arraylist2.size() > 512) {
         throw new IllegalStateException("Sahur articulation exceeds seam budget");
      } else {
         HashMap<SahurArticulation.Type_e, float[]> hashmap3 = new HashMap<>();
         HashSet<SahurArticulation.Type_e> hashset = new HashSet<>();

         for (SahurArticulation.Type_e sahurarticulation$type_e4 : hashmap2.keySet()) {
            if (hashset.add(sahurarticulation$type_e4)) {
               ArrayList<SahurArticulation.Type_e> arraylist5 = new ArrayList<>();
               ArrayDeque<SahurArticulation.Type_e> arraydeque = new ArrayDeque<>();
               arraydeque.add(sahurarticulation$type_e4);

               while (!arraydeque.isEmpty()) {
                  SahurArticulation.Type_e sahurarticulation$type_e = arraydeque.removeFirst();
                  arraylist5.add(sahurarticulation$type_e);

                  for (SahurArticulation.Type_e sahurarticulation$type_e6 : hashmap2.get(sahurarticulation$type_e)) {
                     if (hashset.add(sahurarticulation$type_e6)) {
                        arraydeque.addLast(sahurarticulation$type_e6);
                     }
                  }
               }

               float[] afloat2 = new float[5];

               for (SahurArticulation.Type_e sahurarticulation$type_e7 : arraylist5) {
                  for (int i5 = 0; i5 < 5; i5++) {
                     afloat2[i5] += afloat[(Integer)hashmap1.get(sahurarticulation$type_e7) * 5 + i5] / arraylist5.size();
                  }
               }

               for (SahurArticulation.Type_e sahurarticulation$type_e8 : arraylist5) {
                  hashmap3.put(sahurarticulation$type_e8, afloat2);
               }
            }
         }

         ArrayList<SahurArticulation.Type_y> arraylist4 = new ArrayList<>();

         for (SahurArticulation.Type_a sahurarticulation$type_a1 : arraylist2) {
            int j3 = arg0.colors()[sahurarticulation$type_a1.from];
            int k3 = -16777216;

            for (int i4 = 0; i4 < 24; i4 += 8) {
               k3 |= (int)((j3 >>> i4 & 0xFF) * 0.72) << i4;
            }

            arraylist4.add(
               new SahurArticulation.Type_y(
                  sahurarticulation$type_a1.to,
                  sahurarticulation$type_a1.from,
                  hashmap3.get(kAsAu_Type_e(afloat, sahurarticulation$type_a1.from)),
                  k3,
                  aint[sahurarticulation$type_a1.face]
               )
            );
         }

         int l2 = 0;

         for (int j4 : aint) {
            if (j4 >= 0) {
               l2 += 3;
            }
         }

         int i3 = l2 + arraylist4.size() * 3;
         float[] afloat1 = new float[i3 * 5];
         int[] aint2 = new int[i3];
         int[] aint3 = new int[i3];
         int l4 = 0;

         for (int j5 = 0; j5 < i; j5++) {
            if (aint[j5 / 3] >= 0) {
               System.arraycopy(afloat, j5 * 5, afloat1, l4 * 5, 5);
               aint2[l4] = arg0.colors()[j5];
               aint3[l4++] = aint[j5 / 3];
            }
         }

         for (SahurArticulation.Type_y sahurarticulation$type_y : arraylist4) {
            System.arraycopy(afloat, sahurarticulation$type_y.from * 5, afloat1, l4 * 5, 5);
            System.arraycopy(afloat, sahurarticulation$type_y.to * 5, afloat1, (l4 + 1) * 5, 5);
            System.arraycopy(sahurarticulation$type_y.center, 0, afloat1, (l4 + 2) * 5, 5);

            for (int k5 = 0; k5 < 3; k5++) {
               afloat1[(l4 + k5) * 5 + 3] = 0.58F;
               afloat1[(l4 + k5) * 5 + 4] = 0.52F;
               aint2[l4 + k5] = sahurarticulation$type_y.color;
               aint3[l4 + k5] = sahurarticulation$type_y.joint;
            }

            l4 += 3;
         }

         return new SahurArticulation.Type_b(new SahurMeshReader.Type_u(afloat1, aint2, arg0.minimumY(), arg0.height()), aint3);
      }
   }

   private SahurArticulation() {
   }

   private record Type_a(int face, int from, int to) {
   }

   record Type_b(SahurMeshReader.Type_u mesh, int[] joints) {
   }

   private record Type_e(int x, int y, int z) {
   }

   private record Type_f(SahurArticulation.Type_e a, SahurArticulation.Type_e b) {
   }

   record Type_o(SahurMeshReader.Type_u mesh, boolean[] arm) {
   }

   private record Type_y(int from, int to, float[] center, int color, int joint) {
   }
}
