package lol.lunexsolutions;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;

public record AuctionPageCodec(List<JsonObject> items, int total, int offset, int limit) {
   public static AuctionPageCodec validate(JsonObject arg0) {
      try {
         int i = arg0.get("total").getAsInt();
         int j = arg0.get("offset").getAsInt();
         int k = arg0.get("limit").getAsInt();
         if (i >= 0 && j >= 0 && k >= 1 && k <= 100) {
            JsonArray jsonarray = arg0.getAsJsonArray("items");
            if (jsonarray.size() > k) {
               throw AuthException.rAsAh();
            } else {
               ArrayList arraylist = new ArrayList();

               for (JsonElement jsonelement : jsonarray) {
                  JsonObject jsonobject = ProfileCodec.DAsJsonObject(jsonelement).deepCopy();

                  for (String s : List.of("description", "author", "minecraftVersion", "larpVersion")) {
                     if (!jsonobject.has(s) || jsonobject.get(s).isJsonNull()) {
                        jsonobject.addProperty(s, "");
                     }
                  }

                  ProfileShareCodec.uAsString(jsonobject, "id");
                  ProfileCodec.IAsString(ProfileCodec.MAsString(jsonobject, "name", 32));
                  ProfileShareCodec.nAsString(jsonobject);
                  ProfileCodec.MAsString(jsonobject, "description", 4000);
                  ProfileCodec.MAsString(jsonobject, "author", 160);
                  ProfileCodec.MAsString(jsonobject, "minecraftVersion", 40);
                  ProfileCodec.MAsString(jsonobject, "larpVersion", 40);
                  arraylist.add(jsonobject.deepCopy());
               }

               return new AuctionPageCodec(List.copyOf(arraylist), i, j, k);
            }
         } else {
            throw AuthException.rAsAh();
         }
      } catch (RuntimeException runtimeexception) {
         throw AuthException.rAsAh();
      }
   }
}
