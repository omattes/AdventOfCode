package dev.ossenbeck.day02;

import dev.ossenbeck.InputReader;
import dev.ossenbeck.Solvable;
import dev.ossenbeck.SolvableTest;

import java.nio.file.Path;

class PuzzleTest extends SolvableTest<Integer, Integer> {
    private static final Path INPUT_1 = COMMON_PATH.resolve("day02", "input_1.txt");
    private static final Path INPUT_2 = COMMON_PATH.resolve("day02", "input_2.txt");

    @Override
    protected Solvable<Integer, Integer> getSutPartOne() {
        return new Puzzle(new InputReader(INPUT_1));
    }

    @Override
    protected Integer getExpectedResultPartOne() {
        return 30;
    }

    @Override
    protected Solvable<Integer, Integer> getSutPartTwo() {
        return new Puzzle(new InputReader(INPUT_2));
    }

    @Override
    protected Integer getExpectedResultPartTwo() {
        return 103;
    }
}