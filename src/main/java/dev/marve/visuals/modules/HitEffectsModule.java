package dev.marve.visuals.modules;

import dev.marve.visuals.core.Category;
import dev.marve.visuals.core.Marve;
import dev.marve.visuals.core.Module;
import dev.marve.visuals.core.Setting;
import dev.marve.visuals.util.Colors;
import java.util.concurrent.ThreadLocalRandom;

public class HitEffectsModule extends Module {
   private final Setting.Mode preset = this.mode("Preset", "Burst", new String[]{"Burst", "Ring", "Spiral", "Sparks", "Stars", "Fountain", "Nova", "Confetti", "Snow", "Implosion", "Double Ring", "Galaxy", "Beam"});
   private final Setting.Color color = this.color("Color", 9133302);
   private final Setting.Bool rainbow = this.bool("Rainbow", false);
   private final Setting.Num size = this.num("Size", 1.0, 0.3, 3.0, 0.1);
   private final Setting.Num intensity = this.num("Intensity", 1.0, 0.3, 3.0, 0.1);
   private final Setting.Num height = this.num("Hit Height", 0.55, 0.0, 1.0, 0.05);

   public HitEffectsModule(Marve ctx) {
      super(ctx, "Hit Effects", "Partikel-Effekte beim Treffen eines Gegners.", Category.COSMETICS, "Effects");
      this.defaultOn();
      this.color.vis = () -> !(Boolean)this.rainbow.get();
   }

   private int col(ThreadLocalRandom r) {
      return this.rainbow.get() ? Colors.hsb(r.nextFloat(), 0.8F, 1.0F) : (Integer)this.color.get();
   }

