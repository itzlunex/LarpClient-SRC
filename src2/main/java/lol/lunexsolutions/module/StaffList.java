package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.LunexSolutions;
import lol.lunexsolutions.NotificationHud;
import lol.lunexsolutions.lj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.regex.Pattern;
import net.minecraft.class_1934;
import net.minecraft.class_2561;
import net.minecraft.class_268;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_640;

public final class StaffList extends Module {
   public final BooleanSetting N = this.addSetting(new BooleanSetting("Player Heads", "Show staff player heads", true));
   public final BooleanSetting d = this.addSetting(new BooleanSetting("Alerts", "Notify when staff join, leave or go into Vanish", true));
   public final TextSetting S = this.addSetting(
      new TextSetting(
         "Staff Names", "Players who always count as staff, separated by commas or spaces. Needed for Vanish and for servers that hide staff ranks", ""
      )
   );
   private static final Pattern r = Pattern.compile("[.*]?[A-Za-z0-9_]{1,16}");
   private static volatile StaffList.Type_o f = new StaffList.Type_o("", Set.of());
   private final StaffList.Type_a Z = new StaffList.Type_a();
   private int k;

   public StaffList() {
      super("Staff List", "Show staff from server rank labels and your Staff Names list", Category.RENDER, -1);
      this.S.dAsE("Name1, Name2");
   }

   private static StaffList DAsStaffList() {
      LunexSolutions lunexsolutions = LunexSolutions.CAsLunexSolutions();
      return lunexsolutions == null ? null : lunexsolutions.mAsF().EAsModule(StaffList.class);
   }

   public static boolean yAsBoolean() {
      if (RecoveredRuntimeOperations.m2(95) != 230233654) {
         return false;
      } else {
         StaffList stafflist = DAsStaffList();
         return stafflist != null && stafflist.isOperational();
      }
   }

   public static boolean FAsBoolean() {
      StaffList stafflist = DAsStaffList();
      return stafflist == null || stafflist.N.getValue();
   }

   public static Set<String> zAsSet() {
      StaffList stafflist = DAsStaffList();
      String s = stafflist == null ? "" : stafflist.S.getValue();
      StaffList.Type_o stafflist$type_o = f;
      if (!stafflist$type_o.raw().equals(s)) {
         f = stafflist$type_o = new StaffList.Type_o(s, IAsSet(s));
      }

      return stafflist$type_o.lowerCase();
   }

   public static Set<String> IAsSet(String arg0) {
      LinkedHashSet linkedhashset = new LinkedHashSet();

      for (String s : arg0.split("[\\s,;]+")) {
         if (!s.isEmpty()) {
            linkedhashset.add(s.toLowerCase(Locale.ROOT));
         }
      }

      return Collections.unmodifiableSet(linkedhashset);
   }

