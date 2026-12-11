package dev.ossenbeck.day05;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public record FancyMicrowave(List<UnusualMicrowaveButton> buttons) {
    private static final int INITIAL_DISPLAY_VALUE = 0;
    private static final int MAX_DISPLAY_VALUE = 9999;

    Set<Integer> allDisplayedValuesAfter(int presses) {
        var displayedValues = Set.of(INITIAL_DISPLAY_VALUE);
        for (var press = 0; press < presses; press++) {
            displayedValues = displayedValues.stream()
                    .flatMap(this::pressButton)
                    .collect(Collectors.toSet());
        }
        return displayedValues;
    }

    Set<Integer> allDisplayableValues() {
        var reachableDisplayValues = new HashSet<>(Set.of(INITIAL_DISPLAY_VALUE));
        var toCheck = new ArrayList<>(reachableDisplayValues);
        while (!toCheck.isEmpty()) {
            pressButton(toCheck.removeFirst())
                    .filter(reachableDisplayValues::add)
                    .forEach(toCheck::add);
        }
        return reachableDisplayValues;
    }

    private Stream<Integer> pressButton(int lastDisplayedValue) {
        return buttons.stream()
                .map(button -> button.press(lastDisplayedValue))
                .filter(nextDisplayedValue -> nextDisplayedValue <= MAX_DISPLAY_VALUE);
    }
}