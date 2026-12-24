package com.larpclient;

import com.google.gson.JsonObject;

public record AppearanceCodec(String skin, String cape, boolean slim, boolean hideCape, String name, JsonObject cosmetics) {
   public static final AppearanceCodec EMPTY = new AppearanceCodec("", "", false, false, "", new JsonObject());

   public JsonObject json() {
      JsonObject jsonobject = new JsonObject();
      jsonobject.addProperty("version", 1);
      jsonobject.addProperty("skin", this.skin);
      jsonobject.addProperty("cape", this.cape);
      jsonobject.addProperty("slim", this.slim);
      jsonobject.addProperty("hideCape", this.hideCape);
      jsonobject.addProperty("name", this.name);
      jsonobject.add("cosmetics", this.cosmetics.deepCopy());
      return jsonobject;
   }

   public static AppearanceCodec parse(JsonObject arg0) {
      if (arg0.get("version").getAsInt() != 1) {
         throw new IllegalArgumentException("Unsupported appearance version");
      } else {
         String s = arg0.get("name").getAsString();
         if (!s.isEmpty() && !s.matches("[A-Za-z0-9_]{1,16}")) {
            throw new IllegalArgumentException("Invalid cosmetic name");
         } else {
            String s1 = arg0.get("skin").getAsString();
            String s2 = arg0.get("cape").getAsString();
            if (s1.length() > 175000 || s2.length() > 175000) {
               throw new IllegalArgumentException("Image too large");
            } else if (!arg0.getAsJsonPrimitive("slim").isBoolean()) {
               throw new IllegalArgumentException("Invalid skin model");
            } else if (arg0.has("hideCape") && !arg0.getAsJsonPrimitive("hideCape").isBoolean()) {
               throw new IllegalArgumentException("Invalid cape mode");
            } else {
               JsonObject jsonobject = RenderPipelineCache.SAsJsonObject(arg0.getAsJsonObject("cosmetics"));
               if (jsonobject.toString().length() > 4096) {
                  throw new IllegalArgumentException("Cosmetics too large");
               } else {
                  return new AppearanceCodec(
                     s1, s2, arg0.get("slim").getAsBoolean(), arg0.has("hideCape") && arg0.get("hideCape").getAsBoolean(), s, jsonobject.deepCopy()
                  );
               }
            }
         }
      }
   }
}
