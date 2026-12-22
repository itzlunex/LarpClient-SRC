package lol.lunexsolutions;

import lol.lunexsolutions.module.AutoSell;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_7923;

public final class AuctionItemSelectionPanel extends GuiPanel {
   private final class_437 g;
   private final AutoSell R;
   private final boolean K;
   private final LinkedHashSet<String> n;
   private final List<AuctionItemSelectionPanel.Type_n> W = new ArrayList<>();
   private final List<GuiWidget> P = new ArrayList<>();
   private List<AuctionItemSelectionPanel.Type_n> x = List.of();
   private TextInputWidget j;
   private ActionButton h;
   private ActionButton q;
   private ActionButton X;
   private ActionButton u;
   private ActionButton Y;
   private ActionButton N;
   private ActionButton V;
   private String c = "";
   private String k = "";
   private boolean S;
   private boolean d;
   private int f;
   private int I;
   private int E;
   private int M;
   private int C;
   private int z;
   private int a;
   private int e;
   private int J;
   private Set<String> G = Set.of();
   private Map<String, Integer> T = Map.of();
   private final W2 L = new W2(0.0);

   public AuctionItemSelectionPanel(class_437 arg1, AutoSell arg2, boolean arg3) {
      super(arg3 ? "Never sell" : "Choose sell items");
      this.g = arg1;
      this.R = arg2;
      this.K = arg3;
      this.n = new LinkedHashSet<>(arg2.zAsSet(arg3));

      for (class_1792 class_1792 : class_7923.field_41178) {
         class_1799 class_1799 = new class_1799(class_1792);
         if (!class_1799.method_7960()) {
            String s = class_7923.field_41178.method_10221(class_1792).toString();
            String s1 = class_1799.method_7964().getString();
            this.W.add(new AuctionItemSelectionPanel.Type_n(s, s1, class_1799, (s1 + " " + s).toLowerCase(Locale.ROOT).replace('_', ' ')));
         }
      }

      for (String s2 : this.n) {
         if (this.W.stream().noneMatch(var1x -> var1x.id.equals(s2))) {
            this.W.add(new AuctionItemSelectionPanel.Type_n(s2, s2 + " (unavailable)", class_1799.field_8037, s2.replace('_', ' ')));
         }
      }

      this.W
         .sort(Comparator.comparing(AuctionItemSelectionPanel.Type_n::name, String.CASE_INSENSITIVE_ORDER).thenComparing(AuctionItemSelectionPanel.Type_n::id));
      this.zAsVoid();
      this.L.bAsDouble(1.0, 200);
      ClientLog.XVoidOps("AutoSell", "Opened {} item picker; draft size={}", arg3 ? "excluded" : "selected", this.n.size());
   }

   private void zAsVoid() {
      HashSet hashset = new HashSet();
      if (this.field_22787.field_1724 != null) {
         for (int i = 0; i < 36; i++) {
            class_1799 class_1799 = this.field_22787.field_1724.method_31548().method_5438(i);
            if (!class_1799.method_7960()) {
               hashset.add(class_7923.field_41178.method_10221(class_1799.method_7909()).toString());
            }
         }
      }

      this.G = Set.copyOf(hashset);
   }

