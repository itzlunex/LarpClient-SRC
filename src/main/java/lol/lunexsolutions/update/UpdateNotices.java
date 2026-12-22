package lol.lunexsolutions.update;

final class UpdateNotices {
   private UpdateNotices() {
   }

   static String key(UpdateService.Snapshot arg0, String arg1, String arg2) {
      if (arg0 == null) {
         return "";
      } else if (arg0.state() != UpdateService.State.QUEUED && arg0.state() != UpdateService.State.READY && arg0.state() != UpdateService.State.DOWNLOADING) {
         if (arg0.installedNotice().isEmpty() || arg0.installedNotice().equals(arg1) && !arg0.installedNotice().equals(arg2)) {
            return arg0.state() == UpdateService.State.AVAILABLE && arg0.release() != null ? "release:" + arg0.release().releaseId() : "";
         } else {
            return "installed:" + arg0.installedNotice();
         }
      } else {
         return "pending:" + (arg0.release() == null ? "" : arg0.release().releaseId());
      }
   }

   static boolean visible(String arg0, String arg1, String arg2) {
      return !arg0.isEmpty() && !arg0.equals(arg1) && (!arg0.startsWith("release:") || !arg0.substring(8).equals(arg2));
   }
}
