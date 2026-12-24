package com.larpclient.module;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.class_1657;
import net.minecraft.class_239;
import net.minecraft.class_2561;
import net.minecraft.class_3966;
import org.lwjgl.glfw.GLFW;

public class MCFriend extends Module {
   private final Set<String> Q = new HashSet<>();
   private boolean x = false;

   public MCFriend() {
      super("MCFriend", "Add friends with middle click", Category.PLAYER, -1);
   }

   @Override
   public void onTick() {
      if (true && this.isInGame()) {
         long i = mc.method_22683().method_4490();
         int j = ((GLFW.glfwGetMouseButton(i, 2)) != (1) ? 1 : 0) == 0 ? 1 : 0;
         if (j != 0 && !this.x && mc.field_1755 == null) {
            class_239 class_239 = mc.field_1765;
            if (((class_239 instanceof class_3966) ? 0 : 1) == 0) {
               class_3966 class_3966 = (class_3966)class_239;
               if (class_3966.method_17782() instanceof class_1657 class_1657) {
                  String s = class_1657.method_5477().getString();
                  if (this.Q.contains(s)) {
                     this.Q.remove(s);
                     mc.field_1724.method_7353(class_2561.method_43470("§8[§d§lLunex§8] §cRemoved friend: §f" + s), true);
                  } else {
                     this.Q.add(s);
                     mc.field_1724.method_7353(class_2561.method_43470("§8[§d§lLunex§8] §aAdded friend: §f" + s), true);
                  }
               }
            }
         }

         this.x = j != 0;
      }
   }

   public boolean SAsBoolean(String arg1) {
      return this.Q.contains(arg1);
   }

   public Set<String> DAsSet() {
      return this.Q;
   }
}
