package dev.marve.visuals.modules;

import dev.marve.visuals.api.*;
import dev.marve.visuals.core.*;
import dev.marve.visuals.core.Module;
import dev.marve.visuals.util.*;

/** Gemeinsame Einstellungen aller neuen Animationen. */
public abstract class FxBase extends Module {
   public final Setting.Color color;
   public final Setting.Bool rainbow = this.bool("Rainbow", false);
   public final Setting.Num amount;
   public final Setting.Num speed = this.num("Speed", 1.0, 0.1, 4.0, 0.1);
   public final Setting.Num size = this.num("Size", 1.0, 0.3, 3.0, 0.1);
   public final Setting.Num alpha = this.num("Opacity", 0.85, 0.1, 1.0, 0.05);
   protected final Mesh mesh = new Mesh();

   protected FxBase(Marve ctx, String name, String sub, Category cat, int rgb, int amount) {
      super(ctx, name, sub, cat, sub);
      this.color = this.color("Color", rgb);
      this.amount = this.num("Amount", amount, 1, Math.max(10, amount * 3), 1);
   }

   protected int argb(float phase, float a) {
      int rgb = this.rainbow.get() ? Colors.rainbow(phase, 2.0F) : this.color.get();
      return Colors.a(rgb, a * this.alpha.f());
   }

   protected static float rnd(int i, int salt) {
      double v = Math.sin(i * 127.1 + salt * 311.7) * 43758.5453;
      return (float) (v - Math.floor(v));
   }

   protected static float frac(float v) {
      return v - (float) Math.floor(v);
   }

   protected void diamond(float x, float y, float z, float r, int c) {
      this.mesh.quad(x - r, y, z, c, x, y - r, z, c, x + r, y, z, c, x, y + r, z, c);
      this.mesh.quad(x, y, z - r, c, x, y - r, z, c, x, y, z + r, c, x, y + r, z, c);
   }
}
