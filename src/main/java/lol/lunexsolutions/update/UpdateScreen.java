package lol.lunexsolutions.update;

import lol.lunexsolutions.updater.UpdateManifest;
import lol.lunexsolutions.ClientPreferences;
import lol.lunexsolutions.GuiDrawing;
import lol.lunexsolutions.LunexSolutions;
import lol.lunexsolutions.RoundedShapePipeline;
import lol.lunexsolutions.TextDrawing;
import java.time.Instant;
import java.util.List;
import java.util.Locale;
import java.util.function.Supplier;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_3675;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import net.minecraft.class_5481;

public final class UpdateScreen extends class_437 {
   private final class_437 parent;
   private UpdateLayout.Dialog layout;
   private class_4185 primary;
   private class_4185 secondary;
   private class_4185 skip;
   private class_4185 automatic;
   private int scroll;
   private List<class_5481> lines = List.of();
   private String renderedNotes = "";
   private final UpdateConsentKeys consentKeys = new UpdateConsentKeys();

   public UpdateScreen(class_437 arg1) {
      super(class_2561.method_43470("Client updates"));
      this.parent = arg1;
   }

   protected void method_25426() {
      this.consentKeys.begin(var1x -> class_3675.method_15987(this.field_22787.method_22683(), var1x));
      this.layout = UpdateLayout.dialog(this.field_22789, this.field_22790);
      int i = this.layout.x() + 12;
      int j = this.layout.width() - 24;
      int k = this.layout.actionsY();
      byte AuraEffectDispatcher = 6;
      int l = Math.max(1, (j - AuraEffectDispatcher) / 2);
      this.primary = this.button("Check for updates", i, k, l, 22, this::primary);
      this.secondary = this.button("Official downloads", i + l + AuraEffectDispatcher, k, Math.max(1, j - l - AuraEffectDispatcher), 22, this::secondary);
      this.skip = this.button("Skip this release", i, k + 24, l, 22, () -> {
         if (UpdateRuntime.skip()) {
            this.method_25419();
         }
      });
      this.button("Later", i + l + AuraEffectDispatcher, k + 24, Math.max(1, j - l - AuraEffectDispatcher), 22, this::method_25419);
      this.automatic = this.button("Automatic checks", i, k + 48, Math.max(1, j), 20, () -> {
         ClientPreferences clientpreferences = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7();
         UpdateRuntime.automatic(!clientpreferences.S);
      });
      this.sync();
   }

   private class_4185 button(String arg1, int arg2, int arg3, int arg4, int arg5, Runnable arg6) {
      return (class_4185)this.method_37063(
         new class_4185(arg2, arg3, arg4, arg5, class_2561.method_43470(arg1), var1x -> arg6.run(), arg0 -> (class_5250)arg0.get()) {
            public void method_25348(class_11909 arg1, boolean var2x) {
               if (!var2x) {
                  super.method_25348(arg1, false);
               }
            }

            protected void method_75752(class_332 arg1, int var2x, int var3x, float var4x) {
               boolean flag = this.method_25367();
               int i = this.field_22763 ? (flag ? -13224394 : -14474461) : -15132391;
               RoundedShapePipeline.nAsVoid(arg1, this.method_46426(), this.method_46427(), this.method_25368(), this.method_25364(), 3.0F, i);
               if (this.method_25370()) {
                  GuiDrawing.dAsVoid(arg1, this.method_46426(), this.method_46427(), this.method_25368(), this.method_25364(), 3);
               }

               TextDrawing.uAsVoid(
                  arg1,
                  TextDrawing.LAsString(this.method_25369().getString(), this.method_25368() - 12),
                  this.method_46426() + this.method_25368() / 2,
                  this.method_46427() + (this.method_25364() - 9) / 2,
                  this.field_22763 ? -1842205 : -8947849
               );
            }
         }
      );
   }

   private void primary() {
      UpdateService updateservice = UpdateRuntime.service();
      if (updateservice == null) {
         UpdateRuntime.officialDownloads();
      } else {
         switch (updateservice.snapshot().state()) {
            case AVAILABLE:
               if (updateservice.snapshot().installable()) {
                  updateservice.download();
               } else {
                  UpdateRuntime.officialDownloads();
               }
               break;
            case READY:
               updateservice.queue();
               break;
            case DOWNLOADING:
            case QUEUED:
               updateservice.cancel();
               break;
            default:
               updateservice.check();
         }
      }
   }