   protected void method_25426() {
      this.yAsVoid();
      this.P.clear();
      this.E = Math.max(1, Math.min(700, this.field_22789 - 24));
      this.M = Math.max(1, Math.min(500, this.field_22790 - 20));
      this.f = (this.field_22789 - this.E) / 2;
      this.I = (this.field_22790 - this.M) / 2;
      this.a = this.E >= 440 ? 2 : 1;
      this.C = this.I + 111;
      this.z = this.I + this.M - 66;
      this.e = Math.max(1, (this.z - this.C) / 34);
      this.j = new TextInputWidget("Search items or namespace:item...", var1x -> {
         this.c = var1x;
         this.J = 0;
         this.Obf_863015af();
      }, 96);
      this.j.W = this.c;
      this.j.bounds(this.f + 12, this.I + 40, this.E - 24);
      this.j.F = 24;
      this.Q.add(this.j);
      this.h = this.XAsQo("In inventory", () -> {
         this.zAsVoid();
         this.S = !this.S;
         this.J = 0;
         this.Obf_863015af();
      });
      this.q = this.XAsQo("Selected", () -> {
         this.d = !this.d;
         this.J = 0;
         this.Obf_863015af();
      });
      this.X = this.XAsQo("Add held", () -> {
         if (this.field_22787.field_1724 != null && !this.field_22787.field_1724.method_6047().method_7960()) {
            String s = class_7923.field_41178.method_10221(this.field_22787.field_1724.method_6047().method_7909()).toString();
            this.GenericVoidOps(() -> {
               LinkedHashSet linkedhashset = new LinkedHashSet<>(this.n);
               linkedhashset.add(s);
               this.ChunkRegionHelper(linkedhashset);
            });
         } else {
            this.k = "Hold an item first.";
         }
      });
      this.u = this.XAsQo("Select results", () -> this.GenericVoidOps(() -> {
         LinkedHashSet linkedhashset = new LinkedHashSet<>(this.n);
         this.x.forEach(var1xxx -> linkedhashset.add(var1xxx.id));
         this.ChunkRegionHelper(linkedhashset);
      }));
      this.Y = this.XAsQo("Clear", () -> this.GenericVoidOps(this.n::clear));
      this.N = this.XAsQo("Cancel", this::method_25419);
      this.V = this.XAsQo("Done", () -> {
         try {
            this.R.RenderKStage(this.K, this.n);
            this.R.Obf_863015af();
            ClientLog.XVoidOps("AutoSell", "Saved {} item selection; size={}", this.K ? "excluded" : "selected", this.n.size());
            this.field_22787.method_1507(this.g);
         } catch (IllegalArgumentException illegalargumentexception) {
            this.k = illegalargumentexception.getMessage();
         }
      });
      this.V.p = true;
      int i = (this.E - 32) / 3;
      this.h.bounds(this.f + 12, this.I + 73, i);
      this.q.bounds(this.f + 16 + i, this.I + 73, i);
      this.X.bounds(this.f + 20 + i * 2, this.I + 73, i);
      int j = this.I + this.M - 31;
      int k = (this.E - 36) / 4;
      this.u.bounds(this.f + 12, j, k);
      this.Y.bounds(this.f + 16 + k, j, k);
      this.N.bounds(this.f + 20 + k * 2, j, k);
      this.V.bounds(this.f + 24 + k * 3, j, k);
      this.Obf_863015af();
      this.b = this.j;
      this.j.y = true;
   }

   private ActionButton XAsQo(String arg1, Runnable arg2) {
      ActionButton actionbutton = new ActionButton(arg1, arg2);
      this.Q.add(actionbutton);
      return actionbutton;
   }

   private void ChunkRegionHelper(Collection<String> arg1) {
      List list = SelectionSettings.cAsList(arg1);
      this.n.clear();
      this.n.addAll(list);
   }

   private void GenericVoidOps(Runnable arg1) {
      try {
         arg1.run();
         this.k = "";
         this.Obf_863015af();
      } catch (IllegalArgumentException illegalargumentexception) {
         this.k = illegalargumentexception.getMessage();
      }
   }

   private void Obf_863015af() {
      String[] astring = this.c.strip().toLowerCase(Locale.ROOT).replace('_', ' ').split("\\s+");
      this.x = this.W
         .stream()
         .filter(var1x -> !this.S || this.G.contains(var1x.id))
         .filter(var1x -> !this.d || this.n.contains(var1x.id))
         .filter(var1xx -> Arrays.stream(astring).allMatch(var1xx.search::contains))
         .sorted(Comparator.comparing(var1x -> !this.n.contains(var1x.id)))
         .toList();
      this.J = Math.clamp((long)this.J, 0, Math.max(0, (this.x.size() + this.a - 1) / this.a - this.e));
      this.h.i = this.S;
      this.q.i = this.d;
      this.RenderKStage();
      this.ItemStackHelper();
   }

   private void RenderKStage() {
      SelectionSettings.Type_r selectionsettings$type_r = this.R.iAsP7_Type_r();
      int i = !selectionsettings$type_r.error().isEmpty() ? 1 : 0;
      SelectionSettings.Type_r selectionsettings$type_r1 = new SelectionSettings.Type_r(
         i != 0 ? SelectionSettings.F.getFirst() : selectionsettings$type_r.mode(),
         (Set<String>)(this.K ? selectionsettings$type_r.selected() : this.n),
         (Set<String>)(this.K ? this.n : selectionsettings$type_r.excluded()),
         i != 0 || selectionsettings$type_r.hotbar(),
         i != 0 || selectionsettings$type_r.named(),
         i != 0 || selectionsettings$type_r.enchanted(),
         i != 0 || selectionsettings$type_r.filled(),
         ""
      );
      HashMap<String, Integer> hashmap = new HashMap<>();
      if (this.field_22787.field_1724 != null) {
         for (int j = 0; j < 36; j++) {
            SelectionSettings.Type_o selectionsettings$type_o = AutoSell.aAsP7_Type_o(this.field_22787.field_1724.method_31548().method_5438(j), j);
            if (selectionsettings$type_r1.eligible(selectionsettings$type_o)) {
               hashmap.merge(selectionsettings$type_o.id(), 1, Integer::sum);
            }
         }
      }

      this.T = Map.copyOf(hashmap);
   }

