package dev.ossenbeck.day05;

sealed interface UnusualMicrowaveButton permits Append, Divide, Multiply, ReplaceAll, ToOctal, Backspace {
    int press(int display);

    static UnusualMicrowaveButton from(String button) {
        var label = button.substring(1, button.length() - 1);
        return switch (label) {
            case "oct" -> new ToOctal();
            case "bksp" -> new Backspace();
            case String s when s.startsWith("*") -> new Multiply(Integer.parseInt(s.substring(1)));
            case String s when s.startsWith("/") -> new Divide(Integer.parseInt(s.substring(1)));
            case String s when s.contains("->") -> new ReplaceAll(s.charAt(0), s.charAt(3));
            default -> new Append(Integer.parseInt(label));
        };
    }
}