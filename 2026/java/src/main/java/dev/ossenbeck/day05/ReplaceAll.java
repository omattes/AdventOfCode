package dev.ossenbeck.day05;

public record ReplaceAll(char target, char replacement) implements UnusualMicrowaveButton {
    @Override
    public int press(int display) {
        return Integer.parseInt(String.valueOf(display).replace(target, replacement));
    }
}
