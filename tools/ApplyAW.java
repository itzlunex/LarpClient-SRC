import net.fabricmc.accesswidener.AccessWidener;
import net.fabricmc.accesswidener.AccessWidenerReader;
import net.fabricmc.accesswidener.AccessWidenerClassVisitor;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.jar.JarEntry;
import java.util.jar.JarInputStream;
import java.util.jar.JarOutputStream;

public final class ApplyAW {
    public static void main(String[] args) throws Exception {
        if (args.length != 3) {
            System.err.println("usage: ApplyAW <in.jar> <aw.file> <out.jar>");
            System.exit(1);
        }
        String inJar = args[0], awFile = args[1], outJar = args[2];
        AccessWidener aw = new AccessWidener();
        try (BufferedReader r = new BufferedReader(new InputStreamReader(
                new FileInputStream(awFile), StandardCharsets.UTF_8))) {
            new AccessWidenerReader(aw).read(r);
        }
        System.out.println("aw targets=" + aw.getTargets().size());
        for (String t : aw.getTargets()) { System.out.println("  target: " + t); break; }
        int transformed = 0, copied = 0;
        try (JarInputStream jin = new JarInputStream(new FileInputStream(inJar));
             JarOutputStream jout = new JarOutputStream(new FileOutputStream(outJar))) {
            JarEntry e;
            while ((e = jin.getNextJarEntry()) != null) {
                String name = e.getName();
                byte[] data = jin.readAllBytes();
                if (name.endsWith(".class")) {
                    String className = name.substring(0, name.length() - 6).replace('/', '.');
                    if (aw.getTargets().contains(className)) {
                        ClassReader cr = new ClassReader(data);
                        ClassWriter cw = new ClassWriter(0);
                        cr.accept(AccessWidenerClassVisitor.createClassVisitor(
                                org.objectweb.asm.Opcodes.ASM9, cw, aw), 0);
                        data = cw.toByteArray();
                        transformed++;
                    } else {
                        copied++;
                    }
                }
                JarEntry ne = new JarEntry(name);
                jout.putNextEntry(ne);
                jout.write(data);
                jout.closeEntry();
            }
        }
        System.out.println("transformed=" + transformed + " copied=" + copied);
    }
}
