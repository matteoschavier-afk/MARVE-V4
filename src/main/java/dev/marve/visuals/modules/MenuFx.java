package dev.marve.visuals.modules;

import dev.marve.visuals.api.*;
import dev.marve.visuals.core.*;
import dev.marve.visuals.core.Module;
import dev.marve.visuals.util.*;

/** Animationen, die nur im Menue laufen. */
public class MenuFx extends FxBase {
   public enum Style { SPARKLES, BUBBLES, METEORS, WAVES, TRAIL }
   private final Style style;
   private final float[] tx = new float[24], ty = new float[24];

   public MenuFx(Marve ctx, String name, String sub, Style style, int rgb, int amount, boolean on) {
      super(ctx, name, sub, Category.CLIENT, rgb, amount);
      this.style = style;
      if (on) this.defaultOn();
   }

   private static void dot(Canvas c, float x, float y, int size, int argb) {
      c.push(x, y, 0.5F);
      c.fill(0, 0, size, size, argb);
      c.pop();
   }

   public void draw(Canvas c, int mx, int my, float o) {
      float t = Colors.time() * this.speed.f(), k = this.size.f();
      int w = c.width(), h = c.height(), n = this.amount.i();
      switch (this.style) {
         case SPARKLES -> {
            for (int i = 0; i < n; i++) {
               float tw = (float) Math.abs(Math.sin(t * 1.5F + rnd(i, 3) * 6));
               float x = rnd(i, 1) * w, y = rnd(i, 2) * h;
               int col = argb(i * 0.03F, tw * o), r = Math.max(1, Math.round(tw * 6 * k));
               dot(c, x, y, 2, col);
               c.push(x + 0.5F, y + 0.5F, 0.5F);
               c.fill(-r, 0, r, 1, col);
               c.fill(0, -r, 1, r, col);
               c.pop();
            }
         }
         case BUBBLES -> {
            for (int i = 0; i < n; i++) {
               float p = frac(rnd(i, 1) - t * (0.04F + rnd(i, 2) * 0.05F));
               dot(c, rnd(i, 3) * w + (float) Math.sin(t + i) * 8, p * h, Math.round((4 + rnd(i, 4) * 10) * k), argb(i * 0.03F, 0.3F * o));
            }
         }
         case METEORS -> {
            for (int i = 0; i < n; i++) {
               float p = frac(t * 0.25F + rnd(i, 1));
               float x = rnd(i, 2) * w * 1.4F - p * w * 0.4F, y = p * h * 1.2F - 20;
               for (int j = 0; j < 14; j++) dot(c, x + j * 3, y - j * 2.4F, Math.round(3 * k), argb(i * 0.1F, (1 - j / 14.0F) * o));
            }
         }
         case WAVES -> {
            for (int i = 0; i < w; i += 3) {
               for (int j = 0; j < 3; j++) {
                  float y = h - 14 - j * 7 + (float) Math.sin(i * 0.03F + t * 2 + j * 2) * 8 * k;
                  c.push(0, y, 1);
                  c.fill(i, 0, i + 3, h, argb(i * 0.002F + j * 0.2F, 0.07F * o));
                  c.pop();
               }
            }
         }
         case TRAIL -> {
            if (mx < 0) return;
            for (int i = this.tx.length - 1; i > 0; i--) {
               this.tx[i] += (this.tx[i - 1] - this.tx[i]) * 0.5F;
               this.ty[i] += (this.ty[i - 1] - this.ty[i]) * 0.5F;
            }
            this.tx[0] = mx;
            this.ty[0] = my;
            for (int i = 1; i < this.tx.length; i++) {
               float a = 1 - (float) i / this.tx.length;
               dot(c, this.tx[i], this.ty[i], Math.max(1, Math.round(8 * a * k)), argb(i * 0.02F, a * o));
            }
         }
      }
   }
}
