package dev.ossenbeck.day01;

import dev.ossenbeck.InputReader;
import dev.ossenbeck.Solvable;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Puzzle implements Solvable<Integer, Integer> {
    private final List<Integer> ids;

    public Puzzle(InputReader inputReader) {
        this.ids = inputReader.asStream()
                .map(Integer::parseInt)
                .toList();
    }

    @Override
    public Integer solvePartOne() {
        var mostCommonFirst = Map.Entry.<Integer, Long>comparingByValue().reversed();
        return productOfTopThreeIds(mostCommonFirst);
    }

    @Override
    public Integer solvePartTwo() {
        var leastCommonFirst = Map.Entry.<Integer, Long>comparingByValue();
        return productOfTopThreeIds(leastCommonFirst);
    }

    private Integer productOfTopThreeIds(Comparator<Map.Entry<Integer, Long>> order) {
        return ids.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(order)
                .limit(3)
                .mapToInt(Map.Entry::getKey)
                .reduce(Math::multiplyExact)
                .orElse(Integer.MIN_VALUE);
    }
}