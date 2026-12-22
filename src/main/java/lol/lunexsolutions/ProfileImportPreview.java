package lol.lunexsolutions;

import com.google.gson.JsonObject;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

final class ProfileImportPreview {
   private final ProfileSettingsPanel g;
   String S;
   String R = "";
   String d = "";
   List<JsonObject> D = List.of();
   JsonObject b;
   ProfileCodec.Type_t m;
   boolean W;

   ProfileImportPreview(ProfileSettingsPanel arg1) {
      this.g = arg1;
      this.S = null;
   }

   void XVoidOps() {
      this.b = null;
      this.m = null;
   }

   void JDoubleOps() {
      this.b = null;
      this.D = List.of();
   }

   TextInputWidget cAsQq() {
      return this.g.tAsQq("AppearanceSync-XXXXXXXXXXXXXXXX", this.d, 32, arg1 -> this.d = arg1);
   }

   void DAsVoid() {
      this.g.QAsVoid("Import preview", this.m.name());
      this.g
         .text(
            "lunex "
               + this.m.version()
               + " · Minecraft "
               + this.m.minecraftVersion()
               + "\n"
               + this.m.modules()
               + " modules, "
               + this.m.enabled()
               + " enabled"
         );
      this.g.text("Supported settings load. Unavailable settings stay saved. Saving does not change your active config.");
      this.g.tAsQq("Local config name", this.R, 32, arg1 -> this.R = arg1);
      this.g.rAsQo("Cancel", () -> {
         this.m = null;
         this.g.wf = false;
         this.g.build();
      });
      this.g.rAsQo("Save locally", () -> this.oAsVoid(false)).p = true;
   }

   void yAsVoid() {
      String s = this.g.G.toLowerCase(Locale.ROOT);

      for (String s1 : this.g.wv.eAsList()) {
         if (s1.toLowerCase(Locale.ROOT).contains(s)) {
            this.g.ItemStackHelper(s1, s1.equals(this.g.wv.ZAsString()) ? "Active" : "Local", this.b == null && s1.equals(this.S), () -> {
               this.b = null;
               this.S = s1;
               this.g.s = 0;
               this.g.build();
            });
            boolean flag = s1.equals(this.g.wv.ZAsString());
            this.g.QAsVoid(flag ? "Update" : "Load", () -> {
               if (flag) {
                  this.PAsVoid(s1);
               } else {
                  this.HAsVoid(s1);
               }
            });
            this.g.QAsVoid("Share", () -> this.iAsVoid(s1));
            if (!flag) {
               this.g.QAsVoid("Delete", () -> this.lAsVoid(s1));
            }
         }
      }

      for (JsonObject jsonobject : this.D) {
         String s2 = ProfileCodec.MAsString(jsonobject, "name", 32);
         if (s2.toLowerCase(Locale.ROOT).contains(s)) {
            this.g.ItemStackHelper(s2, this.W ? "Experimental storage" : "Shared · " + ProfileShareCodec.KAsString(jsonobject), this.b == jsonobject, () -> {
               this.b = jsonobject;
               this.g.s = 0;
               this.g.build();
            });
         }
      }
   }

   void jAsVoid() {
      if (this.b != null) {
         this.wAsVoid();
      } else if (this.S != null) {
         String s = this.S;
         boolean flag = s.equals(this.g.wv.ZAsString());
         Optional optional = this.D.stream().filter(var1xx -> ProfileCodec.MAsString(var1xx, "name", 32).equals(s)).findFirst();
         String s1 = flag ? "Active config" : "Saved config";
         if (optional.isPresent()) {
            s1 = s1 + (this.W ? " · Experimental copy" : " · Shared, " + ProfileShareCodec.KAsString((JsonObject)optional.get()).toLowerCase(Locale.ROOT));
         }

         this.g.QAsVoid(s, s1);
         if (optional.isPresent() && !this.W && !ProfileShareCodec.VAsString((JsonObject)optional.get()).isEmpty()) {
            this.g.text(ProfileShareCodec.VAsString((JsonObject)optional.get()));
         }

         if (!this.g.Y.isEmpty()) {
            this.g.option("Copy share code", this.g.Y, () -> {
               this.g.JAsMinecraftClient().field_1774.method_1455(this.g.Y);
               this.g.Z = "Share code copied to clipboard.";
            });
         }

         this.g.option("Load", "Replace your live settings with this config", () -> this.HAsVoid(s));
         this.g.option("Save changes", "Overwrite it with your current settings", () -> this.PAsVoid(s));
         if (this.g.PlayerInputHelper.SAsBoolean() && this.W) {
            this.g
               .option(
                  "Upload experimental copy",
                  "Send the saved file to experimental storage",
                  () -> this.g.fAsVoid("Upload an experimental copy?\nSaved “" + s + "” goes to experimental storage.", "Upload", () -> this.QAsVoid(s, true))
               );
         }

         this.g.option("Share", "Upload it and copy a share code", () -> this.iAsVoid(s));
         this.g.option("Duplicate", "Save a copy under a new name", () -> this.g.WAsVoid("Duplicate", s + " copy"));
         this.g.option("Rename", "Change its name", () -> this.g.WAsVoid("Rename", s));
         if (!flag) {
            this.g.PlayerActionHandler();
            this.g.option("Delete", "Remove it from this computer", () -> this.lAsVoid(s));
         }
      }
   }

