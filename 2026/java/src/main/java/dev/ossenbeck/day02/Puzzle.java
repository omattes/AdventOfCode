package dev.ossenbeck.day02;

import dev.ossenbeck.InputReader;
import dev.ossenbeck.Solvable;

import java.util.Comparator;
import java.util.List;

public class Puzzle implements Solvable<Integer, Integer> {
    private static final Waypoint STARTING_WAYPOINT = Waypoint.RED;
    private final List<Waypoint> program;

    public Puzzle(InputReader inputReader) {
        this.program = inputReader.asString().chars()
                .mapToObj(Waypoint::fromCodePoint)
                .toList();
    }

    @Override
    public Integer solvePartOne() {
        return new Robot(STARTING_WAYPOINT, program).travel();
    }

    @Override
    public Integer solvePartTwo() {
        var furthestWaypointsFirst = program.stream()
                .sorted(byFurthestWaypointsFirstFrom(STARTING_WAYPOINT))
                .toList();
        return new Robot(STARTING_WAYPOINT, furthestWaypointsFirst).travel();
    }

    private Comparator<Waypoint> byFurthestWaypointsFirstFrom(Waypoint origin) {
        return Comparator.comparingInt(origin::distanceTo).reversed();
    }
}