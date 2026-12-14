package dev.ossenbeck.day11;

record GreaterThan(long value) implements Condition {
    @Override
    public boolean test(long accumulator) {
        return accumulator > value;
    }
}
