package lol.lunexsolutions.obf;

import lol.lunexsolutions.ClientLog;
import java.io.DataInputStream;
import java.io.IOException;
import java.lang.StackWalker.Option;
import java.lang.StackWalker.StackFrame;
import java.lang.System.Logger.Level;
import java.lang.invoke.CallSite;
import java.lang.invoke.ConstantCallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.stream.Stream;

public final class MethodBootstrap {
   private static volatile Object[][] f0;
   private static final AtomicBoolean f1 = new AtomicBoolean();
   private static final StackWalker f2 = StackWalker.getInstance(Set.of(Option.RETAIN_CLASS_REFERENCE, Option.SHOW_HIDDEN_FRAMES), 16);

   private MethodBootstrap() {
   }

   static void m0(Lookup arg0, boolean arg1) {
      m0(arg0, arg1, null, null);
   }

   private static void m1(Lookup arg0, int arg1) throws Exception {
      Object[] aobject = m4()[arg1];
      m0(arg0, false, (String)aobject[1], (String)aobject[2]);
   }

   private static void m0(Lookup arg0, boolean arg1, String arg2, String arg3) {
      if (arg0 != null && arg0.hasFullPrivilegeAccess() && arg0.lookupClass().getClassLoader() == MethodBootstrap.class.getClassLoader()) {
         Class oclass = arg0.lookupClass();
         boolean flag = f2.walk(
            var4xx -> {
               Iterator iterator = var4xx.limit(64L).iterator();
               boolean flag1 = false;

               while (iterator.hasNext()) {
                  StackFrame stackframe = (StackFrame)iterator.next();
                  Class oclass1 = stackframe.getDeclaringClass();
                  if (oclass1.getClassLoader() == null && oclass1.getName().startsWith("java.lang.invoke.")) {
                     if (oclass1.getName().equals("java.lang.invoke.MethodHandleNatives") && stackframe.getMethodName().startsWith("link")) {
                        flag1 = true;
                     }
                  } else if (flag1) {
                     if (oclass1 == oclass) {
                        if (arg2 == null) {
                           return true;
                        }

                        String s = stackframe.getDescriptor();
                        return stackframe.getMethodName().equals(arg2)
                           && (s.equals(arg3) || ("(L" + oclass.getName().replace('.', '/') + ";" + s.substring(1)).equals(arg3));
                     }

                     return arg1
                        && oclass1.isHidden()
                        && oclass1.getClassLoader() == oclass.getClassLoader()
                        && oclass1.getNestHost() == oclass.getNestHost()
                        && oclass1.getName().startsWith(oclass.getName() + "$b");
                  }
               }

               return false;
            }
         );
         if (!flag) {
            throw new SecurityException("Protected decoding requires the owning JVM bootstrap");
         }
      } else {
         throw new SecurityException("Protected bootstrap caller mismatch");
      }
   }

   static boolean m2() {
      return f2.walk(
         arg0 -> {
            List list = arg0.skip(1L).limit(2L).toList();
            return list.size() == 2
               && ((StackFrame)list.get(0)).getDeclaringClass() == ConstantBootstrap.class
               && ((StackFrame)list.get(0)).getMethodName().equals("m3")
               && ((StackFrame)list.get(1)).getDeclaringClass() == ConstantBootstrap.class
               && ((StackFrame)list.get(1)).getMethodName().equals("m4");
         }
      );
   }

   private static MethodHandle m3(Lookup arg0, MethodType arg1, int arg2, byte[] arg3, byte[] arg4) {
      throw new IllegalStateException("Unresolved method body: " + arg2);
   }

   private static Object[][] m4() throws Exception {
      Object[][] aobject = f0;
      if (aobject != null) {
         return aobject;
      } else {
         synchronized (MethodBootstrap.class) {
            if (f0 != null) {
               return f0;
            } else {
               try (JarFile jarfile = ConstantBootstrap.m2()) {
                  JarEntry jarentry = jarfile.getJarEntry("larp/bodies.bin");
                  if (jarentry == null || jarentry.getSize() < 8L || jarentry.getSize() > 33554432L) {
                     throw new IOException("Protected implementation bundle missing or oversized");
                  }

                  try (DataInputStream datainputstream = new DataInputStream(jarfile.getInputStream(jarentry))) {
                     label122: {
                        if (datainputstream.readInt() != 1279415090) {
                           throw new IOException("Invalid protected implementation bundle");
                        }

                        int i = datainputstream.readInt();
                        if (i >= 1 && i <= 4096) {
                           aobject = new Object[i][];

                           for (int j = 0; j < i; j++) {
                              String s = datainputstream.readUTF();
                              String s1 = datainputstream.readUTF();
                              String s2 = datainputstream.readUTF();
                              if (s.isEmpty() || s1.isEmpty() || s1.startsWith("<") || s2.isEmpty() || s.length() + s1.length() + s2.length() > 4000) {
                                 throw new IOException("Invalid protected implementation identity");
                              }

                              int k = datainputstream.readInt();
                              if (k < 28 || k > 1048576) {
                                 throw new IOException("Invalid protected implementation size");
                              }

                              byte[] abyte = datainputstream.readNBytes(k);
                              if (abyte.length != k) {
                                 throw new IOException("Truncated protected implementation");
                              }

                              aobject[j] = new Object[]{s, s1, s2, abyte};
                           }

                           if (datainputstream.read() == -1) {
                              break label122;
                           }

                           throw new IOException("Trailing protected implementation data");
                        }

                        throw new IOException("Invalid protected implementation count");
                     }
                  }
               }

               f0 = aobject;
               return aobject;
            }
         }
      }
   }

