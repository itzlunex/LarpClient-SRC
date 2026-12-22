package lol.lunexsolutions.update;

import lol.lunexsolutions.updater.UpdateManifest;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.ClientPreferences;
import lol.lunexsolutions.LunexSolutions;
import lol.lunexsolutions.ProfileManager;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import net.minecraft.class_156;
import net.minecraft.class_310;
import net.minecraft.class_437;

public final class UpdateRuntime {
   private static UpdateService service;
   private static String unavailable = "Updates are unavailable. Use the official downloads page.";
   private static String dismissed = "";
   private static String shownReceipt = "";
   private static final int INSTALLER_LIMIT = 8388608;

   private UpdateRuntime() {
   }

   public static synchronized void start() {
   }

   public static UpdateService service() {
      return service;
   }

   public static String unavailable() {
      return unavailable;
   }

   private static ClientPreferences preferences() {
      return LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7();
   }

   public static void open(class_437 arg0) {
      class_310.method_1551().method_1507(new UpdateScreen(arg0));
   }

   public static void officialDownloads() {
      class_156.method_668().method_673(URI.create("https://lunexsolutions.com/download"));
   }

   public static boolean automatic(boolean arg0) {
      ProfileManager profilemanager = LunexSolutions.CAsLunexSolutions().fAsBo();
      boolean flag = preferences().S;
      preferences().S = arg0;
      if (!profilemanager.jAsBoolean()) {
         preferences().S = flag;
         return false;
      } else {
         if (arg0 && service != null) {
            service.check();
         }

         return true;
      }
   }

   public static boolean skip() {
      if (service != null && service.snapshot().release() != null) {
         ProfileManager profilemanager = LunexSolutions.CAsLunexSolutions().fAsBo();
         String s = preferences().J;
         preferences().J = service.snapshot().release().releaseId();
         if (!profilemanager.jAsBoolean()) {
            preferences().J = s;
            return false;
         } else {
            later();
            return true;
         }
      } else {
         return false;
      }
   }

   public static void later() {
      dismissed = noticeKey();
   }

   public static boolean notice() {
      return UpdateNotices.visible(noticeKey(), dismissed, preferences().J);
   }

   private static String noticeKey() {
      return UpdateNotices.key(service == null ? null : service.snapshot(), preferences().c, shownReceipt);
   }

   public static String noticeAction() {
      return noticeKey().startsWith("installed:") ? "What's new" : "View update";
   }

   public static String noticeDetail() {
      if (noticeKey().startsWith("installed:")) {
         return "What's new in this version";
      } else {
         UpdateManifest.Release updatemanifest$release = service == null ? null : service.snapshot().release();
         return updatemanifest$release == null ? "Client updates" : "Version " + updatemanifest$release.version() + " / " + updatemanifest$release.minecraft();
      }
   }

   public static String noticeTitle() {
      if (service == null) {
         return "Updates";
      } else {
         UpdateService.Snapshot updateservice$snapshot = service.snapshot();
         if (noticeKey().startsWith("installed:")) {
            return updateservice$snapshot.installedNotice().startsWith("local-restore:")
               ? "Previous build restored"
               : "Updated to " + service.identity().version();
         } else {
            return switch (updateservice$snapshot.state()) {
               case QUEUED -> "Updates on close";
               case READY -> "Update downloaded";
               case DOWNLOADING -> "Downloading update";
               default -> "Update available";
            };
         }
      }
   }

   public static void noticeShown() {
      if (noticeKey().startsWith("installed:")) {
         String s = service.snapshot().installedNotice();
         if (!s.equals(shownReceipt)) {
            shownReceipt = s;
            if (!s.equals(preferences().c)) {
               ProfileManager profilemanager = LunexSolutions.CAsLunexSolutions().fAsBo();
               String s1 = preferences().c;
               preferences().c = s;
               if (!profilemanager.jAsBoolean()) {
                  preferences().c = s1;
               }
            }
         }
      }
   }

   public static void stop() {
      if (service != null) {
         boolean flag = service.snapshot().state() == UpdateService.State.QUEUED;
         service.close();
         if (flag) {
            try (InputStream inputstream = UpdateRuntime.class.getResourceAsStream("/assets/lunexsolutions/updates/LunexUpdater.jar")) {
               if (inputstream == null) {
                  throw new IOException("Bundled installer is missing");
               }

               byte[] abyte = inputstream.readNBytes(8388609);
               if (abyte.length > 8388608) {
                  throw new IOException("Bundled installer size limit");
               }

               service.launchInstaller(abyte, installerJava());
               ClientLog.GenericVoidOps(
                  "Updates",
                  "Installer started; version {} installs after Minecraft exits (config/lunexsolutions/updates/installer.log)",
                  service.snapshot().release().version()
               );
            } catch (Exception exception) {
               ClientLog.lAsVoid("Updates", "Could not start the installer; the approved update stays queued for the next close", exception);
            }
         }
      }
   }

   static Path installerJava() {
      Path path = ProcessHandle.current()
         .info()
         .command()
         .map(var0x -> Path.of(var0x))
         .orElseGet(() -> Path.of(System.getProperty("java.home"), "bin", "java"));
      Path path1 = path.resolveSibling("javaw.exe");
      return path.getFileName().toString().equalsIgnoreCase("java.exe") && Files.isRegularFile(path1) ? path1 : path;
   }
}
