package com.larpclient;

import com.google.gson.JsonObject;
import java.util.UUID;
import net.minecraft.class_1011;
import net.minecraft.class_2960;

public final class TextureOverrideHelper {
   public static TextureOverrideHelper.Type_i J;

   public static TextureOverrideHelper.Type_i EAsNq_Type_i(UUID arg0, UUID arg1) {
      return arg1.equals(arg0) ? J : null;
   }

   public static TextureOverrideHelper.Type_i aAsNq_Type_i(String arg0, AppearanceCodec arg1, class_1011 arg2, class_1011 arg3) {
      return new TextureOverrideHelper.Type_i(
         SkinImageValidation.JAsIdentifier(arg0 + "/skin", arg2),
         SkinImageValidation.JAsIdentifier(arg0 + "/cape", arg3),
         arg1.slim(),
         arg1.hideCape(),
         arg1.name(),
         arg1.cosmetics()
      );
   }

   public static void DAsVoid() {
      if (J != null) {
         J.close();
      }

      J = null;
   }

   private TextureOverrideHelper() {
   }

   public record Type_i(class_2960 skin, class_2960 cape, boolean slim, boolean hideCape, String name, JsonObject cosmetics) {
      void close() {
         SkinImageValidation.XAsVoid(this.skin);
         SkinImageValidation.XAsVoid(this.cape);
      }
   }
}
