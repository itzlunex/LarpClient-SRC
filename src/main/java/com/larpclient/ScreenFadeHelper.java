package com.larpclient;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

final class ScreenFadeHelper {
   private final ProfileSettingsPanel E;
   String k = "";
   int y;
   int F;
   long c;
   boolean n;
   List<JsonObject> p = List.of();
   JsonObject s;

   ScreenFadeHelper(ProfileSettingsPanel arg1) {
      this.E = arg1;
   }

   void bAsVoid() {
      this.s = null;
   }

   void vAsVoid() {
      String s = this.k.toLowerCase(Locale.ROOT);

      for (JsonObject jsonobject : this.p) {
         String s1 = ProfileCodec.MAsString(jsonobject, "name", 32);
         String s2 = ProfileCodec.MAsString(jsonobject, "description", 4000);
         if ((s1 + " " + s2 + " " + ProfileCodec.MAsString(jsonobject, "author", 160)).toLowerCase(Locale.ROOT).contains(s)) {
            this.E.FAsVoid(s1, ProfileCodec.MAsString(jsonobject, "author", 160), this.s == jsonobject, () -> {
               this.s = jsonobject;
               this.E.s = 0;
               this.E.build();
            });
         }
      }
   }

   void hAsVoid() {
      if (this.s != null) {
         String s = ProfileCodec.MAsString(this.s, "author", 160);
         this.E.QAsVoid(ProfileCodec.MAsString(this.s, "name", 32), s.isBlank() ? "" : "By " + s);
         String s1 = ProfileCodec.MAsString(this.s, "description", 4000);
         if (!s1.isBlank()) {
            this.E.text(s1);
         }

         ArrayList arraylist = new ArrayList();
         String s2 = ProfileCodec.MAsString(this.s, "minecraftVersion", 160);
         String s3 = ProfileCodec.MAsString(this.s, "larpVersion", 160);
         if (!s2.isBlank()) {
            arraylist.add("Minecraft " + s2);
         }

         if (!s3.isBlank()) {
            arraylist.add("Larp " + s3);
         }

         if (!arraylist.isEmpty()) {
            this.E.text(String.join(" · ", arraylist));
         }

         this.E.rAsQo("Preview import", () -> this.E.wI.oAsVoid(ProfileShareCodec.nAsString(this.s))).p = true;
      }
   }

   void FAsVoid() {
      this.E.s = 0;
      this.s = null;
      this.n = false;
      this.p = List.of();
      this.E.iAsVoid("Loading marketplace...", this.E.wq.o.cAsCompletableFuture("/api/configs?limit=30&offset=" + this.y, false).thenApply(arg0 -> {
         AuctionPageCodec.validate(arg0);
         return (JsonObject)arg0;
      }), arg1 -> {
         this.p = AuctionPageCodec.validate(arg1).items();
         this.F = arg1.get("total").getAsInt();
         this.n = true;
         this.E.Z = "Search filters this loaded page (" + this.p.size() + " of " + this.F + ").";
      });
   }

   void CAsVoid() {
      if (this.c != 0L && System.currentTimeMillis() >= this.c && this.E.QAsBoolean()) {
         this.c = 0L;
         this.E.EAsVoid();
      }
   }
}
