package dev.obscuria.lootjournal.client.themes.styles.panels;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import dev.obscuria.lootjournal.client.renderer.PickupRenderer;
import dev.obscuria.lootjournal.client.themes.styles.vars.Var;
import dev.obscuria.lootjournal.util.Color;
import net.minecraft.client.gui.GuiGraphics;

public record FillPanel(
        Var<Color> color
) implements PickupPanel {

    public static final MapCodec<FillPanel> CODEC;

    @Override
    public MapCodec<FillPanel> codec() {
        return CODEC;
    }

    @Override
    public void render(GuiGraphics graphics, PickupRenderer pickup) {
        graphics.fill(0, 0, pickup.width(), pickup.height(), color.get().rgb());
    }

    static {
        CODEC = RecordCodecBuilder.mapCodec(codec -> codec.group(
                Var.COLOR.fieldOf("color").forGetter(FillPanel::color)
        ).apply(codec, FillPanel::new));
    }
}
