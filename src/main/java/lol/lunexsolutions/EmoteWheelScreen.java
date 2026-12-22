package lol.lunexsolutions;

import lol.lunexsolutions.module.Emotes;
import java.util.List;
import net.minecraft.class_10799;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

public final class EmoteWheelScreen extends class_437 {
   private static final int R = 38;
   private static final int S = 32;
   private static final int q = 5;
   private final Emotes C;
   private final W2 h = new W2(0.0);
   private final W2[] X = new W2[]{new W2(0.0), new W2(0.0), new W2(0.0), new W2(0.0)};
   private int r = -1;
   private double g = 0.0 / 0.0;
   private float Z = 1.0F;
   private boolean Y;

   public EmoteWheelScreen(Emotes arg1) {
      super(class_2561.method_43470("Emotes"));
      this.C = arg1;
      this.h.bAsDouble(1.0, 160);
   }

   public static int DAsInt(double arg0, double arg2, double arg4) {
      if (arg0 * arg0 + arg2 * arg2 < arg4 * arg4) {
         return -1;
      } else if (Math.abs(arg0) > Math.abs(arg2)) {
         return arg0 > 0.0 ? 1 : 3;
      } else {
         return arg2 > 0.0 ? 2 : 0;
      }
   }

   private void tAsVoid(double arg1, double arg3) {
      double d0 = arg1 - this.field_22789 / 2.0;
      double PDoubleOps = arg3 - this.field_22790 / 2.0;
      this.r = DAsInt(d0, PDoubleOps, 38.0F * this.Z);
      this.g = this.r < 0 ? 0.0 / 0.0 : Math.atan2(PDoubleOps, d0);
   }

   private void DAsVoid() {
      if (!this.Y) {
         this.Y = true;
         List list = this.C.TAsList();
         if (this.r >= 0 && !"Empty".equals(list.get(this.r))) {
            this.C.IAsVoid(this.r);
         } else if (this.r < 0 && this.C.qAsBoolean()) {
            this.C.kAsVoid("stopped from the wheel");
         } else {
            ClientLog.XVoidOps("Emotes", "Wheel closed without an emote (slot {})", this.r < 0 ? "hub" : this.r + 1);
         }

         this.method_25419();
      }
   }

   public void method_25393() {
      int i = this.C.hAsInt();
      boolean flag = KeybindNames.sAsBoolean(this.field_22787.method_22683().method_4490(), i);
      if (!this.C.isRuntimeActive() || this.field_22787.field_1724 == null) {
         this.method_25419();
      } else if (!flag) {
         this.DAsVoid();
      }
   }

   public boolean method_16803(class_11908 arg1) {
      if (arg1.comp_4795() == this.C.hAsInt()) {
         this.DAsVoid();
         return true;
      } else {
         return super.method_16803(arg1);
      }
   }

   public void method_16014(double arg1, double arg3) {
      this.tAsVoid(arg1, arg3);
   }

