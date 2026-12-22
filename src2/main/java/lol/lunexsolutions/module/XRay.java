package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.ThemeSettings;
import lol.lunexsolutions.bg;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.function.BooleanSupplier;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2818;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;

public class XRay extends Module {
   private static volatile XRay K;
   private static final Map<class_2248, Integer> N = new HashMap<>();
   private static final Map<class_2248, String> b = new LinkedHashMap<>();
   private static final String c = "Base Blocks";
   private static final int X = 32;
   private static volatile boolean T = false;
   private static volatile String t = "Both";
   private static volatile Set<class_2248> u = Set.of();
   private static volatile boolean p;
   private final ModeSetting m = this.addSetting(new ModeSetting("Mode", "XRay rendering mode", "Both", "See Through", "ESP Outline", "Both"));
   private final NumberSetting Z = this.addSetting(new NumberSetting("Range", "Scan radius", 32.0, 8.0, 64.0, 4.0));
   private final Map<String, BooleanSetting> V = new LinkedHashMap<>();
   private final ThemeSettings k = new ThemeSettings(var1x -> this.addSetting(var1x));
   private final BooleanSetting I = this.addSetting(new BooleanSetting("Ore Colors", "Color each marker by what it is", true));
   private final BooleanSetting B = this.addSetting(new BooleanSetting("Labels", "Name, vein size and distance above each vein", true));
   private final ModeSetting H = this.addSetting(new ModeSetting("Overlay Style", "Ore marker shape", "Box", "Box", "Corners", "Filled"));
   private final NumberSetting F = this.addSetting(new NumberSetting("Max Ores", "Nearest ore markers retained", 512.0, 64.0, 2048.0, 64.0));
   private final List<XRay.Type_p> D = new ArrayList<>();
   private final PriorityQueue<XRay.Type_p> A = new PriorityQueue<>(Comparator.comparingDouble(XRay.Type_p::distanceSquared).reversed());
   private Set<class_2248> e = Set.of();
   private int j = -1;
   private boolean n;
   private class_2338 w;
   private int P;
   private int d;
   private int M;
   private class_638 G;

   private static void VAsVoid(String arg0, int arg1, class_2248... arg2) {
      for (class_2248 class_2248 : arg2) {
         N.put(class_2248, arg1);
         b.put(class_2248, arg0);
      }
   }

