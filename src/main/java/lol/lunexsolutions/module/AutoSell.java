package lol.lunexsolutions.module;

import lol.lunexsolutions.AuctionItemSelectionPanel;
import lol.lunexsolutions.AuctionSaleConfirmation;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.LunexSolutions;
import lol.lunexsolutions.SelectionSettings;
import lol.lunexsolutions.OeStateCounter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_437;
import net.minecraft.class_476;
import net.minecraft.class_7923;
import net.minecraft.class_9276;
import net.minecraft.class_9288;
import net.minecraft.class_9304;
import net.minecraft.class_9334;

public final class AutoSell extends Module {
   private static final int m = 100;
   private static AutoSell k;
   private final TextSetting W = this.addSetting(new TextSetting("Menu Title", "Exact sell-menu title, ignoring case and surrounding spaces", "Sell"));
   private final NumberSetting V = this.JAsNumberSetting("Min Cycle Delay", "Minimum ticks between inventory cycles", 1);
   private final NumberSetting x = this.JAsNumberSetting("Max Cycle Delay", "Maximum ticks between inventory cycles", 3);
   private final NumberSetting f = this.JAsNumberSetting("Min Click Delay", "Archived reference preference; transfers wait for server acknowledgment", 1);
   private final NumberSetting L = this.JAsNumberSetting("Max Click Delay", "Archived reference preference; transfers wait for server acknowledgment", 3);
   private final NumberSetting S = this.JAsNumberSetting("Menu Open Wait", "Ticks before the additional 20-tick server-response grace period", 3);
   private final BooleanSetting G = this.NAsBooleanSetting("Randomize Delays", "Random cycle range and source pause jitter", true);
   private final BooleanSetting a = this.NAsBooleanSetting("Show Messages", "Report menu opening, transfers, sell clicks and recovery", true);
   private final BooleanSetting N = this.NAsBooleanSetting("Show Stats", "Report attempted confirmations and acknowledged transfers when stopped", true);
   private final BooleanSetting R = this.NAsBooleanSetting("Background Mode", "Archived source preference", true);
   private final ModeSetting t = this.addSetting(
      new ModeSetting(
         "Item Mode",
         "Choose selected items or explicitly allow all inventory items; exclusions always win",
         SelectionSettings.F.getFirst(),
         SelectionSettings.F.toArray(String[]::new)
      )
   );
   private final BooleanSetting j = this.NAsBooleanSetting("Protect Hotbar", "Keep items in the nine hotbar slots", true);
   private final BooleanSetting K = this.NAsBooleanSetting("Protect Named Items", "Keep items with a custom name", true);
   private final BooleanSetting s = this.NAsBooleanSetting("Protect Enchanted Items", "Keep enchanted items and enchanted books", true);
   private final BooleanSetting M = this.NAsBooleanSetting("Protect Filled Containers", "Keep containers and bundles that contain items", true);
   private final TextSetting C = this.oAsE("Selection Version", "1");
   private final TextSetting P = this.oAsE("Selection Error", "");
   private final List<TextSetting> l = new ArrayList<>();
   private final List<TextSetting> p = new ArrayList<>();
   private final OeStateCounter h = new OeStateCounter();
   private Object w;
   private Object z;
   private Object n;
   private class_1707 U;
   private final Map<Integer, class_1799> v = new LinkedHashMap<>();
   private Map<AuctionSaleConfirmation.Type_e, Integer> o = Map.of();
   private Map<AuctionSaleConfirmation.Type_e, Integer> A = Map.of();
   private AuctionSaleConfirmation.Type_g O;
   private class_1799 r = class_1799.field_8037;
   private int b;
   private int F = -1;
   private int Q;
   private int q;
   private int Z;
   private int X;
   private int u;
   private int I;
   private long E;
   private long H;
   private long g;
   private boolean d;
   private boolean B;
   private boolean T;
   private SelectionSettings.Type_r e;

