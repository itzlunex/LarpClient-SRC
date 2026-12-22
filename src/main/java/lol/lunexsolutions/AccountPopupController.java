package lol.lunexsolutions;

import lol.lunexsolutions.account.AccountVault;
import lol.lunexsolutions.account.MicrosoftAccounts;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_5481;

public final class AccountPopupController {
   static final UUID D = new UUID(0L, 0L);
   private static final int o = -2;
   private static final int L = 20;
   private final class_437 O;
   private final MicrosoftAccounts g = MicrosoftAccounts.INSTANCE;
   private final W2 S = new W2(0.0);
   private final TextInputWidget k;
   private final TextInputWidget j;
   private final TextInputWidget Z;
   private final TextInputWidget P;
   private MenuLayout.Type_c r = new MenuLayout.Type_c(8, 8, 120, 22);
   private AccountPopupController.Type_s W = AccountPopupController.Type_s.ACCOUNTS;
   private ProxyValidation.Type_j E = ProxyValidation.Type_j.SOCKS5;
   private boolean u;
   private boolean T;
   private boolean v;
   private int a;
   private int B;
   private int U;
   private int A;
   private int f;
   private int b = -2147483648;
   private int c;
   private String N = "";
   private UUID q;
   private class_320 l;

   public AccountPopupController(class_437 arg1) {
      this.O = arg1;
      this.k = new TextInputWidget("Paste access token", var1x -> this.N = "", 8192).OAsQq().MAsQq(this::AAsVoid);
      this.j = new TextInputWidget("Proxy host:port", this::lAsVoid, 300).MAsQq(this::Obf_863015af);
      this.Z = new TextInputWidget("Username (optional)", var1x -> this.N = "", 255).MAsQq(this::Obf_863015af);
      this.P = new TextInputWidget("Password (optional)", var1x -> this.N = "", 255).OAsQq().MAsQq(this::Obf_863015af);
   }

   public boolean yAsBoolean() {
      return this.u;
   }

   public void fAsVoid(MenuLayout.Type_c arg1) {
      this.r = arg1;
   }

   public void jAsVoid() {
      if (this.u) {
         this.mAsVoid();
      } else {
         this.u = true;
         this.v = false;
         this.q = null;
         this.T = false;
         this.B = this.U = 0;
         this.W = AccountPopupController.Type_s.ACCOUNTS;
         this.lAsVoid();
         this.l = class_310.method_1551().method_1548();
         this.S.aAsVoid(0.0);
         this.g.open(this.O);
      }
   }

   public void mAsVoid() {
      if (this.u) {
         this.g.cancel(this.O);
      }

      this.u = false;
      this.v = false;
      this.q = null;
      this.W = AccountPopupController.Type_s.ACCOUNTS;
      this.lAsVoid();
   }

   public static List<AccountPopupController.Type_y> VAsList(class_320 arg0, class_320 arg1, List<AccountVault.Entry> arg2, boolean arg3) {
      LinkedHashMap linkedhashmap = new LinkedHashMap();
      AccountVault.Entry accountvault$entry = arg2.stream().filter(var1x -> var1x.id().equals(arg0.method_44717())).findFirst().orElse(null);
      linkedhashmap.put(
         arg0.method_44717(),
         new AccountPopupController.Type_y(
            arg0.method_44717(), arg0.method_1676(), true, accountvault$entry != null, false, accountvault$entry == null ? "" : JAsString(accountvault$entry)
         )
      );

      for (AccountVault.Entry accountvault$entry1 : arg2) {
         linkedhashmap.putIfAbsent(
            accountvault$entry1.id(),
            new AccountPopupController.Type_y(accountvault$entry1.id(), accountvault$entry1.name(), false, true, false, JAsString(accountvault$entry1))
         );
      }

      if (arg3 && arg1 != null) {
         linkedhashmap.putIfAbsent(arg1.method_44717(), new AccountPopupController.Type_y(arg1.method_44717(), arg1.method_1676(), false, false, true, ""));
      }

      return List.copyOf(linkedhashmap.values());
   }

   public static List<AccountPopupController.Type_y> OAsList(List<ProxyValidation> arg0, UUID arg1) {
      ArrayList arraylist = new ArrayList();
      arraylist.add(new AccountPopupController.Type_y(D, "No proxy", arg1 == null, false, false, "Direct"));

      for (ProxyValidation proxyvalidation : arg0) {
         arraylist.add(
            new AccountPopupController.Type_y(
               proxyvalidation.id(), proxyvalidation.label(), proxyvalidation.id().equals(arg1), true, false, proxyvalidation.authenticated() ? "Login" : ""
            )
         );
      }

      return List.copyOf(arraylist);
   }

   private static String JAsString(AccountVault.Entry arg0) {
      if (!arg0.token()) {
         return "";
      } else {
         Instant instant = arg0.tokenExpiry();
         return instant != null && instant.isBefore(Instant.now()) ? "Expired" : "Token";
      }
   }

   private List<AccountPopupController.Type_y> IAsList() {
      if (this.W == AccountPopupController.Type_s.PROXIES) {
         return OAsList(this.g.proxies(), this.g.activeProxyId());
      } else {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         return VAsList(class_310.method_1548(), this.g.launcher(), this.g.entries(), this.g.canReturn(class_310));
      }
   }

   private AccountPopupController.Type_m BAsQ2_Type_m() {
      if (this.v) {
         return AccountPopupController.Type_m.RESET;
      } else if (this.g.busy()) {
         return this.g.code().isBlank() ? AccountPopupController.Type_m.BUSY : AccountPopupController.Type_m.CODE;
      } else if (!this.g.unlocked()) {
         return AccountPopupController.Type_m.UNAVAILABLE;
      } else {
         return switch (this.W) {
            case ACCOUNTS -> AccountPopupController.Type_m.LIST;
            case TOKEN -> AccountPopupController.Type_m.TOKEN;
            case PROXIES -> AccountPopupController.Type_m.PROXIES;
            case PROXY_FORM -> AccountPopupController.Type_m.PROXY_FORM;
         };
      }
   }

   private static boolean JAsBoolean(AccountPopupController.Type_m arg0) {
      return arg0 == AccountPopupController.Type_m.LIST || arg0 == AccountPopupController.Type_m.PROXIES;
   }

   private static boolean TAsBoolean(AccountPopupController.Type_m arg0) {
      return arg0 == AccountPopupController.Type_m.TOKEN || arg0 == AccountPopupController.Type_m.PROXY_FORM;
   }

