package dev.marve.visuals.modules;

import dev.marve.visuals.api.*;
import dev.marve.visuals.core.*;
import dev.marve.visuals.core.Module;
import dev.marve.visuals.util.*;

public class HudFx extends HudModule {
   public enum Style { BANNER, EQUALIZER, RADAR, HEARTBEAT, LOADER }
   private final Style style;
   private final Setting.Color color;
   private final Setting.Bool rainbow = this.bool("Rainbow", true);
   private final Setting.Num speed = this.num("Speed", 1.0, 0.1, 4.0, 0.1);

   public HudFx(Marve ctx, String name, String sub, Style style, double x, double y) {
      super(ctx, name, sub, x, y);
      this.style = style;
      this.color = this.color("Color", 0x8B5CF6);
   }

   @Override
   public int width() {
      return this.style == Style.RADAR ? 44 : this.style == Style.BANNER ? this.ctx.platform.textWidth("MARVE VISUALS", 0) + 14 : 76;
   }

   @Override
   public int height() {
      return this.style == Style.RADAR ? 44 : 18;
   }

   private int rgb(float phase) {
      return Colors.a(this.rainbow.get() ? Colors.rainbow(phase, 2.0F) : this.color.get(), 1.0F);
   }

   @Override
   protected void draw(Canvas c, int x, int y) {
      this.panel(c, x, y, this.width(), this.height());
      float t = Colors.time() * this.speed.f();
      switch (this.style) {
         case BANNER -> {
            int px = x + 7;
            String text = "MARVE VISUALS";
            for (int i = 0; i < text.length(); i++) {
               String ch = text.substring(i, i + 1);
               Gfx.text(c, ch, px, y + 5 + Math.round((float) Math.sin(t * 4 - i * 0.5F) * 1.5F), rgb(i * 0.05F));
               px += c.textWidth(ch);
            }
         }
         case EQUALIZER -> {
            for (int i = 0; i < 16; i++) {
               int h = 2 + (int) (12 * Math.abs(Math.sin(t * (2 + i % 5 * 0.6F) + i)));
               c.fill(x + 6 + i * 4, y + 16 - h, x + 9 + i * 4, y + 16, rgb(i * 0.04F));
            }
         }
         case RADAR -> {
            int cx = x + 22, cy = y + 22;
            for (int i = 0; i < 48; i++) {
               double a = i * Math.PI / 24;
               int px = cx + (int) Math.round(Math.cos(a) * 18), py = cy + (int) Math.round(Math.sin(a) * 18);
               float tail = 1 - ((t * 2 - (float) a) % 6.2831F + 6.2831F) % 6.2831F / 6.2831F;
               c.fill(px, py, px + 2, py + 2, rgb(0) & 0xFFFFFF | (int) (60 + 195 * tail) << 24);
            }
            for (int r = 0; r < 18; r++) {
               int px = cx + (int) Math.round(Math.cos(t * 2) * r), py = cy + (int) Math.round(Math.sin(t * 2) * r);
               c.fill(px, py, px + 1, py + 1, rgb(0));
            }
         }
         case HEARTBEAT -> {
            for (int i = 0; i < 64; i++) {
               float p = (i / 64.0F + t * 0.5F) % 1.0F;
               int off = p > 0.4F && p < 0.45F ? -6 : p >= 0.45F && p < 0.5F ? 5 : 0;
               c.fill(x + 6 + i, y + 9 + off, x + 7 + i, y + 11 + off, rgb(i * 0.01F));
            }
         }
         case LOADER -> {
            c.fill(x + 6, y + 8, x + 70, y + 11, 0x55FFFFFF);
            int pos = (int) ((Math.sin(t * 2) * 0.5 + 0.5) * 44);
            c.fill(x + 6 + pos, y + 8, x + 26 + pos, y + 11, rgb(0));
         }
      }
   }
}
