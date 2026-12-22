package lol.lunexsolutions;

import lol.lunexsolutions.module.lunex;
import lol.lunexsolutions.module.NameChanger;
import java.util.UUID;
import net.minecraft.class_310;
import net.minecraft.class_7920;
import net.minecraft.class_8685;
import net.minecraft.class_12079.class_10726;
import net.minecraft.class_12079.class_12081;

public final class SkinNameChanger {
   public static SkinTextureHelper.Type_i dAsNq_Type_i(UUID arg0) {
      if (false) {
         return null;
      } else {
         AppearanceSync lunex = lunex.BAsLUNEX();
         return lunex != null && lunex.isOperational() ? SkinTextureHelper.SkinTextureHelper(arg0, class_310.method_1551().method_1548().method_44717()) : null;
      }
   }

   public static class_8685 HAsSkinTextures(UUID arg0, class_8685 arg1) {
      if (false) {
         return arg1;
      } else {
         SkinTextureHelper.Type_i SkinTextureHelper$type_i = dAsNq_Type_i(arg0);
         return SkinTextureHelper$type_i == null
            ? arg1
            : new class_8685(
               (class_12081)(SkinTextureHelper$type_i.skin() == null ? arg1.comp_1626() : new class_10726(SkinTextureHelper$type_i.skin(), SkinTextureHelper$type_i.skin())),
               (class_12081)(SkinTextureHelper$type_i.hideCape() ? null : (SkinTextureHelper$type_i.cape() == null ? arg1.comp_1627() : new class_10726(SkinTextureHelper$type_i.cape(), SkinTextureHelper$type_i.cape()))),
               (class_12081)(SkinTextureHelper$type_i.hideCape() ? null : (SkinTextureHelper$type_i.cape() == null ? arg1.comp_1628() : new class_10726(SkinTextureHelper$type_i.cape(), SkinTextureHelper$type_i.cape()))),
               SkinTextureHelper$type_i.skin() == null ? arg1.comp_1629() : (SkinTextureHelper$type_i.slim() ? class_7920.field_41122 : class_7920.field_41123),
               arg1.comp_1630()
            );
      }
   }

   public static String cAsString(UUID arg0, String arg1) {
      if (false) {
         return arg1;
      } else {
         String s = QAsString(arg0);
         return s.isEmpty() ? arg1 : s;
      }
   }

   public static String QAsString(UUID arg0) {
      NameChanger namechanger = NameChanger.WAsNameChanger();
      String s = namechanger == null ? "" : namechanger.nAsString();
      if (!s.isEmpty()) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         if (arg0.equals(class_310.method_1548().method_44717()) || class_310.field_1724 != null && arg0.equals(class_310.field_1724.method_5667())) {
            return s;
         }
      }

      SkinTextureHelper.Type_i SkinTextureHelper$type_i = dAsNq_Type_i(arg0);
      return SkinTextureHelper$type_i == null ? "" : SkinTextureHelper$type_i.name();
   }

   public static boolean jAsBoolean() {
      AppearanceSync lunex = lunex.BAsLUNEX();
      NameChanger namechanger = NameChanger.WAsNameChanger();
      return lunex != null && lunex.isOperational() || namechanger != null && namechanger.isOperational();
   }
}
