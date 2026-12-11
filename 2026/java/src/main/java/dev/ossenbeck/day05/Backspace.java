package dev.ossenbeck.day05;

public record Backspace() implements UnusualMicrowaveButton {
    @Override
    public int press(int display) {
        return display / 10;
    }
}
