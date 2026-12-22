package lol.lunexsolutions;

import com.google.gson.JsonObject;
import java.net.IDN;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

public record ProxyValidation(UUID id, ProxyValidation.Type_j type, String host, int port, String username, String password) {
   public static final int MAX_CREDENTIAL = 255;

   public ProxyValidation(UUID id, ProxyValidation.Type_j type, String host, int port, String username, String password) {
      Objects.requireNonNull(id);
      Objects.requireNonNull(type);
      host = host(host);
      if (port >= 1 && port <= 65535) {
         username = username == null ? "" : username;
         password = password == null ? "" : password;
         if (username.getBytes(StandardCharsets.UTF_8).length > 255 || password.getBytes(StandardCharsets.UTF_8).length > 255) {
            throw new IllegalArgumentException("Proxy usernames and passwords are limited to 255 bytes.");
         } else if (username.chars().anyMatch(Character::isISOControl) || password.chars().anyMatch(Character::isISOControl)) {
            throw new IllegalArgumentException("Proxy credentials cannot contain control characters.");
         } else if (type == ProxyValidation.Type_j.SOCKS4 && !password.isEmpty()) {
            throw new IllegalArgumentException("SOCKS4 proxies use a user ID only, without a password.");
         } else if (type == ProxyValidation.Type_j.HTTP && username.contains(":")) {
            throw new IllegalArgumentException("HTTP proxy usernames cannot contain a colon.");
         } else {
            this.id = id;
            this.type = type;
            this.host = host;
            this.port = port;
            this.username = username;
            this.password = password;
         }
      } else {
         throw new IllegalArgumentException("Use a proxy port from 1 to 65535.");
      }
   }

   public boolean authenticated() {
      return !this.username.isEmpty() || !this.password.isEmpty();
   }

   public String label() {
      return this.type.I + " " + this.endpoint();
   }

   public String endpoint() {
      return (this.host.indexOf(58) >= 0 ? "[" + this.host + "]" : this.host) + ":" + this.port;
   }

   @Override
   public String toString() {
      return "Saved proxy " + this.label();
   }

   public ProxyValidation.Type_y resolve() throws UnknownHostException {
      return new ProxyValidation.Type_y(this, new InetSocketAddress(InetAddress.getByName(this.host), this.port));
   }

   public JsonObject json() {
      JsonObject jsonobject = new JsonObject();
      jsonobject.addProperty("id", this.id.toString());
      jsonobject.addProperty("type", this.type.name());
      jsonobject.addProperty("host", this.host);
      jsonobject.addProperty("port", this.port);
      if (!this.username.isEmpty()) {
         jsonobject.addProperty("username", this.username);
      }

      if (!this.password.isEmpty()) {
         jsonobject.addProperty("password", this.password);
      }

      return jsonobject;
   }

   public static ProxyValidation fromJson(JsonObject arg0) {
      return new ProxyValidation(
         UUID.fromString(arg0.get("id").getAsString()),
         ProxyValidation.Type_j.valueOf(arg0.get("type").getAsString()),
         arg0.get("host").getAsString(),
         arg0.get("port").getAsInt(),
         arg0.has("username") ? arg0.get("username").getAsString() : "",
         arg0.has("password") ? arg0.get("password").getAsString() : ""
      );
   }

   public static ProxyValidation parse(ProxyValidation.Type_j arg0, String arg1, String arg2, String arg3) {
      String s = arg1 == null ? "" : arg1.strip();
      if (s.isEmpty()) {
         throw new IllegalArgumentException("Enter the proxy host and port.");
      } else {
         String s1 = s;
         int i = arg0.d;
         if (s.startsWith("[")) {
            int j = s.indexOf(93);
            if (j < 0) {
               throw new IllegalArgumentException("Close the IPv6 address with ].");
            }

            s1 = s.substring(1, j);
            String s2 = s.substring(j + 1);
            if (!s2.isEmpty()) {
               if (!s2.startsWith(":")) {
                  throw new IllegalArgumentException("Use [address]:port for IPv6 proxies.");
               }

               i = port(s2.substring(1));
            }
         } else if (s.chars().filter(var0x -> var0x == 58).count() == 1L) {
            s1 = s.substring(0, s.indexOf(58));
            i = port(s.substring(s.indexOf(58) + 1));
         }

         return new ProxyValidation(UUID.randomUUID(), arg0, s1, i, arg2 == null ? "" : arg2.strip(), arg3 == null ? "" : arg3);
      }
   }

