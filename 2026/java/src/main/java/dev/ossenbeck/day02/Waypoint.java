package dev.ossenbeck.day02;

import java.util.Arrays;

enum Waypoint {
    RED('r'),
    ORANGE('o'),
    YELLOW('y'),
    GREEN('g'),
    BLUE('b'),
    VIOLET('v');

    private static final int COUNT = values().length;
    private final char symbol;

    Waypoint(char symbol) {
        this.symbol = symbol;
    }

    static Waypoint fromCodePoint(int codePoint) {
        return Arrays.stream(values())
                .filter(waypoint -> waypoint.symbol == codePoint)
                .findAny()
                .orElseThrow();
    }

    int distanceTo(Waypoint waypoint) {
        return (waypoint.ordinal() - ordinal() + COUNT - 1) % COUNT + 1;
    }
}
