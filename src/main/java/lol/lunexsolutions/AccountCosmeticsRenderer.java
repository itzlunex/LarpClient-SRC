package lol.lunexsolutions;

import lol.lunexsolutions.module.Capes;
import lol.lunexsolutions.module.ChinaHat;
import lol.lunexsolutions.module.HeadlessKorblox;
import lol.lunexsolutions.module.SkinChanger;
import lol.lunexsolutions.module.Wings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import net.minecraft.class_10055;
import net.minecraft.class_11255;
import net.minecraft.class_12249;
import net.minecraft.class_1664;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4608;
import net.minecraft.class_8685;
import net.minecraft.class_9950;
import net.minecraft.class_4587.class_4665;
import net.minecraft.class_4597.class_4598;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;

public final class AccountCosmeticsRenderer {
   private static final int X = 15728880;
   static final float T = 1.85F;
   static final float H = 0.15F;
   static final float v = 1.4F;
   static final float W = 0.15F;
   private final YListOps.Type_j r = new YListOps.Type_j();
   private DragonWingRenderer.Type_q J;
   private String I = "";
   private static int c = -1;
   private static final ChinaHatFireRenderer S = new ChinaHatFireRenderer(0L);

   static ChinaHat.Type_a AAsChinaHat_Type_a() {
      ChinaHat chinahat = ChinaHat.uAsChinaHat();
      return chinahat == null ? null : chinahat.VAsChinaHat_Type_a();
   }

   static Wings.Type_n oAsWings_Type_n() {
      Wings wings = Wings.tAsWings();
      return wings == null ? null : wings.PAsWings_Type_n();
   }

   static boolean AAsBoolean() {
      HeadlessKorblox headlesskorblox = HeadlessKorblox.lAsHeadlessKorblox();
      return headlesskorblox != null && headlesskorblox.AAsBoolean();
   }

   static La pAsLa() {
      HeadlessKorblox headlesskorblox = HeadlessKorblox.lAsHeadlessKorblox();
      return headlesskorblox == null ? null : headlesskorblox.uAsLa();
   }

   static double jAsDouble(ChinaHat.Type_a arg0, Wings.Type_n arg1) {
      double d0 = arg0 == null ? 0.0 : arg0.rise() + 0.05;
      if (arg1 != null) {
         d0 = Math.max(d0, (double)((arg1.dragon() ? 0.15F : 0.15F) * arg1.size()));
      }

      return d0;
   }

   static double DAsDouble(ChinaHat.Type_a arg0, Wings.Type_n arg1) {
      double d0 = arg0 == null ? 0.0 : arg0.radius() + 0.05;
      if (arg1 != null) {
         d0 = Math.max(d0, (double)((arg1.dragon() ? 1.4F : 1.85F) * arg1.size()));
      }

      return d0;
   }

   static class_8685 DAsSkinTextures(UUID arg0, class_8685 arg1) {
      class_8685 class_8685 = SkinNameChanger.HAsSkinTextures(arg0, arg1);
      SkinChanger skinchanger = SkinChanger.pAsSkinChanger();
      if (skinchanger != null) {
         class_8685 = skinchanger.zAsSkinTextures(class_8685);
      }

      Capes capes = Capes.gAsCapes();
      return capes == null ? class_8685 : capes.VAsSkinTextures(class_8685);
   }

   static void DAsVoid(class_10055 arg0, W9.Type_w arg1) {
      float f = arg1.walkSpeed() / 4.0F;
      arg0.field_53537 = Math.clamp(f * 300.0F, 0.0F, 150.0F);
      arg0.field_53538 = 0.0F;
      float f1 = arg1.walkPosition() * 0.15F;
      float f2 = Math.min(0.1F, f);
      arg0.field_53536 = (float)Math.sin(f1 * 6.0F) * 32.0F * f2;
   }

   static class_2960 TAsIdentifier(class_8685 arg0) {
      return arg0.comp_1627() != null && class_310.method_1551().field_1690.method_32594(class_1664.field_7559) ? arg0.comp_1627().comp_3627() : null;
   }

   AccountCosmeticsRenderer.Type_b OAsB1_Type_b(class_2960 arg1, ChinaHat.Type_a arg2, Wings.Type_n arg3, W9.Type_w arg4, class_9950 arg5) {
      return this.OAsB1_Type_b(arg1, arg2, arg3, false, null, arg4, arg5);
   }

