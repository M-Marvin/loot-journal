package dev.obscuria.lootjournal.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;

/**
 * Immutable ARGB color with float components in [0, 1].
 * Replaces the subset of Fragmentum's Color API that Loot Journal uses.
 */
public record Color(float alpha, float red, float green, float blue) {

    public static final Color WHITE = new Color(1f, 1f, 1f, 1f);

    private static final Codec<Color> HEX_CODEC = Codec.STRING.comapFlatMap(
            text -> {
                try {
                    return DataResult.success(parse(text));
                } catch (IllegalArgumentException exception) {
                    return DataResult.error(exception::getMessage);
                }
            },
            Color::toHex);
    private static final Codec<Color> CODEC = Codec.withAlternative(HEX_CODEC, Codec.INT, Color::packed);

    /** Accepts "#AARRGGBB", "#RRGGBB" (with or without '#') or a packed ARGB integer; writes "#AARRGGBB". */
    public static Codec<Color> codec() {
        return CODEC;
    }

    public static Color components(float alpha, float red, float green, float blue) {
        return new Color(alpha, red, green, blue);
    }

    public static Color packed(int argb) {
        return new Color(
                ((argb >>> 24) & 0xFF) / 255f,
                ((argb >>> 16) & 0xFF) / 255f,
                ((argb >>> 8) & 0xFF) / 255f,
                (argb & 0xFF) / 255f);
    }

    public static Color packed(int alpha, int red, int green, int blue) {
        return new Color(alpha / 255f, red / 255f, green / 255f, blue / 255f);
    }

    public static Color parse(String text) {
        var hex = text.startsWith("#") ? text.substring(1) : text;
        try {
            return switch (hex.length()) {
                case 6 -> packed(0xFF000000 | (int) Long.parseLong(hex, 16));
                case 8 -> packed((int) Long.parseLong(hex, 16));
                default -> throw new IllegalArgumentException("Invalid hex color: " + text);
            };
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Invalid hex color: " + text, exception);
        }
    }

    public int argb() {
        return channel(alpha) << 24 | channel(red) << 16 | channel(green) << 8 | channel(blue);
    }

    public int rgb() {
        return argb() & 0xFFFFFF;
    }

    public String toHex() {
        return String.format("#%08X", argb());
    }

    public Color lerp(Color other, float delta) {
        return new Color(
                alpha + (other.alpha - alpha) * delta,
                red + (other.red - red) * delta,
                green + (other.green - green) * delta,
                blue + (other.blue - blue) * delta);
    }

    /** Snaps components to 8-bit precision. */
    public Color asPacked() {
        return packed(argb());
    }

    private static int channel(float value) {
        return Math.round(Math.clamp(value, 0f, 1f) * 255f);
    }
}
