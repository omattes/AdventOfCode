package dev.ossenbeck.day03;

import dev.ossenbeck.common.Coordinate;

import java.util.Set;

record Edge(Coordinate from, Coordinate to) {
    int deltaX() {
        return to.x() - from.x();
    }

    int deltaY() {
        return to.y() - from.y();
    }

    boolean startsAtTopmostCorner() {
        return deltaX() > 0 && deltaY() >= 0;
    }

    boolean isGridAligned() {
        return deltaY() == 0;
    }

    Set<Coordinate> remainingCorners() {
        return Set.of(
                new Coordinate(to.x() - deltaY(), to.y() + deltaX()),
                new Coordinate(from.x() - deltaY(), from.y() + deltaX())
        );
    }
}