   public static AccountPopupController.Type_w CAsQ2_Type_w(
      int arg0, int arg1, MenuLayout.Type_c arg2, int arg3, int arg4, AccountPopupController.Type_m arg5, boolean arg6
   ) {
      int i = Math.max(1, Math.min(280, arg0 - 16));
      int j = JAsBoolean(arg5) && arg6 ? 28 : 0;

      int k = switch (arg5) {
         case LIST, PROXIES -> Math.min(6, Math.max(1, arg3)) * 32 + 46 + j;
         case BUSY -> 94;
         case CODE -> 166;
         case UNAVAILABLE -> 150;
         case RESET -> 124;
         case TOKEN -> 158;
         case PROXY_FORM -> 200;
      };
      int l = Math.clamp((long)(arg2.x() + arg2.width() / 2 - i / 2), 8, Math.max(8, arg0 - i - 8));
      int i1 = arg2.y() + arg2.height() + 4;
      int j1 = JAsBoolean(arg5) ? 78 + j : k;
      int k1 = arg1 - 8 - i1;
      int l1 = arg2.y() - 12;
      int i2 = k1 < j1 && l1 > k1 ? 1 : 0;
      int j2 = i2 != 0 ? l1 : k1;
      int k2 = Math.max(1, Math.min(Math.min(k, Math.max(j1, j2)), arg1 - 16));
      int l2 = i2 != 0 ? arg2.y() - k2 - 4 : i1;
      int i3 = Math.clamp((long)l2, 8, Math.max(8, arg1 - k2 - 8));
      int j3 = Math.max(1, (k2 - 46 - j) / 32);
      return new AccountPopupController.Type_w(
         new MenuLayout.Type_c(l, i3, i, k2), new MenuLayout.Type_c(l + 6, i3 + k2 - 34, i - 12, 28), j3, Math.clamp((long)arg4, 0, Math.max(0, arg3 - j3)), j
      );
   }

   public static MenuLayout.Type_c gAsD8_Type_c(AccountPopupController.Type_w arg0, AccountPopupController.Type_m arg1, int arg2) {
      MenuLayout.Type_c menulayout$type_c = arg0.panel();
      int i = arg1 == AccountPopupController.Type_m.PROXY_FORM ? 4 : 1;
      int j = menulayout$type_c.y() + (arg1 == AccountPopupController.Type_m.TOKEN ? 50 : 26);
      int k = arg0.footer().y() - 4 - 20;
      int l = Math.max(12, Math.min(26, (k - j) / i));
      return new MenuLayout.Type_c(menulayout$type_c.x() + 10, j + arg2 * l, menulayout$type_c.width() - 20, Math.max(10, Math.min(20, l - 4)));
   }

   private AccountPopupController.Type_w hAsQ2_Type_w(AccountPopupController.Type_m arg1, int arg2) {
      return CAsQ2_Type_w(this.O.field_22789, this.O.field_22790, this.r, arg2, this.a, arg1, !this.eAsString(arg1).isBlank());
   }

   private static boolean WAsBoolean(MenuLayout.Type_c arg0, double arg1, double arg3) {
      return arg1 >= arg0.x() && arg3 >= arg0.y() && arg1 < arg0.x() + arg0.width() && arg3 < arg0.y() + arg0.height();
   }

   private String eAsString(AccountPopupController.Type_m arg1) {
      if (TAsBoolean(arg1)) {
         return !this.N.isEmpty() ? this.N : (this.g.error() ? this.g.status() : "");
      } else {
         return arg1 == AccountPopupController.Type_m.PROXIES && this.g.status().isBlank() && ProxyRoute.jAsString() != null
            ? ProxyRoute.jAsString()
            : this.g.status();
      }
   }

   private boolean pAsBoolean(AccountPopupController.Type_m arg1) {
      if (TAsBoolean(arg1)) {
         return true;
      } else {
         return arg1 == AccountPopupController.Type_m.PROXIES && this.g.status().isBlank() ? ProxyRoute.jAsString() != null : this.g.error();
      }
   }

   private static boolean BAsBoolean() {
      return ProxyRoute.fAsPy_Type_y() != null || ProxyRoute.jAsString() != null;
   }

   private static String zAsString() {
      return ProxyRoute.fAsPy_Type_y() != null ? "Proxy: On" : (ProxyRoute.jAsString() != null ? "Proxy: Paused" : "Proxy: Off");
   }

   private int EAsInt(AccountPopupController.Type_w arg1, int arg2, int arg3, int arg4) {
      for (int i = arg1.scroll(); i < Math.min(arg2, arg1.scroll() + arg1.capacity()); i++) {
         if (WAsBoolean(arg1.row(i), arg3, arg4)) {
            return i;
         }
      }

      return -1;
   }

   private static List<MenuLayout.Type_c> eAsList(MenuLayout.Type_c arg0, int arg1) {
      int i = (arg0.width() - 4 * (arg1 - 1)) / arg1;
      ArrayList arraylist = new ArrayList();

      for (int j = 0; j < arg1; j++) {
         arraylist.add(
            new MenuLayout.Type_c(arg0.x() + j * (i + 4), arg0.y(), j == arg1 - 1 ? arg0.x() + arg0.width() - (arg0.x() + j * (i + 4)) : i, arg0.height())
         );
      }

      return arraylist;
   }

