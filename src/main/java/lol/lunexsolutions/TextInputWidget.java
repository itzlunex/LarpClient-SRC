package lol.lunexsolutions;

import lol.lunexsolutions.module.GUIAnimation;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.class_310;
import net.minecraft.class_332;
import org.lwjgl.glfw.GLFW;

public final class TextInputWidget extends GuiWidget {
   public String W = "";
   private final String D;
   private final int f;
   private boolean X;
   private final W2 o = new W2(0.0);
   private final DoubleRollingState n = new DoubleRollingState();
   private final Consumer<String> w;
   private Runnable I;
   private Function<String, List<String>> d;
   private List<String> R = List.of();
   private String l;
   private int E;
   private boolean H;
   private boolean S;
   public String b = "";
   public int P = -1;

   public TextInputWidget OAsQq() {
      this.S = true;
      return this;
   }

   public String pAsString() {
      return this.S ? "*".repeat(this.W.codePointCount(0, this.W.length())) : this.W;
   }

   public TextInputWidget AAsQq(Function<String, List<String>> arg1) {
      this.d = arg1;
      this.l = null;
      return this;
   }

   public String dAsString() {
      if (!this.S && this.d != null && !this.W.isBlank()) {
         if (!this.W.equals(this.l)) {
            this.l = this.W;
            this.E = 0;
            this.H = false;
            this.R = this.d.apply(this.W).stream().filter(arg1 -> arg1.length() <= this.f).filter(arg1 -> !arg1.equalsIgnoreCase(this.W)).limit(6L).toList();
         }

         return !this.H && !this.R.isEmpty() ? this.R.get(this.E) : "";
      } else {
         return "";
      }
   }

   public boolean yAsBoolean() {
      if (!this.y) {
         return false;
      } else {
         String s = this.dAsString();
         if (s.isEmpty()) {
            return false;
         } else {
            this.W = s;
            this.X = false;
            this.vAsVoid();
            this.H = true;
            this.l = this.W;
            return true;
         }
      }
   }

   private void vAsVoid() {
      this.l = null;
      this.H = false;
      this.w.accept(this.W);
   }

   private boolean lAsBoolean(int arg1) {
      if (arg1 == 262) {
         return this.yAsBoolean();
      } else if ((arg1 == 264 || arg1 == 265 || arg1 == 256) && !this.dAsString().isEmpty()) {
         if (arg1 == 256) {
            this.H = true;
         } else {
            this.E = Math.floorMod(this.E + (arg1 == 265 ? -1 : 1), this.R.size());
         }

         return true;
      } else {
         return false;
      }
   }

   public void UAsVoid() {
      this.X = true;
   }

   public TextInputWidget MAsQq(Runnable arg1) {
      this.I = arg1;
      return this;
   }

   public TextInputWidget(String arg1, Consumer<String> arg2) {
      this(arg1, arg2, 64);
   }

   public TextInputWidget(String arg1, Consumer<String> arg2, int arg3) {
      this.f = arg3;
      this.D = arg1;
      this.w = arg2;
   }

