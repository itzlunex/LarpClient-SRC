package lol.lunexsolutions.account;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.SessionManager;
import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.minecraft.UserApiService.UserProperties;
import com.mojang.authlib.yggdrasil.ProfileResult;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import java.io.IOException;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_4341;
import net.minecraft.class_5520;
import net.minecraft.class_6628;
import net.minecraft.class_7497;
import net.minecraft.class_7569;
import net.minecraft.class_7574;
import net.minecraft.class_7578;
import net.minecraft.class_7853;
import net.minecraft.class_8647;

final class ClientAccountState implements AutoCloseable {
   private final class_320 user;
   private final class_7497 services;
   private final ProfileResult profile;
   private final UserApiService api;
   private final UserProperties properties;
   private final class_5520 social;
   private final class_6628 telemetry;
   private final class_7853 keys;
   private final class_7574 reporting;
   private final class_4341 realms;
   private final class_7578 realmsData;
   private boolean installed;

   private ClientAccountState(
      class_310 arg1, class_320 arg2, class_7497 arg3, ProfileResult arg4, UserApiService arg5, UserProperties arg6, class_5520 arg7, class_6628 arg8
   ) {
      this.user = arg2;
      this.services = arg3;
      this.profile = arg4;
      this.api = arg5;
      this.properties = arg6;
      this.social = arg7;
      this.telemetry = arg8;
      this.keys = class_7853.method_46532(arg5, arg2, arg1.field_1697.toPath());
      this.reporting = class_7574.method_44599(class_7569.method_44586(), arg5);
      this.realms = new class_4341(arg2.method_1675(), arg2.method_1676(), arg1);
      this.realmsData = new class_7578(this.realms);
   }

   static ClientAccountState prepare(class_310 arg0, class_320 arg1) throws Exception {
      YggdrasilAuthenticationService yggdrasilauthenticationservice = new YggdrasilAuthenticationService(arg0.method_1487());
      class_7497 class_7497 = net.minecraft.class_7497.method_44143(yggdrasilauthenticationservice, arg0.field_1697);
      ProfileResult profileresult = class_7497.comp_837().fetchProfile(arg1.method_44717(), true);
      if (profileresult == null) {
         throw new IOException("Minecraft profile is unavailable. Retry later.");
      } else {
         UserApiService userapiservice = yggdrasilauthenticationservice.createUserApiService(arg1.method_1674());
         UserProperties userproperties = userapiservice.fetchProperties();
         if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedException();
         } else {
            class_6628 class_6628 = null;

            try {
               class_5520 class_5520 = new class_5520(arg0, userapiservice);
               class_6628 = new class_6628(arg0, userapiservice, arg1);
               return new ClientAccountState(arg0, arg1, class_7497, profileresult, userapiservice, userproperties, class_5520, class_6628);
            } catch (Throwable throwable) {
               if (class_6628 != null) {
                  class_6628.close();
               }

               throw throwable;
            }
         }
      }
   }

   static boolean outsideWorld(class_310 arg0) {
      return arg0.field_1687 == null
         && arg0.field_1724 == null
         && arg0.method_1562() == null
         && arg0.method_1576() == null
         && arg0.field_1761 == null
         && arg0.method_1560() == null;
   }

   void install(class_310 arg1) {
      if (arg1.method_18854() && outsideWorld(arg1)) {
         class_6628 class_6628 = arg1.field_41331;
         arg1.field_62106 = this.services;
         arg1.field_45899 = CompletableFuture.completedFuture(this.profile);
         arg1.field_26902 = this.api;
         arg1.field_47680 = CompletableFuture.completedFuture(this.properties);
         arg1.field_26842 = this.social;
         arg1.field_41331 = this.telemetry;
         arg1.field_39068 = this.keys;
         arg1.field_39492 = this.reporting;
         arg1.field_39718 = this.realmsData;
         class_4341.field_57916 = this.realms;
         class_8647.field_45183 = null;
         arg1.field_1726 = this.user;
         this.installed = true;

         try {
            class_6628.close();
         } catch (RuntimeException runtimeexception1) {
            ClientLog.oAsVoid(
               "Accounts", "Previous account service cleanup failed ({}); new account remains active", runtimeexception1.getClass().getSimpleName()
            );
         }

         SessionManager.GenericVoidOps();
         ClientLog.GenericVoidOps("Accounts", "Game account changed; existing client license retained, authenticated={}", SessionManager.HAsBoolean());

         try {
            arg1.method_24288();
         } catch (RuntimeException runtimeexception) {
            ClientLog.oAsVoid("Accounts", "Window title refresh failed ({}); account switch completed", runtimeexception.getClass().getSimpleName());
         }

         ClientLog.GenericVoidOps("Accounts", "Account applied; profile, signing, privacy, friends and Realms refreshed");
      } else {
         throw new IllegalStateException("Account switching requires the main menu.");
      }
   }

   @Override
   public void close() {
      if (!this.installed) {
         this.telemetry.close();
      }
   }
}
