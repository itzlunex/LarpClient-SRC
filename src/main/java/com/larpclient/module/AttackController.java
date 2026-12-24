package com.larpclient.module;

import com.larpclient.ClientLog;
import com.larpclient.BlockPlaceQueue;
import com.larpclient.InventorySlotHelper;
import com.larpclient.GuiClipHelper;
import com.larpclient.PacketQueueHelper;
import net.minecraft.class_1268;
import net.minecraft.class_1294;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_238;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_5134;
import net.minecraft.class_746;

public final class AttackController {
   private final Module W;
   private final GuiClipHelper i;
   private int H;
   private boolean x;
   private long Z;
   private long S;
   private long l;
   private long s;
   private boolean v = true;

   public AttackController(Module arg1) {
      this.W = arg1;
      this.i = new GuiClipHelper(arg1);
   }

   public void wAsVoid(class_310 arg1) {
      this.i.IAsVoid(arg1, true);
   }

   public void GAsVoid(class_310 arg1) {
      if (this.i.FAsBoolean()) {
         this.i.vAsVoid(arg1, true);
      }
   }

   public void VAsVoid(class_746 arg1) {
      this.S = 0L;
      Aura.Y = false;
   }

   public boolean KAsBoolean(class_746 arg1) {
      if (!Aura.Y) {
         return false;
      } else if (arg1 != null && !arg1.method_24828()) {
         if (System.currentTimeMillis() <= this.S) {
            return true;
         } else {
            this.VAsVoid(arg1);
            return false;
         }
      } else {
         this.VAsVoid(arg1);
         return false;
      }
   }

   public boolean sAsBoolean() {
      return this.KAsBoolean(class_310.method_1551().field_1724);
   }

   public boolean tAsBoolean(class_746 arg1, AttackController.Type_b arg2) {
      class_1309 class_1309 = arg2.target();
      if (arg1 != null && class_1309 != null && class_1309.method_5805()) {
         this.dAsVoid(arg1, arg2.crit(), arg2.sprint());
         if (arg2.pauseWhileEating() && CombatRaycast.WAsBoolean()) {
            this.VAsVoid(arg1);
            return false;
         } else {
            class_238 class_238 = arg2.box() != null
               ? arg2.box().method_1014(class_1309.method_5871())
               : class_1309.method_5829().method_1014(class_1309.method_5871());
            if (CombatRaycast.sAsDouble(arg1, class_238) > arg2.range()) {
               this.VAsVoid(arg1);
               return false;
            } else {
               boolean flag = this.DAsBoolean(arg1, arg2.crit(), arg2.predictCrits(), arg2.blatant());
               if (arg2.sprint() != AttackController.Type_h.NONE && flag && !this.KAsBoolean(arg1)) {
                  int i = !arg1.method_5624() && !FAsBoolean() ? 0 : 1;
                  this.OAsVoid(arg1);
                  if (i != 0 && arg2.sprint() == AttackController.Type_h.LEGIT) {
                     return false;
                  }
               }

               if (this.PAsBoolean(arg1, arg2.legacy(), arg2.tpsSync(), arg2.randomize(), arg2.blatant()) && arg2.entityHit()) {
                  int j = arg2.ignoreWalls() && !arg2.raycastWalls() ? 1 : 0;
                  if (!CombatRaycast.BAsBoolean(arg1, class_238, arg2.yaw(), arg2.pitch(), arg2.range(), j != 0)) {
                     if (!flag && !this.KAsBoolean(arg1)) {
                        this.VAsVoid(arg1);
                     }

                     return false;
                  } else if (arg2.autoJump() && arg2.crit() != AttackController.Type_s.NONE && OAsBoolean(arg1)) {
                     arg1.method_6043();
                     return false;
                  } else if (!SAsBoolean(arg1, arg2.crit())) {
                     if (!flag && !this.KAsBoolean(arg1)) {
                        this.VAsVoid(arg1);
                     }

                     return false;
                  } else if (!InventorySlotHelper.mAsBoolean(arg1.method_5624())) {
                     if (!this.x) {
                        ClientLog.XAsVoid("Aura", "Attack deferred: waiting for vanilla sprint report; localSprint=" + arg1.method_5624());
                     }

                     this.x = true;
                     return false;
                  } else {
                     this.x = false;
                     boolean flag1 = BlockPlaceQueue.WAsBoolean(this.W, class_1309, () -> {
                        if (arg2.beforeAttack() != null) {
                           arg2.beforeAttack().run();
                        }

                        this.CAsVoid(arg1, class_1309, arg2.shieldBreaker());
                     });
                     if (!flag1) {
                        return false;
                     } else {
                        this.l = 0L;
                        if (arg2.legacy()) {
                           this.FAsVoid(arg2.minCps(), arg2.maxCps(), arg2.tpsSync(), arg2.blatant());
                        }

                        Aura.Y = false;
                        this.S = 0L;
                        return true;
                     }
                  }
               } else {
                  if (!flag && !this.KAsBoolean(arg1)) {
                     this.VAsVoid(arg1);
                  }

                  return false;
               }
            }
         }
      } else {
         this.VAsVoid(arg1);
         return false;
      }
   }

