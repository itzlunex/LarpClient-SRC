package lol.lunexsolutions;

import com.mojang.blaze3d.shaders.ShaderType;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import org.lwjgl.opengl.GL31C;

public final class SodiumTerrainMaterialBridge {
   static final class_2960 B = class_2960.method_60655("lunexsolutions", "shaders/temple/sodium_terrain.vsh");
   static final class_2960 J = class_2960.method_60655("lunexsolutions", "shaders/temple/sodium_terrain.fsh");
   static final String i = "blocks/block_layer_opaque";
   static final int a = 30;
   private static final Pattern f = Pattern.compile("\\bvoid\\s+main\\s*\\(\\s*(?:void\\s*)?\\)");
   private static final Pattern P = Pattern.compile("fragColor\\s*=\\s*_linearFog\\(\\s*color\\s*,");
   private static final Pattern W = Pattern.compile("(?m)^\\s*#moj_import\\s*<lunexsolutions:([^>]+)>\\s*$");
   private static final List<String> b = List.of(
      "_vert_position",
      "u_RegionOffset",
      "_get_draw_translation",
      "_draw_id",
      "_vert_tex_light_coord",
      "_vert_color",
      "u_LightTex",
      "v_Color",
      "u_ProjectionMatrix",
      "u_ModelViewMatrix"
   );
   private static final List<String> E = List.of("v_Color", "u_FogColor", "u_RenderFog", "fragColor");
   private static final int m = 600;
   private static final IdentityHashMap<Object, Map<Object, Object>> S = new IdentityHashMap<>();
   private static final Object x = new Object();
   private static Method D;
   private static Method w;
   private static String j;
   private static String e;
   private static boolean c;
   private static boolean s;
   private static boolean O;
   private static int r;
   private static int K;
   private static volatile boolean A;
   private static volatile boolean M;

   static boolean uAsBoolean() {
      return !FabricLoader.getInstance().isModLoaded("iris") && uAsString().startsWith("0.8.");
   }

   static String uAsString() {
      return FabricLoader.getInstance().getModContainer("sodium").map(arg0 -> arg0.getMetadata().getVersion().getFriendlyString()).orElse("");
   }

   static void zAsVoid() {
      s = true;
   }

   static boolean iAsBoolean() {
      return !s && r >= 600;
   }

   static boolean qAsBoolean() {
      return O;
   }

   static boolean jAsBoolean() {
      return M;
   }

   static boolean gAsBoolean() {
      return !A && K >= 600;
   }

   static void EAsVoid(boolean arg0) {
      if (!s && ++r == 600) {
         ClientLog.oAsVoid(
            "TerrainMaterials", "Sodium {} drew no terrain through the terrain material hook in {} frames; keeping Sodium output", uAsString(), 600
         );
      }

      if (arg0 && !A && ++K == 600) {
         ClientLog.oAsVoid(
            "TerrainMaterials", "Sodium {} built no chunk mesh through the Snow Ground hook in {} frames; Snow Ground keeps Sodium output", uAsString(), 600
         );
      }
   }

   public static Object JAsObject(Object arg0, Object arg1) {
      zAsVoid();
      if (!O && WetReflectionEffect.iAsBoolean()) {
         try {
            Map map = S.computeIfAbsent(arg0, var0x -> new HashMap<>());
            Object object = map.get(arg1);
            if (object == x) {
               return null;
            } else {
               if (object == null) {
                  if (TAsBoolean(arg1)) {
                     map.put(arg1, x);
                     return null;
                  }

                  object = OAsObject(arg0, arg1);
                  map.put(arg1, object);
                  ClientLog.GenericVoidOps("TerrainMaterials", "Wet Ground and Snow Ground draw Sodium {} pass {} through their variant program", uAsString(), arg1);
               }

               GL31C.glBindBufferBase(35345, 30, WetReflectionEffect.gAsInt());
               return object;
            }
         } catch (IOException | RuntimeException | ReflectiveOperationException reflectiveoperationexception) {
            O = true;
            ClientLog.lAsVoid(
               "TerrainMaterials", "stage=sodium-variant; Wet Ground and Snow Ground keep Sodium output until resource reload", reflectiveoperationexception
            );
            WetReflectionEffect.Obf_863015af();
            return null;
         }
      } else {
         return null;
      }
   }

