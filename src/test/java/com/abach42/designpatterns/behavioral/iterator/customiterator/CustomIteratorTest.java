package com.abach42.designpatterns.behavioral.iterator.customiterator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CustomIteratorTest {

    private final ConcreteAggregate<Integer> aggregate = new ConcreteAggregate<>(List.of(1, 2, 3));

    @Test
    @DisplayName("the custom iterator walks through all elements")
    void iteratorWalksThroughAllElements() {
        Iterator<Integer> iterator = aggregate.createIterator();

        List<Integer> result = new ArrayList<>();
        while (iterator.hasNext()) {
            result.add(iterator.next());
        }

        assertEquals(List.of(1, 2, 3), result);
    }

    @Test
    @DisplayName("the aggregate also works with for-each")
    void aggregateWorksWithForEach() {
        List<Integer> result = new ArrayList<>();
        for (Integer number : aggregate) {
            result.add(number);
        }

        assertEquals(List.of(1, 2, 3), result);
    }

    @Test
    @DisplayName("an empty aggregate has no next element")
    void emptyAggregateHasNoNext() {
        Iterator<Integer> iterator = new ConcreteAggregate<Integer>(List.of()).createIterator();

        assertFalse(iterator.hasNext());
        assertThrows(NoSuchElementException.class, iterator::next);
    }
}