   public static ProxyValidation.Type_i split(String arg0, ProxyValidation.Type_j arg1) {
      String s = arg0 == null ? "" : arg0.strip();
      ProxyValidation.Type_j proxyvalidation$type_j = arg1;
      int i = s.indexOf("://");
      if (i > 0) {
         String arg8 = s.substring(0, i).toLowerCase(Locale.ROOT);

         proxyvalidation$type_j = switch (arg8) {
            case "socks5", "socks5h", "socks" -> ProxyValidation.Type_j.SOCKS5;
            case "socks4", "socks4a" -> ProxyValidation.Type_j.SOCKS4;
            case "http", "https" -> ProxyValidation.Type_j.HTTP;
            default -> null;
         };
         if (proxyvalidation$type_j == null) {
            return null;
         }

         s = s.substring(i + 3);
         if (s.endsWith("/")) {
            s = s.substring(0, s.length() - 1);
         }
      }

      int k = s.lastIndexOf(64);
      if (k > 0) {
         String s2 = s.substring(0, k);
         int j = s2.indexOf(58);
         return new ProxyValidation.Type_i(proxyvalidation$type_j, s.substring(k + 1), j < 0 ? s2 : s2.substring(0, j), j < 0 ? "" : s2.substring(j + 1));
      } else {
         if (!s.startsWith("[")) {
            String[] astring = s.split(":", 4);
            if (astring.length == 4) {
               return new ProxyValidation.Type_i(proxyvalidation$type_j, astring[0] + ":" + astring[1], astring[2], astring[3]);
            }
         }

         return i > 0 ? new ProxyValidation.Type_i(proxyvalidation$type_j, s, "", "") : null;
      }
   }

   private static int port(String arg0) {
      try {
         int i = Integer.parseInt(arg0.strip());
         if (i >= 1 && i <= 65535) {
            return i;
         }
      } catch (NumberFormatException numberformatexception) {
      }

      throw new IllegalArgumentException("Use a proxy port from 1 to 65535.");
   }

   private static String host(String arg0) {
      String s = arg0 == null ? "" : arg0.strip();
      if (s.startsWith("[") && s.endsWith("]")) {
         s = s.substring(1, s.length() - 1);
      }

      if (s.isEmpty()) {
         throw new IllegalArgumentException("Enter the proxy host and port.");
      } else if (s.indexOf(58) >= 0) {
         if (!s.matches("[0-9A-Fa-f:.]{2,45}")) {
            throw new IllegalArgumentException("That IPv6 proxy address is not valid.");
         } else {
            return s.toLowerCase(Locale.ROOT);
         }
      } else {
         String s1;
         try {
            s1 = IDN.toASCII(s, 2);
         } catch (IllegalArgumentException illegalargumentexception) {
            throw new IllegalArgumentException("That proxy host name is not valid.");
         }

         if (s1.length() <= 253 && s1.matches("[A-Za-z0-9.-]+") && !s1.startsWith(".") && !s1.contains("..")) {
            return s1.toLowerCase(Locale.ROOT);
         } else {
            throw new IllegalArgumentException("That proxy host name is not valid.");
         }
      }
   }

   public record Type_i(ProxyValidation.Type_j type, String address, String username, String password) {
   }

   public static enum Type_j {
      SOCKS5("SOCKS5", 1080),
      SOCKS4("SOCKS4", 1080),
      HTTP("HTTP", 8080);

      public final String I;
      public final int d;

      private Type_j(String arg3, int arg4) {
         this.I = arg3;
         this.d = arg4;
      }
   }

   public record Type_y(ProxyValidation settings, InetSocketAddress address) {
      public Type_y(ProxyValidation settings, InetSocketAddress address) {
         Objects.requireNonNull(settings);
         if (Objects.requireNonNull(address).isUnresolved()) {
            throw new IllegalArgumentException("Unresolved proxy address");
         } else {
            this.settings = settings;
            this.address = address;
         }
      }

      @Override
      public String toString() {
         return this.settings.label();
      }
   }
}