   private void secondary() {
      UpdateService updateservice = UpdateRuntime.service();
      if (updateservice != null && updateservice.snapshot().state() == UpdateService.State.AVAILABLE) {
         updateservice.check();
      } else if (updateservice != null
         && (updateservice.snapshot().state() == UpdateService.State.READY || updateservice.snapshot().state() == UpdateService.State.ERROR)) {
         updateservice.cancel();
      } else {
         UpdateRuntime.officialDownloads();
      }
   }

   private void sync() {
      UpdateService updateservice = UpdateRuntime.service();
      UpdateService.Snapshot updateservice$snapshot = updateservice == null ? null : updateservice.snapshot();
      if (updateservice$snapshot == null) {
         this.primary.method_25355(class_2561.method_43470("Official downloads"));
         this.primary.field_22763 = true;
      } else {
         String s = switch (updateservice$snapshot.state()) {
            case AVAILABLE -> updateservice$snapshot.installable() ? "Update" : "Official download";
            case READY -> "Update";
            case DOWNLOADING -> "Cancel download";
            case QUEUED -> "Cancel update";
            case STARTING -> "Preparing updates";
            case CHECKING -> "Checking updates";
            case CANCELLING -> "Cancelling update";
            default -> "Check for updates";
         };
         this.primary.method_25355(class_2561.method_43470(s));
         this.primary.field_22763 = !updateservice$snapshot.busy() || updateservice$snapshot.state() == UpdateService.State.DOWNLOADING;
      }

      this.secondary
         .method_25355(
            class_2561.method_43470(
               updateservice$snapshot != null && updateservice$snapshot.state() == UpdateService.State.AVAILABLE
                  ? "Check again"
                  : (
                     updateservice$snapshot != null && updateservice$snapshot.state() == UpdateService.State.READY
                        ? "Cancel download"
                        : (
                           updateservice$snapshot != null && updateservice$snapshot.state() == UpdateService.State.ERROR
                              ? "Clear staged update"
                              : "Official downloads"
                        )
                  )
            )
         );
      this.secondary.field_22763 = updateservice$snapshot == null || updateservice$snapshot.state() != UpdateService.State.CANCELLING;
      this.skip.field_22764 = updateservice$snapshot != null && updateservice$snapshot.state() == UpdateService.State.AVAILABLE;
      this.skip.field_22763 = this.skip.field_22764;
      boolean flag = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7().S;
      this.automatic.method_25355(class_2561.method_43470("Automatic checks: " + (flag ? "On" : "Off")));
   }

   public void method_25393() {
      this.consentKeys.reconcile(arg1 -> class_3675.method_15987(this.field_22787.method_22683(), arg1));
      this.sync();
   }

   public void method_25394(class_332 arg1, int arg2, int arg3, float arg4) {
      this.sync();
      int i = this.layout.x();
      int j = this.layout.y();
      int k = this.layout.width();
      RoundedShapePipeline.nAsVoid(arg1, i, j, k, this.layout.height(), 7.0F, -182904551);
      TextDrawing.oAsVoid(arg1, "Client updates", i + 14, j + 13, -1447447, TextDrawing.Type_x.SEMIBOLD);
      UpdateService updateservice = UpdateRuntime.service();
      UpdateService.Snapshot updateservice$snapshot = updateservice == null ? null : updateservice.snapshot();
      String s = updateservice == null
         ? "LunexSolutions"
         : updateservice.identity().edition() + " / Minecraft " + updateservice.identity().minecraft() + " / " + updateservice.identity().channel();
      TextDrawing.EmptyActionMarker(arg1, TextDrawing.LAsString(s, k - 28), i + 14, j + 29, -5592406);
      String s1 = updateservice == null
         ? ""
         : "Installed "
            + updateservice.identity().version()
            + (updateservice$snapshot.release() == null ? "" : "  |  Release " + updateservice$snapshot.release().version());
      TextDrawing.EmptyActionMarker(arg1, TextDrawing.LAsString(s1, k - 28), i + 14, j + 45, -3487030);
      String s2 = this.notes(updateservice, updateservice$snapshot);
      if (!s2.equals(this.renderedNotes)) {
         this.renderedNotes = s2;
         this.lines = this.field_22787.field_1772.method_1728(TextDrawing.ZAsText(s2, TextDrawing.Type_x.REGULAR), Math.max(1, k - 36));
         this.scroll = 0;
      }

      int l = Math.max(0, this.lines.size() * 11 - this.layout.textHeight());
      this.scroll = Math.clamp((long)this.scroll, 0, l);
      arg1.method_44379(i + 12, this.layout.textTop(), i + k - 12, this.layout.textBottom());

      try {
         for (int i1 = Math.max(0, this.scroll / 11); i1 < this.lines.size() && this.layout.textTop() + i1 * 11 - this.scroll < this.layout.textBottom(); i1++) {
            arg1.method_51430(this.field_22787.field_1772, this.lines.get(i1), i + 16, this.layout.textTop() + i1 * 11 - this.scroll, -4473925, false);
         }
      } finally {
         arg1.method_44380();
      }

      if (l > 0) {
         int l1 = this.layout.textHeight();
         int j1 = Math.max(12, l1 * l1 / (this.lines.size() * 11));
         int k1 = this.layout.textTop() + (l1 - j1) * this.scroll / l;
         arg1.method_25294(i + k - 10, k1, i + k - 8, k1 + j1, -8947849);
      }

      if (updateservice$snapshot != null && updateservice$snapshot.state() == UpdateService.State.DOWNLOADING && updateservice$snapshot.release() != null) {
         int i2 = (int)((k - 28) * Math.min(1.0, (double)updateservice$snapshot.downloaded() / updateservice$snapshot.release().size()));
         arg1.method_25294(i + 14, this.layout.actionsY() - 8, i + k - 14, this.layout.actionsY() - 5, -13092808);
         arg1.method_25294(i + 14, this.layout.actionsY() - 8, i + 14 + i2, this.layout.actionsY() - 5, -3552823);
      }

      super.method_25394(arg1, arg2, arg3, arg4);
   }

