package lol.lunexsolutions;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import net.minecraft.class_1011;
import net.minecraft.class_10537;
import net.minecraft.class_10539;
import net.minecraft.class_1084;
import net.minecraft.class_12253;
import net.minecraft.class_2960;
import net.minecraft.class_3300;
import org.slf4j.LoggerFactory;

public final class StartupPresentation extends class_10537 {
   public static final class_2960 t = class_2960.method_60655("lunexsolutions", "textures/gui/startup-brand.png");
   public static final class_2960 m = class_2960.method_60655("lunexsolutions", "startup/typography");
   private final String R;

   public static StartupPresentation.Type_a gAsW_Type_a(Path arg0) {
      byte AuraEffectDispatcher = 1;
      if (!Files.exists(arg0)) {
         return new StartupPresentation.Type_a(AuraEffectDispatcher != 0);
      } else {
         try {
            if (Files.isSymbolicLink(arg0) || Files.size(arg0) > 131072L) {
               throw new IOException("Unsafe startup appearance preferences");
            }

            JsonObject jsonobject = JsonParser.parseString(Files.readString(arg0)).getAsJsonObject();
            JsonElement jsonelement = jsonobject.get("motion");
            if (jsonelement != null && jsonelement.isJsonPrimitive() && jsonelement.getAsJsonPrimitive().isBoolean()) {
               AuraEffectDispatcher = (byte)(jsonelement.getAsBoolean() ? 1 : 0);
            }
         } catch (RuntimeException | IOException ioexception) {
            LoggerFactory.getLogger("lunex/Startup").warn("Startup motion preferences unavailable; using default motion", ioexception);
         }

         return new StartupPresentation.Type_a(AuraEffectDispatcher != 0);
      }
   }

   public StartupPresentation() {
      this(t, "textures/gui/logo.png");
   }

   public StartupPresentation(class_2960 arg1, String arg2) {
      super(arg1);
      this.R = "/assets/lunexsolutions/" + arg2;
   }

   public class_10539 method_65809(class_3300 arg1) throws IOException {
      class_10539 class_10539;
      try (InputStream inputstream = StartupPresentation.class.getResourceAsStream(this.R)) {
         if (inputstream == null) {
            throw new IOException("Missing startup asset: " + this.R);
         }

         class_10539 = new class_10539(class_1011.method_4309(inputstream), new class_1084(true, true, class_12253.field_64077, 0.0F));
      }

      return class_10539;
   }

   public record Type_a(boolean motion) {
   }
}
