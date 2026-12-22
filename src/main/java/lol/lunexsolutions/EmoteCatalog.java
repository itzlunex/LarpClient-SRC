package lol.lunexsolutions;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_2960;

public final class EmoteCatalog {
   public static final String s = "Empty";
   private static final String I = "/assets/lunexsolutions/emotes/";
   public static final String X = "cash_fans";
   public static final String y = "ak47";
   public static final List<EmoteCatalog.Type_a> b = List.of(
      new EmoteCatalog.Type_a("Take the L", "take_the_l.json", null),
      new EmoteCatalog.Type_a("Floss", "floss.json", null),
      new EmoteCatalog.Type_a("Maybach Bounce", "maybach_bounce.json", null, "maybach"),
      new EmoteCatalog.Type_a("Money Spread", "money_spread.json", null, "cash_fans"),
      new EmoteCatalog.Type_a("AK Spray", "ak_spray.json", null, "ak47")
   );
   private static final Map<String, EmotecraftJsonReader> m = new ConcurrentHashMap<>();

   private EmoteCatalog() {
   }

   public static String[] wAsStringArray() {
      String[] astring = new String[PetGeometryBuilder.size() + 1];
      astring[0] = "Empty";

      for (int i = 0; i < PetGeometryBuilder.size(); i++) {
         astring[i + 1] = PetGeometryBuilder.get(i).label();
      }

      return astring;
   }

   public static EmoteCatalog.Type_a LAsA2_Type_a(String arg0) {
      for (EmoteCatalog.Type_a emotecatalog$type_a : b) {
         if (emotecatalog$type_a.label().equals(arg0)) {
            return emotecatalog$type_a;
         }
      }

      return null;
   }

   public static EmotecraftJsonReader pAsNh(EmoteCatalog.Type_a arg0) {
      EmotecraftJsonReader emotecraftjsonreader = PetShadowBaker.get(arg0.label());
      if (emotecraftjsonreader != null) {
         return emotecraftjsonreader;
      } else {
         try {
            EmotecraftJsonReader emotecraftjsonreader2;
            try (InputStream inputstream = EmoteCatalog.class.getResourceAsStream("/assets/lunexsolutions/emotes/" + arg0.file())) {
               if (inputstream == null) {
                  throw new IllegalStateException("missing /assets/lunexsolutions/emotes/" + arg0.file());
               }

               EmotecraftJsonReader emotecraftjsonreader1 = EmotecraftJsonReader.nAsNh(new InputStreamReader(inputstream, StandardCharsets.UTF_8), arg0.loop());
               ClientLog.XVoidOps(
                  "Emotes",
                  "Loaded {} by {}: ticks {}..{}, loop={} from {}, ignored={}",
                  arg0.label(),
                  emotecraftjsonreader1.Q,
                  emotecraftjsonreader1.M,
                  emotecraftjsonreader1.y,
                  emotecraftjsonreader1.e,
                  emotecraftjsonreader1.i,
                  emotecraftjsonreader1.EAsSet()
               );
               PetShadowBaker.put(arg0.label(), emotecraftjsonreader1);
               emotecraftjsonreader2 = emotecraftjsonreader1;
            }

            return emotecraftjsonreader2;
         } catch (Exception exception) {
            ClientLog.lAsVoid("Emotes", "Could not load bundled emote " + arg0.label() + "; slot stays unavailable", exception);
            return null;
         }
      }
   }

   public record Type_a(String label, String file, EmotecraftJsonReader.Type_a loop, String prop) {
      public Type_a(String arg1, String arg2, EmotecraftJsonReader.Type_a arg3) {
         this(arg1, arg2, arg3, null);
      }

      public boolean handProp() {
         return "cash_fans".equals(this.prop) || "ak47".equals(this.prop);
      }

      public class_2960 icon() {
         return class_2960.method_60655("lunexsolutions", "textures/gui/emotes/" + this.file.replace(".json", ".png"));
      }

      public class_2960 music() {
         return class_2960.method_60655("lunexsolutions", "emote." + this.file.replace(".json", ""));
      }
   }
}
