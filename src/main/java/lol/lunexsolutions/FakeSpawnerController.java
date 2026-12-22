package lol.lunexsolutions;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import lol.lunexsolutions.module.FakeSpawner;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.longs.LongSets;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.StreamSupport;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_124;
import net.minecraft.class_1263;
import net.minecraft.class_1268;
import net.minecraft.class_1277;
import net.minecraft.class_1297;
import net.minecraft.class_1542;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1814;
import net.minecraft.class_1893;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2343;
import net.minecraft.class_2350;
import net.minecraft.class_2388;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2480;
import net.minecraft.class_2487;
import net.minecraft.class_2498;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_2586;
import net.minecraft.class_2636;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import net.minecraft.class_3489;
import net.minecraft.class_3532;
import net.minecraft.class_3675;
import net.minecraft.class_3917;
import net.minecraft.class_3965;
import net.minecraft.class_465;
import net.minecraft.class_5218;
import net.minecraft.class_5250;
import net.minecraft.class_5251;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_7923;
import net.minecraft.class_7924;
import net.minecraft.class_9288;
import net.minecraft.class_9290;
import net.minecraft.class_9304;
import net.minecraft.class_9334;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_481.class_483;
import net.minecraft.class_6880.class_6883;

public final class FakeSpawnerController {
   private static final FakeSpawnerController T = new FakeSpawnerController();
   private static final int U = 45;
   private static final String j = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀsᴛᴜᴠᴡxʏᴢ";
   private static final long r = 1800L;
   private static final long a = 650L;
   private static final int K = 64648;
   private static final int H = 16711680;
   private static final double t = 75.0;
   private final Map<Long, Long> f = new HashMap<>();
   private final Map<Long, Map<class_1792, Integer>> d = new HashMap<>();
   private final Map<Long, Integer> G = new ConcurrentHashMap<>();
   private final Set<Long> c = ConcurrentHashMap.newKeySet();
   private final Map<Long, FakeSpawnerController.Type_b> E = new HashMap<>();
   private final Map<Long, Deque<FakeSpawnerController.Type_l>> N = new HashMap<>();
   private final Map<Integer, class_1799> C = new HashMap<>();
   private final Map<Long, FakeSpawnerController.Type_x> X = new HashMap<>();
   private volatile Map<Long, class_2636> v = new ConcurrentHashMap<>();
   private final Long2ObjectMap<List<class_2636>> n = new Long2ObjectOpenHashMap();
   private final Map<Long, Long> Q = new HashMap<>();
   private final Map<Long, Float> l = new HashMap<>();
   private final Map<Long, Integer> Do = new HashMap<>();
   private int w;
   private final Set<Integer> D = new HashSet<>();
   private final Map<Integer, FakeSpawnerController.Type_c> L = new HashMap<>();
   private class_2338 k;
   private int z = -1;
   private final Map<Long, Integer> b = new HashMap<>();
   private final Map<Long, Double> u = new HashMap<>();
   private final Map<Long, Integer> i = new ConcurrentHashMap<>();
   private final Set<Long> B = new HashSet<>();
   private final Map<class_1792, Double> s = new HashMap<>();
   private final Set<Long> Dx = ConcurrentHashMap.newKeySet();
   private volatile class_1937 S;
   private class_746 g;
   private class_1792 x;
   private String D4;
   private volatile Map<class_1792, SpawnerEntityCatalog> Db = Map.of();
   private volatile LongSet I = LongSets.EMPTY_SET;
   private volatile LongSet M = LongSets.EMPTY_SET;
   private final Map<Long, Long> D6 = new ConcurrentHashMap<>();
   private final Map<Long, SpawnerEntityCatalog> q = new ConcurrentHashMap<>();
   private final Map<Long, FakeSpawnerController.Type_v> Y = new HashMap<>();
   private final List<JsonElement> p = new ArrayList<>();
   private String P;
   private boolean y = true;
   private long m;
   private long O;
   private long W;
   private long R;
   private long o;
   private long F;
   private final Set<class_1799> DJ = Collections.newSetFromMap(new IdentityHashMap<>());
   private final Set<class_1799> A = Collections.newSetFromMap(new WeakHashMap<>());
   private class_1268 Z;
   private int V = -1;
   private int J = -1;
   private final Set<Long> e = ConcurrentHashMap.newKeySet();
   private long h;

   private static Path zAsPath() {
      return FabricLoader.getInstance().getConfigDir().resolve("lunexsolutions/fake-spawner-piles.json");
   }

   void AAsVoid(class_1263 arg1) {
      this.DJ.clear();
      this.A.clear();

      for (int i = 0; i < arg1.method_5439(); i++) {
         class_1799 class_1799 = arg1.method_5438(i);
         if (!class_1799.method_7960()) {
            this.DJ.add(class_1799);
         }
      }
   }

   public class_1799 MAsItemStack(class_1799 arg1, class_1799 arg2) {
      if (!arg2.method_7960() && (this.DJ.contains(arg1) || this.A.contains(arg1))) {
         this.A.add(arg2);
         if (Boolean.getBoolean("lunex.debug")) {
            this.o++;
         }
      }

      return arg2;
   }