   public AutoSell() {
      super("Auto Sell", "Sell chosen inventory items through a validated server sell menu", Category.PLAYER, -1);
      k = this;
      this.f.visibleWhen(() -> false);
      this.L.visibleWhen(() -> false);
      this.R.visibleWhen(() -> false);

      for (int i = 0; i < 32; i++) {
         this.l.add(this.oAsE(SelectionSettings.CAsString(i), ""));
         this.p.add(this.oAsE(SelectionSettings.RAsString(i), ""));
      }

      for (Setting setting : this.getSettings()) {
         if (SelectionSettings.eAsSet().contains(setting.getName())) {
            this.lAsVoid(setting);
         }
      }
   }

   private void lAsVoid(Setting arg1) {
      arg1.onChanged(var1x -> {
         this.e = null;
         this.H++;
      });
   }

   private TextSetting oAsE(String arg1, String arg2) {
      TextSetting textsetting = this.addSetting(new TextSetting(arg1, "Auto Sell item selection data", arg2));
      textsetting.visibleWhen(() -> false);
      return textsetting;
   }

   private NumberSetting JAsNumberSetting(String arg1, String arg2, int arg3) {
      return this.addSetting(new NumberSetting(arg1, arg2, arg3, 0.0, 20.0, 1.0));
   }

   private BooleanSetting NAsBooleanSetting(String arg1, String arg2, boolean arg3) {
      return this.addSetting(new BooleanSetting(arg1, arg2, arg3));
   }

   public List<Setting<?>> QAsList() {
      return List.of(this.W, this.S);
   }

   public List<Setting<?>> nAsList() {
      return List.of(this.V, this.x, this.f, this.L, this.G);
   }

   public List<Setting<?>> OAsList() {
      return List.of(this.a, this.N, this.R);
   }

   public List<Setting<?>> TAsList() {
      return List.of(this.t, this.j, this.K, this.s, this.M);
   }

   public SelectionSettings.Type_r iAsP7_Type_r() {
      if (this.e == null) {
         LinkedHashMap linkedhashmap = new LinkedHashMap();

         for (Setting setting : this.getSettings()) {
            if (SelectionSettings.eAsSet().contains(setting.getName())) {
               linkedhashmap.put(setting.getName(), setting.getValue());
            }
         }

         this.e = SelectionSettings.gAsP7_Type_r(linkedhashmap);
      }

      return this.e;
   }

   public String qAsString() {
      SelectionSettings.Type_r selectionsettings$type_r = this.iAsP7_Type_r();
      if (!selectionsettings$type_r.error().isEmpty()) {
         return selectionsettings$type_r.error();
      } else {
         long i = selectionsettings$type_r.selected().stream().filter(arg0 -> !class_7923.field_41178.method_10250(class_2960.method_60654(arg0))).count();
         return selectionsettings$type_r.mode()
            + ": "
            + selectionsettings$type_r.selected().size()
            + " selected, "
            + selectionsettings$type_r.excluded().size()
            + " excluded"
            + (i == 0L ? "" : ", " + i + " unavailable")
            + (selectionsettings$type_r.needsSelection() ? ". Choose items to begin." : "");
      }
   }

   public Set<String> zAsSet(boolean arg1) {
      return arg1 ? this.iAsP7_Type_r().excluded() : this.iAsP7_Type_r().selected();
   }

   public void RenderKStage(boolean arg1, Collection<String> arg2) {
      List list = SelectionSettings.cAsList(arg2);
      List list1 = arg1 ? this.p : this.l;
      if (!this.iAsP7_Type_r().error().isEmpty()) {
         this.t.setValue(SelectionSettings.F.getFirst());

         for (TextSetting textsetting : this.l) {
            textsetting.dAsVoid("");
         }

         for (TextSetting textsetting1 : this.p) {
            textsetting1.dAsVoid("");
         }

         this.j.setValue(true);
         this.K.setValue(true);
         this.s.setValue(true);
         this.M.setValue(true);
      }

      for (int i = 0; i < list1.size(); i++) {
         ((TextSetting)list1.get(i)).dAsVoid(i < list.size() ? (String)list.get(i) : "");
      }

      this.C.dAsVoid("1");
      this.P.dAsVoid("");
   }

