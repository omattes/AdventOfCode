package dev.ossenbeck.day11;

record Addition(long addend) implements Operation {
    @Override
    public long apply(long accumulator) {
        return accumulator + addend;
    }

    @Override
    public long unapply(long target) {
        return target - addend;
    }
}
