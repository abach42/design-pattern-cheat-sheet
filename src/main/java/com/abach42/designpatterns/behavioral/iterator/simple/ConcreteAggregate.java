package com.abach42.designpatterns.behavioral.iterator.simple;

import java.util.Iterator;
import java.util.List;

// what Java gives you for free: implement Iterable and hand out the list's iterator
public class ConcreteAggregate<T> implements Iterable<T> {

    private final List<T> items;

    public ConcreteAggregate(List<T> items) {
        this.items = List.copyOf(items);
    }

    @Override
    public Iterator<T> iterator() {
        return items.iterator();
    }
}
