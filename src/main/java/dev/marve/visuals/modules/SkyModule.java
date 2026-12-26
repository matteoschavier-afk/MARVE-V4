package dev.marve.visuals.modules;

import dev.marve.visuals.core.Category;
import dev.marve.visuals.core.Marve;
import dev.marve.visuals.core.Module;
import dev.marve.visuals.core.Setting;
import dev.marve.visuals.util.Anim;
import dev.marve.visuals.util.Clock;
import dev.marve.visuals.util.Colors;

public class SkyModule extends Module {
   public final Setting.Mode preset = this.mode("Preset", "Galaxy", new String[]{"RGB", "Galaxy", "Sunset", "Nebula", "Night", "Animated", "Custom", "Aurora", "Winter", "Christmas", "Sakura", "Ocean", "Lava", "Blood Moon", "Toxic", "Candy", "Sunrise", "Emerald", "Vaporwave", "Midnight", "Cotton Cloud", "Rainbow Fade", "Cyberpunk", "Synthwave", "Peach", "Lavender", "Mint", "Ruby", "Sapphire", "Golden Hour", "Twilight", "Tropical", "Bubblegum", "Storm", "Inferno", "Deep Space"});
   public final Setting.Color colorA = this.color("Color A", 9133302);
   public final Setting.Color colorB = this.color("Color B", 959977);
   public final Setting.Num speed = this.num("Speed", 1.0, 0.1, 5.0, 0.1);
   public final Setting.Num transition = this.num("Transition (s)", 1.5, 0.0, 5.0, 0.1);
   public final Setting.Num brightness = this.num("Brightness", 1.0, 0.2, 1.5, 0.05);
   private String lastPreset;
   private int from;
   private int out;
   private long lastNs;
   private long changeNs;
   private float phase;

   public SkyModule(Marve ctx) {
      super(ctx, "Sky", "Himmelsfarbe mit Presets, eigenen Farben und weichen Übergängen.", Category.WORLD, "Sky");
      this.defaultOn();
      this.colorA.vis = () -> this.preset.is("Animated") || this.preset.is("Custom");
      this.colorB.vis = () -> this.preset.is("Animated");
   }

