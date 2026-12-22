package lol.lunexsolutions.module;

import com.google.gson.JsonObject;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.TextStyleHelper;
import lol.lunexsolutions.L8;
import java.math.BigDecimal;
import java.util.List;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents.AllowChat;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents.AllowCommand;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_2596;
import net.minecraft.class_266;
import net.minecraft.class_268;
import net.minecraft.class_269;
import net.minecraft.class_310;
import net.minecraft.class_3417;
import net.minecraft.class_5250;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_9011;
import net.minecraft.class_9025;

public final class FakePay extends Module {
   private static volatile FakePay j;
   private volatile boolean g;
   private final TextStyleHelper c = new TextStyleHelper();
   private Object z;
   private boolean L;
   private boolean A;
   private boolean U;
   private boolean t;
   private long T;
   private boolean k;
   private final BooleanSetting J = this.addSetting(
      new BooleanSetting("Spoof Money", "Replace sidebar, tab and /bal displays with your local fake balance", false)
   );
   private final NumberSetting w = this.addSetting(
      new NumberSetting("Fake Balance", "Starting fake money; click the value to enter an amount", 1000000.0, 0.0, 1.0E9, 0.01) {
         @Override
         public String getValueAsString() {
            return BigDecimal.valueOf(this.getValue()).stripTrailingZeros().toPlainString();
         }
      }
   );
   private final NumberSetting R = this.addSetting(new NumberSetting("Balance Billions", "Whole billions in the submitted balance", 0.0, 0.0, 10000.0, 1.0));
   private final BooleanSetting o = this.addSetting(
      new BooleanSetting("Deduct Payments", "Subtract successful fake payments and reject amounts above the fake balance", true)
   );
   private final BooleanSetting S = this.addSetting(new BooleanSetting("Action Bar", "Also show the local payment above the hotbar", true));
   private final BooleanSetting a = this.addSetting(new BooleanSetting("Sound", "Play a local payment confirmation ding", true));
   private final BooleanSetting e = this.addSetting(
      new BooleanSetting("Hide Errors", "Hide local feedback for invalid /pay attempts and insufficient fake funds", false)
   );

   public FakePay() {
      super("FakePay", "Show fake local /pay messages", Category.PLAYER, -1);
      j = this;
      this.w.visibleWhen(this.J::getValue).onChanged(arg1 -> this.DAsVoid());
      this.R.visibleWhen(() -> false).onChanged(arg1 -> this.DAsVoid());
      this.o.visibleWhen(this.J::getValue);
      this.J.onChanged(arg1 -> this.DAsVoid());
      ClientSendMessageEvents.ALLOW_COMMAND.register((AllowCommand)arg1 -> !this.PAsBoolean(arg1));
      ClientSendMessageEvents.ALLOW_CHAT.register((AllowChat)arg1 -> !arg1.strip().startsWith("/") || !this.PAsBoolean(arg1));
      ClientReceiveMessageEvents.MODIFY_GAME.register(FakePay::hAsText);
   }

   private boolean PAsBoolean(String arg1) {
      return lol.lunexsolutions.PetOrbitPath.ZAsBoolean(this.g, arg1, this::mAsVoid, FakePay::VAsVoid);
   }

   @Override
   public void enable() {
      this.g = true;
      super.enable();
      this.g = this.isEnabled();
   }

   @Override
   public void disable() {
      this.g = false;
      this.DAsVoid();
      super.disable();
   }

   private static void VAsVoid(RuntimeException arg0) {
      ClientLog.lAsVoid("FakePay", "Local simulation failed; payment remains blocked", arg0);
   }

   private void mAsVoid(lol.lunexsolutions.PetOrbitPath.Type_t arg1) {
      class_310 class_310 = getMc();
      if (class_310 != null && class_310.field_1687 != null && class_310.field_1724 != null) {
         if (!arg1.valid()) {
            class_2561 class_2561 = this.CAsText(arg1.error());
            if (class_2561 != null) {
               class_310.method_44714().method_44736(class_2561, false);
            }

            ClientLog.XVoidOps("FakePay", "Invalid payment attempt consumed locally");
         } else {
            if (this.J.getValue() && this.o.getValue()) {
               this.jAsVoid(class_310.field_1687);
               if (!this.c.MAsBoolean(arg1.amount())) {
                  class_2561 class_2561 = this.CAsText("Not enough fake money. Balance: $ " + lol.lunexsolutions.PetOrbitPath.gAsString(this.c.gAsBigDecimal()));
                  if (class_2561 != null) {
                     class_310.method_44714().method_44736(class_2561, false);
                  }

                  ClientLog.XVoidOps("FakePay", "Payment rejected locally: insufficient fake balance");
                  return;
               }

               ClientLog.XVoidOps("FakePay", "Local fake balance after payment: {}", this.c.gAsBigDecimal());
            }

            class_2561 class_2561 = JAsText(arg1);
            class_310.method_44714().method_44736(class_2561, false);
            if (this.S.getValue()) {
               class_310.field_1724.method_7353(class_2561, true);
            }

            if (this.a.getValue()) {
               class_310.field_1724.method_5783(class_3417.field_15224, 1.0F, 1.0F);
            }

            ClientLog.XVoidOps("FakePay", "Simulated payment shown locally; nothing sent");
         }
      }
   }