   private List<AccountPopupController.Type_e> BlockPosListUtils(
      AccountPopupController.Type_w arg1, AccountPopupController.Type_m arg2, List<AccountPopupController.Type_y> arg3, int arg4
   ) {
      ArrayList arraylist = new ArrayList();
      MenuLayout.Type_c menulayout$type_c = arg1.footer();
      MenuLayout.Type_c menulayout$type_c1 = new MenuLayout.Type_c(menulayout$type_c.x(), menulayout$type_c.y() - 30, menulayout$type_c.width(), 24);
      switch (arg2) {
         case LIST:
         case PROXIES:
            int i = arg2 == AccountPopupController.Type_m.PROXIES ? 1 : 0;
            if (arg4 >= arg1.scroll() && arg4 < Math.min(arg3.size(), arg1.scroll() + arg1.capacity())) {
               AccountPopupController.Type_y accountpopupcontroller$type_y = arg3.get(arg4);
               MenuLayout.Type_c menulayout$type_c2 = arg1.row(arg4);
               int j = menulayout$type_c2.x() + menulayout$type_c2.width() - 4;
               if (accountpopupcontroller$type_y.id().equals(this.q)) {
                  arraylist.add(new AccountPopupController.Type_e(new MenuLayout.Type_c(j - 124, menulayout$type_c2.y() + 4, 64, 24), "Remove?", () -> {
                     this.q = null;
                     if (i != 0) {
                        this.g.removeProxy(this.O, accountpopupcontroller$type_y.id());
                     } else {
                        this.g.remove(this.O, accountpopupcontroller$type_y.id());
                     }
                  }, true, false, arg4));
                  arraylist.add(
                     new AccountPopupController.Type_e(
                        new MenuLayout.Type_c(j - 56, menulayout$type_c2.y() + 4, 56, 24), "Cancel", () -> this.q = null, false, false, arg4
                     )
                  );
               } else {
                  if (!accountpopupcontroller$type_y.current()) {
                     arraylist.add(
                        new AccountPopupController.Type_e(
                           new MenuLayout.Type_c(j - (accountpopupcontroller$type_y.saved() ? 124 : 56), menulayout$type_c2.y() + 4, 56, 24),
                           i != 0 ? "Use" : "AuraEffectDispatcher",
                           () -> {
                              if (i != 0) {
                                 if (accountpopupcontroller$type_y.id().equals(D)) {
                                    this.g.proxyOff(this.O);
                                 } else {
                                    this.g.useProxy(this.O, accountpopupcontroller$type_y.id());
                                 }
                              } else if (accountpopupcontroller$type_y.launcher()) {
                                 this.g.returnToLauncher(this.O);
                              } else {
                                 this.g.switchTo(this.O, accountpopupcontroller$type_y.id());
                              }
                           },
                           false,
                           false,
                           arg4
                        )
                     );
                  }

                  if (accountpopupcontroller$type_y.saved()) {
                     arraylist.add(
                        new AccountPopupController.Type_e(
                           new MenuLayout.Type_c(j - 64, menulayout$type_c2.y() + 4, 64, 24),
                           "Remove",
                           () -> this.q = accountpopupcontroller$type_y.id(),
                           true,
                           false,
                           arg4
                        )
                     );
                  }
               }
            }

            if (i != 0) {
               List list5 = eAsList(menulayout$type_c, 2);
               arraylist.add(
                  new AccountPopupController.Type_e(
                     (MenuLayout.Type_c)list5.get(0), "+ Add proxy", () -> this.bAsVoid(AccountPopupController.Type_s.PROXY_FORM), false, false, arg3.size()
                  )
               );
               arraylist.add(
                  new AccountPopupController.Type_e(
                     (MenuLayout.Type_c)list5.get(1), "Back", () -> this.bAsVoid(AccountPopupController.Type_s.ACCOUNTS), false, false, arg3.size()
                  )
               );
            } else {
               List list6 = eAsList(menulayout$type_c, 3);
               arraylist.add(new AccountPopupController.Type_e((MenuLayout.Type_c)list6.get(0), "+ Microsoft", () -> {
                  this.q = null;
                  this.g.add(this.O);
               }, false, false, arg3.size()));
               arraylist.add(
                  new AccountPopupController.Type_e(
                     (MenuLayout.Type_c)list6.get(1), "+ Token", () -> this.bAsVoid(AccountPopupController.Type_s.TOKEN), false, false, arg3.size()
                  )
               );
               arraylist.add(
                  new AccountPopupController.Type_e(
                     (MenuLayout.Type_c)list6.get(2), zAsString(), () -> this.bAsVoid(AccountPopupController.Type_s.PROXIES), false, BAsBoolean(), arg3.size()
                  )
               );
            }
            break;
         case BUSY:
            arraylist.add(new AccountPopupController.Type_e(menulayout$type_c, "Cancel", () -> this.g.cancel(this.O), false, false, 0));
            break;
         case CODE:
            List list = eAsList(menulayout$type_c1, 2);
            arraylist.add(new AccountPopupController.Type_e((MenuLayout.Type_c)list.get(0), "Open Microsoft", this.g::openBrowser, false, false, 0));
            arraylist.add(new AccountPopupController.Type_e((MenuLayout.Type_c)list.get(1), "Copy code", this.g::copyCode, false, false, 0));
            arraylist.add(new AccountPopupController.Type_e(menulayout$type_c, "Cancel", () -> this.g.cancel(this.O), false, false, 0));
            break;
         case UNAVAILABLE:
            List list1 = eAsList(menulayout$type_c1, 2);
            arraylist.add(new AccountPopupController.Type_e((MenuLayout.Type_c)list1.get(0), "Retry", () -> this.g.open(this.O), false, false, 0));
            if (this.g.exists()) {
               arraylist.add(new AccountPopupController.Type_e((MenuLayout.Type_c)list1.get(1), "Start new list", () -> this.v = true, false, false, 0));
            }

            if (BAsBoolean()) {
               List list7 = eAsList(menulayout$type_c, 2);
               arraylist.add(new AccountPopupController.Type_e((MenuLayout.Type_c)list7.get(0), "Proxy off", () -> this.g.proxyOff(this.O), false, false, 0));
               arraylist.add(new AccountPopupController.Type_e((MenuLayout.Type_c)list7.get(1), "Close", this::mAsVoid, false, false, 0));
            } else {
               arraylist.add(new AccountPopupController.Type_e(menulayout$type_c, "Close", this::mAsVoid, false, false, 0));
            }
            break;
         case RESET:
            List list2 = eAsList(menulayout$type_c, 2);
            arraylist.add(new AccountPopupController.Type_e((MenuLayout.Type_c)list2.get(0), "Start new list", () -> {
               this.v = false;
               this.g.archive(this.O);
            }, true, false, 0));
            arraylist.add(new AccountPopupController.Type_e((MenuLayout.Type_c)list2.get(1), "Cancel", () -> this.v = false, false, false, 0));
            break;
         case TOKEN:
            List list3 = eAsList(menulayout$type_c, 3);
            arraylist.add(new AccountPopupController.Type_e((MenuLayout.Type_c)list3.get(0), "Paste", this::XVoidOps, false, false, 0));
            arraylist.add(new AccountPopupController.Type_e((MenuLayout.Type_c)list3.get(1), "Sign in", this::AAsVoid, false, false, 0));
            arraylist.add(
               new AccountPopupController.Type_e(
                  (MenuLayout.Type_c)list3.get(2), "Cancel", () -> this.bAsVoid(AccountPopupController.Type_s.ACCOUNTS), false, false, 0
               )
            );
            break;
         case PROXY_FORM:
            List list4 = eAsList(gAsD8_Type_c(arg1, arg2, 0), 3);

            for (ProxyValidation.Type_j proxyvalidation$type_j : ProxyValidation.Type_j.values()) {
               arraylist.add(
                  new AccountPopupController.Type_e((MenuLayout.Type_c)list4.get(proxyvalidation$type_j.ordinal()), proxyvalidation$type_j.I, () -> {
                     this.E = proxyvalidation$type_j;
                     this.N = "";
                  }, false, proxyvalidation$type_j == this.E, -2)
               );
            }

            List list8 = eAsList(menulayout$type_c, 2);
            arraylist.add(new AccountPopupController.Type_e((MenuLayout.Type_c)list8.get(0), "Save and use", this::Obf_863015af, false, false, 0));
            arraylist.add(
               new AccountPopupController.Type_e(
                  (MenuLayout.Type_c)list8.get(1), "Cancel", () -> this.bAsVoid(AccountPopupController.Type_s.PROXIES), false, false, 0
               )
            );
      }

      return arraylist;
   }