   private int target(String p) {
      float ph = this.phase;

      return switch (p) {
         case "RGB" -> Colors.hsb(ph * 0.05F, 0.85F, 1.0F);
         case "Galaxy" -> Colors.palette(ph * 0.03F, 1182259, 3873420, 728158, 5972406);
         case "Sunset" -> Colors.palette(ph * 0.03F, 16742973, 16727423, 8007103, 16757575);
         case "Nebula" -> Colors.palette(ph * 0.04F, 1013358, 8141549, 14362487, 2450411);
         case "Night" -> Colors.palette(ph * 0.02F, 329752, 725040, 657956);
         case "Animated" -> Colors.lerp((Integer)this.colorA.get(), (Integer)this.colorB.get(), 0.5F + 0.5F * (float)Math.sin(ph * 0.6F));
         case "Aurora" -> Colors.palette(ph * 0.05F, 0x0B3D3A, 0x22D3A0, 0x3B82F6, 0x6D28D9);
         case "Winter" -> Colors.palette(ph * 0.03F, 0x8FB8E8, 0xD6E8FF, 0x6A8FD0);
         case "Christmas" -> Colors.palette(ph * 0.04F, 0x0F172A, 0x14532D, 0x7F1D1D, 0x1E3A8A);
         case "Sakura" -> Colors.palette(ph * 0.03F, 0xFFB7D5, 0xF9A8D4, 0xC4B5FD);
         case "Ocean" -> Colors.palette(ph * 0.03F, 0x0C4A6E, 0x0EA5E9, 0x155E75);
         case "Lava" -> Colors.palette(ph * 0.05F, 0x7F1D1D, 0xEA580C, 0x450A0A);
         case "Blood Moon" -> Colors.palette(ph * 0.02F, 0x3F0A0A, 0x8B0000, 0x1A0505);
         case "Toxic" -> Colors.palette(ph * 0.05F, 0x365314, 0x84CC16, 0x14532D);
         case "Candy" -> Colors.palette(ph * 0.06F, 0xF472B6, 0x60A5FA, 0xA78BFA);
         case "Sunrise" -> Colors.palette(ph * 0.03F, 0xFDBA74, 0xFDE68A, 0x93C5FD);
         case "Emerald" -> Colors.palette(ph * 0.03F, 0x064E3B, 0x10B981, 0x022C22);
         case "Vaporwave" -> Colors.palette(ph * 0.05F, 0xFF71CE, 0x01CDFE, 0xB967FF);
         case "Midnight" -> Colors.palette(ph * 0.02F, 0x020617, 0x0F172A, 0x1E1B4B);
         case "Cotton Cloud" -> Colors.palette(ph * 0.03F, 0xBFDBFE, 0xFBCFE8, 0xDDD6FE);
         case "Rainbow Fade" -> Colors.palette(ph * 0.08F, 0xF87171, 0xFBBF24, 0x4ADE80, 0x38BDF8, 0x818CF8, 0xE879F9);
         case "Cyberpunk" -> Colors.palette(ph * 0.05F, 0xFF006E, 0x3A0CA3, 0x00F5D4, 0x7209B7);
         case "Synthwave" -> Colors.palette(ph * 0.04F, 0x2D1B69, 0xF72585, 0xFF9E00, 0x7209B7);
         case "Peach" -> Colors.palette(ph * 0.03F, 0xFFCBA4, 0xFF8FA3, 0xFFE5B4);
         case "Lavender" -> Colors.palette(ph * 0.03F, 0xC8B6FF, 0x9D8DF1, 0xE7C6FF);
         case "Mint" -> Colors.palette(ph * 0.03F, 0xB7F4D8, 0x5EEAD4, 0xA7F3D0);
         case "Ruby" -> Colors.palette(ph * 0.03F, 0x9F1239, 0xE11D48, 0x4C0519);
         case "Sapphire" -> Colors.palette(ph * 0.03F, 0x1E40AF, 0x3B82F6, 0x172554);
         case "Golden Hour" -> Colors.palette(ph * 0.02F, 0xF59E0B, 0xFB7185, 0xFDE047);
         case "Twilight" -> Colors.palette(ph * 0.02F, 0x312E81, 0x7C3AED, 0xDB2777, 0x1E1B4B);
         case "Tropical" -> Colors.palette(ph * 0.05F, 0x06B6D4, 0xF97316, 0xEC4899, 0x22C55E);
         case "Bubblegum" -> Colors.palette(ph * 0.05F, 0xFF8AD8, 0x8AD8FF, 0xFFB3F0);
         case "Storm" -> Colors.palette(ph * 0.04F, 0x334155, 0x64748B, 0x1E293B);
         case "Inferno" -> Colors.palette(ph * 0.07F, 0xDC2626, 0xF97316, 0xFACC15, 0x7F1D1D);
         case "Deep Space" -> Colors.palette(ph * 0.02F, 0x000000, 0x0B0B2B, 0x1A0B2E);
         default -> this.colorA.get();
      };
   }

   public int color() {
      long now = Clock.nanos();
      float dt = this.lastNs == 0L ? 0.0F : Math.min((float)(now - this.lastNs) / 1.0E9F, 0.1F);
      this.lastNs = now;
      this.phase = this.phase + dt * this.speed.f();
      String p = (String)this.preset.get();
      int tgt = this.target(p);
      if (this.lastPreset == null) {
         this.lastPreset = p;
         this.from = this.out = tgt;
         this.changeNs = now - 100000000000L;
      }

      if (!p.equals(this.lastPreset)) {
         this.lastPreset = p;
         this.from = this.out;
         this.changeNs = now;
      }

      float t = this.transition.get() <= 0.0 ? 1.0F : (float)(now - this.changeNs) / 1.0E9F / this.transition.f();
      this.out = Colors.lerp(this.from, tgt, Anim.outCubic(t));
      return 0xFF000000 | Colors.scale(this.out, this.brightness.f());
   }
}
