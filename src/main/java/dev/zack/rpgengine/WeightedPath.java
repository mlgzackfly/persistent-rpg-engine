package dev.zack.rpgengine;

public record WeightedPath<T>(T primary, T secondary, int primaryPercent) {
    public WeightedPath {
        if (primary == null) {
            throw new IllegalArgumentException("Primary path is required");
        }
        if (secondary == null) {
            primaryPercent = 100;
        } else {
            if (primary.equals(secondary)) {
                throw new IllegalArgumentException("Mixed paths require two distinct entries");
            }
            if (primaryPercent <= 0 || primaryPercent >= 100) {
                throw new IllegalArgumentException("Mixed path weight must be between 1 and 99");
            }
        }
    }

    public static <T> WeightedPath<T> pure(T path) {
        return new WeightedPath<>(path, null, 100);
    }

    public static <T> WeightedPath<T> mixed(T primary, T secondary, int primaryPercent) {
        return new WeightedPath<>(primary, secondary, primaryPercent);
    }

    public boolean isMixed() {
        return secondary != null;
    }

    public int secondaryPercent() {
        return 100 - primaryPercent;
    }

    public T dominant() {
        return primaryPercent >= 50 ? primary : secondary;
    }
}