   public static class_2561 JAsText(lol.lunexsolutions.PetOrbitPath.Type_t arg0) {
      if (!arg0.valid()) {
         throw new IllegalArgumentException("Invalid simulated payment");
      } else {
         return class_2561.method_43470("You paid " + arg0.player() + " ")
            .method_27694(var0x -> var0x.method_36139(16777215))
            .method_10852(class_2561.method_43470("$").method_27694(var0x -> var0x.method_36139(64512)))
            .method_10852(class_2561.method_43470(" " + lol.lunexsolutions.PetOrbitPath.gAsString(arg0.amount())).method_27694(var0x -> var0x.method_36139(16777215)));
      }
   }

   private void DAsVoid() {
      this.z = null;
      this.L = false;
      this.A = false;
      this.U = false;
      this.t = false;
      this.T = 0L;
      this.k = false;
      this.c.TextStyleHelper(this.tAsBigDecimal());
   }

   private void jAsVoid(Object arg1) {
      if (this.z != arg1) {
         this.c.TextStyleHelper(this.tAsBigDecimal());
         this.z = arg1;
         this.L = false;
         this.A = false;
         this.U = false;
         this.t = false;
         this.T = 0L;
         this.k = false;
      }
   }

   public NumberSetting wAsNumberSetting() {
      return this.w;
   }

   private BigDecimal tAsBigDecimal() {
      return BigDecimal.valueOf(this.R.getValue()).scaleByPowerOfTen(9).add(BigDecimal.valueOf(this.w.getValue())).min(TextStyleHelper.j);
   }

   public String TAsString() {
      return this.tAsBigDecimal().stripTrailingZeros().toPlainString();
   }

   public static void hAsVoid(JsonObject arg0) {
      if (arg0.has("Fake Balance") && !arg0.has("Balance Billions")) {
         arg0.addProperty("Balance Billions", 0);
      }
   }

   public String qAsString(String arg1) {
      try {
         BigDecimal bigdecimal = TextStyleHelper.jAsBigDecimal(arg1);
         BigDecimal bigdecimal1 = BigDecimal.valueOf(1000000000L);
         this.w.setClampedValue(bigdecimal.remainder(bigdecimal1).doubleValue());
         this.R.setClampedValue(bigdecimal.divideToIntegralValue(bigdecimal1).doubleValue());
         return "";
      } catch (IllegalArgumentException illegalargumentexception) {
         return illegalargumentexception.getMessage();
      }
   }

   public String mAsString() {
      class_310 class_310 = getMc();
      if (this.g && this.J.getValue() && class_310 != null && class_310.field_1687 != null) {
         this.jAsVoid(class_310.field_1687);
      }

      return "Balance: $ " + lol.lunexsolutions.PetOrbitPath.gAsString(this.z == null ? this.tAsBigDecimal() : this.c.gAsBigDecimal());
   }

   public class_2561 CAsText(String arg1) {
      return this.e.getValue() ? null : class_2561.method_43470("[lunex/FakePay] " + arg1).method_27694(arg0 -> arg0.method_36139(15834027));
   }

   public static class_5250 NAsMutableText(class_5250 arg0, class_2561 arg1) {
      return j != null && PetMaterialCache.isEnabled() && true ? VAsMutableText(arg0, arg1, "", "") : arg0;
   }

   public static class_5250 VAsMutableText(class_5250 arg0, class_2561 arg1, String arg2, String arg3) {
      if (j != null && PetMaterialCache.isEnabled() && true) {
         FakePay fakepay = j;
         class_310 class_310 = getMc();
         if (fakepay != null && fakepay.g && fakepay.J.getValue() && class_310 != null && class_310.field_1687 != null) {
            fakepay.jAsVoid(class_310.field_1687);
            class_5250 class_5250 = arg1 == null
               ? TextStyleHelper.vAsMutableText(arg0, fakepay.c.gAsBigDecimal(), arg2, arg3)
               : (TextStyleHelper.sAsBoolean(arg1, arg2, arg3) ? TextStyleHelper.KAsMutableText(arg0, fakepay.c.gAsBigDecimal()) : arg0);
            if (class_5250 != arg0 && !fakepay.L) {
               fakepay.L = true;
               ClientLog.GenericVoidOps("FakePay", "Money sidebar row matched; local display override active");
            }

            return class_5250;
         } else {
            return arg0;
         }
      } else {
         return arg0;
      }
   }

