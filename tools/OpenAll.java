import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import java.io.*;
import java.util.jar.*;

public final class OpenAll {
    public static void main(String[] args) throws Exception {
        if (args.length != 2) { System.err.println("usage: OpenAll <in.jar> <out.jar>"); System.exit(1); }
        int widened = 0;
        try (JarInputStream jin = new JarInputStream(new FileInputStream(args[0]));
             JarOutputStream jout = new JarOutputStream(new FileOutputStream(args[1]))) {
            JarEntry e;
            while ((e = jin.getNextJarEntry()) != null) {
                String n = e.getName();
                byte[] data = jin.readAllBytes();
                if (n.endsWith(".class") && n.startsWith("net/minecraft/")) {
                    ClassReader cr = new ClassReader(data);
                    ClassNode cn = new ClassNode();
                    cr.accept(cn, 0);
                    cn.access = openClassAccess(cn.access);
                    if (cn.innerClasses != null)
                        for (InnerClassNode ic : cn.innerClasses) ic.access = openClassAccess(ic.access);
                    if (cn.fields != null)
                        for (FieldNode f : cn.fields) f.access = openFieldAccess(f.access);
                    if (cn.methods != null)
                        for (MethodNode m : cn.methods) {
                            if (m.name.equals("<init>")) m.access = openCtorAccess(m.access);
                            else if (!m.name.equals("<clinit>")) m.access = openMemberAccess(m.access);
                        }
                    ClassWriter cw = new ClassWriter(0);
                    cn.accept(cw);
                    data = cw.toByteArray();
                    widened++;
                }
                jout.putNextEntry(new JarEntry(n));
                jout.write(data);
                jout.closeEntry();
            }
        }
        System.out.println("widened=" + widened);
    }

    // classes: open everything to public; drop final.
    static int openClassAccess(int a) {
        a &= ~(Opcodes.ACC_PRIVATE | Opcodes.ACC_PROTECTED);
        a &= ~Opcodes.ACC_FINAL;
        a |= Opcodes.ACC_PUBLIC;
        return a;
    }

    // fields: open everything to public; drop final.
    // fields have no overrides so this is safe.
    static int openFieldAccess(int a) {
        a &= ~(Opcodes.ACC_PRIVATE | Opcodes.ACC_PROTECTED);
        a &= ~Opcodes.ACC_FINAL;
        a |= Opcodes.ACC_PUBLIC;
        return a;
    }

    // methods: open everything to public; drop final.
    // subclass overrides that are weaker (protected) need to be bumped
    // in source — handled by the sidecar override-fix pass.
    static int openMemberAccess(int a) {
        a &= ~(Opcodes.ACC_PRIVATE | Opcodes.ACC_PROTECTED);
        a &= ~Opcodes.ACC_FINAL;
        a |= Opcodes.ACC_PUBLIC;
        return a;
    }

    // ctors: open everything to public; ctors never have overrides.
    static int openCtorAccess(int a) {
        a &= ~(Opcodes.ACC_PRIVATE | Opcodes.ACC_PROTECTED);
        a |= Opcodes.ACC_PUBLIC;
        return a;
    }
}
