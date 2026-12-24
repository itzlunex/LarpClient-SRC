package com.larpclient;

import com.mojang.blaze3d.textures.GpuTexture;
import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.stream.Collectors;

public final class AlphaColorHelper {
   private static final Set<GpuTexture> J = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap<>()));
   private static final Set<String> G = Arrays.stream(TextDrawing.Type_x.values())
      .filter(arg0 -> arg0 != TextDrawing.Type_x.HUD)
      .map(arg0 -> arg0.name().toLowerCase(Locale.ROOT))
      .collect(Collectors.toUnmodifiableSet());

   private AlphaColorHelper() {
   }

   public static boolean AAsBoolean(GpuTexture arg0, String arg1, boolean arg2) {
      if (!tAsBoolean(arg1, arg2)) {
         return false;
      } else {
         J.add(arg0);
         return true;
      }
   }

   public static boolean XAsBoolean(GpuTexture arg0) {
      return J.contains(arg0);
   }

   public static boolean tAsBoolean(String arg0, boolean arg1) {
      if (!arg1 && arg0 != null && arg0.startsWith("lunexsolutions:")) {
         int i = arg0.indexOf(47);
         return i > 0 && G.contains(arg0.substring("lunexsolutions:".length(), i));
      } else {
         return false;
      }
   }
}