   AccountCosmeticsRenderer.Type_b OAsB1_Type_b(
      class_2960 arg1, ChinaHat.Type_a arg2, Wings.Type_n arg3, boolean arg4, La arg5, W9.Type_w arg6, class_9950 arg7
   ) {
      if (arg7 == null) {
         arg1 = null;
      }

      float f = arg6.ageInTicks();
      this.r.cAsVoid(f, false, arg6.walkSpeed(), false, false, class_243.field_1353);
      DragonWingRenderer.Type_n dragonwingrenderer$type_n = null;
      if (arg3 != null && arg3.dragon()) {
         if (this.J == null) {
            this.J = DragonWingRenderer.Type_q.XAsMe_Type_q();
         }

         this.r.PlayerActionHandler(DragonWingRenderer.MAsFloat(this.r.aAsFloat(), 0.0F, 0.0F, 0.0F));
         dragonwingrenderer$type_n = DragonWingRenderer.NAsMe_Type_n(this.r.ZAsFloat(), this.r.aAsFloat(), 0.0F, 0.0F, 0.0F);
      }

      String s = (arg1 == null ? "-" : arg1)
         + "|"
         + (arg2 == null ? "-" : arg2.label())
         + "|"
         + (arg3 == null ? "-" : (arg3.dragon() ? "dragon" : "luminous"))
         + "|"
         + arg4
         + "|"
         + (arg5 == null ? "-" : arg5.legs());
      if (!s.equals(this.I)) {
         this.I = s;
         ClientLog.GenericVoidOps(
            "Menu",
            "Account model cosmetics: cape={}, hat={}, wings={}, headless={}, korblox={}",
            arg1 == null ? "none" : arg1,
            arg2 == null ? "none" : arg2.label(),
            arg3 == null ? "none" : (arg3.dragon() ? "Ender Dragon" : "Luminous"),
            arg4,
            arg5 == null ? "none" : (arg5.right() && arg5.left() ? "both legs" : (arg5.right() ? "right leg" : "left leg"))
         );
      }

      if (arg1 == null && arg2 == null && arg3 == null && !arg4 && arg5 == null) {
         return null;
      } else {
         int i = arg3 == null ? 0 : Wings.OAsInt(arg3.first(), arg3.second(), f / 20.0);
         int j = arg3 == null ? 0 : Wings.DAsInt(arg3.first(), arg3.second(), f / 20.0);
         return new AccountCosmeticsRenderer.Type_b(arg7, arg1, arg2, arg3, i, j, this.J, dragonwingrenderer$type_n, f, this.r.aAsFloat(), arg4, arg5);
      }
   }

