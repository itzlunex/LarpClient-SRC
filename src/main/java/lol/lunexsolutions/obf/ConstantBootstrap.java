package lol.lunexsolutions.obf;

import java.lang.invoke.MethodHandles.Lookup;
import java.util.jar.JarFile;

public final class ConstantBootstrap {
   private ConstantBootstrap() {
   }

   private static String m0() {
      return "MCowBQYDK2VwAyEArWjHusXwRacOd8MTDBrSZ7jyqPezfhCqgR/px+YbGH0=";
   }

   public static void m1() {
   }

   static JarFile m2() throws Exception {
      return new JarFile(ReleaseArchiveVerifier.m0(ConstantBootstrap.class).toFile());
   }

   private static long m3(int arg0) {
      throw new IllegalStateException("Unresolved constant: " + arg0);
   }

   public static Object m4(Lookup arg0, String arg1, Class<?> arg2, int arg3, int arg4, String arg5) {
      if (arg0.hasFullPrivilegeAccess() && arg0.lookupClass().getName().equals(arg5)) {
         MethodBootstrap.m0(arg0, true);
         if (arg2 != String.class) {
            long l = m3(arg3);
            if (arg2 == int.class) {
               return (int)l;
            } else if (arg2 == long.class) {
               return l;
            } else if (arg2 == float.class) {
               return Float.intBitsToFloat((int)l);
            } else if (arg2 == double.class) {
               return Double.longBitsToDouble(l);
            } else {
               throw new BootstrapMethodError("Unsupported protected constant type: " + arg2);
            }
         } else {
            char[] achar = new char[arg4];

            for (int i = 0; i < arg4; i += 4) {
               long j = m3(arg3++);

               for (int k = 0; k < 4 && i + k < arg4; k++) {
                  achar[i + k] = (char)(j >>> k * 16);
               }
            }

            return new String(achar).intern();
         }
      } else {
         throw new BootstrapMethodError("Protected constant caller mismatch");
      }
   }
}