   public static void uAsVoid(Object arg0) {
      if (!M && TerrainMaterialClassifier.jAsBoolean()) {
         try {
            for (Object object : (Object[])SodiumTerrainMaterialBridge.Type_u.N.get(arg0)) {
               SodiumTerrainMaterialBridge.Type_u.R
                  .setInt(
                     object,
                     TerrainMaterialClassifier.OAsInt(
                        SodiumTerrainMaterialBridge.Type_u.R.getInt(object),
                        SodiumTerrainMaterialBridge.Type_u.Z.getFloat(object),
                        SodiumTerrainMaterialBridge.Type_u.C.getFloat(object),
                        SodiumTerrainMaterialBridge.Type_u.Q.getFloat(object)
                     )
                  );
            }

            if (!A) {
               ChunkRegionHelper();
            }
         } catch (RuntimeException | LinkageError | ReflectiveOperationException reflectiveoperationexception) {
            sAsVoid(reflectiveoperationexception);
         }
      }
   }

   private static synchronized void ChunkRegionHelper() {
      if (!A) {
         A = true;
         ClientLog.GenericVoidOps("TerrainMaterials", "Snow Ground tags Sodium {} chunk meshes; relief follows block corners without subdivision", uAsString());
      }
   }

   private static synchronized void sAsVoid(Throwable arg0) {
      if (!M) {
         M = true;
         ClientLog.lAsVoid("TerrainMaterials", "stage=sodium-snow-mesh; Snow Ground keeps Sodium output until resource reload", arg0);
         class_310 class_310 = net.minecraft.class_310.method_1551();
         if (class_310 != null) {
            class_310.execute(WetReflectionEffect::Obf_863015af);
         }
      }
   }

   public static String mAsString(class_2960 arg0, String arg1) {
      if (!c || arg1 == null || !arg0.method_12836().equals("sodium")) {
         return arg1;
      } else if (arg0.method_12832().equals("blocks/block_layer_opaque.vsh")) {
         return EAsString(arg1, j, ShaderType.VERTEX);
      } else {
         return arg0.method_12832().equals("blocks/block_layer_opaque.fsh") ? EAsString(arg1, e, ShaderType.FRAGMENT) : arg1;
      }
   }

   public static void fAsVoid(Object arg0) {
      Map map = S.remove(arg0);
      if (map != null) {
         EAsVoid(map);
      }
   }

   static void hAsVoid() {
      for (Map map : S.values()) {
         EAsVoid(map);
      }

      S.clear();
      e = null;
      j = null;
      M = false;
      O = false;
   }

   public static String EAsString(String arg0, String arg1, ShaderType arg2) {
      for (String s : arg2 == ShaderType.VERTEX ? b : E) {
         if (!arg0.contains(s)) {
            throw new IllegalStateException("Sodium " + arg2.getName() + " chunk shader no longer provides " + s);
         }
      }

      Matcher matcher1 = f.matcher(arg0);
      if (!matcher1.find()) {
         throw new IllegalStateException("Sodium " + arg2.getName() + " chunk shader has no main()");
      } else {
         int j = matcher1.start();
         int i = matcher1.end();
         if (matcher1.find()) {
            throw new IllegalStateException("Sodium " + arg2.getName() + " chunk shader has more than one main()");
         } else {
            String s1 = arg0.substring(0, j) + arg1 + "\nvoid lunex_sodium_main()" + arg0.substring(i);
            if (arg2 == ShaderType.VERTEX) {
               return s1;
            } else {
               Matcher matcher = P.matcher(s1);
               if (!matcher.find()) {
                  throw new IllegalStateException("Sodium fragment chunk shader no longer fogs color through _linearFog");
               } else {
                  j = matcher.start();
                  i = matcher.end();
                  if (matcher.find()) {
                     throw new IllegalStateException("Sodium fragment chunk shader fogs color more than once");
                  } else {
                     return s1.substring(0, j) + "fragColor = _linearFog(lunex_terrain(color)," + s1.substring(i);
                  }
               }
            }
         }
      }
   }

   public static String dAsString(String arg0, Function<String, String> arg1) {
      Matcher matcher = StartupPresentation.matcher(arg0);
      StringBuilder stringbuilder = new StringBuilder();

      while (matcher.find()) {
         String s = arg1.apply(matcher.group(1));
         if (s == null) {
            throw new IllegalStateException("Missing lunex shader include " + matcher.group(1));
         }

         if (StartupPresentation.matcher(s).find()) {
            throw new IllegalStateException("Nested lunex shader include in " + matcher.group(1));
         }

         matcher.appendReplacement(stringbuilder, Matcher.quoteReplacement(s));
      }

      matcher.appendTail(stringbuilder);
      return stringbuilder.toString();
   }

