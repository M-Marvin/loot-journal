package dev.obscuria.lootjournal.util;

@FunctionalInterface
public interface EasingFunction {

    float compute(float t);

    default EasingFunction reverse() {
        return t -> 1f - compute(t);
    }

    /** Runs {@code this} from 0 to {@code split}, then {@code next} from {@code split} to 1, rising 0 → 1. */
    default EasingFunction merge(EasingFunction next, float split) {
        return t -> t <= split
                ? compute(t / split) * split
                : split + next.compute((t - split) / (1f - split)) * (1f - split);
    }

    /** Rises with {@code this} until {@code peak}, then falls back with {@code next}: 0 → 1 → 0. */
    default EasingFunction mergeOut(EasingFunction next, float peak) {
        return t -> t <= peak
                ? compute(t / peak)
                : 1f - next.compute((t - peak) / (1f - peak));
    }
}
