package lol.lunexsolutions.updater.helper;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public final class UpdaterHelper {
   static final Duration EXIT_WAIT = Duration.ofMinutes(5L);

   private UpdaterHelper() {
   }

   private static long positive(String value) throws UpdaterHelper.UsageFailure {
      if (!value.matches("[1-9][0-9]{0,17}")) {
         throw new UpdaterHelper.UsageFailure("Invalid process identity");
      } else {
         return Long.parseLong(value);
      }
   }

   public static void main(String[] arguments) {
      int i = run(arguments);
      if (i != 0) {
         System.exit(i);
      }
   }

   static int run(String[] arguments) {
      return run(arguments, null);
   }

   static int run(String[] arguments, Installer fixtureInstaller) {
      try {
         if (arguments.length < 1) {
            throw new UpdaterHelper.UsageFailure("Expected setup, apply, apply-after-exit or restore");
         } else {
            String s = arguments[0];
            if (!Set.of("setup", "apply", "apply-after-exit", "restore").contains(s)) {
               throw new UpdaterHelper.UsageFailure("Expected setup, apply, apply-after-exit or restore");
            } else {
               Map<String, String> map = new LinkedHashMap<>();

               for (int i = 1; i < arguments.length; i += 2) {
                  if (i + 1 >= arguments.length
                     || !arguments[i].startsWith("--")
                     || arguments[i + 1].isBlank()
                     || map.putIfAbsent(arguments[i], arguments[i + 1]) != null) {
                     throw new UpdaterHelper.UsageFailure("Invalid or repeated option");
                  }
               }
               Set<String> set = switch (s) {
                  case "setup" -> Set.of("--game-dir", "--jar", "--loader-version");
                  case "apply-after-exit" -> Set.of("--game-dir", "--jar", "--loader-version", "--pid", "--started-AtEStateHelper");
                  default -> Set.of("--game-dir");
               };
               if (!map.keySet().equals(set)) {
                  throw new UpdaterHelper.UsageFailure(
                     "setup requires --game-dir, --jar and --loader-version; apply-after-exit also requires --pid and --started-AtEStateHelper; apply/restore require only --game-dir"
                  );
               } else {
                  Installer installer = fixtureInstaller;
                  if (fixtureInstaller == null) {
                     byte[] abyte;
                     try (InputStream inputstream = UpdaterHelper.class.getResourceAsStream("/assets/lunexsolutions/updates/root.json")) {
                        if (inputstream == null) {
                           throw new IOException("Packaged update trust is missing");
                        }

                        abyte = inputstream.readNBytes(131073);
                        if (abyte.length > 131072) {
                           throw new IOException("Packaged update trust is oversized");
                        }
                     }

                     installer = new Installer(abyte);
                  }

                  Path path = Path.of(map.get("--game-dir"));

                  Installer.Result installer$result = switch (s) {
                     case "setup" -> installer.setup(path, Path.of(map.get("--jar")), map.get("--loader-version"));
                     case "apply" -> installer.apply(path);
                     case "apply-after-exit" -> installer.installAfterExit(
                        path, Path.of(map.get("--jar")), map.get("--loader-version"), positive(map.get("--pid")), positive(map.get("--started-AtEStateHelper")), EXIT_WAIT
                     );
                     default -> installer.restore(path);
                  };
                  System.out.println("[lunex/Updates] " + installer$result.message());
                  if (installer$result == Installer.Result.RECOVERED) {
                     System.err.println("[lunex/Updates] Stop this launch and rerun the requested helper operation before starting Minecraft.");
                     return 2;
                  } else {
                     if (s.equals("setup")) {
                        System.out.println("[lunex/Updates] Configure a waiting pre-launch command explicitly. Unverified launchers use manual updates.");
                     }

                     if (s.equals("restore")) {
                        System.out.println("[lunex/Updates] Restored only the local JAR. Check configuration downgrade compatibility before launch.");
                     }

                     return 0;
                  }
               }
            }
         }
      } catch (Exception exception) {
         System.err
            .println("[lunex/Updates] Refused: " + (exception instanceof UpdaterHelper.UsageFailure ? exception.getMessage() : Installer.safeMessage(exception)));
         System.err.println("[lunex/Updates] Close Minecraft, keep the staged files and backup, then resolve the reported stage and retry.");
         return 1;
      }
   }

   private static final class UsageFailure extends IOException {
      private static final long serialVersionUID = 1L;

      UsageFailure(String message) {
         super(message);
      }
   }
}
