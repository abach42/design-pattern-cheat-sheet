package com.abach42.designpatterns.behavioral.iterator.customiterator;

import java.util.Iterator;

public interface Aggregate<T> extends Iterable<T> {

    Iterator<T> createIterator();

    // makes the aggregate usable in for-each
    @Override
    default Iterator<T> iterator() {
        return createIterator();
    }
}
