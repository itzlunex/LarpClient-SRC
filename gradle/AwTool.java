import org.objectweb.asm.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.jar.*;

public class AwTool {
    public static void main(String[] args) throws Exception {
        Path awPath = Path.of(args[0]);
        Path inJar = Path.of(args[1]);
        Path outJar = Path.of(args[2]);

        Set<String> publicClasses = new HashSet<>();
        Set<String> outerWithInnerWidening = new HashSet<>();
        Map<String, Set<String>> publicFields = new HashMap<>();
        Map<String, Set<String>> mutableFields = new HashMap<>();
        Map<String, Set<String>> publicMethods = new HashMap<>();

        // Additional MC classes/members accessed by decompiled source
        publicClasses.add("net/minecraft/class_332$class_8214");
        publicMethods.computeIfAbsent("net/minecraft/class_332$class_8214", k -> new HashSet<>()).add("method_70863:()Lnet/minecraft/class_8030;");
        publicFields.computeIfAbsent("net/minecraft/class_332", k -> new HashSet<>()).add("field_44659");
        publicFields.computeIfAbsent("net/minecraft/class_332", k -> new HashSet<>()).add("field_59826");
        publicFields.computeIfAbsent("net/minecraft/class_10799", k -> new HashSet<>()).add("field_56860");
        publicFields.computeIfAbsent("net/minecraft/class_10799", k -> new HashSet<>()).add("field_56863");
        publicFields.computeIfAbsent("net/minecraft/class_10799", k -> new HashSet<>()).add("field_56864");
        publicMethods.computeIfAbsent("net/minecraft/class_1921", k -> new HashSet<>()).add("method_75940:(Ljava/lang/String;Lnet/minecraft/class_12247;)Lnet/minecraft/class_1921;");
        publicClasses.add("net/minecraft/class_8679$class_762");

        for (String raw : Files.readAllLines(awPath)) {
            String line = raw.trim();
            if (line.isEmpty() || line.startsWith("#") || line.startsWith("accessWidener")) continue;
            String[] p = line.split("\\s+");
            if (p.length < 3) continue;
            String action = p[0], kind = p[1], owner = p[2];
            if ("class".equals(kind)) {
                publicClasses.add(owner);
            } else if ("field".equals(kind) && p.length >= 4) {
                String key = p[3];
                if ("accessible".equals(action)) {
                    publicFields.computeIfAbsent(owner, k -> new HashSet<>()).add(key);
                } else if ("mutable".equals(action)) {
                    mutableFields.computeIfAbsent(owner, k -> new HashSet<>()).add(key);
                }
            } else if ("method".equals(kind) && p.length >= 5) {
                String key = p[3] + ":" + p[4];
                if ("accessible".equals(action)) {
                    publicMethods.computeIfAbsent(owner, k -> new HashSet<>()).add(key);
                }
            }
        }

        for (String c : publicClasses) {
            int idx = c.lastIndexOf('$');
            if (idx > 0) {
                outerWithInnerWidening.add(c.substring(0, idx));
            }
        }

        Files.createDirectories(outJar.getParent());
        try (JarFile jf = new JarFile(inJar.toFile());
             JarOutputStream jos = new JarOutputStream(Files.newOutputStream(outJar))) {
            Enumeration<JarEntry> entries = jf.entries();
            while (entries.hasMoreElements()) {
                JarEntry e = entries.nextElement();
                if (e.isDirectory()) continue;
                jos.putNextEntry(new JarEntry(e.getName()));
                byte[] bytes = jf.getInputStream(e).readAllBytes();
                if (e.getName().endsWith(".class")) {
                    String internal = e.getName().substring(0, e.getName().length() - 6);
                    boolean needsClass = publicClasses.contains(internal);
                    boolean needsInner = outerWithInnerWidening.contains(internal);
                    boolean isRenderState = "net/minecraft/class_11658".equals(internal) || "net/minecraft/class_10017".equals(internal);
                    Set<String> pf = publicFields.get(internal);
                    Set<String> mf = mutableFields.get(internal);
                    Set<String> pm = publicMethods.get(internal);
                    if (needsClass || needsInner || isRenderState || pf != null || mf != null || pm != null) {
                        ClassReader cr = new ClassReader(bytes);
                        ClassWriter cw = new ClassWriter(0);
                        ClassVisitor cv = new ClassVisitor(Opcodes.ASM9, cw) {
                            @Override
                            public void visit(int version, int access, String name, String sig, String superName, String[] ifaces) {
                                if (needsClass) access = (access & ~(Opcodes.ACC_PRIVATE | Opcodes.ACC_PROTECTED | Opcodes.ACC_FINAL)) | Opcodes.ACC_PUBLIC;
                                if (isRenderState) {
                                    String extra = "net/fabricmc/fabric/api/client/rendering/v1/FabricRenderState";
                                    List<String> list = ifaces == null ? new ArrayList<>() : new ArrayList<>(Arrays.asList(ifaces));
                                    if (!list.contains(extra)) list.add(extra);
                                    ifaces = list.toArray(new String[0]);
                                    sig = null;
                                }
                                super.visit(version, access, name, sig, superName, ifaces);
                            }
                            @Override
                            public void visitInnerClass(String name, String outerName, String innerName, int access) {
                                if (publicClasses.contains(name)) {
                                    access = (access & ~(Opcodes.ACC_PRIVATE | Opcodes.ACC_PROTECTED | Opcodes.ACC_FINAL)) | Opcodes.ACC_PUBLIC;
                                }
                                super.visitInnerClass(name, outerName, innerName, access);
                            }
                            @Override
                            public FieldVisitor visitField(int access, String name, String desc, String sig, Object val) {
                                if (pf != null && pf.contains(name)) {
                                    access = (access & ~(Opcodes.ACC_PRIVATE | Opcodes.ACC_PROTECTED)) | Opcodes.ACC_PUBLIC;
                                }
                                if (mf != null && mf.contains(name)) {
                                    access &= ~Opcodes.ACC_FINAL;
                                }
                                return super.visitField(access, name, desc, sig, val);
                            }
                            @Override
                            public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] ex) {
                                if (pm != null && pm.contains(name + ":" + desc)) {
                                    access = (access & ~(Opcodes.ACC_PRIVATE | Opcodes.ACC_PROTECTED | Opcodes.ACC_FINAL)) | Opcodes.ACC_PUBLIC;
                                }
                                return super.visitMethod(access, name, desc, sig, ex);
                            }
                        };
                        cr.accept(cv, 0);
                        bytes = cw.toByteArray();
                    }
                }
                jos.write(bytes);
                jos.closeEntry();
            }
        }
        System.out.println("Widened jar written to " + outJar);
    }
}