   private void ItemStackHelper() {
      if (this.b != null && this.P.contains(this.b)) {
         this.b.hAsVoid();
         this.b = null;
      }

      this.Q.removeAll(this.P);
      this.P.clear();
      int i = (this.E - 28) / this.a;

      for (int j = this.J * this.a; j < Math.min(this.x.size(), (this.J + this.e) * this.a); j++) {
         AuctionItemSelectionPanel.Type_u auctionitemselectionpanel$type_u = new AuctionItemSelectionPanel.Type_u(this.x.get(j));
         int k = j - this.J * this.a;
         auctionitemselectionpanel$type_u.bounds(this.f + 12 + k % this.a * i, this.C + k / this.a * 34, i - 4);
         auctionitemselectionpanel$type_u.F = 30;
         this.P.add(auctionitemselectionpanel$type_u);
         this.Q.add(auctionitemselectionpanel$type_u);
      }
   }

   public void method_25394(class_332 arg1, int arg2, int arg3, float arg4) {
      double d0 = this.L.bAsDouble(1.0, 200);
      GuiTextureDrawing.EmptyActionMarker(arg1, 0, 0, this.field_22789, this.field_22790, -1609560044);

      try (AutoCloseableQg AutoCloseableQg = lol.lunexsolutions.AutoCloseableQg.nAsQg(d0)) {
         GuiDrawing.PlayerActionHandler(arg1, this.f, this.I, this.E, this.M, AutoCloseableResource.l, AutoCloseableResource.m, 0.6);
         TextDrawing.NAsVoid(arg1, this.K ? "Never sell" : "Choose sell items", this.f + 12, this.I + 12, AutoCloseableResource.u, TextDrawing.Type_s.TITLE);
         String s = this.n.size() + " / 32";
         TextDrawing.UAsVoid(arg1, s, this.f + this.E - 12 - TextDrawing.UAsInt(s), this.I + 16, AutoCloseableResource.e);

         for (GuiWidget guiwidget : this.Q) {
            if (!this.P.contains(guiwidget)) {
               guiwidget.render(arg1, arg2, arg3);
            }
         }

         arg1.method_44379(this.f + 8, this.C, this.f + this.E - 8, this.z);

         try {
            for (GuiWidget guiwidget1 : this.P) {
               guiwidget1.render(arg1, arg2, arg3);
            }
         } finally {
            arg1.method_44380();
         }

         if (this.x.isEmpty()) {
            TextDrawing.UAsVoid(arg1, "No matching items", this.f + 16, this.C + 12, AutoCloseableResource.e);
         }

         int i = (this.x.size() + this.a - 1) / this.a * 34;
         GuiDrawing.aAsVoid(arg1, this.f + this.E - 7, this.C, Math.max(1, this.z - this.C), i, this.J * 34);
         String s1 = !this.k.isEmpty()
            ? this.k
            : this.x.size() + " results, " + this.T.values().stream().mapToInt(Integer::intValue).sum() + " eligible inventory stacks. Escape cancels.";
         TextDrawing.NAsVoid(
            arg1,
            TextDrawing.zAsString(s1, this.E - 24, TextDrawing.Type_s.HELP),
            this.f + 12,
            this.I + this.M - 50,
            this.k.isEmpty() ? AutoCloseableResource.e : -24915,
            TextDrawing.Type_s.HELP
         );
      }
   }

   @Override
   protected boolean accepts(GuiWidget arg1, double arg2, double arg4) {
      return super.accepts(arg1, arg2, arg4) && (!this.P.contains(arg1) || arg4 >= this.C && arg4 < this.z);
   }

   @Override
   public boolean method_25402(class_11909 arg1, boolean arg2) {
      return super.method_25402(arg1, arg2);
   }