   public XRay() {
      super("XRay", "Highlight ores through blocks", Category.RENDER, -1);
      Set set = Set.of("Coal", "Copper", "Quartz");

      for (String s : new LinkedHashSet<>(b.values())) {
         this.V.put(s, this.addSetting(new BooleanSetting(s, "Show " + s.toLowerCase(Locale.ROOT), !set.contains(s))));
      }

      BooleanSupplier booleansupplier = () -> !this.m.pAsBoolean("See Through");
      this.Z.visibleWhen(booleansupplier);
      this.F.visibleWhen(booleansupplier);
      this.H.visibleWhen(booleansupplier);
      this.I.visibleWhen(booleansupplier);
      this.B.visibleWhen(booleansupplier);
      this.k
         .DAsVoid(
            () -> booleansupplier.getAsBoolean() && !this.I.getValue(),
            booleansupplier,
            booleansupplier,
            () -> booleansupplier.getAsBoolean() && this.H.pAsBoolean("Filled")
         );
      this.OAsBoolean();
      WorldRenderEvents.BEFORE_DEBUG_RENDER.register(this::iAsVoid);
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)arg0 -> pAsVoid());
      K = this;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(84) != 2116538884) {
         throw new AuthorizationChangedException();
      } else {
         t = this.m.getValue();
         this.OAsBoolean();
         T = true;
         pAsVoid();
         this.TAsVoid();
         if (AAsBoolean()) {
            this.iAsVoid();
         }

         String s = FabricLoader.getInstance()
            .getModContainer("sodium")
            .map(arg0 -> "Sodium " + arg0.getMetadata().getVersion().getFriendlyString())
            .orElse("vanilla");
         ClientLog.GAsVoid("XRay", "Enabled in {} mode, {} block types shown, {} terrain", t, u.size(), s);
      }
   }

   public List<Setting<?>> OAsList() {
      return List.of(this.m, this.H, this.Z);
   }

   public List<Setting<?>> yAsList() {
      return List.copyOf(this.V.values());
   }

   public List<Setting<?>> YAsList() {
      ArrayList arraylist = new ArrayList<>(List.of(this.I, this.B));
      arraylist.addAll(this.k.TAsList());
      arraylist.addAll(this.k.OAsList());
      arraylist.addAll(this.k.qAsList());
      return List.copyOf(arraylist);
   }

   public List<Setting<?>> zAsList() {
      return List.of(this.F);
   }

   @Override
   public void onDisable() {
      T = false;
      pAsVoid();
      this.TAsVoid();
      this.iAsVoid();
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(85) == 1407805455 && this.isInGame()) {
         String s = this.m.getValue();
         byte b0 = (byte)(AAsBoolean() ? 1 : 0);
         boolean flag = this.OAsBoolean();
         if (RecoveredRuntimeOperations.m4(s.equals(t), 0, 1551470221) == 0) {
            t = s;
            this.TAsVoid();
         }

         byte b1 = (byte)(AAsBoolean() ? 1 : 0);
         bAsVoid(b1 != 0);
         if (RecoveredRuntimeOperations.m4(b0, b1, 1904237062) != 0 || flag && b1 != 0) {
            ClientLog.XAsVoid("XRay", "Rebuilding terrain: mode {}, filters changed {}", t, flag);
            this.iAsVoid();
         }

         if (RecoveredRuntimeOperations.m4(bAsBoolean(), 0, 1278775879) == 0) {
            this.QAsVoid();
         } else if (RecoveredRuntimeOperations.m4(this.D.isEmpty(), 0, 597144047) != 0 || this.w != null) {
            this.TAsVoid();
         }
      }
   }

   private boolean OAsBoolean() {
      int i = 0;
      int j = 0;

      for (BooleanSetting booleansetting : this.V.values()) {
         if (booleansetting.getValue()) {
            i |= 1 << j;
         }

         j++;
      }

      if (i == this.j) {
         return false;
      } else {
         this.j = i;
         HashSet hashset = new HashSet();
         HashSet hashset1 = new HashSet();

         for (class_2248 class_2248 : N.keySet()) {
            String s = b.get(class_2248);
            if (s == null) {
               hashset.add(class_2248);
            } else if (this.V.get(s).getValue()) {
               hashset.add(class_2248);
               hashset1.add(class_2248);
            }
         }

         u = Set.copyOf(hashset);
         this.e = Set.copyOf(hashset1);
         this.TAsVoid();
         return true;
      }
   }

   private void TAsVoid() {
      this.D.clear();
      this.A.clear();
      this.w = null;
      this.G = null;
      this.d = this.M = 0;
      this.n = false;
   }

   private void QAsVoid() {
      int i = this.Z.getValue().intValue();
      class_2338 class_2338 = mc.field_1724.method_24515();
      if (this.G != mc.field_1687 || this.w == null || this.P != i || this.w.method_10262(class_2338) > 64.0) {
         this.TAsVoid();
         this.G = mc.field_1687;
         this.w = class_2338;
         this.P = i;
      }

      if (this.M > 0) {
         this.M--;
      } else {
         int j = i * 2 + 1;
         int k = j * j * j;
         class_2339 class_2339 = new class_2339();

         for (int l = 0; l < 8192 && this.d < k; this.d++) {
            int i1 = this.d % j;
            int j1 = this.d / j % j;
            int k1 = this.d / (j * j);
            int l1 = XAsInt(k1);
            int i2 = XAsInt(i1);
            int j2 = XAsInt(j1);
            if (l1 * l1 + i2 * i2 + j2 * j2 <= i * i) {
               class_2339.method_10103(this.w.method_10263() + l1, this.w.method_10264() + i2, this.w.method_10260() + j2);
               class_2818 class_2818 = mc.field_1687.method_2935().method_21730(class_2339.method_10263() >> 4, class_2339.method_10260() >> 4);
               if (class_2818 != null && class_2339.method_10264() >= mc.field_1687.method_31607() && class_2339.method_10264() <= mc.field_1687.method_31600()
                  )
                {
                  class_2248 class_2248 = class_2818.method_8320(class_2339).method_26204();
                  if (this.e.contains(class_2248)) {
                     int k2 = 0xFF000000 | N.get(class_2248);
                     this.A.add(new XRay.Type_p(class_2339.method_10062(), class_2248, k2, class_2339.method_10262(this.w), 0));

                     while (this.A.size() > this.F.getValue().intValue()) {
                        this.A.poll();
                     }
                  }
               }
            }

            l++;
         }

         if (!this.n || this.d >= k) {
            this.D.clear();
            this.D.addAll(this.A);
            this.D.sort(Comparator.comparingDouble(XRay.Type_p::distanceSquared));
            this.BAsVoid();
         }

         if (this.d >= k) {
            this.n = true;
            this.d = 0;
            this.A.clear();
            this.M = 10;
         }
      }
   }

   private void BAsVoid() {
      HashMap hashmap = new HashMap(this.D.size() * 2);

      for (int i = 0; i < this.D.size(); i++) {
         hashmap.put(this.D.get(i).pos(), i);
      }

      boolean[] aboolean = new boolean[this.D.size()];
      ArrayDeque arraydeque = new ArrayDeque();

      for (int j = 0; j < this.D.size(); j++) {
         if (!aboolean[j]) {
            aboolean[j] = true;
            XRay.Type_p xray$type_p = this.D.get(j);
            String s = cAsString(xray$type_p.block());
            int k = 0;
            arraydeque.add(j);

            while (!arraydeque.isEmpty()) {
               class_2338 class_2338 = this.D.get((Integer)arraydeque.poll()).pos();
               k++;

               for (int l = -1; l <= 1; l++) {
                  for (int i1 = -1; i1 <= 1; i1++) {
                     for (int j1 = -1; j1 <= 1; j1++) {
                        Integer integer = (Integer)hashmap.get(class_2338.method_10069(l, i1, j1));
                        if (integer != null && !aboolean[integer] && cAsString(this.D.get(integer).block()).equals(s)) {
                           aboolean[integer] = true;
                           arraydeque.add(integer);
                        }
                     }
                  }
               }
            }

            this.D.set(j, xray$type_p.withVein(k));
         }
      }
   }

   private static String cAsString(class_2248 arg0) {
      String s = b.get(arg0);
      return "Base Blocks".equals(s) ? arg0.method_9518().getString() : s;
   }

   private static int XAsInt(int arg0) {
      return arg0 == 0 ? 0 : (arg0 % 2 == 1 ? (arg0 + 1) / 2 : -arg0 / 2);
   }

   private void iAsVoid(WorldRenderContext arg1) {
      if (this.isOperational() && this.isInGame() && bAsBoolean() && this.G == mc.field_1687) {
         try {
            int i = 0;
            int j = 0;
            double d0 = this.Z.getValue();
            class_243 class_243 = mc.field_1724.method_73189();

            for (XRay.Type_p xray$type_p : this.D) {
               class_2338 class_2338 = xray$type_p.pos();
               class_2818 class_2818 = mc.field_1687.method_2935().method_21730(class_2338.method_10263() >> 4, class_2338.method_10260() >> 4);
               if (class_2818 != null && class_2818.method_8320(class_2338).method_26204() == xray$type_p.block()) {
                  class_243 class_243x = class_243.method_24953(class_2338);
                  double d1 = class_243.method_1022(class_243x);
                  if (!(d1 >= d0)) {
                     if (i++ >= this.F.getValue().intValue()) {
                        break;
                     }

                     int k = this.I.getValue()
                        ? bg.pAsInt(xray$type_p.color(), ThemeSettings.RAsDouble(d1, d0))
                        : this.k.iAsInt(xray$type_p.color(), d1, d0, 1.0, class_2338.hashCode());
                     this.k.AAsVoid(new class_238(class_2338).method_1014(0.003), this.H.getValue(), k);
                     if (this.B.getValue() && xray$type_p.vein() > 0 && j < 32 && k >>> 24 != 0) {
                        j++;
                        String s = cAsString(xray$type_p.block()) + (xray$type_p.vein() > 1 ? " x" + xray$type_p.vein() : "") + " · " + Math.round(d1) + "m";
                        this.k.NAsVoid(class_243x.method_1031(0.0, 0.85, 0.0), s, k);
                     }
                  }
               }
            }
         } catch (RuntimeException runtimeexception) {
            ClientLog.hAsVoid("ESP", "Ore overlay failed", runtimeexception);
         }
      }
   }

   private void iAsVoid() {
      if (mc.field_1687 != null && mc.field_1769 != null) {
         mc.field_1769.method_3279();
      }
   }

   private static void pAsVoid() {
      bAsVoid(AAsBoolean());
   }

   private static void bAsVoid(boolean arg0) {
      if (arg0 != p) {
         p = arg0;
         ClientLog.XAsVoid("XRay", "Terrain see-through {} for chunk rebuilds", arg0 ? "admitted" : "withdrawn");
      }
   }

   public static boolean kAsBoolean() {
      return K != null && K.isEnabled() && RecoveredRuntimeOperations.m2(86) == 2006920942 ? T : false;
   }

   public static boolean AAsBoolean() {
      return K != null && K.isEnabled() && RecoveredRuntimeOperations.m2(87) == 449372272 ? T && (t.equals("See Through") || t.equals("Both")) : false;
   }

   public static boolean aAsBoolean() {
      return p;
   }

   public static boolean bAsBoolean() {
      return K != null && K.isEnabled() && RecoveredRuntimeOperations.m2(88) == 1976117401 ? T && (t.equals("ESP Outline") || t.equals("Both")) : false;
   }

   public static boolean ZAsBoolean(class_2248 arg0) {
      return u.contains(arg0);
   }

   static {
      VAsVoid("Diamond", 4910553, class_2246.field_10442, class_2246.field_29029);
      VAsVoid("Emerald", 1564002, class_2246.field_10013, class_2246.field_29220);
      VAsVoid("Gold", 16570170, class_2246.field_10571, class_2246.field_29026, class_2246.field_23077);
      VAsVoid("Iron", 14857359, class_2246.field_10212, class_2246.field_29027);
      VAsVoid("Redstone", 16724016, class_2246.field_10080, class_2246.field_29030);
      VAsVoid("Lapis", 4025343, class_2246.field_10090, class_2246.field_29028);
      VAsVoid("Copper", 15764043, class_2246.field_27120, class_2246.field_29221);
      VAsVoid("Coal", 10790052, class_2246.field_10418, class_2246.field_29219);
      VAsVoid("Ancient Debris", 12607548, class_2246.field_22109);
      VAsVoid("Quartz", 16052198, class_2246.field_10213);
      VAsVoid("Base Blocks", 4910553, class_2246.field_10201);
      VAsVoid("Base Blocks", 1564002, class_2246.field_10234);
      VAsVoid("Base Blocks", 16570170, class_2246.field_10205);
      VAsVoid("Base Blocks", 15132390, class_2246.field_10085);
      VAsVoid("Base Blocks", 10259596, class_2246.field_22108);
      VAsVoid("Base Blocks", 16757820, class_2246.field_10034);
      VAsVoid("Base Blocks", 11554047, class_2246.field_10443);
      VAsVoid("Base Blocks", 16727160, class_2246.field_10260);
      VAsVoid("Base Blocks", 16734810, class_2246.field_10375);

      for (class_2248 class_2248 : new class_2248[]{class_2246.field_10164, class_2246.field_10382, class_2246.field_10540, class_2246.field_9987}) {
         N.put(class_2248, 16777215);
      }
   }

   private record Type_p(class_2338 pos, class_2248 block, int color, double distanceSquared, int vein) {
      XRay.Type_p withVein(int arg1) {
         return new XRay.Type_p(this.pos, this.block, this.color, this.distanceSquared, arg1);
      }
   }
}
