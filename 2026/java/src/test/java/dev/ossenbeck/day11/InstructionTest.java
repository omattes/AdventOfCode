package dev.ossenbeck.day11;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class InstructionTest {
    @ParameterizedTest
    @MethodSource
    void shouldPickTheCorrectOperationBasedOnOperator(String input, Operation expected) {
        var result = Instruction.parse(input);

        assertThat(result.operation()).isEqualTo(expected);
    }

    private static Stream<Arguments> shouldPickTheCorrectOperationBasedOnOperator() {
        return Stream.of(
                Arguments.of("acc = 1538 - acc", new SubtractFrom(1538)),
                Arguments.of("acc = acc + 513", new Addition(513)),
                Arguments.of("acc = acc + -359", new Addition(-359))
        );
    }

    @ParameterizedTest
    @MethodSource
    void shouldParseTheCorrectCondition(String input, Condition expected) {
        var result = Instruction.parse(input);

        assertThat(result.condition()).isEqualTo(expected);
    }

    private static Stream<Arguments> shouldParseTheCorrectCondition() {
        return Stream.of(
                Arguments.of("acc = 1538 - acc", new Always()),
                Arguments.of("acc = 2109 - acc if acc > 1055", new GreaterThan(1055)),
                Arguments.of("acc = acc + -1 if acc < 2384", new LessThan(2384))
        );
    }
}