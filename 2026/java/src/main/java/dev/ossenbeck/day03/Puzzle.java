package dev.ossenbeck.day03;

import dev.ossenbeck.InputReader;
import dev.ossenbeck.Solvable;
import dev.ossenbeck.common.Coordinate;

import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Puzzle implements Solvable<Integer, Integer> {
    private final Set<Coordinate> trees;

    public Puzzle(InputReader inputReader) {
        this.trees = inputReader.asGrid()
                .findAll('#')
                .collect(Collectors.toSet());
    }

    @Override
    public Integer solvePartOne() {
        return countSquares(Edge::isGridAligned);
    }

    @Override
    public Integer solvePartTwo() {
        return countSquares(_ -> true);
    }

    private int countSquares(Predicate<Edge> allowedEdges) {
        return (int) trees.stream()
                .flatMap(from -> trees.stream().map(to -> new Edge(from, to)))
                .filter(Edge::startsAtTopmostCorner)
                .filter(allowedEdges)
                .filter(edge -> trees.containsAll(edge.remainingCorners()))
                .count();
    }
}