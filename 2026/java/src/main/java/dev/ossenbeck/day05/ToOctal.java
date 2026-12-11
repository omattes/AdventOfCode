package dev.ossenbeck.day05;

public record ToOctal() implements UnusualMicrowaveButton {
    @Override
    public int press(int display) {
        return Integer.parseInt(Integer.toOctalString(display));
    }
}