   private void HAsVoid(String arg1) {
      this.g.fAsVoid("Load “" + arg1 + "”?\nYour live settings are replaced with this config.", "Load", () -> {
         this.g.Z = this.g.wv.EAsBoolean(arg1) ? "Loaded " + arg1 : "Load failed. Existing profile retained.";
         this.g.build();
      });
   }

   private void PAsVoid(String arg1) {
      this.g.fAsVoid("Save changes to “" + arg1 + "”?\nThe saved config is replaced with your current settings.", "Save", () -> {
         this.g.i.HAsVoid();

         try {
            this.g.wv.uAsVoid(arg1, true);
            this.g.Z = "Saved " + arg1;
         } catch (IOException ioexception) {
            ClientLog.oAsVoid("Config", "Save failed: {}", ioexception.toString());
            this.g.Z = "Save failed: " + ioexception.getMessage();
         }

         this.g.build();
      });
   }

   private void lAsVoid(String arg1) {
      this.g.RenderKStage("Delete “" + arg1 + "”?\nThe saved file is removed from this computer. This cannot be undone.", "Delete", () -> {
         try {
            this.g.wv.bAsVoid(arg1);
            this.S = null;
            this.g.Z = "Deleted";
         } catch (IOException ioexception) {
            ClientLog.oAsVoid("Config", "Delete failed: {}", ioexception.toString());
            this.g.Z = "Delete failed: " + ioexception.getMessage();
         }

         this.g.build();
      });
   }

   private void iAsVoid(String arg1) {
      this.g.Y = "";
      this.g
         .hAsVoid(
            "Share “"
               + arg1
               + "”\nIt gets uploaded to lunexsolutions.com and the code is copied to your clipboard. Only people with the code can open it.\nPost to Discord and the bot also puts it in the Discord server, code included, within a minute.",
            "Share",
            () -> this.cAsVoid(arg1, false, false),
            "Share and post to Discord",
            () -> this.cAsVoid(arg1, false, true)
         );
   }

   private void QAsVoid(String arg1, boolean arg2) {
      this.cAsVoid(arg1, arg2, false);
   }

