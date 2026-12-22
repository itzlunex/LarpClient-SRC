package lol.lunexsolutions;

import java.io.IOException;
import java.io.InputStream;
import java.util.EnumMap;
import java.util.Map.Entry;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_2960;
import net.minecraft.class_310;

public final class KnifeAssets {
   private static final String o = "/assets/lunexsolutions/knives/";
   static final String[] Y = new String[]{"galaxy_clouds", "galaxy_glow", "galaxy_stars"};
   private static final EnumMap<KnifeType, KnifeMesh> e = new EnumMap<>(KnifeType.class);
   private static boolean A;
   private static KnifeMesh S;

   public static class_2960 nAsIdentifier(KnifeType arg0) {
      return class_2960.method_60655("lunexsolutions", "dynamic/knife_" + arg0.q);
   }

   public static class_2960 kAsIdentifier(int arg0) {
      return class_2960.method_60655("lunexsolutions", "dynamic/knife_" + Y[arg0]);
   }

   public static KnifeMesh lAsDe(KnifeType arg0) {
      return A ? PetAnimationController.get(arg0) : null;
   }

   public static KnifeMesh RAsDe(KnifeType arg0, boolean arg1) {
      return A && arg0 == KnifeType.WATCH && arg1 ? S : lAsDe(arg0);
   }

   public static void LAsVoid() {
      A = false;
      PetAnimationController.clear();
      S = null;

      for (KnifeType knifetype : KnifeType.values()) {
         try {
            PetAnimationController.put(knifetype, KnifeMesh.read(KnifeAssets.class.getResourceAsStream("/assets/lunexsolutions/knives/" + knifetype.q + ".bin")));
         } catch (IOException ioexception1) {
            ClientLog.lAsVoid("SwordModels", "Cannot load " + knifetype.q + "; retaining vanilla sword", ioexception1);
         }
      }

      try {
         S = KnifeMesh.read(KnifeAssets.class.getResourceAsStream("/assets/lunexsolutions/knives/dress_watch_slim.bin")).sharing(PetAnimationController.get(KnifeType.WATCH), "case");
      } catch (IOException ioexception) {
         PetAnimationController.remove(KnifeType.WATCH);
         ClientLog.lAsVoid("SwordModels", "Cannot load slim watch; retaining vanilla sword", ioexception);
      }

      try {
         for (int i = 0; i < Y.length; i++) {
            String s = Y[i];

            try (InputStream inputstream = KnifeAssets.class.getResourceAsStream("/assets/lunexsolutions/knives/" + s + ".png")) {
               if (inputstream == null) {
                  throw new IOException("Missing " + s + " texture");
               }

               class_1011 class_1011 = net.minecraft.class_1011.method_4309(inputstream);

               class_1043 class_1043;
               try {
                  class_1043 = new class_1043(() -> "AppearanceSync knife " + s, class_1011);
               } catch (RuntimeException runtimeexception2) {
                  class_1011.close();
                  throw runtimeexception2;
               }

               try {
                  class_310.method_1551().method_1531().method_4616(kAsIdentifier(i), class_1043);
               } catch (RuntimeException runtimeexception1) {
                  class_1043.close();
                  throw runtimeexception1;
               }
            }
         }

         ClientLog.XVoidOps("SwordModels", "Galaxy blade layers loaded: {}", String.join(", ", Y));
      } catch (RuntimeException | IOException ioexception3) {
         PetAnimationController.keySet().removeIf(arg0 -> !arg0.XAsBoolean());
         ClientLog.lAsVoid("SwordModels", "Cannot load the galaxy blade finish; using vanilla swords for coated knives", ioexception3);
      }

      for (KnifeType knifetype1 : KnifeType.values()) {
         try (InputStream inputstream1 = KnifeAssets.class.getResourceAsStream("/assets/lunexsolutions/knives/" + knifetype1.q + ".png")) {
            if (inputstream1 == null) {
               throw new IOException("Missing knife texture");
            }

            class_1011 class_1011 = net.minecraft.class_1011.method_4309(inputstream1);

            class_1043 class_1043;
            try {
               KnifeMesh knifemesh = PetAnimationController.get(knifetype1);
               if (knifemesh != null && !knifetype1.XAsBoolean()) {
                  PetAnimationController.put(knifetype1, knifemesh.shaded(class_1011.method_4307(), class_1011.method_4323(), class_1011::method_61940));
               }

               class_1043 = new class_1043(() -> "AppearanceSync " + knifetype1.q, class_1011);
            } catch (RuntimeException runtimeexception3) {
               class_1011.close();
               throw runtimeexception3;
            }

            try {
               class_310.method_1551().method_1531().method_4616(nAsIdentifier(knifetype1), class_1043);
            } catch (RuntimeException runtimeexception) {
               class_1043.close();
               throw runtimeexception;
            }
         } catch (RuntimeException | IOException ioexception2) {
            PetAnimationController.remove(knifetype1);
            ClientLog.lAsVoid("SwordModels", "Cannot load " + knifetype1.q + " texture; using vanilla sword", ioexception2);
         }
      }

      A = true;
      if (!PetAnimationController.containsKey(KnifeType.WATCH)) {
         S = null;
      }

      for (Entry entry : PetAnimationController.entrySet()) {
         if (!((KnifeType)entry.getKey()).XAsBoolean()) {
            int j = ((KnifeMesh)entry.getValue()).parts().stream().mapToInt(arg0 -> arg0.vertices().length / 8).sum();
            ClientLog.XVoidOps(
               "SwordModels",
               "{}: {} vertices, native palm fit Y={} Z={}, cached bevel shading",
               ((KnifeType)entry.getKey()).X,
               j,
               Switch2.mAsFloat((KnifeType)entry.getKey()),
               Switch2.SAsFloat((KnifeType)entry.getKey())
            );
         }
      }

      ClientLog.GenericVoidOps("SwordModels", "Loaded {} sword models and textures", PetAnimationController.size());
   }

   private KnifeAssets() {
   }
}
