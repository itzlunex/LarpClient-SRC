package lol.lunexsolutions;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;

public final class BlockChangeEvidence {
   public static final int I = 2048;
   public static final int o = 2048;
   public static final int N = 64;
   public static final long B = 600L;
   private final LinkedHashMap<Long, BlockChangeEvidence.Type_t> f = new LinkedHashMap<>();
   private final ArrayDeque<BlockChangeEvidence.Type_i> J = new ArrayDeque<>();
   private long g = -9223372036854775808L;
   private int W;
   private long G;
   private long R;
   private long E;
   private long C;
   private long U;
   private long y;
   private long A;
   private long j;
   private long x;

   public void EAsVoid() {
      this.f.clear();
      this.J.clear();
      this.g = -9223372036854775808L;
      this.W = 0;
      this.G = this.R = this.E = this.C = this.U = this.y = this.A = this.j = this.x = 0L;
   }

   public void Obf_863015af() {
      this.G++;
   }

   public boolean jAsBoolean(long arg1) {
      if (this.g != arg1) {
         this.g = arg1;
         this.W = 0;
      }

      return this.W < 2048;
   }

   public void qAsVoid(BlockChangeEvidence.Type_k arg1, long arg2) {
      this.y = this.y + Math.max(0L, arg2);
      if (arg1 == BlockChangeEvidence.Type_k.UPDATE) {
         this.R = this.R + Math.max(0L, arg2);
      }
   }

   private void cAsVoid(BlockChangeEvidence.Type_i arg1) {
      if (this.J.size() == 64) {
         this.J.removeFirst();
         this.x++;
      }

      this.J.addLast(arg1);
   }

   public void ZAsVoid(long arg1, long arg3, String arg5, boolean arg6, boolean arg7, BlockChangeEvidence.Type_k arg8, long arg9) {
      if (arg8 == BlockChangeEvidence.Type_k.UPDATE) {
         this.R++;
      }

      if (!this.jAsBoolean(arg9)) {
         this.y++;
      } else {
         this.W++;
         BlockChangeEvidence.Type_t blockchangeevidence$type_t = this.f.get(arg1);
         if (blockchangeevidence$type_t != null && arg9 - blockchangeevidence$type_t.tick() >= 600L) {
            this.f.remove(arg1);
            this.j++;
            blockchangeevidence$type_t = null;
         }

         if (blockchangeevidence$type_t != null || arg6) {
            if (arg6) {
               this.E++;
            }

            if (blockchangeevidence$type_t == null && arg6) {
               this.cAsVoid(new BlockChangeEvidence.Type_i(arg1, arg3, "<not previously observed>", arg5, "identifying state received", arg8, arg9));
            }

            if (blockchangeevidence$type_t != null && !blockchangeevidence$type_t.identity().equals(arg5)) {
               String s;
               if (blockchangeevidence$type_t.clue() && !arg6) {
                  if (arg7) {
                     this.C++;
                     s = "clue to terrain, cause unknown";
                  } else {
                     this.U++;
                     s = "clue replaced, cause unknown";
                  }
               } else if (arg6) {
                  s = blockchangeevidence$type_t.clue() ? "identifying state changed" : "identifying state received again";
               } else {
                  s = null;
               }

               if (s != null) {
                  this.cAsVoid(new BlockChangeEvidence.Type_i(arg1, arg3, blockchangeevidence$type_t.identity(), arg5, s, arg8, arg9));
               }
            }

            if (blockchangeevidence$type_t == null && this.f.size() == 2048) {
               this.f.remove(this.f.keySet().iterator().next());
               this.A++;
            }

            this.f.put(arg1, new BlockChangeEvidence.Type_t(arg3, arg5, arg6, arg9));
         }
      }
   }

   public void kAsVoid(long arg1) {
      this.f.values().removeIf(arg3 -> {
         if (arg1 - arg3.tick() < 600L) {
            return false;
         } else {
            this.j++;
            return true;
         }
      });
      this.J.removeIf(arg3 -> {
         if (arg1 - arg3.tick() < 600L) {
            return false;
         } else {
            this.x++;
            return true;
         }
      });
   }

   public void NAsVoid(long arg1) {
      this.f.values().removeIf(arg2 -> arg2.chunk() == arg1);
      this.J.removeIf(arg2 -> arg2.chunk() == arg1);
   }

   public List<Long> gAsList(long arg1) {
      return this.f.entrySet().stream().filter(arg2 -> arg2.getValue().chunk() == arg1).map(Entry::getKey).toList();
   }

   public List<BlockChangeEvidence.Type_i> jAsList(int arg1) {
      ArrayList arraylist = new ArrayList();

      for (int i = 0; i < Math.max(0, arg1) && !this.J.isEmpty(); i++) {
         arraylist.add(this.J.removeFirst());
      }

      return List.copyOf(arraylist);
   }

   public BlockChangeEvidence.Type_y hAsXj_Type_y() {
      return new BlockChangeEvidence.Type_y(this.G, this.R, this.E, this.C, this.U, this.y, this.A, this.j, this.x, this.f.size());
   }

   public record Type_i(long position, long chunk, String before, String after, String transition, BlockChangeEvidence.Type_k source, long tick) {
   }

   public static enum Type_k {
      CHUNK,
      UPDATE;
   }

   private record Type_t(long chunk, String identity, boolean clue, long tick) {
   }

   public record Type_y(
      long chunks,
      long updates,
      long clues,
      long terrainReplacements,
      long otherReplacements,
      long budgetDrops,
      long evictions,
      long expired,
      long omittedDetails,
      int tracked
   ) {
   }
}
