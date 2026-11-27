package dev.obscuria.lootjournal.util;

import java.util.Locale;

/**
 * Standard easing curves (see easings.net). Constant names match the ones previously
 * provided by Fragmentum so existing config files keep loading.
 */
public enum Easing implements EasingFunction {
    LINEAR(t -> t),
    CEIL(t -> t > 0f ? 1f : 0f),
    FLOOR(t -> t >= 1f ? 1f : 0f),

    EASE_IN_SINE(Curves::inSine),
    EASE_IN_CIRCLE(Curves::inCircle),
    EASE_IN_QUAD(t -> t * t),
    EASE_IN_CUBIC(t -> t * t * t),
    EASE_IN_QUART(t -> t * t * t * t),
    EASE_IN_QUINT(t -> t * t * t * t * t),
    EASE_IN_EXPO(Curves::inExpo),
    EASE_IN_BACK(Curves::inBack),
    EASE_IN_ELASTIC(Curves::inElastic),
    EASE_IN_BOUNCE(t -> 1f - Curves.outBounce(1f - t)),

    EASE_OUT_SINE(Curves.out(Curves::inSine)),
    EASE_OUT_CIRCLE(Curves.out(Curves::inCircle)),
    EASE_OUT_QUAD(Curves.out(t -> t * t)),
    EASE_OUT_CUBIC(Curves.out(t -> t * t * t)),
    EASE_OUT_QUART(Curves.out(t -> t * t * t * t)),
    EASE_OUT_QUINT(Curves.out(t -> t * t * t * t * t)),
    EASE_OUT_EXPO(Curves.out(Curves::inExpo)),
    EASE_OUT_BACK(Curves.out(Curves::inBack)),
    EASE_OUT_ELASTIC(Curves.out(Curves::inElastic)),
    EASE_OUT_BOUNCE(Curves::outBounce),

    EASE_IN_OUT_SINE(EASE_IN_SINE, EASE_OUT_SINE),
    EASE_IN_OUT_CIRCLE(EASE_IN_CIRCLE, EASE_OUT_CIRCLE),
    EASE_IN_OUT_QUAD(EASE_IN_QUAD, EASE_OUT_QUAD),
    EASE_IN_OUT_CUBIC(EASE_IN_CUBIC, EASE_OUT_CUBIC),
    EASE_IN_OUT_QUART(EASE_IN_QUART, EASE_OUT_QUART),
    EASE_IN_OUT_QUINT(EASE_IN_QUINT, EASE_OUT_QUINT),
    EASE_IN_OUT_EXPO(EASE_IN_EXPO, EASE_OUT_EXPO),
    EASE_IN_OUT_BACK(EASE_IN_BACK, EASE_OUT_BACK),
    EASE_IN_OUT_ELASTIC(EASE_IN_ELASTIC, EASE_OUT_ELASTIC),
    EASE_IN_OUT_BOUNCE(EASE_IN_BOUNCE, EASE_OUT_BOUNCE),

    EASE_OUT_IN_SINE(EASE_OUT_SINE, EASE_IN_SINE),
    EASE_OUT_IN_CIRCLE(EASE_OUT_CIRCLE, EASE_IN_CIRCLE),
    EASE_OUT_IN_QUAD(EASE_OUT_QUAD, EASE_IN_QUAD),
    EASE_OUT_IN_CUBIC(EASE_OUT_CUBIC, EASE_IN_CUBIC),
    EASE_OUT_IN_QUART(EASE_OUT_QUART, EASE_IN_QUART),
    EASE_OUT_IN_QUINT(EASE_OUT_QUINT, EASE_IN_QUINT),
    EASE_OUT_IN_EXPO(EASE_OUT_EXPO, EASE_IN_EXPO),
    EASE_OUT_IN_BACK(EASE_OUT_BACK, EASE_IN_BACK),
    EASE_OUT_IN_ELASTIC(EASE_OUT_ELASTIC, EASE_IN_ELASTIC),
    EASE_OUT_IN_BOUNCE(EASE_OUT_BOUNCE, EASE_IN_BOUNCE);

    private final EasingFunction function;

    Easing(EasingFunction function) {
        this.function = function;
    }

    Easing(Easing first, Easing second) {
        this.function = first.merge(second, 0.5f);
    }

    @Override
    public float compute(float t) {
        return function.compute(t);
    }

    public String getSerializedName() {
        return name().toLowerCase(Locale.ROOT);
    }

    private static final class Curves {

        static EasingFunction out(EasingFunction in) {
            return t -> 1f - in.compute(1f - t);
        }

        static float inSine(float t) {
            return 1f - (float) Math.cos(t * Math.PI / 2.0);
        }

        static float inCircle(float t) {
            return 1f - (float) Math.sqrt(1f - Math.min(1f, t * t));
        }

        static float inExpo(float t) {
            return t <= 0f ? 0f : (float) Math.pow(2.0, 10.0 * t - 10.0);
        }

        static float inBack(float t) {
            final float c1 = 1.70158f;
            final float c3 = c1 + 1f;
            return c3 * t * t * t - c1 * t * t;
        }

        static float inElastic(float t) {
            if (t <= 0f) return 0f;
            if (t >= 1f) return 1f;
            final double c4 = (2.0 * Math.PI) / 3.0;
            return (float) (-Math.pow(2.0, 10.0 * t - 10.0) * Math.sin((t * 10.0 - 10.75) * c4));
        }

        static float outBounce(float t) {
            final float n1 = 7.5625f;
            final float d1 = 2.75f;
            if (t < 1f / d1) return n1 * t * t;
            if (t < 2f / d1) return n1 * (t -= 1.5f / d1) * t + 0.75f;
            if (t < 2.5f / d1) return n1 * (t -= 2.25f / d1) * t + 0.9375f;
            return n1 * (t -= 2.625f / d1) * t + 0.984375f;
        }
    }
}
