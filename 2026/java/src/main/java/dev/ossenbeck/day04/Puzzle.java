package dev.ossenbeck.day04;

import dev.ossenbeck.InputReader;
import dev.ossenbeck.Solvable;

import java.util.List;
import java.util.stream.Gatherers;

public class Puzzle implements Solvable<Integer, Integer> {
    private final List<Barcode> barcodes;

    public Puzzle(InputReader inputReader) {
        this.barcodes = inputReader.asList().stream()
                .map(Barcode::new)
                .toList();
    }

    @Override
    public Integer solvePartOne() {
        return barcodes.stream()
                .mapToInt(Barcode::shortestSequenceOfInstructions)
                .sum();
    }

    @Override
    public Integer solvePartTwo() {
        return barcodes.stream()
                .map(Barcode::colors)
                .gather(Gatherers.fold(() -> "", String::concat))
                .map(Barcode::new)
                .mapToInt(Barcode::shortestSequenceOfInstructions).sum();
    }
}