   public void PAsVoid() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310.method_18854() && class_310.field_1724 != null) {
         this.AAsVoid(class_310.field_1724.method_31548());
         if (!class_310.field_1724.field_7512.method_34255().method_7960()) {
            this.DJ.add(class_310.field_1724.field_7512.method_34255());
         }

         VisualInventory.vAsVoid();
      }
   }

   public void gAsVoid() {
      this.PlayerActionHandler();
      if (Boolean.getBoolean("lunex.debug")) {
         this.O++;
      }
   }

   public void dAsVoid(int arg1, int arg2) {
      if (Boolean.getBoolean("lunex.debug")) {
         this.W += arg1;
         this.R += arg2;
      }
   }

   public boolean YAsBoolean(class_1799 arg1) {
      if (!this.XAsBoolean()) {
         return false;
      } else {
         class_746 class_746 = class_310.method_1551().field_1724;
         return class_746 != null
            && (
               arg1 == class_746.method_6047() && this.vAsBoolean(class_746.method_31548().method_67532())
                  || arg1 == class_746.method_6079() && this.vAsBoolean(40)
            );
      }
   }

   public void rAsVoid() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310 != null && !class_310.method_18854()) {
         throw new IllegalStateException("Fake spawner reset must run on the client thread");
      } else {
         this.UAsVoid();
         FakeSpawnerTransaction.uAsVoid("controller cleanup");
         VisualInventory.XVoidOps();
         this.DJ.clear();
         this.A.clear();
         this.v = new ConcurrentHashMap<>();
         this.n.clear();
         this.I = LongSets.EMPTY_SET;
         this.M = LongSets.EMPTY_SET;
         this.S = null;
         this.z = -1;
         this.Z = null;
         this.J = -1;
         this.Do.clear();
         this.w = 0;
         this.e.clear();
         this.D.clear();
         this.L.clear();
         this.b.clear();
         this.u.clear();
         this.i.clear();
         this.B.clear();
         this.s.clear();
         this.Dx.clear();

         for (Long olong : new ArrayList<>(this.l.keySet())) {
            this.RAsVoid(class_2338.method_10092(olong));
         }

         int j = this.G.isEmpty() && this.c.isEmpty() ? 0 : 1;
         this.G.clear();
         this.q.clear();
         this.Y.clear();
         this.p.clear();
         this.P = null;
         this.c.clear();
         this.f.clear();
         this.d.clear();
         this.E.clear();
         this.N.clear();
         this.C.clear();

         for (long i : this.D6.keySet()) {
            this.rAsVoid(class_2338.method_10092(i));
         }

         this.D6.clear();
         this.M = LongSets.EMPTY_SET;
         this.X.clear();
         this.l.clear();
         this.Q.clear();
         this.k = null;
         this.g = null;
         this.x = null;
         if (class_310 != null) {
            if (class_310.field_1755 instanceof SpawnerLootScreen || class_310.field_1755 instanceof AuctionConfirmScreen) {
               class_310.method_1507(null);
            }

            if (j != 0 && class_310.field_1687 != null) {
               class_310.field_1769.method_3279();
            }
         }
      }
   }

   private void IAsVoid() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310 != null && !class_310.method_18854()) {
         throw new IllegalStateException("Fake spawner state must be updated on the client thread");
      } else {
         class_638 class_638 = class_310 == null ? null : class_310.field_1687;
         class_746 class_746 = class_310 == null ? null : class_310.field_1724;
         class_1792 class_1792 = this.lAsItem();
         if (class_638 != this.S || class_746 != this.g || !this.OAsString().equals(this.D4) || !this.XAsBoolean()) {
            this.rAsVoid();
            this.S = class_638;
            this.g = class_746;
            this.x = class_1792;
            this.D4 = this.OAsString();
            HashMap hashmap = new HashMap();
            FakeSpawner fakespawner = FakeSpawner.kAsFakeSpawner();
            if (fakespawner != null) {
               for (SpawnerEntityCatalog spawnerentitycatalog : SpawnerEntityCatalog.values()) {
                  String s = fakespawner.zAsString(spawnerentitycatalog.ordinal());
                  if (s != null && !s.isBlank()) {
                     hashmap.put(SAsItem(s), spawnerentitycatalog);
                  }
               }
            }

            this.Db = Map.copyOf(hashmap);
            if (class_638 != null && class_746 != null && this.XAsBoolean()) {
               this.P = this.qAsString(class_310);
               this.EmptyActionMarker();
               this.y = true;
            }
         }
      }
   }

   private String qAsString(class_310 arg1) {
      String s = arg1.method_1558() != null
         ? arg1.method_1558().field_3761
         : (arg1.method_1576() != null ? "singleplayer:" + arg1.method_1576().method_27050(class_5218.field_24188).toAbsolutePath().normalize() : null);
      return s == null ? null : s + "|" + arg1.field_1687.method_27983().method_29177() + "|" + arg1.field_1724.method_5667();
   }

   private void EmptyActionMarker() {
      if (this.P != null) {
         this.WAsVoid(zAsPath());
      }
   }

   private void WAsVoid(Path arg1) {
      if (this.P != null && Files.exists(arg1)) {
         try {
            JsonObject jsonobject = FakeSpawnerStateStore.MAsJsonObject(arg1);
            if (jsonobject.has("quarantined") && jsonobject.get("quarantined").isJsonObject() && jsonobject.getAsJsonObject("quarantined").has(this.P)) {
               for (JsonElement jsonelement : jsonobject.getAsJsonObject("quarantined").getAsJsonArray(this.P)) {
                  this.p.add(jsonelement.deepCopy());
               }
            }

            if (!jsonobject.has(this.P)) {
               return;
            }

            int i1 = 0;

            for (JsonElement jsonelement1 : jsonobject.getAsJsonArray(this.P)) {
               try {
                  JsonObject jsonobject1 = jsonelement1.getAsJsonObject();
                  long i = jsonobject1.get("pos").getAsLong();
                  SpawnerEntityCatalog spawnerentitycatalog = SpawnerEntityCatalog.valueOf(jsonobject1.get("kind").getAsString());
                  int j = jsonobject1.get("count").getAsInt();
                  long k = jsonobject1.get("placedAt").getAsLong();
                  ArrayList arraylist = new ArrayList();

                  for (JsonElement jsonelement2 : jsonobject1.getAsJsonArray("backing")) {
                     JsonObject jsonobject2 = jsonelement2.getAsJsonObject();
                     arraylist.add(
                        new FakeSpawnerController.Type_u(
                           jsonobject2.get("slot").getAsInt(),
                           jsonobject2.get("item").getAsString(),
                           jsonobject2.get("amount").getAsInt(),
                           jsonobject2.get("reserved").getAsInt()
                        )
                     );
                  }

                  HashMap hashmap = new HashMap();
                  if (jsonobject1.has("purchased")) {
                     for (Entry entry : jsonobject1.getAsJsonObject("purchased").entrySet()) {
                        int l = ((JsonElement)entry.getValue()).getAsInt();
                        if (l > 0) {
                           hashmap.put((String)entry.getKey(), l);
                        }
                     }
                  }

                  if (j < 1 || j > 100000 || j > 1 && arraylist.isEmpty() || this.Y.containsKey(i)) {
                     throw new IllegalArgumentException("Invalid or conflicting saved pile");
                  }

                  this.Y.put(i, new FakeSpawnerController.Type_v(i, spawnerentitycatalog, j, k, arraylist, hashmap));
               } catch (RuntimeException runtimeexception) {
                  i1++;
                  this.p.add(jsonelement1.deepCopy());
               }
            }

            if (i1 > 0) {
               ClientLog.oAsVoid("FakeSpawner", "Retaining {} unmatched pile records for recovery; no inventory was restored", i1);
            }
         } catch (Exception exception) {
            ClientLog.lAsVoid("FakeSpawner", "Pile load failed; retaining the file for recovery", exception);
         }
      }
   }

   private void UAsVoid() {
      if (this.P != null) {
         this.zAsVoid(zAsPath());
      }
   }

   private void zAsVoid(Path arg1) {
      if (this.P != null) {
         try {
            JsonObject jsonobject = Files.exists(arg1) ? FakeSpawnerStateStore.MAsJsonObject(arg1) : new JsonObject();
            JsonArray jsonarray = new JsonArray();
            if (jsonobject.has(this.P) && !jsonobject.get(this.P).isJsonArray()) {
               throw new IOException("Unrecognized saved pile data; original file retained");
            }

            if (jsonobject.has("quarantined") && !jsonobject.get("quarantined").isJsonObject()) {
               throw new IOException("Unrecognized pile quarantine data; original file retained");
            }

            JsonObject jsonobject1 = jsonobject.has("quarantined") ? jsonobject.getAsJsonObject("quarantined") : new JsonObject();
            if (jsonobject1.has(this.P) && !jsonobject1.get(this.P).isJsonArray()) {
               throw new IOException("Unrecognized retained pile records; original file retained");
            }

            JsonArray jsonarray1 = new JsonArray();

            for (JsonElement jsonelement : this.p) {
               jsonarray1.add(jsonelement.deepCopy());
            }

            if (!jsonarray1.isEmpty()) {
               jsonobject1.add(this.P, jsonarray1);
               jsonobject.add("quarantined", jsonobject1);
            }

            for (FakeSpawnerController.Type_v fakespawnercontroller$type_v : this.Y.values()) {
               jsonarray.add(fakespawnercontroller$type_v.toJson());
            }

            for (Entry entry : this.G.entrySet()) {
               long i = (Long)entry.getKey();
               if (!this.Y.containsKey(i) && (Integer)entry.getValue() >= 1) {
                  Deque deque = this.N.get(i);
                  if (deque == null) {
                     deque = new ArrayDeque();
                  }

                  if ((Integer)entry.getValue() <= 1 || !deque.isEmpty()) {
                     ArrayList arraylist = new ArrayList();

                     for (Object oTypeL : deque) {
                        FakeSpawnerController.Type_l fakespawnercontroller$type_l = (FakeSpawnerController.Type_l)oTypeL;
                        class_1799 class_1799 = this.C.get(fakespawnercontroller$type_l.preferredSlot);
                        if (class_1799 == null || class_1799.method_7960()) {
                           arraylist.clear();
                           break;
                        }

                        arraylist.add(
                           new FakeSpawnerController.Type_u(
                              fakespawnercontroller$type_l.preferredSlot,
                              class_7923.field_41178.method_10221(fakespawnercontroller$type_l.stack.method_7909()).toString(),
                              fakespawnercontroller$type_l.stack.method_7947(),
                              class_1799.method_7947()
                           )
                        );
                     }

                     if (!arraylist.isEmpty() || (Integer)entry.getValue() == 1) {
                        HashMap hashmap = new HashMap();
                        this.d.getOrDefault(i, Map.of()).forEach((var1x, var2x) -> hashmap.put(class_7923.field_41178.method_10221(var1x).toString(), var2x));
                        jsonarray.add(
                           new FakeSpawnerController.Type_v(
                                 i,
                                 this.QAsNa(class_2338.method_10092(i)),
                                 (Integer)entry.getValue(),
                                 this.f.getOrDefault(i, System.currentTimeMillis()),
                                 arraylist,
                                 hashmap
                              )
                              .toJson()
                        );
                     }
                  }
               }
            }

            jsonobject.add(this.P, jsonarray);
            Files.createDirectories(arg1.getParent());
            FakeSpawnerStateStore.VAsVoid(arg1, jsonobject.toString());
         } catch (Exception exception) {
            ClientLog.lAsVoid("FakeSpawner", "Pile save failed; previous file retained", exception);
         }
      }
   }

   public void PlayerActionHandler() {
      this.y = true;
   }

   private void WAsVoid(class_310 arg1) {
      if (this.y && !this.Y.isEmpty()) {
         this.y = false;
         byte AuraEffectDispatcher = 0;

         for (FakeSpawnerController.Type_v fakespawnercontroller$type_v : new ArrayList<>(this.Y.values())) {
            class_2338 class_2338 = net.minecraft.class_2338.method_10092(fakespawnercontroller$type_v.pos);
            if (arg1.field_1687.method_22340(class_2338)) {
               class_2818 class_2818 = arg1.field_1687.method_8500(class_2338);
               int i = class_2818.method_31602(class_2338.method_10264());
               class_2680 class_2680 = i >= 0 && i < class_2818.method_12006().length
                  ? class_2818.method_38259(i).method_12254(class_2338.method_10263() & 15, class_2338.method_10264() & 15, class_2338.method_10260() & 15)
                  : class_2246.field_10124.method_9564();
               if (this.LAsNa(class_2680.method_26204().method_8389()) == fakespawnercontroller$type_v.kind) {
                  HashMap hashmap = new HashMap();

                  for (FakeSpawnerController.Type_u fakespawnercontroller$type_u : fakespawnercontroller$type_v.backing) {
                     if ((fakespawnercontroller$type_u.slot < 0 || fakespawnercontroller$type_u.slot >= 36) && fakespawnercontroller$type_u.slot != 40
                        || fakespawnercontroller$type_u.amount < 1
                        || fakespawnercontroller$type_u.reserved < 1
                        || fakespawnercontroller$type_u.amount > fakespawnercontroller$type_u.reserved + 1
                        || fakespawnercontroller$type_u.reserved > 64
                        || hashmap.containsKey(fakespawnercontroller$type_u.slot)
                        || this.vAsBoolean(fakespawnercontroller$type_u.slot)) {
                        break;
                     }

                     class_1799 class_1799 = arg1.field_1724.method_31548().method_5438(fakespawnercontroller$type_u.slot);
                     if (class_1799.method_7960()
                        || class_1799.method_7947() != fakespawnercontroller$type_u.reserved
                        || !class_7923.field_41178.method_10221(class_1799.method_7909()).toString().equals(fakespawnercontroller$type_u.item)) {
                        break;
                     }

                     hashmap.put(fakespawnercontroller$type_u.slot, class_1799.method_7972());
                  }

                  if (hashmap.size() == fakespawnercontroller$type_v.backing.size()) {
                     int j = fakespawnercontroller$type_v.backing.stream().mapToInt(arg0 -> Math.min(arg0.amount, arg0.reserved)).sum();
                     if (j == fakespawnercontroller$type_v.count - 1 || j == fakespawnercontroller$type_v.count) {
                        ArrayDeque arraydeque = new ArrayDeque();
                        VisualInventory.GenericVoidOps();

                        for (FakeSpawnerController.Type_u fakespawnercontroller$type_u1 : fakespawnercontroller$type_v.backing) {
                           class_1799 class_1799 = (class_1799)hashmap.get(fakespawnercontroller$type_u1.slot);
                           this.C.put(fakespawnercontroller$type_u1.slot, class_1799);
                           arraydeque.addLast(
                              new FakeSpawnerController.Type_l(
                                 fakespawnercontroller$type_u1.slot,
                                 class_1799.method_46651(Math.min(fakespawnercontroller$type_u1.amount, fakespawnercontroller$type_u1.reserved))
                              )
                           );
                        }

                        this.N.put(fakespawnercontroller$type_v.pos, arraydeque);
                        this.G.put(fakespawnercontroller$type_v.pos, fakespawnercontroller$type_v.count);
                        this.q.put(fakespawnercontroller$type_v.pos, fakespawnercontroller$type_v.kind);
                        this.f.put(fakespawnercontroller$type_v.pos, fakespawnercontroller$type_v.placedAt);
                        HashMap hashmap1 = new HashMap();
                        fakespawnercontroller$type_v.purchased.forEach((var1x, var2x) -> {
                           class_2960 class_2960 = net.minecraft.class_2960.method_12829(var1x);
                           if (class_2960 != null && class_7923.field_41178.method_63535(class_2960) != class_1802.field_8162) {
                              hashmap1.put((class_1792)class_7923.field_41178.method_63535(class_2960), var2x);
                           }
                        });
                        if (!hashmap1.isEmpty()) {
                           this.d.put(fakespawnercontroller$type_v.pos, hashmap1);
                        }

                        this.Y.remove(fakespawnercontroller$type_v.pos);
                        this.nAsVoid(fakespawnercontroller$type_v.pos);
                        this.KAsMobSpawnerBlockEntity(arg1.field_1687, class_2338);
                        this.rAsVoid(class_2338);
                        VisualInventory.GenericVoidOps();
                        AuraEffectDispatcher = 1;
                     }
                  }
               }
            }
         }

         if (AuraEffectDispatcher != 0) {
            this.UAsVoid();
         }
      }
   }

   private FakeSpawnerController() {
   }

   public static FakeSpawnerController ZAsMa() {
      return T;
   }

   public boolean XAsBoolean() {
      FakeSpawner fakespawner = FakeSpawner.kAsFakeSpawner();
      return fakespawner != null && fakespawner.isRuntimeActive();
   }

   public boolean DAsBoolean(class_1799 arg1) {
      return this.XAsBoolean() && this.CAsBoolean(arg1);
   }

   public boolean CAsBoolean(class_1799 arg1) {
      return this.HAsBoolean(arg1) && (this.DJ.contains(arg1) || this.A.contains(arg1) || Sha256Digest.oAsBoolean(arg1));
   }

   private boolean HAsBoolean(class_1799 arg1) {
      return arg1 != null && !arg1.method_7960() && !AuctionMenuText.nAsBoolean(arg1) && this.LAsNa(arg1.method_7909()) != null;
   }

   private String OAsString() {
      FakeSpawner fakespawner = FakeSpawner.kAsFakeSpawner();
      return fakespawner.zAsString(0) + "|" + fakespawner.zAsString(1) + "|" + fakespawner.zAsString(2);
   }

   public SpawnerEntityCatalog LAsNa(class_1792 arg1) {
      FakeSpawner fakespawner = FakeSpawner.kAsFakeSpawner();

      for (SpawnerEntityCatalog spawnerentitycatalog : SpawnerEntityCatalog.values()) {
         String s = fakespawner.zAsString(spawnerentitycatalog.ordinal());
         if (s != null && !s.isBlank() && arg1 == SAsItem(s)) {
            return spawnerentitycatalog;
         }
      }

      return null;
   }

   public SpawnerEntityCatalog QAsNa(class_2338 arg1) {
      return arg1 == null ? SpawnerEntityCatalog.SKELETON : this.q.getOrDefault(arg1.method_10063(), SpawnerEntityCatalog.SKELETON);
   }

   private class_1792 SAsItem(long arg1) {
      return SAsItem(FakeSpawner.kAsFakeSpawner().zAsString(this.QAsNa(class_2338.method_10092(arg1)).ordinal()));
   }

   public class_1792 lAsItem() {
      FakeSpawner fakespawner = FakeSpawner.kAsFakeSpawner();
      return SAsItem(fakespawner == null ? null : fakespawner.lAsString());
   }

   public static class_1792 SAsItem(String arg0) {
      class_2960 class_2960 = arg0 == null ? null : net.minecraft.class_2960.method_12829(arg0);
      class_1792 class_1792 = class_2960 == null ? class_1802.field_20412 : (class_1792)class_7923.field_41178.method_63535(class_2960);
      return class_1792 instanceof class_1747 class_1747
            && class_1792 != class_1802.field_8162
            && !class_1747.method_7711().method_9564().method_26215()
            && !(class_1747.method_7711() instanceof class_2343)
            && class_1747.method_7711() != class_2246.field_10260
         ? class_1792
         : class_1802.field_20412;
   }

   private class_2248 DAsBlock() {
      return this.lAsItem() instanceof class_1747 class_1747 ? class_1747.method_7711() : class_2246.field_10445;
   }

   public boolean MAsBoolean(class_2680 arg1) {
      return this.XAsBoolean() && arg1 != null ? this.LAsNa(arg1.method_26204().method_8389()) != null || arg1.method_27852(class_2246.field_10260) : false;
   }

   public void eAsVoid(class_2338 arg1) {
      this.IAsVoid();
      this.Dx.add(arg1.method_10063());
      this.G.remove(arg1.method_10063());
      this.nAsVoid(arg1.method_10063());
      this.rAsVoid(arg1);
   }

   public class_2680 AAsBlockState(class_2338 arg1, class_2680 arg2) {
      return arg1 == null ? arg2 : this.cAsBlockState(arg1.method_10063(), arg2);
   }

   public class_2680 cAsBlockState(long arg1, class_2680 arg3) {
      if (!this.I.contains(arg1) || !this.oAsBoolean() || arg3 == null || this.e.contains(arg1)) {
         return arg3;
      } else if (this.i.containsKey(arg1)) {
         return class_2246.field_10124.method_9564();
      } else if (this.Dx.contains(arg1)) {
         return arg3;
      } else if (!this.c.contains(arg1) || !arg3.method_27852(class_2246.field_10260) && !this.Db.containsKey(arg3.method_26204().method_8389())) {
         int i = this.G.getOrDefault(arg1, 0);
         if (i <= 0) {
            return arg3;
         } else {
            return !arg3.method_26215() && !arg3.method_27852(class_2246.field_10260) && !this.Db.containsKey(arg3.method_26204().method_8389())
               ? arg3
               : class_2246.field_10260.method_9564();
         }
      } else {
         return class_2246.field_10124.method_9564();
      }
   }

   public boolean oAsBoolean() {
      return (!this.G.isEmpty() || !this.c.isEmpty() || !this.i.isEmpty()) && this.XAsBoolean() && this.S == class_310.method_1551().field_1687;
   }

   private void bAsVoid() {
      LongOpenHashSet longopenhashset = new LongOpenHashSet();

      for (long i : this.G.keySet()) {
         longopenhashset.add(i);
      }

      for (long k : this.c) {
         longopenhashset.add(k);
      }

      for (long l : this.i.keySet()) {
         longopenhashset.add(l);
      }

      this.I = LongSets.unmodifiable(longopenhashset);
      LongOpenHashSet longopenhashset1 = new LongOpenHashSet();

      for (long j : this.D6.keySet()) {
         longopenhashset1.add(j);
      }

      this.M = LongSets.unmodifiable(longopenhashset1);
   }

   public void zAsVoid(class_2338 arg1, class_2680 arg2) {
      this.IAsVoid();
      if (arg1 != null) {
         long i = arg1.method_10063();
         if (this.kAsBoolean(i)) {
            this.w = 0;
            this.rAsVoid(arg1);
            ClientLog.XVoidOps(
               "FakeSpawner", "Final break {} AtEStateHelper {}; server state={}", arg2 != null && arg2.method_26215() ? "confirmed" : "corrected", arg1, arg2
            );
         }

         if (this.Dx.contains(i)) {
            if (arg2 != null && !arg2.method_26215()) {
               return;
            }

            ItemEntityPickup.xAsVoid(arg1);
            this.Dx.remove(i);
         }

         if (this.c.contains(i)) {
            if (arg2 != null && this.MAsBoolean(arg2)) {
               this.w = 0;
            }

            this.X.put(i, new FakeSpawnerController.Type_x(arg1.method_10062(), System.currentTimeMillis() + 10000L));
            this.c.remove(i);
            this.rAsVoid(arg1);
         }

         int j = this.G.getOrDefault(i, 0);
         if (arg2 != null && !arg2.method_26215()) {
            if (this.XAsBoolean()) {
               if (this.MAsBoolean(arg2)) {
                  if (j <= 0 && !this.E.containsKey(i)) {
                     return;
                  }

                  SpawnerEntityCatalog spawnerentitycatalog = this.LAsNa(arg2.method_26204().method_8389());
                  if (spawnerentitycatalog != null && this.q.put(i, spawnerentitycatalog) != spawnerentitycatalog) {
                     this.nAsVoid(i);
                  }

                  this.f.putIfAbsent(i, System.currentTimeMillis());
                  FakeSpawnerController.Type_b fakespawnercontroller$type_b = this.E.remove(i);
                  int k = fakespawnercontroller$type_b == null ? this.G.getOrDefault(i, 1) : Math.max(1, fakespawnercontroller$type_b.stackCount);
                  this.G.put(i, Math.max(1, k));
                  this.pAsVoid(
                     "track:" + i,
                     1500L,
                     "trackWorldState fake pos={} state={} resolvedCount={} pending={}",
                     arg1,
                     arg2.method_26204(),
                     k,
                     fakespawnercontroller$type_b != null
                  );
                  if (fakespawnercontroller$type_b != null && fakespawnercontroller$type_b.hiddenStack != null) {
                     this.mAsBoolean(i, fakespawnercontroller$type_b.hiddenStack, true);
                  }

                  if (fakespawnercontroller$type_b != null) {
                     this.UAsVoid();
                  }

                  this.KAsMobSpawnerBlockEntity(class_310.method_1551() == null ? null : class_310.method_1551().field_1687, arg1);
                  if (j <= 0) {
                     this.rAsVoid(arg1);
                  }
               } else {
                  this.zAsVoid(arg1, null);
               }
            }
         } else {
            if (j > 0) {
               this.VAsVoid("trackWorldState removed pos={} previousCount={} state={}", arg1, j, arg2);
            }

            if (j > 0 && !this.lAsBoolean(arg1)) {
               this.gAsVoid(arg1);
            } else if (this.lAsBoolean(arg1)) {
               this.hAsMa_Type_l(i, 2147483647);
               VisualInventory.vAsVoid();
               this.VAsVoid("Placement rejected AtEStateHelper {}; reservations released without inventory replay", arg1);
            }

            this.f.remove(i);
            this.d.remove(i);
            this.G.remove(i);
            this.E.remove(i);
            this.N.remove(i);
            this.nAsVoid(i);
            if (j > 0) {
               this.rAsVoid(arg1);
            }

            this.l.remove(i);
            this.Q.remove(i);
            this.u.remove(i);
            this.RAsVoid(arg1);
            if (arg1.equals(this.k)) {
               this.k = null;
            }
         }
      }
   }

   public void gAsVoid(class_2338 arg1, class_1799 arg2, int arg3, boolean arg4) {
      this.IAsVoid();
      if (this.XAsBoolean() && arg1 != null && this.CAsBoolean(arg2)) {
         FakeSpawnerController.Type_v fakespawnercontroller$type_v = this.Y.remove(arg1.method_10063());
         if (fakespawnercontroller$type_v != null) {
            this.p.add(fakespawnercontroller$type_v.toJson());
            this.VAsVoid("New placement AtEStateHelper {} archives a superseded saved pile for recovery", arg1);
         }

         this.q.put(arg1.method_10063(), this.LAsNa(arg2.method_7909()));
         class_1799 class_1799 = arg4 ? arg2.method_7972() : net.minecraft.class_1799.field_8037;
         int i = arg4 ? arg2.method_7947() : 1;
         this.E.put(arg1.method_10063(), new FakeSpawnerController.Type_b(i, new FakeSpawnerController.Type_l(arg3, class_1799), System.currentTimeMillis()));
      }
   }

   public void ItemStackHelper(class_2338 arg1, class_2680 arg2) {
      this.IAsVoid();
      FakeSpawnerController.Type_b fakespawnercontroller$type_b = this.E.get(arg1.method_10063());
      if (fakespawnercontroller$type_b != null && this.MAsBoolean(arg2)) {
         this.c.remove(arg1.method_10063());
         this.G.put(arg1.method_10063(), fakespawnercontroller$type_b.stackCount);
         this.f.putIfAbsent(arg1.method_10063(), fakespawnercontroller$type_b.createdAtMs);
         this.KAsMobSpawnerBlockEntity(this.S, arg1);
         this.rAsVoid(arg1);
      }
   }

   public void WAsVoid() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (this.XAsBoolean() && class_310.field_1724 != null) {
         for (Entry entry : new ArrayList<>(this.E.entrySet())) {
            if (this.G.containsKey(entry.getKey())) {
               FakeSpawnerController.Type_b fakespawnercontroller$type_b = (FakeSpawnerController.Type_b)entry.getValue();
               if (fakespawnercontroller$type_b.hiddenStack != null && !fakespawnercontroller$type_b.hiddenStack.stack.method_7960()) {
                  this.mAsBoolean((Long)entry.getKey(), fakespawnercontroller$type_b.hiddenStack, true);
               }

               this.G.put((Long)entry.getKey(), fakespawnercontroller$type_b.stackCount);
            }
         }
      }
   }

   public void sAsVoid() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310.method_18854()
         && class_310.field_1724 != null
         && this.XAsBoolean()
         && class_310.field_1687 == this.S
         && class_310.field_1724 == this.g
         && !FakeSpawnerTransaction.aAsBoolean()) {
         this.zAsVoid(class_310.field_1724.method_31548());
         this.L
            .entrySet()
            .removeIf(
               var1xx -> {
                  class_1799 class_1799 = class_310.field_1724.method_31548().method_5438(var1xx.getKey());
                  FakeSpawnerController.Type_c fakespawnercontroller$type_c = var1xx.getValue();
                  return class_310.field_1724.field_6012 >= fakespawnercontroller$type_c.expires
                     || !class_1799.method_7960() && !class_1799.method_31574(fakespawnercontroller$type_c.stack.method_7909())
                     || class_1799.method_31574(fakespawnercontroller$type_c.stack.method_7909())
                        && class_1799.method_7947() >= fakespawnercontroller$type_c.expected;
               }
            );

         for (Entry entry : this.C.entrySet()) {
            if (!this.E.values().stream().anyMatch(var1x -> var1x.hiddenStack != null && var1x.hiddenStack.preferredSlot == (Integer)entry.getKey())) {
               class_1799 class_1799 = class_310.field_1724.method_31548().method_5438((Integer)entry.getKey());
               if (class_1799.method_31574(((class_1799)entry.getValue()).method_7909())
                  && class_1799.method_7947() > ((class_1799)entry.getValue()).method_7947()
                  && this.BAsBoolean((Integer)entry.getKey(), class_1799.method_7947() - ((class_1799)entry.getValue()).method_7947())) {
                  break;
               }
            }
         }
      }
   }

   void zAsVoid(class_1263 arg1) {
      Iterator iterator = this.C.entrySet().iterator();

      while (iterator.hasNext()) {
         Entry entry = (Entry)iterator.next();
         int i = (Integer)entry.getKey();
         class_1799 class_1799 = arg1.method_5438(i);
         class_1799 class_1799x = (class_1799)entry.getValue();
         if (class_1799.method_31574(class_1799x.method_7909()) && class_1799.method_7947() >= class_1799x.method_7947()) {
            this.RenderKStage(i, class_1799);
         } else {
            int j = class_1799.method_31574(class_1799x.method_7909()) ? class_1799.method_7947() : 0;
            int k = class_1799x.method_7947() - j;
            if (j == 0) {
               iterator.remove();
            } else {
               entry.setValue(class_1799.method_46651(j));
            }

            for (Entry entry1 : this.N.entrySet()) {
               ArrayDeque arraydeque = new ArrayDeque();

               for (Object oTypeL : (Deque<?>)entry1.getValue()) {
                  FakeSpawnerController.Type_l fakespawnercontroller$type_l = (FakeSpawnerController.Type_l)oTypeL;
                  int l = fakespawnercontroller$type_l.preferredSlot == i ? Math.min(k, fakespawnercontroller$type_l.stack.method_7947()) : 0;
                  k -= l;
                  if (l > 0) {
                     this.G.computeIfPresent((Long)entry1.getKey(), (var1x, var2x) -> Math.max(1, var2x - l));
                  }

                  if (fakespawnercontroller$type_l.stack.method_7947() > l) {
                     arraydeque.addLast(
                        new FakeSpawnerController.Type_l(
                           fakespawnercontroller$type_l.preferredSlot,
                           fakespawnercontroller$type_l.stack.method_46651(fakespawnercontroller$type_l.stack.method_7947() - l)
                        )
                     );
                  }
               }

               ((Deque)entry1.getValue()).clear();
               ((Deque)entry1.getValue()).addAll(arraydeque);
            }

            ClientLog.XVoidOps(
               "FakeSpawner",
               "Reservation corrected physical={} item={} old={} available={}; real inventory retained",
               i,
               class_7923.field_41178.method_10221(class_1799x.method_7909()),
               class_1799x.method_7947(),
               j
            );
            VisualInventory.vAsVoid();
         }
      }
   }

   private boolean BAsBoolean(int arg1, int arg2) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      int i = this.IntTableOps();
      return i >= 0 && class_310.field_1724 != null
         ? FakeSpawnerTransaction.nAsBoolean(
            "separate reservation surplus",
            FakeSpawnerTransaction.VAsList(arg1, i, arg2, class_310.field_1724.method_31548().method_5438(arg1).method_7947()),
            VisualInventory::vAsVoid,
            VisualInventory::vAsVoid
         )
         : false;
   }

   public boolean lAsBoolean(class_2338 arg1) {
      return arg1 != null && this.E.containsKey(arg1.method_10063());
   }

   public boolean KAsBoolean(class_2338 arg1) {
      return this.XAsBoolean() && this.S == class_310.method_1551().field_1687 && arg1 != null && this.c.contains(arg1.method_10063());
   }

   public void WAsVoid(class_1268 arg1) {
      class_746 class_746 = class_310.method_1551().field_1724;
      if (class_746 != null) {
         this.Z = arg1;
         this.V = class_746.method_31548().method_67532();
         this.J = class_746.field_6012 + 4;
      }
   }

   public boolean GAsBoolean(class_1268 arg1) {
      class_746 class_746 = class_310.method_1551().field_1724;
      return this.XAsBoolean()
         && class_746 == this.g
         && arg1 == this.Z
         && class_746.field_6012 <= this.J
         && class_746.method_31548().method_67532() == this.V
         && this.CAsBoolean(class_746.method_5998(arg1));
   }

   public void mAsVoid(class_2338 arg1) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (this.XAsBoolean()
         && class_310.field_1687 != null
         && class_310.field_1687.method_8320(arg1).method_26215()
         && this.D6.put(arg1.method_10063(), class_310.field_1687.method_75260() + 10L) == null) {
         this.rAsVoid(arg1);
      }
   }

   public class_2680 mAsBlockState(class_2338 arg1, class_2680 arg2) {
      return this.YAsBlockState(arg1.method_10063(), arg2);
   }

   public class_2680 YAsBlockState(long arg1, class_2680 arg3) {
      return this.M.contains(arg1) && arg3.method_26215() && this.XAsBoolean() && this.S == class_310.method_1551().field_1687
         ? class_2246.field_10260.method_9564()
         : arg3;
   }

   public boolean lAsBoolean(class_2338 arg1, class_1799 arg2, int arg3, boolean arg4) {
      this.IAsVoid();
      if (this.XAsBoolean()
         && arg1 != null
         && !this.lAsBoolean(arg1)
         && this.yAsInt(arg1) > 0
         && this.CAsBoolean(arg2)
         && this.LAsNa(arg2.method_7909()) == this.QAsNa(arg1)
         && !this.vAsBoolean(arg3)
         && !FakeSpawnerTransaction.aAsBoolean()) {
         long i = arg1.method_10063();
         int j = arg4 ? arg2.method_7947() : 1;
         if (j < arg2.method_7947()) {
            int k = this.IntTableOps();
            if (k < 0) {
               return false;
            } else {
               class_1792 class_1792 = arg2.method_7909();
               return FakeSpawnerTransaction.nAsBoolean("single pile addition", FakeSpawnerTransaction.VAsList(arg3, k, j, arg2.method_7947()), () -> {
                  class_310 class_310 = net.minecraft.class_310.method_1551();
                  class_1799 class_1799 = class_310.field_1724.method_31548().method_5438(k);
                  if (this.G.containsKey(i) && class_1799.method_31574(class_1792) && class_1799.method_7947() == j) {
                     this.RAsBoolean(i, k, class_1799, j);
                  }
               }, VisualInventory::vAsVoid);
            }
         } else {
            return this.RAsBoolean(i, arg3, arg2, j);
         }
      } else {
         return false;
      }
   }

   private boolean RAsBoolean(long arg1, int arg3, class_1799 arg4, int arg5) {
      if (!this.mAsBoolean(arg1, new FakeSpawnerController.Type_l(arg3, arg4.method_7972()), false)) {
         return false;
      } else {
         int i = (int)Math.min(2147483647L, (long)this.G.getOrDefault(arg1, 1).intValue() + arg5);
         this.G.put(arg1, i);
         this.f.putIfAbsent(arg1, System.currentTimeMillis());
         this.sAsVoid(class_310.method_1551().field_1687, class_2338.method_10092(arg1));
         this.eAsVoid("You just added another spawner! There are now " + i + " spawners in the stack.");
         this.UAsVoid();
         return true;
      }
   }

   public boolean fAsBoolean() {
      class_746 class_746 = class_310.method_1551().field_1724;
      if (class_746 != null && class_746.method_6047().method_31573(class_3489.field_42614)) {
         class_9304 class_9304 = (class_9304)class_746.method_6047().method_58694(class_9334.field_49633);
         class_6883 class_6883 = class_746.method_73183().method_30349().method_30530(class_7924.field_41265).method_46747(class_1893.field_9099);
         return class_9304 != null && class_9304.method_57536(class_6883) > 0;
      } else {
         return false;
      }
   }

   public boolean BAsBoolean(class_2338 arg1, class_2350 arg2) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (!this.vAsBoolean(arg1)) {
         return false;
      } else {
         long i = arg1.method_10063();
         if (this.i.containsKey(i)) {
            return true;
         } else if (this.fAsBoolean()) {
            this.b.remove(i);
            this.u.remove(i);
            this.B.remove(i);
            return false;
         } else if (this.B.contains(i)) {
            return true;
         } else {
            int j = class_310.field_1724.field_6012;
            long k = arg1.method_10063();
            if (this.Do.getOrDefault(k, -1) == j) {
               return true;
            } else {
               this.Do.put(k, j);
               this.b.computeIfAbsent(i, var1x -> j);
               double d0 = class_310.field_1724.method_31549().field_7477
                  ? 1.0
                  : class_2246.field_10260.method_9564().method_26165(class_310.field_1724, class_310.field_1687, arg1);
               double PDoubleOps = Math.min(1.0, this.u.getOrDefault(i, 0.0) + d0);
               this.u.put(i, PDoubleOps);
               this.HAsVoid(class_310, arg1, arg2, PDoubleOps);
               if (PDoubleOps >= 1.0) {
                  this.b.remove(i);
                  this.u.remove(i);
                  this.B.add(i);
                  this.i.put(i, j + 4);
                  this.RAsVoid(arg1);
                  this.ZAsVoid(arg1, arg2);
                  this.mAsVoid(arg1, true);
                  this.rAsVoid(arg1);
               }

               return true;
            }
         }
      }
   }

   private void AAsVoid() {
      class_310 class_310 = net.minecraft.class_310.method_1551();

      for (Entry entry : new ArrayList<>(this.i.entrySet())) {
         if (class_310.field_1724.field_6012 >= (Integer)entry.getValue()) {
            this.i.remove(entry.getKey());
            this.rAsVoid(class_2338.method_10092((Long)entry.getKey()));
            this.eAsVoid("You cannot break spawners without a silk touch!");
         }
      }

      if (!class_310.field_1690.field_1886.method_1434()) {
         for (long i : this.b.keySet()) {
            this.RAsVoid(class_2338.method_10092(i));
         }

         this.b.clear();
         this.u.clear();
         this.B.clear();
      } else {
         this.b.keySet().removeIf(arg2 -> {
            int j = class_310.field_1765 instanceof class_3965 class_3965 && class_3965.method_17777().method_10063() == arg2 ? 0 : 1;
            if (j != 0) {
               this.RAsVoid(class_2338.method_10092(arg2));
            }

            return j != 0;
         });
      }
   }

   public boolean sAsBoolean(class_2338 arg1) {
      if (this.BAsBoolean(arg1, null)) {
         return true;
      } else {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         if (this.XAsBoolean() && class_310 != null && class_310.field_1687 != null && class_310.field_1724 != null && arg1 != null) {
            if (this.MAsBoolean(class_310.field_1687.method_8320(arg1)) && this.yAsInt(arg1) > this.KAsInt()) {
               long i = arg1.method_10063();
               this.l.putIfAbsent(i, 0.0F);
               this.HAsVoid(class_310, arg1, null, 0.0);
               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   public boolean KAsBoolean(class_2338 arg1, class_2350 arg2) {
      if (this.BAsBoolean(arg1, arg2)) {
         return true;
      } else {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         if (this.XAsBoolean() && class_310 != null && class_310.field_1687 != null && class_310.field_1724 != null && arg1 != null) {
            if (this.vAsBoolean(arg1) && class_310.field_1724.field_6012 < this.w) {
               return true;
            } else if (this.MAsBoolean(class_310.field_1687.method_8320(arg1)) && this.yAsInt(arg1) > this.KAsInt()) {
               long i = arg1.method_10063();
               int j = class_310.field_1724.field_6012;
               if (this.Do.getOrDefault(i, -1) == j) {
                  return true;
               } else {
                  this.Do.put(i, j);
                  float f = class_310.field_1724.method_31549().field_7477
                     ? 1.0F
                     : class_2246.field_10260.method_9564().method_26165(class_310.field_1724, class_310.field_1687, arg1);
                  float f1 = Math.min(1.0F, this.l.getOrDefault(i, 0.0F) + f);
                  this.l.put(i, f1);
                  this.HAsVoid(class_310, arg1, arg2, f1);
                  if (f1 >= 1.0F) {
                     if (this.NAsBoolean(arg1, this.KAsInt())) {
                        this.w = j + 5;
                        this.mAsVoid(arg1, true);
                     }

                     this.l.remove(i);
                     this.Q.remove(i);
                     this.RAsVoid(arg1);
                  }

                  return true;
               }
            } else {
               if (arg1 != null) {
                  this.l.remove(arg1.method_10063());
                  this.Q.remove(arg1.method_10063());
                  this.RAsVoid(arg1);
               }

               return false;
            }
         } else {
            if (arg1 != null) {
               this.l.remove(arg1.method_10063());
               this.Q.remove(arg1.method_10063());
               this.RAsVoid(arg1);
            }

            return false;
         }
      }
   }

   public void gAsVoid(class_2338 arg1) {
      if (arg1 != null && this.Dx.contains(arg1.method_10063())) {
         ItemEntityPickup.xAsVoid(arg1);
      }

      if (arg1 != null && this.c.contains(arg1.method_10063())) {
         this.X.put(arg1.method_10063(), new FakeSpawnerController.Type_x(arg1.method_10062(), System.currentTimeMillis() + 10000L));
      }

      if (arg1 != null && this.yAsInt(arg1) > 0) {
         this.X.put(arg1.method_10063(), new FakeSpawnerController.Type_x(arg1.method_10062(), System.currentTimeMillis() + 10000L));
         int i = this.G.getOrDefault(arg1.method_10063(), 0);
         FakeSpawnerController.Type_l fakespawnercontroller$type_l = this.hAsMa_Type_l(arg1.method_10063(), i);
         this.NAsVoid(arg1.method_10063(), i);
         this.ChunkRegionHelper(new class_1799(this.SAsItem(arg1.method_10063()), 1), 1);
         VisualInventory.vAsVoid();
         this.l.remove(arg1.method_10063());
         this.Q.remove(arg1.method_10063());
         this.RAsVoid(arg1);
      }
   }

   private int KAsInt() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      return class_310.field_1724 != null && (class_310.field_1724.method_5715() || class_310.field_1690.field_1832.method_1434()) ? 64 : 1;
   }

   public boolean cAsBoolean(class_2338 arg1) {
      return this.NAsBoolean(arg1, 64);
   }

   private boolean NAsBoolean(class_2338 arg1, int arg2) {
      if (this.lAsBoolean(arg1)) {
         return false;
      } else if (this.vAsBoolean(arg1)) {
         long i = arg1.method_10063();
         int j = this.G.getOrDefault(i, 0);
         if (j <= 0) {
            return false;
         } else {
            int k = Math.min(arg2, j);
            Deque deque = this.N.get(i);
            if (deque != null && !deque.isEmpty()) {
               class_1799 class_1799 = class_310.method_1551()
                  .field_1724
                  .method_31548()
                  .method_5438(((FakeSpawnerController.Type_l)deque.getLast()).preferredSlot);
               int l = 0;

               for (Object oTypeL : deque.reversed()) {
                  FakeSpawnerController.Type_l fakespawnercontroller$type_l = (FakeSpawnerController.Type_l)oTypeL;
                  if (!class_1799.method_31577(
                     class_1799, class_310.method_1551().field_1724.method_31548().method_5438(fakespawnercontroller$type_l.preferredSlot)
                  )) {
                     break;
                  }

                  l += fakespawnercontroller$type_l.stack.method_7947();
               }

               if (l < k && l < j - 1) {
                  k = l;
               }
            }

            if (!this.mAsBoolean(i, k)) {
               return false;
            } else {
               this.NAsVoid(i, k);
               return true;
            }
         }
      } else {
         return false;
      }
   }

   private void NAsVoid(long arg1, int arg3) {
      int i = Math.max(0, this.G.getOrDefault(arg1, 0) - arg3);
      class_2338 class_2338 = net.minecraft.class_2338.method_10092(arg1);
      if (i > 0) {
         this.G.put(arg1, i);
         this.f.put(arg1, System.currentTimeMillis());
      } else {
         this.c.add(arg1);
         this.G.remove(arg1);
         this.E.remove(arg1);
         this.f.remove(arg1);
         this.d.remove(arg1);
         this.N.remove(arg1);
         this.nAsVoid(arg1);
         this.rAsVoid(class_2338);
         if (class_2338.equals(this.k)) {
            this.k = null;
         }
      }

      this.X.put(arg1, new FakeSpawnerController.Type_x(class_2338.method_10062(), System.currentTimeMillis() + 10000L));
      this.UAsVoid();
   }

   public boolean vAsBoolean(class_2338 arg1) {
      if (arg1 == null) {
         return false;
      } else {
         long i = arg1.method_10063();
         return this.G.getOrDefault(i, 0) > 0 && !this.e.contains(i) && this.S == class_310.method_1551().field_1687 && this.XAsBoolean();
      }
   }

   public FakeSpawnerController.Type_d PAsMa_Type_d(class_2338 arg1, class_3414 arg2, float arg3, float arg4) {
      if (arg1 != null && arg2 != null && this.vAsBoolean(arg1)) {
         class_2680 class_2680 = ((class_1747)this.SAsItem(arg1.method_10063())).method_7711().method_9564();
         if (class_2680 == null) {
            return null;
         } else {
            class_2498 class_2498 = class_2680.method_26231();
            class_2498 class_2498x = class_2246.field_10260.method_9564().method_26231();
            if (SAsBoolean(arg2, class_2498.method_10598())) {
               return new FakeSpawnerController.Type_d(
                  class_2498x.method_10598(), (class_2498x.method_10597() + 1.0F) / 2.0F, class_2498x.method_10599() * 0.8F
               );
            } else if (SAsBoolean(arg2, class_2498.method_10595())) {
               return new FakeSpawnerController.Type_d(
                  class_2498x.method_10595(), (class_2498x.method_10597() + 1.0F) / 2.0F, class_2498x.method_10599() * 0.8F
               );
            } else {
               return SAsBoolean(arg2, class_2498.method_10596())
                  ? new FakeSpawnerController.Type_d(class_2498x.method_10596(), (class_2498x.method_10597() + 1.0F) / 8.0F, class_2498x.method_10599() * 0.5F)
                  : null;
            }
         }
      } else {
         return null;
      }
   }

   private static boolean SAsBoolean(class_3414 arg0, class_3414 arg1) {
      return arg0 == arg1 || arg0.comp_3319().equals(arg1.comp_3319());
   }

   private void sAsVoid(class_1937 arg1, class_2338 arg2) {
      if (arg1 != null && arg2 != null && this.vAsBoolean(arg2)) {
         class_2498 class_2498 = class_2246.field_10260.method_9564().method_26231();
         arg1.method_8486(
            arg2.method_10263() + 0.5,
            arg2.method_10264() + 0.5,
            arg2.method_10260() + 0.5,
            class_2498.method_10598(),
            class_3419.field_15245,
            (class_2498.method_10597() + 1.0F) / 2.0F,
            class_2498.method_10599() * 0.8F,
            false
         );
      }
   }

   private void mAsVoid(class_2338 arg1, boolean arg2) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310 != null && class_310.field_1687 != null && arg1 != null && this.vAsBoolean(arg1)) {
         class_2498 class_2498 = class_2246.field_10260.method_9564().method_26231();
         class_310.field_1687
            .method_8486(
               arg1.method_10263() + 0.5,
               arg1.method_10264() + 0.5,
               arg1.method_10260() + 0.5,
               arg2 ? class_2498.method_10595() : class_2498.method_10596(),
               class_3419.field_15245,
               (class_2498.method_10597() + 1.0F) / (arg2 ? 2.0F : 8.0F),
               class_2498.method_10599() * (arg2 ? 0.8F : 0.5F),
               false
            );
      }
   }

   public class_2680 QAsBlockState(class_2338 arg1, class_2680 arg2) {
      return this.AAsBlockState(arg1, arg2);
   }

   public class_2636 KAsMobSpawnerBlockEntity(class_1937 arg1, class_2338 arg2) {
      Map map = this.v;
      if (arg1 != null && arg1 == this.S && this.vAsBoolean(arg2) && !this.i.containsKey(arg2.method_10063())) {
         long i = arg2.method_10063();
         class_2636 class_2636 = (class_2636)map.get(i);
         if (class_2636 == null && class_310.method_1551().method_18854()) {
            class_2636 = new class_2636(arg2.method_10062(), class_2246.field_10260.method_9564());
            class_2636.method_46408(this.QAsNa(arg2).w, arg1.method_8409());
            class_2636.method_31662(arg1);
            class_2636.method_11390().method_8283(arg1, arg2);
            map.put(i, class_2636);
            ((List)this.n.computeIfAbsent(class_1923.method_8331(arg2.method_10263() >> 4, arg2.method_10260() >> 4), arg0 -> new ArrayList())).add(class_2636);
         }

         return map == this.v && arg1 == this.S && this.vAsBoolean(arg2) ? class_2636 : null;
      } else {
         return null;
      }
   }

   private void rAsVoid(class_2338 arg1) {
      this.bAsVoid();
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310 != null && class_310.field_1687 != null && class_310.field_1687 == this.S) {
         this.m++;
         class_310.field_1769
            .method_18146(
               arg1.method_10263() - 1,
               arg1.method_10264() - 1,
               arg1.method_10260() - 1,
               arg1.method_10263() + 1,
               arg1.method_10264() + 1,
               arg1.method_10260() + 1
            );
      }
   }

   public Collection<class_2636> jAsCollection(class_1937 arg1) {
      return (Collection<class_2636>)(arg1 == this.S && this.XAsBoolean() ? this.v.values() : List.of());
   }

   private void nAsVoid(long arg1) {
      class_2636 class_2636 = this.v.remove(arg1);
      if (class_2636 != null) {
         class_2338 class_2338 = class_2636.method_11016();
         long i = class_1923.method_8331(class_2338.method_10263() >> 4, class_2338.method_10260() >> 4);
         List list = (List)this.n.get(i);
         if (list != null) {
            list.remove(class_2636);
            if (list.isEmpty()) {
               this.n.remove(i);
            }
         }
      }
   }

   public Collection<class_2636> gAsCollection(class_1937 arg1, class_243 arg2, int arg3) {
      if (arg1 == this.S && this.XAsBoolean() && !this.n.isEmpty()) {
         ArrayList arraylist = null;
         int i = class_3532.method_15357(arg2.field_1352 - arg3) >> 4;
         int j = class_3532.method_15357(arg2.field_1352 + arg3) >> 4;
         int k = class_3532.method_15357(arg2.field_1350 - arg3) >> 4;
         int l = class_3532.method_15357(arg2.field_1350 + arg3) >> 4;

         for (int i1 = i; i1 <= j; i1++) {
            for (int j1 = k; j1 <= l; j1++) {
               List list = (List)this.n.get(class_1923.method_8331(i1, j1));
               if (list != null) {
                  if (arraylist == null) {
                     arraylist = new ArrayList();
                  }

                  arraylist.addAll(list);
               }
            }
         }

         return (Collection<class_2636>)(Collection<?>)(arraylist == null ? List.of() : arraylist);
      } else {
         return List.of();
      }
   }

   public boolean UAsBoolean(class_2586 arg1) {
      if (arg1 instanceof class_2636 class_2636) {
         class_2338 class_2338 = class_2636.method_11016();
         if (class_2338 == null) {
            return false;
         } else {
            class_2636 class_2636x = this.v.get(class_2338.method_10063());
            return class_2636x == arg1;
         }
      } else {
         return false;
      }
   }

   public void AAsVoid(String arg1, class_2338 arg2, class_2586 arg3) {
      if (Boolean.getBoolean("lunex.debug") && arg2 != null) {
         this.pAsVoid(
            "request:" + arg1 + ":" + arg2.method_10063(),
            1500L,
            "{} requested fake block entity pos={} result={} count={}",
            arg1,
            arg2,
            arg3 != null ? arg3.getClass().getSimpleName() : "null",
            this.yAsInt(arg2)
         );
      }
   }

   public void qAsVoid(String arg1, class_2338 arg2, String arg3) {
      if (Boolean.getBoolean("lunex.debug")) {
         if (arg2 == null) {
            this.pAsVoid("render:" + arg1, 1500L, "renderer {} {}", arg1, arg3);
         } else {
            this.pAsVoid("render:" + arg1 + ":" + arg2.method_10063(), 1500L, "renderer {} pos={} count={} {}", arg1, arg2, this.yAsInt(arg2), arg3);
         }
      }
   }

   public void DAsVoid(class_2818 arg1, Collection<class_2338> arg2) {
      this.IAsVoid();
      this.PlayerActionHandler();
      if (this.XAsBoolean() && arg1 != null) {
         int i = arg1.method_12004().field_9181;
         int j = arg1.method_12004().field_9180;
         int k = i << 4;
         int l = j << 4;
         int i1 = k + 15;
         int j1 = l + 15;
         class_2339 class_2339 = new class_2339();
         HashSet hashset = new HashSet<>(this.G.keySet());
         hashset.addAll(this.c);

         for (Object oLong : hashset) {
            Long olong = (Long)oLong;
            class_2338 class_2338 = net.minecraft.class_2338.method_10092(olong);
            int k1 = class_2338.method_10263();
            int l1 = class_2338.method_10260();
            if (k1 >= k && k1 <= i1 && l1 >= l && l1 <= j1) {
               class_2339.method_10103(k1, class_2338.method_10264(), l1);
               if (!arg1.method_12200().method_31606(class_2339)) {
                  this.zAsVoid(
                     class_2339,
                     arg1.method_38259(arg1.method_31602(class_2339.method_10264()))
                        .method_12254(class_2339.method_10263() & 15, class_2339.method_10264() & 15, class_2339.method_10260() & 15)
                  );
               }
            }
         }

         if (arg2 != null) {
            for (class_2338 class_2338 : new ArrayList<>(arg2)) {
               if (class_2338 != null) {
                  this.zAsVoid(class_2338, arg1.method_8320(class_2338));
               }
            }
         }
      }
   }

   public void Obf_5819aee9() {
      long i = Boolean.getBoolean("lunex.debug") ? System.nanoTime() : 0L;
      this.IAsVoid();
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310 != null && class_310.field_1687 != null && class_310.field_1724 != null && this.XAsBoolean()) {
         this.WAsVoid(class_310);
         this.PAsVoid();

         for (Entry entry : this.D6.entrySet()) {
            if (class_310.field_1687.method_75260() >= (Long)entry.getValue()) {
               this.D6.remove(entry.getKey());
               this.rAsVoid(class_2338.method_10092((Long)entry.getKey()));
            }
         }

         this.AAsVoid();
         if (!this.X.isEmpty() || !this.l.isEmpty() || !this.c.isEmpty()) {
            for (class_1297 class_1297 : class_310.field_1687.method_18112()) {
               if (class_1297 instanceof class_1542 class_1542) {
                  this.FAsBoolean(class_1542);
               }
            }
         }

         this.vAsVoid();
         this.X.entrySet().removeIf(arg0 -> arg0.getValue().untilMs < System.currentTimeMillis());
         this.D.removeIf(var1x -> !(class_310.field_1687.method_8469(var1x) instanceof class_1542));
         FakeSpawnerTransaction.LAsVoid();
         this.sAsVoid();

         for (Entry entry1 : new ArrayList<>(this.E.entrySet())) {
            if (!this.G.containsKey(entry1.getKey()) && System.currentTimeMillis() - ((FakeSpawnerController.Type_b)entry1.getValue()).createdAtMs > 5000L) {
               this.zAsVoid(class_2338.method_10092((Long)entry1.getKey()), null);
            }
         }

         if (!class_310.field_1690.field_1886.method_1434()) {
            for (Long olong : new ArrayList<>(this.l.keySet())) {
               this.RAsVoid(class_2338.method_10092(olong));
            }

            this.l.clear();
            this.Q.clear();
         }

         for (Long olong1 : new ArrayList<>(this.l.keySet())) {
            if (!(class_310.field_1765 instanceof class_3965 class_3965 && class_3965.method_17777().equals(class_2338.method_10092(olong1)))) {
               this.RAsVoid(class_2338.method_10092(olong1));
               this.l.remove(olong1);
               this.Q.remove(olong1);
            }
         }

         if (class_310 != null && class_310.field_1687 != null && class_310.field_1724 != null && this.XAsBoolean()) {
            for (class_2586 class_2586 : this.gAsCollection(class_310.field_1687, class_310.field_1724.method_73189(), 32)) {
               if (class_2586 instanceof class_2636 class_2636
                  && class_2636.method_11016() != null
                  && class_310.field_1687.method_22340(class_2636.method_11016())
                  && this.vAsBoolean(class_2636.method_11016())
                  && class_2636.method_11016().method_19770(class_310.field_1724.method_73189()) <= 1024.0) {
                  class_2636.method_31696(class_310.field_1687, class_2636.method_11016(), class_2636.method_11010(), class_2636);
               }
            }

            long j = class_310.field_1687.method_75260();

            for (class_2338 class_2338 : this.IAsList(class_310.field_1724.method_24515(), 16, 8)) {
               if ((j + Math.floorMod(class_2338.method_10063(), 3L)) % 20L == 0L) {
                  this.ItemStackHelper(class_310.field_1687, class_2338);
               }
            }
         } else {
            for (Long olong2 : new ArrayList<>(this.l.keySet())) {
               this.RAsVoid(class_2338.method_10092(olong2));
            }

            this.l.clear();
            this.Q.clear();
         }

         if (i != 0L) {
            long k = System.nanoTime() - i;
            long l = System.currentTimeMillis();
            if (l >= this.F) {
               this.F = l + 5000L;
               this.VAsVoid(
                  "Work counters: piles={} reservations={} mappingRebuilds={} terrainInvalidations={} inventoryUpdates={} renderCandidates={} renderExtractions={} displayCopies={} tickMicros={}",
                  this.G.size(),
                  this.C.size(),
                  VisualInventory.jAsLong(),
                  this.m,
                  this.O,
                  this.W,
                  this.R,
                  this.o,
                  k / 1000L
               );
            }

            if (k > 5000000L) {
               this.pAsVoid("tick-spike", 2000L, "Client tick CPU spike micros={} piles={} reservations={}", k / 1000L, this.G.size(), this.C.size());
            }
         }
      } else {
         this.rAsVoid();
      }
   }

   public int yAsInt(class_2338 arg1) {
      return !this.vAsBoolean(arg1) ? 0 : this.G.getOrDefault(arg1.method_10063(), 0);
   }

   public List<class_2338> IAsList(class_2338 arg1, int arg2, int arg3) {
      ArrayList arraylist = new ArrayList();
      if (this.XAsBoolean() && arg1 != null && !this.G.isEmpty()) {
         int i = arg1.method_10263();
         int j = arg1.method_10264();
         int k = arg1.method_10260();

         for (class_2636 class_2636 : this.gAsCollection(this.S, class_243.method_24953(arg1), arg2 + 1)) {
            class_2338 class_2338 = class_2636.method_11016();
            if (this.vAsBoolean(class_2338)
               && Math.abs(class_2338.method_10263() - i) <= arg2
               && Math.abs(class_2338.method_10264() - j) <= arg3
               && Math.abs(class_2338.method_10260() - k) <= arg2) {
               arraylist.add(class_2338);
            }
         }

         return arraylist;
      } else {
         return arraylist;
      }
   }

   public boolean FAsBoolean(class_1542 arg1) {
      if (this.XAsBoolean() && arg1 != null && this.HAsBoolean(arg1.method_6983()) && !Sha256Digest.RAsBoolean(arg1.method_6983())) {
         long i = System.currentTimeMillis();
         if (this.D.contains(arg1.method_5628())) {
            return true;
         } else {
            HashSet hashset = new HashSet<>(this.c);
            hashset.addAll(this.l.keySet());

            for (Object oLong : hashset) {
               long j = (Long)oLong;
               class_2338 class_2338 = net.minecraft.class_2338.method_10092(j);
               if (arg1.method_5649(class_2338.method_10263() + 0.5, class_2338.method_10264() + 0.5, class_2338.method_10260() + 0.5) <= 4.84) {
                  this.D.add(arg1.method_5628());
                  return true;
               }
            }

            this.X.entrySet().removeIf(var2xx -> var2xx.getValue().untilMs < i);

            for (FakeSpawnerController.Type_x fakespawnercontroller$type_x : this.X.values()) {
               double d0 = fakespawnercontroller$type_x.pos.method_10263() + 0.5 - arg1.method_23317();
               double PDoubleOps = fakespawnercontroller$type_x.pos.method_10264() + 0.5 - arg1.method_23318();
               double d2 = fakespawnercontroller$type_x.pos.method_10260() + 0.5 - arg1.method_23321();
               if (d0 * d0 + PDoubleOps * PDoubleOps + d2 * d2 <= 4.840000000000001) {
                  this.D.add(arg1.method_5628());
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   public boolean hAsBoolean(class_1542 arg1) {
      return this.FAsBoolean(arg1);
   }

   public class_1799 XAsItemStack(class_1799 arg1) {
      if (!this.DAsBoolean(arg1)) {
         return arg1;
      } else {
         class_1799 class_1799 = new class_1799(class_1802.field_8849, arg1.method_7947());
         class_1799.method_57379(class_9334.field_49631, this.RAsText(arg1));
         class_1799.method_57379(class_9334.field_49632, new class_9290(List.of(RAsMutableText(this.LAsNa(arg1.method_7909()).g, class_124.field_1054))));
         if (this.qAsBoolean()) {
            class_1799.method_57379(class_9334.field_49641, true);
         }

         return class_1799;
      }
   }

   public class_1799 gAsItemStack(class_1799 arg1) {
      return arg1;
   }

   public boolean lAsBoolean(class_1799 arg1) {
      return this.XAsBoolean() && arg1 != null && !arg1.method_7960() && !AuctionMenuText.nAsBoolean(arg1) && this.MAsBoolean(arg1) && this.mAsLong(arg1) > 0L;
   }

   public class_2561 EAsText(long arg1) {
      return RAsMutableText("~", class_124.field_1063)
         .method_10852(iAsMutableText("$ ", 65280))
         .method_10852(RAsMutableText(this.GAsString(arg1), class_124.field_1068));
   }

   public class_2561 sAsText(class_1799 arg1) {
      return this.OAsText(this.QAsLong(arg1));
   }

   public class_2561 SAsText(class_1799 arg1) {
      long i = this.mAsLong(arg1);
      long j = Math.max(1L, (i + 63L) / 64L);
      return RAsMutableText("Contains: " + j + " stack(s)", class_124.field_1068);
   }

   public class_2561 SAsText() {
      return RAsMutableText("Left Shift", class_124.field_1065)
         .method_10852(RAsMutableText(": ", class_124.field_1065))
         .method_10852(RAsMutableText("view contents", class_124.field_1068));
   }

   public class_2561 nAsText() {
      return RAsMutableText("Left Alt + Left Shift", class_124.field_1065)
         .method_10852(RAsMutableText(": ", class_124.field_1065))
         .method_10852(RAsMutableText("view contents", class_124.field_1068));
   }

   public class_2561 kAsText() {
      return RAsMutableText("Left Control", class_124.field_1065)
         .method_10852(RAsMutableText(": ", class_124.field_1065))
         .method_10852(RAsMutableText("lock tooltip", class_124.field_1068));
   }

   public List<class_2561> BAsList(class_1799 arg1, boolean arg2) {
      ArrayList arraylist = new ArrayList();
      arraylist.add(arg1.method_7964());
      arraylist.add(this.sAsText(arg1));
      if (!arg2) {
         return arraylist;
      } else {
         boolean flag = this.lAsBoolean(341);
         boolean flag1 = this.lAsBoolean(340);
         boolean flag2 = this.lAsBoolean(342);
         if (flag) {
            return arraylist;
         } else if (flag1 && flag2) {
            arraylist.add(this.kAsText());
            return arraylist;
         } else if (flag1) {
            arraylist.add(this.SAsText(arg1));
            arraylist.add(this.nAsText());
            arraylist.add(this.kAsText());
            return arraylist;
         } else {
            arraylist.add(this.SAsText(arg1));
            arraylist.add(this.SAsText());
            return arraylist;
         }
      }
   }

   public class_2561 ZAsText() {
      FakeSpawner fakespawner = FakeSpawner.kAsFakeSpawner();
      String s = fakespawner != null ? fakespawner.oAsString() : "§dSpawner";
      return iAsText(s);
   }

   public class_2561 RAsText(class_1799 arg1) {
      class_2561 class_2561 = (class_2561)arg1.method_58694(class_9334.field_49631);
      if (class_2561 != null) {
         return net.minecraft.class_2561.method_43470(class_2561.getString()).method_27695(new class_124[]{class_124.field_1068, class_124.field_1056});
      } else {
         SpawnerEntityCatalog spawnerentitycatalog = this.LAsNa(arg1.method_7909());
         return RAsMutableText("Spawner", class_124.field_1076);
      }
   }

   public List<class_2561> QAsList(int arg1, boolean arg2, boolean arg3) {
      return this.SAsList(new class_1799(this.lAsItem(), arg1), arg2, arg3);
   }

   public List<class_2561> SAsList(class_1799 arg1, boolean arg2, boolean arg3) {
      int i = arg1.method_7947();
      ArrayList arraylist = new ArrayList();
      arraylist.add(RAsMutableText(this.LAsNa(arg1.method_7909()).g, class_124.field_1054));
      if (arg2) {
         arraylist.add(
            RAsMutableText("~", class_124.field_1063)
               .method_10852(iAsMutableText("$ ", 65280))
               .method_10852(RAsMutableText(this.CAsString(i), class_124.field_1068))
         );
      }

      arraylist.add(class_2561.method_43473());
      arraylist.add(RAsMutableText("Interact with Spawn Egg:", class_124.field_1080));
      arraylist.add(RAsMutableText(" Sets Mob Type", class_124.field_1078));
      if (arg3) {
         arraylist.add(RAsMutableText("minecraft:spawner", class_124.field_1063));
         arraylist.add(RAsMutableText("13 component(s)", class_124.field_1063));
      }

      return arraylist;
   }

   public boolean NAsBoolean() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310 == null) {
         return false;
      } else if (class_310.field_1755 instanceof class_465 class_465) {
         class_2561 class_2561 = class_465.method_25440();
         return class_2561 == null ? false : class_2561.getString().toLowerCase(Locale.ROOT).contains("shulker");
      } else {
         return false;
      }
   }

   public boolean qAsBoolean() {
      FakeSpawner fakespawner = FakeSpawner.kAsFakeSpawner();
      return fakespawner != null && fakespawner.EAsBoolean();
   }

   public void NAsVoid() {
      this.lAsVoid(this.k);
   }

   public void lAsVoid(class_2338 arg1) {
      this.IAsVoid();
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (this.XAsBoolean() && class_310 != null && class_310.field_1687 != null && class_310.field_1724 != null) {
         this.k = arg1 == null ? null : arg1.method_10062();
         long i = this.wAsLong(arg1);
         int j = this.hAsInt(arg1);
         SpawnerEntityCatalog spawnerentitycatalog = this.QAsNa(arg1);
         FakeSpawnerController.Type_m fakespawnercontroller$type_m = this.wAsMa_Type_m(i, j, spawnerentitycatalog);
         Map<class_1792, Integer> map = arg1 == null ? Map.of() : this.d.getOrDefault(arg1.method_10063(), Map.of());
         fakespawnercontroller$type_m = new FakeSpawnerController.Type_m(
            Math.max(0, fakespawnercontroller$type_m.l - map.getOrDefault(spawnerentitycatalog.a, 0) - ShopPurchaseController.kAsInt(spawnerentitycatalog.a)),
            Math.max(0, fakespawnercontroller$type_m.v - map.getOrDefault(spawnerentitycatalog.o, 0) - ShopPurchaseController.kAsInt(spawnerentitycatalog.o)),
            fakespawnercontroller$type_m.B,
            fakespawnercontroller$type_m.r
         );
         String s = j + " " + tAsString(spawnerentitycatalog.g.toLowerCase(Locale.ROOT) + " spawner" + (j == 1 ? "" : "s"));
         class_1277 class_1277 = new class_1277(54);
         int k = 0;
         k = uAsInt(class_1277, k, spawnerentitycatalog.a, fakespawnercontroller$type_m.l);
         uAsInt(class_1277, k, spawnerentitycatalog.o, fakespawnercontroller$type_m.v);
         class_1277.method_5447(
            48,
            TAsItemStack(
               class_1802.field_8695.method_7854(),
               RAsMutableText("Sell All", class_124.field_1068),
               List.of(RAsMutableText("Click to sell all loot", class_124.field_1080).method_27692(class_124.field_1056))
            )
         );
         class_1277.method_5447(
            49,
            TAsItemStack(
               spawnerentitycatalog.AAsItemStack(),
               mAsText(j + " " + spawnerentitycatalog.g.toLowerCase(Locale.ROOT) + " spawner" + (j == 1 ? "" : "s"), 64648),
               this.pAsList(fakespawnercontroller$type_m, spawnerentitycatalog)
            )
         );
         class_1277.method_5447(
            50,
            TAsItemStack(
               class_1802.field_8878.method_7854(),
               RAsMutableText("Drop Loot", class_124.field_1068),
               List.of(RAsMutableText("Click to drop all loot on the page", class_124.field_1080).method_27692(class_124.field_1056))
            )
         );
         class_1707 class_1707 = new class_1707(class_3917.field_17327, 0, class_310.field_1724.method_31548(), class_1277, 6);
         class_310.method_1507(new SpawnerLootScreen(class_1707, class_310.field_1724.method_31548(), class_2561.method_43470(s), arg1));
      }
   }

   public void oAsVoid(class_2338 arg1, class_1792 arg2, int arg3) {
      if (arg1 != null && arg2 != null && arg3 > 0) {
         this.d.computeIfAbsent(arg1.method_10063(), arg0 -> new HashMap<>()).merge(arg2, arg3, Integer::sum);
      }
   }

   public long QAsLong(class_1799 arg1) {
      if (!this.XAsBoolean() || arg1.method_7960() || AuctionMenuText.nAsBoolean(arg1)) {
         return 0L;
      } else if (this.HAsBoolean(arg1)) {
         return arg1.method_7947() * 1000L;
      } else if (SpawnerEntityCatalog.oAsBoolean(arg1.method_7909())) {
         return this.WAsLong(arg1.method_7909(), arg1.method_7947());
      } else {
         class_9288 class_9288 = (class_9288)arg1.method_58694(class_9334.field_49622);
         return class_9288 == null
            ? 0L
            : StreamSupport.<class_1799>stream(class_9288.method_59715().spliterator(), false).mapToLong(this::QAsLong).sum() * arg1.method_7947();
      }
   }

   public class_2561 OAsText(long arg1) {
      double d0 = arg1 >= 1000000000L ? 1.0E9 : (arg1 >= 1000000L ? 1000000.0 : (arg1 >= 1000L ? 1000.0 : 1.0));
      String s = d0 == 1.0E9 ? "B" : (d0 == 1000000.0 ? "M" : (d0 == 1000.0 ? "K" : ""));
      return RAsMutableText("~", class_124.field_1063)
         .method_10852(iAsMutableText("$ ", 65280))
         .method_10852(RAsMutableText(SAsString(arg1 / d0, d0 == 1.0 ? 0 : 1) + s, class_124.field_1068));
   }

   public long LAsLong(int arg1) {
      return this.WAsLong(class_1802.field_8606, arg1);
   }

   public long WAsLong(class_1792 arg1, int arg2) {
      Double d0 = FakeSpawner.kAsFakeSpawner().bAsDouble2(class_7923.field_41178.method_10221(arg1).toString());
      if (d0 != null) {
         return Math.round(d0 * Math.max(0, arg2));
      } else {
         String s = class_7923.field_41178.method_10221(arg1).method_12832().replace('_', ' ');
         DonutAuctionApi donutauctionapi = DonutAuctionApi.ZAsA6();
         donutauctionapi.vAsVoid(s, arg0 -> {});
         double PDoubleOps = this.s.getOrDefault(arg1, (double)donutauctionapi.WAsLong(s));
         return Math.round(PDoubleOps * Math.max(0, arg2));
      }
   }

   public void vAsVoid() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310.field_1724 != null
         && class_310.field_1755 != null
         && class_310.field_1755.method_25440().getString().toLowerCase(Locale.ROOT).contains("order")) {
         class_1703 class_1703 = class_310.field_1724.field_7512;
         HashMap<class_1792, Double> hashmap = new HashMap<>();

         for (class_1735 class_1735 : class_1703.field_7761) {
            if (class_1735.field_7871 != class_310.field_1724.method_31548()) {
               class_1799 class_1799 = class_1735.method_7677();
               if (SpawnerEntityCatalog.oAsBoolean(class_1799.method_7909())) {
                  class_9290 class_9290 = (class_9290)class_1799.method_58694(class_9334.field_49632);
                  if (class_9290 != null) {
                     for (class_2561 class_2561 : class_9290.comp_2400()) {
                        String s = class_2561.getString().toLowerCase(Locale.ROOT);
                        if (s.contains("each") || s.contains("per item") || s.contains("unit price")) {
                           Matcher matcher = Pattern.compile("\\$\\s*([0-9][0-9,]*(?:\\.[0-9]+)?)\\s*([kmb]?)").matcher(s);
                           if (matcher.find()) {
                              double d0 = Double.parseDouble(matcher.group(1).replace(",", ""));
                              String s1 = matcher.group(2);

                              d0 *= switch (s1) {
                                 case "k" -> 1000;
                                 case "m" -> 1000000;
                                 case "b" -> 1000000000;
                                 default -> 1;
                              };
                              if (Double.isFinite(d0) && d0 > 0.0) {
                                 hashmap.merge(class_1799.method_7909(), d0, Math::max);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         hashmap.forEach((var1x, var2x) -> this.s.merge(var1x, var2x, Math::max));
      }
   }

   public int eAsInt() {
      return this.uAsInt(class_1802.field_8606);
   }

   private boolean BAsBoolean(class_1799 arg1) {
      if (arg1.method_57826(class_9334.field_49631)) {
         return false;
      } else {
         FakeSpawner fakespawner = FakeSpawner.kAsFakeSpawner();

         for (SpawnerEntityCatalog spawnerentitycatalog : SpawnerEntityCatalog.values()) {
            String s = fakespawner.zAsString(spawnerentitycatalog.ordinal());
            if (s != null && !s.isBlank() && arg1.method_31574(spawnerentitycatalog.a)) {
               return true;
            }
         }

         return false;
      }
   }

   private int uAsInt(class_1792 arg1) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (this.XAsBoolean() && class_310.field_1724 != null) {
         int i = -1;
         int j = 0;

         for (int k = 0; k < 36; k++) {
            class_1799 class_1799 = class_310.field_1724.method_31548().method_5438(k);
            if (class_1799.method_31574(arg1) && !class_1799.method_57826(class_9334.field_49631) && !W0.dAsBoolean(class_1799) && class_1799.method_7947() > j
               )
             {
               i = k;
               j = class_1799.method_7947();
            }
         }

         return this.z = i;
      } else {
         return -1;
      }
   }

   public void nAsVoid(int arg1) {
   }

   public void jAsVoid(class_1703 arg1, class_1735 arg2) {
   }

   public void iAsVoid(class_1735 arg1) {
   }

   public void hAsVoid(class_2338 arg1) {
      if (arg1 != null && this.lAsBoolean(arg1.method_10063())) {
         this.RAsVoid(arg1);
         this.rAsVoid(arg1);
         ClientLog.XVoidOps("FakeSpawner", "Final break predicted AtEStateHelper {}; retaining pile and reservations until server acknowledgment", arg1);
      }
   }

   boolean lAsBoolean(long arg1) {
      return this.G.getOrDefault(arg1, 0) > 0 && this.e.add(arg1);
   }

   boolean kAsBoolean(long arg1) {
      return this.e.remove(arg1);
   }

   public class_2680 ZAsBlockState(class_1937 arg1, class_2338 arg2, class_2680 arg3) {
      if (this.XAsBoolean() && arg1 == this.S && this.G.getOrDefault(arg2.method_10063(), 0) > 0 && arg1 instanceof class_638 class_638) {
         if (arg1.method_31606(arg2)) {
            return class_2246.field_10124.method_9564();
         } else {
            class_2818 class_2818 = class_638.method_8500(arg2);
            return class_2818.method_38259(class_2818.method_31602(arg2.method_10264()))
               .method_12254(arg2.method_10263() & 15, arg2.method_10264() & 15, arg2.method_10260() & 15);
         }
      } else {
         return arg3;
      }
   }

   public void ChunkRegionHelper(Runnable arg1) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (this.XAsBoolean() && class_310.field_1724 != null && class_310.method_18854()) {
         try {
            this.PlayerActionHandler(class_310.field_1724.method_31548(), arg1);
         } finally {
            this.PAsVoid();
         }
      } else {
         arg1.run();
      }
   }

   void PlayerActionHandler(class_1263 arg1, Runnable arg2) {
      try {
         arg2.run();
      } finally {
         VisualInventory.vAsVoid();
      }
   }

   private void RenderKStage(int arg1, class_1799 arg2) {
      class_1799 class_1799 = this.C.get(arg1);
      if (class_1799 != null
         && arg2.method_31574(class_1799.method_7909())
         && arg2.method_7947() >= class_1799.method_7947()
         && !class_1799.method_31577(arg2, class_1799)) {
         this.C.put(arg1, arg2.method_46651(class_1799.method_7947()));

         for (Deque deque : this.N.values()) {
            ArrayDeque arraydeque = new ArrayDeque();

            for (Object oTypeL : deque) {
                        FakeSpawnerController.Type_l fakespawnercontroller$type_l = (FakeSpawnerController.Type_l)oTypeL;
               arraydeque.addLast(
                  fakespawnercontroller$type_l.preferredSlot == arg1 && fakespawnercontroller$type_l.stack.method_31574(arg2.method_7909())
                     ? new FakeSpawnerController.Type_l(arg1, arg2.method_46651(fakespawnercontroller$type_l.stack.method_7947()))
                     : fakespawnercontroller$type_l
               );
            }

            deque.clear();
            deque.addAll(arraydeque);
         }
      }
   }

   public boolean hAsBoolean(class_1799 arg1) {
      return this.XAsBoolean() && !arg1.method_7960() && this.C.values().stream().anyMatch(var1xx -> class_1799.method_31577(arg1, var1xx));
   }

   public boolean AAsBoolean(int arg1, int arg2, int arg3, class_1713 arg4) {
      if (!this.XAsBoolean() || FakeSpawnerTransaction.SAsBoolean()) {
         return true;
      } else if (FakeSpawnerTransaction.aAsBoolean()) {
         return false;
      } else {
         class_746 class_746 = class_310.method_1551().field_1724;
         return class_746 != null && class_746.field_7512.field_7763 == arg1 ? this.eAsBoolean(class_746.field_7512, arg2, arg3, arg4) : true;
      }
   }

   public boolean eAsBoolean(class_1703 arg1, int arg2, int arg3, class_1713 arg4) {
      if (!this.XAsBoolean() || FakeSpawnerTransaction.SAsBoolean()) {
         return true;
      } else if (FakeSpawnerTransaction.aAsBoolean()) {
         return false;
      } else {
         class_746 class_746 = class_310.method_1551().field_1724;
         if (class_746 == null) {
            return true;
         } else if (arg1 != class_746.field_7512 && arg1 != class_746.field_7498) {
            return false;
         } else {
            if (arg2 >= 0 && arg2 < arg1.field_7761.size()) {
               class_1735 class_1735 = arg1.method_7611(arg2);
               if (class_1735.field_7871 == class_746.method_31548()
                  && (
                     this.vAsBoolean(class_1735.method_34266())
                        || ShopPurchaseController.UAsBoolean(class_1735.method_34266())
                        || this.qAsBoolean(class_1735.method_34266())
                  )) {
                  return false;
               }
            }

            return arg4 != class_1713.field_7791 || !this.vAsBoolean(arg3) && !ShopPurchaseController.UAsBoolean(arg3) && !this.qAsBoolean(arg3)
               ? arg4 != class_1713.field_7793 || !this.hAsBoolean(arg1.method_34255())
               : false;
         }
      }
   }

   public void pAsVoid(int arg1, Runnable arg2) {
      this.ChunkRegionHelper(arg2);
   }

   public boolean WAsBoolean(int arg1, int arg2) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      class_1799 class_1799 = this.C.get(arg2);
      if (class_1799 == null || class_1799.method_7960()) {
         return false;
      } else if (class_310.field_1724 != null
         && class_310.field_1761 != null
         && arg1 >= 9
         && arg1 < 36
         && !this.vAsBoolean(arg1)
         && class_310.field_1724.field_7498.method_34255().method_7960()
         && class_310.field_1724.field_7512 == class_310.field_1724.field_7498) {
         if (this.BAsBoolean(class_310.field_1724.method_31548().method_5438(arg1))) {
            this.nAsVoid(arg2);
         }

         FakeSpawnerTransaction.QAsVoid(() -> class_310.field_1761.method_2906(0, arg1, arg2, class_1713.field_7791, class_310.field_1724));
         if (class_1799 != null && !class_1799.method_7960()) {
            this.C.remove(arg2);
            this.C.put(arg1, class_1799);

            for (Deque deque : this.N.values()) {
               ArrayDeque arraydeque = new ArrayDeque();

               for (Object oTypeL : deque) {
                        FakeSpawnerController.Type_l fakespawnercontroller$type_l = (FakeSpawnerController.Type_l)oTypeL;
                  arraydeque.addLast(
                     fakespawnercontroller$type_l.preferredSlot == arg2
                        ? new FakeSpawnerController.Type_l(arg1, fakespawnercontroller$type_l.stack)
                        : fakespawnercontroller$type_l
                  );
               }

               deque.clear();
               deque.addAll(arraydeque);
            }

            VisualInventory.vAsVoid();
         }

         return true;
      } else {
         return false;
      }
   }

   public boolean vAsBoolean(int arg1) {
      return this.XAsBoolean() && this.C.containsKey(arg1) && !this.C.get(arg1).method_7960();
   }

   public int hAsInt(int arg1, class_1799 arg2) {
      class_1799 class_1799 = this.C.get(arg1);
      return this.XAsBoolean() && class_1799 != null && arg2.method_31574(class_1799.method_7909())
         ? Math.max(0, arg2.method_7947() - class_1799.method_7947())
         : 0;
   }

   public class_1799 sAsItemStack(int arg1, class_1799 arg2) {
      if (!this.vAsBoolean(arg1)) {
         return arg2;
      } else {
         int i = this.hAsInt(arg1, arg2);
         return i == 0 ? class_1799.field_8037 : Sha256Digest.fAsItemStack(arg2.method_46651(i));
      }
   }

   public boolean XAsBoolean(class_1703 arg1, List<FakeSpawnerTransaction.Type_z> arg2) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310.field_1724 != null
         && arg1 == class_310.field_1724.field_7498
         && class_310.field_1724.method_56992()
         && class_310.field_1724.field_7512 instanceof class_483) {
         this.ChunkRegionHelper(
            () -> {
               for (FakeSpawnerTransaction.Type_z fakespawnertransaction$type_z : arg2) {
                  arg1.method_7593(
                     fakespawnertransaction$type_z.slot(), fakespawnertransaction$type_z.button(), fakespawnertransaction$type_z.type(), class_310.field_1724
                  );
               }

               arg1.method_7623();
            }
         );
         return true;
      } else {
         return false;
      }
   }

   public boolean jAsBoolean(class_1703 arg1, class_1735 arg2, int arg3) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310.field_1724 != null && arg2 != null && arg2.field_7871 == class_310.field_1724.method_31548() && arg3 >= 0 && arg3 <= 1) {
         int i = arg2.method_34266();
         class_1799 class_1799 = class_310.field_1724.method_31548().method_5438(i);
         int j = this.hAsInt(i, class_1799);
         if (j != 0 && arg1.method_34255().method_7960()) {
            int k = arg3 == 0 ? j : (j + 1) / 2;
            ArrayList arraylist = new ArrayList();
            arraylist.add(new FakeSpawnerTransaction.Type_z(arg2.field_7874, 0, class_1713.field_7790));

            for (int l = 0; l < class_1799.method_7947() - k; l++) {
               arraylist.add(new FakeSpawnerTransaction.Type_z(arg2.field_7874, 1, class_1713.field_7790));
            }

            int i1 = class_1799.method_7947() - j;
            if (this.XAsBoolean(arg1, arraylist)) {
               ClientLog.XVoidOps("FakeSpawner", "Creative surplus picked physical={} amount={} reserved={}", i, k, i1);
               return true;
            } else {
               FakeSpawnerTransaction.QAsBoolean(
                  arg1, "pick unreserved surplus", arraylist, class_1799.method_46651(k), VisualInventory::vAsVoid, VisualInventory::vAsVoid
               );
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private int IntTableOps() {
      class_1661 class_1661 = class_310.method_1551().field_1724.method_31548();

      for (int i = 0; i < 36; i++) {
         if (!this.vAsBoolean(i) && !this.qAsBoolean(i) && class_1661.method_5438(i).method_7960()) {
            return i;
         }
      }

      return -1;
   }

   public int KAsInt(int arg1) {
      return this.yAsInt(class_1802.field_8606, arg1);
   }

   public int yAsInt(class_1792 arg1, int arg2) {
      return ShopPurchaseController.GAsInt(arg1, arg2);
   }

   public boolean zAsBoolean(class_1799 arg1) {
      return false;
   }

   public boolean xAsBoolean() {
      return this.VAsInt(1) == 1;
   }

   public int VAsInt(int arg1) {
      return this.IntegerHelper(class_1802.field_8606, arg1);
   }

   public int IntegerHelper(class_1792 arg1, int arg2) {
      return this.yAsInt(arg1, arg2);
   }

   public boolean dAsBoolean(int arg1) {
      return arg1 == 48 || arg1 == 50;
   }

   public boolean hAsBoolean(class_2561 arg1, class_1703 arg2) {
      if (arg1 != null && arg2 != null) {
         String s = arg1.getString().toLowerCase(Locale.ROOT);
         return s.contains("sell") && arg2.field_7761.size() >= 72;
      } else {
         return false;
      }
   }

   public class_2561 uAsText(class_2561 arg1) {
      return arg1 == null ? class_2561.method_43470(tAsString("place items in here to sell")) : class_2561.method_43470(tAsString(arg1.getString()));
   }

   public void wAsVoid(class_2561 arg1, class_1703 arg2) {
      if (this.XAsBoolean() && this.hAsBoolean(arg1, arg2)) {
         long i = 0L;

         for (int j = 0; j < Math.max(0, arg2.field_7761.size() - 36); j++) {
            i += this.QAsLong(arg2.method_7611(j).method_7677());
         }

         if (i > 0L) {
            lol.lunexsolutions.PetLightSampler.qAsVoid(i);
         }
      }
   }

   private long wAsLong(class_2338 arg1) {
      long i = System.currentTimeMillis();
      return arg1 == null ? i : this.f.computeIfAbsent(arg1.method_10063(), var2xx -> i);
   }

   private int hAsInt(class_2338 arg1) {
      return arg1 == null ? Math.max(1, FakeSpawner.kAsFakeSpawner().ZAsInt()) : Math.max(1, this.G.getOrDefault(arg1.method_10063(), 1));
   }

   private FakeSpawnerController.Type_m pAsMa_Type_m(long arg1, int arg3) {
      return this.wAsMa_Type_m(arg1, arg3, SpawnerEntityCatalog.SKELETON);
   }

   private FakeSpawnerController.Type_m wAsMa_Type_m(long arg1, int arg3, SpawnerEntityCatalog arg4) {
      double d0 = this.tAsDouble(arg3);
      double PDoubleOps = arg4.o == class_1802.field_8162 ? 0.0 : Math.max(0.15, d0 * 0.33);
      long i = Math.max(0L, System.currentTimeMillis() - arg1);
      long j = i / 60000L;
      return new FakeSpawnerController.Type_m(Math.max(0, (int)(j * d0)), Math.max(0, (int)(j * PDoubleOps)), d0, PDoubleOps);
   }

   private double tAsDouble(int arg1) {
      int i = Math.max(1, arg1);
      if (i == 1) {
         return 1.9;
      } else {
         return i <= 64 ? i * 1.9453125 : 124.5 + (i - 64) * 0.88671875;
      }
   }

   private static int uAsInt(class_1277 arg0, int arg1, class_1792 arg2, int arg3) {
      int i = Math.max(0, arg3);

      while (i > 0 && arg1 < 45) {
         int j = Math.min(64, i);
         arg0.method_5447(arg1++, new class_1799(arg2, j));
         i -= j;
      }

      return arg1;
   }

   private List<class_2561> pAsList(FakeSpawnerController.Type_m arg1, SpawnerEntityCatalog arg2) {
      int i = arg1 == null ? 0 : Math.max(0, arg1.v);
      int j = arg1 == null ? 0 : Math.max(0, arg1.l);
      if (i <= 0 && j <= 0) {
         return List.of(iAsMutableText("(0% filled)", 64648));
      } else {
         ArrayList arraylist = new ArrayList();
         if (i > 0) {
            arraylist.add(
               iAsMutableText(i + " ", 64648).method_10852(arg2.o.method_7864(new class_1799(arg2.o)).method_27661().method_27692(class_124.field_1068))
            );
         }

         if (j > 0) {
            arraylist.add(
               iAsMutableText(j + " ", 64648).method_10852(arg2.a.method_7864(new class_1799(arg2.a)).method_27661().method_27692(class_124.field_1068))
            );
         }

         arraylist.add(iAsMutableText("(0% filled)", 64648));
         return arraylist;
      }
   }

   private boolean mAsBoolean(long arg1, int arg3) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310.field_1724 != null
         && !FakeSpawnerTransaction.aAsBoolean()
         && class_310.field_1724.field_7512 == class_310.field_1724.field_7498
         && class_310.field_1724.field_7498.method_34255().method_7960()) {
         Deque deque = this.N.get(arg1);
         if (deque != null && !deque.isEmpty()) {
            LinkedHashMap<Integer, Integer> linkedhashmap = new LinkedHashMap<>();
            int i = arg3;

            for (Object oTypeL : deque.reversed()) {
                  FakeSpawnerController.Type_l fakespawnercontroller$type_l = (FakeSpawnerController.Type_l)oTypeL;
               class_1799 class_1799 = class_310.field_1724.method_31548().method_5438(fakespawnercontroller$type_l.preferredSlot);
               if (!class_1799.method_31574(fakespawnercontroller$type_l.stack.method_7909())
                  || class_1799.method_7947() < fakespawnercontroller$type_l.stack.method_7947()) {
                  return false;
               }

               int j = Math.min(i, fakespawnercontroller$type_l.stack.method_7947());
               linkedhashmap.merge(fakespawnercontroller$type_l.preferredSlot, j, Integer::sum);
               i -= j;
               if (i <= 0) {
                  break;
               }
            }

            int k = arg3 - i;
            int l = -1;

            for (Entry entry : linkedhashmap.entrySet()) {
               class_1799 class_1799x = this.C.get(entry.getKey());
               if (class_1799x != null
                  && class_1799x.method_7947() == (Integer)entry.getValue()
                  && class_310.field_1724.method_31548().method_5438((Integer)entry.getKey()).method_7947() == (Integer)entry.getValue()) {
                  l = (Integer)entry.getKey();
                  break;
               }
            }

            if (l < 0) {
               l = this.IntTableOps();
            }

            if (l < 0) {
               return false;
            } else {
               ArrayList arraylist = new ArrayList();

               for (Entry entry1 : linkedhashmap.entrySet()) {
                  if ((Integer)entry1.getKey() != l) {
                     arraylist.addAll(
                        FakeSpawnerTransaction.VAsList(
                           (Integer)entry1.getKey(),
                           l,
                           (Integer)entry1.getValue(),
                           class_310.field_1724.method_31548().method_5438((Integer)entry1.getKey()).method_7947()
                        )
                     );
                  }
               }

               if (arraylist.isEmpty()) {
                  this.hAsMa_Type_l(arg1, arg3);
                  if (i > 0) {
                     this.ChunkRegionHelper(new class_1799(this.SAsItem(arg1), i), i);
                  }

                  VisualInventory.vAsVoid();
                  return true;
               } else {
                  int i1 = l;
                  int j1 = i;
                  FakeSpawnerTransaction.nAsBoolean("mining return", arraylist, () -> {
                     this.hAsMa_Type_l(arg1, arg3);
                     this.NAsVoid(arg1, arg3);
                     if (j1 > 0) {
                        this.ChunkRegionHelper(new class_1799(this.SAsItem(arg1), j1), j1);
                     }

                     this.mAsVoid(class_2338.method_10092(arg1), true);
                     VisualInventory.vAsVoid();
                     this.VAsVoid("Mining return predicted pile={} physical={} amount={} worldPending={}", arg1, i1, k, j1);
                  }, () -> this.sAsVoid());
                  return false;
               }
            }
         } else {
            this.ChunkRegionHelper(new class_1799(this.SAsItem(arg1), arg3), arg3);
            return true;
         }
      } else {
         return false;
      }
   }

   private void ChunkRegionHelper(class_1799 arg1, int arg2) {
      if (arg2 > 0 && !arg1.method_7960()) {
         class_1661 class_1661 = class_310.method_1551().field_1724.method_31548();
         int i = -1;

         for (int j = 0; j < 36; j++) {
            if (!this.vAsBoolean(j)) {
               class_1799 class_1799 = class_1661.method_5438(j);
               FakeSpawnerController.Type_c fakespawnercontroller$type_c = this.L.get(j);
               if (fakespawnercontroller$type_c != null
                  && class_1799.method_31577(fakespawnercontroller$type_c.stack, arg1)
                  && fakespawnercontroller$type_c.expected + arg2 <= arg1.method_7914()) {
                  i = j;
                  break;
               }

               if (fakespawnercontroller$type_c == null
                  && !class_1799.method_7960()
                  && class_1799.method_31577(class_1799, arg1)
                  && class_1799.method_7947() + arg2 <= class_1799.method_7914()) {
                  i = j;
                  break;
               }
            }
         }

         if (i < 0) {
            i = this.IntTableOps();
         }

         if (i >= 0) {
            int k = class_1661.method_5438(i).method_7960() && !this.L.containsKey(i) ? VisualInventory.JAsInt() : -1;
            this.UAsVoid(i, arg1, 0, arg2);
            if (k >= 0) {
               VisualInventory.Obf_5819aee9(k, i);
            }
         }
      }
   }

   private void UAsVoid(int arg1, class_1799 arg2, int arg3, int arg4) {
      if (arg4 > 0) {
         FakeSpawnerController.Type_c fakespawnercontroller$type_c = this.L.get(arg1);
         int i = class_310.method_1551().field_1724.method_31548().method_5438(arg1).method_7947();
         int j = fakespawnercontroller$type_c != null && class_1799.method_31577(fakespawnercontroller$type_c.stack, arg2)
            ? Math.max(fakespawnercontroller$type_c.expected + arg3, i)
            : i;
         this.L.put(arg1, new FakeSpawnerController.Type_c(arg2.method_46651(1), j + arg4, class_310.method_1551().field_1724.field_6012 + 100));
         VisualInventory.GenericVoidOps();
      }
   }

   public boolean qAsBoolean(int arg1) {
      return this.L.containsKey(arg1);
   }

   public class_1799 MAsItemStack(int arg1, class_1799 arg2) {
      FakeSpawnerController.Type_c fakespawnercontroller$type_c = this.L.get(arg1);
      return fakespawnercontroller$type_c != null && arg2.method_7960()
         ? Sha256Digest.fAsItemStack(fakespawnercontroller$type_c.stack.method_46651(fakespawnercontroller$type_c.expected))
         : arg2;
   }

   private FakeSpawnerController.Type_l hAsMa_Type_l(long arg1, int arg3) {
      Deque deque = this.N.get(arg1);
      if (deque != null && !deque.isEmpty() && arg3 > 0) {
         int i = arg3;
         int j = -1;
         class_1799 class_1799 = net.minecraft.class_1799.field_8037;

         while (i > 0 && !deque.isEmpty()) {
            FakeSpawnerController.Type_l fakespawnercontroller$type_l = (FakeSpawnerController.Type_l)deque.removeLast();
            if (fakespawnercontroller$type_l != null && fakespawnercontroller$type_l.stack != null && !fakespawnercontroller$type_l.stack.method_7960()) {
               if (j < 0) {
                  j = fakespawnercontroller$type_l.preferredSlot;
               }

               if (class_1799.method_7960()) {
                  class_1799 = fakespawnercontroller$type_l.stack.method_7972();
               }

               int k = Math.min(i, fakespawnercontroller$type_l.stack.method_7947());
               class_1799 class_1799x = this.C.get(fakespawnercontroller$type_l.preferredSlot);
               if (class_1799x != null && class_1799.method_31577(class_1799x, fakespawnercontroller$type_l.stack)) {
                  if (class_1799x.method_7947() <= k) {
                     this.C.remove(fakespawnercontroller$type_l.preferredSlot);
                  } else {
                     this.C.put(fakespawnercontroller$type_l.preferredSlot, class_1799x.method_46651(class_1799x.method_7947() - k));
                  }
               }

               i -= k;
               int l = fakespawnercontroller$type_l.stack.method_7947() - k;
               if (l > 0) {
                  deque.addLast(
                     new FakeSpawnerController.Type_l(fakespawnercontroller$type_l.preferredSlot, fakespawnercontroller$type_l.stack.method_46651(l))
                  );
               }
            }
         }

         if (deque.isEmpty()) {
            this.N.remove(arg1);
         }

         return class_1799.method_7960() ? null : new FakeSpawnerController.Type_l(j, class_1799.method_46651(arg3));
      } else {
         return null;
      }
   }

   private boolean mAsBoolean(long arg1, FakeSpawnerController.Type_l arg3, boolean arg4) {
      if (arg3 != null && !arg3.stack.method_7960()) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         if (class_310.field_1724 == null) {
            return false;
         } else {
            int i = arg3.preferredSlot;
            if (i >= 0 && i < class_310.field_1724.method_31548().method_5439() && !this.C.containsKey(i)) {
               class_1799 class_1799 = class_310.field_1724.method_31548().method_5438(i);
               int j = arg3.stack.method_7947();
               int k = arg4 && !class_310.field_1724.method_56992() ? j - 1 : j;
               if (k <= 0) {
                  return true;
               } else if (class_1799.method_31574(arg3.stack.method_7909()) && class_1799.method_7947() >= k) {
                  this.C.put(i, class_1799.method_46651(k));
                  this.N.computeIfAbsent(arg1, arg0 -> new ArrayDeque<>()).addFirst(new FakeSpawnerController.Type_l(i, class_1799.method_46651(k)));
                  VisualInventory.vAsVoid();
                  ClientLog.XVoidOps(
                     "FakeSpawner",
                     "Reservation created pile={} physical={} item={} reserved={} real={}",
                     arg1,
                     i,
                     class_7923.field_41178.method_10221(class_1799.method_7909()),
                     k,
                     class_1799.method_7947()
                  );
                  return true;
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private void ZAsVoid(class_2338 arg1, class_2350 arg2) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310 != null && class_310.field_1713 != null && class_310.field_1687 != null && arg1 != null) {
         double d0 = arg1.method_10263() + 0.5;
         double PDoubleOps = arg1.method_10264() + 0.55;
         double d2 = arg1.method_10260() + 0.5;
         if (arg2 != null) {
            d0 += arg2.method_10148() * 0.42;
            PDoubleOps += arg2.method_10164() * 0.42;
            d2 += arg2.method_10165() * 0.42;
         }

         class_2388 class_2388 = new class_2388(class_2398.field_11217, class_2246.field_10260.method_9564());

         for (int i = 0; i < 1; i++) {
            class_310.field_1713
               .method_3056(
                  class_2388,
                  d0,
                  PDoubleOps,
                  d2,
                  (class_310.field_1687.method_8409().method_43058() - 0.5) * 0.14,
                  class_310.field_1687.method_8409().method_43058() * 0.12 + 0.02,
                  (class_310.field_1687.method_8409().method_43058() - 0.5) * 0.14
               );
         }
      }
   }

   private void HAsVoid(class_310 arg1, class_2338 arg2, class_2350 arg3, double arg4) {
      if (arg1 != null && arg1.field_1724 != null && arg1.field_1769 != null && arg2 != null) {
         int i = class_3532.method_15340((int)(arg4 * 10.0), 0, 9);
         arg1.field_1687.method_8517(arg1.field_1724.method_5628(), arg2, i);
         if (arg4 <= 0.0) {
            return;
         }

         long j = arg2.method_10063();
         long k = arg1.field_1724.field_6012;
         long l = this.Q.getOrDefault(j, 0L);
         if (k - l >= 4L) {
            this.Q.put(j, k);
            this.ZAsVoid(arg2, arg3);
            this.mAsVoid(arg2, false);
         }
      }
   }

   private void RAsVoid(class_2338 arg1) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310 != null && class_310.field_1724 != null && class_310.field_1769 != null && arg1 != null) {
         class_310.field_1687.method_8517(class_310.field_1724.method_5628(), arg1, -1);
      }
   }

   private void ItemStackHelper(class_1937 arg1, class_2338 arg2) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310 != null && class_310.field_1713 != null && arg2 != null) {
         double d0 = arg2.method_10263() + 0.5 + (arg1.method_8409().method_43058() - 0.5) * 0.45;
         double PDoubleOps = arg2.method_10264() + 0.35 + arg1.method_8409().method_43058() * 0.45;
         double d2 = arg2.method_10260() + 0.5 + (arg1.method_8409().method_43058() - 0.5) * 0.45;
         class_310.field_1713.method_3056(class_2398.field_11240, d0, PDoubleOps, d2, 0.0, 0.006, 0.0);
         if (arg1.method_8409().method_43048(4) == 0) {
            class_310.field_1713.method_3056(class_2398.field_11251, d0, PDoubleOps + 0.02, d2, 0.0, 0.004, 0.0);
         }
      }
   }

   private void eAsVoid(String arg1) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310 != null && class_310.field_1724 != null && arg1 != null && !arg1.isBlank()) {
         ChatMessages.RAsVoid(iAsMutableText(arg1, 16711680), false);
         ChatMessages.RAsVoid(iAsMutableText(arg1, 16711680), true);
      }
   }

   private void VAsVoid(String arg1, Object... arg2) {
      if (Boolean.getBoolean("lunex.debug")) {
         ClientLog.XVoidOps("FakeSpawner", arg1, arg2);
      }
   }

   private void pAsVoid(String arg1, long arg2, String arg4, Object... arg5) {
      if (Boolean.getBoolean("lunex.debug")) {
         long i = System.currentTimeMillis();
         if (i >= this.h) {
            this.h = i + arg2;
            this.VAsVoid(arg4, arg5);
         }
      }
   }

   private static class_1799 TAsItemStack(class_1799 arg0, class_2561 arg1, List<class_2561> arg2) {
      arg0.method_57379(class_9334.field_49631, arg1);
      arg0.method_57379(class_9334.field_50073, class_1814.field_8906);
      if (arg2 != null && !arg2.isEmpty()) {
         arg0.method_57379(class_9334.field_49632, new class_9290(arg2));
      }

      return arg0;
   }

   private static class_2561 UAsText(String arg0, class_124 arg1) {
      return RAsMutableText(tAsString(arg0), arg1);
   }

   private static class_5250 RAsMutableText(String arg0, class_124 arg1) {
      return class_2561.method_43470(arg0).method_10862(class_2583.field_24360.method_27706(arg1).method_10978(false));
   }

   private static class_2561 mAsText(String arg0, int arg1) {
      return iAsMutableText(tAsString(arg0), arg1);
   }

   private static class_5250 iAsMutableText(String arg0, int arg1) {
      return class_2561.method_43470(arg0).method_10862(class_2583.field_24360.method_27703(class_5251.method_27717(arg1)).method_10978(false));
   }

   private static String tAsString(String arg0) {
      StringBuilder stringbuilder = new StringBuilder();

      for (int i = 0; i < arg0.length(); i++) {
         char c0 = arg0.charAt(i);
         if (c0 >= 'A' && c0 <= 'Z') {
            stringbuilder.append("ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀsᴛᴜᴠᴡxʏᴢ".charAt(c0 - 'A'));
         } else if (c0 >= 'a' && c0 <= 'z') {
            stringbuilder.append("ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀsᴛᴜᴠᴡxʏᴢ".charAt(c0 - 'a'));
         } else {
            stringbuilder.append(c0);
         }
      }

      return stringbuilder.toString();
   }

   private static String SAsString(double arg0, int arg2) {
      String s = String.format(Locale.US, "%." + arg2 + "f", arg0);

      while (s.contains(".") && s.endsWith("0")) {
         s = s.substring(0, s.length() - 1);
      }

      if (s.endsWith(".")) {
         s = s.substring(0, s.length() - 1);
      }

      return s;
   }

   private static class_2561 iAsText(String arg0) {
      if (arg0 != null && !arg0.isEmpty()) {
         class_5250 class_5250 = class_2561.method_43473();
         class_2583 class_2583 = net.minecraft.class_2583.field_24360.method_10978(false);
         StringBuilder stringbuilder = new StringBuilder();

         for (int i = 0; i < arg0.length(); i++) {
            char c0 = arg0.charAt(i);
            if ((c0 == 167 || c0 == '&') && i + 1 < arg0.length()) {
               if (c0 == '&' && i + 7 < arg0.length() && arg0.charAt(i + 1) == '#') {
                  Integer integer = bAsInteger(arg0.substring(i + 2, i + 8));
                  if (integer != null) {
                     gAsVoid(class_5250, stringbuilder, class_2583);
                     class_2583 = class_2583.method_27703(class_5251.method_27717(integer)).method_10978(false);
                     i += 7;
                     continue;
                  }
               }

               class_124 class_124 = net.minecraft.class_124.method_544(arg0.charAt(i + 1));
               if (class_124 != null) {
                  gAsVoid(class_5250, stringbuilder, class_2583);
                  if (class_124 == class_124.field_1070) {
                     class_2583 = class_2583.field_24360.method_10978(false);
                  } else if ("0123456789abcdef".indexOf(Character.toLowerCase(arg0.charAt(i + 1))) >= 0) {
                     class_2583 = class_2583.field_24360.method_27706(class_124).method_10978(false);
                  } else {
                     class_2583 = class_2583.method_27706(class_124).method_10978(false);
                  }

                  i++;
                  continue;
               }
            }

            stringbuilder.append(c0);
         }

         gAsVoid(class_5250, stringbuilder, class_2583);
         return class_5250;
      } else {
         return class_2561.method_43473();
      }
   }

   private static void gAsVoid(class_5250 arg0, StringBuilder arg1, class_2583 arg2) {
      if (arg1.length() != 0) {
         arg0.method_10852(class_2561.method_43470(arg1.toString()).method_10862(arg2));
         arg1.setLength(0);
      }
   }

   private static Integer bAsInteger(String arg0) {
      try {
         return Integer.parseInt(arg0, 16);
      } catch (NumberFormatException numberformatexception) {
         return null;
      }
   }

   private String CAsString(long arg1) {
      long i = Math.max(1L, arg1);
      double d0 = i * 1000.0;
      if (d0 >= 1.0E9) {
         return SAsString(d0 / 1.0E9, 1) + "B";
      } else if (d0 >= 1000000.0) {
         return SAsString(d0 / 1000000.0, 1) + "M";
      } else {
         return d0 >= 1000.0 ? SAsString(d0 / 1000.0, 1) + "K" : SAsString(d0, 0);
      }
   }

   private String GAsString(long arg1) {
      long i = Math.max(1L, arg1);
      double d0 = i * 1000.0 + 75.0;
      if (d0 >= 1.0E9) {
         return SAsString(d0 / 1.0E9, 1) + "B";
      } else if (d0 >= 1000000.0) {
         return SAsString(d0 / 1000000.0, 1) + "M";
      } else {
         return d0 >= 1000.0 ? SAsString(d0 / 1000.0, 1) + "K" : SAsString(d0, 0);
      }
   }

   private boolean MAsBoolean(class_1799 arg1) {
      return arg1 != null && !arg1.method_7960()
         ? arg1.method_7909() instanceof class_1747 class_1747 && class_1747.method_7711() instanceof class_2480
         : false;
   }

   private long mAsLong(class_1799 arg1) {
      if (arg1 != null && !arg1.method_7960()) {
         long i = 0L;
         class_9288 class_9288 = (class_9288)arg1.method_58694(class_9334.field_49622);
         if (class_9288 != null) {
            for (class_1799 class_1799 : class_9288.method_59714()) {
               if (class_1799 != null && !class_1799.method_7960() && this.HAsBoolean(class_1799)) {
                  i += class_1799.method_7947();
               }
            }
         }

         return i;
      } else {
         return 0L;
      }
   }

   private int BAsInt(class_2487 arg1) {
      if (arg1 == null) {
         return 0;
      } else if (arg1.method_10545("count")) {
         return Math.max(0, arg1.method_68083("count", 0));
      } else {
         return arg1.method_10545("Count") ? Math.max(0, arg1.method_68083("Count", 0)) : 0;
      }
   }

   private boolean lAsBoolean(int arg1) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      return class_310 != null && class_310.method_22683() != null ? class_3675.method_15987(class_310.method_22683(), arg1) : false;
   }

   private record Type_b(int stackCount, FakeSpawnerController.Type_l hiddenStack, long createdAtMs) {
   }

   private record Type_c(class_1799 stack, int expected, int expires) {
   }

   public record Type_d(class_3414 event, float volume, float pitch) {
   }

   private record Type_l(int preferredSlot, class_1799 stack) {
   }

   public static final class Type_m {
      public final int l;
      public final int v;
      public final double B;
      public final double r;

      public Type_m(int arg1, int arg2, double arg3, double arg5) {
         this.l = Math.max(0, arg1);
         this.v = Math.max(0, arg2);
         this.B = Math.max(0.0, arg3);
         this.r = Math.max(0.0, arg5);
      }
   }

   private record Type_u(int slot, String item, int amount, int reserved) {
   }

   private record Type_v(
      long pos, SpawnerEntityCatalog kind, int count, long placedAt, List<FakeSpawnerController.Type_u> backing, Map<String, Integer> purchased
   ) {
      JsonObject toJson() {
         JsonObject jsonobject = new JsonObject();
         jsonobject.addProperty("pos", this.pos);
         jsonobject.addProperty("kind", this.kind.name());
         jsonobject.addProperty("count", this.count);
         jsonobject.addProperty("placedAt", this.placedAt);
         JsonArray jsonarray = new JsonArray();

         for (FakeSpawnerController.Type_u fakespawnercontroller$type_u : this.backing) {
            JsonObject jsonobject1 = new JsonObject();
            jsonobject1.addProperty("slot", fakespawnercontroller$type_u.slot);
            jsonobject1.addProperty("item", fakespawnercontroller$type_u.item);
            jsonobject1.addProperty("amount", fakespawnercontroller$type_u.amount);
            jsonobject1.addProperty("reserved", fakespawnercontroller$type_u.reserved);
            jsonarray.add(jsonobject1);
         }

         jsonobject.add("backing", jsonarray);
         JsonObject jsonobject2 = new JsonObject();
         this.purchased.forEach(jsonobject2::addProperty);
         jsonobject.add("purchased", jsonobject2);
         return jsonobject;
      }
   }

   private record Type_x(class_2338 pos, long untilMs) {
   }
}
