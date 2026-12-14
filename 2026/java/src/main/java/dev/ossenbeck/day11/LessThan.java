package dev.ossenbeck.day11;

record LessThan(long value) implements Condition {
    @Override
    public boolean test(long accumulator) {
        return accumulator < value;
    }
}