   public void uAsVoid(class_437 arg1, boolean arg2) {
      getMc().method_1507(new AuctionItemSelectionPanel(arg1, this, arg2));
   }

   public void QuaternionDoubleMath(boolean arg1) {
      if (this.isInGame() && !Lunexheadles.field_1724.method_6047().method_7960()) {
         LinkedHashSet linkedhashset = new LinkedHashSet<>(this.zAsSet(arg1));
         linkedhashset.add(JAsString(Lunexheadles.field_1724.method_6047()));
         this.RenderKStage(arg1, linkedhashset);
         this.Obf_863015af();
      } else {
         throw new IllegalArgumentException("Hold an item first.");
      }
   }

   public void mAsVoid(boolean arg1) {
      this.RenderKStage(arg1, Set.of());
      this.Obf_863015af();
   }

   public void Obf_863015af() {
      LunexSolutions lunexsolutions = LunexSolutions.CAsLunexSolutions();
      if (lunexsolutions != null && lunexsolutions.fAsBo() != null) {
         lunexsolutions.fAsBo().QAsVoid();
      }
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(lol.lunexsolutions.module.ModuleKeystrokesHud.SERVER_STATE_MODIFYING);
   }

   @Override
   public String getStatus() {
      if (!this.isRuntimeActive()) {
         return "Idle";
      } else {
         SelectionSettings.Type_r selectionsettings$type_r = this.iAsP7_Type_r();
         if (!selectionsettings$type_r.error().isEmpty()) {
            return "Repair item selection";
         } else if (selectionsettings$type_r.needsSelection()) {
            return "Choose items to begin";
         } else if (this.O != null) {
            return "Waiting for item transfer";
         } else if (this.B) {
            return "Waiting for sale response";
         } else {
            return switch (this.h.OeStateCounter()) {
               case WAIT_MENU_OPEN -> "Waiting for Sell menu";
               case FILLING_ITEMS, POST_FILL_WAIT -> "Filling Sell menu";
               case CLICK_SELL, POST_SELL_WAIT -> "Confirming selected items";
               default -> "Waiting for eligible items";
            };
         }
      }
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.QuaternionDoubleMath();
         if (this.isInGame() && Lunexheadles.field_1724.field_3944 != null) {
            this.w = Lunexheadles.field_1724;
            this.z = Lunexheadles.field_1687;
            this.n = Lunexheadles.field_1724.field_3944;
            this.E = System.nanoTime();
            this.g = this.H;
            this.kAsVoid(this.iAsP7_Type_r().needsSelection() ? "Choose items to begin; no /sell command will be sent." : "Auto Sell activated.");
            ClientLog.XVoidOps(
               "AutoSell", "Activated with policy={}, selected={}, excluded={}", this.t.getValue(), this.zAsSet(false).size(), this.zAsSet(true).size()
            );
         }
      }
   }

   @Override
   public void onDisable() {
      if (this.E != 0L && this.N.getValue() && this.isInGame()) {
         this.gAsVoid(
            "Auto Sell stopped: " + this.Z + " confirmation attempts, " + this.X + " empty-menu acknowledgments, " + this.q + " acknowledged stack transfers."
         );
      }

      if (this.o.isEmpty() && this.O == null && !this.B && (this.U == null || this.rAsMap(this.U).isEmpty())) {
         this.nAsVoid();
      }

      this.QuaternionDoubleMath();
   }

   private void QuaternionDoubleMath() {
      this.h.EmptyActionMarker();
      this.w = this.z = this.n = null;
      this.U = null;
      this.v.clear();
      this.o = this.A = Map.of();
      this.O = null;
      this.r = class_1799.field_8037;
      this.F = -1;
      this.Q = this.q = this.Z = this.X = this.u = this.I = 0;
      this.d = this.B = this.T = false;
      this.E = 0L;
   }

   @Override
   public void onTick() {
      if (true && this.isInGame() && Lunexheadles.field_1724.field_3944 != null) {
         if (Lunexheadles.field_1724 != this.w || Lunexheadles.field_1687 != this.z || Lunexheadles.field_1724.field_3944 != this.n) {
            this.QuaternionDoubleMath();
            this.onEnable();
         } else if (!Lunexheadles.field_1724.method_5805()) {
            this.RAsVoid("Player is no longer alive; sale cancelled.");
         } else {
            SelectionSettings.Type_r selectionsettings$type_r = this.iAsP7_Type_r();
            if (!selectionsettings$type_r.error().isEmpty()) {
               this.RAsVoid(selectionsettings$type_r.error());
            } else {
               if (this.H != this.g) {
                  if (this.U != null || this.d) {
                     this.RAsVoid("Item selection changed during a sale. Review the menu before restarting.");
                     return;
                  }

                  this.g = this.H;
               }

               class_1707 class_1707 = this.JAsGenericContainerScreenHandler();
               if (this.U != null && class_1707 != this.U) {
                  if (this.B && this.T && class_1707 == null && Lunexheadles.field_1724.field_7512 == Lunexheadles.field_1724.field_7498) {
                     AuctionSaleConfirmation.Type_j auctionsaleconfirmation$type_j = AuctionSaleConfirmation.dAsMp_Type_j(
                        true, ++this.I, Lunexheadles.field_1724.field_7512.method_34255().method_7960(), this.A, this.PAsMap()
                     );
                     if (auctionsaleconfirmation$type_j != AuctionSaleConfirmation.Type_j.WAIT) {
                        if (auctionsaleconfirmation$type_j == AuctionSaleConfirmation.Type_j.CONTINUE) {
                           this.o = Map.of();
                           this.B = this.T = false;
                           this.I = 0;
                           this.U = null;
                           this.v.clear();
                           this.F = -1;
                           this.kAsVoid("Server closed the menu after confirmation. Checking remaining eligible items.");
                           ClientLog.XVoidOps("AutoSell", "Native close settled after confirmation; sale revenue/outcome not measured");
                           this.PlayerActionHandler(OeStateCounter.Type_r.IDLE, this.Obf_fb0f88b2());
                        } else {
                           this.RAsVoid("Sell menu closed with returned or changed inventory. Review the result before restarting.");
                        }
                     }
                  } else {
                     this.RAsVoid(
                        this.B
                           ? "Sell menu closed or changed after confirmation; check the sale result before restarting."
                           : "Sell menu closed or changed; pending sale cancelled."
                     );
                  }
               } else if (!Lunexheadles.field_1724.field_7512.method_34255().method_7960()) {
                  if (this.O != null || this.B) {
                     this.h.mAsVoid();
                     if (((this.h.eAsInt()) < (100) ? 1 : 0) == 0) {
                        this.RAsVoid("Cursor did not clear after the server response; no further click was sent.");
                     }
                  } else if (this.U != null || this.d) {
                     this.RAsVoid("Cursor holds an item; sale cancelled without another click.");
                  }
               } else if (Lunexheadles.field_1755 == null || class_1707 != null || this.d) {
                  this.h.mAsVoid();
                  if (this.U != null && !this.B && !this.IAsBoolean(class_1707)) {
                     this.RAsVoid("Sell menu controls changed; review the menu before restarting.");
                  } else {
                     switch (this.h.OeStateCounter()) {
                        case WAIT_MENU_OPEN:
                           if (class_1707 != null) {
                              this.d = false;
                              this.u = 0;
                              if (this.YAsBoolean(class_1707)) {
                                 this.PlayerActionHandler(OeStateCounter.Type_r.FILLING_ITEMS, 1);
                              }
                           } else if (this.h.wAsBoolean()) {
                              this.d = false;
                              if (((++this.u) < (3) ? 1 : 0) == 0) {
                                 this.RAsVoid("Sell menu did not open after three requests.");
                                 return;
                              }

                              this.PlayerActionHandler(OeStateCounter.Type_r.IDLE, this.BAsInt(3));
                           }
                           break;
                        case FILLING_ITEMS:
                           this.RAsVoid(class_1707);
                           break;
                        case POST_FILL_WAIT:
                           if (this.h.YAsBoolean()) {
                              this.PlayerActionHandler(OeStateCounter.Type_r.CLICK_SELL, 0);
                           }
                           break;
                        case CLICK_SELL:
                           this.eAsVoid(class_1707);
                           break;
                        case POST_SELL_WAIT:
                           if (!this.h.YAsBoolean()) {
                              return;
                           }

                           Map map = this.rAsMap(class_1707);
                           if (AuctionSaleConfirmation.WAsBoolean(this.Q, class_1707.method_37421(), map, this.A, this.PAsMap())) {
                              if (!this.IAsBoolean(class_1707)) {
                                 this.RAsVoid("Sell response changed the menu controls; inspect this server layout before restarting.");
                                 return;
                              }

                              this.B = false;
                              this.X = ((this.X) + (1));
                              this.o = Map.of();
                              this.kAsVoid("Server cleared the selected sell items.");
                              if (this.UAsBoolean()) {
                                 this.PlayerActionHandler(OeStateCounter.Type_r.FILLING_ITEMS, this.BAsInt(1));
                              } else {
                                 this.nAsVoid();
                                 this.PlayerActionHandler(OeStateCounter.Type_r.IDLE, this.Obf_fb0f88b2());
                              }
                           } else if (((this.h.eAsInt()) < (100) ? 1 : 0) == 0) {
                              this.RAsVoid("Sale was rejected, returned items, or did not finish. No duplicate confirmation was sent.");
                           }
                           break;
                        case IDLE:
                           if (this.h.YAsBoolean() && !selectionsettings$type_r.needsSelection()) {
                              if (class_1707 != null && this.UAsBoolean()) {
                                 if (this.YAsBoolean(class_1707)) {
                                    this.PlayerActionHandler(OeStateCounter.Type_r.FILLING_ITEMS, 1);
                                 }
                              } else if (class_1707 == null && this.UAsBoolean()) {
                                 this.PlayerActionHandler(OeStateCounter.Type_r.SEND_COMMAND, 0);
                              } else {
                                 this.PlayerActionHandler(OeStateCounter.Type_r.IDLE, this.Obf_fb0f88b2());
                              }
                              break;
                           }

                           return;
                        case SEND_COMMAND:
                           if (!this.UAsBoolean()) {
                              this.PlayerActionHandler(OeStateCounter.Type_r.IDLE, this.Obf_fb0f88b2());
                              return;
                           }

                           if (Lunexheadles.field_1755 == null && Lunexheadles.field_1724.field_7512 == Lunexheadles.field_1724.field_7498) {
                              this.d = true;
                              Lunexheadles.field_1724.field_3944.method_45730("sell");
                              this.kAsVoid("Sent /sell command.");
                              this.PlayerActionHandler(OeStateCounter.Type_r.WAIT_MENU_OPEN, this.BAsInt(this.S.getValue().intValue()));
                              break;
                           }

                           return;
                        default:
                           this.PlayerActionHandler(OeStateCounter.Type_r.IDLE, this.Obf_fb0f88b2());
                     }
                  }
               }
            }
         }
      }
   }

   private boolean YAsBoolean(class_1707 arg1) {
      this.U = arg1;
      this.v.clear();
      this.F = -1;
      int i = arg1.method_17388() * 9;

      for (int j = i - 9; j < i; j++) {
         class_1799 class_1799 = arg1.method_7611(j).method_7677();
         if (!class_1799.method_7960() && class_1799.method_57826(class_9334.field_49631) && class_1799.method_7947() == 1) {
            if (AuctionSaleConfirmation.RAsBoolean(JAsString(class_1799), class_1799.method_7964().getString(), j, i)) {
               if (this.F != -1) {
                  this.RAsVoid("Multiple sell controls found. This menu layout needs review.");
                  return false;
               }

               this.F = j;
               this.v.put(j, class_1799.method_7972());
            } else if (AuctionSaleConfirmation.ZAsBoolean(JAsString(class_1799), class_1799.method_7964().getString(), j, i)) {
               this.v.put(j, class_1799.method_7972());
            }
         }
      }

      if (this.F < 0) {
         this.RAsVoid("Unsupported Sell menu. Expected one named Sell or Confirm pane in its bottom row.");
         return false;
      } else if (!this.rAsMap(arg1).isEmpty()) {
         this.RAsVoid("Sell menu already contains items. Empty it manually before starting Auto Sell.");
         return false;
      } else {
         this.o = Map.of();
         this.g = this.H;
         ClientLog.XVoidOps("AutoSell", "Validated {}-row menu, confirm slot={}, controls={}", arg1.method_17388(), this.F + 1, this.v.size());
         return true;
      }
   }

   private void RAsVoid(class_1707 arg1) {
      if (arg1 != null && Lunexheadles.field_1761 != null) {
         if (this.O != null) {
            class_1799 class_1799 = arg1.method_7611(this.b).method_7677();
            int i = class_1799.method_7960() ? 0 : (class_1799.method_31577(class_1799, this.r) ? class_1799.method_7947() : -1);
            int j = this.O.accepted(arg1.method_37421(), i, this.rAsMap(arg1), this.PAsMap());
            if (j > 0) {
               this.o = AuctionSaleConfirmation.OAsMap(this.o, this.O.key(), j);
               this.q++;
               this.O = null;
               this.r = class_1799.field_8037;
               if (!this.HAsBoolean(arg1)) {
                  return;
               }

               this.PlayerActionHandler(OeStateCounter.Type_r.FILLING_ITEMS, this.BAsInt(1));
            } else if (this.h.eAsInt() >= 100) {
               this.RAsVoid("Item transfer was rejected, the menu is full, or the server did not respond. No repeat click was sent.");
            }
         } else if (this.h.YAsBoolean() && this.HAsBoolean(arg1)) {
            for (int k = arg1.method_17388() * 9; k < arg1.field_7761.size(); k++) {
               class_1735 class_1735 = arg1.method_7611(k);
               if (class_1735.field_7871 == Lunexheadles.field_1724.method_31548()
                  && this.fAsBoolean(class_1735.method_7677(), class_1735.method_34266())
                  && this.pAsBoolean(arg1, class_1735.method_7677())) {
                  if (this.JAsGenericContainerScreenHandler() == arg1
                     && Lunexheadles.field_1724.field_7512 == arg1
                     && arg1.method_34255().method_7960()
                     && this.H == this.g
                     && this.IAsBoolean(arg1)) {
                     this.b = k;
                     this.r = class_1735.method_7677().method_7972();
                     this.O = new AuctionSaleConfirmation.Type_g(
                        arg1.method_37421(), QAsMp_Type_e(this.r), this.r.method_7947(), this.rAsMap(arg1), this.PAsMap()
                     );
                     Lunexheadles.field_1761.method_2906(arg1.field_7763, k, 0, class_1713.field_7794, Lunexheadles.field_1724);
                     this.PlayerActionHandler(OeStateCounter.Type_r.FILLING_ITEMS, 1);
                     return;
                  }

                  return;
               }
            }

            if (this.o.isEmpty()) {
               this.nAsVoid();
               this.PlayerActionHandler(OeStateCounter.Type_r.IDLE, this.Obf_fb0f88b2());
            } else {
               this.PlayerActionHandler(OeStateCounter.Type_r.POST_FILL_WAIT, this.BAsInt(1));
            }
         }
      }
   }

   private boolean HAsBoolean(class_1707 arg1) {
      if (!this.rAsMap(arg1).equals(this.o)) {
         this.RAsVoid("Unexplained or returned items in the sell menu. Review them manually; no confirmation was sent.");
         return false;
      } else {
         for (int i = 0; i < arg1.method_17388() * 9; i++) {
            if (!this.v.containsKey(i)) {
               class_1799 class_1799 = arg1.method_7611(i).method_7677();
               if (!class_1799.method_7960() && !this.fAsBoolean(class_1799, -1)) {
                  this.RAsVoid("Protected or excluded item in sell slot " + (i + 1) + ". No confirmation was sent.");
                  return false;
               }
            }
         }

         return true;
      }
   }

   private boolean pAsBoolean(class_1707 arg1, class_1799 arg2) {
      for (int i = 0; i < arg1.method_17388() * 9; i++) {
         if (!this.v.containsKey(i)) {
            class_1735 class_1735 = arg1.method_7611(i);
            class_1799 class_1799 = class_1735.method_7677();
            if (AuctionSaleConfirmation.aAsBoolean(
               class_1799.method_7960(),
               class_1799.method_31577(arg2, class_1799),
               class_1735.method_7680(arg2),
               class_1799.method_7947(),
               class_1735.method_7676(arg2)
            )) {
               return true;
            }
         }
      }

      return false;
   }

   private void eAsVoid(class_1707 arg1) {
      if (arg1 != null
         && Lunexheadles.field_1761 != null
         && !this.B
         && !this.o.isEmpty()
         && this.HAsBoolean(arg1)
         && this.IAsBoolean(arg1)
         && this.JAsGenericContainerScreenHandler() == arg1
         && arg1.method_34255().method_7960()
         && Lunexheadles.field_1724.field_7512 == arg1
         && this.H == this.g) {
         this.Q = arg1.method_37421();
         this.A = this.PAsMap();
         this.B = true;
         Lunexheadles.field_1761.method_2906(arg1.field_7763, this.F, 0, class_1713.field_7790, Lunexheadles.field_1724);
         this.Z++;
         this.kAsVoid("Sent one confirmation for the selected items.");
         this.PlayerActionHandler(OeStateCounter.Type_r.POST_SELL_WAIT, this.BAsInt(1));
      }
   }

   private boolean IAsBoolean(class_1707 arg1) {
      if (arg1 != null && arg1 == this.U && this.F >= 0) {
         for (Entry entry : this.v.entrySet()) {
            if (!class_1799.method_7973((class_1799)entry.getValue(), arg1.method_7611((Integer)entry.getKey()).method_7677())) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private boolean UAsBoolean() {
      for (int i = 0; i < 36; i++) {
         if (this.fAsBoolean(Lunexheadles.field_1724.method_31548().method_5438(i), i)) {
            return true;
         }
      }

      return false;
   }

   private boolean fAsBoolean(class_1799 arg1, int arg2) {
      return this.iAsP7_Type_r().eligible(aAsP7_Type_o(arg1, arg2));
   }

   public static SelectionSettings.Type_o aAsP7_Type_o(class_1799 arg0, int arg1) {
      class_9288 class_9288 = (class_9288)arg0.method_58694(class_9334.field_49622);
      class_9276 class_9276 = (class_9276)arg0.method_58694(class_9334.field_49650);
      class_9304 class_9304 = (class_9304)arg0.method_58694(class_9334.field_49643);
      int i = class_9288 != null && class_9288.method_59714().iterator().hasNext() || class_9276 != null && !class_9276.method_57429() ? 1 : 0;
      return new SelectionSettings.Type_o(
         JAsString(arg0),
         arg0.method_7947(),
         arg1,
         arg0.method_57826(class_9334.field_49631),
         arg0.method_7942() || class_9304 != null && !class_9304.method_57543(),
         i != 0
      );
   }

   private Map<AuctionSaleConfirmation.Type_e, Integer> rAsMap(class_1707 arg1) {
      HashMap hashmap = new HashMap();

      for (int i = 0; i < arg1.method_17388() * 9; i++) {
         if (!this.v.containsKey(i)) {
            tAsVoid(hashmap, arg1.method_7611(i).method_7677());
         }
      }

      return Map.copyOf(hashmap);
   }

   private Map<AuctionSaleConfirmation.Type_e, Integer> PAsMap() {
      HashMap hashmap = new HashMap();

      for (int i = 0; i < 36; i++) {
         tAsVoid(hashmap, Lunexheadles.field_1724.method_31548().method_5438(i));
      }

      return Map.copyOf(hashmap);
   }

   private static void tAsVoid(Map<AuctionSaleConfirmation.Type_e, Integer> arg0, class_1799 arg1) {
      if (!arg1.method_7960()) {
         arg0.merge(QAsMp_Type_e(arg1), arg1.method_7947(), Integer::sum);
      }
   }

   private static AuctionSaleConfirmation.Type_e QAsMp_Type_e(class_1799 arg0) {
      return new AuctionSaleConfirmation.Type_e(JAsString(arg0), arg0.method_7972().method_57353());
   }

   private static String JAsString(class_1799 arg0) {
      return class_7923.field_41178.method_10221(arg0.method_7909()).toString();
   }

   private class_1707 JAsGenericContainerScreenHandler() {
      return Lunexheadles.field_1755 instanceof class_476 class_476
            && Lunexheadles.field_1724.field_7512 instanceof class_1707 class_1707
            && class_476.method_17577() == class_1707
            && OeStateCounter.dAsBoolean(class_476.method_25440().getString(), this.W.getValue())
         ? class_1707
         : null;
   }

   public static boolean vAsBoolean(class_1707 arg0) {
      return k != null && k.isEnabled() && true
         ? k != null && k.isRuntimeActive() && k.isInGame() && k.JAsGenericContainerScreenHandler() == arg0
         : false;
   }

   public static void ItemStackHelper(int arg0) {
      AutoSell autosell = k;
      if (autosell != null && autosell.isRuntimeActive() && autosell.U != null && autosell.B && autosell.U.field_7763 == arg0) {
         autosell.T = true;
         autosell.I = 0;
      }
   }

   private void PlayerActionHandler(OeStateCounter.Type_r arg1, int arg2) {
      this.h.QAsVoid(arg1, arg2);
   }

   private int BAsInt(int arg1) {
      return OeStateCounter.SAsInt(arg1, this.G.getValue(), ThreadLocalRandom.current());
   }

   private int Obf_fb0f88b2() {
      return OeStateCounter.lAsInt(this.V.getValue().intValue(), this.x.getValue().intValue(), this.G.getValue(), ThreadLocalRandom.current());
   }

   private void nAsVoid() {
      if (this.U != null && this.isInGame() && Lunexheadles.field_1724 == this.w && Lunexheadles.field_1687 == this.z && Lunexheadles.field_1724.field_7512 == this.U) {
         Lunexheadles.field_1724.method_7346();
      }

      this.U = null;
      this.v.clear();
      this.F = -1;
      this.d = this.B = false;
   }

   private void RAsVoid(String arg1) {
      ClientLog.oAsVoid("AutoSell", "{} Stopped; enable again to retry.", arg1);
      this.gAsVoid(arg1);
      this.disable();
   }

   private void kAsVoid(String arg1) {
      if (this.a.getValue()) {
         this.gAsVoid(arg1);
      }
   }

   private void gAsVoid(String arg1) {
      if (this.isInGame()) {
         Lunexheadles.method_44714().method_44736(class_2561.method_43470("[Auto Sell] " + arg1), false);
      }
   }
}