   private String notes(UpdateService arg1, UpdateService.Snapshot arg2) {
      if (arg1 == null) {
         return UpdateRuntime.unavailable();
      } else {
         StringBuilder stringbuilder = new StringBuilder(arg2.message());
         if (!arg2.installedNotice().isEmpty()) {
            stringbuilder.append("\n\nSuccessfully loaded this installed build: ").append(arg1.identity().version()).append('.');
         }

         if (arg2.release() != null) {
            UpdateManifest.Release updatemanifest$release = arg2.release();
            stringbuilder.append("\n\n").append(updatemanifest$release.title()).append("\n").append(updatemanifest$release.summary());

            for (String s : updatemanifest$release.notes()) {
               stringbuilder.append("\n\n• ").append(s);
            }

            stringbuilder.append("\n\n")
               .append(String.format(Locale.ROOT, "%.1f MiB", updatemanifest$release.size() / 1048576.0))
               .append(" / Java ")
               .append(updatemanifest$release.minimumJava())
               .append("+ / Fabric ")
               .append(updatemanifest$release.minimumLoader())
               .append("+");
         }

         if (!arg2.installable()) {
            stringbuilder.append(
               "\n\nThis client can update itself on Windows and Linux when its JAR is directly in the instance's mods folder. Otherwise, use the official download page and replace the mod after Minecraft closes."
            );
         } else {
            stringbuilder.append(
               "\n\nUpdate downloads and verifies this exact signed release. It installs when you close Minecraft, and the approval lasts 24 hours."
            );
         }

         if (arg2.checkedAt() > 0L) {
            stringbuilder.append("\n\nLast successful check: ").append(Instant.ofEpochSecond(arg2.checkedAt())).append('.');
         }

         if (arg2.cached()) {
            stringbuilder.append("\n\nCached release details. An expired manifest cannot authorize installation.");
         }

         return stringbuilder.toString();
      }
   }

   public boolean method_25401(double arg1, double arg3, double arg5, double arg7) {
      if (arg1 >= this.layout.x() + 12 && arg1 < this.layout.x() + this.layout.width() - 12 && arg3 >= this.layout.textTop() && arg3 < this.layout.textBottom()
         )
       {
         this.scroll = Math.clamp((long)(this.scroll - (int)(arg7 * 22.0)), 0, Math.max(0, this.lines.size() * 11 - this.layout.textHeight()));
         return true;
      } else {
         return super.method_25401(arg1, arg3, arg5, arg7);
      }
   }

   public boolean method_25404(class_11908 arg1) {
      int i = arg1.comp_4795();
      if (i == 256) {
         this.method_25419();
         return true;
      } else if (i != 267 && i != 266) {
         return !this.consentKeys.press(i) ? true : super.method_25404(arg1);
      } else {
         this.scroll = Math.clamp(
            (long)(this.scroll + (i == 267 ? 1 : -1) * this.layout.textHeight()), 0, Math.max(0, this.lines.size() * 11 - this.layout.textHeight())
         );
         return true;
      }
   }

   public boolean method_16803(class_11908 arg1) {
      this.consentKeys.release(arg1.comp_4795());
      return super.method_16803(arg1);
   }

   public void method_25419() {
      UpdateRuntime.later();
      this.field_22787.method_1507(this.parent);
   }

   public boolean method_25421() {
      return false;
   }
}
