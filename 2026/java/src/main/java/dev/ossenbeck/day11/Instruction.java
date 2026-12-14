package dev.ossenbeck.day11;

import dev.ossenbeck.common.Util;

record Instruction(Operation operation, Condition condition) {

    long execute(long accumulator) {
        return condition.test(accumulator) ? operation.apply(accumulator) : accumulator;
    }

    static Instruction parse(String input) {
        var parts = Util.SPACE_DELIMITER.splitAsStream(input)
                .skip(2)
                .toList();
        var operation = switch (parts.get(1)) {
            case "+" -> new Addition(Long.parseLong(parts.get(2)));
            case "-" -> new SubtractFrom(Long.parseLong(parts.getFirst()));
            default -> throw new IllegalArgumentException("Unknown operator");
        };
        return new Instruction(operation, Condition.parse(parts));
    }
}
