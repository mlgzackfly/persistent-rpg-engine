package dev.zack.rpgengine;

import java.util.Locale;
import java.util.regex.Pattern;

public final class ContentIds {
    private static final Pattern VALID_ID = Pattern.compile("[a-z][a-z0-9]*(?:_[a-z0-9]+)*");

    private ContentIds() {
    }

    public static String requireValid(String id) {
        if (id == null || !VALID_ID.matcher(id).matches()) {
            throw new IllegalArgumentException("Content id must use lower_snake_case: " + id);
        }
        return id;
    }

    public static String normalize(String id) {
        if (id == null) {
            return null;
        }
        return id.trim().toLowerCase(Locale.ROOT).replace('-', '_').replace(' ', '_');
    }
}
