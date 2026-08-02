package dev.zack.rpgengine;

import java.util.HashMap;
import java.util.Map;
import java.util.function.LongSupplier;

public final class CooldownBook<K> {
    private final LongSupplier clock;
    private final Map<K, Long> readyAt = new HashMap<>();

    public CooldownBook(LongSupplier clock) {
        if (clock == null) {
            throw new IllegalArgumentException("Clock is required");
        }
        this.clock = clock;
    }

    public boolean tryStart(K key, long durationMillis) {
        if (key == null || durationMillis < 0) {
            throw new IllegalArgumentException("Cooldown key and non-negative duration are required");
        }
        long now = clock.getAsLong();
        if (readyAt.getOrDefault(key, 0L) > now) {
            return false;
        }
        readyAt.put(key, now + durationMillis);
        return true;
    }

    public long remainingMillis(K key) {
        return Math.max(0L, readyAt.getOrDefault(key, 0L) - clock.getAsLong());
    }

    public void clear(K key) {
        readyAt.remove(key);
    }

    public void clearAll() {
        readyAt.clear();
    }
}