   private void CAsVoid(class_746 arg1, class_1309 arg2, boolean arg3) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (arg3 && !this.i.FAsBoolean() && arg2 instanceof class_1657 class_1657 && PacketQueueHelper.PAsBoolean(class_1657, arg1) && !PacketQueueHelper.NAsBoolean(class_1657)) {
         int i = PacketQueueHelper.JAsInt(arg1);
         if (i >= 0 && this.i.uAsBoolean(arg1, i)) {
            PacketQueueHelper.wAsVoid(class_1657);
            ClientLog.XAsVoid("Aura", "Shield Breaker: hit " + class_1657.method_5628() + " with hotbar slot " + (i + 1));
         }
      }

      Aura.bAsVoid(arg1, "attack-before");
      class_310.field_1761.method_2918(arg1, arg2);
      Aura.bAsVoid(arg1, "attack-after");
      arg1.method_6104(class_1268.field_5808);
      this.v = false;
      this.H++;
   }

   public void CAsVoid() {
      this.v = true;
      this.l = 0L;
   }

   public boolean PAsBoolean(class_746 arg1, boolean arg2, boolean arg3, boolean arg4, boolean arg5) {
      if (arg1 == null) {
         return false;
      } else if (arg2) {
         return System.nanoTime() >= this.Z;
      } else {
         boolean flag = CombatRaycast.lAsBoolean();
         int i = !CombatRaycast.iAsBoolean(arg1) && (!flag || arg1.method_24828()) ? 0 : 1;
         float f = !arg5 && i == 0 ? yAsFloat(arg3, arg4, arg5) : 0.9F;
         if (arg1.method_7261(0.5F) < f) {
            this.l = 0L;
            return false;
         } else if (!arg5 && !this.v && i == 0) {
            if (this.l == 0L) {
               this.l = System.nanoTime();
               this.s = (long)((5.0 + Math.random() * 15.0) * 1000000.0);
            }

            return System.nanoTime() - this.l >= this.s;
         } else {
            this.l = 0L;
            return true;
         }
      }
   }

   public float wAsFloat(class_746 arg1, boolean arg2, boolean arg3, boolean arg4, boolean arg5) {
      if (arg2) {
         return Math.max(0.0F, (float)(this.Z - System.nanoTime()) / 5.0E7F);
      } else if (arg1 == null) {
         return 1.0F / 0.0F;
      } else {
         double d0 = arg1.method_45325(class_5134.field_23723);
         if (d0 <= 0.0) {
            return 1.0F / 0.0F;
         } else {
            float f = (float)(20.0 / d0);
            return Math.max(0.0F, (yAsFloat(arg3, arg4, arg5) - arg1.method_7261(0.5F)) * f);
         }
      }
   }

   private void OAsVoid(class_746 arg1) {
      this.S = System.currentTimeMillis() + 1200L;
      Aura.Y = true;
      gAsVoid(arg1);
   }

   private void dAsVoid(class_746 arg1, AttackController.Type_s arg2, AttackController.Type_h arg3) {
      if (arg3 == AttackController.Type_h.NONE || arg2 == AttackController.Type_s.NONE || arg1.method_6047().method_31574(class_1802.field_49814)) {
         this.VAsVoid(arg1);
      } else if (this.KAsBoolean(arg1)) {
         gAsVoid(arg1);
      }
   }

   private static void gAsVoid(class_746 arg0) {
      if (arg0 != null) {
         arg0.method_5728(false);
      }
   }

   private static boolean FAsBoolean() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      return class_310.field_1690 != null && class_310.field_1690.field_1867.method_1434();
   }

   private static float AAsFloat() {
      return class_3532.method_15363(20.0F / CombatSwingHelper.aAsFloat(), 1.0F, 3.0F);
   }

   private static float yAsFloat(boolean arg0, boolean arg1, boolean arg2) {
      if (arg2) {
         return 1.0F;
      } else {
         float f = 1.0F;
         if (arg1) {
            f = 0.97F + (float)(Math.random() * 0.029999999329447746);
         }

         return Math.min(f, 1.0F);
      }
   }

   private void FAsVoid(float arg1, float arg2, boolean arg3, boolean arg4) {
      float f = Math.max(1.0F, Math.min(arg1, arg2));
      float f1 = Math.max(f, Math.max(arg1, arg2));
      float f2 = arg4 ? f1 : f + (float)(Math.random() * (f1 - f));
      long i = (long)(1.0E9F / f2);
      if (arg3) {
         i = Math.max(50000000L, (long)((float)i * AAsFloat()));
      }

      this.Z = System.nanoTime() + i;
   }

   private static boolean SAsBoolean(class_746 arg0, AttackController.Type_s arg1) {
      if (!arg0.method_6047().method_31574(class_1802.field_49814) && arg1 != AttackController.Type_s.NONE && CombatRaycast.vAsBoolean(arg0)) {
         boolean flag = CombatRaycast.iAsBoolean(arg0);
         if (arg1 == AttackController.Type_s.ALWAYS) {
            return flag;
         } else if (flag) {
            return true;
         } else if (!arg0.method_24828()) {
            return false;
         } else {
            class_310 class_310 = net.minecraft.class_310.method_1551();
            return class_310.field_1690 == null || !class_310.field_1690.field_1903.method_1434();
         }
      } else {
         return true;
      }
   }

   private boolean DAsBoolean(class_746 arg1, AttackController.Type_s arg2, boolean arg3, boolean arg4) {
      if (arg2 == AttackController.Type_s.NONE || arg1.method_6047().method_31574(class_1802.field_49814)) {
         return false;
      } else if (mAsBoolean(arg1)) {
         return false;
      } else if (Aura.Y && !arg1.method_24828()) {
         return true;
      } else if (!arg1.method_24828() && arg1.field_6017 > 0.0) {
         return true;
      } else if (!arg3) {
         return !arg1.method_24828() && arg1.method_18798().field_1351 < 0.0;
      } else {
         int i = HAsInt(arg1);
         return i >= 0 && i <= (arg4 ? 1 : 2);
      }
   }

   private static int HAsInt(class_746 arg0) {
      if (CombatRaycast.iAsBoolean(arg0)) {
         return 0;
      } else {
         double d0 = arg0.method_18798().field_1351;
         if (arg0.method_24828()) {
            class_310 class_310 = net.minecraft.class_310.method_1551();
            if (class_310.field_1690 == null || !class_310.field_1690.field_1903.method_1434()) {
               return -1;
            }

            d0 = 0.42;
         }

         double d1 = arg0.field_6017;

         for (int i = 1; i <= 8; i++) {
            d0 = (d0 - 0.08) * 0.98;
            if (d0 < 0.0) {
               d1 += -d0;
               if (d1 > 0.0) {
                  return i;
               }
            }
         }

         return -1;
      }
   }

   private static boolean mAsBoolean(class_746 arg0) {
      return arg0.method_6101()
         || arg0.method_5799()
         || arg0.method_5771()
         || arg0.method_5765()
         || arg0.method_31549().field_7479
         || arg0.method_6128()
         || arg0.method_6059(class_1294.field_5919)
         || arg0.method_6059(class_1294.field_5902)
         || arg0.method_6059(class_1294.field_5906);
   }

   private static boolean OAsBoolean(class_746 arg0) {
      return arg0.method_24828() && !arg0.method_6101() && !arg0.method_5799() && !arg0.method_5771() && !arg0.method_5765() && !arg0.method_31549().field_7479;
   }

   public int ZAsInt() {
      return this.H;
   }

   public void LAsVoid() {
      this.H = 0;
      this.v = true;
      this.Z = 0L;
      this.x = false;
      this.S = 0L;
      Aura.Y = false;
   }

   public record Type_b(
      class_1309 target,
      class_238 box,
      float yaw,
      float pitch,
      double range,
      boolean ignoreWalls,
      AttackController.Type_s crit,
      AttackController.Type_h sprint,
      boolean shieldBreaker,
      boolean pauseWhileEating,
      boolean raycastWalls,
      boolean entityHit,
      boolean autoJump,
      boolean predictCrits,
      Runnable beforeAttack,
      boolean legacy,
      boolean tpsSync,
      boolean randomize,
      boolean blatant,
      float minCps,
      float maxCps
   ) {
   }

   public static enum Type_h {
      LEGIT,
      KEEP,
      NONE;
   }

   public static enum Type_s {
      NONE,
      ADAPTIVE,
      ALWAYS;
   }
}
