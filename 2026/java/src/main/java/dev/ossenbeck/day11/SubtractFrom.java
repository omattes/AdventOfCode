package dev.ossenbeck.day11;

record SubtractFrom(long minuend) implements Operation {
    @Override
    public long apply(long accumulator) {
        return minuend - accumulator;
    }

    @Override
    public long unapply(long target) {
        return minuend - target;
    }
}
