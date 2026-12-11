package dev.ossenbeck.day05;

import dev.ossenbeck.InputReader;
import dev.ossenbeck.Solvable;

import static dev.ossenbeck.common.Util.SPACE_DELIMITER;
import static dev.ossenbeck.common.Util.sum;

public class Puzzle implements Solvable<Integer, Integer> {
    private final FancyMicrowave microwave;

    public Puzzle(InputReader inputReader) {
        this.microwave = new FancyMicrowave(
                SPACE_DELIMITER.splitAsStream(inputReader.asString())
                        .map(UnusualMicrowaveButton::from)
                        .toList()
        );
    }

    @Override
    public Integer solvePartOne() {
        return sum(microwave.allDisplayedValuesAfter(3));
    }

    @Override
    public Integer solvePartTwo() {
        return sum(microwave.allDisplayableValues());
    }
}