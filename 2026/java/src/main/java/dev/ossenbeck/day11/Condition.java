package dev.ossenbeck.day11;

import java.util.List;

sealed interface Condition permits LessThan, GreaterThan, Always {
    Condition ALWAYS = new Always();

    boolean test(long accumulator);

    static Condition parse(List<String> parts) {
        if (parts.contains("<")) {
            return new LessThan(Long.parseLong(parts.getLast()));
        }
        if (parts.contains(">")) {
            return new GreaterThan(Long.parseLong(parts.getLast()));
        }
        return ALWAYS;
    }
}