   private List<TextInputWidget> JAsList(AccountPopupController.Type_m arg1) {
      return arg1 == AccountPopupController.Type_m.TOKEN
         ? List.of(this.k)
         : (arg1 == AccountPopupController.Type_m.PROXY_FORM ? List.of(this.j, this.Z, this.P) : List.of());
   }

   private List<Object> lAsList(AccountPopupController.Type_m arg1, List<AccountPopupController.Type_e> arg2) {
      ArrayList arraylist = new ArrayList();

      for (AccountPopupController.Type_e accountpopupcontroller$type_e : arg2) {
         if (accountpopupcontroller$type_e.line() == -2) {
            arraylist.add(accountpopupcontroller$type_e);
         }
      }

      arraylist.addAll(this.JAsList(arg1));

      for (AccountPopupController.Type_e accountpopupcontroller$type_e1 : arg2) {
         if (accountpopupcontroller$type_e1.line() != -2) {
            arraylist.add(accountpopupcontroller$type_e1);
         }
      }

      return arraylist;
   }

   private void lAsVoid(AccountPopupController.Type_w arg1, AccountPopupController.Type_m arg2) {
      List list = this.JAsList(arg2);

      for (int i = 0; i < list.size(); i++) {
         MenuLayout.Type_c menulayout$type_c = gAsD8_Type_c(arg1, arg2, arg2 == AccountPopupController.Type_m.PROXY_FORM ? i + 1 : i);
         ((TextInputWidget)list.get(i)).bounds(menulayout$type_c.x(), menulayout$type_c.y(), menulayout$type_c.width());
         ((TextInputWidget)list.get(i)).F = menulayout$type_c.height();
      }
   }

   private void zAsVoid(List<Object> arg1) {
      for (TextInputWidget textinputwidget : List.of(this.k, this.j, this.Z, this.P)) {
         textinputwidget.y = this.A >= 0 && this.A < arg1.size() && arg1.get(this.A) == textinputwidget;
      }
   }

   private void bAsVoid(AccountPopupController.Type_s arg1) {
      this.W = arg1;
      this.q = null;
      this.a = 0;
      this.B = 0;
      this.U = 0;
      this.N = "";
      this.g.clearMessage();
      if (arg1 == AccountPopupController.Type_s.ACCOUNTS || arg1 == AccountPopupController.Type_s.PROXIES) {
         this.lAsVoid();
      }

      AccountPopupController.Type_m accountpopupcontroller$type_m = this.BAsQ2_Type_m();
      if (TAsBoolean(accountpopupcontroller$type_m)) {
         List list = this.lAsList(
            accountpopupcontroller$type_m, this.BlockPosListUtils(this.hAsQ2_Type_w(accountpopupcontroller$type_m, 0), accountpopupcontroller$type_m, List.of(), -1)
         );
         this.A = list.indexOf(this.JAsList(accountpopupcontroller$type_m).getFirst());
         this.zAsVoid(list);
      }
   }

   private void lAsVoid() {
      for (TextInputWidget textinputwidget : List.of(this.k, this.j, this.Z, this.P)) {
         textinputwidget.W = "";
         textinputwidget.hAsVoid();
      }

      this.f = 0;
      this.A = 0;
      this.N = "";
      this.E = ProxyValidation.Type_j.SOCKS5;
   }

   private void AAsVoid() {
      if (this.BAsQ2_Type_m() == AccountPopupController.Type_m.TOKEN) {
         this.N = "";
         this.g.addToken(this.O, this.k.W, () -> {
            this.k.W = "";
            this.bAsVoid(AccountPopupController.Type_s.ACCOUNTS);
         });
      }
   }

   private void XVoidOps() {
      String s = class_310.method_1551().field_1774.method_1460();
      this.k.W = "";
      this.k.y = true;
      this.k.HAsVoid(s);
      AccountPopupController.Type_m accountpopupcontroller$type_m = this.BAsQ2_Type_m();
      List list = this.lAsList(
         accountpopupcontroller$type_m, this.BlockPosListUtils(this.hAsQ2_Type_w(accountpopupcontroller$type_m, 0), accountpopupcontroller$type_m, List.of(), -1)
      );
      this.A = list.indexOf(this.k);
      this.zAsVoid(list);
   }

   private void Obf_863015af() {
      if (this.BAsQ2_Type_m() == AccountPopupController.Type_m.PROXY_FORM) {
         ProxyValidation proxyvalidation;
         try {
            proxyvalidation = ProxyValidation.parse(this.E, this.j.W, this.Z.W, this.P.W);
         } catch (IllegalArgumentException illegalargumentexception) {
            this.N = illegalargumentexception.getMessage();
            return;
         }

         this.N = "";
         this.g.saveProxy(this.O, proxyvalidation, () -> this.bAsVoid(AccountPopupController.Type_s.PROXIES));
      }
   }

   private void lAsVoid(String arg1) {
      this.N = "";
      int i = this.f;
      this.f = arg1.length();
      if (arg1.length() - i > 1) {
         ProxyValidation.Type_i proxyvalidation$type_i = ProxyValidation.split(arg1, this.E);
         if (proxyvalidation$type_i != null) {
            this.E = proxyvalidation$type_i.type();
            this.j.W = proxyvalidation$type_i.address();
            this.f = this.j.W.length();
            if (!proxyvalidation$type_i.username().isEmpty() || !proxyvalidation$type_i.password().isEmpty()) {
               this.Z.W = proxyvalidation$type_i.username();
               this.P.W = proxyvalidation$type_i.password();
            }
         }
      }
   }

