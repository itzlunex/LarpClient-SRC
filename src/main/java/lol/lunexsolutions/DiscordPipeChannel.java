package lol.lunexsolutions;

import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.WinBase;
import com.sun.jna.platform.win32.WinNT.HANDLE;
import com.sun.jna.ptr.IntByReference;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;

final class DiscordPipeChannel implements ByteChannel {
   private final HANDLE U;
   private final IntByReference q = new IntByReference();
   private final IntByReference j = new IntByReference();
   private volatile boolean L = true;

   DiscordPipeChannel(String arg1) throws IOException {
      this.U = Kernel32.INSTANCE.CreateFile(arg1, -1073741824, 0, null, 3, 0, null);
      if (WinBase.INVALID_HANDLE_VALUE.equals(this.U)) {
         throw cAsIOException("open");
      } else if (!Kernel32.INSTANCE.SetNamedPipeHandleState(this.U, new IntByReference(1), null, null)) {
         IOException ioexception = cAsIOException("nonblocking mode");
         this.close();
         throw ioexception;
      }
   }

   @Override
   public synchronized int read(ByteBuffer arg1) throws IOException {
      if (!this.L) {
         return -1;
      } else if (!arg1.hasRemaining()) {
         return 0;
      } else if (!Kernel32.INSTANCE.PeekNamedPipe(this.U, null, 0, null, this.q, null)) {
         throw cAsIOException("peek");
      } else {
         int i = Math.min(arg1.remaining(), this.q.getValue());
         if (i == 0) {
            return 0;
         } else {
            byte[] abyte = new byte[i];
            if (!Kernel32.INSTANCE.ReadFile(this.U, abyte, i, this.j, null)) {
               throw cAsIOException("read");
            } else {
               arg1.put(abyte, 0, this.j.getValue());
               return this.j.getValue();
            }
         }
      }
   }

   @Override
   public synchronized int write(ByteBuffer arg1) throws IOException {
      if (!this.L) {
         throw new IOException("Discord pipe closed");
      } else {
         byte[] abyte = new byte[arg1.remaining()];
         arg1.duplicate().get(abyte);
         if (!Kernel32.INSTANCE.WriteFile(this.U, abyte, abyte.length, this.j, null)) {
            throw cAsIOException("write");
         } else {
            arg1.position(arg1.position() + this.j.getValue());
            return this.j.getValue();
         }
      }
   }

   @Override
   public boolean isOpen() {
      return this.L;
   }

   @Override
   public synchronized void close() throws IOException {
      if (this.L) {
         this.L = false;
         if (!Kernel32.INSTANCE.CloseHandle(this.U)) {
            throw cAsIOException("close");
         }
      }
   }

   private static IOException cAsIOException(String arg0) {
      return new IOException("Discord pipe " + arg0 + " failed (Win32 " + Kernel32.INSTANCE.GetLastError() + ")");
   }
}