   private void cAsVoid(String arg1, boolean arg2, boolean arg3) {
      try {
         JsonObject jsonobject = ProfileCodec.rAsJsonObject(arg1, this.g.wv.aAsJsonObject(arg1), this.g.oAsList());
         if (arg3) {
            jsonobject.addProperty("discordSharing", true);
         }

         this.g.Y = "";
         this.g
            .iAsVoid(
               "Uploading to lunexsolutions.com...",
               arg2
                  ? this.g.PlayerInputHelper.oAsCompletableFuture("POST", "/api/profiles", jsonobject, null)
                  : this.g.PlayerInputHelper.o.FAsCompletableFuture("POST", "/api/configs", jsonobject, true, null),
               var3xx -> {
                  ProfileShareCodec.uAsString(var3xx, "id");
                  ProfileShareCodec.uAsString(var3xx, "revision");
                  if (arg2) {
                     this.g.Z = "Experimental profile uploaded";
                  } else {
                     this.g.Y = ProfileShareCodec.nAsString(var3xx);
                     byte AuraEffectDispatcher = 1;

                     try {
                        this.g.JAsMinecraftClient().field_1774.method_1455(this.g.Y);
                        this.g.Z = "Uploaded successfully. Share code copied to clipboard.";
                        ClientLog.GenericVoidOps("Config", "Saved config uploaded; share code copied to clipboard");
                     } catch (RuntimeException runtimeexception) {
                        AuraEffectDispatcher = 0;
                        this.g.Z = "Uploaded successfully. Clipboard copy failed. Use Copy share code to retry.";
                        ClientLog.oAsVoid("Config", "Upload succeeded but clipboard copy failed: {}", runtimeexception.toString());
                     }

                     if (arg3) {
                        this.g.Z = (AuraEffectDispatcher != 0 ? "Code copied. " : "Clipboard copy failed, use Copy share code. ")
                           + "The bot posts it in Discord within a minute.";
                        ClientLog.GenericVoidOps("Config", "Shared config opted in to Discord posting");
                        this.Obf_863015af(true);
                     }
                  }
               }
            );
      } catch (IOException ioexception) {
         ClientLog.oAsVoid("Config", "Config operation failed: {}", ioexception.toString());
         this.g.Z = "Could not read the saved profile. Save it locally first.";
         this.g.build();
      }
   }

   void wAsVoid() {
      if (this.W && !this.g.PlayerInputHelper.SAsBoolean()) {
         this.g.QAsVoid("Experimental storage", "");
         this.g.text("Experimental access is unavailable for this session.");
      } else if (this.b != null) {
         String s = ProfileCodec.MAsString(this.b, "name", 32);
         String s1 = "Updated " + ProfileCodec.MAsString(this.b, "updatedAt", 40);
         if (!this.W) {
            this.g.QAsVoid(s, ProfileShareCodec.KAsString(this.b) + " · " + s1);
            String s2 = ProfileShareCodec.VAsString(this.b);
            if (!s2.isEmpty()) {
               this.g.text(s2);
            }

            String s3 = ProfileCodec.MAsString(this.b, "rejectionReason", 500);
            if (!s3.isBlank()) {
               this.g.text("Review reason: " + s3);
            }

            this.g.option("Copy share code", ProfileShareCodec.nAsString(this.b), () -> {
               this.g.JAsMinecraftClient().field_1774.method_1455(ProfileShareCodec.nAsString(this.b));
               this.g.Z = "Copied";
            });
            this.g.option("Import / download", "Preview it before saving locally", () -> this.oAsVoid(ProfileShareCodec.nAsString(this.b)));
            this.g
               .option(
                  "Regenerate share code",
                  "Replace the code; the old one stops working",
                  () -> this.HAsVoid("regenerate", "Regenerate the share code?\nThe old code stops working immediately.", "Regenerate")
               );
            String s4 = this.b.get("marketplaceState").getAsString();
            boolean flag = ProfileShareCodec.XAsBoolean(this.b);
            if (!flag && !s4.equals("removed")) {
               this.g.option("Post to Discord", "The bot posts it with its share code", this::IAsVoid);
            }

            if (flag) {
               this.g
                  .option(
                     "Stop posting to Discord",
                     "The bot deletes its post; the code keeps working",
                     () -> this.HAsVoid(
                        "discord-sharing", "Take “" + s + "” off Discord?\nThe bot deletes its post. Your share code keeps working.", "Take off Discord"
                     )
                  );
            }

            if (Set.of("private", "rejected").contains(s4)) {
               this.g
                  .option(
                     "Submit to Discover",
                     "Send this revision for public review",
                     () -> this.HAsVoid("submit", "Submit to Discover?\nThis revision goes to public Marketplace review.", "Submit")
                  );
            }

            if (Set.of("submitted", "approved", "rejected").contains(s4)) {
               this.g
                  .option(
                     "Withdraw Discover submission",
                     "Take it out of the public Marketplace",
                     () -> this.HAsVoid(
                        "withdraw", "Withdraw this Discover submission?\nIt leaves the public Marketplace. Your share code keeps working.", "Withdraw"
                     )
                  );
            }

            this.g.PlayerActionHandler();
            this.g
               .option(
                  "Delete cloud config",
                  "Remove it and revoke its share code",
                  () -> this.HAsVoid("delete", "Delete “" + s + "” from the cloud?\nIts share code is revoked. This cannot be undone.", "Delete")
               );
         } else {
            this.g.QAsVoid(s, "Experimental storage · " + s1);
            this.g
               .option(
                  "Download preview",
                  "Review the server copy before saving it",
                  () -> this.g.iAsVoid("Downloading...", this.g.PlayerInputHelper.oAsCompletableFuture("GET", this.hAsString(), null, null), this::aAsVoid)
               );
            this.g.option("Check revision", "Compare with the server's latest revision", () -> {
               String s5 = ProfileShareCodec.uAsString(this.b, "revision");
               this.g.iAsVoid("Checking revision...", this.g.PlayerInputHelper.oAsCompletableFuture("GET", this.hAsString() + "/revision", null, null), var2x -> {
                  if (!s5.equals(ProfileShareCodec.uAsString(var2x, "revision"))) {
                     this.g.Z = "Server revision changed. Review the refreshed item.";
                     this.Obf_863015af(true);
                  } else {
                     this.g.Z = "Server revision is unchanged.";
                  }
               });
            });
            if (this.S == null) {
               this.S = this.g.wv.ZAsString();
            }

            this.g
               .option(
                  "Replace server copy",
                  "From saved “" + this.S + "” (choose it in My Configs)",
                  () -> this.g
                     .fAsVoid("Replace the server copy?\nThe experimental copy is replaced with saved local config “" + this.S + "”.", "Replace", this::RAsVoid)
               );
            this.g.PlayerActionHandler();
            this.g
               .option(
                  "Delete experimental profile",
                  "Remove the server copy",
                  () -> this.g
                     .RenderKStage(
                        "Delete this experimental profile?\nThe server copy is removed. This cannot be undone.",
                        "Delete",
                        () -> this.g
                           .iAsVoid(
                              "Deleting...",
                              this.g.PlayerInputHelper.oAsCompletableFuture("DELETE", this.hAsString(), null, ProfileShareCodec.uAsString(this.b, "revision")),
                              var1x -> {
                                 ChunkRegionHelper(var1x);
                                 this.Obf_863015af(false);
                              }
                           )
                     )
               );
         }
      }
   }

