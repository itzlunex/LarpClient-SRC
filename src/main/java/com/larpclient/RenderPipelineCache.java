package com.larpclient;

import com.google.gson.JsonObject;

public final class RenderPipelineCache {
   public static JsonObject SAsJsonObject(JsonObject arg0) {
      if (arg0 != null && arg0.toString().length() <= 4096) {
         JsonObject jsonobject = new JsonObject();
         if (arg0.has("china_hat")) {
            JsonObject jsonobject1 = arg0.getAsJsonObject("china_hat");
            if (jsonobject1.get("version").getAsInt() != 1) {
               throw new IllegalArgumentException("Hat version");
            }

            JsonObject jsonobject2 = new JsonObject();
            jsonobject2.addProperty("version", 1);

            for (String s : new String[]{"enabled", "outline"}) {
               if (!jsonobject1.get(s).isJsonPrimitive() || !jsonobject1.getAsJsonPrimitive(s).isBoolean()) {
                  throw new IllegalArgumentException("Hat flag");
               }

               jsonobject2.add(s, jsonobject1.get(s));
            }

            for (String s1 : new String[]{"top", "rim"}) {
               double d0 = rAsDouble(jsonobject1, s1, -2.147483648E9, 2.147483647E9);
               if (d0 != Math.rint(d0)) {
                  throw new IllegalArgumentException("Hat color");
               }

               jsonobject2.addProperty(s1, (int)d0);
            }

            jsonobject2.addProperty("radius", rAsDouble(jsonobject1, "radius", 0.25, 1.0));
            jsonobject2.addProperty("height", rAsDouble(jsonobject1, "height", 0.1, 0.7));
            jsonobject2.addProperty("offset", rAsDouble(jsonobject1, "offset", 0.0, 0.5));
            jsonobject2.addProperty("opacity", rAsDouble(jsonobject1, "opacity", 0.1, 1.0));
            jsonobject.add("china_hat", jsonobject2);
         }

         return jsonobject;
      } else {
         throw new IllegalArgumentException("Cosmetics too large");
      }
   }

   private static double rAsDouble(JsonObject arg0, String arg1, double arg2, double arg4) {
      if (arg0.get(arg1).isJsonPrimitive() && arg0.getAsJsonPrimitive(arg1).isNumber()) {
         double d0 = arg0.get(arg1).getAsDouble();
         if (Double.isFinite(d0) && !(d0 < arg2) && !(d0 > arg4)) {
            return d0;
         } else {
            throw new IllegalArgumentException("Hat range");
         }
      } else {
         throw new IllegalArgumentException("Hat number");
      }
   }
}