   public static void Obf_863015af(class_11255 arg0, Matrix4fc arg1, class_4587 arg2, class_4598 arg3) {
      if (arg0.comp_4141() instanceof CosmeticPlayerModel cosmeticplayermodel && cosmeticplayermodel.HAsB1_Type_b() != null) {
         int i = BloomQuality.J;
         if (c != i) {
            AccountCosmeticsRenderer.Type_b accountcosmeticsrenderer$type_b = cosmeticplayermodel.HAsB1_Type_b();

            try {
               if (accountcosmeticsrenderer$type_b.cape() != null) {
                  accountcosmeticsrenderer$type_b.capeModel().method_62110(cosmeticplayermodel.QAsPlayerEntityRenderState());
                  accountcosmeticsrenderer$type_b.capeModel()
                     .method_60879(arg2, arg3.method_73477(class_12249.method_75982(accountcosmeticsrenderer$type_b.cape())), 15728880, class_4608.field_21444);
                  arg3.method_22993();
               }

               La La = accountcosmeticsrenderer$type_b.korblox();
               if (La != null) {
                  if (La.right()) {
                     KorbloxLegRenderer.xAsVoid(arg2, arg3, cosmeticplayermodel.tAsModelPart(), La, 15728880, class_4608.field_21444, false);
                  }

                  if (La.left()) {
                     KorbloxLegRenderer.xAsVoid(arg2, arg3, cosmeticplayermodel.PAsModelPart(), La, 15728880, class_4608.field_21444, true);
                  }
               }

               Wings.Type_n wings$type_n = accountcosmeticsrenderer$type_b.wings();
               if (wings$type_n != null && wings$type_n.dragon()) {
                  class_4587 class_4587 = new class_4587();
                  class_4587.method_23760().method_66521(arg2.method_23760());
                  cosmeticplayermodel.vAsModelPart().method_22703(class_4587);
                  DragonWingRenderer.Type_q dragonwingrenderer$type_q = accountcosmeticsrenderer$type_b.dragon();
                  DragonWingRenderer.Type_n dragonwingrenderer$type_n = accountcosmeticsrenderer$type_b.angles();
                  dragonwingrenderer$type_q.eAsVoid(dragonwingrenderer$type_n);
                  dragonwingrenderer$type_q.mAsVoid(
                     class_4587,
                     arg3.method_73477(DragonWingRenderer.mAsRenderLayer(wings$type_n.dragonColor())),
                     wings$type_n.size(),
                     false,
                     15728880,
                     wings$type_n.dragonColor()
                  );
                  arg3.method_22993();
               }

               AccountCosmeticsRenderer.Type_d accountcosmeticsrenderer$type_d = new AccountCosmeticsRenderer.Type_d();
               ZAsVoid(
                  accountcosmeticsrenderer$type_d,
                  cosmeticplayermodel,
                  new Matrix4f(arg1).invert().mul(arg2.method_23760().method_23761()),
                  accountcosmeticsrenderer$type_b
               );
               class_4587 class_4587 = new class_4587();
               class_4587.method_23760().method_23761().set(arg1);
               accountcosmeticsrenderer$type_d.PAsVoid(arg3, class_4587);
            } catch (RuntimeException runtimeexception) {
               c = i;
               ClientLog.lAsVoid("Menu", "Account model cosmetics submission failed; body only until resource reload", runtimeexception);
            }
         }
      }
   }

   static void ZAsVoid(AccountCosmeticsRenderer.Type_d arg0, CosmeticPlayerModel arg1, Matrix4f arg2, AccountCosmeticsRenderer.Type_b arg3) {
      ChinaHat.Type_a chinahat$type_a = arg3.hat();
      if (chinahat$type_a != null) {
         class_4587 class_4587 = new class_4587();
         class_4587.method_23760().method_23761().set(arg2);
         arg1.XAsModelPart().method_22703(class_4587);
         arg0.blend(ParticleEmitterConfig.Type_g.ALPHA);
         HornsMeshRenderer.Type_s hornsmeshrenderer$type_s = chinahat$type_a.horns() != null ? HornsMeshRenderer.RAsM5_Type_s() : null;
         if (hornsmeshrenderer$type_s != null) {
            float f = (float)chinahat$type_a.radius();
            Vector3f vector3f = arg2.transformDirection(0.0F, -1.0F, 0.0F, new Vector3f()).normalize();
            Vector3f vector3f1 = class_4587.method_23760()
               .method_23761()
               .transformPosition(0.0F, -0.5F, hornsmeshrenderer$type_s.centerZ() * f, new Vector3f())
               .add(new Vector3f(vector3f).mul(0.24F * f));
            S.IAsVoid(
               arg3.age() / 20.0,
               vector3f1.x,
               vector3f1.y,
               vector3f1.z,
               vector3f.x,
               vector3f.y,
               vector3f.z,
               f * chinahat$type_a.horns().size(),
               chinahat$type_a.horns().heat()
            );
            arg0.PlayerActionHandler(class_4587.method_23760().method_23761(), chinahat$type_a.radius(), chinahat$type_a.horns(), S);
         } else if (chinahat$type_a.accessory() != null) {
            List list = HatMeshLoader.aAsList(chinahat$type_a.accessory());
            int i = !list.isEmpty() && BitcoinPetMesh.nAsBoolean("Menu") ? 1 : 0;
            HatMeshLoader.gAsVoid(
               arg0,
               class_4587.method_23760().method_23761(),
               chinahat$type_a.accessory(),
               chinahat$type_a.radius(),
               (chinahat$type_a.top() >>> 24) / 255.0,
               i == 0
            );
            if (i != 0) {
               for (Object _o : list) {
                  HatMeshLoader.Type_a hatmeshloader$type_a = (HatMeshLoader.Type_a)_o;
                  arg0.JDoubleOps(
                     hatmeshloader$type_a.coin(),
                     HatMeshLoader.kAsMatrix4f(class_4587.method_23760().method_23761(), hatmeshloader$type_a, chinahat$type_a.radius(), new Matrix4f())
                  );
               }
            }
         } else if (chinahat$type_a.kippah()) {
            Matrix4fTransformHelper.Obf_5819aee9(
               arg0,
               class_4587.method_23760().method_23761(),
               chinahat$type_a.radius(),
               chinahat$type_a.height(),
               chinahat$type_a.offset(),
               chinahat$type_a.top(),
               chinahat$type_a.rim(),
               chinahat$type_a.outline()
            );
         } else {
            MatrixOpsBasic.JDoubleOps(
               arg0,
               class_4587.method_23760().method_23761(),
               chinahat$type_a.radius(),
               chinahat$type_a.height(),
               chinahat$type_a.offset(),
               chinahat$type_a.top(),
               chinahat$type_a.rim(),
               chinahat$type_a.outline()
            );
         }
      }

      if (arg3.wings() != null && !arg3.wings().dragon()) {
         ChunkRegionHelper(arg0, arg1, arg2, arg3, arg3.wings());
      }
   }