   public static List<StaffList.Type_u> kAsList() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      ArrayList arraylist = new ArrayList();
      class_634 class_634 = class_310.method_1562();
      if (class_634 != null && class_310.field_1687 != null) {
         Set set = zAsSet();
         HashSet hashset = new HashSet();

         for (class_640 class_640 : class_634.method_2880()) {
            String s = class_640.method_2966().name();
            hashset.add(s.toLowerCase(Locale.ROOT));
            if (r.matcher(s).matches() && dAsBoolean(class_640, set)) {
               StaffList.Type_j stafflist$type_j = class_640.method_2958() == class_1934.field_9219
                  ? StaffList.Type_j.SPECTATOR
                  : (class_310.field_1687.method_18470(class_640.method_2966().id()) != null ? StaffList.Type_j.NEAR : StaffList.Type_j.ONLINE);
               arraylist.add(new StaffList.Type_u(s, class_640, stafflist$type_j));
            }
         }

         if (!set.isEmpty()) {
            for (class_268 class_268 : class_310.field_1687.method_8428().method_1159()) {
               for (String s2 : class_268.method_1204()) {
                  String s1 = s2.toLowerCase(Locale.ROOT);
                  if (set.contains(s1) && hashset.add(s1)) {
                     arraylist.add(new StaffList.Type_u(s2, null, StaffList.Type_j.VANISH));
                  }
               }
            }
         }

         arraylist.sort(Comparator.comparing(StaffList.Type_u::name, String.CASE_INSENSITIVE_ORDER));
         return arraylist;
      } else {
         return arraylist;
      }
   }

   private static boolean dAsBoolean(class_640 arg0, Set<String> arg1) {
      if (arg1.contains(arg0.method_2966().name().toLowerCase(Locale.ROOT))) {
         return true;
      } else {
         class_268 class_268 = arg0.method_2955();
         return class_268 != null && lj.cAsBoolean(class_268.method_1144().getString()) || lj.cAsBoolean(aAsString(arg0));
      }
   }

   private static String aAsString(class_640 arg0) {
      class_2561 class_2561 = arg0.method_2971();
      if (class_2561 == null) {
         return "";
      } else {
         String s = class_2561.getString();
         int i = s.toLowerCase(Locale.ROOT).indexOf(arg0.method_2966().name().toLowerCase(Locale.ROOT));
         return i < 0 ? "" : s.substring(0, i);
      }
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(96) != 279645848) {
         throw new AuthorizationChangedException();
      } else {
         this.Z.BAsVoid();
         this.k = 0;
      }
   }

   @Override
   public void onDisable() {
      this.Z.BAsVoid();
      this.k = 0;
   }

   private void FAsVoid(List<StaffList.Type_u> arg1) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310.method_1562() != null && class_310.field_1687 != null) {
         LinkedHashSet<String> linkedhashset = new LinkedHashSet<>();

         for (class_268 class_268 : class_310.field_1687.method_8428().method_1159()) {
            if (!class_268.method_1204().isEmpty()) {
               linkedhashset.add(class_268.method_1144().getString().strip());
            }
         }

         for (class_640 class_640 : class_310.method_1562().method_2880()) {
            linkedhashset.add(aAsString(class_640).strip());
         }

         linkedhashset.removeIf(String::isEmpty);
         List list = linkedhashset.stream().limit(16L).map(arg0 -> (lj.cAsBoolean(arg0) ? "+" : "-") + "'" + arg0 + "'").toList();
         ClientLog.GAsVoid(
            "StaffList",
            "Detected {} staff ({} in Vanish) among {} players with {} Staff Names; rank labels seen ({} total, + counts as staff): {}",
            arg1.size(),
            arg1.stream().filter(StaffList.Type_u::vanished).count(),
            class_310.method_1562().method_2880().size(),
            zAsSet().size(),
            linkedhashset.size(),
            list
         );
      }
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(97) == 767058271) {
         List list = kAsList();
         if (RecoveredRuntimeOperations.m4(this.k = RecoveredRuntimeOperations.m4(this.k, 1, 1894105988), 40, 1742857490) == 0) {
            this.FAsVoid(list);
         }

         LinkedHashMap linkedhashmap = new LinkedHashMap();

         for (Object _o : list) {
            StaffList.Type_u stafflist$type_u = (StaffList.Type_u)_o;
            linkedhashmap.put(stafflist$type_u.name(), stafflist$type_u.vanished());
         }

         StaffList.Type_a.Type_b stafflist$type_a$type_b = this.Z.jAsStaffList_Type_a_Type_b(linkedhashmap);
         if (RecoveredRuntimeOperations.m4(this.d.getValue(), 0, 746289559) != 0) {
            uAsVoid("Staff online", stafflist$type_a$type_b.online(), NotificationHud.Type_u.WARNING, 5000L);
            uAsVoid("Staff joined", stafflist$type_a$type_b.joined(), NotificationHud.Type_u.WARNING, 5000L);
            uAsVoid("Staff left", stafflist$type_a$type_b.left(), NotificationHud.Type_u.INFO, 4000L);
            uAsVoid("Staff in Vanish", stafflist$type_a$type_b.vanished(), NotificationHud.Type_u.DANGER, 6000L);
         }
      }
   }

   private static void uAsVoid(String arg0, List<String> arg1, NotificationHud.Type_u arg2, long arg3) {
      if (!arg1.isEmpty()) {
         String s = arg1.size() <= 3 ? String.join(", ", arg1) : String.join(", ", arg1.subList(0, 3)) + " +" + (arg1.size() - 3);
         ClientLog.GAsVoid("StaffList", "{}: {}", arg0, String.join(", ", arg1));
         NotificationHud.GAsW8().RAsVoid(arg0, s, arg2, arg3);
      }
   }

   public static final class Type_a {
      public static final int M = 40;
      public static final int E = 40;
      private final Map<String, Boolean> t = new LinkedHashMap<>();
      private final Map<String, Integer> R = new HashMap<>();
      private int P;

      public void BAsVoid() {
         this.t.clear();
         this.R.clear();
         this.P = 0;
      }

      public StaffList.Type_a.Type_b jAsStaffList_Type_a_Type_b(Map<String, Boolean> arg1) {
         ArrayList arraylist = new ArrayList();
         ArrayList arraylist1 = new ArrayList();
         ArrayList arraylist2 = new ArrayList();
         ArrayList arraylist3 = new ArrayList();
         if (this.P < 40) {
            this.t.clear();
            this.t.putAll(arg1);
            this.R.clear();
            if (++this.P == 40) {
               arg1.forEach((var2xx, var3x) -> (var3x ? arraylist3 : arraylist).add(var2xx));
            }

            return new StaffList.Type_a.Type_b(arraylist, arraylist1, arraylist2, arraylist3);
         } else {
            for (String s : List.copyOf(this.t.keySet())) {
               if (!arg1.containsKey(s)) {
                  this.t.remove(s);
                  arraylist2.add(s);
               }
            }

            this.R.keySet().retainAll(arg1.keySet());

            for (Entry entry : arg1.entrySet()) {
               String s1 = (String)entry.getKey();
               boolean flag = (Boolean)entry.getValue();
               Boolean obool = this.t.get(s1);
               if (obool == null && !flag) {
                  this.R.remove(s1);
                  this.t.put(s1, false);
                  arraylist1.add(s1);
               } else if (obool != null && obool == flag) {
                  this.R.remove(s1);
               } else if (this.R.merge(s1, 1, Integer::sum) >= 40) {
                  this.R.remove(s1);
                  this.t.put(s1, flag);
                  if (flag) {
                     arraylist3.add(s1);
                  }
               }
            }

            return new StaffList.Type_a.Type_b(arraylist, arraylist1, arraylist2, arraylist3);
         }
      }

      public record Type_b(List<String> online, List<String> joined, List<String> left, List<String> vanished) {
      }
   }

   public static enum Type_j {
      ONLINE("Online", -10551483),
      NEAR("Near", -15821),
      SPECTATOR("Spectator", -44462),
      VANISH("Vanish", -44462);

      public final String x;
      public final int i;

      private Type_j(String arg3, int arg4) {
         this.x = arg3;
         this.i = arg4;
      }
   }

   private record Type_o(String raw, Set<String> lowerCase) {
   }

   public record Type_u(String name, class_640 info, StaffList.Type_j status) {
      public boolean vanished() {
         return this.status == StaffList.Type_j.VANISH;
      }
   }
}
