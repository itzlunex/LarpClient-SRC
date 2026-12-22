package lol.lunexsolutions;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class BuildMetadata {
   private static final Properties A = new Properties();
   public static final String I;
   public static final String e;
   public static final String O;
   public static final String z;
   public static final String D;
   public static final String U;
   public static final String Z;
   public static final String g;

   private BuildMetadata() {
   }

   static {
      try (InputStream inputstream = BuildMetadata.class.getResourceAsStream("/lunex-version.properties")) {
         if (inputstream == null) {
            throw new IllegalStateException("Missing build metadata");
         }

         ModuleArmorHud.load(inputstream);
      } catch (IOException ioexception) {
         throw new ExceptionInInitializerError(ioexception);
      }

      I = ModuleArmorHud.getProperty("version");
      e = ModuleArmorHud.getProperty("minecraftVersion");
      O = ModuleArmorHud.getProperty("product");
      z = ModuleArmorHud.getProperty("edition");
      D = ModuleArmorHud.getProperty("loader");
      U = ModuleArmorHud.getProperty("channel");
      Z = ModuleArmorHud.getProperty("flavor");
      g = ModuleArmorHud.getProperty("buildId");
   }
}
