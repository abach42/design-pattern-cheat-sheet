package com.abach42.designpatterns.structural.adapter;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class AdapterTest {

    @Test
    @DisplayName("api adapter turns json into a person")
    void apiAdapterTurnsJsonIntoPerson() {
        ApiAdaptee externalApi = () -> "{\"id\": 42, \"name\": \"John Doe\"}";

        Target target = new ApiAdapter(externalApi);

        assertEquals(new Person(42, "John Doe"), target.fetchPerson());
    }

    @Test
    @DisplayName("stream adapter turns a csv line into a person")
    void streamAdapterTurnsCsvLineIntoPerson() {
        StreamAdaptee externalStream = () -> Stream.of("42,John Doe");

        Target target = new StreamAdapter(externalStream);

        assertEquals(new Person(42, "John Doe"), target.fetchPerson());
    }
}