   public static class_2561 wAsText(class_2561 arg0) {
      if (j != null && PetMaterialCache.isEnabled() && true) {
         FakePay fakepay = j;
         class_310 class_310 = getMc();
         if (arg0 != null && fakepay != null && fakepay.g && fakepay.J.getValue() && class_310 != null && class_310.field_1687 != null) {
            fakepay.jAsVoid(class_310.field_1687);
            class_2561 class_2561 = TextStyleHelper.QAsText(arg0, fakepay.c.gAsBigDecimal());
            if (class_2561 != arg0 && !fakepay.A) {
               fakepay.A = true;
               ClientLog.GenericVoidOps("FakePay", "Tab footer money matched; shared local balance override active");
            }

            return class_2561;
         } else {
            return arg0;
         }
      } else {
         return arg0;
      }
   }

   public static class_2561 hAsText(class_2561 arg0, boolean arg1) {
      if (j != null && PetMaterialCache.isEnabled() && true) {
         FakePay fakepay = j;
         class_310 class_310 = getMc();
         if (arg0 != null && fakepay != null && fakepay.g && fakepay.J.getValue() && class_310 != null && class_310.field_1687 != null) {
            fakepay.jAsVoid(class_310.field_1687);
            class_2561 class_2561 = TextStyleHelper.JAsText(arg0, fakepay.c.gAsBigDecimal());
            if (class_2561 != arg0 && (arg1 ? !fakepay.t : !fakepay.U)) {
               if (arg1) {
                  fakepay.t = true;
               } else {
                  fakepay.U = true;
               }

               ClientLog.GenericVoidOps("FakePay", "Balance response matched in {}; shared local balance override active", arg1 ? "action bar" : "chat");
            }

            return class_2561;
         } else {
            return arg0;
         }
      } else {
         return arg0;
      }
   }

   public static void aAsVoid(class_266 arg0) {
      FakePay fakepay = j;
      class_310 class_310 = getMc();
      if (fakepay != null && fakepay.g && fakepay.J.getValue() && class_310 != null && class_310.field_1687 != null) {
         fakepay.jAsVoid(class_310.field_1687);
         if (!fakepay.L && !fakepay.k) {
            long i = System.nanoTime();
            if (fakepay.T == 0L) {
               fakepay.T = i;
            } else if (i - fakepay.T >= 3000000000L) {
               class_269 class_269 = arg0.method_1117();
               List list = class_269.method_1184(arg0).stream().filter(var0x -> !var0x.method_55385()).limit(15L).toList();
               if (!list.isEmpty()) {
                  fakepay.k = true;
                  ClientLog.oAsVoid("FakePay", "No money row matched after 3 seconds; received sidebar snapshot follows");

                  for (Object _o : list) {
                     class_9011 class_9011 = (class_9011)_o;
                     class_268 class_268 = class_269.method_1164(class_9011.comp_2127());
                     class_5250 class_5250 = class_268.method_1142(class_268, class_9011.method_55387());
                     class_5250 class_5250x = class_9011.method_55386(arg0.method_55380(class_9025.field_47567));
                     ClientLog.GenericVoidOps(
                        "FakePay",
                        "Sidebar owner={} team={} label={} value={}",
                        eAsString(class_9011.comp_2127()),
                        eAsString(class_268 == null ? "" : class_268.method_1197()),
                        eAsString(class_5250.getString()),
                        eAsString(class_5250x.getString())
                     );
                  }
               }
            }
         }
      }
   }

   private static String eAsString(String arg0) {
      StringBuilder stringbuilder = new StringBuilder();
      arg0.codePoints().limit(160L).forEach(var1xx -> {
         if (var1xx >= 32 && var1xx <= 126) {
            stringbuilder.appendCodePoint(var1xx);
         } else {
            stringbuilder.append(String.format("\\u{%04x}", var1xx));
         }
      });
      return stringbuilder.toString();
   }

   public static boolean tAsBoolean(class_2596<?> arg0) {
      FakePay fakepay = j;
      if (fakepay != null && fakepay.g) {
         String s = L8.iAsString(arg0);
         return s == null ? false : lol.lunexsolutions.PetOrbitPath.ZAsBoolean(true, s, var1xx -> {
            class_310 class_310 = getMc();
            if (class_310 != null) {
               class_638 class_638 = class_310.field_1687;
               class_746 class_746 = class_310.field_1724;
               class_310.execute(() -> {
                  if (class_638 != null && class_310.field_1687 == class_638 && class_310.field_1724 == class_746 && fakepay.g) {
                     try {
                        fakepay.mAsVoid(var1xx);
                     } catch (RuntimeException runtimeexception) {
                        VAsVoid(runtimeexception);
                     }
                  }
               });
               ClientLog.XVoidOps("FakePay", "Final outgoing payment packet blocked");
            }
         }, FakePay::VAsVoid);
      } else {
         return false;
      }
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.DAsVoid();
         ClientLog.GenericVoidOps("FakePay", "Local /pay simulation active; valid and invalid payment attempts are blocked");
      }
   }

   @Override
   public void onDisable() {
      this.DAsVoid();
      if (!this.isEnabled()) {
         this.g = false;
      }

      ClientLog.XVoidOps("FakePay", "Runtime released; command guard follows enabled preference");
   }
}
