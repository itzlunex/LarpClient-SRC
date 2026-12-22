package lol.lunexsolutions;

import lol.lunexsolutions.module.CustomSky;
import lol.lunexsolutions.module.Halloween;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_276;
import net.minecraft.class_310;

public final class SkyEffectManager implements AutoCloseable {
   private static SkyEffectManager B;
   private static final Set<String> Q = new HashSet<>();
   private static int T = -1;
   private static boolean I;
   private final Component_BL F = new Component_BL();
   private final Map<String, AutoCloseableRender> b = new HashMap<>();
   private AutoCloseableRender k;
   private String G;
   private int M = -1;
   private double t = 0.0 / 0.0;
   private boolean d;

   public SkyEffectManager() {
      B = this;
   }

   public static boolean gAsBoolean(String arg0) {
      return I || T != BloomQuality.J || !Q.contains(arg0);
   }

   public static boolean WAsBoolean() {
      return gAsBoolean("Nebula");
   }

   public static void RenderKStage() {
      I = true;
   }

   public static void vAsVoid() {
      if (B != null) {
         B.d = false;
      }

      if (I || T != BloomQuality.J) {
         Q.clear();
         T = BloomQuality.J;
         I = false;
         if (B != null) {
            PetGeometryBuilder.GenericVoidOps();
         }
      }

      CustomSky customsky = CustomSky.NAsCustomSky();
      if (B != null
         && (!Halloween.OAsBoolean() && (customsky == null || !customsky.isOperational()) || class_310.method_1551().field_1687 == null)
         && B.k != null) {
         PetGeometryBuilder.close();
         ClientLog.GenericVoidOps("Sky", "Sky renderer disabled; GPU resources released");
      }
   }

   public static boolean AAsBoolean() {
      return B != null && B.d && Halloween.OAsBoolean() && gAsBoolean("Harvest Moon");
   }

   public boolean QAsBoolean(class_276 arg1) {
      if (false) {
         return false;
      } else {
         this.d = false;
         if (Halloween.OAsBoolean() && gAsBoolean("Harvest Moon")) {
            long i = Obf_258fd3b6.RAsLong();

            boolean flag;
            try {
               if (this.M != BloomQuality.J) {
                  this.GenericVoidOps();
               }

               if (!"Harvest Moon".equals(this.G)) {
                  if (this.k != null) {
                     this.k.close();
                  }

                  this.G = "Harvest Moon";
                  this.t = 0.0 / 0.0;
                  this.k = this.b.computeIfAbsent(this.G, arg0 -> new SkyShaderEfectDy());
                  ClientLog.GenericVoidOps("Halloween", "Harvest Moon owns the sky; existing selections retained");
               }

               double d0 = JDoubleOps.RDoubleOps();
               this.F.a = Double.isNaN(this.t) ? 0.0 : Math.clamp(d0 - this.t, 0.0, 0.1);
               this.t = d0;
               this.F.L = arg1;
               this.k.render(this.F);
               this.d = true;
               return true;
            } catch (IOException | RuntimeException runtimeexception) {
               Q.add("Harvest Moon");
               T = BloomQuality.J;
               this.close();
               ClientLog.lAsVoid("Halloween", "Harvest Moon shader failed; existing or native sky restored until F3+T or toggle", runtimeexception);
               flag = false;
            } finally {
               this.F.L = null;
               Obf_258fd3b6.aAsVoid("Harvest Moon CPU", i);
            }

            return flag;
         } else {
            return false;
         }
      }
   }

   public boolean SAsBoolean(class_276 arg1, CustomSky arg2) {
      if (false) {
         return false;
      } else if (!gAsBoolean(arg2.ZAsString())) {
         return false;
      } else {
         long i = Obf_258fd3b6.RAsLong();

         boolean flag;
         try {
            if (this.M != BloomQuality.J) {
               this.GenericVoidOps();
            }

            if (!arg2.ZAsString().equals(this.G)) {
               if (this.k != null) {
                  this.k.close();
               }

               this.t = 0.0 / 0.0;
               this.G = arg2.ZAsString();
               this.k = this.b.computeIfAbsent(this.G, arg0 -> {
                  return (AutoCloseableRender)(switch (arg0) {
                     case "Ocean" -> new SkyShaderEfectDw();
                     case "Israel Flag" -> new SkyShaderEfectDm();
                     default -> new NebulaSkyRenderer();
                  });
               });
               ClientLog.GenericVoidOps("Sky", "Sky mode switched: {}; resource generation={}", this.G, this.M);
            }

            double d0 = JDoubleOps.RDoubleOps();
            this.F.a = Double.isNaN(this.t) ? 0.0 : Math.clamp(d0 - this.t, 0.0, 0.1);
            this.t = d0;
            this.F.L = arg1;
            this.F.U = arg2;
            this.k.render(this.F);
            return true;
         } catch (IOException | RuntimeException runtimeexception) {
            Q.add(arg2.ZAsString());
            T = BloomQuality.J;
            this.close();
            ClientLog.lAsVoid("Sky", arg2.ZAsString() + " failed; using vanilla sky until F3+T or disable/enable; generation=" + this.M, runtimeexception);
            flag = false;
         } finally {
            this.F.L = null;
            this.F.U = null;
            Obf_258fd3b6.aAsVoid("Sky", i);
         }

         return flag;
      }
   }

   private void GenericVoidOps() {
      for (AutoCloseableRender AutoCloseableRender : this.b.values()) {
         AutoCloseableRender.reload();
      }

      this.F.I.close();
      this.M = BloomQuality.J;
      this.t = 0.0 / 0.0;
   }

   @Override
   public void close() {
      this.d = false;

      for (AutoCloseableRender AutoCloseableRender : this.b.values()) {
         AutoCloseableRender.close();
      }

      this.k = null;
      this.F.I.close();
      this.G = null;
      this.t = 0.0 / 0.0;
   }
}
