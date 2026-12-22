package lol.lunexsolutions.updater;

import java.util.Locale;
import java.util.Set;

public record Host(String platform, int javaVersion, String loaderVersion) {
   public Host(String platform, int javaVersion, String loaderVersion) {
      if (platform != null
         && Set.of("linux-x64", "windows-x64", "other").contains(platform)
         && javaVersion >= 21
         && javaVersion <= 99
         && loaderVersion != null
         && loaderVersion.length() <= 128
         && loaderVersion.matches("[0-9]+(?:\\.[0-9]+){1,3}(?:[-+][A-Za-z0-9.-]+)?")) {
         this.platform = platform;
         this.javaVersion = javaVersion;
         this.loaderVersion = loaderVersion;
      } else {
         throw new IllegalArgumentException("Invalid update host");
      }
   }

   public static Host current(String arg0) {
      String s = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
      String s1 = System.getProperty("os.arch", "").toLowerCase(Locale.ROOT);
      boolean flag = s1.equals("amd64") || s1.equals("x86_64");
      String s2 = flag && s.startsWith("windows") ? "windows-x64" : (flag && s.equals("linux") ? "linux-x64" : "other");
      return new Host(s2, Runtime.version().feature(), arg0);
   }
}
