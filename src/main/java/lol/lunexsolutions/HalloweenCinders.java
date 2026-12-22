package lol.lunexsolutions;

import java.util.Random;
import net.minecraft.class_12075;
import net.minecraft.class_243;

public final class HalloweenCinders {
   private final ParticleEmitterEngine C = new ParticleEmitterEngine();
   private final ParticleEmitterConfig g = new ParticleEmitterConfig();
   private final Random o = new Random(184360998L);
   private double a;
   private double y;
   private double h;

   public HalloweenCinders() {
      this.g.O = 2048;
      this.g.M = 1;
   }

   public void Obf_5819aee9(class_243 arg1, CinematicQuality arg2, boolean arg3) {
      this.h = this.y;
      this.y = Math.clamp(this.y + (arg3 ? 0.1 : -0.1), 0.0, 1.0);
      this.C.B = arg2.IntegerHelper();
      if (this.C.UAsInt() > this.C.B) {
         this.C.JDoubleOps();
      }

      this.C.IAsVoid(1.0);
      if (!arg3) {
         this.a = 0.0;
      } else {
         this.a = this.a + arg2.S * 0.05;
         int i = (int)this.a;
         this.a -= i;

         for (int j = 0; j < i && this.C.UAsInt() < this.C.B; j++) {
            int k = this.o.nextInt(7) == 0 ? 1 : 0;
            this.g.q = k != 0 ? ParticleEmitterEngine.Type_a.Glow : ParticleEmitterEngine.Type_a.Shard;
            this.g.j = ParticleEmitterConfig.Type_g.ALPHA;
            this.g.I = Obf_fb0f88b2.Obf_fb0f88b2(k != 0 ? -3046331 : -6511188, (k != 0 ? 0.65 : 0.3) * arg2.n);
            this.g.A = Obf_fb0f88b2.Obf_fb0f88b2(k != 0 ? -6540233 : -15260879, 0.08);
            this.g.i = k != 0 && arg2.dAsBoolean();
            this.g.x = 9.0;
            this.g.v = 12.0;
            this.g.g = k != 0 ? 0.013 : 0.014;
            this.g.R = k != 0 ? 0.029 : 0.04;
            this.g.t = RDoubleOps.Type_r.FADE_IN_OUT;
            this.g.o = RDoubleOps.Type_z.PULSE;
            this.g.a = 0.0;
            this.g.D = 0.15;
            this.g.w = 0.045;
            this.g.Q = 0.5;
            this.g.b = -0.12;
            this.g.Z = 0.14;
            this.g.P = 0.06;
            this.g.L = 0.0;
            this.g.V = 0.7;
            this.g.C = 0.13;
            this.g.r = 0.28;
            this.g.S = 6.5;
            this.g.d = arg2.T * 1.45;
            this.C.pAsVoid(AmbientParticles.iAsVec3d(arg1.method_1031(0.0, 2.0, 0.0), arg2.T, 8.0, this.o), this.g);
         }

         Obf_258fd3b6.Obf_5819aee9("Halloween cinders", this.C.UAsInt());
      }
   }

   public void pAsVoid(float arg1, class_12075 arg2) {
      this.C.nAsVoid(arg2.field_63078, arg1, XVoidOps.BAsFrustum(), 0.65, RDoubleOps.RDoubleOps(this.h + (this.y - this.h) * arg1));
   }

   public void cAsVoid(EffectGeometryRenderer arg1, boolean arg2) {
      this.C.ChunkRegionHelper(arg1, class_243.field_1353, 0.0F, arg2);
   }

   public boolean eAsBoolean() {
      return this.C.yAsBoolean();
   }

   public boolean LAsBoolean() {
      return this.C.oAsBoolean();
   }

   public int BAsInt() {
      return this.C.UAsInt();
   }

   public void jAsVoid() {
      this.C.JDoubleOps();
      this.a = this.y = this.h = 0.0;
   }
}
