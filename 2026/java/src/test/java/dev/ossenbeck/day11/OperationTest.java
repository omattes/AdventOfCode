package dev.ossenbeck.day11;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class OperationTest {
    @ParameterizedTest
    @MethodSource
    void unapplyShouldUndoApply(Operation operation, long accumulator) {
        assertThat(operation.unapply(operation.apply(accumulator))).isEqualTo(accumulator);
    }

    private static Stream<Arguments> unapplyShouldUndoApply() {
        return Stream.of(
                Arguments.of(new Addition(-359), 2026),
                Arguments.of(new Addition(513), 2026),
                Arguments.of(new SubtractFrom(1538), 2026),
                Arguments.of(new SubtractFrom(1538), -2026)
        );
    }
}