   public void WAsVoid(class_332 arg1, int arg2, int arg3) {
      if (this.u) {
         if (!this.g.busy() && class_310.method_1551().method_1548() != this.l) {
            this.mAsVoid();
         } else {
            AccountPopupController.Type_m accountpopupcontroller$type_m = this.BAsQ2_Type_m();
            List list = this.IAsList();
            AccountPopupController.Type_w accountpopupcontroller$type_w = this.hAsQ2_Type_w(accountpopupcontroller$type_m, list.size());
            this.a = accountpopupcontroller$type_w.scroll();
            if (arg2 != this.b || arg3 != this.c) {
               this.T = false;
               this.b = arg2;
               this.c = arg3;
            }

            boolean flag = JAsBoolean(accountpopupcontroller$type_m);
            int i = !flag ? -1 : (this.T ? this.B : this.EAsInt(accountpopupcontroller$type_w, list.size(), arg2, arg3));
            if (flag && this.q != null) {
               for (int j = 0; j < list.size(); j++) {
                  if (((AccountPopupController.Type_y)list.get(j)).id().equals(this.q)) {
                     i = j;
                  }
               }
            }

            List<AccountPopupController.Type_e> list2 = this.BlockPosListUtils(accountpopupcontroller$type_w, accountpopupcontroller$type_m, list, i);
            List list1 = TAsBoolean(accountpopupcontroller$type_m) ? this.lAsList(accountpopupcontroller$type_m, list2) : List.of();
            boolean flag1 = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7().Z;
            double d0 = flag1 ? this.S.bAsDouble(1.0, 140) : 1.0;
            MenuLayout.Type_c menulayout$type_c = accountpopupcontroller$type_w.panel();
            String s = this.eAsString(accountpopupcontroller$type_m);
            arg1.method_71048();
            GuiDrawing.EmptyActionMarker(
               arg1, menulayout$type_c.x(), menulayout$type_c.y(), menulayout$type_c.width(), menulayout$type_c.height(), 5, Obf_fb0f88b2.pAsInt(-99347436, d0)
            );
            GuiDrawing.wAsVoid(
               arg1, menulayout$type_c.x(), menulayout$type_c.y(), menulayout$type_c.width(), menulayout$type_c.height(), 5, Obf_fb0f88b2.pAsInt(-13290187, d0)
            );
            arg1.method_44379(
               menulayout$type_c.x(),
               menulayout$type_c.y(),
               menulayout$type_c.x() + menulayout$type_c.width(),
               menulayout$type_c.y() + menulayout$type_c.height()
            );

            try {
               if (flag) {
                  for (int l1 = this.a; l1 < Math.min(list.size(), this.a + accountpopupcontroller$type_w.capacity()); l1++) {
                     AccountPopupController.Type_y accountpopupcontroller$type_y = (AccountPopupController.Type_y)list.get(l1);
                     MenuLayout.Type_c menulayout$type_c1 = accountpopupcontroller$type_w.row(l1);
                     int l = l1 == i ? 1 : 0;
                     int i1 = l1;
                     int j1 = l != 0 && list2.stream().anyMatch(var1x -> var1x.line() == i1) ? 1 : 0;
                     if (l != 0) {
                        GuiDrawing.EmptyActionMarker(
                           arg1,
                           menulayout$type_c1.x(),
                           menulayout$type_c1.y(),
                           menulayout$type_c1.width(),
                           menulayout$type_c1.height(),
                           3,
                           Obf_fb0f88b2.pAsInt(-14342875, d0)
                        );
                     }

                     String s1 = accountpopupcontroller$type_y.current()
                        ? (accountpopupcontroller$type_m == AccountPopupController.Type_m.PROXIES ? "Active" : "Current")
                        : accountpopupcontroller$type_y.note();
                     int k1 = !s1.isEmpty() && j1 == 0 ? TextDrawing.nAsInt(s1) + 18 : 14;
                     if (j1 != 0) {
                        for (AccountPopupController.Type_e accountpopupcontroller$type_e : list2) {
                           if (accountpopupcontroller$type_e.line() == l1) {
                              k1 = Math.max(k1, menulayout$type_c1.x() + menulayout$type_c1.width() - accountpopupcontroller$type_e.box().x() + 8);
                           }
                        }
                     }

                     TextDrawing.oAsVoid(
                        arg1,
                        TextDrawing.LAsString(accountpopupcontroller$type_y.name(), menulayout$type_c1.width() - k1),
                        menulayout$type_c1.x() + 8,
                        menulayout$type_c1.y() + 11,
                        Obf_fb0f88b2.pAsInt(accountpopupcontroller$type_y.current() ? AutoCloseableResource.u : AutoCloseableResource.e, d0),
                        accountpopupcontroller$type_y.current() ? TextDrawing.Type_x.MEDIUM : TextDrawing.Type_x.REGULAR
                     );
                     if (!s1.isEmpty() && j1 == 0) {
                        TextDrawing.EmptyActionMarker(
                           arg1,
                           s1,
                           menulayout$type_c1.x() + menulayout$type_c1.width() - 8 - TextDrawing.nAsInt(s1),
                           menulayout$type_c1.y() + 11,
                           Obf_fb0f88b2.pAsInt("Expired".equals(s1) ? -24915 : AutoCloseableResource.W, d0)
                        );
                     }
                  }

                  if (list.size() > accountpopupcontroller$type_w.capacity()) {
                     int i2 = accountpopupcontroller$type_w.capacity() * 32;
                     int k2 = Math.max(8, i2 * accountpopupcontroller$type_w.capacity() / list.size());
                     int l2 = (i2 - k2) * this.a / (list.size() - accountpopupcontroller$type_w.capacity());
                     GuiTextureDrawing.EmptyActionMarker(
                        arg1, menulayout$type_c.x() + menulayout$type_c.width() - 3, menulayout$type_c.y() + 6 + l2, 1, k2, Obf_fb0f88b2.pAsInt(AutoCloseableResource.e, d0)
                     );
                  }

                  if (accountpopupcontroller$type_w.statusHeight() > 0) {
                     ZAsVoid(
                        arg1,
                        s,
                        menulayout$type_c.x() + 10,
                        accountpopupcontroller$type_w.footer().y() - accountpopupcontroller$type_w.statusHeight() + 1,
                        menulayout$type_c.width() - 20,
                        2,
                        this.pAsBoolean(accountpopupcontroller$type_m) ? -24915 : AutoCloseableResource.W,
                        d0
                     );
                  }

                  GuiTextureDrawing.EmptyActionMarker(
                     arg1,
                     menulayout$type_c.x() + 6,
                     accountpopupcontroller$type_w.footer().y() - 3,
                     menulayout$type_c.width() - 12,
                     1,
                     Obf_fb0f88b2.pAsInt(-13619152, d0)
                  );
               } else if (!TAsBoolean(accountpopupcontroller$type_m)) {
                  if (accountpopupcontroller$type_m == AccountPopupController.Type_m.CODE) {
                     ZAsVoid(arg1, "Microsoft sign-in", menulayout$type_c.x() + 10, menulayout$type_c.y() + 12, menulayout$type_c.width() - 20, 1, AutoCloseableResource.u, d0);
                     ZAsVoid(arg1, "microsoft.com/link", menulayout$type_c.x() + 10, menulayout$type_c.y() + 30, menulayout$type_c.width() - 20, 1, AutoCloseableResource.e, d0);
                     TextDrawing.uAsVoid(
                        arg1, this.g.code(), menulayout$type_c.x() + menulayout$type_c.width() / 2, menulayout$type_c.y() + 49, Obf_fb0f88b2.pAsInt(AutoCloseableResource.u, d0)
                     );
                     ZAsVoid(
                        arg1,
                        "Approve only the code shown here.",
                        menulayout$type_c.x() + 10,
                        menulayout$type_c.y() + 69,
                        menulayout$type_c.width() - 20,
                        2,
                        AutoCloseableResource.e,
                        d0
                     );
                  } else if (accountpopupcontroller$type_m == AccountPopupController.Type_m.RESET) {
                     ZAsVoid(
                        arg1, "Start a new saved list?", menulayout$type_c.x() + 10, menulayout$type_c.y() + 12, menulayout$type_c.width() - 20, 1, AutoCloseableResource.u, d0
                     );
                     ZAsVoid(
                        arg1,
                        "The old encrypted file will be kept for recovery. Add your accounts again.",
                        menulayout$type_c.x() + 10,
                        menulayout$type_c.y() + 34,
                        menulayout$type_c.width() - 20,
                        3,
                        AutoCloseableResource.e,
                        d0
                     );
                  } else {
                     ZAsVoid(
                        arg1,
                        this.g.status().isBlank() ? "Loading saved accounts..." : this.g.status(),
                        menulayout$type_c.x() + 10,
                        menulayout$type_c.y() + 12,
                        menulayout$type_c.width() - 20,
                        Math.max(
                           1,
                           (
                                 accountpopupcontroller$type_w.footer().y()
                                    - menulayout$type_c.y()
                                    - (accountpopupcontroller$type_m == AccountPopupController.Type_m.UNAVAILABLE ? 46 : 18)
                              )
                              / 10
                        ),
                        this.g.error() ? -24915 : AutoCloseableResource.e,
                        d0
                     );
                  }
               } else {
                  this.lAsVoid(accountpopupcontroller$type_w, accountpopupcontroller$type_m);
                  int k = accountpopupcontroller$type_m == AccountPopupController.Type_m.TOKEN ? 1 : 0;
                  ZAsVoid(
                     arg1,
                     k != 0 ? "Sign in with a token" : "Add a proxy for server traffic",
                     menulayout$type_c.x() + 10,
                     menulayout$type_c.y() + 10,
                     menulayout$type_c.width() - 20,
                     1,
                     AutoCloseableResource.u,
                     d0
                  );
                  if (k != 0) {
                     ZAsVoid(
                        arg1,
                        "Paste a Minecraft access token. It is checked with Minecraft and saved encrypted until it expires.",
                        menulayout$type_c.x() + 10,
                        menulayout$type_c.y() + 24,
                        menulayout$type_c.width() - 20,
                        2,
                        AutoCloseableResource.e,
                        d0
                     );
                  }

                  this.zAsVoid(list1);

                  for (TextInputWidget textinputwidget : this.JAsList(accountpopupcontroller$type_m)) {
                     textinputwidget.render(arg1, arg2, arg3);
                  }

                  if (!s.isBlank()) {
                     ZAsVoid(
                        arg1,
                        s,
                        menulayout$type_c.x() + 10,
                        accountpopupcontroller$type_w.footer().y() - 4 - 20,
                        menulayout$type_c.width() - 20,
                        2,
                        this.pAsBoolean(accountpopupcontroller$type_m) ? -24915 : AutoCloseableResource.W,
                        d0
                     );
                  }

                  GuiTextureDrawing.EmptyActionMarker(
                     arg1,
                     menulayout$type_c.x() + 6,
                     accountpopupcontroller$type_w.footer().y() - 3,
                     menulayout$type_c.width() - 12,
                     1,
                     Obf_fb0f88b2.pAsInt(-13619152, d0)
                  );
               }

               for (int j2 = 0; j2 < list2.size(); j2++) {
                  AccountPopupController.Type_e accountpopupcontroller$type_e1 = list2.get(j2);
                  MenuLayout.Type_c menulayout$type_c2 = accountpopupcontroller$type_e1.box();
                  int i3 = this.T && this.FAsBoolean(accountpopupcontroller$type_m, list2, list1, j2) ? 1 : 0;
                  int j3 = !this.T && WAsBoolean(menulayout$type_c2, arg2, arg3) ? 1 : 0;
                  if (accountpopupcontroller$type_e1.selected() || i3 != 0 || j3 != 0) {
                     GuiDrawing.EmptyActionMarker(
                        arg1,
                        menulayout$type_c2.x(),
                        menulayout$type_c2.y(),
                        menulayout$type_c2.width(),
                        menulayout$type_c2.height(),
                        3,
                        Obf_fb0f88b2.pAsInt(accountpopupcontroller$type_e1.selected() ? -13882324 : -13421773, d0)
                     );
                  }

                  if (i3 != 0) {
                     GuiDrawing.wAsVoid(
                        arg1, menulayout$type_c2.x(), menulayout$type_c2.y(), menulayout$type_c2.width(), menulayout$type_c2.height(), 3, Obf_fb0f88b2.pAsInt(AutoCloseableResource.e, d0)
                     );
                  }

                  int k3 = TextDrawing.nAsInt(accountpopupcontroller$type_e1.label());
                  float f = lAsFloat(k3, menulayout$type_c2.width() - 12);
                  arg1.method_51448().pushMatrix();

                  try {
                     arg1.method_51448()
                        .translate(
                           menulayout$type_c2.x() + (menulayout$type_c2.width() - k3 * f) / 2.0F,
                           menulayout$type_c2.y() + (menulayout$type_c2.height() - 9.0F * f) / 2.0F
                        );
                     arg1.method_51448().scale(f, f);
                     TextDrawing.EmptyActionMarker(
                        arg1,
                        accountpopupcontroller$type_e1.label(),
                        0,
                        0,
                        Obf_fb0f88b2.pAsInt(
                           accountpopupcontroller$type_e1.destructive()
                              ? -24915
                              : (!accountpopupcontroller$type_e1.selected() && j3 == 0 && i3 == 0 ? AutoCloseableResource.e : AutoCloseableResource.u),
                           d0
                        )
                     );
                  } finally {
                     arg1.method_51448().popMatrix();
                  }
               }
            } finally {
               arg1.method_44380();
            }
         }
      }
   }

