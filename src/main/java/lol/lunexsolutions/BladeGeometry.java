package lol.lunexsolutions;

import lol.lunexsolutions.module.SwordModels;
import lol.lunexsolutions.module.ViewModel;
import net.minecraft.class_1007;
import net.minecraft.class_11659;
import net.minecraft.class_12122;
import net.minecraft.class_12249;
import net.minecraft.class_1268;
import net.minecraft.class_1306;
import net.minecraft.class_1664;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4608;
import net.minecraft.class_591;
import net.minecraft.class_742;
import net.minecraft.class_765;
import net.minecraft.class_7920;
import net.minecraft.class_4587.class_4665;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class BladeGeometry {
   static final float k = (float)(Math.tan(Math.toRadians(35.0)) / (0.75 * Math.tan(Math.toRadians(34.0))));
   static final float[][] g = new float[][]{
      {0.36F, 0.16F, 0.78F, 1.0F, 0.25F, 0.78F, 0.2F, 0.82F, 1.0F},
      {0.42F, 0.14F, 0.8F, 0.85F, 0.2F, 0.95F, 0.55F, 0.4F, 1.0F},
      {0.62F, 0.07F, 0.25F, 1.0F, 0.42F, 0.55F, 1.0F, 0.7F, 0.3F},
      {0.12F, 0.25F, 0.7F, 0.15F, 0.85F, 1.0F, 0.7F, 0.95F, 1.0F},
      {0.28F, 0.31F, 0.36F, 0.62F, 0.68F, 0.78F, 0.92F, 0.95F, 1.0F}
   };
   private static final float[] i = new float[]{1.3F, 1.0F, 1.9F};
   private static final float[] J = new float[]{0.011F, -0.017F, 0.007F};
   private static final float[] S = new float[]{-0.031F, -0.052F, -0.095F};

   public static boolean KAsBoolean(
      class_742 arg0, class_1268 arg1, class_1799 arg2, float arg3, float arg4, float arg5, class_4587 arg6, class_11659 arg7, int arg8
   ) {
      SwordModels swordmodels = SwordModels.vAsSwordModels();
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (swordmodels != null && swordmodels.rAsBoolean(arg2) && arg0 == class_310.field_1724 && !arg0.method_31550()) {
         KnifeType knifetype = swordmodels.fAsBc();
         int i = arg0.method_52814().comp_1629() == class_7920.field_41122 ? 1 : 0;
         KnifeMesh knifemesh = KnifeAssets.RAsDe(knifetype, i != 0);
         if (knifemesh == null) {
            return false;
         } else {
            class_1306 class_1306 = arg1 == class_1268.field_5808 ? arg0.method_6068() : arg0.method_6068().method_5928();
            int j = class_1306 == class_1306.field_6183 ? 1 : -1;
            if (knifetype.XAsBoolean()) {
               return GAsBoolean(arg0, arg1, class_1306, j, arg2, arg3, arg4, arg5, arg6, arg7, arg8, swordmodels, knifemesh);
            } else {
               GenericBjState GenericBjState = swordmodels.WAsBj(arg1);
               if (arg0.method_6115() || !class_310.method_1569()) {
                  GenericBjState.sAsVoid();
               }

               double d0 = JDoubleOps.dAsDouble() + Math.clamp(arg5, 0.0F, 1.0F) * 0.05;
               GenericBjState.Type_i GenericBjState$type_i = GenericBjState.CAsBj_Type_i(arg2, knifetype, d0, arg3, swordmodels.e.getValue());
               Matrix4f[] amatrix4f = swordmodels.NAsR8(arg1).yAsMatrix4fArray(knifemesh, knifetype, GenericBjState$type_i, j, swordmodels.f.getValue().floatValue(), d0);
               Vector3f vector3f = new Vector3f(
                  j * swordmodels.H.getValue().floatValue(), swordmodels.F.getValue().floatValue() + GenericBjState$type_i.v, swordmodels.C.getValue().floatValue()
               );
               Vector3f vector3f1 = amatrix4f[0].transformPosition(new Vector3f(j * knifetype.Q, knifetype.a, knifetype.d));
               arg6.method_22903();

               boolean flag;
               try {
                  nAsVoid(arg6, arg1, j, new Vector3f(vector3f1).add(vector3f).mul(k, k, 1.0F));
                  arg6.method_22905(k, k, 1.0F);
                  arg6.method_46416(vector3f.x, vector3f.y, vector3f.z);
                  if (!arg0.method_5767()) {
                     arg6.method_22903();

                     try {
                        arg6.method_34425(amatrix4f[1]);
                        arg6.method_22905(0.72F, 0.72F, 0.72F);
                        oAsVoid(arg0, arg1, class_1306, j, knifetype, arg6, arg7, arg8);
                     } finally {
                        arg6.method_22909();
                     }
                  }

                  arg6.method_34425(amatrix4f[0]);

                  for (int k = 0; k < knifemesh.parts().size(); k++) {
                     KnifeMesh.Type_m knifemesh$type_m = knifemesh.parts().get(k);
                     arg6.method_22903();

                     try {
                        arg6.method_34425(amatrix4f[k + 2]);
                        ViewModelGate.dAsVoid(arg1, j < 0, arg6, knifemesh$type_m.vertices(), j);
                        if (knifemesh$type_m.name().equals("blade")) {
                           WeaponTrailRenderer.lAsVoid(arg1, arg2, knifemesh$type_m.vertices(), j, arg6, arg3, GenericBjState$type_i.J == 3, arg7);
                        }

                        if (knifemesh$type_m.tint()) {
                           float[] afloat = g[swordmodels.ZAsInt()];
                           int l = class_765.method_23687(Math.max(class_765.method_24186(arg8), 11), class_765.method_24187(arg8));
                           arg7.method_73483(
                              arg6,
                              class_12249.method_75982(KnifeAssets.kAsIdentifier(0)),
                              (var6x, var7x) -> QuaternionDoubleMath(knifemesh$type_m, var6x, var7x, l, j, 0, afloat, d0)
                           );

                           for (int i1 = 1; i1 <= 2; i1++) {
                              int j1 = i1;
                              arg7.method_73529(1)
                                 .method_73483(
                                    arg6,
                                    class_12249.method_76014(KnifeAssets.kAsIdentifier(i1)),
                                    (var7x, var8x) -> QuaternionDoubleMath(knifemesh$type_m, var7x, var8x, l, j, j1, afloat, d0)
                                 );
                           }
                        } else {
                           arg7.method_73483(
                              arg6,
                              class_12249.method_75982(KnifeAssets.nAsIdentifier(knifetype)),
                              (var3x, var4x) -> ItemStackHelper(knifemesh$type_m, var3x, var4x, arg8, j, false)
                           );
                        }

                        if (swordmodels.D.getValue() && arg2.method_7958()) {
                           arg7.method_73529(2)
                              .method_73483(arg6, class_12249.method_75995(), (var3x, var4x) -> ItemStackHelper(knifemesh$type_m, var3x, var4x, arg8, j, true));
                        }
                     } finally {
                        arg6.method_22909();
                     }
                  }

                  flag = true;
               } finally {
                  arg6.method_22909();
               }

               return flag;
            }
         }
      } else {
         return false;
      }
   }

   private static boolean GAsBoolean(
      class_742 arg0,
      class_1268 arg1,
      class_1306 arg2,
      int arg3,
      class_1799 arg4,
      float arg5,
      float arg6,
      float arg7,
      class_4587 arg8,
      class_11659 arg9,
      int arg10,
      SwordModels arg11,
      KnifeMesh arg12
   ) {
      if (!arg0.method_6115() && !arg0.method_6123() && arg4.method_75218().comp_4975() == class_12122.field_63399) {
         arg8.method_22903();

         boolean flag;
         try {
            KnifeType knifetype = arg11.fAsBc();
            Wa Wa = knifetype == KnifeType.LEDGER ? m_.lAsWa(arg3, arg5, arg6, arg11.f.getValue().floatValue()) : m_.BAsWa(arg3, arg5, arg6);
            Vector3f vector3f = new Vector3f(arg3 * arg11.H.getValue().floatValue(), arg11.F.getValue().floatValue(), arg11.C.getValue().floatValue());
            nAsVoid(arg8, arg1, arg3, Wa.weapon().getTranslation(new Vector3f()).add(vector3f));
            arg8.method_46416(vector3f.x, vector3f.y, vector3f.z);
            if (knifetype == KnifeType.WATCH) {
               GenericBjState GenericBjState = arg11.WAsBj(arg1);
               if (!class_310.method_1551().method_1569()) {
                  GenericBjState.sAsVoid();
               }

               double d0 = JDoubleOps.dAsDouble() + Math.clamp(arg7, 0.0F, 1.0F) * 0.05;
               WatchInspectAnimation.Type_g watchinspectanimation$type_g = arg11.NAsQt(arg1)
                  .sAsQt_Type_g(GenericBjState.CAsBj_Type_i(arg4, knifetype, d0, arg5, false), d0);
               Wa = m_.YAsWa(Wa, arg3, watchinspectanimation$type_g.phase(), watchinspectanimation$type_g.weight());
            }

            if (!arg0.method_5767()) {
               arg8.method_22903();

               try {
                  arg8.method_34425(Wa.arm());
                  arg8.method_22905(0.72F, 0.72F, 0.72F);
                  oAsVoid(arg0, arg1, arg2, arg3, knifetype, arg8, arg9, arg10);
               } finally {
                  arg8.method_22909();
               }
            }

            arg8.method_34425(Wa.weapon());

            for (KnifeMesh.Type_m knifemesh$type_m : arg12.parts()) {
               arg8.method_22903();

               try {
                  if (knifemesh$type_m.name().equals("case")) {
                     m_.jAsVoid(arg8, arg11.f.getValue().floatValue());
                  }

                  int i = knifetype != KnifeType.LEDGER && !knifemesh$type_m.name().equals("case") ? arg3 : 1;
                  ViewModelGate.dAsVoid(arg1, arg3 < 0, arg8, knifemesh$type_m.vertices(), i);
                  arg9.method_73483(
                     arg8,
                     class_12249.method_75982(KnifeAssets.nAsIdentifier(knifetype)),
                     (var3x, var4x) -> ItemStackHelper(knifemesh$type_m, var3x, var4x, arg10, i, false)
                  );
                  if (arg11.D.getValue() && arg4.method_7958()) {
                     arg9.method_73529(1)
                        .method_73483(arg8, class_12249.method_75995(), (var3x, var4x) -> ItemStackHelper(knifemesh$type_m, var3x, var4x, arg10, i, true));
                  }
               } finally {
                  arg8.method_22909();
               }
            }

            flag = true;
         } finally {
            arg8.method_22909();
         }

         return flag;
      } else {
         return false;
      }
   }

   private static void nAsVoid(class_4587 arg0, class_1268 arg1, int arg2, Vector3f arg3) {
      ViewModel viewmodel = ViewModel.qAsViewModel();
      if (viewmodel != null && viewmodel.isRuntimeActive()) {
         viewmodel.GenericVoidOps(arg0, arg1, arg2 < 0);
         arg0.method_46416(arg3.x, arg3.y, arg3.z);
         viewmodel.yAsVoid(arg0, arg1, arg2 < 0);
         arg0.method_46416(-arg3.x, -arg3.y, -arg3.z);
      }
   }

   private static void oAsVoid(class_742 arg0, class_1268 arg1, class_1306 arg2, int arg3, KnifeType arg4, class_4587 arg5, class_11659 arg6, int arg7) {
      class_1007 class_1007 = class_310.method_1551().method_1561().method_74405(arg0);
      arg5.method_22903();

      try {
         int i = arg0.method_52814().comp_1629() == class_7920.field_41122 ? 1 : 0;
         Switch2.JDoubleOps(arg5, arg4, arg3, i != 0);
         class_2960 class_2960 = arg0.method_52814().comp_1626().comp_3627();
         if (arg2 == class_1306.field_6183) {
            class_1007.method_4220(arg5, arg6, arg7, class_2960, arg0.method_74091(class_1664.field_7570));
         } else {
            class_1007.method_4221(arg5, arg6, arg7, class_2960, arg0.method_74091(class_1664.field_7568));
         }

         class_591 class_591 = (class_591)class_1007.method_4038();
         ViewModelGate.WAsVoid(arg1, arg3 < 0, arg5, arg2 == class_1306.field_6183 ? class_591.field_3401 : class_591.field_27433);
         FlameParticles.PAsVoid(arg2, arg5, arg6, true);
      } finally {
         arg5.method_22909();
      }
   }

   private static void ItemStackHelper(KnifeMesh.Type_m arg0, class_4665 arg1, class_4588 arg2, int arg3, int arg4, boolean arg5) {
      float[] afloat = arg0.vertices();

      for (int i = 0; i < afloat.length; i += 32) {
         for (int j = 0; j < 4; j++) {
            int k = i + KnifeMesh.vertexIndex(arg4, j) * 8;
            arg2.method_56824(arg1, arg4 * afloat[k], afloat[k + 1], afloat[k + 2])
               .method_39415(-1)
               .method_22913(arg5 ? arg4 * afloat[k] : afloat[k + 3], arg5 ? afloat[k + 1] : afloat[k + 4])
               .method_22922(class_4608.field_21444)
               .method_60803(arg3)
               .method_60831(arg1, arg4 * afloat[k + 5], afloat[k + 6], afloat[k + 7]);
         }
      }
   }

   static void QuaternionDoubleMath(KnifeMesh.Type_m arg0, class_4665 arg1, class_4588 arg2, int arg3, int arg4, int arg5, float[] arg6, double arg7) {
      float[] afloat = arg0.vertices();
      float[] afloat1 = arg0.finishUv();
      int[] aint = arg0.finishColor();
      float f = i[arg5];
      float f1 = (float)(arg7 * J[arg5] % 1.0) + (arg5 == 1 ? 0.37F : 0.0F);
      float f2 = (float)(arg7 * S[arg5] % 1.0);
      float f3 = (float)(arg7 % 3600.0);

      for (int i = 0; i < afloat.length; i += 32) {
         for (int j = 0; j < 4; j++) {
            int k = i + KnifeMesh.vertexIndex(arg4, j) * 8;
            float f4 = afloat1[k / 4];
            float f5 = afloat1[k / 4 + 1];
            int l;
            if (arg5 == 0) {
               float f6 = 1.25F * (aint[k / 8] & 0xFF) / 255.0F;
               l = cAsInt(1.0F, arg6[0] * f6, arg6[1] * f6, arg6[2] * f6);
            } else if (arg5 == 1) {
               float f7 = 0.5F + 0.5F * (float)Math.sin(f5 * 7.0F - f3 * 1.3F);
               l = cAsInt(0.85F, arg6[3] + (arg6[6] - arg6[3]) * f7, arg6[4] + (arg6[7] - arg6[4]) * f7, arg6[5] + (arg6[8] - arg6[5]) * f7);
            } else {
               l = cAsInt(0.75F + 0.25F * (float)Math.sin(f5 * 23.0F + f4 * 11.0F - f3 * 3.1F), 1.0F, 1.0F, 1.0F);
            }

            arg2.method_56824(arg1, arg4 * afloat[k], afloat[k + 1], afloat[k + 2])
               .method_39415(l)
               .method_22913(f4 * f + f1, f5 * f + f2)
               .method_22922(class_4608.field_21444)
               .method_60803(arg3)
               .method_60831(arg1, arg4 * afloat[k + 5], afloat[k + 6], afloat[k + 7]);
         }
      }
   }

   private static int cAsInt(float arg0, float arg1, float arg2, float arg3) {
      return Math.round(Math.clamp(arg0, 0.0F, 1.0F) * 255.0F) << 24
         | Math.round(Math.clamp(arg1, 0.0F, 1.0F) * 255.0F) << 16
         | Math.round(Math.clamp(arg2, 0.0F, 1.0F) * 255.0F) << 8
         | Math.round(Math.clamp(arg3, 0.0F, 1.0F) * 255.0F);
   }

   private BladeGeometry() {
   }
}
