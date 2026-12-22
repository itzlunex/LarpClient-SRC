package lol.lunexsolutions;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public final class PanelLayoutCodec {
   public static final int f = -12564250;
   static final int i = 16384;
   static final int K = 32;
   public boolean R;
   public int b = -12564250;
   private final Map<String, PanelLayoutCodec.Type_e> E = new LinkedHashMap<>();

   public PanelLayoutCodec.Type_e TAsD2_Type_e(String arg1) {
      return this.E.get(arg1);
   }

   public void VAsVoid(String arg1, PanelLayoutCodec.Type_e arg2) {
      if (arg1 != null && arg1.matches("[A-Z][A-Z0-9_]{0,31}")) {
         if (Math.abs(arg2.x()) <= 16384 && Math.abs(arg2.y()) <= 16384) {
            if (this.E.size() < 32 || this.E.containsKey(arg1)) {
               this.E.put(arg1, arg2);
            }
         } else {
            throw new IllegalArgumentException("Panel position out of range");
         }
      } else {
         throw new IllegalArgumentException("Invalid panel identifier");
      }
   }

   public void TextStyleHelper() {
      this.E.clear();
   }

   public int KAsInt() {
      return this.E.size();
   }

   public JsonObject UAsJsonObject() {
      JsonObject jsonobject = new JsonObject();
      jsonobject.addProperty("enabled", this.R);
      jsonobject.addProperty("color", this.b);
      JsonObject jsonobject1 = new JsonObject();
      this.E.forEach((var1x, var2xx) -> {
         JsonObject jsonobject2 = new JsonObject();
         jsonobject2.addProperty("x", var2xx.x());
         jsonobject2.addProperty("y", var2xx.y());
         jsonobject2.addProperty("open", var2xx.open());
         jsonobject1.add(var1x, jsonobject2);
      });
      jsonobject.add("panels", jsonobject1);
      return jsonobject;
   }

   public static PanelLayoutCodec OAsD2(JsonObject arg0) {
      PanelLayoutCodec panellayoutcodec = new PanelLayoutCodec();

      try {
         if (arg0.has("enabled")) {
            panellayoutcodec.R = ProfileCodec.SAsBoolean(arg0.get("enabled"));
         }
      } catch (RuntimeException runtimeexception1) {
      }

      try {
         JsonElement jsonelement = arg0.get("color");
         if (jsonelement != null && jsonelement.isJsonPrimitive() && jsonelement.getAsJsonPrimitive().isNumber()) {
            long i = jsonelement.getAsLong();
            if (i >= -2147483648L && i <= 4294967295L) {
               panellayoutcodec.b = (int)i;
            }
         }
      } catch (RuntimeException runtimeexception) {
      }

      try {
         JsonObject jsonobject1 = arg0.getAsJsonObject("panels");
         if (jsonobject1 != null && jsonobject1.size() <= 32) {
            for (Entry entry : jsonobject1.entrySet()) {
               try {
                  JsonObject jsonobject = ((JsonElement)entry.getValue()).getAsJsonObject();
                  if (jsonobject.get("x").getAsJsonPrimitive().isNumber() && jsonobject.get("y").getAsJsonPrimitive().isNumber()) {
                     double d0 = jsonobject.get("x").getAsDouble();
                     double PDoubleOps = jsonobject.get("y").getAsDouble();
                     if (d0 == Math.rint(d0) && PDoubleOps == Math.rint(PDoubleOps)) {
                        int j = jsonobject.has("open") && !ProfileCodec.SAsBoolean(jsonobject.get("open")) ? 0 : 1;
                        panellayoutcodec.VAsVoid((String)entry.getKey(), new PanelLayoutCodec.Type_e((int)d0, (int)PDoubleOps, j != 0));
                     }
                  }
               } catch (RuntimeException runtimeexception2) {
               }
            }
         }
      } catch (RuntimeException runtimeexception3) {
      }

      return panellayoutcodec;
   }

   public record Type_e(int x, int y, boolean open) {
   }
}
