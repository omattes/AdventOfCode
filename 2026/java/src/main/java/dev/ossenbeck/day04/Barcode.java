package dev.ossenbeck.day04;

import java.util.stream.IntStream;

public record Barcode(String colors) {
    int shortestSequenceOfInstructions() {
        return IntStream.range(1, colors.length())
                .filter(this::canConstructRepeatablePattern)
                .findFirst()
                .orElse(colors.length());
    }

    private boolean canConstructRepeatablePattern(int length) {
        var instructions = new char[length];
        for (var i = 0; i < colors.length(); i++) {
            var color = colors.charAt(i);
            if (color == '?') {
                continue;
            }
            var column = i % length;
            if (instructions[column] != 0 && instructions[column] != color) {
                return false;
            }
            instructions[column] = color;
        }
        return true;
    }
}