   private static void ChunkRegionHelper(
      AccountCosmeticsRenderer.Type_d arg0, CosmeticPlayerModel arg1, Matrix4f arg2, AccountCosmeticsRenderer.Type_b arg3, Wings.Type_n arg4
   ) {
      class_4587 class_4587 = new class_4587();
      class_4587.method_23760().method_23761().set(arg2);
      arg1.vAsModelPart().method_22703(class_4587);
      YListOps.Type_h YListOps$type_h = YListOps.rAsRo_Type_h(0.0F, 0.0F, 0.0F, 0.0F);
      YListOps.Type_v YListOps$type_v = YListOps.vAsRo_Type_v(arg3.age(), arg3.walking(), 0.0F, 0.0F);
      YListOps.Type_r[] aro$type_r = new YListOps.Type_r[2];
      int i = -1;

      for (int j = 0; i <= 1; j++) {
         Matrix4f matrix4f = new Matrix4f(class_4587.method_23760().method_23761())
            .mul(YListOps.RAsMatrix4f(YListOps$type_h, arg3.age(), arg3.walking(), arg4.size(), i, false));
         aro$type_r[j] = YListOps.gAsRo_Type_r(class_243.field_1353, matrix4f, i, YListOps$type_v, arg3.primary(), arg3.secondary(), arg4.size());
         i += 2;
      }

      for (YListOps.Type_x YListOps$type_x : YListOps.Type_x.values()) {
         for (YListOps.Type_r YListOps$type_r : aro$type_r) {
            YListOps.vAsVoid(arg0, YListOps$type_r, YListOps$type_x);
         }
      }
   }

   record Type_b(
      class_9950 capeModel,
      class_2960 cape,
      ChinaHat.Type_a hat,
      Wings.Type_n wings,
      int primary,
      int secondary,
      DragonWingRenderer.Type_q dragon,
      DragonWingRenderer.Type_n angles,
      float age,
      float walking,
      boolean headless,
      La korblox
   ) {
   }

   static final class Type_d implements o_ {
      private final List<AccountCosmeticsRenderer.Type_d.Type_x> E = new ArrayList<>();
      private final List<AccountCosmeticsRenderer.Type_d.Type_z> k = new ArrayList<>();
      private AccountCosmeticsRenderer.Type_d.Type_f K;
      private final Vector3f z = new Vector3f();
      private ParticleEmitterConfig.Type_g a = ParticleEmitterConfig.Type_g.ALPHA;
      private ParticleEmitterConfig.Type_g s;
      private boolean L;
      private boolean b;
      private float[] l = new float[768];
      private int[] t = new int[256];
      private int c;

      @Override
      public void blend(ParticleEmitterConfig.Type_g arg1) {
         this.a = arg1;
      }

      @Override
      public void solid(boolean arg1) {
         this.L = arg1;
      }

      void JDoubleOps(int arg1, Matrix4f arg2) {
         this.k.add(new AccountCosmeticsRenderer.Type_d.Type_z(arg1, arg2));
      }

      void PlayerActionHandler(Matrix4f arg1, double arg2, ChinaHat.Type_y arg4, ChinaHatFireRenderer arg5) {
         this.K = new AccountCosmeticsRenderer.Type_d.Type_f(new Matrix4f(arg1), arg2, arg4, arg5);
      }

