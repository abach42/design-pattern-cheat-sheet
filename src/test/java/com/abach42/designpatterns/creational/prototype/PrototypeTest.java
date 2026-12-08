package com.abach42.designpatterns.creational.prototype;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PrototypeTest {

    @Test
    @DisplayName("a copy is equal to the original but independent of it")
    void copyIsEqualButIndependent() {
        CirclePrototype original = new CirclePrototype(1, 1, "blue", 10);

        CirclePrototype copy = original.copy();
        assertNotSame(original, copy);
        assertEquals(original, copy);

        copy.moveTo(5, 5);
        assertEquals(1, original.getX());
        assertEquals(5, copy.getX());
    }

    @Test
    @DisplayName("the client copies without knowing the concrete class")
    void clientCopiesThroughAbstractType() {
        List<Prototype> templates = List.of(
                new CirclePrototype(0, 0, "blue", 10),
                new SquarePrototype(0, 0, "yellow", 20)
        );

        List<Prototype> copies = templates.stream()
                .map(Prototype::copy)
                .toList();

        assertEquals(templates, copies);
    }
}
