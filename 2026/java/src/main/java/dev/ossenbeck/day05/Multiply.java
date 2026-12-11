package dev.ossenbeck.day05;

public record Multiply(int value) implements UnusualMicrowaveButton {
    @Override
    public int press(int display) {
        return display * value;
    }
}
