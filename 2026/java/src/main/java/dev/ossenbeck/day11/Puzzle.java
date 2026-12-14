package dev.ossenbeck.day11;

import dev.ossenbeck.InputReader;
import dev.ossenbeck.Solvable;

import java.util.List;

public class Puzzle implements Solvable<Long, Long> {
    private static final long PI_ITEM_NUMBER = 2026L;
    private final List<Instruction> warehouseLogisticsSoftware;

    public Puzzle(InputReader inputReader) {
        this.warehouseLogisticsSoftware = inputReader.asStream()
                .map(Instruction::parse)
                .toList();
    }

    @Override
    public Long solvePartOne() {
        var accumulator = PI_ITEM_NUMBER;
        for (var instruction : warehouseLogisticsSoftware) {
            accumulator = instruction.execute(accumulator);
        }
        return accumulator;
    }

    @Override
    public Long solvePartTwo() {
        return countInputsProducing(warehouseLogisticsSoftware.size() - 1, PI_ITEM_NUMBER);
    }

    private long countInputsProducing(int index, long output) {
        if (index < 0) {
            return 1;
        }
        var instruction = warehouseLogisticsSoftware.get(index);
        var condition = instruction.condition();
        var count = 0L;
        var inverse = instruction.operation().unapply(output);
        if (condition.test(inverse)) {
            count += countInputsProducing(index - 1, inverse);
        }
        if (!condition.test(output)) {
            count += countInputsProducing(index - 1, output);
        }
        return count;
    }
}