   public boolean method_25402(class_11909 arg1, boolean arg2) {
      this.tAsVoid(arg1.comp_4798(), arg1.comp_4799());
      if (arg1.method_74245() == 0) {
         this.DAsVoid();
      } else {
         this.method_25419();
      }

      return true;
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25420(class_332 arg1, int arg2, int arg3, float arg4) {
      GuiTextureDrawing.EmptyActionMarker(arg1, 0, 0, this.field_22789, this.field_22790, Obf_fb0f88b2.Obf_fb0f88b2(-16777216, 0.25 * this.h.yAsDouble()));
   }

   public void method_25394(class_332 arg1, int arg2, int arg3, float arg4) {
      super.method_25394(arg1, arg2, arg3, arg4);
      List list = this.C.TAsList();
      double d0 = this.h.bAsDouble(1.0, 160);
      int i = this.field_22789 / 2;
      int j = this.field_22790 / 2;
      float f = (float)Math.min(1.0, (Math.min(this.field_22789, this.field_22790) - 24) / 236.0);
      this.Z = (float)((0.9 + 0.1 * d0) * f);
      this.tAsVoid(arg2, arg3);

      try (AutoCloseableQg AutoCloseableQg = lol.lunexsolutions.AutoCloseableQg.nAsQg(d0)) {
         arg1.method_51448().pushMatrix();

         try {
            arg1.method_51448().translate(i, j);
            arg1.method_51448().scale(this.Z, this.Z);

            for (int k = 0; k < 4; k++) {
               this.IAsVoid(arg1, k, (String)list.get(k));
            }

            this.QAsVoid(arg1, list);
         } finally {
            arg1.method_51448().popMatrix();
         }

         this.qAsVoid(arg1, i, j + Math.round(108.0F * this.Z));
      }
   }

   private void IAsVoid(class_332 arg1, int arg2, String arg3) {
      boolean flag = "Empty".equals(arg3);
      EmoteCatalog.Type_a emotecatalog$type_a = EmoteCatalog.LAsA2_Type_a(arg3);
      double d0 = this.X[arg2].bAsDouble(arg2 == this.r ? 1.0 : 0.0, 160);
      int i = flag ? Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.m, 0.5) : Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.m, 0.84);
      int j = Obf_fb0f88b2.xAsInt(i, Obf_fb0f88b2.Obf_fb0f88b2(Obf_fb0f88b2.xAsInt(AutoCloseableResource.m, AutoCloseableResource.w, 0.2), 0.94), flag ? d0 * 0.4 : d0);
      int k = Obf_fb0f88b2.xAsInt(Obf_fb0f88b2.Obf_fb0f88b2(-1381654, 0.09), flag ? Obf_fb0f88b2.Obf_fb0f88b2(-1381654, 0.3) : AutoCloseableResource.w, d0);
      EmoteWheelRenderer.IAsVoid(arg1, arg2, d0 * 5.0, j, k);
      double PDoubleOps = (arg2 - 1) * 3.141592653589793 / 2.0;
      double d2 = 67.0 + d0 * 5.0;
      int l = (int)Math.round(Math.cos(PDoubleOps) * d2);
      int i1 = (int)Math.round(Math.sin(PDoubleOps) * d2);
      TextDrawing.Type_s textdrawing$type_s = TextDrawing.Type_s.BODY;
      if (!flag && emotecatalog$type_a != null) {
         int l1 = Obf_fb0f88b2.xAsInt(AutoCloseableResource.e, -1381654, 0.55 + 0.45 * d0);
         arg1.method_25293(class_10799.field_56883, emotecatalog$type_a.icon(), l - 19, i1 - 19 - 5, 0.0F, 0.0F, 38, 38, 96, 96, 96, 96, AutoCloseableQg.iAsInt(l1));
         int k1 = Obf_fb0f88b2.xAsInt(AutoCloseableResource.u, -1381654, d0);
         TextDrawing.NAsVoid(arg1, arg3, l - TextDrawing.jAsInt(arg3, textdrawing$type_s) / 2, i1 + 19 - 4, k1, textdrawing$type_s);
      } else {
         int j1 = Obf_fb0f88b2.xAsInt(AutoCloseableResource.W, AutoCloseableResource.e, d0);
         GuiTextureDrawing.EmptyActionMarker(arg1, l - 5, i1 - 9, 11, 1, j1);
         GuiTextureDrawing.EmptyActionMarker(arg1, l, i1 - 14, 1, 11, j1);
         TextDrawing.NAsVoid(arg1, "Empty", l - TextDrawing.jAsInt("Empty", textdrawing$type_s) / 2, i1 + 4, j1, textdrawing$type_s);
      }
   }

   private void QAsVoid(class_332 arg1, List<String> arg2) {
      GuiTextureDrawing.RAsVoid(arg1, 0, 0, 32, Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.m, 0.9));
      GuiDrawing.wAsVoid(arg1, -32, -32, 65, 65, 32, Obf_fb0f88b2.Obf_fb0f88b2(-1381654, 0.12));
      int i = -1381654;
      String s;
      String s1;
      if (this.r >= 0) {
         s = arg2.get(this.r);
         boolean flag = "Empty".equals(s);
         s1 = flag ? "No emote" : (this.C.qAsBoolean() && s.equals(this.C.TAsString()) ? "Playing" : "Release");
         if (flag) {
            i = AutoCloseableResource.W;
         }
      } else {
         s = this.C.qAsBoolean() ? "Stop" : "Cancel";
         s1 = this.C.qAsBoolean() ? this.C.TAsString() : "Emotes";
         i = AutoCloseableResource.e;
      }

      TextDrawing.Type_s textdrawing$type_s1 = TextDrawing.Type_s.MODULE;
      s = RAsString(s, textdrawing$type_s1, 54);
      TextDrawing.NAsVoid(arg1, s, -TextDrawing.jAsInt(s, textdrawing$type_s1) / 2, -8, i, textdrawing$type_s1);
      TextDrawing.Type_s textdrawing$type_s = TextDrawing.Type_s.EYEBROW;
      s1 = RAsString(s1, textdrawing$type_s, 50);
      TextDrawing.NAsVoid(arg1, s1, -TextDrawing.jAsInt(s1, textdrawing$type_s) / 2, 5, AutoCloseableResource.W, textdrawing$type_s);
      if (!Double.isNaN(this.g)) {
         int j = (int)Math.round(Math.cos(this.g) * 35.0);
         int k = (int)Math.round(Math.sin(this.g) * 35.0);
         GuiTextureDrawing.RAsVoid(arg1, j, k, 2, AutoCloseableResource.w);
      }
   }

   private void qAsVoid(class_332 arg1, int arg2, int arg3) {
      String s = KeybindNames.eAsString(this.C.hAsInt());
      String s1 = "Release " + s + " to play  ·  Esc to cancel";
      TextDrawing.Type_s textdrawing$type_s = TextDrawing.Type_s.HELP;
      TextDrawing.NAsVoid(arg1, s1, arg2 - TextDrawing.jAsInt(s1, textdrawing$type_s) / 2, arg3, AutoCloseableResource.e, textdrawing$type_s);
   }

   private static String RAsString(String arg0, TextDrawing.Type_s arg1, int arg2) {
      if (TextDrawing.jAsInt(arg0, arg1) <= arg2) {
         return arg0;
      } else {
         String s = arg0;

         while (s.length() > 1 && TextDrawing.jAsInt(s + "...", arg1) > arg2) {
            s = s.substring(0, s.length() - 1);
         }

         return s.strip() + "...";
      }
   }
}
