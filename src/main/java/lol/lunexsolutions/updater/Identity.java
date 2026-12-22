package lol.lunexsolutions.updater;

import java.io.IOException;
import java.util.Set;

public record Identity(String product, String edition, String minecraft, String loader, String channel, String flavor, String version, String buildId) {
   public Identity(String product, String edition, String minecraft, String loader, String channel, String flavor, String version, String buildId) {
      for (String s : new String[]{product, edition, minecraft, loader, channel, flavor, buildId}) {
         if (s == null || !StrictJson.IDENTIFIER.matcher(s).matches()) {
            throw new IllegalArgumentException("Invalid build identity");
         }
      }

      if (!product.equals("lunexsolutions")
         || !Set.of("full", "legit").contains(edition)
         || !loader.equals("fabric")
         || !Set.of("stable", "beta", "experimental").contains(channel)
         || !Set.of("plain", "protected").contains(flavor)) {
         throw new IllegalArgumentException("Unsupported build identity");
      } else if (version != null && !version.isBlank() && version.length() <= 128 && !version.chars().anyMatch(arg0 -> arg0 < 33 || arg0 > 126)) {
         this.product = product;
         this.edition = edition;
         this.minecraft = minecraft;
         this.loader = loader;
         this.channel = channel;
         this.flavor = flavor;
         this.version = version;
         this.buildId = buildId;
      } else {
         throw new IllegalArgumentException("Invalid build version");
      }
   }

   public boolean sameStream(Identity arg1) {
      return arg1 != null
         && this.product.equals(arg1.product)
         && this.edition.equals(arg1.edition)
         && this.minecraft.equals(arg1.minecraft)
         && this.loader.equals(arg1.loader)
         && this.channel.equals(arg1.channel)
         && this.flavor.equals(arg1.flavor);
   }

   static Identity checked(String arg0, String arg1, String arg2, String arg3, String arg4, String arg5, String arg6, String arg7) throws IOException {
      try {
         return new Identity(arg0, arg1, arg2, arg3, arg4, arg5, arg6, arg7);
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new IOException("Invalid artifact identity", illegalargumentexception);
      }
   }
}
