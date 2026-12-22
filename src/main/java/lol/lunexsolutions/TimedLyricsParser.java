package lol.lunexsolutions;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class TimedLyricsParser {
   private static final Pattern d = Pattern.compile("\\[(\\d{1,3}):(\\d{2})(?:[.:](\\d{1,3}))?]");
   private static final Pattern V = Pattern.compile("(?im)^\\[offset:([+-]?\\d+)]\\s*$");
   private final List<TimedLyricsParser.Type_e> Q;

   private TimedLyricsParser(List<TimedLyricsParser.Type_e> arg1) {
      this.Q = List.copyOf(arg1);
   }

   public List<TimedLyricsParser.Type_e> wAsList() {
      return this.Q;
   }

   public static TimedLyricsParser pAsX2(String arg0) {
      if (arg0 != null && arg0.length() <= 262144) {
         double d0 = 0.0;
         Matcher matcher = FontPreset.matcher(arg0);
         if (matcher.find()) {
            d0 = Math.clamp(Double.parseDouble(matcher.group(1)) / 1000.0, -60.0, 60.0);
         }

         ArrayList arraylist = new ArrayList();

         for (String s : arg0.split("\\R")) {
            Matcher matcher1 = PetParticleEmitter.matcher(s);
            ArrayList arraylist1 = new ArrayList();
            int i = 0;

            while (matcher1.find()) {
               if (Integer.parseInt(matcher1.group(2)) < 60) {
                  double PDoubleOps = matcher1.group(3) == null ? 0.0 : Double.parseDouble("0." + matcher1.group(3));
                  arraylist1.add(Integer.parseInt(matcher1.group(1)) * 60 + Integer.parseInt(matcher1.group(2)) + PDoubleOps);
                  i = matcher1.end();
               }
            }

            String s2 = s.substring(i).replaceAll("<\\d{1,3}:\\d{2}(?:\\.\\d+)?>", "").replaceAll("[\\p{Cntrl}§]", "").strip();
            if (s2.codePointCount(0, s2.length()) > 240) {
               s2 = s2.substring(0, s2.offsetByCodePoints(0, 240));
            }

            for (Object _o : arraylist1) {
               double d2 = (Double)_o;
               if (arraylist.size() >= 4096) {
                  throw new IllegalArgumentException("Too many timed lyric cues");
               }

               arraylist.add(new TimedLyricsParser.Type_e(Math.max(0.0, d2 - d0), s2));
            }
         }

         arraylist.sort(Comparator.comparingDouble(TimedLyricsParser.Type_e::seconds));
         ArrayList arraylist2 = new ArrayList();

         for (Object _o : arraylist) {
            TimedLyricsParser.Type_e timedlyricsparser$type_e = (TimedLyricsParser.Type_e)_o;
            if (!arraylist2.isEmpty() && ((TimedLyricsParser.Type_e)arraylist2.getLast()).seconds == timedlyricsparser$type_e.seconds) {
               TimedLyricsParser.Type_e timedlyricsparser$type_e1 = (TimedLyricsParser.Type_e)arraylist2.removeLast();
               String s1 = timedlyricsparser$type_e1.text.isEmpty()
                  ? timedlyricsparser$type_e.text
                  : (
                     timedlyricsparser$type_e.text.isEmpty()
                        ? timedlyricsparser$type_e1.text
                        : timedlyricsparser$type_e1.text + " / " + timedlyricsparser$type_e.text
                  );
               if (s1.codePointCount(0, s1.length()) > 240) {
                  s1 = s1.substring(0, s1.offsetByCodePoints(0, 240));
               }

               arraylist2.add(new TimedLyricsParser.Type_e(timedlyricsparser$type_e.seconds, s1));
            } else {
               arraylist2.add(timedlyricsparser$type_e);
            }
         }

         return new TimedLyricsParser(arraylist2);
      } else {
         throw new IllegalArgumentException("Invalid timed lyrics size");
      }
   }

   public int hAsInt(double arg1) {
      int i = 0;
      int j = this.Q.size() - 1;
      int k = -1;

      while (i <= j) {
         int l = i + j >>> 1;
         if (this.Q.get(l).seconds <= arg1) {
            k = l;
            i = l + 1;
         } else {
            j = l - 1;
         }
      }

      return k;
   }

   public String yAsString(int arg1, double arg2) {
      if (arg1 >= 0 && arg1 < this.Q.size()) {
         return arg2 - this.Q.get(arg1).seconds > 18.0 ? "" : this.Q.get(arg1).text;
      } else {
         return "";
      }
   }

   public record Type_e(double seconds, String text) {
   }
}
