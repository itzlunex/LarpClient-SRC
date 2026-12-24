package com.larpclient;

import com.larpclient.module.AutoTotem;
import com.larpclient.module.LungeSwap;
import com.larpclient.module.Module;
import net.minecraft.class_310;
import net.minecraft.class_746;

public final class GuiClipHelper {
   private static GuiClipHelper B;
   private final Module P;
   private final DepthTestHelper T = new DepthTestHelper();
   private class_746 S;
   private Object x;

   public GuiClipHelper(Module arg1) {
      this.P = arg1;
   }

   public boolean FAsBoolean() {
      return this.T.qAsBoolean();
   }

   public boolean PAsBoolean() {
      return this.FAsBoolean() && this.pAsBoolean() && B == this && this.T.qAsBoolean(this.S.method_31548().method_67532());
   }

   public static boolean yAsBoolean(Module arg0) {
      if (B != null && !B.pAsBoolean()) {
         B.tAsVoid();
      }

      if ((B == null || B.P == arg0) && !AutoTotem.IAsBoolean()) {
         LarpClient lunexsolutions = LarpClient.CAsLarpClient();
         LungeSwap lungeswap = lunexsolutions != null && lunexsolutions.mAsF() != null ? lunexsolutions.mAsF().EAsModule(LungeSwap.class) : null;
         return lungeswap == null || lungeswap == arg0 || !lungeswap.yAsBoolean();
      } else {
         return false;
      }
   }

   public boolean uAsBoolean(class_746 arg1, int arg2) {
      if (arg2 >= 0 && arg2 < 9 && arg1 != null && yAsBoolean(this.P)) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         if (arg1 == class_310.field_1724 && arg1.method_73183() == class_310.field_1687) {
            if (this.FAsBoolean() && !this.pAsBoolean()) {
               this.tAsVoid();
            }

            int i = arg1.method_31548().method_67532();
            if (i == arg2 && !this.FAsBoolean()) {
               return true;
            } else {
               this.T.nAsVoid(i, arg2);
               this.S = arg1;
               this.x = class_310.field_1687;
               B = this;
               arg1.method_31548().method_61496(arg2);
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void IAsVoid(class_310 arg1, boolean arg2) {
      if (this.FAsBoolean()) {
         if (!this.pAsBoolean()) {
            this.tAsVoid();
         } else if (AutoTotem.IAsBoolean()) {
            if (B == this) {
               B = null;
            }
         } else if (arg1.field_1755 == null && !PacketQueueHelper.BAsBoolean(this.S)) {
            this.vAsVoid(arg1, arg2);
         }
      }
   }

   public void vAsVoid(class_310 arg1, boolean arg2) {
      boolean flag = this.pAsBoolean();
      int i = this.T.AAsInt(flag ? this.S.method_31548().method_67532() : -1, arg2 && flag);
      if (i >= 0) {
         this.S.method_31548().method_61496(i);
      }

      this.tAsVoid();
   }

   private boolean pAsBoolean() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      return this.S != null && this.S == class_310.field_1724 && this.x == class_310.field_1687 && this.S.method_5805();
   }

   private void tAsVoid() {
      if (B == this) {
         B = null;
      }

      this.T.lAsVoid();
      this.S = null;
      this.x = null;
   }
}
