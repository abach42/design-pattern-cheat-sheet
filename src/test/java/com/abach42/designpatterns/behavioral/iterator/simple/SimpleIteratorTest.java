package com.abach42.designpatterns.behavioral.iterator.simple;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SimpleIteratorTest {

    @Test
    @DisplayName("an Iterable works with for-each")
    void iterableWorksWithForEach() {
        ConcreteAggregate<Integer> aggregate = new ConcreteAggregate<>(List.of(1, 2, 3));

        List<Integer> result = new ArrayList<>();
        for (Integer number : aggregate) {
            result.add(number);
        }

        assertEquals(List.of(1, 2, 3), result);
    }
}
