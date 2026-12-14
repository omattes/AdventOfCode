package dev.ossenbeck.day11;

record Always() implements Condition {
    @Override
    public boolean test(long accumulator) {
        return true;
    }
}