   private String hAsString() {
      return "/api/profiles/" + ProfileShareCodec.uAsString(this.b, "id");
   }

   private void RAsVoid() {
      try {
         JsonObject jsonobject = ProfileCodec.rAsJsonObject(this.S, this.g.wv.aAsJsonObject(this.S), this.g.oAsList());
         jsonobject.addProperty("revision", ProfileShareCodec.uAsString(this.b, "revision"));
         this.g.iAsVoid("Replacing server copy...", this.g.PlayerInputHelper.oAsCompletableFuture("PUT", this.hAsString(), jsonobject, null), var1x -> {
            ProfileShareCodec.uAsString(var1x, "revision");
            this.Obf_863015af(false);
         });
      } catch (IOException ioexception) {
         ClientLog.oAsVoid("Config", "Config operation failed: {}", ioexception.toString());
         this.g.Z = "Could not read local profile.";
         this.g.build();
      }
   }

   private CompletableFuture<JsonObject> HAsCompletableFuture(JsonObject arg1, String arg2, Boolean arg3) {
      JsonObject jsonobject = new JsonObject();
      jsonobject.addProperty("action", arg2);
      jsonobject.addProperty("revision", ProfileShareCodec.uAsString(arg1, "revision"));
      if (arg3 != null) {
         jsonobject.addProperty("discordSharing", arg3);
      }

      return this.g.PlayerInputHelper.o.FAsCompletableFuture("POST", "/api/configs/" + ProfileShareCodec.uAsString(arg1, "id") + "/actions", jsonobject, true, null);
   }

   private void IAsVoid() {
      this.g
         .fAsVoid(
            "Post “"
               + ProfileCodec.MAsString(this.b, "name", 32)
               + "” in the Discord server?\nThe bot posts it with its share code within a minute, so anyone in the server can import it.",
            "Post",
            () -> this.g.iAsVoid("Turning on Discord posting...", this.HAsCompletableFuture(this.b, "discord-sharing", true), arg1 -> {
               ProfileShareCodec.uAsString(arg1, "revision");
               this.g.Z = "Done. The bot posts it in Discord within a minute.";
               ClientLog.GenericVoidOps("Config", "Discord posting enabled for shared config");
               this.Obf_863015af(true);
            })
         );
   }

