package dev.zack.rpgengine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ContentRegistry<T extends ContentDefinition> {
    private final Map<String, T> entries = new LinkedHashMap<>();

    public T register(T definition) {
        if (definition == null) {
            throw new IllegalArgumentException("Content definition is required");
        }
        String id = ContentIds.requireValid(definition.id());
        if (entries.putIfAbsent(id, definition) != null) {
            throw new IllegalArgumentException("Duplicate content id: " + id);
        }
        return definition;
    }

    public T find(String id) {
        return entries.get(ContentIds.normalize(id));
    }

    public T require(String id) {
        T definition = find(id);
        if (definition == null) {
            throw new IllegalArgumentException("Unknown content id: " + id);
        }
        return definition;
    }

    public boolean contains(String id) {
        return find(id) != null;
    }

    public int size() {
        return entries.size();
    }

    public List<T> values() {
        return Collections.unmodifiableList(new ArrayList<>(entries.values()));
    }
}