      @Override
      public void modelVertex(Matrix4f arg1, float arg2, float arg3, float arg4, int arg5) {
         arg1.transformPosition(arg2, arg3, arg4, this.z);
         this.vertex(this.z.x, this.z.y, this.z.z, arg5);
      }

      @Override
      public void vertex(double arg1, double arg3, double arg5, int arg7) {
         if (this.s != this.a || this.b != this.L) {
            this.RAsVoid();
            this.s = this.a;
            this.b = this.L;
         }

         if (this.c == this.t.length) {
            this.t = Arrays.copyOf(this.t, this.c * 2);
            this.l = Arrays.copyOf(this.l, this.c * 6);
         }

         this.l[this.c * 3] = (float)arg1;
         this.l[this.c * 3 + 1] = (float)arg3;
         this.l[this.c * 3 + 2] = (float)arg5;
         this.t[this.c++] = arg7;
      }

      @Override
      public void ribbon(class_243 arg1, class_243 arg2, double arg3, int arg5, int arg6) {
         double d0 = arg2.field_1352 - arg1.field_1352;
         double PDoubleOps = arg2.field_1351 - arg1.field_1351;
         double d2 = arg2.field_1350 - arg1.field_1350;
         if (!(d0 * d0 + PDoubleOps * PDoubleOps + d2 * d2 < 1.0E-10)) {
            double d3 = Math.hypot(d0, PDoubleOps);
            double VoidPredicate3 = d3 < 1.0E-8 ? 0.5 : PDoubleOps / d3 / 2.0;
            double Obf_37bd83b7 = d3 < 1.0E-8 ? 0.0 : -d0 / d3 / 2.0;
            this.vertex(arg1.field_1352 + VoidPredicate3 * arg3, arg1.field_1351 + Obf_37bd83b7 * arg3, arg1.field_1350, arg5);
            this.vertex(arg2.field_1352 + VoidPredicate3 * arg3, arg2.field_1351 + Obf_37bd83b7 * arg3, arg2.field_1350, arg6);
            this.vertex(arg2.field_1352 - VoidPredicate3 * arg3, arg2.field_1351 - Obf_37bd83b7 * arg3, arg2.field_1350, arg6);
            this.vertex(arg1.field_1352 - VoidPredicate3 * arg3, arg1.field_1351 - Obf_37bd83b7 * arg3, arg1.field_1350, arg5);
         }
      }

      List<Vector3f> aAsList() {
         this.RAsVoid();
         ArrayList arraylist = new ArrayList();

         for (AccountCosmeticsRenderer.Type_d.Type_x accountcosmeticsrenderer$type_d$type_x : this.E) {
            for (int i = 0; i < accountcosmeticsrenderer$type_d$type_x.colors.length; i++) {
               arraylist.add(
                  new Vector3f(
                     accountcosmeticsrenderer$type_d$type_x.points[i * 3],
                     accountcosmeticsrenderer$type_d$type_x.points[i * 3 + 1],
                     accountcosmeticsrenderer$type_d$type_x.points[i * 3 + 2]
                  )
               );
            }
         }

         return arraylist;
      }

      private void RAsVoid() {
         if (this.s != null && this.c > 0) {
            this.E.add(new AccountCosmeticsRenderer.Type_d.Type_x(this.s, this.b, Arrays.copyOf(this.l, this.c * 3), Arrays.copyOf(this.t, this.c)));
         }

         this.c = 0;
      }