   private void HAsVoid(String arg1, String arg2, String arg3) {
      Runnable runnable = () -> this.g
         .iAsVoid("Updating cloud config...", this.HAsCompletableFuture(this.b, arg1, arg1.equals("discord-sharing") ? false : null), var2x -> {
            if (arg1.equals("delete")) {
               ChunkRegionHelper(var2x);
            } else {
               ProfileShareCodec.nAsString(var2x);
               ProfileShareCodec.KAsString(var2x);
               ProfileShareCodec.uAsString(var2x, "revision");
            }

            if (arg1.equals("regenerate")) {
               this.g.Y = ProfileShareCodec.nAsString(var2x);
            }

            if (arg1.equals("discord-sharing")) {
               this.g.Z = "Taken off Discord. The bot removes its post within a minute.";
               ClientLog.GenericVoidOps("Config", "Discord posting turned off for shared config");
            }

            this.Obf_863015af(arg1.equals("discord-sharing"));
         });
      if (arg1.equals("delete")) {
         this.g.RenderKStage(arg2, arg3, runnable);
      } else {
         this.g.fAsVoid(arg2, arg3, runnable);
      }
   }

   private static void ChunkRegionHelper(JsonObject arg0) {
      if (!ProfileCodec.SAsBoolean(arg0.get("deleted"))) {
         throw AuthException.rAsAh();
      }
   }

   void Obf_863015af(boolean arg1) {
      String s = this.g.Z;
      String s1 = this.b == null ? "" : ProfileShareCodec.uAsString(this.b, "id");
      this.g
         .iAsVoid(
            "Loading cloud items...",
            this.W ? this.g.PlayerInputHelper.JAsCompletableFuture() : this.g.PlayerInputHelper.o.cAsCompletableFuture("/api/configs/mine?limit=100", true),
            arg4 -> {
               this.D = ProfileShareCodec.dAsList(arg4, this.W);
               this.b = this.D.stream().filter(var1xx -> ProfileShareCodec.uAsString(var1xx, "id").equals(s1)).findFirst().orElse(null);
               this.g.Z = arg1 ? s : "Cloud items refreshed";
            }
         );
   }

   void oAsVoid(String arg1) {
      this.g.iAsVoid("Importing...", this.g.PlayerInputHelper.o.cAsCompletableFuture("/api/configs/import/" + arg1, false), this::aAsVoid);
   }

   private void aAsVoid(JsonObject arg1) {
      try {
         this.m = ProfileCodec.VAsAg_Type_t(arg1, this.g.oAsList());
         this.R = this.m.name();
         this.g.s = 0;
         NotificationCategory.EmptyActionMarker("Config", NotificationCategory.Type_o.IMPORT_VALIDATED);
         this.g.Z = "Review before saving locally";
      } catch (IllegalArgumentException illegalargumentexception) {
         NotificationCategory.EmptyActionMarker("Config", NotificationCategory.Type_o.IMPORT_REJECTED);
         ClientLog.oAsVoid("Config", "Import rejected: {}", illegalargumentexception.getMessage());
         this.g.Z = illegalargumentexception.getMessage();
      }
   }

   void oAsVoid(boolean arg1) {
      ProfileCodec.IAsString(this.R);
      if (this.g.wv.WAsBoolean(this.R) && !arg1) {
         this.g.fAsVoid("Replace local “" + this.R + "”?\nYour live settings stay unchanged until you load it.", "Replace", () -> this.oAsVoid(true));
      } else {
         try {
            this.g.wv.WAsVoid(this.R, this.m.config(), arg1, this.g.oAsList());
            String s = this.R;
            this.m = null;
            this.g.wf = false;
            this.S = s;
            this.g.wAsVoid("Saved as “" + s + "”\nLoad it now and replace your live settings?", "Load", () -> {
               this.g.Z = this.g.wv.EAsBoolean(s) ? "Loaded local profile" : "Load failed. Config remains saved locally.";
               this.g.build();
            }, "Not now");
         } catch (IOException ioexception) {
            ClientLog.oAsVoid("Config", "Config operation failed: {}", ioexception.toString());
            this.g.Z = "Could not save locally. Choose a different profile name and retry.";
            this.g.build();
         }
      }
   }
}
