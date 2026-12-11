package dev.ossenbeck.day05;

public record Append(int value) implements UnusualMicrowaveButton {
    @Override
    public int press(int display) {
        return display * 10 + value;
    }
}