   @Override
   public void render(class_332 arg1, int arg2, int arg3) {
      double d0 = this.o.bAsDouble(this.y ? 1.0 : 0.0, 180);
      if (this.P < 0) {
         GuiDrawing.Obf_863015af(arg1, this.k, this.x, this.V, this.F, d0);
      } else {
         GuiDrawing.QuaternionDoubleMath(arg1, this.k, this.x, this.V, this.F, this.P, d0);
      }

      GUIAnimation guianimation = GUIAnimation.kAsGUIAnimation();
      String s = this.pAsString();
      this.n.zAsVoid(s, System.nanoTime(), !this.S && this.y && guianimation != null && guianimation.HAsBoolean());
      int i = this.x + (this.F - 9) / 2;
      int j = this.b.isEmpty() ? 6 : 26;
      if (!this.b.isEmpty()) {
         GuiIcons.aAsVoid(arg1, GuiIcons.PAsIdentifier(this.b), this.k + 9, this.x + (this.F - 12) / 2, 12, Obf_fb0f88b2.xAsInt(AutoCloseableResource.W, AutoCloseableResource.u, d0 * 0.6));
      }

      arg1.method_44379(this.k + j, this.x + 2, this.k + this.V - 6, this.x + this.F - 2);

      try {
         if (this.W.isEmpty()) {
            TextDrawing.UAsVoid(arg1, TextDrawing.HAsString(this.D, this.V - j - 6), this.k + j, i, AutoCloseableResource.W);
         } else {
            int k = TextDrawing.UAsInt(s);
            int l = this.k + j - Math.max(0, k + (this.y ? TextDrawing.UAsInt("_") : 0) - (this.V - j - 6));
            if (!this.n.BAsBoolean()) {
               TextDrawing.UAsVoid(arg1, s, l, i, AutoCloseableResource.u);
            } else {
               int i1 = 0;

               while (i1 < s.length()) {
                  int j1 = s.codePointAt(i1);
                  String s1 = new String(Character.toChars(j1));
                  int k1 = l + TextDrawing.UAsInt(s.substring(0, i1));
                  if (k1 + TextDrawing.UAsInt(s1) >= this.k + j && k1 < this.k + this.V - 6) {
                     arg1.method_51448().pushMatrix();
                     arg1.method_51448().translate(0.0F, (float)this.n.WAsDouble(i1));

                     try {
                        TextDrawing.UAsVoid(arg1, s1, k1, i, this.n.gAsInt(AutoCloseableResource.u, i1));
                     } finally {
                        arg1.method_51448().popMatrix();
                     }
                  }

                  i1 += Character.charCount(j1);
               }
            }

            if (this.y) {
               String s2 = this.dAsString();
               if (!s2.isEmpty()) {
                  if (s2.regionMatches(true, 0, this.W, 0, this.W.length())) {
                     TextDrawing.UAsVoid(arg1, s2.substring(this.W.length()), l + k, i, Obf_fb0f88b2.pAsInt(AutoCloseableResource.e, 0.65));
                  } else {
                     String s3 = "Tab: " + s2;
                     int l1 = TextDrawing.jAsInt(s3, TextDrawing.Type_s.HELP);
                     if (k + l1 + 18 <= this.V) {
                        TextDrawing.NAsVoid(arg1, s3, this.k + this.V - l1 - 6, i, AutoCloseableResource.e, TextDrawing.Type_s.HELP);
                     }
                  }
               }

               GuiTextureDrawing.EmptyActionMarker(arg1, l + k, i, 1, 9, AutoCloseableResource.u);
            }
         }
      } finally {
         arg1.method_44380();
      }
   }

   @Override
   public boolean click(double arg1, double arg3, int arg5) {
      this.X = false;
      this.y = arg5 == 0 && this.contains(arg1, arg3);
      return this.y;
   }

   @Override
   public boolean character(int arg1) {
      if (this.y && !Character.isISOControl(arg1)) {
         if (this.X) {
            this.W = "";
            this.X = false;
         }

         if (this.W.length() + Character.charCount(arg1) > this.f) {
            return false;
         } else {
            this.W = this.W + new String(Character.toChars(arg1));
            this.vAsVoid();
            GuiSounds.rAsVoid(GuiSounds.Type_o.TYPING);
            return true;
         }
      } else {
         return false;
      }
   }

   @Override
   public boolean key(int arg1) {
      if (!this.y) {
         return false;
      } else if (this.lAsBoolean(arg1)) {
         return true;
      } else if ((arg1 == 257 || arg1 == 335) && this.I != null) {
         this.I.run();
         return true;
      } else {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         long i = class_310.method_22683().method_4490();
         int j = GLFW.glfwGetKey(i, 341) != 1 && GLFW.glfwGetKey(i, 345) != 1 ? 0 : 1;
         if (j != 0 && arg1 == 86) {
            this.HAsVoid(class_310.field_1774.method_1460());
         } else if (j != 0 && arg1 == 65) {
            this.X = true;
         } else if (arg1 == 259 && !this.W.isEmpty()) {
            GuiSounds.rAsVoid(GuiSounds.Type_o.TYPING);
            if (this.X) {
               this.W = "";
               this.X = false;
               this.vAsVoid();
               return true;
            }

            this.W = this.W.substring(0, this.W.offsetByCodePoints(this.W.length(), -1));
            this.vAsVoid();
         } else if (arg1 == 256) {
            this.y = false;
         }

         return true;
      }
   }

   public void HAsVoid(String arg1) {
      if (this.y && arg1 != null) {
         String s = arg1.replaceAll("[\\p{Cntrl}]", " ");
         if (this.X) {
            this.W = "";
            this.X = false;
         }

         int i = Math.min(s.length(), Math.max(0, this.f - this.W.length()));
         if (i > 0 && i < s.length() && Character.isHighSurrogate(s.charAt(i - 1)) && Character.isLowSurrogate(s.charAt(i))) {
            i--;
         }

         this.W = this.W + s.substring(0, i);
         this.vAsVoid();
         GuiSounds.rAsVoid(GuiSounds.Type_o.TYPING);
      }
   }
}