   private static byte[] m5(String arg0, String arg1, String arg2, int arg3) {
      return String.join("\n", arg0, arg1, arg2, Integer.toString(arg3)).getBytes(StandardCharsets.UTF_8);
   }

   public static CallSite m6(Lookup arg0, String arg1, MethodType arg2, int arg3) throws Throwable {
      return m6(arg0, arg1, arg2, arg3, "");
   }

   public static CallSite m6(Lookup arg0, String arg1, MethodType arg2, int arg3, String arg4) throws Throwable {
      try {
         if (arg0.hasFullPrivilegeAccess() && arg0.lookupClass().getClassLoader() == MethodBootstrap.class.getClassLoader()) {
            Object[][] aobject = m4();
            if (arg3 >= 0 && arg3 < aobject.length) {
               Object[] aobject1 = aobject[arg3];
               String s1 = arg0.lookupClass().getName().replace('.', '/');
               if (s1.equals(aobject1[0]) && arg1.equals(aobject1[1]) && arg2.descriptorString().equals(aobject1[2])) {
                  ConstantBootstrap.m1();
                  ConstantCallSite constantcallsite = new ConstantCallSite(
                     m3(arg0, arg2, arg3, m5(s1, arg1, arg2.descriptorString(), arg3), (byte[])aobject1[3]).asFixedArity()
                  );
                  if (!arg4.isEmpty()) {
                     if (!arg4.equals("$larp$linked$" + arg3)) {
                        throw new IOException("Protected linkage field mismatch");
                     }

                     Field field = arg0.lookupClass().getDeclaredField(arg4);
                     if (field.getType() != boolean.class || !Modifier.isStatic(field.getModifiers())) {
                        throw new IOException("Protected linkage field type mismatch");
                     }

                     field.setAccessible(true);
                     field.setBoolean(null, true);
                  }

                  return constantcallsite;
               } else {
                  throw new IOException("Protected implementation identity mismatch");
               }
            } else {
               throw new IOException("Invalid protected implementation index");
            }
         } else {
            throw new IllegalAccessException("Protected implementation caller mismatch");
         }
      } catch (Throwable throwable2) {
         Throwable throwable = throwable2;
         if (f1.compareAndSet(false, true)) {
            String s = "Protected implementation link failed for "
               + arg0.lookupClass().getName()
               + "."
               + arg1
               + " at slot "
               + arg3
               + "; restart with an intact release archive and sign in again if activation is required";

            try {
               ClientLog.lAsVoid("Auth", s, throwable);
            } catch (Throwable throwable1) {
               System.getLogger("Larp/Protection").log(Level.WARNING, s, throwable2);
            }
         }

         throw throwable2;
      }
   }

   private static Lookup m7(Lookup arg0) throws IllegalAccessException {
      return MethodHandles.classData(arg0, "_", Lookup.class);
   }

   public static CallSite m8(Lookup arg0, String arg1, MethodType arg2, int arg3, String arg4, String arg5, String arg6) throws ReflectiveOperationException {
      arg3 &= 255;
      Lookup lookup = m7(arg0);
      ClassLoader classloader = lookup.lookupClass().getClassLoader();
      Class oclass = Class.forName(arg4.replace('/', '.'), false, classloader);
      MethodHandle methodhandle;
      if (arg3 >= 178 && arg3 <= 181) {
         Class oclass1 = MethodType.fromMethodDescriptorString("()" + arg6, classloader).returnType();

         methodhandle = switch (arg3) {
            case 178 -> lookup.findStaticGetter(oclass, arg5, oclass1);
            case 179 -> lookup.findStaticSetter(oclass, arg5, oclass1);
            case 180 -> lookup.findGetter(oclass, arg5, oclass1);
            default -> lookup.findSetter(oclass, arg5, oclass1);
         };
      } else {
         MethodType methodtype = MethodType.fromMethodDescriptorString(arg6, classloader);

         methodhandle = switch (arg3) {
            case 182, 185 -> lookup.findVirtual(oclass, arg5, methodtype);
            case 183 -> lookup.findSpecial(oclass, arg5, methodtype, lookup.lookupClass());
            case 184 -> lookup.findStatic(oclass, arg5, methodtype);
            default -> throw new IllegalArgumentException("Invalid protected member operation");
         };
      }

      return new ConstantCallSite(methodhandle.asFixedArity().asType(arg2));
   }

   public static CallSite m9(Lookup arg0, String arg1, MethodType arg2, MethodHandle arg3, Object... arg4) throws Throwable {
      ArrayList arraylist = new ArrayList();
      arraylist.add(m7(arg0));
      arraylist.add(arg1);
      arraylist.add(arg2);
      Collections.addAll(arraylist, arg4);
      return (CallSite)arg3.invokeWithArguments(arraylist);
   }

   public static Object ma(Lookup arg0, String arg1, Class<?> arg2, MethodHandle arg3, Object... arg4) throws Throwable {
      ArrayList arraylist = new ArrayList();
      arraylist.add(m7(arg0));
      arraylist.add(arg1);
      arraylist.add(arg2);
      Collections.addAll(arraylist, arg4);
      return arg3.invokeWithArguments(arraylist);
   }
}