   public boolean method_25401(double arg1, double arg3, double arg5, double arg7) {
      if (!(arg1 < this.f) && !(arg1 >= this.f + this.E) && !(arg3 < this.C) && !(arg3 >= this.z)) {
         this.J = this.J - (int)Math.signum(arg7) * 2;
         this.Obf_863015af();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean method_25404(class_11908 arg1) {
      if (arg1.comp_4795() == 256) {
         this.method_25419();
         return true;
      } else if (this.b != this.j && (arg1.comp_4795() == 266 || arg1.comp_4795() == 267 || arg1.comp_4795() == 264 || arg1.comp_4795() == 265)) {
         this.J = this.J + (arg1.comp_4795() == 266 ? -this.e : (arg1.comp_4795() == 267 ? this.e : (arg1.comp_4795() == 264 ? 1 : -1)));
         this.Obf_863015af();
         return true;
      } else {
         return super.method_25404(arg1);
      }
   }

   public void method_25419() {
      ClientLog.XVoidOps("AutoSell", "Item picker draft discarded");
      this.field_22787.method_1507(this.g);
   }

   private record Type_n(String id, String name, class_1799 icon, String search) {
   }

   private final class Type_u extends GuiWidget {
      private final AuctionItemSelectionPanel.Type_n L;
      private final W2 X = new W2(0.0);

      Type_u(AuctionItemSelectionPanel.Type_n arg2) {
         this.L = arg2;
      }

      @Override
      public void render(class_332 arg1, int arg2, int arg3) {
         boolean flag = AuctionItemSelectionPanel.this.n.contains(this.L.id);
         double d0 = this.X.bAsDouble(!this.contains(arg2, arg3) && !this.y ? 0.0 : 1.0, 160);
         GuiDrawing.EmptyActionMarker(arg1, this.k, this.x, this.V, this.F, AutoCloseableResource.T, Obf_fb0f88b2.xAsInt(flag ? AutoCloseableResource.y : AutoCloseableResource._Z, AutoCloseableResource.h, d0 * 0.6));
         if (!this.L.icon.method_7960()) {
            arg1.method_51427(this.L.icon, this.k + 7, this.x + 7);
         }

         TextDrawing.UAsVoid(arg1, TextDrawing.HAsString(this.L.name, this.V - 54), this.k + 29, this.x + 5, AutoCloseableResource.u);
         TextDrawing.NAsVoid(
            arg1, TextDrawing.zAsString(this.L.id, this.V - 54, TextDrawing.Type_s.HELP), this.k + 29, this.x + 18, AutoCloseableResource.e, TextDrawing.Type_s.HELP
         );
         if (flag) {
            TextDrawing.UAsVoid(arg1, "+", this.k + this.V - 15, this.x + 10, AutoCloseableResource.tAsInt(this.k));
         }

         if (this.y && this.Q) {
            GuiDrawing.dAsVoid(arg1, this.k, this.x, this.V, this.F, AutoCloseableResource.T);
         }

         if (this.contains(arg2, arg3)) {
            String s = this.L.id
               + (
                  AuctionItemSelectionPanel.this.G.contains(this.L.id)
                     ? " | " + AuctionItemSelectionPanel.this.T.getOrDefault(this.L.id, 0) + " eligible inventory stacks"
                     : ""
               )
               + (
                  AuctionItemSelectionPanel.this.R.zAsSet(!AuctionItemSelectionPanel.this.K).contains(this.L.id)
                     ? (AuctionItemSelectionPanel.this.K ? " | Also selected for selling; exclusion wins" : " | Excluded from selling")
                     : ""
               );
            arg1.method_71276(class_2561.method_43470(s), arg2, arg3);
         }
      }

      private void dAsVoid() {
         boolean flag = this.Q;
         AuctionItemSelectionPanel.this.GenericVoidOps(() -> {
            LinkedHashSet linkedhashset = new LinkedHashSet<>(AuctionItemSelectionPanel.this.n);
            if (!linkedhashset.remove(this.L.id)) {
               linkedhashset.add(this.L.id);
            }

            AuctionItemSelectionPanel.this.ChunkRegionHelper(linkedhashset);
         });

         for (GuiWidget guiwidget : AuctionItemSelectionPanel.this.P) {
            if (guiwidget instanceof AuctionItemSelectionPanel.Type_u auctionitemselectionpanel$type_u
               && auctionitemselectionpanel$type_u.L.id.equals(this.L.id)) {
               AuctionItemSelectionPanel.this.b = auctionitemselectionpanel$type_u;
               auctionitemselectionpanel$type_u.y = true;
               auctionitemselectionpanel$type_u.Q = flag;
               break;
            }
         }

         GuiSounds.rAsVoid(GuiSounds.Type_o.CLICK);
      }

      @Override
      public boolean click(double arg1, double arg3, int arg5) {
         if (arg5 == 0 && this.contains(arg1, arg3)) {
            this.dAsVoid();
            return true;
         } else {
            return false;
         }
      }

      @Override
      public boolean key(int arg1) {
         if (!this.y || arg1 != 257 && arg1 != 32) {
            return false;
         } else {
            this.dAsVoid();
            return true;
         }
      }
   }
}