   public void hit(double x, double y, double z, float h) {
      double cy = y + h * (Double)this.height.get();
      ThreadLocalRandom r = ThreadLocalRandom.current();
      float sz = 0.16F * this.size.f();
      float it = this.intensity.f();
      String var13 = (String)this.preset.get();
      switch (var13) {
         case "Ring":
            int n = (int)(40.0F * it);

            for (int i = 0; i < n; i++) {
               double a = (double)i / n * Math.PI * 2.0;
               this.ctx.fx.add(x, cy, z, Math.cos(a) * 0.28, 0.0, Math.sin(a) * 0.28, this.col(r), sz, 14, 0.0F, 0.86F, false);
            }
            break;
         case "Spiral":
            n = (int)(36.0F * it);

            for (int i = 0; i < n; i++) {
               double a = i * 0.55;
               double k = (double)i / n;
               this.ctx
                  .fx
                  .add(
                     x + Math.cos(a) * 0.25,
                     cy - 0.5 + k * 1.4,
                     z + Math.sin(a) * 0.25,
                     -Math.sin(a) * 0.12,
                     0.01,
                     Math.cos(a) * 0.12,
                     this.col(r),
                     sz,
                     22,
                     0.0F,
                     0.93F,
                     false
                  );
            }
            break;
         case "Sparks":
            n = (int)(16.0F * it);

            for (int i = 0; i < n; i++) {
               double[] d = dir(r);
               double sp = 0.25 + r.nextDouble() * 0.35;
               this.ctx.fx.add(x, cy, z, d[0] * sp, d[1] * sp + 0.08, d[2] * sp, this.col(r), sz * 0.45F, 10 + r.nextInt(9), 0.035F, 0.92F, false);
            }
            break;
         case "Stars":
            n = (int)(8.0F * it);

            for (int i = 0; i < n; i++) {
               double[] d = dir(r);
               double sp = 0.05 + r.nextDouble() * 0.11;
               this.ctx.fx.add(x, cy, z, d[0] * sp, d[1] * sp + 0.04, d[2] * sp, this.col(r), sz * 1.4F, 22 + r.nextInt(13), -0.002F, 0.95F, true);
            }
            break;
         case "Fountain":
            for (int i = 0; i < (int)(30 * it); i++) {
               double a = r.nextDouble() * Math.PI * 2, sp = r.nextDouble() * 0.09;
               this.ctx.fx.add(x, cy, z, Math.cos(a) * sp, 0.25 + r.nextDouble() * 0.18, Math.sin(a) * sp, this.col(r), sz * 0.7F, 24, 0.03F, 0.97F, false);
            }
            break;
         case "Nova":
            for (int i = 0; i < (int)(70 * it); i++) {
               double[] d = dir(r);
               this.ctx.fx.add(x, cy, z, d[0] * 0.38, d[1] * 0.38, d[2] * 0.38, this.col(r), sz * 0.8F, 16, 0.0F, 0.84F, false);
            }
            break;
         case "Confetti":
            for (int i = 0; i < (int)(45 * it); i++) {
               double[] d = dir(r);
               this.ctx.fx.add(x, cy, z, d[0] * 0.2, Math.abs(d[1]) * 0.3, d[2] * 0.2, Colors.hsb(r.nextFloat(), 0.85F, 1.0F), sz * 0.55F, 34, 0.018F, 0.92F, false);
            }
            break;
         case "Snow":
            for (int i = 0; i < (int)(24 * it); i++) {
               double[] d = dir(r);
               this.ctx.fx.add(x, cy + 0.4, z, d[0] * 0.14, d[1] * 0.1, d[2] * 0.14, Colors.lerp(this.col(r), 0xFFFFFF, 0.75F), sz * 0.8F, 34, 0.006F, 0.9F, true);
            }
            break;
         case "Implosion":
            for (int i = 0; i < (int)(40 * it); i++) {
               double[] d = dir(r);
               this.ctx.fx.add(x + d[0] * 1.6, cy + d[1] * 1.6, z + d[2] * 1.6, -d[0] * 0.13, -d[1] * 0.13, -d[2] * 0.13, this.col(r), sz * 0.7F, 12, 0.0F, 1.0F, false);
            }
            break;
         case "Double Ring":
            for (int i = 0; i < (int)(32 * it); i++) {
               double a = i / (32.0 * it) * Math.PI * 2;
               for (int k = -1; k <= 1; k += 2) {
                  this.ctx.fx.add(x, cy + k * 0.45, z, Math.cos(a) * 0.22, -k * 0.02, Math.sin(a) * 0.22, this.col(r), sz * 0.8F, 16, 0.0F, 0.87F, false);
               }
            }
            break;
         case "Galaxy":
            for (int i = 0; i < (int)(48 * it); i++) {
               double a = (i % 3) * 2.0944 + i * 0.09, sp = 0.04 + (i / (48.0 * it)) * 0.2;
               this.ctx.fx.add(x, cy, z, Math.cos(a) * sp, (r.nextDouble() - 0.5) * 0.04, Math.sin(a) * sp, this.col(r), sz * 0.8F, 22, 0.0F, 0.9F, i % 6 == 0);
            }
            break;
         case "Beam":
            for (int i = 0; i < (int)(40 * it); i++) {
               this.ctx.fx.add(x + (r.nextDouble() - 0.5) * 0.3, cy - 0.8 + i * 0.09, z + (r.nextDouble() - 0.5) * 0.3, 0, 0.08 + r.nextDouble() * 0.1, 0, this.col(r), sz, 14, 0.0F, 0.97F, false);
            }
            break;
         default:
            n = (int)(28.0F * it);

            for (int i = 0; i < n; i++) {
               double[] d = dir(r);
               double sp = 0.12 + r.nextDouble() * 0.22;
               this.ctx
                  .fx
                  .add(x, cy, z, d[0] * sp, d[1] * sp, d[2] * sp, this.col(r), sz * (0.6F + r.nextFloat() * 0.6F), 14 + r.nextInt(11), 0.01F, 0.9F, false);
            }
      }
   }

   private static double[] dir(ThreadLocalRandom r) {
      double u = r.nextDouble() * 2.0 - 1.0;
      double th = r.nextDouble() * Math.PI * 2.0;
      double s = Math.sqrt(1.0 - u * u);
      return new double[]{s * Math.cos(th), u, s * Math.sin(th)};
   }
}