      void PAsVoid(class_4598 arg1, class_4587 arg2) {
         this.RAsVoid();

         for (AccountCosmeticsRenderer.Type_d.Type_x accountcosmeticsrenderer$type_d$type_x : this.E) {
            class_4588 class_4588 = arg1.method_73477(
               accountcosmeticsrenderer$type_d$type_x.solid
                  ? EffectGeometryRenderer.pAsRenderLayer()
                  : EffectGeometryRenderer.fAsRenderLayer(accountcosmeticsrenderer$type_d$type_x.blend)
            );

            for (int i = 0; i < accountcosmeticsrenderer$type_d$type_x.colors.length; i++) {
               class_4588.method_56824(
                     arg2.method_23760(),
                     accountcosmeticsrenderer$type_d$type_x.points[i * 3],
                     accountcosmeticsrenderer$type_d$type_x.points[i * 3 + 1],
                     accountcosmeticsrenderer$type_d$type_x.points[i * 3 + 2]
                  )
                  .method_39415(accountcosmeticsrenderer$type_d$type_x.colors[i]);
            }

            arg1.method_22993();
         }

         this.E.clear();
         BitcoinMeshReader.Type_g bitcoinmeshreader$type_g = BitcoinPetMesh.TAsQ6_Type_g();
         if (bitcoinmeshreader$type_g != null) {
            for (AccountCosmeticsRenderer.Type_d.Type_z accountcosmeticsrenderer$type_d$type_z : this.k) {
               BitcoinPetMesh.Type_w bitcoinpetmesh$type_w = BitcoinPetMesh.h.get(accountcosmeticsrenderer$type_d$type_z.coin());
               class_4588 class_4588 = arg1.method_73477(bitcoinpetmesh$type_w.type());
               Matrix4f matrix4f = new Matrix4f(arg2.method_23760().method_23761()).mul(accountcosmeticsrenderer$type_d$type_z.transform());
               float[] afloat = bitcoinmeshreader$type_g.vertices();
               int[] aint = bitcoinmeshreader$type_g.colors();

               for (int j = 0; j < aint.length; j++) {
                  class_4588.method_22918(matrix4f, afloat[j * 5], afloat[j * 5 + 1], afloat[j * 5 + 2])
                     .method_22913(afloat[j * 5 + 3], afloat[j * 5 + 4])
                     .method_39415(aint[j]);
               }

               arg1.method_22993();
            }
         }

         this.k.clear();
         AccountCosmeticsRenderer.Type_d.Type_f accountcosmeticsrenderer$type_d$type_f = this.K;
         this.K = null;
         HornsMeshRenderer.Type_s hornsmeshrenderer$type_s = HornsMeshRenderer.RAsM5_Type_s();
         if (accountcosmeticsrenderer$type_d$type_f != null
            && hornsmeshrenderer$type_s != null
            && HornsMeshRenderer.XAsBoolean(
               accountcosmeticsrenderer$type_d$type_f.look().horn(),
               accountcosmeticsrenderer$type_d$type_f.look().fire(),
               accountcosmeticsrenderer$type_d$type_f.look().core()
            )) {
            HornsMeshRenderer.sAsVoid(
               arg1.method_73477(HornsMeshRenderer.oAsRenderLayer()),
               new Matrix4f(arg2.method_23760().method_23761()).mul(accountcosmeticsrenderer$type_d$type_f.head()),
               hornsmeshrenderer$type_s,
               accountcosmeticsrenderer$type_d$type_f.scale()
            );
            arg1.method_22993();
            class_4665 class_4665 = arg2.method_23760();
            class_4588 class_4588 = arg1.method_73477(ChinaHatFireRenderer.UAsRenderLayer());
            accountcosmeticsrenderer$type_d$type_f.fire()
               .RAsVoid(
                  (var2x, var4x, var6x, var8x, var10x, var12x, var14x) -> {
                     float f = (float)Math.cos(var12x);
                     float f1 = (float)Math.sin(var12x);
                     float f2 = (float)var8x;
                     float f3 = (float)(var8x * var10x);
                     float f4 = (float)var2x;
                     float f5 = (float)var4x;
                     float f6 = (float)var6x;

                     for (int k = 0; k < 4; k++) {
                        float f7 = k != 0 && k != 3 ? 1.0F : -1.0F;
                        float f8 = k < 2 ? -1.0F : 1.0F;
                        class_4588.method_56824(class_4665, f4 + f7 * f2 * f - f8 * f3 * f1, f5 + f7 * f2 * f1 + f8 * f3 * f, f6)
                           .method_22913((f7 + 1.0F) * 0.5F, (f8 + 1.0F) * 0.5F)
                           .method_39415(var14x);
                     }
                  },
                  accountcosmeticsrenderer$type_d$type_f.look().fire(),
                  accountcosmeticsrenderer$type_d$type_f.look().core(),
                  1.0
               );
            arg1.method_22993();
         }
      }

      private record Type_f(Matrix4f head, double scale, ChinaHat.Type_y look, ChinaHatFireRenderer fire) {
      }

      private record Type_x(ParticleEmitterConfig.Type_g blend, boolean solid, float[] points, int[] colors) {
      }

      private record Type_z(int coin, Matrix4f transform) {
      }
   }
}
