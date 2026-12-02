package dev.ossenbeck.day02;

import java.util.List;
import java.util.stream.Gatherers;
import java.util.stream.Stream;

record Robot(Waypoint startingWaypoint, List<Waypoint> program) {
    int travel() {
        return Stream.concat(Stream.of(startingWaypoint), program.stream())
                .gather(Gatherers.windowSliding(2))
                .mapToInt(pair -> pair.getFirst().distanceTo(pair.getLast()))
                .sum();
    }
}