   private static Object OAsObject(Object arg0, Object arg1) throws ReflectiveOperationException, IOException {
      if (j == null || e == null) {
         j = dAsString(gAsString(B), SodiumTerrainMaterialBridge::AAsString);
         e = dAsString(gAsString(J), SodiumTerrainMaterialBridge::AAsString);
      }

      Method method = dAsMethod(arg0.getClass(), "createShader", 2);
      c = true;

      Object object;
      try {
         object = method.invoke(arg0, "blocks/block_layer_opaque", arg1);
      } catch (InvocationTargetException invocationtargetexception) {
         throw invocationtargetexception.getCause() instanceof RuntimeException runtimeexception
            ? runtimeexception
            : new IllegalStateException(invocationtargetexception.getCause());
      } finally {
         c = false;
      }

      Object object1 = object.getClass().getMethod("bindUniformBlockOptional", String.class, int.class).invoke(object, "LunexMaterial", 30);
      if (object1 == null) {
         UAsVoid(object);
         throw new IllegalStateException("Sodium terrain material variant lost its LunexMaterial block");
      } else {
         return object;
      }
   }

   private static boolean TAsBoolean(Object arg0) throws ReflectiveOperationException {
      if (D == null) {
         D = arg0.getClass().getMethod("pass");
      }

      Object object = PetParticleEmitter.invoke(arg0);
      if (w == null) {
         w = object.getClass().getMethod("isTranslucent");
      }

      return (Boolean)StartupPresentation.invoke(object);
   }

   private static void EAsVoid(Map<Object, Object> arg0) {
      for (Object object : arg0.values()) {
         if (object != x) {
            try {
               UAsVoid(object);
            } catch (RuntimeException | ReflectiveOperationException reflectiveoperationexception) {
               ClientLog.oAsVoid("TerrainMaterials", "Sodium terrain material variant release failed: {}", reflectiveoperationexception.toString());
            }
         }
      }

      arg0.clear();
   }

   private static void UAsVoid(Object arg0) throws ReflectiveOperationException {
      arg0.getClass().getMethod("delete").invoke(arg0);
   }

   private static Method dAsMethod(Class<?> arg0, String arg1, int arg2) throws NoSuchMethodException {
      for (Class oclass = arg0; oclass != null; oclass = oclass.getSuperclass()) {
         for (Method method : oclass.getDeclaredMethods()) {
            if (method.getName().equals(arg1) && method.getParameterCount() == arg2) {
               method.setAccessible(true);
               return method;
            }
         }
      }

      throw new NoSuchMethodException(arg0.getName() + "." + arg1);
   }

   private static String AAsString(String arg0) {
      try {
         return gAsString(class_2960.method_60655("lunexsolutions", "shaders/include/" + arg0));
      } catch (IOException ioexception) {
         return null;
      }
   }

   private static String gAsString(class_2960 arg0) throws IOException {
      String sx;
      try (InputStream inputstream = class_310.method_1551().method_1478().open(arg0)) {
         sx = new String(inputstream.readAllBytes(), StandardCharsets.UTF_8);
      }

      return sx;
   }

   private SodiumTerrainMaterialBridge() {
   }

   private static final class Type_u {
      static final String X = "net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderer";
      static final String I = "net.caffeinemc.mods.sodium.client.render.chunk.vertex.format.ChunkVertexEncoder$Vertex";
      static final Field N;
      static final Field Z;
      static final Field C;
      static final Field Q;
      static final Field R;

      private static Field QAsField(Class<?> arg0, String arg1, Class<?> arg2) throws NoSuchFieldException {
         Field field = arg0.getField(arg1);
         if (field.getType() != arg2) {
            throw new NoSuchFieldException(arg0.getName() + "." + arg1 + " is no longer " + arg2);
         } else {
            return field;
         }
      }

      static {
         try {
            ClassLoader classloader = SodiumTerrainMaterialBridge.class.getClassLoader();
            Class oclass = Class.forName("net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderer", false, classloader);
            Class oclass1 = Class.forName("net.caffeinemc.mods.sodium.client.render.chunk.vertex.format.ChunkVertexEncoder$Vertex", false, classloader);
            N = oclass.getDeclaredField("vertices");
            if (Aura.getType() != oclass1.arrayType()) {
               throw new NoSuchFieldException(
                  "net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderer.vertices is no longer a vertex array"
               );
            } else {
               Aura.setAccessible(true);
               Z = QAsField(oclass1, "x", float.class);
               C = QAsField(oclass1, "y", float.class);
               Q = QAsField(oclass1, "z", float.class);
               R = QAsField(oclass1, "color", int.class);
            }
         } catch (ReflectiveOperationException reflectiveoperationexception) {
            throw new ExceptionInInitializerError(reflectiveoperationexception);
         }
      }
   }
}
