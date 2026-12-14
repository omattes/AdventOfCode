package dev.ossenbeck.day11;

sealed interface Operation permits Addition, SubtractFrom {
    long apply(long accumulator);

    long unapply(long target);
}