   private boolean FAsBoolean(AccountPopupController.Type_m arg1, List<AccountPopupController.Type_e> arg2, List<Object> arg3, int arg4) {
      if (!TAsBoolean(arg1)) {
         if (!JAsBoolean(arg1)) {
            return this.U == arg4;
         } else {
            int i = arg2.get(arg4).line();
            int j = 0;
            if (i != this.B) {
               return false;
            } else {
               for (int k = 0; k < arg4; k++) {
                  if (arg2.get(k).line() == i) {
                     j++;
                  }
               }

               return j == this.U;
            }
         }
      } else {
         return this.A >= 0 && this.A < arg3.size() && arg3.get(this.A) == arg2.get(arg4);
      }
   }

   public static float lAsFloat(int arg0, int arg1) {
      return Math.min(1.0F, (float)Math.max(1, arg1) / Math.max(1, arg0));
   }

   private static void ZAsVoid(class_332 arg0, String arg1, int arg2, int arg3, int arg4, int arg5, int arg6, double arg7) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      List list = class_310.field_1772.method_1728(TextDrawing.ZAsText(arg1, TextDrawing.Type_x.REGULAR), arg4);

      for (int i = 0; i < Math.min(arg5, list.size()); i++) {
         arg0.method_51430(class_310.field_1772, (class_5481)list.get(i), arg2, arg3 + i * 10, Obf_fb0f88b2.pAsInt(arg6, arg7), false);
      }
   }

   public boolean zAsBoolean(class_11909 arg1) {
      if (!this.u) {
         return false;
      } else {
         AccountPopupController.Type_m accountpopupcontroller$type_m = this.BAsQ2_Type_m();
         List list = this.IAsList();
         AccountPopupController.Type_w accountpopupcontroller$type_w = this.hAsQ2_Type_w(accountpopupcontroller$type_m, list.size());
         if (!WAsBoolean(accountpopupcontroller$type_w.panel(), arg1.comp_4798(), arg1.comp_4799())) {
            this.mAsVoid();
            return true;
         } else if (arg1.method_74245() != 0) {
            return true;
         } else {
            this.T = false;
            boolean flag = JAsBoolean(accountpopupcontroller$type_m);
            int i = flag ? this.EAsInt(accountpopupcontroller$type_w, list.size(), (int)arg1.comp_4798(), (int)arg1.comp_4799()) : -1;
            if (flag && this.q != null) {
               for (int j = 0; j < list.size(); j++) {
                  if (((AccountPopupController.Type_y)list.get(j)).id().equals(this.q)) {
                     i = j;
                  }
               }
            }

            List list1 = this.BlockPosListUtils(accountpopupcontroller$type_w, accountpopupcontroller$type_m, list, i);

            for (Object _o : list1) {
               AccountPopupController.Type_e accountpopupcontroller$type_e = (AccountPopupController.Type_e)_o;
               if (WAsBoolean(accountpopupcontroller$type_e.box(), arg1.comp_4798(), arg1.comp_4799())) {
                  accountpopupcontroller$type_e.action().run();
                  return true;
               }
            }

            if (TAsBoolean(accountpopupcontroller$type_m)) {
               this.lAsVoid(accountpopupcontroller$type_w, accountpopupcontroller$type_m);
               List list2 = this.lAsList(accountpopupcontroller$type_m, list1);

               for (TextInputWidget textinputwidget : this.JAsList(accountpopupcontroller$type_m)) {
                  if (textinputwidget.contains(arg1.comp_4798(), arg1.comp_4799())) {
                     this.A = list2.indexOf(textinputwidget);
                  }
               }

               this.zAsVoid(list2);
            }

            if (i >= 0) {
               this.B = i;
               this.U = 0;
            }

            return true;
         }
      }
   }

   public boolean KAsBoolean(class_11905 arg1) {
      if (!this.u) {
         return false;
      } else {
         for (TextInputWidget textinputwidget : this.JAsList(this.BAsQ2_Type_m())) {
            if (textinputwidget.y) {
               textinputwidget.character(arg1.comp_4793());
            }
         }

         return true;
      }
   }

   public boolean dAsBoolean(double arg1, double arg3, double arg5) {
      if (!this.u) {
         return false;
      } else {
         AccountPopupController.Type_m accountpopupcontroller$type_m = this.BAsQ2_Type_m();
         List list = this.IAsList();
         AccountPopupController.Type_w accountpopupcontroller$type_w = this.hAsQ2_Type_w(accountpopupcontroller$type_m, list.size());
         if (JAsBoolean(accountpopupcontroller$type_m) && WAsBoolean(accountpopupcontroller$type_w.panel(), arg1, arg3) && arg5 != 0.0) {
            this.a = Math.clamp(
               (long)(accountpopupcontroller$type_w.scroll() + (arg5 > 0.0 ? -1 : 1)), 0, Math.max(0, list.size() - accountpopupcontroller$type_w.capacity())
            );
            this.q = null;
         }

         return true;
      }
   }

   public boolean BAsBoolean(class_11908 arg1) {
      if (!this.u) {
         return false;
      } else {
         int i = arg1.comp_4795();
         AccountPopupController.Type_m accountpopupcontroller$type_m = this.BAsQ2_Type_m();
         if (i == 256) {
            if (this.v) {
               this.v = false;
            } else if (this.q != null) {
               this.q = null;
            } else if (accountpopupcontroller$type_m == AccountPopupController.Type_m.TOKEN
               || accountpopupcontroller$type_m == AccountPopupController.Type_m.PROXIES) {
               this.bAsVoid(AccountPopupController.Type_s.ACCOUNTS);
            } else if (accountpopupcontroller$type_m == AccountPopupController.Type_m.PROXY_FORM) {
               this.bAsVoid(AccountPopupController.Type_s.PROXIES);
            } else {
               this.mAsVoid();
            }

            return true;
         } else {
            this.T = true;
            List list = this.IAsList();
            AccountPopupController.Type_w accountpopupcontroller$type_w = this.hAsQ2_Type_w(accountpopupcontroller$type_m, list.size());
            int j = (arg1.comp_4797() & 1) != 0 ? 1 : 0;
            int k = i != 257 && i != 335 && i != 32 ? 0 : 1;
            if (JAsBoolean(accountpopupcontroller$type_m)) {
               this.B = Math.clamp((long)this.B, 0, list.size());
               int l = list.size() + 1;
               int i1 = NAsInt(this.BlockPosListUtils(accountpopupcontroller$type_w, accountpopupcontroller$type_m, list, this.B), this.B);
               if (i == 264 || i == 265) {
                  this.B = Math.floorMod(this.B + (i == 265 ? -1 : 1), l);
                  this.U = 0;
                  this.q = null;
               } else if (i == 258 && j == 0) {
                  if (this.U < i1 - 1) {
                     this.U++;
                  } else {
                     this.B = Math.floorMod(this.B + 1, l);
                     this.U = 0;
                     this.q = null;
                  }
               } else if (i == 258) {
                  if (this.U > 0) {
                     this.U--;
                  } else {
                     this.B = Math.floorMod(this.B - 1, l);
                     this.q = null;
                     this.U = Math.max(0, NAsInt(this.BlockPosListUtils(accountpopupcontroller$type_w, accountpopupcontroller$type_m, list, this.B), this.B) - 1);
                  }
               } else if (i == 268) {
                  this.B = 0;
                  this.U = 0;
               } else if (i == 269) {
                  this.B = list.size();
                  this.U = 0;
               } else if (i == 263 || i == 262) {
                  this.U = Math.clamp((long)(this.U + (i == 262 ? 1 : -1)), 0, Math.max(0, i1 - 1));
               }

               if (this.B < list.size()) {
                  this.a = Math.clamp(
                     this.B < this.a
                        ? this.B
                        : (this.B >= this.a + accountpopupcontroller$type_w.capacity() ? this.B - accountpopupcontroller$type_w.capacity() + 1 : this.a),
                     0,
                     Math.max(0, list.size() - accountpopupcontroller$type_w.capacity())
                  );
               }

               if (k != 0) {
                  accountpopupcontroller$type_w = this.hAsQ2_Type_w(accountpopupcontroller$type_m, list.size());
                  int j1 = 0;

                  for (Object _o : this.BlockPosListUtils(
                     accountpopupcontroller$type_w, accountpopupcontroller$type_m, list, this.B
                  )) {
                     AccountPopupController.Type_e accountpopupcontroller$type_e1 = (AccountPopupController.Type_e)_o;
                     if (accountpopupcontroller$type_e1.line() == this.B && j1++ == this.U) {
                        accountpopupcontroller$type_e1.action().run();
                        break;
                     }
                  }
               }

               return true;
            } else {
               List list1 = this.BlockPosListUtils(accountpopupcontroller$type_w, accountpopupcontroller$type_m, list, -1);
               if (TAsBoolean(accountpopupcontroller$type_m)) {
                  List list2 = this.lAsList(accountpopupcontroller$type_m, list1);
                  this.A = Math.clamp((long)this.A, 0, list2.size() - 1);
                  Object object = list2.get(this.A);
                  if (i == 258) {
                     this.A = Math.floorMod(this.A + (j != 0 ? -1 : 1), list2.size());
                     this.zAsVoid(list2);
                     return true;
                  } else if (object instanceof TextInputWidget textinputwidget) {
                     textinputwidget.y = true;
                     textinputwidget.key(i);
                     return true;
                  } else {
                     if (i != 264 && i != 262 && i != 265 && i != 263) {
                        if (k != 0 && object instanceof AccountPopupController.Type_e accountpopupcontroller$type_e) {
                           accountpopupcontroller$type_e.action().run();
                        }
                     } else {
                        this.A = Math.floorMod(this.A + (i != 265 && i != 263 ? 1 : -1), list2.size());
                        this.zAsVoid(list2);
                     }

                     return true;
                  }
               } else {
                  if (i == 258 || i == 264 || i == 265) {
                     this.U = Math.floorMod(this.U + (i != 265 && j == 0 ? 1 : -1), Math.max(1, list1.size()));
                  }

                  if (k != 0 && this.U >= 0 && this.U < list1.size()) {
                     ((AccountPopupController.Type_e)list1.get(this.U)).action().run();
                  }

                  return true;
               }
            }
         }
      }
   }

   private static int NAsInt(List<AccountPopupController.Type_e> arg0, int arg1) {
      int i = 0;

      for (AccountPopupController.Type_e accountpopupcontroller$type_e : arg0) {
         if (accountpopupcontroller$type_e.line() == arg1) {
            i++;
         }
      }

      return i;
   }

   private record Type_e(MenuLayout.Type_c box, String label, Runnable action, boolean destructive, boolean selected, int line) {
   }

   public static enum Type_m {
      LIST,
      BUSY,
      CODE,
      UNAVAILABLE,
      RESET,
      TOKEN,
      PROXIES,
      PROXY_FORM;
   }

   private static enum Type_s {
      ACCOUNTS,
      TOKEN,
      PROXIES,
      PROXY_FORM;
   }

   public record Type_w(MenuLayout.Type_c panel, MenuLayout.Type_c footer, int capacity, int scroll, int statusHeight) {
      public MenuLayout.Type_c row(int arg1) {
         return new MenuLayout.Type_c(this.panel.x() + 6, this.panel.y() + 6 + (arg1 - this.scroll) * 32, this.panel.width() - 12, 32);
      }
   }

   public record Type_y(UUID id, String name, boolean current, boolean saved, boolean launcher, String note) {
   }
}
