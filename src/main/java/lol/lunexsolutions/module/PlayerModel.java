package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.BloomQuality;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.EffectDrawBuffers;
import lol.lunexsolutions.SahurPetRenderer;
import lol.lunexsolutions.bw;
import lol.lunexsolutions.p5;
import lol.lunexsolutions.qy;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_10017;
import net.minecraft.class_10042;
import net.minecraft.class_1306;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import org.joml.Matrix4f;

public final class PlayerModel extends Module {
   private static PlayerModel g;
   private final NumberSetting F = this.addSetting(new NumberSetting("Scale", "Visual character size", 1.0, 0.5, 2.0, 0.05));
   private final BooleanSetting Q = this.addSetting(new BooleanSetting("Show Timing", "Show CPU model submission timing", false));
   private Object k;
   private Object c;
   private long x;
   private long r;
   private long H;
   private boolean b;
   private class_10042 P;
   private int h = -1;
   private final Matrix4f u = new Matrix4f();
   private float Z;
   private boolean O;
   private bw d;

   public PlayerModel() {
      super("Player Model", "Replace your rendered player with Tung Tung Tung Sahur", Category.VISUALS, -1);
      g = this;
   }

   public static PlayerModel hAsPlayerModel() {
      return g;
   }

   public List<Setting<?>> eAsList() {
      return List.of(this.F);
   }

   public List<Setting<?>> QAsList() {
      return List.of(this.Q);
   }

   public boolean zAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(54) == 1399119291
         ? this.isRuntimeActive() && this.h != BloomQuality.J && SahurPetRenderer.SAsBoolean()
         : false;
   }

   public boolean FAsBoolean(class_10017 arg1) {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(55) == 1124113650 ? this.zAsBoolean() && this.P == arg1 : false;
   }

   public void LAsVoid(class_10042 arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(56) == 284547227) {
         this.P = arg1;
      }
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(57) != 630200636) {
         throw new AuthorizationChangedException();
      } else {
         this.LAsVoid();

         try {
            this.FAsVoid();
         } catch (Exception exception) {
            ClientLog.lAsVoid("PlayerModel", "Mesh stage failed; retaining native body", exception);
            this.setEnabled(false);
         }
      }
   }

   private void FAsVoid() {
      SahurPetRenderer.bAsVoid();
      if (this.d == null || this.d.pAsAo_Type_u() != SahurPetRenderer.TAsAo_Type_u()) {
         this.d = new bw(SahurPetRenderer.TAsAo_Type_u());
      }

      ClientLog.XAsVoid("PlayerModel", "Sahur ready: walk rig, {} triangles, scale={}", this.d.aAsAo_Type_u().triangles(), this.F.getValue());
   }

   @Override
   public void onDisable() {
      this.LAsVoid();
   }

   public void LAsVoid() {
      this.b = false;
      this.P = null;
      this.k = this.c = null;
      this.H = this.r = 0L;
   }

   public void SAsVoid() {
      this.LAsVoid();
      this.h = BloomQuality.J;
   }

   public void qAsVoid(float arg1, class_243 arg2) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(58) == 2017495199) {
         this.b = false;
         if (this.isRuntimeActive() && this.isInGame() && this.h != BloomQuality.J) {
            if (!SahurPetRenderer.SAsBoolean() || this.d == null || this.d.pAsAo_Type_u() != SahurPetRenderer.TAsAo_Type_u()) {
               this.FAsVoid();
            }

            if (this.zAsBoolean() && this.isInGame()) {
               class_746 class_746 = mc.field_1724;
               if (this.k != class_746 || this.c != mc.field_1687) {
                  class_10042 class_10042 = this.P;
                  this.LAsVoid();
                  this.P = class_10042;
                  this.k = class_746;
                  this.c = mc.field_1687;
               }

               if ((!mc.field_1690.method_31044().method_31034() || p5.oAsBoolean()) && this.P != null) {
                  this.Z = this.F.getValue().floatValue();
                  this.O = class_746.method_18276();
                  this.d.xAsFloatArray(this.P.field_53450, this.P.field_53451);
                  qy.cAsMatrix4f(
                     this.u,
                     SahurPetRenderer.TAsAo_Type_u(),
                     (float)(class_3532.method_16436(arg1, class_746.field_6038, class_746.method_23317()) - arg2.field_1352),
                     (float)(class_3532.method_16436(arg1, class_746.field_5971, class_746.method_23318()) - arg2.field_1351),
                     (float)(class_3532.method_16436(arg1, class_746.field_5989, class_746.method_23321()) - arg2.field_1350),
                     (float)Math.toRadians(Module3DUI.PAsFloat(class_746, class_3532.method_17821(arg1, class_746.field_6220, class_746.field_6283), arg1)),
                     this.Z,
                     this.O
                  );
                  this.b = true;
               }
            }
         }
      }
   }

   public void MAsVoid(class_4587 arg1, EffectDrawBuffers arg2) {
      if (this.isEnabled()
         && RecoveredRuntimeOperations.m2(59) == 2094663685
         && this.b
         && this.zAsBoolean()
         && this.k == mc.field_1724
         && this.c == mc.field_1687) {
         long i = System.nanoTime();

         try {
            SahurPetRenderer.qAsVoid(arg1, arg2, this.u, this.d.vAsFloatArray(), this.d.aAsAo_Type_u().colors());
         } catch (RuntimeException runtimeexception) {
            ClientLog.lAsVoid("PlayerModel", "Submission failed; restoring native body", runtimeexception);
            this.setEnabled(false);
         }

         if (this.Q.getValue()) {
            this.r = this.r + (System.nanoTime() - i);
            this.H++;
            if (System.nanoTime() - this.x > 1000000000L) {
               mc.field_1724
                  .method_7353(
                     class_2561.method_43470(
                        String.format(Locale.ROOT, "%s: %.3f ms CPU/frame", "Tung Tung Tung Sahur", this.r / 1000000.0 / Math.max(1L, this.H))
                     ),
                     true
                  );
               this.x = System.nanoTime();
               this.r = this.H = 0L;
            }
         }
      }
   }

   public boolean vAsBoolean(class_10017 arg1, class_1306 arg2, class_4587 arg3) {
      if (!this.isEnabled() || RecoveredRuntimeOperations.m2(60) != 616115040) {
         return false;
      } else if (this.FAsBoolean(arg1) && this.b) {
         int i = arg2 == class_1306.field_6183 ? 1 : 0;
         qy.JAsVoid(arg3, SahurPetRenderer.TAsAo_Type_u(), i != 0, this.d.NAsVector3f(i != 0, qy.gAsVector3f(i != 0)), this.Z, this.O, this.P.field_53453);
         return true;
      } else {
         return false;
      }
   }
}
