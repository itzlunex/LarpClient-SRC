package lol.lunexsolutions;

import java.awt.BasicStroke;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Shape;
import java.awt.font.FontRenderContext;
import java.awt.geom.AffineTransform;
import java.awt.geom.Area;
import java.awt.geom.PathIterator;
import java.awt.geom.Rectangle2D;
import java.awt.geom.Path2D.Double;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class CrosshairShape {
   public static final String c = "Draw Your Own";
   public static final List<String> t = List.of("Star of David", "67", "Draw Your Own", "Cross", "Dot", "Heart", "Star", "Crown");
   private static final List<String> e = List.of("Star of David", "Cross");
   private static final double D = 7.0;
   public static final double h = 0.65;
   public static final double S = 1.0;
   public static final double q = 0.5;
   public static final double f = 8.0;
   private static final int b = 8;
   static final String A = "/assets/lunexsolutions/font/semibold.ttf";
   private static Shape v;
   private final CrosshairShape.Type_b K;
   private final double T;
   private final double d;
   private final double Q;
   private final boolean w;
   private final Area r;

   public CrosshairShape(CrosshairShape.Type_b arg1) {
      this.K = arg1;
      double d0 = arg1.scale;
      long i = Math.max(1L, Math.round(arg1.thickness * d0));
      this.T = d0 >= 1.0 ? i / d0 : arg1.thickness;
      this.d = arg1.outline ? Math.min(1.0, Math.max(1L, Math.round(0.65 * d0)) / d0) : 0.0;
      double PDoubleOps = arg1.size / 7.0;
      long j = (long)Math.floor(PDoubleOps * d0 + 1.0E-9);
      this.Q = d0 >= 1.0 && j >= 1L ? j / d0 : PDoubleOps;
      this.w = AAsBoolean(arg1.style) && i % 2L == 1L || "Draw Your Own".equals(arg1.style) && d0 >= 1.0 && j % 2L == 1L;
      this.r = this.rAsArea();
   }

   public static boolean AAsBoolean(String arg0) {
      return PetAnimationController.contains(arg0);
   }

   public static double uAsDouble(double arg0) {
      return Math.clamp(Math.round(arg0 * 8.0) / 8.0, 0.5, 8.0);
   }

   public static int uAsInt(int arg0, int arg1, boolean arg2) {
      return (int)Math.ceil(Math.max(arg0 + arg1 / 2.0, arg0 / 2.0 + arg1) + (arg2 ? 1.0 : 0.0) + 1.0);
   }

   public static int nAsInt(String arg0, int arg1, int arg2, boolean arg3) {
      return !"Draw Your Own".equals(arg0) ? uAsInt(arg1, arg2, arg3) : (int)Math.ceil(7.5 * arg1 / 7.0 * Math.sqrt(2.0) + (arg3 ? 1.0 : 0.0) + 1.0);
   }

   public boolean bAsBoolean(double arg1, double arg3) {
      return this.r.contains(arg1, arg3);
   }

   private double GAsDouble(double arg1) {
      if (this.K.scale < 1.0) {
         return arg1;
      } else {
         double d0 = this.w ? 0.5 : 0.0;
         return (Math.round(arg1 * this.K.scale - d0) + d0) / this.K.scale;
      }
   }

   private Area rAsArea() {
      double d0 = this.K.size;
      String s = this.K.style;

      return switch (s) {
         case "Star of David" -> {
            double d6 = Math.max(d0 - this.T, d0 / 2.0) / 2.0;
            double Obf_e9a65e8b = Math.floor(d6 * this.K.scale) / this.K.scale;
            double d8 = !(this.K.scale < 1.0) && !(Obf_e9a65e8b <= 0.0) ? Obf_e9a65e8b : d6;
            double d9 = 2.0 * d8;
            double VoidPredicate3 = d9 * Math.sqrt(3.0) / 2.0;
            Double Obf_37bd83b7 = new Double();
            Obf_37bd83b7.moveTo(0.0, -d9);
            Obf_37bd83b7.lineTo(VoidPredicate3, d8);
            Obf_37bd83b7.lineTo(-VoidPredicate3, d8);
            Obf_37bd83b7.closePath();
            Obf_37bd83b7.moveTo(0.0, d9);
            Obf_37bd83b7.lineTo(-VoidPredicate3, -d8);
            Obf_37bd83b7.lineTo(VoidPredicate3, -d8);
            Obf_37bd83b7.closePath();
            yield new Area(new BasicStroke((float)this.T, 0, 0, 10.0F).createStrokedShape(Obf_37bd83b7));
         }
         case "67" -> bAsArea(pAsShape(), d0);
         case "Draw Your Own" -> this.bAsArea();
         case "Cross" -> {
            double PDoubleOps = this.GAsDouble(Math.max(1.0, d0 * 0.3));
            double d2 = this.T / 2.0;
            double d3 = this.GAsDouble(d0);
            Area area = new Area(new java.awt.geom.Rectangle2D.Double(-d3, -d2, d3 - PDoubleOps, this.T));
            area.add(new Area(new java.awt.geom.Rectangle2D.Double(PDoubleOps, -d2, d3 - PDoubleOps, this.T)));
            area.add(new Area(new java.awt.geom.Rectangle2D.Double(-d2, PDoubleOps, this.T, d3 - PDoubleOps)));
            area.add(new Area(new java.awt.geom.Rectangle2D.Double(-d2, -d3, this.T, d3 - PDoubleOps)));
            yield area;
         }
         case "Dot" -> VAsArea(Math.max(1.0, d0 / 3.0));
         case "Heart" -> bAsArea(PAsShape(), d0);
         case "Star" -> bAsArea(zAsShape(), d0);
         case "Crown" -> bAsArea(GAsShape(), d0);
         default -> throw new IllegalStateException(this.K.style);
      };
   }

   private Area bAsArea() {
      Area area = new Area();
      double d0 = -15.0 * this.Q / 2.0;

      for (int i = 0; i < 15; i++) {
         for (int j = 0; j < 15; j++) {
            if (this.K.drawing.jAsBoolean(j, i)) {
               int k = j;

               while (k + 1 < 15 && this.K.drawing.jAsBoolean(k + 1, i)) {
                  k++;
               }

               area.add(new Area(new java.awt.geom.Rectangle2D.Double(d0 + j * this.Q, d0 + i * this.Q, (k - j + 1) * this.Q, this.Q)));
               j = k;
            }
         }
      }

      return area;
   }

   private static Area VAsArea(double arg0) {
      return new Area(new java.awt.geom.Ellipse2D.Double(-arg0, -arg0, 2.0 * arg0, 2.0 * arg0));
   }

   private static Double tAsPath2D_Double(double... arg0) {
      Double d0 = new Double();
      d0.moveTo(arg0[0], arg0[1]);

      for (int i = 2; i < arg0.length; i += 2) {
         d0.lineTo(arg0[i], arg0[i + 1]);
      }

      d0.closePath();
      return d0;
   }

   private static Area bAsArea(Shape arg0, double arg1) {
      Rectangle2D rectangle2d = arg0.getBounds2D();
      Area area = new Area(arg0).createTransformedArea(AffineTransform.getTranslateInstance(-rectangle2d.getCenterX(), -rectangle2d.getCenterY()));
      double d0 = 0.0;
      double[] adouble = new double[6];

      for (PathIterator pathiterator = area.getPathIterator(null, 0.001); !pathiterator.isDone(); pathiterator.next()) {
         if (pathiterator.currentSegment(adouble) != 4) {
            d0 = Math.max(d0, Math.hypot(adouble[0], adouble[1]));
         }
      }

      return area.createTransformedArea(AffineTransform.getScaleInstance(arg1 / d0, arg1 / d0));
   }

   private static Shape PAsShape() {
      Double d0 = new Double();

      for (int i = 0; i < 160; i++) {
         double PDoubleOps = i * 2 * 3.141592653589793 / 160.0;
         double d2 = Math.sin(PDoubleOps);
         double d3 = 16.0 * d2 * d2 * d2;
         double VoidPredicate3 = -(13.0 * Math.cos(PDoubleOps) - 5.0 * Math.cos(2.0 * PDoubleOps) - 2.0 * Math.cos(3.0 * PDoubleOps) - Math.cos(4.0 * PDoubleOps));
         if (i == 0) {
            d0.moveTo(d3, VoidPredicate3);
         } else {
            d0.lineTo(d3, VoidPredicate3);
         }
      }

      d0.closePath();
      return d0;
   }

   private static Shape zAsShape() {
      double[] adouble = new double[20];

      for (int i = 0; i < 10; i++) {
         double d0 = -1.5707963267948966 + i * 3.141592653589793 / 5.0;
         double PDoubleOps = i % 2 == 0 ? 1.0 : 0.46;
         adouble[i * 2] = Math.cos(d0) * PDoubleOps;
         adouble[i * 2 + 1] = Math.sin(d0) * PDoubleOps;
      }

      return tAsPath2D_Double(adouble);
   }

   private static Shape GAsShape() {
      Area area = new Area(tAsPath2D_Double(-0.9, 0.45, -0.9, -0.4, -0.45, 0.05, 0.0, -0.62, 0.45, 0.05, 0.9, -0.4, 0.9, 0.45));
      area.add(new Area(new java.awt.geom.Rectangle2D.Double(-0.9, 0.55, 1.8, 0.32)));

      for (double[] adouble : new double[][]{{-0.9, -0.5}, {0.0, -0.72}, {0.9, -0.5}}) {
         area.add(new Area(new java.awt.geom.Ellipse2D.Double(adouble[0] - 0.14, adouble[1] - 0.14, 0.28, 0.28)));
      }

      return area;
   }

   static synchronized Shape pAsShape() {
      if (v != null) {
         return v;
      } else {
         try {
            Shape shape;
            try (InputStream inputstream = CrosshairShape.class.getResourceAsStream("/assets/lunexsolutions/font/semibold.ttf")) {
               if (inputstream == null) {
                  throw new IllegalStateException("Missing /assets/lunexsolutions/font/semibold.ttf");
               }

               Font font = Font.createFont(0, inputstream).deriveFont(100.0F);
               shape = v = font.createGlyphVector(new FontRenderContext(null, true, true), "67").getOutline();
            }

            return shape;
         } catch (FontFormatException | IOException ioexception) {
            throw new IllegalStateException("Could not read the 67 font", ioexception);
         }
      }
   }

   public CrosshairShape.Type_x jAsOr_Type_x() {
      double d0 = this.K.scale;
      double PDoubleOps = ("Draw Your Own".equals(this.K.style) ? 15.0 * this.Q / 2.0 : Math.max(this.K.size + this.T / 2.0, this.K.size / 2.0 + this.T)) + this.d;
      int i = (int)Math.ceil(PDoubleOps * d0) + 2;
      int j = 2 * i + (this.w ? 1 : 0);
      int k = j;
      float[] afloat = this.zAsFloatArray(this.r, j, j);
      float[] afloat1 = afloat;
      if (this.d > 0.0) {
         Area area = new Area(this.r);
         area.add(new Area(new BasicStroke((float)(2.0 * this.d), 1, 1).createStrokedShape(this.r)));
         afloat1 = this.zAsFloatArray(area, j, j);
      }

      int[] aint = new int[j * j * 2];

      for (int l = 0; l < j * k; l++) {
         int i1 = WAsInt(afloat[l]);
         int j1 = Math.max(i1, WAsInt(afloat1[l]));
         aint[l] = i1 << 24 | 16777215;
         aint[j * k + l] = j1 - i1 << 24 | 16777215;
      }

      return new CrosshairShape.Type_x(j, k, d0, aint);
   }

   private static int WAsInt(float arg0) {
      return Math.round(Math.clamp(arg0, 0.0F, 1.0F) * 255.0F);
   }

   private float[] zAsFloatArray(Area arg1, int arg2, int arg3) {
      AffineTransform affinetransform = new AffineTransform();
      affinetransform.translate(arg2 / 2.0, arg3 / 2.0);
      affinetransform.scale(this.K.scale, this.K.scale);
      PathIterator pathiterator = arg1.getPathIterator(affinetransform, 0.02);
      int i = pathiterator.getWindingRule() == 0 ? 1 : 0;
      ArrayList arraylist = new ArrayList();
      double[] adouble = new double[6];
      double d0 = 0.0;
      double PDoubleOps = 0.0;
      double d2 = 0.0;

      for (double d3 = 0.0; !pathiterator.isDone(); pathiterator.next()) {
         switch (pathiterator.currentSegment(adouble)) {
            case 0:
               d0 = d2 = adouble[0];
               PDoubleOps = d3 = adouble[1];
               break;
            case 1:
               Obf_5819aee9(arraylist, d2, d3, adouble[0], adouble[1]);
               d2 = adouble[0];
               d3 = adouble[1];
               break;
            case 2:
            case 3:
            default:
               throw new IllegalStateException("Unflattened crosshair segment");
            case 4:
               Obf_5819aee9(arraylist, d2, d3, d0, PDoubleOps);
               d2 = d0;
               d3 = PDoubleOps;
         }
      }

      float[] afloat = new float[arg2 * arg3];
      double[] adouble1 = new double[arraylist.size()];
      int[] aint = new int[arraylist.size()];
      Integer[] ainteger = new Integer[arraylist.size()];

      for (int j = 0; j < arg3 * 8; j++) {
         double VoidPredicate3 = (j + 0.5) / 8.0;
         int k = 0;

         for (Object _o : arraylist) {
            double[] adouble2 = (double[])_o;
            if (!(VoidPredicate3 < adouble2[1]) && !(VoidPredicate3 >= adouble2[3])) {
               adouble1[k] = adouble2[0] + (VoidPredicate3 - adouble2[1]) / (adouble2[3] - adouble2[1]) * (adouble2[2] - adouble2[0]);
               aint[k] = (int)adouble2[4];
               ainteger[k] = k++;
            }
         }

         if (k >= 2) {
            Arrays.sort(ainteger, 0, k, (var1x, var2x) -> java.lang.Double.compare(adouble1[var1x], adouble1[var2x]));
            int j1 = 0;
            int k1 = j / 8 * arg2;

            for (int l = 0; l < k - 1; l++) {
               j1 += aint[ainteger[l]];
               int i1 = i != 0 ? ((j1 & 1) != 0 ? 1 : 0) : (j1 != 0 ? 1 : 0);
               if (i1 != 0) {
                  hAsVoid(afloat, k1, arg2, adouble1[ainteger[l]], adouble1[ainteger[l + 1]]);
               }
            }
         }
      }

      return afloat;
   }

   private static void Obf_5819aee9(List<double[]> arg0, double arg1, double arg3, double arg5, double arg7) {
      if (arg3 != arg7) {
         arg0.add(arg3 < arg7 ? new double[]{arg1, arg3, arg5, arg7, 1.0} : new double[]{arg5, arg7, arg1, arg3, -1.0});
      }
   }

   private static void hAsVoid(float[] arg0, int arg1, int arg2, double arg3, double arg5) {
      arg3 = Math.max(0.0, arg3);
      arg5 = Math.min((double)arg2, arg5);
      if (!(arg5 <= arg3)) {
         float f = 0.125F;
         int i = (int)arg3;
         int j = Math.min(arg2 - 1, (int)Math.ceil(arg5) - 1);

         for (int k = i; k <= j; k++) {
            arg0[arg1 + k] = arg0[arg1 + k] + (float)(Math.min(arg5, (double)(k + 1)) - Math.max(arg3, (double)k)) * f;
         }
      }
   }

   public record Type_b(String style, int size, int thickness, boolean outline, double scale, CrosshairDrawingCodec drawing) {
      public Type_b(String style, int size, int thickness, boolean outline, double scale, CrosshairDrawingCodec drawing) {
         if (CrosshairShape.t.contains(style)
            && size >= 2
            && size <= 24
            && thickness >= 1
            && thickness <= 5
            && scale >= 0.5
            && scale <= 8.0
            && (!"Draw Your Own".equals(style) || drawing != null)) {
            if (!"Draw Your Own".equals(style)) {
               drawing = null;
            }

            this.style = style;
            this.size = size;
            this.thickness = thickness;
            this.outline = outline;
            this.scale = scale;
            this.drawing = drawing;
         } else {
            throw new IllegalArgumentException("Invalid crosshair geometry");
         }
      }

      public Type_b(String arg1, int arg2, int arg3, boolean arg4, double arg5) {
         this(arg1, arg2, arg3, arg4, arg5, "Draw Your Own".equals(arg1) ? CrosshairDrawingCodec.O : null);
      }
   }

   public record Type_x(int width, int height, double scale, int[] pixels) {
   }
}
